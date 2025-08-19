package com.ss.android.ugc.aweme.detail.ui;

import X.C1404830mYI;
import X.C1672040tVH;
import X.C16EO;
import X.C923530a20;
import X.InterfaceC1992507kW;
import Y.ACListenerS70S0100000_33;
import Y.AContinuationS678S0100000_33;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.views.DmtGradientDrawableTextView;

/* loaded from: classes28.dex */
public class OftenWatchInfoViewHolder extends BaseFeedViewHolder {
    public static final int s = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 100.0f);
    public final BaseFeedPageParams h;
    public SmartAvatarBorderView i;
    public TextView j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f9331m;
    public DmtGradientDrawableTextView n;
    public Aweme o;
    public final Context p;
    public View q;
    public TextView r;

    @Override // X.InterfaceC1654930t3g
    public final void doAdaptation() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        return 5000;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 6;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPause() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResume() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        return this.p;
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        Task.delay(200L).continueWith(new AContinuationS678S0100000_33(this, 1), Task.UI_THREAD_EXECUTOR);
    }

    public final void LJIILIIL(boolean z) {
        String str;
        if (z) {
            str = "click_homepage_card_button";
        } else {
            str = "click_homepage_card_head";
        }
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        enterPersonalDetailEvent.LJJJJLL(this.h.LIZLLL(), this.o);
        String strLIZIZ = this.h.LIZIZ();
        enterPersonalDetailEvent.LIZJ = strLIZIZ;
        enterPersonalDetailEvent.LLIIJI = strLIZIZ;
        enterPersonalDetailEvent.LJJJJIZL(str);
        enterPersonalDetailEvent.LJ("author_id", C16EO.LIZJ(this.o), InterfaceC1992507kW.LIZ);
        enterPersonalDetailEvent.post();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gotoProfilePage => enterMethod = ");
        sb.append(str);
        CrashlyticsWrapper.log(4, "OftenWatchInfoViewHolder", StringBuilderCache.release(sb));
        int iHashCode = this.p.hashCode();
        this.h.getClass();
        C1672040tVH c1672040tVH = new C1672040tVH(iHashCode, 0);
        if (!TextUtils.isEmpty(str)) {
            c1672040tVH.LIZJ = str;
        }
        C1404830mYI c1404830mYI = new C1404830mYI(this.h.LIZIZ(), false);
        this.h.getClass();
        C923530a20.LIZ(c1404830mYI, c1672040tVH);
    }

    public OftenWatchInfoViewHolder(VideoViewHolderProducerParams videoViewHolderProducerParams) {
        this.h = videoViewHolderProducerParams.LJI;
        Context context = videoViewHolderProducerParams.LIZ.getContext();
        this.p = context;
        View view = videoViewHolderProducerParams.LIZ;
        SmartAvatarBorderView smartAvatarBorderView = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar);
        this.i = smartAvatarBorderView;
        smartAvatarBorderView.setBorderColor(R.color.ConstTextInverse);
        this.i.setBorderWidth((int) UIUtils.dip2Px(view.getContext(), 1.5f));
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._w_res_0x7f0a0691);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.desc);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_o_res_0x7f0a1307);
        this.f9331m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b8t);
        this.n = (DmtGradientDrawableTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.button);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0kv_res_0x7f0aad1b);
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0kt_res_0x7f0aad19);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new ACListenerS70S0100000_33(this, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.n, new ACListenerS70S0100000_33(this, 2));
        this.n.setCornerRadius(UIUtils.dip2Px(context, 8.0f));
        int screenHeight = (int) (UIUtils.getScreenHeight(view.getContext()) * 0.25f);
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = screenHeight;
            this.i.requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0130  */
    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.Aweme r10) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.ui.OftenWatchInfoViewHolder.bind(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
