package com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid;

import X.C0X5C;
import X.C320070CZu;
import X.C320080CZv;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidImagePresenter$fetchImage$info$1", f = "MermaidImagePresenter.kt", i = {}, l = {MotionEventCompat.AXIS_TILT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class MermaidImagePresenter$fetchImage$info$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C320070CZu>, Object> {
    public final /* synthetic */ String $content;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MermaidImagePresenter$fetchImage$info$1(String str, Continuation<? super MermaidImagePresenter$fetchImage$info$1> continuation) {
        super(2, continuation);
        this.$content = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MermaidImagePresenter$fetchImage$info$1(this.$content, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C320070CZu> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
                Lazy lazy = SearchAiApi.LIZ;
                SearchAiApi.RealApi.LIZ.getClass();
                SearchAiApi.RealApi realApi = C0X5C.LIZJ;
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_CONTENT, this.$content));
                this.label = 1;
                obj = realApi.getMermaidImage(mapMutableMapOf, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return ((C320080CZv) obj).LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.cus12.code.mermaid.MermaidImagePresenter$fetchImage$info$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e);
            return null;
        }
    }
}
