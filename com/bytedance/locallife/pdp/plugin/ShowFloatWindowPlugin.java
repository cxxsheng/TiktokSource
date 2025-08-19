package com.bytedance.locallife.pdp.plugin;

import X.C16GP;
import X.C16M8;
import X.C1906380zbF;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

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

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (Intrinsics.areEqual(Boolean.TRUE, HostServiceUtilsKt.LJJLIIIJILLIZJL().LJIIJ()) && this.f) {
            this.g = true;
            HostServiceUtilsKt.LJJLIIIJILLIZJL().LJFF();
            this.f = false;
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        String string;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Bundle bundle = this.d;
        if (bundle != null && (string = bundle.getString("router_uri")) != null) {
            Uri uri = Uri.parse(string);
            String str = null;
            Map<String, String> mapLIZ = C16GP.LIZ(uri, null);
            this.e = mapLIZ;
            this.g = TextUtils.equals((String) ((LinkedHashMap) mapLIZ).get("show_live_float_window"), ProfileManager.VERSION);
            Map<String, String> map = this.e;
            if (map != null) {
                str = (String) ((LinkedHashMap) map).get("show_live_float_window");
            }
            this.h = TextUtils.equals(str, ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILL(C1906380zbF lifeData) {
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
                DitoFragment ditoFragmentLJFF = LJFF();
                if (ditoFragmentLJFF != null && (activity = ditoFragmentLJFF.getActivity()) != null) {
                    C16M8 c16m8LJJLIIIJILLIZJL = HostServiceUtilsKt.LJJLIIIJILLIZJL();
                    Map<String, String> map4 = this.e;
                    String str2 = null;
                    if (map4 != null) {
                        str = (String) ((LinkedHashMap) map4).get("room_id");
                    } else {
                        str = null;
                    }
                    Map<String, String> map5 = this.e;
                    if (map5 != null) {
                        str2 = (String) ((LinkedHashMap) map5).get("silent_display_live_float");
                    }
                    c16m8LJJLIIIJILLIZJL.LJIILJJIL(activity, str, TextUtils.equals(str2, ProfileManager.VERSION), map, new ALambdaS873S0100000_42(this, 111));
                }
                this.f = true;
            }
        }
    }
}
