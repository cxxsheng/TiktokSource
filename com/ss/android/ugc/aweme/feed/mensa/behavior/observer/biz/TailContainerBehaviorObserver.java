package com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz;

import X.C1025120cfr;
import X.C1241470iIo;
import X.C1975307hk;
import X.C19RT;
import X.C19SI;
import X.C19SK;
import X.C19TB;
import X.C20224513y4;
import X.C951690alQ;
import android.text.Layout;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.desc.ui.FeedLongDescAnimator;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.preload.SingleColumnFeedPreloadOptAB;
import com.ss.android.ugc.aweme.feed.experiment.FeedEnterDetailPageCoverAllExperiment;
import com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TailContainerBehaviorObserver;
import com.ss.android.ugc.aweme.feed.mensa.external.MensaCommonHelper;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaFunctionType;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.relatedvideo.RelatedVideoSmartClientModel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS68S0001000_19;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class TailContainerBehaviorObserver extends C19TB {
    public static final TailContainerBehaviorObserver LIZ = new TailContainerBehaviorObserver();

    @Override // X.C19TB
    public final void LJIIJ(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        LJIIJJI(mContext);
    }

    @Override // X.C19TB
    public final void LIZLLL(final MensaContext mContext) {
        final ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        ScrollMentionTextView scrollMentionTextView = C19RT.LJFF(mContext).LIZ;
        if (scrollMentionTextView == null || (viewGroup = C19RT.LJFF(mContext).LJIIJ) == null) {
            return;
        }
        TimonTransmit.android_view_View_post(scrollMentionTextView, new Runnable() { // from class: X.19Sn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TailContainerBehaviorObserver tailContainerBehaviorObserver = TailContainerBehaviorObserver.LIZ;
                ViewGroup viewGroup2 = viewGroup;
                MensaContext mensaContext = mContext;
                tailContainerBehaviorObserver.getClass();
                TailContainerBehaviorObserver.LJIILJJIL(viewGroup2, false, mensaContext, false);
            }
        });
    }

    @Override // X.C19TB
    public final void LJI(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        ViewGroup viewGroup = C19RT.LJFF(mContext).LJIIJ;
        if (viewGroup == null) {
            return;
        }
        LJIILJJIL(viewGroup, true, mContext, false);
    }

    @Override // X.C19TB
    public final void LJII(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        ViewGroup viewGroup = C19RT.LJFF(mContext).LJIIJ;
        if (viewGroup == null) {
            return;
        }
        LJIILJJIL(viewGroup, true, mContext, true);
    }

    @Override // X.C19TB
    public final void LJFF(final MensaContext mContext) {
        final TextView textView;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        ScrollMentionTextView scrollMentionTextView = C19RT.LJFF(mContext).LIZ;
        if (scrollMentionTextView == null || (textView = C19RT.LJFF(mContext).LIZJ) == null) {
            return;
        }
        try {
            TimonTransmit.android_view_View_post(scrollMentionTextView, new Runnable() { // from class: X.19SX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TailContainerBehaviorObserver.LIZ.LJIILL(textView, mContext);
                    ViewGroup viewGroup = C19RT.LJFF(mContext).LIZLLL;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.men1.beh.ob.biz.tai", "oasunb", "java/lang/Exception", ProfileManager.VERSION);
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.19SY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TailContainerBehaviorObserver.LIZ.LJIILL(textView, mContext);
                    ViewGroup viewGroup = C19RT.LJFF(mContext).LIZLLL;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                }
            });
        }
    }

    @Override // X.C19TB
    public final void LJIIJJI(final MensaContext mContext) {
        final ViewGroup viewGroup;
        final ViewGroup viewGroup2;
        final ViewGroup viewGroup3;
        int iRoundToInt;
        String eventType;
        C1025120cfr c1025120cfr;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        VideoItemParams videoItemParams;
        Aweme aweme;
        RelatedVideoSmartClientModel relatedVideoSmartClientModel;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        final TextView textView = C19RT.LJFF(mContext).LIZJ;
        if (textView == null || (viewGroup = C19RT.LJFF(mContext).LIZLLL) == null || (viewGroup2 = C19RT.LJFF(mContext).LJIIJ) == null || (viewGroup3 = C19RT.LJFF(mContext).LJII) == null) {
            return;
        }
        boolean z = true;
        if (!mContext.getMParams().LJJ) {
            TimonTransmit.android_view_View_post(viewGroup3, new Runnable() { // from class: X.0UZJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    viewGroup3.setVisibility(8);
                }
            });
        } else {
            if (mContext.getMParams().LJIJJLI) {
                iRoundToInt = 0;
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            viewGroup3.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), iRoundToInt, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (mContext.getMParams().LJIJJLI) {
                LayoutParamExtensionsKt.LJFF(viewGroup3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                LayoutParamExtensionsKt.LJFF(viewGroup3, 0);
            }
            TimonTransmit.android_view_View_post(viewGroup3, new Runnable() { // from class: X.0UZK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    viewGroup3.setVisibility(0);
                }
            });
        }
        String strLJ = C19RT.LJ(mContext);
        Aweme awemeLIZIZ = C19RT.LIZIZ(mContext);
        if (awemeLIZIZ != null) {
            if (!FeedEnterDetailPageCoverAllExperiment.LIZJ(awemeLIZIZ, strLJ) && !C19SK.LIZ(awemeLIZIZ, strLJ) && !DppAIPanelExp.LIZ(awemeLIZIZ, strLJ)) {
                z = false;
            }
            if (!mContext.getMParams().LJIJJLI && !z) {
                TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.07lw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        textView.setVisibility(8);
                        viewGroup.setVisibility(8);
                    }
                });
            } else if (!Intrinsics.areEqual(C19RT.LJ(mContext), "related_video_page") || mContext.getMParams().LJIJ > mContext.getMParams().LJIJI) {
                if (C1975307hk.LIZ() && (videoItemParams = mContext.getMParams().LIZJ) != null && (aweme = videoItemParams.getAweme()) != null && (relatedVideoSmartClientModel = aweme.mRelatedVideoSmartClientModel) != null) {
                    relatedVideoSmartClientModel.LJFF();
                }
                VideoItemParams videoItemParams2 = mContext.getMParams().LIZJ;
                if (videoItemParams2 != null) {
                    eventType = videoItemParams2.getEventType();
                } else {
                    eventType = null;
                }
                if (SingleColumnFeedPreloadOptAB.LIZ(eventType)) {
                    VideoItemParams videoItemParams3 = mContext.getMParams().LIZJ;
                    if (videoItemParams3 != null) {
                        c1025120cfr = videoItemParams3.feedItemFragment;
                    } else {
                        c1025120cfr = null;
                    }
                    ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c1025120cfr, null, true);
                    if (viewModelProviderLIZ != null && (feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class)) != null && (qLiveData = feedItemFragmentVM.V) != null) {
                        qLiveData.setValue(Boolean.TRUE);
                    }
                }
                TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.19Sg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        textView.setVisibility(0);
                        mContext.getMParams().LJIL = true;
                        viewGroup.setVisibility(4);
                    }
                });
                C20224513y4.LIZ(MensaFunctionType.MORE, mContext.getMParams().LJJJIL);
            }
        }
        ScrollMentionTextView scrollMentionTextView = C19RT.LJFF(mContext).LIZ;
        if (scrollMentionTextView != null) {
            TimonTransmit.android_view_View_post(scrollMentionTextView, new Runnable() { // from class: X.19Se
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TailContainerBehaviorObserver tailContainerBehaviorObserver = TailContainerBehaviorObserver.LIZ;
                    ViewGroup viewGroup4 = viewGroup2;
                    MensaContext mensaContext = mContext;
                    tailContainerBehaviorObserver.getClass();
                    TailContainerBehaviorObserver.LJIILJJIL(viewGroup4, false, mensaContext, false);
                    if (mContext.getMParams().LJIL) {
                        viewGroup.setVisibility(0);
                    }
                }
            });
        }
    }

    public final void LJIILL(TextView textView, MensaContext mensaContext) {
        if (!mensaContext.getMParams().LJIJJLI) {
            return;
        }
        CharSequence charSequence = mensaContext.getMParams().LJJIIZ;
        if (charSequence != null) {
            textView.setText(charSequence);
        }
        if (mensaContext.getMParams().LJJJLZIJ) {
            textView.setPadding(0, 0, 0, 0);
        }
    }

    public static void LJIILJJIL(final ViewGroup viewGroup, boolean z, MensaContext mensaContext, boolean z2) {
        boolean z3;
        boolean z4;
        FrameLayout.LayoutParams layoutParams;
        int iRoundToInt;
        int iRoundToInt2;
        boolean z5;
        int iRoundToInt3;
        FrameLayout.LayoutParams layoutParams2;
        String strLJ = C19RT.LJ(mensaContext);
        Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
        if (awemeLIZIZ == null) {
            return;
        }
        if (!FeedEnterDetailPageCoverAllExperiment.LIZJ(awemeLIZIZ, strLJ) && !C19SK.LIZ(awemeLIZIZ, strLJ) && !DppAIPanelExp.LIZ(awemeLIZIZ, strLJ)) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!mensaContext.getMParams().LJIJJLI && !mensaContext.getMParams().LJJ && !z3) {
            return;
        }
        if (z) {
            FeedLongDescAnimator.LIZJ(FeedLongDescAnimator.INSTANCE, viewGroup, new ALambdaS875S0100000_44(viewGroup, 314));
        } else {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0UZE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    viewGroup.setVisibility(0);
                }
            });
        }
        ScrollMentionTextView scrollMentionTextView = C19RT.LJFF(mensaContext).LIZ;
        if (scrollMentionTextView == null) {
            C1241470iIo.LIZIZ(mensaContext, "adjustTogglePositionIfNeeded but descView is null", false);
            return;
        }
        int iLIZLLL = C19SI.LIZLLL(mensaContext);
        ALambdaS68S0001000_19 aLambdaS68S0001000_19 = new ALambdaS68S0001000_19(iLIZLLL, 1);
        Layout layoutLJ = C19SI.LJ(mensaContext, "adjustTogglePositionIfNeeded", scrollMentionTextView, scrollMentionTextView.getText());
        CharSequence text = scrollMentionTextView.getText();
        if (text != null && text.length() != 0) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (z4) {
            if (mensaContext.getMParams().LJJ) {
                ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                    layoutParams2.setMarginStart(0);
                    layoutParams2.gravity = 8388691;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams2);
                } else {
                    return;
                }
            }
            if (!z3) {
                return;
            }
        }
        int lineCount = layoutLJ.getLineCount() - 1;
        if (lineCount < 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams4 = viewGroup.getLayoutParams();
        if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
            layoutParams.setMarginStart(0);
            layoutParams.gravity = 8388693;
            MensaCommonHelper mensaCommonHelper = MensaCommonHelper.LIZ;
            MensaParams mParams = mensaContext.getMParams();
            mensaCommonHelper.getClass();
            float f = 4;
            int iLIZLLL2 = MensaCommonHelper.LIZLLL(mParams, true, null) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float fLIZIZ = FeedDescExternalKt.LIZIZ(layoutLJ, lineCount, aLambdaS68S0001000_19);
            int iLJFF = FeedDescExternalKt.LJFF(iLIZLLL - fLIZIZ);
            if (!z2) {
                if (mensaContext.getMParams().LJIIIIZZ() && layoutLJ.getLineCount() <= mensaContext.getMParams().LIZJ()) {
                    if (mensaContext.getMParams().LJIJJ < layoutLJ.getLineCount()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    int iLJI = MensaCommonHelper.LJI(mensaContext, scrollMentionTextView, z5) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    CharSequence text2 = scrollMentionTextView.getText();
                    if (text2 != null && text2.length() != 0 && scrollMentionTextView.getText().charAt(scrollMentionTextView.length() - 1) == '\n') {
                        layoutParams.gravity = 8388691;
                    } else if (iLJFF >= iLJI) {
                        if (mensaContext.getMParams().LJJ) {
                            iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        } else {
                            iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                        int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(fLIZIZ) + iRoundToInt3;
                        if (iRoundToInt4 > 0) {
                            layoutParams.gravity = 8388691;
                            layoutParams.setMarginStart(iRoundToInt4);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                    return;
                }
                if (mensaContext.getMParams().LJ() && layoutLJ.getLineCount() <= mensaContext.getMParams().LIZJ()) {
                    CharSequence text3 = scrollMentionTextView.getText();
                    if (text3 != null && text3.length() != 0 && scrollMentionTextView.getText().charAt(scrollMentionTextView.length() - 1) == '\n') {
                        layoutParams.gravity = 8388691;
                    } else if (iLJFF >= iLIZLLL2) {
                        if (mensaContext.getMParams().LJJ) {
                            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        } else {
                            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                        int iRoundToInt5 = MathKt__MathJVMKt.roundToInt(fLIZIZ) + iRoundToInt2;
                        layoutParams.gravity = 8388691;
                        layoutParams.setMarginStart(iRoundToInt5);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                    return;
                }
                if (mensaContext.getMParams().LJJ && layoutLJ.getLineCount() <= mensaContext.getMParams().LIZJ()) {
                    CharSequence text4 = scrollMentionTextView.getText();
                    if (text4 != null && text4.length() != 0 && scrollMentionTextView.getText().charAt(scrollMentionTextView.length() - 1) == '\n') {
                        layoutParams.gravity = 8388691;
                    } else if (iLJFF >= iLIZLLL2) {
                        int iRoundToInt6 = MathKt__MathJVMKt.roundToInt(fLIZIZ) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams.gravity = 8388691;
                        layoutParams.setMarginStart(iRoundToInt6);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                    return;
                }
            }
            CharSequence text5 = scrollMentionTextView.getText();
            if (text5 != null && text5.length() != 0 && scrollMentionTextView.getText().charAt(scrollMentionTextView.length() - 1) == '\n') {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                return;
            }
            if (z2 && mensaContext.getMParams().LJIIZILJ) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                return;
            }
            if (iLJFF > iLIZLLL2 && (iRoundToInt = MathKt__MathJVMKt.roundToInt(fLIZIZ) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) > 0) {
                layoutParams.gravity = 8388691;
                layoutParams.setMarginStart(iRoundToInt);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        }
    }
}
