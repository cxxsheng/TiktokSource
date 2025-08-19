package com.ss.android.ugc.aweme.im.sdk.chat.rips.title.half;

import X.C1435805cv;
import X.C1740710vI2;
import X.InterfaceC1728110uxi;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.title.ConsultTitleUI;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class HalfConsultTitleUI extends ConsultTitleUI {
    public AutoRTLImageView rightMoreView;
    public final IMConsultSessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.title.ConsultTitleUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.title.ConsultTitleUI
    public void clickLeft() {
        RipsChatRoomFragment ripsChatRoomFragment;
        LifecycleOwner lifecycleOwner = getLifecycleOwner();
        if ((lifecycleOwner instanceof RipsChatRoomFragment) && (ripsChatRoomFragment = (RipsChatRoomFragment) lifecycleOwner) != null) {
            ripsChatRoomFragment.w(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HalfConsultTitleUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo");
        this.sessionInfo = (IMConsultSessionInfo) obj;
    }

    private final void initListener(ImTextTitleBar imTextTitleBar) {
        ViewGroup rightView = imTextTitleBar.getRightView();
        if (rightView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rightView, null);
        }
        View rightIconView = imTextTitleBar.getRightIconView();
        if (rightIconView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rightIconView, new ACListenerS40S0100000_2(this, 2677));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.title.ConsultTitleUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        if (this.sessionInfo.getShowBackIcon()) {
            getTitleBar().setLeftIcon(R.drawable.__res_0x7f0873d2);
            C1435805cv.LIZJ(getTitleBar().getLeftView(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a8f));
        } else {
            View leftView = getTitleBar().getLeftView();
            if (leftView != null) {
                leftView.setVisibility(8);
            }
        }
        getTitleBar().setRightIcon(R.drawable.im_half_chat_title_close);
        addMoreView(getTitleBar());
        initListener(getTitleBar());
        C1435805cv.LIZJ(getTitleBar().getRightIconView(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d12));
        C1435805cv.LIZJ(getTitleBar().getRightView(), "");
    }

    private final void addMoreView(ImTextTitleBar imTextTitleBar) {
        AutoRTLImageView autoRTLImageView = this.rightMoreView;
        if (autoRTLImageView == null) {
            AutoRTLImageView autoRTLImageView2 = new AutoRTLImageView(getRootView().getContext(), null);
            this.rightMoreView = autoRTLImageView2;
            autoRTLImageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) UIUtils.dip2Px(getRootView().getContext(), 24.0f), (int) UIUtils.dip2Px(getRootView().getContext(), 24.0f));
            layoutParams.rightMargin = (int) UIUtils.dip2Px(getRootView().getContext(), 16.0f);
            layoutParams.setMarginEnd((int) UIUtils.dip2Px(getRootView().getContext(), 16.0f));
            ViewGroup rightView = imTextTitleBar.getRightView();
            if (rightView != null) {
                rightView.addView(this.rightMoreView, 0);
            }
            AutoRTLImageView autoRTLImageView3 = this.rightMoreView;
            if (autoRTLImageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoRTLImageView3, layoutParams);
            }
            ViewGroup rightView2 = imTextTitleBar.getRightView();
            if (rightView2 != null) {
                rightView2.setVisibility(0);
            }
        } else {
            autoRTLImageView.setVisibility(0);
        }
        imTextTitleBar.setTitleLayoutWidth(0.55f);
        AutoRTLImageView autoRTLImageView4 = this.rightMoreView;
        if (autoRTLImageView4 != null) {
            autoRTLImageView4.setContentDescription(getRootView().getContext().getResources().getString(R.string.__res_0x7f1144ab));
        }
        AutoRTLImageView autoRTLImageView5 = this.rightMoreView;
        if (autoRTLImageView5 != null) {
            autoRTLImageView5.setImageDrawable(getRootView().getContext().getResources().getDrawable(R.drawable.im_title_bar_right_detail_icon_more));
        }
        AutoRTLImageView autoRTLImageView6 = this.rightMoreView;
        if (autoRTLImageView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView6, new ACListenerS42S0100000_4(this, 357));
        }
    }
}
