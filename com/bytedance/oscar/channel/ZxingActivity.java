package com.bytedance.oscar.channel;

import X.C0WE2;
import X.C0WNU;
import X.C0WST;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C857760Xe7;
import X.InterfaceC857830XeE;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.oscar.channel.ZxingActivity;
import com.bytedance.oscar.channel.model.BindDeviceModel;
import com.bytedance.oscar.common.utils.app.AppUtils;
import com.bytedance.oscar.threads.DispatchType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes14.dex */
public final class ZxingActivity extends AppCompatActivity {
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.cha1.ZxingActivity", "com_bytedance_oscar_channel_ZxingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.os.cha1.ZxingActivity", "com_bytedance_oscar_channel_ZxingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @DebugMetadata(c = "com.bytedance.oscar.channel.ZxingActivity$onActivityResult$1", f = "ZxingActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.oscar.channel.ZxingActivity$onActivityResult$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ BindDeviceModel $bindInfo;
        public int label;
        public CoroutineScope p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BindDeviceModel bindDeviceModel, Continuation continuation) {
            super(2, continuation);
            this.$bindInfo = bindDeviceModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ZxingActivity.this.new AnonymousClass1(this.$bindInfo, continuation);
            anonymousClass1.p$ = (CoroutineScope) obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final String str;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CmdManager.LJJI.getClass();
                InterfaceC857830XeE interfaceC857830XeELJIIJJI = CmdManager.LJIIJJI();
                Gson gson = C857760Xe7.LIZ;
                String strLIZIZ = C857760Xe7.LIZIZ(this.$bindInfo);
                if (strLIZIZ == null) {
                    Intrinsics.throwNpe();
                }
                if (interfaceC857830XeELJIIJJI.LJJI(strLIZIZ)) {
                    str = "绑定成功";
                } else {
                    str = "绑定失败";
                }
                Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
                C0WNU c0wnu = new C0WNU(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, true);
                QmiHandler.setName2(c0wnu, "ZxingActivity$onActivityResult$1_invokeSuspend");
                c0wnu.post(new Runnable() { // from class: X.0WN8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C823920WDr.LIZ(str);
                        ZxingActivity.this.finish();
                    }
                });
                ZxingActivity.this.finish();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String packageName;
        String name = ZxingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d01a9);
        AppUtils.LJII.getClass();
        Context context = C0WE2.LIZIZ;
        if (context != null) {
            packageName = context.getPackageName();
        } else {
            packageName = null;
        }
        if (!StringsKt__StringsJVMKt.equals$default(packageName, "com.bytedance.oscar", false, 2, null)) {
            CmdManager.LJJI.getClass();
            CmdManager.LJIIJJI().LJIILLIIL(this);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0WST.LIZ(DispatchType.IO), null, new ZxingActivity$goScan$1(this, null), 2, null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ZxingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ed  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r19, int r20, android.content.Intent r21) {
        /*
            r18 = this;
            java.lang.String r1 = "onActivityResult"
            java.lang.String r0 = "activity"
            r8 = r18
            boolean r11 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r8, r1, r0)
            com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil r0 = com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil.INSTANCE
            boolean r0 = r0.isInit()
            java.lang.String r2 = "ZxingActivity"
            if (r0 == 0) goto L17
            com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil.callOnActivityResult(r2)
        L17:
            r1 = r21
            r3 = r20
            r4 = r19
            super.onActivityResult(r4, r3, r1)
            r0 = 1001(0x3e9, float:1.403E-42)
            if (r4 != r0) goto L53
            r0 = -1
            if (r3 != r0) goto L53
            if (r1 == 0) goto L4e
            android.os.Bundle r4 = r1.getExtras()
            r7 = 0
            if (r4 == 0) goto L47
            java.lang.String r0 = "scan_code_result"
            java.lang.String r5 = r4.getString(r0)
        L36:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            r3 = 0
            if (r0 != 0) goto Lcc
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            java.lang.Class<com.bytedance.oscar.channel.BindUser> r0 = com.bytedance.oscar.channel.BindUser.class
            if (r5 == 0) goto L70
            goto L49
        L47:
            r5 = r7
            goto L36
        L49:
            java.lang.Object r1 = r1.fromJson(r5, r0)     // Catch: java.lang.Throwable -> L58
            goto L71
        L4e:
            r8.finish()
            goto Le9
        L53:
            r8.finish()
            goto Le9
        L58:
            r10 = move-exception
            java.lang.String r9 = "c.b.os.com.gs.GonsExtensionKt"
            java.lang.String r6 = "saf1fj"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, r9, r6, r1, r0)
            r0 = 1
            java.lang.Object[] r6 = new java.lang.Object[r0]
            r6[r3] = r10
            java.lang.String r1 = "GsonExtension"
            java.lang.String r0 = "[safelyMap] error:"
            com.bytedance.oscar.logger.LLog.LIZJ(r1, r0, r6)
        L70:
            r1 = r7
        L71:
            com.bytedance.oscar.channel.BindUser r1 = (com.bytedance.oscar.channel.BindUser) r1
            com.bytedance.oscar.channel.model.BindDeviceModel r6 = new com.bytedance.oscar.channel.model.BindDeviceModel
            r6.<init>()
            com.bytedance.oscar.channel.CmdManager r0 = com.bytedance.oscar.channel.CmdManager.LJJI
            r0.getClass()
            X.0XeE r0 = com.bytedance.oscar.channel.CmdManager.LJIIJJI()
            java.lang.String r0 = r0.LJJII()
            r6.setDid(r0)
            X.0XeE r0 = com.bytedance.oscar.channel.CmdManager.LJIIJJI()
            java.lang.String r0 = r0.LJJIIJZLJL()
            r6.setUdid(r0)
            if (r1 == 0) goto Led
            java.lang.String r0 = r1.getUser()
            if (r0 == 0) goto Led
        L9b:
            r6.setUser(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "二维码扫描成功："
            r1.append(r0)
            java.lang.String r0 = X.C857760Xe7.LIZIZ(r6)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Object[] r0 = new java.lang.Object[r3]
            com.bytedance.oscar.logger.LLog.LIZIZ(r2, r1, r0)
            kotlinx.coroutines.GlobalScope r12 = kotlinx.coroutines.GlobalScope.INSTANCE
            com.bytedance.oscar.threads.DispatchType r0 = com.bytedance.oscar.threads.DispatchType.IO
            kotlinx.coroutines.CoroutineDispatcher r13 = X.C0WST.LIZ(r0)
            r14 = 0
            com.bytedance.oscar.channel.ZxingActivity$onActivityResult$1 r15 = new com.bytedance.oscar.channel.ZxingActivity$onActivityResult$1
            r15.<init>(r6, r7)
            r16 = 2
            r17 = r14
            kotlinx.coroutines.BuildersKt.launch$default(r12, r13, r14, r15, r16, r17)
        Lcc:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "result: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", bundle: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Object[] r0 = new java.lang.Object[r3]
            com.bytedance.oscar.logger.LLog.LIZIZ(r2, r1, r0)
        Le9:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r11)
            return
        Led:
            java.lang.String r0 = ""
            goto L9b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.oscar.channel.ZxingActivity.onActivityResult(int, int, android.content.Intent):void");
    }
}
