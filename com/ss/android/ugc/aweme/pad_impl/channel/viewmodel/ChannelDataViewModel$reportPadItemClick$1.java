package com.ss.android.ugc.aweme.pad_impl.channel.viewmodel;

import X.C109X;
import X.C20983083u;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.mob.PadMobNetHelperKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel$reportPadItemClick$1", f = "ChannelDataViewModel.kt", i = {}, l = {420}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ChannelDataViewModel$reportPadItemClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $dataType;
    public final /* synthetic */ String $id;
    public final /* synthetic */ String $pageKey;
    public int label;
    public final /* synthetic */ ChannelDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelDataViewModel$reportPadItemClick$1(ChannelDataViewModel channelDataViewModel, int i, String str, String str2, Continuation<? super ChannelDataViewModel$reportPadItemClick$1> continuation) {
        super(2, continuation);
        this.this$0 = channelDataViewModel;
        this.$dataType = i;
        this.$pageKey = str;
        this.$id = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChannelDataViewModel$reportPadItemClick$1(this.this$0, this.$dataType, this.$pageKey, this.$id, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.p = true;
                    ChannelDataViewModel$reportPadItemClick$1$response$1 channelDataViewModel$reportPadItemClick$1$response$1 = new ChannelDataViewModel$reportPadItemClick$1$response$1(this.this$0, this.$dataType, this.$pageKey, this.$id, null);
                    this.label = 1;
                    obj = PadMobNetHelperKt.LIZ("/aweme/v1/pad/click/report/", null, null, channelDataViewModel$reportPadItemClick$1$response$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                C20983083u c20983083u = (C20983083u) obj;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setAge result: statusCode = ");
                sb.append(c20983083u.LIZ());
                sb.append(",statusMsg = ");
                sb.append(c20983083u.LIZIZ());
                C109X.LIZ("ChannelDataViewModel", StringBuilderCache.release(sb));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.vie1.ChannelDataViewModel$reportPadItemClick$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                DuxToast.showText(this.this$0.getApplication(), R.string.__res_0x7f116609);
            }
            this.this$0.p = false;
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.this$0.p = false;
            throw th;
        }
    }
}
