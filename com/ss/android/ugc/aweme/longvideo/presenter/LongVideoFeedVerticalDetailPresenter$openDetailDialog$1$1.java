package com.ss.android.ugc.aweme.longvideo.presenter;

import X.AnonymousClass0944;
import X.C2145808Mb;
import Y.ADListenerS698S0100000_4;
import androidx.fragment.app.FragmentManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.longvideo.utils.LongVideoNetUtils;
import com.ss.android.ugc.aweme.modules.videoInfo.meta.LongVideoDetailInfoDialog;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedVerticalDetailPresenter$openDetailDialog$1$1", f = "LongVideoFeedVerticalDetailPresenter.kt", i = {}, l = {50, 51}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LongVideoFeedVerticalDetailPresenter$openDetailDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentManager $fm;
    public final /* synthetic */ VideoItemParams $videoItemParams;
    public int label;
    public final /* synthetic */ LongVideoFeedVerticalDetailPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoFeedVerticalDetailPresenter$openDetailDialog$1$1(LongVideoFeedVerticalDetailPresenter longVideoFeedVerticalDetailPresenter, VideoItemParams videoItemParams, FragmentManager fragmentManager, Continuation<? super LongVideoFeedVerticalDetailPresenter$openDetailDialog$1$1> continuation) {
        super(2, continuation);
        this.this$0 = longVideoFeedVerticalDetailPresenter;
        this.$videoItemParams = videoItemParams;
        this.$fm = fragmentManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongVideoFeedVerticalDetailPresenter$openDetailDialog$1$1(this.this$0, this.$videoItemParams, this.$fm, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedVerticalDetailPresenter$openDetailDialog$1$1$1", f = "LongVideoFeedVerticalDetailPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedVerticalDetailPresenter$openDetailDialog$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FragmentManager $fm;
        public final /* synthetic */ AnonymousClass0944 $videoInfoParams;
        public final /* synthetic */ VideoItemParams $videoItemParams;
        public int label;
        public final /* synthetic */ LongVideoFeedVerticalDetailPresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AnonymousClass0944 anonymousClass0944, LongVideoFeedVerticalDetailPresenter longVideoFeedVerticalDetailPresenter, VideoItemParams videoItemParams, FragmentManager fragmentManager, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$videoInfoParams = anonymousClass0944;
            this.this$0 = longVideoFeedVerticalDetailPresenter;
            this.$videoItemParams = videoItemParams;
            this.$fm = fragmentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$videoInfoParams, this.this$0, this.$videoItemParams, this.$fm, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AnonymousClass0944 anonymousClass0944 = this.$videoInfoParams;
                if (anonymousClass0944 != null) {
                    LongVideoFeedVerticalDetailPresenter longVideoFeedVerticalDetailPresenter = this.this$0;
                    VideoItemParams videoItemParams = this.$videoItemParams;
                    FragmentManager fragmentManager = this.$fm;
                    LVideoBriefStruct lVideoBriefStruct = anonymousClass0944.a;
                    if (lVideoBriefStruct != null) {
                        LongVideoDetailInfoDialog longVideoDetailInfoDialog = (LongVideoDetailInfoDialog) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(new ALambdaS279S0300000_4(lVideoBriefStruct, videoItemParams, longVideoFeedVerticalDetailPresenter, 10), new ALambdaS279S0300000_4(lVideoBriefStruct, videoItemParams, longVideoFeedVerticalDetailPresenter, 11));
                        longVideoFeedVerticalDetailPresenter.b = longVideoDetailInfoDialog;
                        if (longVideoDetailInfoDialog != null) {
                            longVideoDetailInfoDialog.setOnDismissListener(new ADListenerS698S0100000_4(videoItemParams, 7));
                            if (!C2145808Mb.LIZ(videoItemParams.feedItemFragment).g) {
                                longVideoDetailInfoDialog.show(fragmentManager);
                                ALog.i("lv_feed_share_tag", "show detail panel.");
                                C2145808Mb.LIZ(videoItemParams.feedItemFragment).g = true;
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLIZLLL = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objLIZLLL);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLIZLLL);
        } else {
            ResultKt.throwOnFailure(objLIZLLL);
            LongVideoFeedVerticalDetailPresenter longVideoFeedVerticalDetailPresenter = this.this$0;
            VideoItemParams videoItemParams = this.$videoItemParams;
            this.label = 1;
            longVideoFeedVerticalDetailPresenter.getClass();
            LongVideoNetUtils longVideoNetUtils = LongVideoNetUtils.LIZ;
            Aweme aweme = videoItemParams.getAweme();
            Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
            objLIZLLL = longVideoNetUtils.LIZLLL(aweme, this);
            if (objLIZLLL == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1((AnonymousClass0944) objLIZLLL, this.this$0, this.$videoItemParams, this.$fm, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
