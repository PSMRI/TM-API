/*
* AMRIT – Accessible Medical Records via Integrated Technologies
* Integrated EHR (Electronic Health Records) Solution
*
* Copyright (C) "Piramal Swasthya Management and Research Institute"
*
* This file is part of AMRIT.
*
* This program is free software: you can redistribute it and/or modify
* it under the terms of the GNU General Public License as published by
* the Free Software Foundation, either version 3 of the License, or
* (at your option) any later version.
*
* This program is distributed in the hope that it will be useful,
* but WITHOUT ANY WARRANTY; without even the implied warranty of
* MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
* GNU General Public License for more details.
*
* You should have received a copy of the GNU General Public License
* along with this program.  If not, see https://www.gnu.org/licenses/.
*/
package com.iemr.tm.service.common.master;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import com.iemr.tm.repo.benFlowStatus.BeneficiaryFlowStatusRepo;
import com.iemr.tm.repo.masterrepo.CommunityMasterRepo;
import com.iemr.tm.repo.masterrepo.GenderMasterRepo;
import com.iemr.tm.repo.masterrepo.GovIdEntityTypeRepo;
import com.iemr.tm.repo.masterrepo.IncomeStatusMasterRepo;
import com.iemr.tm.repo.masterrepo.MaritalStatusMasterRepo;
import com.iemr.tm.repo.masterrepo.OccupationMasterRepo;
import com.iemr.tm.repo.masterrepo.QualificationMasterRepo;
import com.iemr.tm.repo.masterrepo.ReligionMasterRepo;
import com.iemr.tm.repo.nurse.anc.ANCCareRepo;
import com.iemr.tm.repo.registrar.BeneficiaryImageRepo;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
@DisplayName("RegistrarServiceMasterDataImpl Test Suite")
class RegistrarServiceMasterDataImplTest {

	@Mock
	private CommunityMasterRepo communityMasterRepo;
	@Mock
	private GenderMasterRepo genderMasterRepo;
	@Mock
	private GovIdEntityTypeRepo govIdEntityTypeRepo;
	@Mock
	private IncomeStatusMasterRepo incomeStatusMasterRepo;
	@Mock
	private MaritalStatusMasterRepo maritalStatusMasterRepo;
	@Mock
	private OccupationMasterRepo occupationMasterRepo;
	@Mock
	private QualificationMasterRepo qualificationMasterRepo;
	@Mock
	private ReligionMasterRepo religionMasterRepo;
	@Mock
	private BeneficiaryImageRepo beneficiaryImageRepo;
	@Mock
	private BeneficiaryFlowStatusRepo beneficiaryFlowStatusRepo;
	@Mock
	private ANCCareRepo aNCCareRepo;

	@Mock
	private com.iemr.tm.repo.registrar.ReistrarRepoBenSearch reistrarRepoBenSearch;

	@InjectMocks
	private RegistrarServiceMasterDataImpl service;

	@Test
	@DisplayName("getRegMasterData should answer for a well formed request")
	void getRegMasterData_shouldAnswerForWellFormedRequest() throws Exception {
		assertDoesNotThrow(() -> service.getRegMasterData());
	}


	@Test
	@DisplayName("getBenDetailsForLeftSideByRegIDNew should answer for a well formed request")
	void getBenDetailsForLeftSideByRegIDNew_shouldAnswerForWellFormedRequest() throws Exception {
		assertDoesNotThrow(() -> service.getBenDetailsForLeftSideByRegIDNew(11L, 11L, "{}", "{}"));
	}

}
