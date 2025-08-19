package com.ss.android.ugc.aweme.live.util;

import X.C12ZZ;
import X.C2305501F6b;
import X.C442650HHg;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.AbsNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.api.NitaThreadMode;
import com.bytedance.nita.view.NitaViewFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.util.LiveNitaViewManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.utils.GlobalHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS1S1211000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveNitaViewManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(951));
    public static final String LIZIZ;
    public static final boolean LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    static {
        /*
            com.ss.android.ugc.aweme.live.util.LiveNitaViewManager r0 = new com.ss.android.ugc.aweme.live.util.LiveNitaViewManager
            r0 = 951(0x3b7, float:1.333E-42)
            kotlin.jvm.internal.AFLambdaS320S0000000_22 r0 = kotlin.jvm.internal.AFLambdaS320S0000000_22.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS320S0000000_22 r0 = (kotlin.jvm.internal.AFLambdaS320S0000000_22) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            com.ss.android.ugc.aweme.live.util.LiveNitaViewManager.LIZ = r0
            X.1Ipx r4 = X.C2399611Ipw.LIZ
            boolean r0 = r4.LJIIIIZZ()
            java.lang.String r3 = "IDEL"
            java.lang.String r2 = "live_sdk_view_nita_schedule_type"
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            if (r1 == 0) goto La5
            java.lang.Class<com.ss.android.ugc.aweme.live.ILiveOuterService> r0 = com.ss.android.ugc.aweme.live.ILiveOuterService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = (com.ss.android.ugc.aweme.live.ILiveOuterService) r0
            if (r0 == 0) goto La5
            java.lang.Object r0 = r0.getLiveSettingValue(r2, r3)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto La5
        L34:
            com.ss.android.ugc.aweme.live.util.LiveNitaViewManager.LIZIZ = r0
            boolean r0 = r4.LJIIIIZZ()
            java.lang.String r2 = "live_tool_bar_load_opt"
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            if (r1 == 0) goto L84
            java.lang.Class<com.ss.android.ugc.aweme.live.ILiveOuterService> r0 = com.ss.android.ugc.aweme.live.ILiveOuterService.class
            java.lang.Object r1 = r1.getService(r0)
            com.ss.android.ugc.aweme.live.ILiveOuterService r1 = (com.ss.android.ugc.aweme.live.ILiveOuterService) r1
            if (r1 == 0) goto L84
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r1.getLiveSettingValue(r2, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L84
            boolean r0 = r0.booleanValue()
        L5c:
            com.ss.android.ugc.aweme.live.util.LiveNitaViewManager.LIZJ = r0
            return
        L5f:
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            if (r1 == 0) goto L84
            java.lang.Class<com.ss.android.ugc.aweme.live.ILiveOuterService> r0 = com.ss.android.ugc.aweme.live.ILiveOuterService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = (com.ss.android.ugc.aweme.live.ILiveOuterService) r0
            if (r0 == 0) goto L84
            X.0jhD r1 = r0.LLJJJJ()
            if (r1 == 0) goto L84
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r1.LIZ(r2, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L84
            boolean r0 = r0.booleanValue()
            goto L5c
        L84:
            r0 = 0
            goto L5c
        L86:
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            if (r1 == 0) goto La5
            java.lang.Class<com.ss.android.ugc.aweme.live.ILiveOuterService> r0 = com.ss.android.ugc.aweme.live.ILiveOuterService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = (com.ss.android.ugc.aweme.live.ILiveOuterService) r0
            if (r0 == 0) goto La5
            X.0jhD r0 = r0.LLJJJJ()
            if (r0 == 0) goto La5
            java.lang.Object r0 = r0.LIZ(r2, r3)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto La5
            goto L34
        La5:
            java.lang.String r0 = ""
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.util.LiveNitaViewManager.<clinit>():void");
    }

    public static void LIZLLL(int i, String nitaTag) {
        C12ZZ c12zz;
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        AbsNitaView absNitaView = (AbsNitaView) Nita.INSTANCE.getNitaView(nitaTag);
        Application applicationLIZ = C442650HHg.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
        if (absNitaView.theme() != 0) {
            c12zz = new C12ZZ(applicationLIZ, absNitaView.theme());
        } else {
            c12zz = new C12ZZ(applicationLIZ);
        }
        ViewGroup viewGroupParent = absNitaView.parent(c12zz);
        int length = absNitaView.layoutResIds().length;
        for (int i2 = 0; i2 < length; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                if (!C2305501F6b.LIZ(c12zz)) {
                    return;
                }
                synchronized (absNitaView) {
                    try {
                        int i4 = absNitaView.layoutResIds()[i2];
                        View viewInflate = absNitaView.viewFactory().inflate(c12zz, viewGroupParent, i4);
                        Nita.INSTANCE.getClass();
                        Nita.LJIILLIIL(i4, nitaTag, viewInflate);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.uti.liv357", "pre1cvatonc", "java/lang/Exception", ProfileManager.VERSION);
                        throw e;
                    }
                }
            }
        }
    }

    public static View LIZIZ(final int i, Activity activity, final String nitaTag, final boolean z) {
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        Intrinsics.checkNotNullParameter(activity, "activity");
        AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) Nita.INSTANCE.getNitaView(nitaTag);
        System.currentTimeMillis();
        View reuseViewWithActvity$default = AbsGlobalNitaView.getReuseViewWithActvity$default(absGlobalNitaView, i, activity, false, 4, null);
        Runnable runnable = new Runnable() { // from class: X.0aJC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    Nita nita = Nita.INSTANCE;
                    String str = nitaTag;
                    int i2 = i;
                    nita.getClass();
                    if (!Nita.LJIIJJI(i2, null, str)) {
                        Lazy lazy = LiveNitaViewManager.LIZ;
                        String nitaTag2 = nitaTag;
                        Intrinsics.checkNotNullParameter(nitaTag2, "nitaTag");
                        nita.preCreateView(nitaTag2, 1, null);
                    }
                }
            }
        };
        if (LIZJ) {
            GlobalHandler.getMainHandler().post(runnable);
            return reuseViewWithActvity$default;
        }
        runnable.run();
        return reuseViewWithActvity$default;
    }

    public static void LIZ(final int i, final String nitaTag, Context context, final int i2, final LayoutInflater layoutInflater) {
        C12ZZ c12zz;
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        Intrinsics.checkNotNullParameter(context, "context");
        if (i2 != 0) {
            c12zz = new C12ZZ(context, i2);
        } else {
            c12zz = new C12ZZ(context);
        }
        final FrameLayout frameLayout = new FrameLayout(c12zz);
        Nita.INSTANCE.addNitaView(new AbsGlobalNitaView() { // from class: X.0aJ7
            @Override // com.bytedance.nita.api.INitaView
            public final int theme() {
                return i2;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return nitaTag;
            }

            @Override // com.bytedance.nita.api.INitaView
            public final int[] layoutResIds() {
                return new int[]{i};
            }

            @Override // com.bytedance.nita.api.INitaView
            public final NitaSchdulerType schdulerType() {
                String str = LiveNitaViewManager.LIZIZ;
                if (Intrinsics.areEqual(str, "IDEL")) {
                    return NitaSchdulerType.IDEL;
                }
                if (Intrinsics.areEqual(str, "AT_ONCE")) {
                    return NitaSchdulerType.AT_ONCE;
                }
                return NitaSchdulerType.IDEL;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final NitaThreadMode threadMode() {
                LiveNitaViewManager.LIZ.getValue().getClass();
                if (C934130aJ6.LIZJ() && layoutInflater == null) {
                    return NitaThreadMode.MUTIPLE;
                }
                return NitaThreadMode.SINGLE;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final NitaViewFactory viewFactory() {
                final LayoutInflater layoutInflater2 = layoutInflater;
                if (layoutInflater2 == null) {
                    return (C934130aJ6) LiveNitaViewManager.LIZ.getValue();
                }
                return new NitaViewFactory() { // from class: X.0aJ4
                    @Override // com.bytedance.nita.view.NitaViewFactory
                    public final String name() {
                        String canonicalName = layoutInflater2.getClass().getCanonicalName();
                        if (canonicalName == null) {
                            return "ErrorNitaViewFactory";
                        }
                        return canonicalName;
                    }

                    @Override // com.bytedance.nita.view.NitaViewFactory
                    public final View inflate(Context context2, ViewGroup parent, int i3) throws Throwable {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater2.cloneInContext(context2), i3, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    }
                };
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final ViewGroup parent(Context context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return frameLayout;
            }
        });
    }

    public static View LIZJ(int i, Activity activity, LayoutInflater layoutInflater, ViewGroup parent, String nitaTag, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (layoutInflater == null) {
            Nita nita = Nita.INSTANCE;
            ALambdaS1S1211000_1 aLambdaS1S1211000_1 = new ALambdaS1S1211000_1(nitaTag, activity, i, parent, z, 0);
            nita.getClass();
            return Nita.LJIIIIZZ(i, activity, nitaTag, aLambdaS1S1211000_1);
        }
        Nita nita2 = Nita.INSTANCE;
        ALambdaS1S1211000_1 aLambdaS1S1211000_12 = new ALambdaS1S1211000_1(nitaTag, layoutInflater, i, parent, z, 1);
        nita2.getClass();
        return Nita.LJIIIIZZ(i, activity, nitaTag, aLambdaS1S1211000_12);
    }
}
