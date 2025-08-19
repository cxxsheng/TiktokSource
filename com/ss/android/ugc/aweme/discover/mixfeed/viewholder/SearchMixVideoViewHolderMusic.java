package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import X.C09CR;
import X.C0Y9S;
import X.C10838045p;
import X.C1167820gO1;
import X.C1181120gjT;
import X.C14HI;
import X.C778560UZf;
import X.C860130Xhw;
import X.C860380XiL;
import X.C861320Xjr;
import X.C865410XqS;
import X.C865420XqT;
import X.C865950XrK;
import X.C870990XzS;
import X.C871930Y2i;
import X.C878690YSi;
import X.C899580ZAr;
import X.InterfaceC868510XvS;
import X.InterfaceC872300Y3t;
import X.InterfaceC872350Y3y;
import X.InterfaceC872790Y5q;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.CardLifeCycle;
import com.ss.android.ugc.aweme.base.experiment.SearchExperienceOptForAlbumCardExperiment;
import com.ss.android.ugc.aweme.base.module.keysegment.SearchKeySegmentBubbleHelper;
import com.ss.android.ugc.aweme.base.module.keysegment.VideoSmartSummaryModule;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.absettings.MixVideoSizeFixForDyLite;
import com.ss.android.ugc.aweme.discover.absettings.SearchTextureViewSizeSettings;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoViewHolderContentOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchRequestLayoutOptimize;
import com.ss.android.ugc.aweme.discover.series.SeriesFilingsExperiment;
import com.ss.android.ugc.aweme.discover.series.SeriesFilingsHolder;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.absettings.SearchPaymentSegmentDistribute;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCardPerformanceOptimize;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import com.ss.android.ugc.aweme.search.performance.async.rv.IAsyncViewHolder;
import com.ss.android.ugc.aweme.search.videoabstractshortanswer.ShortAnswerDescHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchMixVideoViewHolderMusic extends SearchMixVideoViewHolderExperiment1 implements IAsyncViewHolder {
    public static final /* synthetic */ int T7 = 0;
    public View J7;
    public View K7;
    public final DmtTextView L7;
    public final Lazy M7;
    public final Lazy N7;
    public final Lazy O7;
    public boolean P7;
    public final SeriesFilingsHolder Q7;
    public final Lazy R7;
    public final String S7;

    private final SearchKeySegmentBubbleHelper V6() {
        return (SearchKeySegmentBubbleHelper) this.O7.getValue();
    }

    @Override // X.C868340XvB
    public final void d4() {
        if (!SearchMixVideoViewHolderContentOptimize.LIZ()) {
            super.d4();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.InterfaceC887450Yku
    public final IFeedbackEntrance g() {
        return (IFeedbackEntrance) this.R7.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB
    public final void j4() {
        super.j4();
        V6().LJ();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void onResume() {
        this.P7 = true;
        super.onResume();
        this.P7 = false;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void T3() {
        if (this.P7) {
            return;
        }
        if (SearchMixVideoViewHolderContentOptimize.LIZ()) {
            if (!this.b.isMultiImage()) {
                super.T3();
                return;
            }
            return;
        }
        super.T3();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public void g3() {
        if (!SearchMixVideoViewHolderContentOptimize.LIZ() || !this.b.isMultiImage()) {
            super.g3();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.InterfaceC887500Ykz
    public void onViewRecycled() {
        super.onViewRecycled();
        ((QUIManager) this.N7.getValue()).unbind(VideoSmartSummaryModule.class);
        V6().LJ();
        V6().LJI();
    }

    private final void W6() {
        View view = this.J7;
        if (view != null) {
            view.setVisibility(8);
        }
        this.n4.setOutlineProvider(new C10838045p(this.n4.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0705dd)));
        this.n4.setClipToOutline(true);
    }

    private final void T6() {
        String anchorMessage;
        boolean z;
        AnchorInfo anchorInfo;
        Aweme aweme = this.b;
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (anchorMessage = anchorInfo.getAnchorMessage()) == null) {
            anchorMessage = "";
        }
        if (anchorMessage.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View view = this.K7;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = this.K7;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        DmtTextView dmtTextView = this.L7;
        if (dmtTextView != null) {
            dmtTextView.setText(anchorMessage);
        }
        ViewGroup viewGroup = this.v4;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        View view3 = (View) this.s7.getValue();
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void G2() {
        ShortAnswer shortAnswerLIZLLL;
        FragmentActivity activity;
        C899580ZAr value;
        super.G2();
        Aweme aweme = this.b;
        String str = null;
        if (aweme != null) {
            shortAnswerLIZLLL = ShortAnswerDescHelper.LIZLLL(aweme);
        } else {
            shortAnswerLIZLLL = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.og7);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kyh);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._294_res_0x7f0abdbc);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.K5, R.id._296_res_0x7f0abdbe);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        if (shortAnswerLIZLLL != null && shortAnswerLIZLLL.getDisplayType() == 1) {
            View view = this.i;
            if (view != null) {
                view.setVisibility(8);
            }
            ShortAnswer.SaPrefix saPrefix = shortAnswerLIZLLL.getSaPrefix();
            if (saPrefix != null && (saPrefix.getIconUrl().length() > 0 || saPrefix.getText().length() > 0)) {
                if (simpleDraweeView != null) {
                    FrescoHelper.LJIIJ(simpleDraweeView, saPrefix.getIconUrl(), (int) UIUtils.dip2Px(getContext(), 18.0f), (int) UIUtils.dip2Px(getContext(), 18.0f), Bitmap.Config.ARGB_8888, this.S7);
                }
                if (textView != null) {
                    textView.setText(saPrefix.getText());
                }
            } else {
                Fragment fragment = this.O5;
                if (fragment != null && (activity = fragment.getActivity()) != null && (value = ((SearchKeywordViewModel) ViewModelProviders.of(activity).get(SearchKeywordViewModel.class)).Yk1().getValue()) != null) {
                    str = value.LIZ;
                }
                String contentText = shortAnswerLIZLLL.getContentText();
                if (contentText.length() != 0) {
                    str = contentText;
                }
                if (textView2 != null) {
                    textView2.setText(str);
                    textView2.setVisibility(0);
                }
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS58S0100000_21(this, 37));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0170  */
    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void L2() {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic.L2():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e1  */
    @Override // X.C868340XvB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g4() {
        /*
            Method dump skipped, instructions count: 1077
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic.g4():void");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayCompleted(String str) {
        super.onPlayCompleted(str);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.C868340XvB
    public final void LLJJIJIIJIL(C871930Y2i c871930Y2i) {
        super.LLJJIJIIJIL(c871930Y2i);
        if (c871930Y2i.LIZJ == 5) {
            V6().LJIIIZ(c871930Y2i);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPausePlay(String str) {
        super.onPausePlay(str);
        this.Q7.LIZ("pausePlay");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
        super.onPreparePlay(str);
        V6().LJIILIIL();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void H3(Aweme aweme) {
        if (aweme != null && SearchExperienceOptForAlbumCardExperiment.LIZ(aweme)) {
            if (SearchExperienceOptForAlbumCardExperiment.LIZIZ()) {
                i4();
                return;
            }
            C1181120gjT.LIZ("CommonVideo", "[performDoubleTap] ftExperienceOptForAlbumCardDisable");
        }
        super.H3(aweme);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
        LifecycleCoroutineScope lifecycleScope;
        super.onPlaying(str);
        Fragment fragment = this.O5;
        if (fragment != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
            this.Q7.LIZLLL(lifecycleScope);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void i3(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        super.i3(root);
        if (!SearchVideoCardPerformanceOptimize.LIZ()) {
            C1167820gO1 c1167820gO1 = new C1167820gO1(root.getContext());
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.zac);
            viewStub.setLayoutInflater(c1167820gO1);
            viewStub.setLayoutResource(R.layout.__res_0x7f0d1195);
            this.J7 = viewStub.inflate();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        CardLifeCycle cardLifeCycle = (CardLifeCycle) C09CR.LIZ((QUIManager) this.N7.getValue(), CardLifeCycle.class);
        if (cardLifeCycle != null && (qArchLiveData = cardLifeCycle.a) != null) {
            qArchLiveData.setValue(CardLifeCycle.CARD_LIFE_STATE.CARD_ATTACH);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        CardLifeCycle cardLifeCycle = (CardLifeCycle) C09CR.LIZ((QUIManager) this.N7.getValue(), CardLifeCycle.class);
        if (cardLifeCycle != null && (qArchLiveData = cardLifeCycle.a) != null) {
            qArchLiveData.setValue(CardLifeCycle.CARD_LIFE_STATE.CARD_DETACH);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w2(com.ss.android.ugc.aweme.base.model.UrlModel r5) {
        /*
            r4 = this;
            X.1IUN r0 = X.C1IUN.LIZJ
            java.lang.ref.WeakReference r0 = r0.Q()
            if (r0 == 0) goto L40
            java.lang.Object r3 = r0.get()
            android.app.Activity r3 = (android.app.Activity) r3
        Le:
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchTextureViewSizeSettings.LIZIZ
            if (r0 == 0) goto L36
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.b
            boolean r0 = X.C865420XqT.LIZLLL(r0)
            if (r0 == 0) goto L36
            if (r3 == 0) goto L3c
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r4.b
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r4.g
            X.C865420XqT.LIZ(r3, r1, r5, r0)
            r2 = 1
        L24:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r4.b
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r4.g
            boolean r0 = X.C865410XqS.LIZIZ(r3, r1, r5, r0)
            if (r0 == 0) goto L3a
            java.lang.String r1 = "CommonVideo"
            java.lang.String r0 = "[bindCoverViewWithUrlModel] handled. GeneralSearchVideoRatio"
            X.C1181120gjT.LIZLLL(r1, r0)
        L35:
            return
        L36:
            r2 = 0
            if (r3 == 0) goto L3a
            goto L24
        L3a:
            if (r2 != 0) goto L35
        L3c:
            super.w2(r5)
            return
        L40:
            r3 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic.w2(com.ss.android.ugc.aweme.base.model.UrlModel):void");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public final void A6(Aweme aweme, Configuration configuration) {
        int iLIZ;
        int iLIZLLL;
        Context context = getContext();
        if (context == null || aweme == null) {
            return;
        }
        if (MixVideoSizeFixForDyLite.LIZ() && (context instanceof FragmentActivity)) {
            iLIZ = C860130Xhw.LIZ((FragmentActivity) context).Zk1(new ALambdaS546S0200000_21(context, configuration, 49));
        } else {
            iLIZ = C14HI.LIZ(context, configuration);
        }
        if (MixVideoSizeFixForDyLite.LIZ() && (context instanceof FragmentActivity)) {
            iLIZLLL = C860130Xhw.LIZ((FragmentActivity) context).Yk1(new ALambdaS546S0200000_21(context, configuration, 48));
        } else {
            iLIZLLL = C14HI.LIZLLL(context, configuration);
        }
        if (C860380XiL.LIZ()) {
            iLIZLLL = C860380XiL.LIZIZ();
            iLIZ = C860380XiL.LIZJ();
        }
        int[] iArrU6 = U6(UIUtils.dip2Px(context, 16.0f), iLIZ, iLIZLLL, aweme);
        this.n4.getLayoutParams().width = iArrU6[0];
        this.n4.getLayoutParams().height = iArrU6[1];
        this.n4.requestLayout();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayProgressChange(String str, long j, long j2) {
        String nickname;
        User author;
        super.onPlayProgressChange(str, j, j2);
        C870990XzS c870990XzS = this.h7.LJIJ;
        if (c870990XzS != null) {
            c870990XzS.LJ(j, new ALambdaS905S0100000_21(this, 70));
        }
        this.i7.LIZJ(j, new ALambdaS905S0100000_21(this, 71));
        if (SearchPaymentSegmentDistribute.LIZIZ()) {
            C778560UZf c778560UZf = C778560UZf.LIZIZ;
            if (c778560UZf.LIZIZ(this.b, new ALambdaS905S0100000_21(this, 72))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("verifyPaidVideo name:");
                Aweme aweme = this.b;
                if (aweme != null && (author = aweme.getAuthor()) != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                sb.append(nickname);
                sb.append(" position:");
                sb.append(j);
                StringBuilderCache.release(sb);
                c778560UZf.LIZ(this.b, j);
            }
        }
        S6(j, j2);
    }

    @Override // X.C868340XvB
    public final void e5(float f, int i, int i2, KeepSurfaceTextureView keepSurfaceTextureView) {
        if (this.b.getVideo() == null) {
            return;
        }
        if (SearchTextureViewSizeSettings.LIZIZ && C865420XqT.LIZLLL(this.b)) {
            C865420XqT.LJ(f, i, i2, keepSurfaceTextureView, this.b);
        } else if (C865410XqS.LJFF(f, i, i2, keepSurfaceTextureView, this.b)) {
            C1181120gjT.LIZLLL("CommonVideo", "[updateTextureViewSize] handled. GeneralSearchVideoRatio");
        } else {
            C878690YSi.LIZIZ(f, i, i2, keepSurfaceTextureView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int[] U6(float r12, int r13, int r14, com.ss.android.ugc.aweme.feed.model.Aweme r15) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic.U6(float, int, int, com.ss.android.ugc.aweme.feed.model.Aweme):int[]");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void t2(Aweme aweme, List<Comment> list, List<User> list2, InterfaceC868510XvS interfaceC868510XvS) {
        C0Y9S c0y9s;
        SearchCardParams searchCardParams;
        int iLIZ;
        VideoPlayerProgressbar videoPlayerProgressbar;
        AnchorInfo anchorInfo;
        String anchorMessage;
        ViewStub viewStub;
        if (SearchMixVideoViewHolderContentOptimize.LIZ() && aweme != null && !aweme.isMultiImage()) {
            j3(this.itemView);
            C1167820gO1 c1167820gO1 = new C1167820gO1(this.itemView.getContext());
            Aweme aweme2 = this.b;
            if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null && (anchorMessage = anchorInfo.getAnchorMessage()) != null && anchorMessage.length() > 0 && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jrk)) != null) {
                viewStub.setLayoutInflater(c1167820gO1);
                viewStub.setLayoutResource(R.layout.__res_0x7f0d30f5);
                viewStub.inflate();
            }
            ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.b4r);
            if (viewStub2 != null) {
                viewStub2.setLayoutInflater(c1167820gO1);
                viewStub2.setLayoutResource(R.layout.__res_0x7f0d30dd);
                viewStub2.inflate();
            }
            ViewStub viewStub3 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.u6__res_0x7f0a8abd);
            if (viewStub3 != null) {
                viewStub3.setLayoutInflater(c1167820gO1);
                viewStub3.setLayoutResource(R.layout.__res_0x7f0d3114);
                viewStub3.inflate();
            }
            ViewStub viewStub4 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ruv);
            if (viewStub4 != null) {
                viewStub4.setLayoutInflater(c1167820gO1);
                viewStub4.setLayoutResource(R.layout.__res_0x7f0d310c);
                viewStub4.inflate();
            }
            ViewStub viewStub5 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.u2r);
            if (viewStub5 != null) {
                viewStub5.setLayoutInflater(c1167820gO1);
                viewStub5.setLayoutResource(R.layout.__res_0x7f0d3113);
                viewStub5.inflate();
            }
            if (this.K7 == null) {
                this.K7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jrj);
            }
            if (this.t4 == null) {
                VideoPlayerProgressbar videoPlayerProgressbar2 = (VideoPlayerProgressbar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4hu_res_0x7f0ac5e5);
                this.t4 = videoPlayerProgressbar2;
                if (videoPlayerProgressbar2 != null) {
                    videoPlayerProgressbar2.setPlayVideoHelper(this.U4);
                }
                if (SearchRequestLayoutOptimize.LIZ() && (videoPlayerProgressbar = this.t4) != null) {
                    videoPlayerProgressbar.setUpdateProgressInterval(1000L);
                }
            }
        }
        super.t2(aweme, list, list2, interfaceC868510XvS);
        I5();
        SearchKeySegmentBubbleHelper searchKeySegmentBubbleHelperV6 = V6();
        searchKeySegmentBubbleHelperV6.b = this.b;
        searchKeySegmentBubbleHelperV6.c = LJJJIL();
        searchKeySegmentBubbleHelperV6.e = this.t4;
        searchKeySegmentBubbleHelperV6.d = this.U4;
        searchKeySegmentBubbleHelperV6.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n4, R.id.u2k);
        searchKeySegmentBubbleHelperV6.g = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n4, R.id._4f4_res_0x7f0ac59d);
        searchKeySegmentBubbleHelperV6.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n4, R.id._4f3_res_0x7f0ac59c);
        searchKeySegmentBubbleHelperV6.i = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.n4, R.id._4f5_res_0x7f0ac59e);
        searchKeySegmentBubbleHelperV6.l = new ALambdaS852S0100000_21(this, 446);
        searchKeySegmentBubbleHelperV6.j = new ALambdaS852S0100000_21(this, 447);
        searchKeySegmentBubbleHelperV6.k = new ALambdaS852S0100000_21(this, 448);
        searchKeySegmentBubbleHelperV6.n = false;
        searchKeySegmentBubbleHelperV6.LJIIIIZZ();
        Context context = getContext();
        if (context != null) {
            ((QUIManager) this.N7.getValue()).init((QUIModule) new VideoSmartSummaryModule((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xic)), context, true);
        }
        C865950XrK c865950XrK = this.J5;
        if (c865950XrK != null && (searchCardParams = c865950XrK.LIZJ) != null) {
            searchCardParams.f8618t.LIZ.clear();
            searchCardParams.LJI(this.b);
            searchCardParams.P = new ALambdaS852S0100000_21(this, 443);
            searchCardParams.R = new ALambdaS852S0100000_21(this, 444);
            C865950XrK c865950XrK2 = this.J5;
            if (c865950XrK2 != null) {
                iLIZ = c865950XrK2.LIZ();
            } else {
                iLIZ = 0;
            }
            searchCardParams.p = iLIZ;
            SearchKeySegmentBubbleHelper searchKeySegmentBubbleHelperV62 = V6();
            searchKeySegmentBubbleHelperV62.f8624m = new ALambdaS852S0100000_21(this, 445);
            searchCardParams.Q = searchKeySegmentBubbleHelperV62;
            searchCardParams.LJII(LJJJIL());
            ((QUIManager) this.N7.getValue()).bind(VideoSmartSummaryModule.class, searchCardParams);
        }
        if (SeriesFilingsExperiment.LIZ()) {
            final ALambdaS905S0100000_21 aLambdaS905S0100000_21 = new ALambdaS905S0100000_21(this, 69);
            if (aweme != null && aweme.isBrief) {
                C861320Xjr c861320Xjr = (C861320Xjr) this.U6.getValue();
                if (c861320Xjr != null && (c0y9s = c861320Xjr.a) != null) {
                    View itemView = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    c0y9s.LIZJ(itemView, new InterfaceC872350Y3y<Aweme>() { // from class: X.0Xjw
                        @Override // X.InterfaceC872350Y3y
                        public final void LJI(Aweme data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            aLambdaS905S0100000_21.invoke(data);
                        }
                    }, aweme.fp);
                    return;
                }
                return;
            }
            aLambdaS905S0100000_21.invoke(aweme);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMixVideoViewHolderMusic(FollowFeedLayout view, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, InterfaceC872790Y5q interfaceC872790Y5q, SearchRecomWordModel searchRecomWordModel) {
        super(view, interfaceC872300Y3t, a0Var, interfaceC872790Y5q, searchRecomWordModel);
        Intrinsics.checkNotNullParameter(view, "view");
        this.L7 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jri);
        this.M7 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 449));
        this.N7 = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(274));
        this.O7 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 450));
        if (!SearchMixVideoViewHolderContentOptimize.LIZ()) {
            this.K7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jrj);
        }
        this.Q7 = new SeriesFilingsHolder();
        this.R7 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 451));
        this.S7 = "VideoCardBottomAvatar";
    }
}
