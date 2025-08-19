package com.ss.android.ugc.aweme.ml.video.panel.presenter;

import X.C0XIK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.ml.video.panel.LongVideoPlusApi;
import com.ss.android.ugc.aweme.ml.video.panel.LvEpisodeApi;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.panel.presenter.RootMetaRequestPresenter$requestMeta$1", f = "RootMetaRequestPresenter.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class RootMetaRequestPresenter$requestMeta$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ EpisodePanelEnterParams $model;
    public int label;
    public final /* synthetic */ RootMetaRequestPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootMetaRequestPresenter$requestMeta$1(EpisodePanelEnterParams episodePanelEnterParams, RootMetaRequestPresenter rootMetaRequestPresenter, Continuation<? super RootMetaRequestPresenter$requestMeta$1> continuation) {
        super(2, continuation);
        this.$model = episodePanelEnterParams;
        this.this$0 = rootMetaRequestPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RootMetaRequestPresenter$requestMeta$1(this.$model, this.this$0, continuation);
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
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                LongVideoPlusApi longVideoPlusApiLIZ = LvEpisodeApi.LIZ();
                String str = this.$model.b;
                int iMax = Math.max(0, r0.d - 50);
                this.label = 1;
                obj = longVideoPlusApiLIZ.queryAlbumMeta(str, iMax, 100, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MetaInfo2 metaInfo2 = (MetaInfo2) obj;
            C0XIK.LIZ(this.this$0.getQContext().activity()).pu(this.$model.b, metaInfo2);
            this.this$0.LLJJL().d.postValue(Boxing.boxInt(1));
            this.this$0.LLJJL().e.postValue(metaInfo2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.pa.pre.RootMetaRequestPresenter$requestMeta$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            this.this$0.LLJJL().d.postValue(Boxing.boxInt(-1));
        }
        return Unit.INSTANCE;
    }
}
