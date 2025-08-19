package com.bytedance.android.xr.ringtone.ui.viewmodel;

import X.C370510EXu;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.ringtone.XrRingToneManager;
import com.bytedance.android.xr.ringtone.net.data.response.XrRingToneBaseResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.JumpRingToneParams;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel$useMusic$1", f = "XrRingToneMediatorViewModel.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class XrRingToneMediatorViewModel$useMusic$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Music $music;
    public final /* synthetic */ JumpRingToneParams $params;
    public final /* synthetic */ C370510EXu $request;
    public final /* synthetic */ int $successToastResId;
    public int label;
    public final /* synthetic */ XrRingToneMediatorViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrRingToneMediatorViewModel$useMusic$1(Music music, Context context, int i, XrRingToneMediatorViewModel xrRingToneMediatorViewModel, JumpRingToneParams jumpRingToneParams, C370510EXu c370510EXu, Continuation<? super XrRingToneMediatorViewModel$useMusic$1> continuation) {
        super(2, continuation);
        this.$music = music;
        this.$context = context;
        this.$successToastResId = i;
        this.this$0 = xrRingToneMediatorViewModel;
        this.$params = jumpRingToneParams;
        this.$request = c370510EXu;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XrRingToneMediatorViewModel$useMusic$1(this.$music, this.$context, this.$successToastResId, this.this$0, this.$params, this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                XrRingToneMediatorViewModel$useMusic$1$result$1 xrRingToneMediatorViewModel$useMusic$1$result$1 = new XrRingToneMediatorViewModel$useMusic$1$result$1(this.$request, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, xrRingToneMediatorViewModel$useMusic$1$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.ringtone.ui.vie1.XrRingToneMediatorViewModel$useMusic$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            UIUtils.displayToast(this.$context, R.string.__res_0x7f11bb3c);
            XrRingToneMediatorViewModel xrRingToneMediatorViewModel = this.this$0;
            JumpRingToneParams jumpRingToneParams = this.$params;
            xrRingToneMediatorViewModel.getClass();
            XrRingToneMediatorViewModel.Zk1(jumpRingToneParams, false);
        }
        if (((XrRingToneBaseResponse) obj).isSuccess()) {
            XrRingToneManager xrRingToneManager = XrRingToneManager.LIZ;
            Music music = this.$music;
            xrRingToneManager.getClass();
            XrRingToneManager.LIZLLL(music);
            UIUtils.displayToast(this.$context, this.$successToastResId);
            XrRingToneMediatorViewModel xrRingToneMediatorViewModel2 = this.this$0;
            JumpRingToneParams jumpRingToneParams2 = this.$params;
            xrRingToneMediatorViewModel2.getClass();
            XrRingToneMediatorViewModel.Zk1(jumpRingToneParams2, true);
            return Unit.INSTANCE;
        }
        throw new Exception();
    }
}
