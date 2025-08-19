package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.bottom;

import X.C1225190hsY;
import X.C21620319cc;
import X.C21629419e5;
import X.C2369521HiV;
import X.InterfaceC2238708j8;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AObserverS254S0100000_24;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.log.AdDPPLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdDPPLogService;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module.actions.DPPC2FeedActionIconHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.LongTouchListener;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.metrics.ClickMoreButtonEvent;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class DPPBottomSharePresenter extends C1225190hsY {
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public View f9868t;
    public ImageView u;
    public TextView v;

    public final void LJJJLL() {
        FragmentActivity activity;
        DetailPagePanelParams detailPagePanelParams;
        Aweme aweme;
        String from;
        IAdDPPLogService iAdDPPLogServiceLJ;
        Fragment fragmentLJJJJLL = LJJJJLL();
        if (fragmentLJJJJLL != null && (activity = fragmentLJJJJLL.getActivity()) != null && (detailPagePanelParams = this.q) != null && (aweme = detailPagePanelParams.getAweme()) != null) {
            if (aweme.isPaidLiveVideo()) {
                DmtToast.makeNeutralToast(activity, R.string.__res_0x7f111c2e).show();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("event_type", detailPagePanelParams.getEventType());
            bundle.putString("enter_method", detailPagePanelParams.c);
            FeedParam feedParamLJJ = detailPagePanelParams.LJJ();
            String str = "";
            if (feedParamLJJ == null || (from = feedParamLJJ.getFrom()) == null) {
                from = "";
            }
            bundle.putString("from", from);
            bundle.putInt("share_aweme_dialog_style", 0);
            ShareService shareService = ShareProxyService.shareService();
            InterfaceC2238708j8<C21629419e5> mOnInternalEventListener = detailPagePanelParams.mOnInternalEventListener;
            Intrinsics.checkNotNullExpressionValue(mOnInternalEventListener, "mOnInternalEventListener");
            shareService.shareAweme(activity, fragmentLJJJJLL, aweme, false, mOnInternalEventListener, bundle);
            Aweme aweme2 = detailPagePanelParams.getAweme();
            if (aweme2 != null) {
                ClickMoreButtonEvent clickMoreButtonEvent = new ClickMoreButtonEvent();
                String eventType = detailPagePanelParams.getEventType();
                if (eventType == null) {
                    eventType = "";
                }
                clickMoreButtonEvent.LIZJ = eventType;
                clickMoreButtonEvent.LJJLIIIJJIZ = detailPagePanelParams.c;
                clickMoreButtonEvent.LJJJJIZL(aweme2);
                String authorUid = aweme2.getAuthorUid();
                if (authorUid == null) {
                    authorUid = "";
                }
                clickMoreButtonEvent.LJJJJZ = authorUid;
                String aid = aweme2.getAid();
                if (aid != null) {
                    str = aid;
                }
                clickMoreButtonEvent.LJJIIJZLJL = str;
                clickMoreButtonEvent.post();
            }
            if (aweme.isAd()) {
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdDPPLogService.class, false);
                if (serviceFromMap != null) {
                    iAdDPPLogServiceLJ = (IAdDPPLogService) serviceFromMap;
                } else {
                    iAdDPPLogServiceLJ = AdDPPLogService.LJ();
                }
                iAdDPPLogServiceLJ.LIZJ(aweme, detailPagePanelParams.getEventType());
            }
        }
    }

    public DPPBottomSharePresenter(boolean z) {
        this.s = z;
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        ImageView imageView;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<CharSequence> qLiveData;
        CharSequence value;
        QLiveData<CharSequence> qLiveData2;
        super.LJJJJJL(qModel);
        this.f9868t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.oa3);
        this.u = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.mu_);
        this.v = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._142_res_0x7f0ab6a1);
        ImageView imageView2 = this.u;
        if (imageView2 != null) {
            imageView2.setImageTintList(ColorStateList.valueOf(C2369521HiV.LIZ.LIZ()));
        }
        TextView textView = this.v;
        if (textView != null) {
            textView.setTextColor(C2369521HiV.LIZ.getTextColor());
        }
        if (this.s) {
            View view = this.f9868t;
            if (view != null) {
                ViewExKt.updateLayout(view, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 43, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        } else if (C21620319cc.LIZIZ.LIZIZ() == FeedFontMode.SCALE_100) {
            TextView textView2 = this.v;
            if (textView2 != null) {
                ViewExKt.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView2);
            }
        } else {
            TextView textView3 = this.v;
            if (textView3 != null) {
                ViewExKt.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView3);
            }
        }
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        if ((c21620319cc.LIZIZ() == FeedFontMode.SCALE_115 || c21620319cc.LIZIZ() == FeedFontMode.SCALE_130) && (imageView = this.u) != null) {
            ViewExKt.updateLayout(imageView, DPPC2FeedActionIconHelper.LIZLLL(), DPPC2FeedActionIconHelper.LIZLLL());
        }
        TextView textView4 = this.v;
        if (textView4 != null) {
            textView4.setTextSize(11.0f);
        }
        ImageView imageView3 = this.u;
        if (imageView3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView3, new LongTouchListener(imageView3, UserPublishActiveness.INVALID_VALUE, true, AFLambdaS356S0000000_4.get$arr$(292)));
        }
        ImageView imageView4 = this.u;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS40S0100000_2(this, 2072));
        }
        View view2 = this.f9868t;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(view2, this, 520));
        }
        TextView textView5 = this.v;
        if (textView5 != null) {
            FeedItemFragmentVM feedItemFragmentVM2 = this.r;
            if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.F4) != null) {
                value = qLiveData2.getValue();
            } else {
                value = null;
            }
            textView5.setText(value);
        }
        Fragment fragmentLJJJJLL = LJJJJLL();
        if (fragmentLJJJJLL != null && (feedItemFragmentVM = this.r) != null && (qLiveData = feedItemFragmentVM.F4) != null) {
            qLiveData.observe(fragmentLJJJJLL, new AObserverS254S0100000_24(this, 4));
        }
    }
}
