package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import X.C1140280ffb;
import X.C1174004bn;
import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.text.SpannableStringBuilder;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletGoldTaskViewModel;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class GoldTaskSeriesIaaBottomActionDelegate extends SeriesIaaBottomActionDelegate {
    public PlayletGoldTaskViewModel LJIIL;
    public boolean LJIILIIL;
    public DuxTextView LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LIZ() {
        this.LJIILIIL = false;
        this.LJIIL = null;
        this.LJIILJJIL = null;
        super.LIZ();
    }

    public final void LJJI() {
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        String str;
        Context context;
        DuxTextView duxTextView;
        SpannableStringBuilder spannableStringBuilderYk1;
        String str2 = "看广告解锁本集";
        if (this.LJIILIIL && LJIIIZ() == CeButtonStatus.EMPHASIZE) {
            QContext qContext = this.LJFF;
            if (qContext != null && (context = qContext.context()) != null && (duxTextView = this.LJIILJJIL) != null) {
                PlayletGoldTaskViewModel playletGoldTaskViewModel = this.LJIIL;
                if (playletGoldTaskViewModel != null) {
                    spannableStringBuilderYk1 = playletGoldTaskViewModel.Yk1(context, "看广告解锁本集");
                } else {
                    spannableStringBuilderYk1 = null;
                }
                duxTextView.setText(spannableStringBuilderYk1);
                return;
            }
            return;
        }
        DuxTextView duxTextView2 = this.LJIILJJIL;
        if (duxTextView2 == null) {
            return;
        }
        Aweme aweme = this.LIZLLL;
        if (aweme != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (list = entertainmentUIConfig.flowBottomButtons) != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (str = entertainmentButtonInfo.text) != null) {
            str2 = str;
        }
        duxTextView2.setText(str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoldTaskSeriesIaaBottomActionDelegate(IFeedBottomBtnAbility feedBottomBtnAbility) {
        super(feedBottomBtnAbility);
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJ(DuxTextView duxTextView) {
        this.LJIILJJIL = duxTextView;
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus = this.LJIIIZ;
        if ((seriesIaaBottomActionDelegateStatus == SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT || seriesIaaBottomActionDelegateStatus == SeriesIaaBottomActionDelegateStatus.PREVIEW_CURRENT_HIGHLIGHT) && duxTextView != null) {
            LJJI();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS37S0200000_24(this, duxTextView, 67));
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.SeriesIaaBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILL(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        MutableLiveData<C1140280ffb> mutableLiveData;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LJIILL(qContext, videoItemParams, aweme);
        PlayletGoldTaskViewModel playletGoldTaskViewModel = (PlayletGoldTaskViewModel) ViewModelProviders.of(qContext.activity()).get(PlayletGoldTaskViewModel.class);
        this.LJIIL = playletGoldTaskViewModel;
        if (playletGoldTaskViewModel != null && (mutableLiveData = playletGoldTaskViewModel.a) != null) {
            mutableLiveData.observe(qContext.lifecycleOwner(), new C1174004bn(new ALambdaS917S0100000_33(this, 509)));
        }
    }
}
