package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import X.InterfaceC1728110uxi;
import X.InterfaceC1754250vds;
import X.InterfaceC2276871DxS;
import X.InterpolatorC827910WTa;
import Y.ACListenerS61S0100000_24;
import Y.ASListenerS24S0100000_36;
import Y.ATListenerS642S0100000_36;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ServiceTabListUI extends SessionListUI implements InterfaceC2276871DxS {
    public View goToChatBtn;
    public ImageView goToChatBtnImg;
    public TextView goToChatBtnText;
    public ViewStub goToChatViewStub;
    public boolean isAlive;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, X.InterfaceC2276871DxS
    public String scopeName() {
        return "101";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onPause() {
        super.onPause();
        this.isAlive = false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        this.isAlive = true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public SessionListLogic provideLogic() {
        return new ServiceTabListLogic(getInjectionAware());
    }

    public final void hideGoToChatButton() {
        View view;
        View view2 = this.goToChatBtn;
        if (view2 != null && view2.getVisibility() == 0 && (view = this.goToChatBtn) != null) {
            view.setVisibility(8);
        }
    }

    public final void restoreBtnColor() {
        TextView textView = this.goToChatBtnText;
        if (textView != null) {
            textView.setAlpha(1.0f);
        }
        ImageView imageView = this.goToChatBtnImg;
        if (imageView != null) {
            imageView.setAlpha(1.0f);
        }
    }

    public final void setBtnPressColor() {
        TextView textView = this.goToChatBtnText;
        if (textView != null) {
            textView.setAlpha(0.75f);
        }
        ImageView imageView = this.goToChatBtnImg;
        if (imageView != null) {
            imageView.setAlpha(0.75f);
        }
    }

    public final void showGoToChatBtn() {
        View view;
        View view2 = this.goToChatBtn;
        if (view2 != null && view2.getVisibility() == 8 && (view = this.goToChatBtn) != null) {
            view.setVisibility(0);
        }
    }

    private final void setButtonShowAnima() {
        View view;
        View view2 = this.goToChatBtn;
        if ((view2 != null && view2.getVisibility() == 8) || (view = this.goToChatBtn) == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 0.8f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 0.8f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new InterpolatorC827910WTa(0.15f, 0.12f, 0.0f, 1.0f));
        animatorSet.setDuration(150L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        animatorSet.start();
    }

    public final void hideGoToChatButtonWithAnima() {
        View view;
        View view2 = this.goToChatBtn;
        if ((view2 != null && view2.getVisibility() == 8) || (view = this.goToChatBtn) == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.8f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.8f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new InterpolatorC827910WTa(0.15f, 0.12f, 0.0f, 1.0f));
        animatorSet.setDuration(150L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        animatorSet.start();
    }

    private final void initGotoChatBtn() {
        View viewInflate;
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.ciu);
        this.goToChatViewStub = viewStub;
        ViewGroup.LayoutParams layoutParams = null;
        if (viewStub != null) {
            viewInflate = viewStub.inflate();
        } else {
            viewInflate = null;
        }
        this.goToChatBtn = viewInflate;
        this.goToChatBtnText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.cir);
        this.goToChatBtnImg = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.ciq);
        View view = this.goToChatBtn;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams != null) {
            InterfaceC1754250vds legacy = PlatformAbility.LIZIZ.getLegacy();
            Context context = getMyView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            marginLayoutParams.bottomMargin = Math.max(0, legacy.LJJJ(context) - UnitUtils.dp2px(49.0d));
        }
        View view2 = this.goToChatBtn;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        }
        View view3 = this.goToChatBtn;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS61S0100000_24(this, 94));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view3, new ATListenerS642S0100000_36(this, 2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceTabListUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, null);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        myView.setPadding(0, UnitUtils.dp2px(8.0d), 0, 0);
        ((ViewGroup) myView).setClipToPadding(false);
        RecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null) {
            mRecyclerView.addOnScrollListener(new ASListenerS24S0100000_36(this, 2));
        }
        MultiTabPagerApi multiTabPagerApi = getMultiTabPagerApi();
        if (multiTabPagerApi != null) {
            multiTabPagerApi.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.0ySC
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageScrollStateChanged(int i) {
                    super.onPageScrollStateChanged(i);
                    if (i == 2 && !this.a.isAlive) {
                        if (C1861990yRe.LJFF().LIZLLL() == 0) {
                            this.a.showGoToChatBtn();
                            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                            c1849320y7D.LJJIFFI("action_type", "show");
                            C1866710yZG.LJFF("go_chat_guide", c1849320y7D.builder());
                            return;
                        }
                        this.a.hideGoToChatButton();
                    }
                }
            });
        }
    }
}
