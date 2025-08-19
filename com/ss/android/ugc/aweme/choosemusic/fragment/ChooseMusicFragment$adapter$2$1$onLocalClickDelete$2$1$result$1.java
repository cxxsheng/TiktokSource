package com.ss.android.ugc.aweme.choosemusic.fragment;

import X.C432510Gqs;
import X.C532600Knv;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1$result$1", f = "ChooseMusicFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ChooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ C532600Knv $localAudioItemBean;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1$result$1(C532600Knv c532600Knv, Continuation<? super ChooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1$result$1> continuation) {
        super(2, continuation);
        this.$localAudioItemBean = c532600Knv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1$result$1(this.$localAudioItemBean, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                File file = new File(this.$localAudioItemBean.LJII);
                if (!file.exists()) {
                    return Boxing.boxBoolean(false);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return Boxing.boxBoolean(true);
            } catch (SecurityException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.fra.ChooseMusicFragment$adapter$2$1$onLocalClickDelete$2$1$result$1", "invokeSuspend", "java/lang/SecurityException", ProfileManager.VERSION);
                ToolsLogUtil.d(C432510Gqs.LIZIZ, e.getMessage());
                return Boxing.boxBoolean(false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
