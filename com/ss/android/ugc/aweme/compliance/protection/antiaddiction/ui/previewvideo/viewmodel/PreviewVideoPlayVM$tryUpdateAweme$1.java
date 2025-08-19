package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.viewmodel;

import X.C2130208Gb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.viewmodel.PreviewVideoPlayVM$tryUpdateAweme$1", f = "PreviewVideoPlayVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class PreviewVideoPlayVM$tryUpdateAweme$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public int label;
    public final /* synthetic */ PreviewVideoPlayVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewVideoPlayVM$tryUpdateAweme$1(String str, PreviewVideoPlayVM previewVideoPlayVM, Continuation<? super PreviewVideoPlayVM$tryUpdateAweme$1> continuation) {
        super(2, continuation);
        this.$aid = str;
        this.this$0 = previewVideoPlayVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreviewVideoPlayVM$tryUpdateAweme$1(this.$aid, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                this.this$0.a.postValue(new C2130208Gb(true, DetailFeedServiceImpl.LIZ().queryAweme(this.$aid, "anti_addiction_aweme_preview"), null));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.pre33.vie1.PreviewVideoPlayVM$tryUpdateAweme$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("UpdateAwemeError", e);
                if (e instanceof NetworkNotAvailabeException) {
                    str = "网络不给力";
                } else {
                    str = "视频不可用";
                }
                this.this$0.a.postValue(new C2130208Gb(false, null, str));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
