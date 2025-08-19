package com.ss.android.ugc.aweme.miniluna.util;

import X.C08K2;
import X.InterfaceC2195121Aot;
import com.luna.biz.entitlement.bean.SubsInfo;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class VipQuitUtil implements InterfaceC2195121Aot {
    public static final Lazy<VipQuitUtil> d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS344S0000000_46.get$arr$(383));
    public final ConcurrentHashSet<C08K2> a = new ConcurrentHashSet<>();
    public int b;
    public volatile boolean c;

    @Override // X.InterfaceC2195121Aot
    public final void HI0() {
    }

    @Override // X.InterfaceC2195121Aot
    public final void tZ0() {
    }

    @Override // X.InterfaceC2195121Aot
    public final void oP() {
        LIZ(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r9) {
        /*
            r8 = this;
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage r1 = com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory.providerNativeStorage(r0)
            java.lang.String r0 = "mini_luna_banner_exposure"
            r2 = 0
            java.lang.Object r1 = r1.getStorageItem(r0, r2, r2)
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L18
            r2 = r1
            java.lang.Integer r2 = (java.lang.Integer) r2
        L18:
            r3 = 0
            if (r2 == 0) goto L8f
            int r0 = r2.intValue()
        L1f:
            r8.b = r0
            X.1Aga r0 = X.C807740Vfd.LIZ()
            int r2 = r0.LJIJJ()
            int r0 = r8.b
            r1 = 1
            if (r0 < r2) goto L8d
            boolean r0 = com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LJIL(r9)
            if (r0 != 0) goto L8d
            kotlin.Lazy<com.ss.android.ugc.aweme.miniluna.util.VipRefresher> r0 = com.ss.android.ugc.aweme.miniluna.util.VipRefresher.f
            com.ss.android.ugc.aweme.miniluna.util.VipRefresher r0 = X.C2191661AjJ.LIZ()
            boolean r0 = r0.LJIIIIZZ()
            if (r0 != 0) goto L8d
        L40:
            com.ss.android.ugc.aweme.abtest.IMusicABTest r0 = com.ss.android.ugc.aweme.dsp.abtest.MusicABTest.createIMusicABTestbyMonsterPlugin(r3)
            boolean r0 = r0.myMiniLunaVipQuit()
            if (r0 == 0) goto L91
            boolean r0 = com.ss.android.ugc.aweme.miniluna.vip.LunaCommercializationAB.LIZ()
            if (r0 == 0) goto L91
            boolean r7 = r8.c
            r8.c = r1
            boolean r6 = r8.c
            long r3 = java.lang.System.currentTimeMillis()
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r1 = "show_mini_luna_guide_banner"
            boolean r0 = r8.c
            r5.put(r1, r0)
            com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl r2 = new com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl
            r2.<init>(r5)
            com.bytedance.ies.xbridge.event.Event r1 = new com.bytedance.ies.xbridge.event.Event
            java.lang.String r0 = "mini_luna_banner_update_event"
            r1.<init>(r0, r3, r2)
            com.bytedance.ies.xbridge.event.EventCenter.enqueueEvent(r1)
            if (r7 == r6) goto L91
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet<X.08K2> r0 = r8.a
            java.util.Iterator r1 = r0.iterator()
        L7d:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L91
            java.lang.Object r0 = r1.next()
            X.08K2 r0 = (X.C08K2) r0
            r0.LIZ(r6)
            goto L7d
        L8d:
            r1 = 0
            goto L40
        L8f:
            r0 = 0
            goto L1f
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.util.VipQuitUtil.LIZ(boolean):void");
    }

    @Override // X.InterfaceC2195121Aot
    public final void cW(SubsInfo oldState, SubsInfo newState) {
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        LIZ(true);
    }
}
