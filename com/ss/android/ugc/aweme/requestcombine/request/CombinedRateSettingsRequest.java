package com.ss.android.ugc.aweme.requestcombine.request;

import X.AbstractC1294860jgv;
import X.C461700Hwr;
import X.C687002fR;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.RateSettingCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.simkit.model.bitrateselect.RateSettingsResponse;
import com.ss.android.ugc.aweme.video.VideoBitRateABManager;
import com.ss.android.ugc.aweme.video.simkit.PlayerTypeAbConfigV2Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CombinedRateSettingsRequest extends AbstractC1294860jgv {
    public BaseCombineMode LIZ;

    @Override // X.AbstractC1294860jgv
    public final BaseCombineMode LIZLLL() {
        return this.LIZ;
    }

    @Override // X.AbstractC1294860jgv
    public final String LIZIZ() {
        if (C687002fR.LIZJ()) {
            return "/aweme/v1/rate/settings/";
        }
        return null;
    }

    @Override // X.AbstractC1294860jgv
    public final void LJ(Lego.RequestTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        VideoBitRateABManager videoBitRateABManager = VideoBitRateABManager.f;
    }

    @Override // X.AbstractC1294860jgv
    public final boolean LJFF(SettingCombineModel settingCombineModel) {
        RateSettingCombineModel rateSettingCombineModel;
        RateSettingsResponse<PlayerTypeAbConfigV2Aweme> rateSetting;
        SettingCombineDataModel data;
        VideoBitRateABManager videoBitRateABManager = VideoBitRateABManager.f;
        if (settingCombineModel != null && (data = settingCombineModel.getData()) != null) {
            rateSettingCombineModel = data.getRateSettingCombineModel();
        } else {
            rateSettingCombineModel = null;
        }
        if (rateSettingCombineModel == null || (rateSetting = rateSettingCombineModel.getRateSetting()) == null || rateSetting.status_code != 0) {
            return false;
        }
        this.LIZ = rateSettingCombineModel;
        if (rateSettingCombineModel != null && rateSettingCombineModel.getHttpCode() == 200) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1294860jgv
    public final SettingCombineModel LJI(SettingCombineModel settingModel) {
        RateSettingCombineModel rateSettingCombineModel;
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        if (!C461700Hwr.LIZJ()) {
            return settingModel;
        }
        SettingCombineDataModel data = settingModel.getData();
        if (data != null) {
            rateSettingCombineModel = data.getRateSettingCombineModel();
        } else {
            rateSettingCombineModel = null;
        }
        return new SettingCombineModel(new SettingCombineDataModel(null, null, null, null, null, null, rateSettingCombineModel, null, null, null, null, null, null, null, null, null, null, null, null, null));
    }
}
