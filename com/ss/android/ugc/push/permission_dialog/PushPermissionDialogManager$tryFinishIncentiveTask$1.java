package com.ss.android.ugc.push.permission_dialog;

import X.C15GI;
import X.C2338508zE;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemepushapi.FestivalRewardInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.push.permission_dialog.PushPermissionDialogPuller;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager$tryFinishIncentiveTask$1", f = "PushPermissionDialogManager.kt", i = {}, l = {598}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PushPermissionDialogManager$tryFinishIncentiveTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $activityId;
    public final /* synthetic */ FestivalRewardInfo $festivalInfo;
    public final /* synthetic */ HashMap<String, Object> $params;
    public final /* synthetic */ String $taskId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushPermissionDialogManager$tryFinishIncentiveTask$1(String str, String str2, HashMap<String, Object> map, FestivalRewardInfo festivalRewardInfo, Continuation<? super PushPermissionDialogManager$tryFinishIncentiveTask$1> continuation) {
        super(2, continuation);
        this.$taskId = str;
        this.$activityId = str2;
        this.$params = map;
        this.$festivalInfo = festivalRewardInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PushPermissionDialogManager$tryFinishIncentiveTask$1(this.$taskId, this.$activityId, this.$params, this.$festivalInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numLIZIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                PushPermissionDialogPuller.PushPermissionInterface pushPermissionInterface = PushPermissionDialogPuller.LIZ;
                String str = this.$taskId;
                String str2 = this.$activityId;
                HashMap<String, Object> map = this.$params;
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getUnconfined(), new PushPermissionDialogPuller$uploadTask$2(str, str2, map, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C2338508zE c2338508zE = (C2338508zE) obj;
            if (c2338508zE == null || (numLIZIZ = c2338508zE.LIZIZ()) == null || numLIZIZ.intValue() != 0) {
                z = false;
            }
            if (z) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PushPermissionDialogManager$tryFinishIncentiveTask$1_invokeSuspend");
                final FestivalRewardInfo festivalRewardInfo = this.$festivalInfo;
                Boxing.boxBoolean(transmitHandler.post(new Runnable() { // from class: X.08zD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Activity validTopActivity;
                        String toastText = festivalRewardInfo.getToastText();
                        if (toastText != null) {
                            C15GI.LJIIJJI(toastText);
                        }
                        if (TextUtils.isEmpty(festivalRewardInfo.getSchema()) || (validTopActivity = ActivityStack.getValidTopActivity()) == null) {
                            return;
                        }
                        SmartRouter.buildRoute(validTopActivity, festivalRewardInfo.getSchema()).open();
                    }
                }));
            } else {
                C15GI.LJIIJ(R.string.__res_0x7f11726a);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.PushPermissionDialogManager$tryFinishIncentiveTask$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C15GI.LJIIJ(R.string.__res_0x7f11726a);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }
}
