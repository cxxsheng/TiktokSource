package com.ss.android.ugc.aweme.requestcombine.request;

import X.AbstractC1294860jgv;
import X.C461700Hwr;
import android.content.Context;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.PortraitCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.services.ServerPortraitCollections;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CombinedPortraitRequest extends AbstractC1294860jgv {
    public BaseCombineMode LIZ;

    @Override // X.AbstractC1294860jgv
    public final String LIZIZ() {
        return "/aweme/v1/efficiency_portrait/";
    }

    @Override // X.AbstractC1294860jgv
    public final BaseCombineMode LIZLLL() {
        return this.LIZ;
    }

    @Override // X.AbstractC1294860jgv
    public final void LJ(Lego.RequestTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        ServerPortraitCollections.createIServerPortraitServicebyMonsterPlugin(false);
    }

    @Override // X.AbstractC1294860jgv
    public final Map<String, String> LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap map = new HashMap();
        map.put("group_list", "bitrate_selection,socket_dynamic_timeout_strategy");
        return map;
    }

    @Override // X.AbstractC1294860jgv
    public final boolean LJFF(SettingCombineModel settingCombineModel) {
        PortraitCombineModel portraitCombineModel;
        SettingCombineDataModel data;
        JsonObject portraitData = null;
        if (settingCombineModel != null && (data = settingCombineModel.getData()) != null) {
            portraitCombineModel = data.getPortraitCombineModel();
            if (portraitCombineModel != null) {
                portraitData = portraitCombineModel.getPortraitData();
            }
        } else {
            portraitCombineModel = null;
        }
        if (portraitData == null) {
            return false;
        }
        this.LIZ = portraitCombineModel;
        ServerPortraitCollections.createIServerPortraitServicebyMonsterPlugin(false);
        if (portraitCombineModel == null || portraitCombineModel.getHttpCode() != 200) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1294860jgv
    public final SettingCombineModel LJI(SettingCombineModel settingModel) {
        PortraitCombineModel portraitCombineModel;
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        if (!C461700Hwr.LIZJ()) {
            return settingModel;
        }
        SettingCombineDataModel data = settingModel.getData();
        if (data != null) {
            portraitCombineModel = data.getPortraitCombineModel();
        } else {
            portraitCombineModel = null;
        }
        return new SettingCombineModel(new SettingCombineDataModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, portraitCombineModel, null, null));
    }
}
