package com.ss.android.ugc.aweme.ai.presenter;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ai.fragment.ECAiSearchResultFragment;
import com.ss.android.ugc.aweme.ai.lynx.AiInputLynxCard;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ai.presenter.ECAiSearchResultListPresenter$startListenListScroll$1", f = "ECAiSearchResultListPresenter.kt", i = {}, l = {764}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class ECAiSearchResultListPresenter$startListenListScroll$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ECAiSearchResultListPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAiSearchResultListPresenter$startListenListScroll$1(ECAiSearchResultListPresenter eCAiSearchResultListPresenter, Continuation<? super ECAiSearchResultListPresenter$startListenListScroll$1> continuation) {
        super(2, continuation);
        this.this$0 = eCAiSearchResultListPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECAiSearchResultListPresenter$startListenListScroll$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        int iComputeVerticalScrollOffset;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            ECAiSearchResultListPresenter eCAiSearchResultListPresenter = this.this$0;
            ECAiSearchResultFragment eCAiSearchResultFragment = eCAiSearchResultListPresenter.a;
            RecyclerView recyclerView = eCAiSearchResultListPresenter.d;
            if (recyclerView != null) {
                iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            } else {
                iComputeVerticalScrollOffset = 0;
            }
            ECAiSearchInputBarPresenter eCAiSearchInputBarPresenter = eCAiSearchResultFragment.l;
            if (eCAiSearchInputBarPresenter != null && eCAiSearchInputBarPresenter.c != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("offset", Integer.valueOf(iComputeVerticalScrollOffset));
                    AiInputLynxCard aiInputLynxCard = eCAiSearchInputBarPresenter.c;
                    if (aiInputLynxCard != null) {
                        aiInputLynxCard.LIZIZ("resultListScroll", jSONObject);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.pre.ECAiSearchInputBarPresenter", "notifyInputBoxViewScroll", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            this.label = 1;
        } while (DelayKt.delay(500L, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
