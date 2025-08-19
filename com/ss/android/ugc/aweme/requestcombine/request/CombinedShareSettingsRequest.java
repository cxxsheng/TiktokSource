package com.ss.android.ugc.aweme.requestcombine.request;

import X.AbstractC1294860jgv;
import X.C1295080jhH;
import X.C461700Hwr;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.ShareSettingCombineModel;
import com.ss.android.ugc.aweme.requesttask.idle.FetchShareSettingRequest;
import com.ss.android.ugc.aweme.setting.model.ShareSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CombinedShareSettingsRequest extends AbstractC1294860jgv {
    public BaseCombineMode LIZ;

    @Override // X.AbstractC1294860jgv
    public final String LIZIZ() {
        return "/aweme/v2/platform/share/settings/";
    }

    @Override // X.AbstractC1294860jgv
    public final BaseCombineMode LIZLLL() {
        return this.LIZ;
    }

    @Override // X.AbstractC1294860jgv
    public final void LJ(Lego.RequestTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        transaction.addRequest((LegoRequest) new FetchShareSettingRequest());
    }

    @Override // X.AbstractC1294860jgv
    public final boolean LJFF(SettingCombineModel settingCombineModel) {
        ShareSettingCombineModel shareSettingCombineModel;
        ShareSettings shareSetting;
        SettingCombineDataModel data;
        if (settingCombineModel != null && (data = settingCombineModel.getData()) != null) {
            shareSettingCombineModel = data.getShareSettingCombineModel();
        } else {
            shareSettingCombineModel = null;
        }
        if (shareSettingCombineModel == null || (shareSetting = shareSettingCombineModel.getShareSetting()) == null || shareSetting.status_code != 0) {
            return false;
        }
        this.LIZ = shareSettingCombineModel;
        if (shareSettingCombineModel != null) {
            if (shareSettingCombineModel.getHttpCode() == 200) {
                C1295080jhH.LIZJ().LIZIZ(shareSettingCombineModel.getShareSetting());
            }
            if (shareSettingCombineModel.getHttpCode() == 200) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1294860jgv
    public final SettingCombineModel LJI(SettingCombineModel settingModel) {
        ShareSettingCombineModel shareSettingCombineModel;
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        if (!C461700Hwr.LIZJ()) {
            return settingModel;
        }
        SettingCombineDataModel data = settingModel.getData();
        if (data != null) {
            shareSettingCombineModel = data.getShareSettingCombineModel();
        } else {
            shareSettingCombineModel = null;
        }
        return new SettingCombineModel(new SettingCombineDataModel(null, null, null, null, null, shareSettingCombineModel, null, null, null, null, null, null, null, null, null, null, null, null, null, null));
    }
}
