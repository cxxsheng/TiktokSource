package com.ss.android.ugc.aweme.dito.plugin;

import X.C16GN;
import X.C1906430zbK;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import com.ss.android.ugc.aweme.poi.utils.FloatWindowHelper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes38.dex */
public final class ShowFloatWindowPlugin extends AbsDitoLifeCyclePlugin {
    public final Bundle d;
    public Map<String, String> e;
    public boolean f;
    public boolean g;
    public boolean h;

    public ShowFloatWindowPlugin(Bundle bundle) {
        this.d = bundle;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906430zbK lifeData) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            boolValueOf = Boolean.valueOf(iLiveVideoFloatWindowService.isFloatWindowShowing());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(Boolean.TRUE, boolValueOf) && this.f) {
            this.g = true;
            FloatWindowHelper.LJI();
            this.f = false;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) {
        String string;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Bundle bundle = this.d;
        if (bundle != null && (string = bundle.getString("router_uri")) != null) {
            Uri uri = Uri.parse(string);
            String str = null;
            Map<String, String> mapLIZ = C16GN.LIZ(uri, null);
            this.e = mapLIZ;
            this.g = TextUtils.equals((String) ((LinkedHashMap) mapLIZ).get("show_live_float_window"), ProfileManager.VERSION);
            Map<String, String> map = this.e;
            if (map != null) {
                str = (String) ((LinkedHashMap) map).get("show_live_float_window");
            }
            this.h = TextUtils.equals(str, ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJJI(C1906430zbK lifeData) {
        Long longOrNull;
        FragmentActivity activity;
        String str;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (this.g) {
            this.g = false;
            if (this.h && !this.f) {
                HashMap map = new HashMap();
                Map<String, String> map2 = this.e;
                if (map2 != null && (obj2 = ((LinkedHashMap) map2).get("enter_method")) != null) {
                    map.put("enter_method", obj2);
                }
                Map<String, String> map3 = this.e;
                if (map3 != null && (obj = ((LinkedHashMap) map3).get("enter_from_merge")) != null) {
                    map.put("enter_from_merge", obj);
                }
                map.put("is_life", ProfileManager.VERSION);
                InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
                Map<String, String> map4 = this.e;
                String str2 = null;
                if (map4 != null && (str = (String) ((LinkedHashMap) map4).get("room_id")) != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                } else {
                    longOrNull = null;
                }
                innerFloatExtra.setEnterRoomId(longOrNull);
                Map<String, String> map5 = this.e;
                if (map5 != null) {
                    str2 = (String) ((LinkedHashMap) map5).get("silent_display_live_float");
                }
                innerFloatExtra.setMute(TextUtils.equals(str2, ProfileManager.VERSION));
                innerFloatExtra.setMobParams(map);
                InnerContextEntity.UserCustomJump userCustomJump = new InnerContextEntity.UserCustomJump();
                userCustomJump.setEnable(true);
                userCustomJump.setAction(new ALambdaS873S0100000_42(this, 156));
                innerFloatExtra.setUserCustomJump(userCustomJump);
                DitoFragment ditoFragmentLIZIZ = LIZIZ();
                if (ditoFragmentLIZIZ != null && (activity = ditoFragmentLIZIZ.getActivity()) != null) {
                    FloatWindowHelper.LJ(activity, innerFloatExtra);
                }
                this.f = true;
            }
        }
    }
}
