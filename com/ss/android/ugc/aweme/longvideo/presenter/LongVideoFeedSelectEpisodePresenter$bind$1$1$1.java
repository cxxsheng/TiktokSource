package com.ss.android.ugc.aweme.longvideo.presenter;

import X.AnonymousClass0944;
import X.C2145808Mb;
import X.C2314108vI;
import X.C2314208vJ;
import X.C2316708vi;
import Y.ADListenerS698S0100000_4;
import android.content.DialogInterface;
import android.util.TypedValue;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.longvideo.panel.LongVideoLandscapeEpisodeDialogPanel;
import com.ss.android.ugc.aweme.longvideo.utils.LongVideoNetUtils;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedSelectEpisodePresenter$bind$1$1$1", f = "LongVideoFeedSelectEpisodePresenter.kt", i = {}, l = {54, 55}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LongVideoFeedSelectEpisodePresenter$bind$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentManager $fm;
    public final /* synthetic */ VideoItemParams $videoItemParams;
    public int label;
    public final /* synthetic */ LongVideoFeedSelectEpisodePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoFeedSelectEpisodePresenter$bind$1$1$1(LongVideoFeedSelectEpisodePresenter longVideoFeedSelectEpisodePresenter, VideoItemParams videoItemParams, FragmentManager fragmentManager, Continuation<? super LongVideoFeedSelectEpisodePresenter$bind$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = longVideoFeedSelectEpisodePresenter;
        this.$videoItemParams = videoItemParams;
        this.$fm = fragmentManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongVideoFeedSelectEpisodePresenter$bind$1$1$1(this.this$0, this.$videoItemParams, this.$fm, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            LongVideoFeedSelectEpisodePresenter longVideoFeedSelectEpisodePresenter = this.this$0;
            VideoItemParams videoItemParams = this.$videoItemParams;
            this.label = 1;
            longVideoFeedSelectEpisodePresenter.getClass();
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedSelectEpisodePresenter$bind$1$1$1$1", f = "LongVideoFeedSelectEpisodePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedSelectEpisodePresenter$bind$1$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FragmentManager $fm;
        public final /* synthetic */ AnonymousClass0944 $longVideoInfoParams;
        public final /* synthetic */ VideoItemParams $videoItemParams;
        public int label;
        public final /* synthetic */ LongVideoFeedSelectEpisodePresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AnonymousClass0944 anonymousClass0944, LongVideoFeedSelectEpisodePresenter longVideoFeedSelectEpisodePresenter, VideoItemParams videoItemParams, FragmentManager fragmentManager, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$longVideoInfoParams = anonymousClass0944;
            this.this$0 = longVideoFeedSelectEpisodePresenter;
            this.$videoItemParams = videoItemParams;
            this.$fm = fragmentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$longVideoInfoParams, this.this$0, this.$videoItemParams, this.$fm, continuation);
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
                final AnonymousClass0944 anonymousClass0944 = this.$longVideoInfoParams;
                if (anonymousClass0944 != null) {
                    LongVideoFeedSelectEpisodePresenter longVideoFeedSelectEpisodePresenter = this.this$0;
                    final VideoItemParams videoItemParams = this.$videoItemParams;
                    FragmentManager fragmentManager = this.$fm;
                    ALog.i("lv_feed_share_tag", "show episode panel");
                    if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                        Intrinsics.checkNotNull(fragmentManager);
                        longVideoFeedSelectEpisodePresenter.V(anonymousClass0944, videoItemParams, fragmentManager);
                        return Unit.INSTANCE;
                    }
                    if (videoItemParams.isFeedLongVideoCardInLandscape) {
                        Intrinsics.checkNotNull(fragmentManager);
                        longVideoFeedSelectEpisodePresenter.getClass();
                        C2314208vJ c2314208vJ = new C2314208vJ();
                        Aweme aweme = videoItemParams.getAweme();
                        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
                        c2314208vJ.LIZ(aweme);
                        String eventType = videoItemParams.getEventType();
                        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                        c2314208vJ.LIZIZ(eventType);
                        Aweme aweme2 = videoItemParams.getAweme();
                        String aid = null;
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        }
                        Map mapLIZ = C2316708vi.LIZ(aid);
                        if (mapLIZ == null || (str = (String) mapLIZ.get("previous_page")) == null) {
                            str = "";
                        }
                        C2314108vI c2314108vI = c2314208vJ.LIZ;
                        c2314108vI.LIZJ = str;
                        c2314108vI.LIZLLL = true;
                        c2314108vI.LJIIIZ = 1;
                        c2314208vJ.LIZ.LJ = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 308, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        C2314108vI c2314108vI2 = c2314208vJ.LIZ;
                        c2314108vI2.LJI = true;
                        final LongVideoLandscapeEpisodeDialogPanel longVideoLandscapeEpisodeDialogPanel = new LongVideoLandscapeEpisodeDialogPanel(anonymousClass0944, c2314108vI2);
                        longVideoFeedSelectEpisodePresenter.b = longVideoLandscapeEpisodeDialogPanel;
                        longVideoLandscapeEpisodeDialogPanel.setOnDismissListener(new ADListenerS698S0100000_4(videoItemParams, 8));
                        longVideoLandscapeEpisodeDialogPanel.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.08vf
                            @Override // android.content.DialogInterface.OnShowListener
                            public final void onShow(DialogInterface dialogInterface) {
                                LongVideoLandscapeEpisodeDialogPanel longVideoLandscapeEpisodeDialogPanel2 = longVideoLandscapeEpisodeDialogPanel;
                                List<EpisodeInfoStructNew> list = anonymousClass0944.b;
                                Aweme aweme3 = videoItemParams.getAweme();
                                Intrinsics.checkNotNullExpressionValue(aweme3, "getAweme(...)");
                                longVideoLandscapeEpisodeDialogPanel2.scrollToSelectItem(list, aweme3);
                            }
                        });
                        if (!C2145808Mb.LIZ(videoItemParams.feedItemFragment).g) {
                            longVideoLandscapeEpisodeDialogPanel.show(fragmentManager);
                            C2145808Mb.LIZ(videoItemParams.feedItemFragment).g = true;
                        }
                    } else {
                        Intrinsics.checkNotNull(fragmentManager);
                        longVideoFeedSelectEpisodePresenter.V(anonymousClass0944, videoItemParams, fragmentManager);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
