package com.ss.android.ugc.aweme.teen.host.utils;

import X.C2219421Bmz;
import X.C2219431Bn0;
import X.C405450FoK;
import X.InterfaceC789150Uqk;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS20S0310000_9;
import kotlin.jvm.internal.ALambdaS7S0410000_9;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes22.dex */
public final class TeenPluginUtils$installTeenPlugin$1 extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ Function3<Boolean, Integer, Boolean, Unit> $callback;
    public final /* synthetic */ boolean $checkAndDownloadNewPlugin;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ boolean $isInitTask;
    public final /* synthetic */ long $timeoutLimit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TeenPluginUtils$installTeenPlugin$1(Context context, Function3<? super Boolean, ? super Integer, ? super Boolean, Unit> function3, long j, boolean z, boolean z2) {
        super(1);
        this.$context = context;
        this.$callback = function3;
        this.$timeoutLimit = j;
        this.$checkAndDownloadNewPlugin = z;
        this.$isInitTask = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [T, com.ss.android.ugc.aweme.teen.host.utils.TeenPluginUtils$installTeenPluginContinue$1, java.lang.Runnable] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        boolean z;
        final boolean z2;
        String str;
        boolean zBooleanValue = bool.booleanValue();
        Lazy lazy = TeenPluginUtils.LIZ;
        Context context = this.$context;
        final Function3<Boolean, Integer, Boolean, Unit> function3 = this.$callback;
        long j = this.$timeoutLimit;
        boolean z3 = this.$checkAndDownloadNewPlugin;
        boolean z4 = this.$isInitTask;
        if (TeenPluginUtils.LIZ().needUpgradePlugin("com.ss.android.ugc.aweme.teen") && zBooleanValue) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryInstallTeenPlugin isInstalledBefore = ");
        sb.append(zBooleanValue);
        sb.append(" hasNewPlugin = ");
        sb.append(z);
        C405450FoK.LIZ(4, "TeenPluginUtils", StringBuilderCache.release(sb));
        if (z3 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (zBooleanValue && !z2) {
            if (function3 != null) {
                function3.invoke(Boolean.TRUE, 0, Boolean.FALSE);
            }
        } else {
            if (z4 && !z2) {
                if (ComplianceServiceProvider.teenModeService().hasLogTeenLaunch()) {
                    str = "enter_teen_mode";
                } else {
                    str = "app_launch";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("start_type", "session_start");
                eventMapBuilderNewBuilder.appendParam("launch_from", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_plugins_download_loop_start", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "mobPluginInstallLoopStart", "(Ljava/lang/String;)V", "0");
                String str2 = TeenPluginManager.LIZ;
                TeenPluginManager.LIZLLL = System.currentTimeMillis();
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (j > 0) {
                ?? r8 = new Runnable() { // from class: com.ss.android.ugc.aweme.teen.host.utils.TeenPluginUtils$installTeenPluginContinue$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        booleanRef.element = true;
                        Lazy lazy2 = TeenPluginUtils.LIZ;
                        TeenPluginUtils.LIZJ(new ALambdaS80S0110000_9((Function3) function3, (Function3<? super Boolean, ? super Integer, ? super Boolean, Unit>) z2, true));
                    }
                };
                TeenPluginUtils.LIZIZ.postDelayed(r8, j);
                objectRef.element = r8;
            }
            C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
            c2219431Bn0.LIZIZ = "com.ss.android.ugc.aweme.teen";
            c2219431Bn0.LIZ = context;
            c2219431Bn0.LIZJ = false;
            c2219431Bn0.LIZLLL = false;
            c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: com.ss.android.ugc.aweme.teen.host.utils.TeenPluginUtils$installTeenPluginContinue$pluginInstallConfig$1
                @Override // X.InterfaceC789150Uqk
                public final void onFailed(String s, boolean z5) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onFailed(String str3, boolean z5, int i) {
                }

                @Override // X.InterfaceC789150Uqk
                public final void onSuccess(String s, boolean z5) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // X.InterfaceC789150Uqk
                public final void onSuccessInMainThread(String str3, boolean z5) {
                    Lazy lazy2 = TeenPluginUtils.LIZ;
                    TeenPluginUtils.LIZJ(new ALambdaS20S0310000_9(booleanRef, (Ref.BooleanRef) objectRef, (Ref.ObjectRef<Runnable>) function3, (Function3<? super Boolean, ? super Integer, ? super Boolean, Unit>) z2, true));
                }

                @Override // X.InterfaceC789150Uqk
                public final void onFailedInMainThread(String str3, boolean z5, final int i) {
                    Lazy lazy2 = TeenPluginUtils.LIZ;
                    final Ref.ObjectRef<Runnable> objectRef2 = objectRef;
                    final Ref.BooleanRef booleanRef2 = booleanRef;
                    final Function3<Boolean, Integer, Boolean, Unit> function32 = function3;
                    final boolean z6 = z2;
                    TeenPluginUtils.LIZJ(new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.teen.host.utils.TeenPluginUtils$installTeenPluginContinue$pluginInstallConfig$1$onFailedInMainThread$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool2) {
                            Function3<Boolean, Integer, Boolean, Unit> function33;
                            int i2;
                            boolean zBooleanValue2 = bool2.booleanValue();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("tryInstallTeenPlugin onFailed isInstallAfter = ");
                            sb2.append(zBooleanValue2);
                            sb2.append("  errorCode = ");
                            sb2.append(i);
                            C405450FoK.LIZ(6, "TeenPluginUtils", StringBuilderCache.release(sb2));
                            Runnable runnable = objectRef2.element;
                            if (runnable != null) {
                                QmiHandler.removeCallbacks2(TeenPluginUtils.LIZIZ, runnable);
                            }
                            if (!booleanRef2.element && (function33 = function32) != null) {
                                Boolean boolValueOf = Boolean.valueOf(zBooleanValue2);
                                if (zBooleanValue2) {
                                    i2 = 0;
                                } else {
                                    i2 = i;
                                }
                                function33.invoke(boolValueOf, Integer.valueOf(i2), Boolean.valueOf(!z6));
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            };
            try {
                TeenPluginUtils.LIZ().install(new C2219421Bmz(c2219431Bn0));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.hos.ut.tee73", "ins2teeplucon20", "java/lang/Exception", ProfileManager.VERSION);
                TeenPluginUtils.LIZJ(new ALambdaS7S0410000_9(e, (Exception) objectRef, (Ref.ObjectRef<Runnable>) booleanRef, (Ref.BooleanRef) function3, (Function3<? super Boolean, ? super Integer, ? super Boolean, Unit>) z2, true));
            }
        }
        return Unit.INSTANCE;
    }
}
