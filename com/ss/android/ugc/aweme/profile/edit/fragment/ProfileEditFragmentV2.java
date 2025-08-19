package com.ss.android.ugc.aweme.profile.edit.fragment;

import X.AnonymousClass1082;
import X.C04E1;
import X.C08O1;
import X.C095A;
import X.C0L5F;
import X.C0LNW;
import X.C107W;
import X.C112J;
import X.C112K;
import X.C1345650l0q;
import X.C1373770lkC;
import X.C192355107a;
import X.C192360107f;
import X.C2207408e5;
import X.C2281708q4;
import X.C300650Bjg;
import X.C552101ym;
import X.C820960W2h;
import X.InterfaceC1216730heu;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.dux.tips.DuxTips;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.ProfileEditPageTrigger;
import com.ss.android.ugc.aweme.profile.UserProfileTaskManager;
import com.ss.android.ugc.aweme.profile.edit.ProfileEditItemView;
import com.ss.android.ugc.aweme.profile.model.ModuleDiffConf;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter;
import com.ss.android.ugc.aweme.profile.ui.widget.EditPageScrollView;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class ProfileEditFragmentV2 extends C0L5F {
    public ConstraintLayout c;
    public DuxTips d;
    public C04E1 e;
    public C095A f;
    public C300650Bjg g;
    public EditPageScrollView h;
    public C2207408e5 j;
    public LinearLayout k;
    public DmtStatusView l;

    /* renamed from: m, reason: collision with root package name */
    public ProfileHeaderViewHelper f11798m;
    public ProfileUserInfoProgressViewHelper n;
    public C192360107f o;
    public ProfileEditAvatarHelper p;
    public AnonymousClass1082 q;
    public C192355107a r;

    @Override // X.C0L5F, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/edit/fragment/ProfileEditFragmentV2";
    }

    @Override // X.C0L5F, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProfileEditFragmentV2";
    }

    @Override // X.C0L5F
    public final void onBackPressed() {
        if (!isViewValid()) {
            return;
        }
        AccountProxyService.userService().queryUser("ProfileEditFragment_onBack");
        requireActivity().finish();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager().LIZJ(null);
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C192360107f c192360107f = this.o;
        if (c192360107f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProfileEditItemsHelper");
            c192360107f = null;
        }
        Iterator it = ((ArrayList) c192360107f.LIZLLL).iterator();
        while (it.hasNext()) {
            ((C107W) it.next()).LJIIIZ();
        }
        AnonymousClass1082 anonymousClass1082 = this.q;
        if (anonymousClass1082 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileEditCommitter");
            anonymousClass1082 = null;
        }
        anonymousClass1082.getClass();
        AccountProxyService.userService().removeUserChangeListener(anonymousClass1082);
        anonymousClass1082.g.bindView(null);
    }

    @Subscribe
    public final void onRefreshUserEvent(C820960W2h c820960W2h) {
        AccountProxyService.userService().queryUser("ProfileEditFragmentV2_onRefreshUserEvent");
    }

    @Override // X.C0L5F
    public final boolean uV(MotionEvent ev) {
        View currentFocus;
        InputMethodManager inputMethodManager;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() != 0 || (currentFocus = requireActivity().getCurrentFocus()) == null || !(currentFocus instanceof EditText)) {
            return false;
        }
        int[] iArr = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(currentFocus, iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int height = currentFocus.getHeight() + i2;
        int width = currentFocus.getWidth() + i;
        if (ev.getX() > i && ev.getX() < width && ev.getY() > i2 && ev.getY() < height) {
            return false;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Object systemService = fragmentActivityRequireActivity.getSystemService("input_method");
        if (!(systemService instanceof InputMethodManager) || (inputMethodManager = (InputMethodManager) systemService) == null || !inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        boolean z2;
        boolean z3;
        String string;
        String str;
        int i;
        ModuleDiffConf moduleDiffConf;
        Integer forbidCompanyEdit;
        String string2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C192355107a c192355107a = (C192355107a) ViewModelProviders.of(requireActivity()).get(C192355107a.class);
        c192355107a.b.observe(getViewLifecycleOwner(), new C2281708q4(new ALambdaS896S0100000_12(this, 719)));
        this.r = c192355107a;
        Bundle arguments = getArguments();
        String str2 = "";
        if (arguments != null && (string2 = arguments.getString("enter_from", "")) != null) {
            str2 = string2;
        }
        c192355107a.d = str2;
        C192355107a c192355107a2 = this.r;
        String str3 = null;
        if (c192355107a2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileEditVM");
            c192355107a2 = null;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && arguments2.getInt("jump_school_edit", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        c192355107a2.e = z;
        C192355107a c192355107a3 = this.r;
        if (c192355107a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileEditVM");
            c192355107a3 = null;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z2 = arguments3.getBoolean("set_live_forenotice_time", false);
        } else {
            z2 = false;
        }
        c192355107a3.f = z2;
        SocialCampaignServiceObj socialCampaignServiceObj = SocialCampaignServiceObj.INSTANCE;
        socialCampaignServiceObj.getSocialCampaignManager().LIZJ(getArguments());
        socialCampaignServiceObj.getSocialCampaignManager().LJ(getArguments(), this);
        DmtStatusView dmtStatusView = this.l;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        C2207408e5 c2207408e5 = this.j;
        if (c2207408e5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
            c2207408e5 = null;
        }
        this.q = new AnonymousClass1082(this, dmtStatusView, c2207408e5.getAvatarView());
        C04E1 c04e1 = this.e;
        if (c04e1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            c04e1 = null;
        }
        DuxTips duxTips = this.d;
        if (duxTips == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsBar");
            duxTips = null;
        }
        this.n = new ProfileUserInfoProgressViewHelper(this, c04e1, duxTips);
        C095A c095a = this.f;
        if (c095a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBarView");
            c095a = null;
        }
        new C08O1(this, c095a);
        C300650Bjg c300650Bjg = this.g;
        if (c300650Bjg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerView");
            c300650Bjg = null;
        }
        this.f11798m = new ProfileHeaderViewHelper(this, c300650Bjg);
        C2207408e5 c2207408e52 = this.j;
        if (c2207408e52 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
            c2207408e52 = null;
        }
        AnonymousClass1082 anonymousClass1082 = this.q;
        if (anonymousClass1082 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileEditCommitter");
            anonymousClass1082 = null;
        }
        this.p = new ProfileEditAvatarHelper(this, c2207408e52, anonymousClass1082);
        LinearLayout linearLayout = this.k;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bodyView");
            linearLayout = null;
        }
        AnonymousClass1082 anonymousClass10822 = this.q;
        if (anonymousClass10822 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileEditCommitter");
            anonymousClass10822 = null;
        }
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && (moduleDiffConf = curUser.moduleDiffConf) != null && (forbidCompanyEdit = moduleDiffConf.getForbidCompanyEdit()) != null && forbidCompanyEdit.intValue() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.o = new C192360107f(this, linearLayout, anonymousClass10822, z3);
        User curUser2 = AccountProxyService.userService().getCurUser();
        if (curUser2 != null) {
            C192360107f c192360107f = this.o;
            if (c192360107f == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProfileEditItemsHelper");
                c192360107f = null;
            }
            c192360107f.getClass();
            Iterator it = ((ArrayList) c192360107f.LIZLLL).iterator();
            while (it.hasNext()) {
                C107W c107w = (C107W) it.next();
                c107w.getClass();
                ProfileEditItemView profileEditItemViewLIZJ = c107w.LIZJ();
                if (c107w.LJIIJ(curUser2)) {
                    i = 0;
                } else {
                    i = 8;
                }
                profileEditItemViewLIZJ.setVisibility(i);
                c107w.LJI(curUser2);
            }
            ProfileEditAvatarHelper profileEditAvatarHelper = this.p;
            if (profileEditAvatarHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProfileEditAvatarHelper");
                profileEditAvatarHelper = null;
            }
            profileEditAvatarHelper.LIZ(curUser2);
            ProfileHeaderViewHelper profileHeaderViewHelper = this.f11798m;
            if (profileHeaderViewHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProfileHeaderViewHelper");
                profileHeaderViewHelper = null;
            }
            profileHeaderViewHelper.LIZLLL(curUser2);
            ProfileUserInfoProgressViewHelper profileUserInfoProgressViewHelper = this.n;
            if (profileUserInfoProgressViewHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUserInfoProgressViewHelper");
                profileUserInfoProgressViewHelper = null;
            }
            profileUserInfoProgressViewHelper.LIZJ();
            ProfileUserInfoProgressViewHelper profileUserInfoProgressViewHelper2 = this.n;
            if (profileUserInfoProgressViewHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUserInfoProgressViewHelper");
                profileUserInfoProgressViewHelper2 = null;
            }
            profileUserInfoProgressViewHelper2.getClass();
            if (UserProfileTaskManager.LIZ.LIZ() && UserProfileTaskManager.LJIIL() && !TextUtils.isEmpty(UserProfileTaskManager.LJIIJ())) {
                ImageView rightIcon = profileUserInfoProgressViewHelper2.LIZIZ.getRightIcon();
                if (rightIcon != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rightIcon, new ACListenerS40S0100000_2(profileUserInfoProgressViewHelper2, 3470));
                }
                ImageView leftIcon = profileUserInfoProgressViewHelper2.LIZIZ.getLeftIcon();
                if (leftIcon != null) {
                    leftIcon.setImageResource(R.drawable.__res_0x7f085075);
                    if (leftIcon.getDrawable() != null) {
                        DrawableCompat.setTintList(leftIcon.getDrawable(), null);
                    }
                    if (leftIcon.getBackground() != null) {
                        DrawableCompat.setTintList(leftIcon.getBackground(), null);
                    }
                    if (leftIcon.getLayoutParams() != null) {
                        ViewGroup.LayoutParams layoutParams = leftIcon.getLayoutParams();
                        layoutParams.height = PandaViewUtils.LJIIL(22.0f);
                        layoutParams.width = PandaViewUtils.LJIIL(22.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(leftIcon, layoutParams);
                    }
                }
                UserProfileTaskManager.LJI.observe(profileUserInfoProgressViewHelper2.LIZ, new C1373770lkC(new ALambdaS913S0100000_29(profileUserInfoProgressViewHelper2, 472)));
            }
        }
        EventBusWrapper.register(this);
        FragmentActivity activity = getActivity();
        Bundle arguments4 = getArguments();
        if (activity != null && arguments4 != null) {
            Bundle bundle2 = new Bundle(arguments4);
            ProfileEditPageTrigger profileEditPageTrigger = ProfileEditPageTrigger.LIZ;
            profileEditPageTrigger.getClass();
            PopViewManager.LJIIIIZZ(this, new String[]{C0LNW.LIZ(profileEditPageTrigger)}, new ALambdaS869S0100000_38(bundle2, 540));
            PopViewManager.LJIILL(C112K.LIZ(C112J.LIZJ, activity, this), profileEditPageTrigger);
        }
        Bundle arguments5 = getArguments();
        if (arguments5 != null && (string = arguments5.getString("mob_params")) != null) {
            Map mapLIZ = C552101ym.LIZ(string);
            if (mapLIZ != null) {
                str = (String) mapLIZ.get("enter_from");
            } else {
                str = null;
            }
            Map mapLIZ2 = C552101ym.LIZ(string);
            if (mapLIZ2 != null) {
                str3 = (String) mapLIZ2.get("enter_method");
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (str3 == null) {
                str3 = "click_add_pro";
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str3);
            if (str == null) {
                str = "personal_homepage";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_profile", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditFragmentV2", "com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditFragmentV2", "mobEditProfile", "()V", "0");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        ProfileEditAvatarHelper profileEditAvatarHelper = null;
        C192355107a c192355107a = null;
        if (i == 10014) {
            C192355107a c192355107a2 = this.r;
            if (c192355107a2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileEditVM");
            } else {
                c192355107a = c192355107a2;
            }
            c192355107a.c.setValue(new C1345650l0q(i, i2, intent));
        } else {
            ProfileHeaderViewHelper profileHeaderViewHelper = this.f11798m;
            if (profileHeaderViewHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProfileHeaderViewHelper");
                profileHeaderViewHelper = null;
            }
            profileHeaderViewHelper.LJFF.LJ(i, i2, intent);
            ProfileEditAvatarHelper profileEditAvatarHelper2 = this.p;
            if (profileEditAvatarHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProfileEditAvatarHelper");
            } else {
                profileEditAvatarHelper = profileEditAvatarHelper2;
            }
            profileEditAvatarHelper.getClass();
            Intent intent2 = new Intent();
            if (intent != null) {
                intent.putExtra("enter_from", "profile_edit");
            } else if (i == 10019) {
                intent2.putExtra("enter_from", "profile_edit");
            }
            AvatarPresenter avatarPresenter = profileEditAvatarHelper.e;
            if (intent == null) {
                intent = intent2;
            }
            avatarPresenter.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ConstraintLayout constraintLayout = new ConstraintLayout(contextRequireContext);
        C300650Bjg c300650Bjg = new C300650Bjg(contextRequireContext);
        c300650Bjg.setId(R.id.uw8);
        SceneContextHookUtil.setViewInvokePoint(c300650Bjg, "com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditFragmentV2.initHeaderView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c300650Bjg, new ConstraintLayout.LayoutParams(-2, -2));
        this.g = c300650Bjg;
        constraintLayout.addView(c300650Bjg);
        LinearLayout linearLayout = new LinearLayout(contextRequireContext);
        linearLayout.setId(R.id.uw9);
        SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditFragmentV2.initBodyView()");
        linearLayout.setOrientation(1);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        linearLayout.setBackground(ContextCompat.getDrawable(requireActivity(), R.drawable.__res_0x7f084f3b));
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        FragmentActivity activity = getActivity();
        if (activity != null && DeviceUtils.hasNavBar(activity)) {
            iRoundToInt += DeviceUtils.getNavigationBarHeight(activity);
        }
        linearLayout.setPadding(0, 0, 0, iRoundToInt);
        Context context = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C04E1 c04e1 = new C04E1(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams2.gravity = 8388613;
        float f = 10;
        layoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04e1, layoutParams2);
        linearLayout.addView(c04e1);
        this.e = c04e1;
        this.k = linearLayout;
        constraintLayout.addView(linearLayout);
        C2207408e5 c2207408e5 = new C2207408e5(contextRequireContext);
        this.j = c2207408e5;
        c2207408e5.setId(R.id.uw7);
        SceneContextHookUtil.setViewInvokePoint(c2207408e5, "com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditFragmentV2.initAvatarView()");
        C2207408e5 c2207408e52 = this.j;
        if (c2207408e52 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
            c2207408e52 = null;
        }
        float f2 = 126;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2207408e52, new ConstraintLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        C2207408e5 c2207408e53 = this.j;
        if (c2207408e53 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarView");
            c2207408e53 = null;
        }
        constraintLayout.addView(c2207408e53);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        constraintSet.connect(R.id.uw9, 3, R.id.uw8, 4);
        constraintSet.connect(R.id.uw7, 3, R.id.uw9, 3);
        constraintSet.connect(R.id.uw7, 4, R.id.uw9, 3);
        constraintSet.centerHorizontally(R.id.uw7, 0);
        constraintSet.applyTo(constraintLayout);
        this.c = constraintLayout;
        FrameLayout frameLayout = new FrameLayout(contextRequireContext);
        EditPageScrollView editPageScrollView = new EditPageScrollView(contextRequireContext);
        editPageScrollView.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextRequireContext, R.color.__res_0x7f060004)));
        this.h = editPageScrollView;
        editPageScrollView.setVerticalScrollBarEnabled(false);
        ConstraintLayout constraintLayout2 = this.c;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            constraintLayout2 = null;
        }
        editPageScrollView.addView(constraintLayout2);
        frameLayout.addView(editPageScrollView);
        Context context2 = frameLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        final C095A c095a = new C095A(getActivity(), context2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c095a, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(c095a);
        EditPageScrollView editPageScrollView2 = this.h;
        if (editPageScrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mScrollView");
            editPageScrollView2 = null;
        }
        editPageScrollView2.setOnScrollListener(new InterfaceC1216730heu() { // from class: X.095B
            /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
            @Override // X.InterfaceC1216730heu
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(int r10) {
                /*
                    Method dump skipped, instructions count: 299
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C095B.LIZ(int):void");
            }
        });
        this.f = c095a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        DuxTips duxTips = null;
        DuxTips duxTips2 = new DuxTips(fragmentActivityRequireActivity, null, 14);
        this.d = duxTips2;
        duxTips2.setVisibility(8);
        DuxTips duxTips3 = this.d;
        if (duxTips3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsBar");
            duxTips3 = null;
        }
        duxTips3.setClickable(true);
        DuxTips duxTips4 = this.d;
        if (duxTips4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsBar");
            duxTips4 = null;
        }
        duxTips4.D1(R.drawable.__res_0x7f082b29, ColorStateList.valueOf(ResUtilKt.getColor(R.color.TextReverse)));
        DuxTips duxTips5 = this.d;
        if (duxTips5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsBar");
            duxTips5 = null;
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(ResUtilKt.getColor(R.color.TextReverse));
        ImageView rightIcon = duxTips5.getRightIcon();
        if (rightIcon != null) {
            rightIcon.setImageResource(R.drawable.__res_0x7f08302a);
            if (colorStateListValueOf != null) {
                Drawable drawable2 = rightIcon.getDrawable();
                if (drawable2 != null) {
                    drawable2.setTintList(colorStateListValueOf);
                }
            } else if (duxTips5.e != null && (drawable = rightIcon.getDrawable()) != null) {
                drawable.setTintList(duxTips5.e);
            }
            ViewExtensionsKt.LJIIIIZZ(rightIcon);
            rightIcon.invalidate();
        }
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        layoutParams3.gravity = 80;
        DuxTips duxTips6 = this.d;
        if (duxTips6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsBar");
            duxTips6 = null;
        }
        ImageView leftIcon = duxTips6.getLeftIcon();
        Intrinsics.checkNotNullExpressionValue(leftIcon, "<get-leftIcon>(...)");
        if (leftIcon.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams4 = leftIcon.getLayoutParams();
            layoutParams4.height = PandaViewUtils.LJIIL(24.0f);
            layoutParams4.width = PandaViewUtils.LJIIL(24.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(leftIcon, layoutParams4);
        }
        DuxTips duxTips7 = this.d;
        if (duxTips7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsBar");
            duxTips7 = null;
        }
        TextView tipsTv = duxTips7.getTipsTv();
        Intrinsics.checkNotNullExpressionValue(tipsTv, "<get-tipsTv>(...)");
        tipsTv.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.TextReverse));
        if (tipsTv.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams5 = tipsTv.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5;
            marginLayoutParams.topMargin = PandaViewUtils.LJIIL(14.0f);
            marginLayoutParams.bottomMargin = PandaViewUtils.LJIIL(14.0f);
            tipsTv.setTextSize(2, 14.0f);
            tipsTv.setGravity(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tipsTv, marginLayoutParams);
        }
        DuxTips duxTips8 = this.d;
        if (duxTips8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsBar");
            duxTips8 = null;
        }
        ImageView rightIcon2 = duxTips8.getRightIcon();
        Intrinsics.checkNotNullExpressionValue(rightIcon2, "<get-rightIcon>(...)");
        rightIcon2.setPadding(0, PandaViewUtils.LJIIL(6.0f), 0, PandaViewUtils.LJIIL(6.0f));
        if (rightIcon2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams6 = rightIcon2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams6;
            marginLayoutParams2.topMargin = PandaViewUtils.LJIIL(10.0f);
            marginLayoutParams2.bottomMargin = PandaViewUtils.LJIIL(10.0f);
            marginLayoutParams2.rightMargin = PandaViewUtils.LJIIL(10.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rightIcon2, marginLayoutParams2);
        }
        DuxTips duxTips9 = this.d;
        if (duxTips9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsBar");
            duxTips9 = null;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(duxTips9, 0) != null) {
            DuxTips duxTips10 = this.d;
            if (duxTips10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTipsBar");
                duxTips10 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(duxTips10, 0);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(ContextCompat.getDrawable(requireActivity(), R.drawable.__res_0x7f084e93));
            if (UserProfileTaskManager.LIZ.LIZ() && UserProfileTaskManager.LJIIL()) {
                layoutParams3.leftMargin = PandaViewUtils.LJIIL(8.0f);
                layoutParams3.rightMargin = PandaViewUtils.LJIIL(8.0f);
                tipsTv.setGravity(16);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getPaddingLeft(), PandaViewUtils.LJIIL(6.0f), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getPaddingRight(), PandaViewUtils.LJIIL(10.0f));
        }
        DuxTips duxTips11 = this.d;
        if (duxTips11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsBar");
        } else {
            duxTips = duxTips11;
        }
        frameLayout.addView(duxTips, layoutParams3);
        DmtStatusView dmtStatusView = new DmtStatusView(frameLayout.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new FrameLayout.LayoutParams(-1, -1));
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
        this.l = dmtStatusView;
        frameLayout.addView(dmtStatusView);
        return frameLayout;
    }
}
