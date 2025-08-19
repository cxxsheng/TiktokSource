package com.ss.android.ugc.aweme.memories.player.widgets;

import X.C1387700m6f;
import X.C1397120mLr;
import X.C542540L9l;
import X.C679090Qdc;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.memories.utils.MemoUtils;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesVideoLoadingPresenter extends QPresenter {
    public final Function1<QModel, Unit> a;
    public final Function0<Unit> b;
    public FeedPlayerContext c;
    public LocalThemeVideoMemoryAweme d;
    public final Lazy e;
    public final ImageDecodeOptions f;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.b.invoke();
        FeedPlayerContext feedPlayerContext = this.c;
        if (feedPlayerContext != null) {
            feedPlayerContext.removeObserverForever((C1397120mLr) this.e.getValue());
        }
        this.c = null;
        this.d = null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme;
        Object objCreateFailure;
        if (!hasBind()) {
            if (qModel instanceof VideoItemParams) {
                VideoItemParams videoItemParams = (VideoItemParams) qModel;
                Aweme aweme = videoItemParams.getAweme();
                if ((aweme instanceof LocalThemeVideoMemoryAweme) && (localThemeVideoMemoryAweme = (LocalThemeVideoMemoryAweme) aweme) != null && !localThemeVideoMemoryAweme.isValid()) {
                    this.d = localThemeVideoMemoryAweme;
                    LocalData localData = localThemeVideoMemoryAweme.getMemoryInfo().getLocalData();
                    SmartImageView smartImageView = (SmartImageView) getQuery().find(R.id.m9k).viewNullable();
                    if (smartImageView != null) {
                        try {
                            int width = localData.getWidth();
                            int height = localData.getHeight();
                            boolean zLIZ = C542540L9l.LIZ(width, height);
                            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                            if (layoutParams != null) {
                                if (!zLIZ) {
                                    int screenWidth = ScreenUtils.getScreenWidth(smartImageView.getContext());
                                    layoutParams.width = screenWidth;
                                    layoutParams.height = Math.min((screenWidth * height) / width, ScreenUtils.getScreenHeight(smartImageView.getContext()) - AVScreenAdaptPresenter.LIZ.getBottomMargin());
                                } else {
                                    int screenHeight = ScreenUtils.getScreenHeight(smartImageView.getContext()) - AVScreenAdaptPresenter.LIZ.getBottomMargin();
                                    layoutParams.height = screenHeight;
                                    layoutParams.width = (screenHeight / height) * width;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                            }
                            C679090Qdc.LIZLLL(smartImageView);
                            Lazy lazy = MemoUtils.LIZ;
                            MemoUtils.LIZIZ(smartImageView, localData.getUri(), localData.isVideo(), null, this.f);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.pl.wid.mem39", "loim", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            C1387700m6f.LJFF(thM1869exceptionOrNullimpl);
                        }
                    }
                    videoItemParams.mFeedContext.feedPlayerContext().observerForever((C1397120mLr) this.e.getValue());
                    this.c = videoItemParams.mFeedContext.feedPlayerContext();
                }
            }
            this.a.invoke(qModel);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MemoriesVideoLoadingPresenter(Function1<? super QModel, Unit> onBindCallback, Function0<Unit> onUnbindCallback) {
        Intrinsics.checkNotNullParameter(onBindCallback, "onBindCallback");
        Intrinsics.checkNotNullParameter(onUnbindCallback, "onUnbindCallback");
        this.a = onBindCallback;
        this.b = onUnbindCallback;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 544));
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
        imageDecodeOptionsBuilderNewBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        this.f = imageDecodeOptionsBuilderNewBuilder.build();
    }
}
