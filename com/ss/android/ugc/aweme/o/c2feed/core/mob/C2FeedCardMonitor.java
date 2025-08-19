package com.ss.android.ugc.aweme.o.c2feed.core.mob;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes45.dex */
public final class C2FeedCardMonitor {
    public final String LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public boolean LJI = true;

    public C2FeedCardMonitor(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }

    public final void LIZ(LifecycleCoroutineScope lifecycleCoroutineScope, Function0<? extends Map<String, String>> invokeInWorkThread) {
        boolean z;
        long j;
        long j2;
        String strValueOf;
        String strValueOf2;
        Intrinsics.checkNotNullParameter(invokeInWorkThread, "invokeInWorkThread");
        String str = this.LIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.LIZJ = 0L;
            this.LIZLLL = 0L;
            this.LJ = 0L;
            this.LJFF = 0L;
            this.LJI = true;
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.LJI) {
            j = this.LJFF;
            j2 = this.LJ;
        } else {
            j = this.LJFF;
            j2 = this.LIZJ;
        }
        linkedHashMap.put("load_time", String.valueOf(j - j2));
        long j3 = this.LIZLLL - this.LIZJ;
        String str2 = "0";
        if (0 >= j3 || j3 >= 60000) {
            strValueOf = "0";
        } else {
            strValueOf = String.valueOf(j3);
        }
        linkedHashMap.put("card_create_view_time", strValueOf);
        long j4 = this.LJFF - this.LJ;
        if (0 >= j4 || j4 >= 60000) {
            strValueOf2 = "0";
        } else {
            strValueOf2 = String.valueOf(j4);
        }
        linkedHashMap.put("card_bind_view_time", strValueOf2);
        String str3 = this.LIZIZ;
        if (str3 != null) {
            linkedHashMap.put("card_type", str3);
        }
        if (this.LJI) {
            str2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_hit_preload_view", str2);
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJFF = 0L;
        this.LJI = true;
        if (lifecycleCoroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2FeedCardMonitor$sendEvent$1(invokeInWorkThread, this, linkedHashMap, null), 2, null);
    }
}
