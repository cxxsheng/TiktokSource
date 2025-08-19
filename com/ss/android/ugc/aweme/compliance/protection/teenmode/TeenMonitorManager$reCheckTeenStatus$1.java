package com.ss.android.ugc.aweme.compliance.protection.teenmode;

import X.C0V36;
import X.C1315250kDo;
import X.C781580UeX;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.teen.host.service.TeenServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager$reCheckTeenStatus$1", f = "TeenMonitorManager.kt", i = {}, l = {543}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class TeenMonitorManager$reCheckTeenStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public TeenMonitorManager$reCheckTeenStatus$1(Continuation<? super TeenMonitorManager$reCheckTeenStatus$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TeenMonitorManager$reCheckTeenStatus$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z3 = true;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (TimeLockRuler.isTeenModeON() && SystemClock.elapsedRealtime() - TeenMonitorManager.LJIIJ > 2000) {
            Activity[] activityStack = ActivityStack.getActivityStack();
            Intrinsics.checkNotNull(activityStack);
            if (activityStack.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = -1;
                Ref.IntRef intRef2 = new Ref.IntRef();
                intRef2.element = -1;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                int length = activityStack.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    T t2 = activityStack[i2];
                    int i4 = i3 + 1;
                    if (t2 instanceof AppMonitor.IHomeActivity) {
                        intRef.element = i3;
                        objectRef.element = t2;
                    }
                    String name = t2.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt__StringsJVMKt.endsWith$default(name, "TeenMainActivity", false, 2, null)) {
                        intRef2.element = i3;
                    }
                    i2++;
                    i3 = i4;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("main index: ");
                sb.append(intRef.element);
                sb.append(", teen main index: ");
                sb.append(intRef2.element);
                ALog.i("TeenMonitorManager", StringBuilderCache.release(sb));
                T t3 = objectRef.element;
                if (t3 != 0) {
                    if (((Activity) t3).isFinishing()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        if (intRef2.element < intRef.element) {
                            if (C781580UeX.LIZ().LIZLLL()) {
                                C0V36.LIZ("TimeLockHelper", "monitor restart app fail, force open TeenMainActivity");
                                try {
                                    Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                    if (currentActivity == null) {
                                        currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                                    }
                                    DesktopAppServiceImpl.LJIIZILJ().LJIILLIIL();
                                    Intent intent = new Intent(currentActivity, TeenServiceImpl.LIZLLL().LIZJ());
                                    intent.setFlags(268468224);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
                                    C1315250kDo.LJI();
                                    C1315250kDo.LJ = true;
                                    boolean z4 = TeenMonitorManager.LIZ;
                                    TeenMonitorManager.LIZIZ();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tim6.tim31", "for2opteemaiac", "java/lang/Exception", ProfileManager.VERSION);
                                    CrashlyticsWrapper.log("TimeLockHelper", "force open TeenMainActivity fail");
                                    C1315250kDo.LJIILIIL();
                                }
                            } else {
                                z3 = false;
                            }
                            ApmAgent.monitorEvent("teen_status_event", new JSONObject().put("check_restart", z3), null, null);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
