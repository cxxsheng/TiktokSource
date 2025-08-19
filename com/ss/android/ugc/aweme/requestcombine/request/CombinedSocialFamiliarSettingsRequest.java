package com.ss.android.ugc.aweme.requestcombine.request;

import X.AbstractC1294860jgv;
import X.C2264311DdC;
import X.C461700Hwr;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.SocialFamiliarSettingsCombineModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CombinedSocialFamiliarSettingsRequest extends AbstractC1294860jgv {
    public BaseCombineMode LIZ;

    @Override // X.AbstractC1294860jgv
    public final BaseCombineMode LIZLLL() {
        return this.LIZ;
    }

    @Override // X.AbstractC1294860jgv
    public final String LIZIZ() {
        if (AccountProxyService.userService().isLogin()) {
            return "/aweme/v1/social/familiar/settings/";
        }
        return null;
    }

    @Override // X.AbstractC1294860jgv
    public final void LJ(Lego.RequestTransaction transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        ALog.e("TFEFamiliarSettingsRequest", "onFail");
        CloseFriendsRelationService.LIZIZ.p8(null);
    }

    @Override // X.AbstractC1294860jgv
    public final Map<String, String> LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap map = new HashMap();
        String str = "0";
        map.put(Scene.SCENE_SERVICE, "0");
        if (CloseFriendsRelationService.LIZIZ.LIZ()) {
            str = ProfileManager.VERSION;
        }
        map.put("without_obd_timestamp", str);
        return map;
    }

    @Override // X.AbstractC1294860jgv
    public final SettingCombineModel LJI(SettingCombineModel settingModel) {
        SocialFamiliarSettingsCombineModel socialFamiliarCombineModel;
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        if (!C461700Hwr.LIZJ()) {
            return settingModel;
        }
        SettingCombineDataModel data = settingModel.getData();
        if (data != null) {
            socialFamiliarCombineModel = data.getSocialFamiliarCombineModel();
        } else {
            socialFamiliarCombineModel = null;
        }
        return new SettingCombineModel(new SettingCombineDataModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, socialFamiliarCombineModel, null));
    }

    @Override // X.AbstractC1294860jgv
    public final boolean LJFF(SettingCombineModel settingCombineModel) {
        SocialFamiliarSettingsCombineModel socialFamiliarCombineModel;
        SocialFamiliarSettingData socialFamiliarSettingData;
        SettingCombineDataModel data;
        if (settingCombineModel != null && (data = settingCombineModel.getData()) != null) {
            socialFamiliarCombineModel = data.getSocialFamiliarCombineModel();
        } else {
            socialFamiliarCombineModel = null;
        }
        if (socialFamiliarCombineModel == null || socialFamiliarCombineModel.getHttpCode() != 200 || (socialFamiliarSettingData = socialFamiliarCombineModel.getSocialFamiliarSettingData()) == null || socialFamiliarSettingData.getStatusCode() != 0) {
            return false;
        }
        this.LIZ = socialFamiliarCombineModel;
        C2264311DdC.LIZIZ.LIZ(socialFamiliarCombineModel.getSocialFamiliarSettingData());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSuccess, ");
        sb.append(socialFamiliarCombineModel.getSocialFamiliarSettingData());
        ALog.i("TFEFamiliarSettingsRequest", StringBuilderCache.release(sb));
        return true;
    }
}
