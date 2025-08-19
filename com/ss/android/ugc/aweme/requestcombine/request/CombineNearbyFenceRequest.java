package com.ss.android.ugc.aweme.requestcombine.request;

import X.AbstractC1294860jgv;
import X.C1006140cBF;
import X.C2401111IsM;
import X.C461700Hwr;
import android.content.Context;
import com.ss.android.ugc.aweme.fence.NearbyFenceResponse;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachGrouponConfig;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachGrouponVersionFlagAB;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.NearbyFenceCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CombineNearbyFenceRequest extends AbstractC1294860jgv {
    public BaseCombineMode LIZ;

    @Override // X.AbstractC1294860jgv
    public final String LIZIZ() {
        return "/aweme/v1/nearby/init/";
    }

    @Override // X.AbstractC1294860jgv
    public final BaseCombineMode LIZLLL() {
        return this.LIZ;
    }

    @Override // X.AbstractC1294860jgv
    public final void LJ(Lego.RequestTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        C2401111IsM.LIZIZ.LLLIZZ();
    }

    @Override // X.AbstractC1294860jgv
    public final boolean LJFF(SettingCombineModel settingCombineModel) {
        NearbyFenceCombineModel nearbyCrowdModel;
        NearbyFenceResponse nearbyFence;
        SettingCombineDataModel data;
        if (settingCombineModel != null && (data = settingCombineModel.getData()) != null) {
            nearbyCrowdModel = data.getNearbyCrowdModel();
        } else {
            nearbyCrowdModel = null;
        }
        if (nearbyCrowdModel == null || (nearbyFence = nearbyCrowdModel.getNearbyFence()) == null || nearbyFence.status_code != 0) {
            return false;
        }
        this.LIZ = nearbyCrowdModel;
        if (nearbyCrowdModel.getHttpCode() == 200) {
            C2401111IsM.LIZIZ.LJIL(nearbyCrowdModel.getNearbyFence());
            return true;
        }
        C2401111IsM.LIZIZ.LLLIZZ();
        return false;
    }

    @Override // X.AbstractC1294860jgv
    public final SettingCombineModel LJI(SettingCombineModel settingModel) {
        NearbyFenceCombineModel nearbyCrowdModel;
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        if (!C461700Hwr.LIZJ()) {
            return settingModel;
        }
        SettingCombineDataModel data = settingModel.getData();
        if (data != null) {
            nearbyCrowdModel = data.getNearbyCrowdModel();
        } else {
            nearbyCrowdModel = null;
        }
        return new SettingCombineModel(new SettingCombineDataModel(null, null, null, null, null, null, null, null, nearbyCrowdModel, null, null, null, null, null, null, null, null, null, null, null));
    }

    @Override // X.AbstractC1294860jgv
    public final Map<String, String> LIZJ(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap map = new HashMap();
        map.put("city_code", C1006140cBF.LIZJ());
        String str = "true";
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            obj = "true";
        } else {
            obj = "false";
        }
        map.put("location_permission", obj);
        map.putAll(C2401111IsM.LIZIZ.LLLIL());
        if (MsgReachGrouponConfig.LIZIZ()) {
            if (!MsgReachGrouponConfig.LIZ()) {
                str = "false";
            }
            map.put("groupon_reach_migrate_cold_launch_use_frame", str);
        }
        if (MsgReachGrouponVersionFlagAB.LIZ() != 0) {
            map.put("reach_migrate_version_flag", String.valueOf(MsgReachGrouponVersionFlagAB.LIZ()));
        }
        return map;
    }
}
