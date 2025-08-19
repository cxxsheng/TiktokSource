package kotlin.jvm.internal;

import X.AbstractC1665450tKe;
import X.C1689320tx9;
import X.C418520GMl;
import X.RunnableC1669690tRU;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomProgressPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.playlet.collect_guide.SeriesCollectGuidePresenter;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesCollectGuideExperiment;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.StickerUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class ALambdaS144S0110000_33 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS144S0110000_33 aLambdaS144S0110000_33) {
        ((IPlayController) aLambdaS144S0110000_33.l0).startLoop(aLambdaS144S0110000_33.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS144S0110000_33 aLambdaS144S0110000_33) {
        ((ICommonHorizonView) aLambdaS144S0110000_33.l0).startLoop(aLambdaS144S0110000_33.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS144S0110000_33 aLambdaS144S0110000_33) {
        ((C1689320tx9) aLambdaS144S0110000_33.l0).h = aLambdaS144S0110000_33.z1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS144S0110000_33 aLambdaS144S0110000_33) {
        ((C1689320tx9) aLambdaS144S0110000_33.l0).h = aLambdaS144S0110000_33.z1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS144S0110000_33 aLambdaS144S0110000_33) {
        Context context = ((PocketVideoListDialog) aLambdaS144S0110000_33.l0).getContext();
        if (context != null) {
            DialogShowingManager.Companion.getInstance(context).setPadSplitScreenDialogShowing(aLambdaS144S0110000_33.z1);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS144S0110000_33 aLambdaS144S0110000_33) {
        if (aLambdaS144S0110000_33.z1) {
            ((DuxTextView) aLambdaS144S0110000_33.l0).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
        } else {
            ((DuxTextView) aLambdaS144S0110000_33.l0).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS144S0110000_33 aLambdaS144S0110000_33) {
        if (aLambdaS144S0110000_33.z1) {
            FeedBottomProgressPresenter feedBottomProgressPresenter = (FeedBottomProgressPresenter) aLambdaS144S0110000_33.l0;
            feedBottomProgressPresenter.y.LIZ(feedBottomProgressPresenter.LJJIJLIJ(), new RunnableC1669690tRU(feedBottomProgressPresenter));
        } else {
            ((FeedBottomProgressPresenter) aLambdaS144S0110000_33.l0).LJJJJLI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS144S0110000_33 aLambdaS144S0110000_33) {
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FeedStickerPresenter.kt observeVM] sticker position, pageSelectedLiveData, 延迟后 flash text=");
        StickerUtils stickerUtils = StickerUtils.INSTANCE;
        Aweme aweme = ((FeedStickerPresenter) aLambdaS144S0110000_33.l0).f;
        stickerUtils.getClass();
        sb.append(StickerUtils.LIZIZ(aweme));
        sb.append(", hashtag text=");
        sb.append(StickerUtils.LJFF(((FeedStickerPresenter) aLambdaS144S0110000_33.l0).f));
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        FeedInteractStickerManager feedInteractStickerManager = ((FeedStickerPresenter) aLambdaS144S0110000_33.l0).q;
        if (feedInteractStickerManager != null) {
            boolean z = aLambdaS144S0110000_33.z1;
            AbstractC1665450tKe abstractC1665450tKe = feedInteractStickerManager.LJIILIIL;
            if (abstractC1665450tKe != null) {
                abstractC1665450tKe.LJJIIJ(z);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS144S0110000_33 aLambdaS144S0110000_33) {
        VideoItemParams videoItemParamsLJJIZ = ((SeriesCollectGuidePresenter) aLambdaS144S0110000_33.l0).LJJIZ();
        if (videoItemParamsLJJIZ != null && videoItemParamsLJJIZ.getAweme() != null) {
            final SeriesCollectGuidePresenter seriesCollectGuidePresenter = (SeriesCollectGuidePresenter) aLambdaS144S0110000_33.l0;
            boolean z = aLambdaS144S0110000_33.z1;
            seriesCollectGuidePresenter.LJJJJLL();
            seriesCollectGuidePresenter.getQuery().LJJIJLIJ(0);
            seriesCollectGuidePresenter.q.showBtn(AFLambdaS391S0000000_33.get$arr$(224));
            seriesCollectGuidePresenter.LJJJJZ();
            if (z) {
                if (SeriesCollectGuideExperiment.LIZ().LIZIZ() > 0) {
                    seriesCollectGuidePresenter.LJJJLIIL();
                }
            } else if (SeriesCollectGuideExperiment.LIZ().LIZIZ() > 0) {
                TimonTransmit.android_view_View_postDelayed(seriesCollectGuidePresenter.LJJJJLI(), new Runnable() { // from class: X.0uBH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        seriesCollectGuidePresenter.LJJJLIIL();
                    }
                }, SeriesCollectGuideExperiment.LIZ().LIZIZ() * 1000);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS144S0110000_33 aLambdaS144S0110000_33) {
        boolean z;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        FeedStickerPresenter feedStickerPresenter = (FeedStickerPresenter) aLambdaS144S0110000_33.l0;
        feedStickerPresenter.i = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedStickerPresenter.e, R.id.l3n);
        ((FeedStickerPresenter) aLambdaS144S0110000_33.l0).f0(aLambdaS144S0110000_33.z1);
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FeedStickerPresenter.kt#tryResizeView] sticker position, InterStickerContainer对齐素材容器, 延迟，is null=");
        if (((FeedStickerPresenter) aLambdaS144S0110000_33.l0).i == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", containerWidth=");
        FrameLayout frameLayout = ((FeedStickerPresenter) aLambdaS144S0110000_33.l0).i;
        Integer numValueOf4 = null;
        if (frameLayout != null) {
            numValueOf = Integer.valueOf(frameLayout.getWidth());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", containerHeight=");
        FrameLayout frameLayout2 = ((FeedStickerPresenter) aLambdaS144S0110000_33.l0).i;
        if (frameLayout2 != null) {
            numValueOf2 = Integer.valueOf(frameLayout2.getHeight());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(", layoutParamsWidth=");
        FrameLayout frameLayout3 = ((FeedStickerPresenter) aLambdaS144S0110000_33.l0).i;
        if (frameLayout3 != null && (layoutParams2 = frameLayout3.getLayoutParams()) != null) {
            numValueOf3 = Integer.valueOf(layoutParams2.width);
        } else {
            numValueOf3 = null;
        }
        sb.append(numValueOf3);
        sb.append(", layoutParamsHeight=");
        FrameLayout frameLayout4 = ((FeedStickerPresenter) aLambdaS144S0110000_33.l0).i;
        if (frameLayout4 != null && (layoutParams = frameLayout4.getLayoutParams()) != null) {
            numValueOf4 = Integer.valueOf(layoutParams.height);
        }
        sb.append(numValueOf4);
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS144S0110000_33(PocketVideoListDialog pocketVideoListDialog, PocketVideoListDialog<K, VM> pocketVideoListDialog2, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l0 = pocketVideoListDialog;
        this.z1 = pocketVideoListDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0110000_33(ICommonHorizonView iCommonHorizonView, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = iCommonHorizonView;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0110000_33(C1689320tx9 c1689320tx9, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1689320tx9;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0110000_33(FeedStickerPresenter feedStickerPresenter, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedStickerPresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0110000_33(SeriesCollectGuidePresenter seriesCollectGuidePresenter, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = seriesCollectGuidePresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0110000_33(IPlayController iPlayController, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = iPlayController;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0110000_33(boolean z, DuxTextView duxTextView, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = duxTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0110000_33(boolean z, FeedBottomProgressPresenter feedBottomProgressPresenter, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = feedBottomProgressPresenter;
    }
}
