package com.ss.android.ugc.aweme.trends.collect;

import X.C1332060kev;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.detail.api.DetailApi;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerListBean;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.trends.collect.TrendsCollectEnhanceUtils$onRequestSuccess$2", f = "TrendsCollectEnhanceUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes22.dex */
public final class TrendsCollectEnhanceUtils$onRequestSuccess$2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $collect;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsCollectEnhanceUtils$onRequestSuccess$2(boolean z, Continuation<? super TrendsCollectEnhanceUtils$onRequestSuccess$2> continuation) {
        super(2, continuation);
        this.$collect = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TrendsCollectEnhanceUtils$onRequestSuccess$2 trendsCollectEnhanceUtils$onRequestSuccess$2 = new TrendsCollectEnhanceUtils$onRequestSuccess$2(this.$collect, continuation);
        trendsCollectEnhanceUtils$onRequestSuccess$2.L$0 = obj;
        return trendsCollectEnhanceUtils$onRequestSuccess$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        List<NewFaceStickerBean> list;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            TrendsCollectEnhanceUtils.LIZ.getClass();
            try {
                objCreateFailure = DetailApi.LJFF(str);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tre.col.TrendsCollectEnhanceUtils", "getStickerDetail", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            NewFaceStickerListBean newFaceStickerListBean = (NewFaceStickerListBean) objCreateFailure;
            if (newFaceStickerListBean != null && (list = newFaceStickerListBean.mStickers) != null) {
                boolean z = this.$collect;
                for (NewFaceStickerBean newFaceStickerBean : list) {
                    if (newFaceStickerBean != null) {
                        EventBusWrapper.post(new C1332060kev(newFaceStickerBean));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("post event effect ");
                        sb.append(z);
                        sb.append(" id ");
                        sb.append(newFaceStickerBean.id);
                        sb.append(" effectId ");
                        sb.append(newFaceStickerBean.effectId);
                        StringBuilderCache.release(sb);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
