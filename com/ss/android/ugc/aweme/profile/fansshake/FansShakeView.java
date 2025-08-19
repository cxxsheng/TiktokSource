package com.ss.android.ugc.aweme.profile.fansshake;

import X.AbstractC194967119m;
import X.C0XNL;
import X.C19290610Sf;
import X.C194958119d;
import X.C194969119o;
import X.C19512111Fk;
import X.C1HGI;
import X.C564520LyJ;
import X.InterfaceC194968119n;
import Y.ACListenerS75S0100000_38;
import Y.AUListenerS222S0100000_38;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.experiment.ProfileUrgeLiveExperiment;
import com.ss.android.ugc.aweme.experiment.ShowSearchIconIInProfilePageV3;
import com.ss.android.ugc.aweme.profile.fansshake.FansShakeView;
import com.ss.android.ugc.aweme.profile.model.UrgeStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public class FansShakeView extends FrameLayout implements InterfaceC194968119n {
    public View a;
    public ViewStub b;
    public ViewGroup c;
    public ImageView d;
    public ImageView e;
    public ImageView f;
    public DuxImageView g;
    public TextView h;
    public AnimatorSet i;
    public ObjectAnimator j;
    public final FansShakeStateManager k;
    public final List<View> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11799m;
    public boolean n;
    public int o;
    public User p;
    public JSONObject q;
    public C19290610Sf r;
    public FragmentManager s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11800t;
    public boolean u;
    public boolean v;

    @Override // X.InterfaceC194968119n
    public FragmentManager getChildFragmentManager() {
        return this.s;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    public final void LIZLLL() {
        if (this.v) {
            this.u = true;
            this.h.setVisibility(8);
        } else {
            this.h.setVisibility(0);
        }
    }

    public final void LIZIZ() {
        View view;
        if (!Lists.isEmpty(this.l) && (view = this.a) != null && ViewCompat.isAttachedToWindow(view)) {
            Iterator it = ((ArrayList) this.l).iterator();
            while (it.hasNext()) {
                View view2 = (View) it.next();
                if (view2 != null) {
                    view2.setRotation(0.0f);
                    view2.setTranslationX(0.0f);
                    view2.setAlpha(1.0f);
                    UIUtils.setViewVisibility(view2, 8);
                }
            }
        }
    }

    public final void LJ() {
        View view;
        if (!this.f11799m && this.i != null && (view = this.a) != null && ViewCompat.isAttachedToWindow(view)) {
            ObjectAnimator objectAnimator = this.j;
            if (objectAnimator != null && objectAnimator.isRunning()) {
                this.j.end();
            }
            this.o = this.a.getWidth();
            this.i.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator objectAnimator = this.j;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.j.end();
        }
        AnimatorSet animatorSet = this.i;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.i.end();
        }
        EventBusWrapper.unregister(this);
    }

    public final void LJI() {
        int iDip2Px;
        DuxImageView duxImageView;
        if (this.h.getVisibility() == 0) {
            iDip2Px = (int) UIUtils.dip2Px(getContext(), 8.0f);
            DuxImageView duxImageView2 = this.g;
            if (duxImageView2 != null) {
                ViewExKt.LIZIZ(iDip2Px, duxImageView2);
            }
        } else {
            iDip2Px = (int) UIUtils.dip2Px(getContext(), 4.0f);
            if (this.u && (duxImageView = this.g) != null) {
                ViewExKt.LIZIZ(iDip2Px, duxImageView);
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams.leftMargin = iDip2Px;
        if (ProfileLargeFontRefineExp.LIZ()) {
            ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
            profileLargeFontModeUtil.LJI(20, 2, 4, this.f);
            profileLargeFontModeUtil.LJI(24, 2, 4, this.d);
            profileLargeFontModeUtil.LJI(24, 2, 4, this.e);
            profileLargeFontModeUtil.LJI(24, 2, 4, this.g);
            this.h.setTextSize(0, profileLargeFontModeUtil.LIZIZ(13, 2, 3));
            layoutParams.leftMargin = iDip2Px;
            layoutParams.rightMargin = Math.round(UIUtils.dip2Px(getContext(), 4.0f));
        } else {
            ProfileLargeFontModeUtil profileLargeFontModeUtil2 = ProfileLargeFontModeUtil.LIZ;
            profileLargeFontModeUtil2.LIZLLL(20, this.f);
            profileLargeFontModeUtil2.LIZLLL(24, this.d);
            profileLargeFontModeUtil2.LIZLLL(24, this.e);
            profileLargeFontModeUtil2.LIZLLL(24, this.g);
            this.h.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
            if (this.h.getVisibility() != 0) {
                layoutParams.leftMargin = Math.round(iDip2Px * ProfileLargeFontModeUtil.LJIJJ());
                layoutParams.rightMargin = ProfileLargeFontModeUtil.LJIIZILJ(4);
            } else {
                layoutParams.leftMargin = iDip2Px;
                layoutParams.rightMargin = Math.round(UIUtils.dip2Px(getContext(), 4.0f));
            }
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        ProfileLargeFontModeUtil.LIZ.getClass();
        layoutParams2.leftMargin = ProfileLargeFontModeUtil.LJIIZILJ(6);
        layoutParams2.rightMargin = ProfileLargeFontModeUtil.LJIIZILJ(6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams);
    }

    public void setChildFragmentManager(FragmentManager fragmentManager) {
        this.s = fragmentManager;
    }

    public final void LJFF(boolean z) {
        View view;
        if (this.j != null && (view = this.a) != null && ViewCompat.isAttachedToWindow(view)) {
            if (z) {
                if (!this.j.isRunning()) {
                    this.j.start();
                }
            } else {
                if (!this.j.isRunning()) {
                    return;
                }
                this.j.end();
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.fansshake.FansShakeView", "com_ss_android_ugc_aweme_profile_fansshake_FansShakeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(User user) {
        String str;
        if (user != null && user.getUrgeDetail() != null) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            UrgeStruct urgeDetail = user.getUrgeDetail();
            boolean z = false;
            UIUtils.setViewVisibility(this.c, 0);
            UIUtils.setViewVisibility(this.d, 0);
            if (TextUtils.equals(curUserId, user.getUid())) {
                if (urgeDetail.shouldHostShowTip()) {
                    this.h.setText(getResources().getString(R.string.__res_0x7f112f1b, C1HGI.LIZ(urgeDetail.getUrgeUnreadCount())));
                    LIZLLL();
                } else {
                    this.h.setVisibility(8);
                }
                ViewGroup viewGroup = this.c;
                if (viewGroup != null) {
                    viewGroup.setContentDescription(viewGroup.getContext().getString(R.string.__res_0x7f11705e));
                }
                this.g.setVisibility(8);
            } else {
                String str2 = "rewarded";
                CharSequence text = null;
                map = null;
                HashMap map = null;
                text = null;
                if (ProfileUrgeLiveExperiment.LIZ()) {
                    if (user.getUrgeDetail() != null && user.getUrgeDetail().getFansShakeData() != null) {
                        JSONObject fansShakeData = user.getUrgeDetail().getFansShakeData();
                        String strOptString = fansShakeData.optString("button_text");
                        String strOptString2 = fansShakeData.optString("button_background_url");
                        UIUtils.setViewVisibility(this.c, 0);
                        this.d.setVisibility(8);
                        this.f.setVisibility(8);
                        if (!strOptString.isEmpty()) {
                            this.h.setText(strOptString);
                            LIZLLL();
                        }
                        if (!strOptString2.isEmpty()) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strOptString2);
                            lightenImageRequestBuilderLoad.intoImageView(this.g);
                            lightenImageRequestBuilderLoad.display();
                            this.g.setVisibility(0);
                        }
                        LJI();
                        if (fansShakeData.optInt("has_send_gift") == 1) {
                            z = true;
                        }
                        String strOptString3 = fansShakeData.optString("next_urge_type");
                        if (!z) {
                            str2 = "unrewarded";
                        }
                        strOptString3.getClass();
                        if (!strOptString3.equals("gift")) {
                            if (strOptString3.equals("live") && !this.f11800t) {
                                this.f11800t = true;
                                str = "livesdk_urge_open_live_button_show";
                            } else {
                                str = "";
                            }
                        } else {
                            map = new HashMap();
                            map.put("button_status", str2);
                            map.put("anchor_id", this.p.getUid());
                            str = "livesdk_update_reward_button_show";
                        }
                        if (this.p != null && !str.isEmpty()) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
                            eventMapBuilderNewBuilder.appendParam("author_id", this.p.getUid());
                            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_page");
                            if (map != null && !map.isEmpty()) {
                                eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
                            }
                            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.fansshake.FansShakeView", "com.ss.android.ugc.aweme.profile.fansshake.FansShakeView", "logUrgeButtonStatus", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                            return;
                        }
                        return;
                    }
                    return;
                }
                int userUrged = urgeDetail.getUserUrged();
                if (userUrged != 0) {
                    if (userUrged != 1) {
                        if (userUrged == 2 || userUrged == 3) {
                            ImageView imageView = this.d;
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                            this.e.setVisibility(0);
                            this.h.setText(R.string.__res_0x7f112f1c);
                            LIZLLL();
                            text = this.h.getText();
                            this.c.setAlpha(1.0f);
                            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder2.appendParam("user_id", AccountProxyService.userService().getCurUserId());
                            eventMapBuilderNewBuilder2.appendParam("author_id", user.getUid());
                            eventMapBuilderNewBuilder2.appendParam("anchor_id", user.getUid());
                            if (urgeDetail.getUserUrged() != 3) {
                                str2 = "unrewarded";
                            }
                            eventMapBuilderNewBuilder2.appendParam("button_status", str2);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_update_reward_button_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.fansshake.FansShakeView", "com.ss.android.ugc.aweme.profile.fansshake.FansShakeView", "bindData", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
                        }
                    } else {
                        ViewGroup viewGroup2 = this.c;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(8);
                        }
                        this.f.setVisibility(0);
                        this.h.setVisibility(8);
                    }
                } else {
                    TextView textView = this.h;
                    String string = "求更新";
                    if (TextUtils.isEmpty("求更新")) {
                        string = getResources().getString(R.string.__res_0x7f112f24);
                    }
                    textView.setText(string);
                    LIZLLL();
                    text = this.h.getText();
                }
                ViewGroup viewGroup3 = this.c;
                if (viewGroup3 != null) {
                    viewGroup3.setContentDescription(text);
                }
            }
            if (C194969119o.LIZIZ.LIZJ(user) && C19512111Fk.LIZIZ.showProfileVisitorSwitch(user, false)) {
                this.h.setVisibility(8);
            }
            LJI();
        }
    }

    public FansShakeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.l = new ArrayList();
        this.n = false;
        this.f11800t = false;
        this.u = false;
        this.v = false;
        ViewStub viewStub = new ViewStub(context);
        this.b = viewStub;
        viewStub.setLayoutResource(R.layout.__res_0x7f0d2b43);
        addView(this.b);
        this.k = new FansShakeStateManager(context, this);
    }

    public final void LIZJ(User user, C19290610Sf c19290610Sf, JSONObject jSONObject, int i) {
        boolean z;
        int i2;
        boolean z2;
        int followStatus;
        this.q = jSONObject;
        this.r = c19290610Sf;
        FansShakeStateManager fansShakeStateManager = this.k;
        fansShakeStateManager.LJFF = c19290610Sf;
        fansShakeStateManager.LJ = jSONObject;
        boolean z3 = false;
        if (ShowSearchIconIInProfilePageV3.LIZ() != 1 && ShowSearchIconIInProfilePageV3.LIZ() != 2) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LIZIZ();
            setVisibility(8);
            return;
        }
        if (user != null && user.getUrgeDetail() != null) {
            this.p = user;
            if (!TextUtils.equals(user.getUid(), AccountProxyService.userService().getCurUserId()) && (followStatus = user.getFollowStatus()) != 1 && followStatus != 2) {
                LIZIZ();
                setVisibility(8);
                return;
            }
            if (user.getHideRequestUpdate() == 1) {
                LIZIZ();
                setVisibility(8);
                return;
            }
            if (!this.n) {
                View viewInflate = this.b.inflate();
                this.a = viewInflate;
                this.n = true;
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x0l);
                this.c = viewGroup;
                C564520LyJ.LIZ(viewGroup);
                this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.msv);
                this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.nin);
                this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.nf7);
                this.g = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.mst);
                this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.tv_desc);
                ((ArrayList) this.l).add(this.g);
                ((ArrayList) this.l).add(this.d);
                ((ArrayList) this.l).add(this.e);
                ((ArrayList) this.l).add(this.c);
                ((ArrayList) this.l).add(this.f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS75S0100000_38(this, 23));
            }
            if (this.a != null && this.j == null) {
                ObjectAnimator duration = ObjectAnimator.ofFloat(this.d, "translationX", 0.0f, -((int) UIUtils.dip2Px(r1.getContext(), 4.0f)), 0.0f).setDuration(700L);
                this.j = duration;
                if (duration != null) {
                    TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.119k
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            ImageView imageView = this.a.d;
                            if (imageView != null) {
                                imageView.setTranslationX(0.0f);
                            }
                        }
                    });
                    this.j.setRepeatCount(-1);
                }
            }
            if (this.a != null && this.i == null) {
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.c, "alpha", 1.0f, 0.0f).setDuration(800L);
                ObjectAnimator duration3 = ObjectAnimator.ofFloat(this.d, "rotation", 0.0f, -90.0f).setDuration(800L);
                ValueAnimator duration4 = ValueAnimator.ofInt(100, 0).setDuration(800L);
                duration4.addUpdateListener(new AUListenerS222S0100000_38(this, 1));
                ObjectAnimator duration5 = ObjectAnimator.ofFloat(this.f, "alpha", 0.0f, 1.0f).setDuration(600L);
                ObjectAnimator duration6 = ObjectAnimator.ofFloat(this.f, "rotation", -45.0f, 0.0f).setDuration(600L);
                duration6.setStartDelay(200L);
                duration5.setStartDelay(200L);
                TimonTransmit.android_animation_Animator_addListener(duration5, new Animator.AnimatorListener() { // from class: X.119l
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        ImageView imageView = this.a.f;
                        if (imageView != null) {
                            imageView.setVisibility(0);
                        }
                    }
                });
                AnimatorSet animatorSet = new AnimatorSet();
                this.i = animatorSet;
                animatorSet.playTogether(duration4, duration2, duration3, duration5, duration6);
                TimonTransmit.android_animation_Animator_addListener(this.i, new Animator.AnimatorListener() { // from class: X.119j
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        FansShakeView fansShakeView = this.a;
                        fansShakeView.f11799m = true;
                        ViewGroup viewGroup2 = fansShakeView.c;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(0);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        FansShakeView fansShakeView = this.a;
                        fansShakeView.f11799m = false;
                        ViewGroup viewGroup2 = fansShakeView.c;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(8);
                            this.a.c.getLayoutParams().width = -2;
                        }
                    }
                });
            }
            LIZIZ();
            LIZ(user);
            final FansShakeStateManager fansShakeStateManager2 = this.k;
            fansShakeStateManager2.LJII = user;
            String curUserId = AccountProxyService.userService().getCurUserId();
            UrgeStruct urgeDetail = user.getUrgeDetail();
            if (urgeDetail != null && urgeDetail.getFansShakeData() != null && ProfileUrgeLiveExperiment.LIZ()) {
                JSONObject fansShakeData = urgeDetail.getFansShakeData();
                fansShakeStateManager2.LIZ = fansShakeData.optString("next_urge_type", "");
                fansShakeStateManager2.LIZIZ = fansShakeData.optString("schema", "");
                if (fansShakeData.optInt("has_send_gift") == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                fansShakeStateManager2.LIZJ = z2;
                fansShakeStateManager2.LIZLLL = fansShakeData.optString("show_tipping_panel", "0").equals(ProfileManager.VERSION);
            }
            if (TextUtils.equals(curUserId, user.getUid())) {
                fansShakeStateManager2.LJIIIZ = new AbstractC194967119m() { // from class: X.119h
                    @Override // X.AbstractC194967119m
                    public final void LIZ() {
                        int i3 = this.LIZ;
                        if (i3 == 0) {
                            fansShakeStateManager2.LJFF();
                            this.LIZ = 1;
                            FansShakeView fansShakeView = (FansShakeView) fansShakeStateManager2.LJIIIIZZ;
                            UIUtils.setViewVisibility(fansShakeView.h, 8);
                            fansShakeView.LJI();
                            ((FansShakeView) fansShakeStateManager2.LJIIIIZZ).LJFF(false);
                            return;
                        }
                        if (i3 != 1) {
                            return;
                        }
                        fansShakeStateManager2.LJFF();
                    }
                };
                if (urgeDetail.shouldHostShowTip()) {
                    ((FansShakeView) fansShakeStateManager2.LJIIIIZZ).LJFF(true);
                    fansShakeStateManager2.LJIIIZ.LIZ = 0;
                } else {
                    ((FansShakeView) fansShakeStateManager2.LJIIIIZZ).LJFF(false);
                    fansShakeStateManager2.LJIIIZ.LIZ = 1;
                }
                if (i == 0) {
                    if (ProfileUrgeLiveExperiment.LIZ()) {
                        fansShakeStateManager2.LIZJ(Boolean.TRUE, "update_urge_show_v2");
                    } else {
                        fansShakeStateManager2.LIZJ(Boolean.TRUE, "update_urge_show");
                    }
                }
            } else {
                ((FansShakeView) fansShakeStateManager2.LJIIIIZZ).LJFF(false);
                fansShakeStateManager2.LJIIIZ = new C194958119d(fansShakeStateManager2);
                int userUrged = urgeDetail.getUserUrged();
                if (userUrged != 0) {
                    if (userUrged != 1) {
                        if (userUrged != 2) {
                            if (userUrged == 3) {
                                fansShakeStateManager2.LJIIIZ.LIZ = 5;
                            }
                        } else {
                            fansShakeStateManager2.LJIIIZ.LIZ = 4;
                        }
                    } else {
                        fansShakeStateManager2.LJIIIZ.LIZ = 2;
                    }
                } else {
                    fansShakeStateManager2.LJIIIZ.LIZ = 3;
                }
                if (fansShakeStateManager2.LIZ.equals("default") && ProfileUrgeLiveExperiment.LIZ()) {
                    fansShakeStateManager2.LIZJ(Boolean.FALSE, "update_urge_show_v2");
                } else if (!ProfileUrgeLiveExperiment.LIZ()) {
                    fansShakeStateManager2.LIZJ(Boolean.FALSE, "update_urge_show");
                }
            }
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            setVisibility(i2);
            if (getAlpha() != 0.0f) {
                z3 = true;
            }
            setClickable(z3);
            return;
        }
        LIZIZ();
        setVisibility(8);
    }
}
