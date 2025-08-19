package com.ss.android.ugc.aweme.setting.ui.widget;

import X.C0XKS;
import X.C1273204rn;
import X.C192188100p;
import X.C19294910Tw;
import X.C19315810an;
import X.C1DCZ;
import X.C2256591DDy;
import X.InterfaceC19380410lD;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import Y.AUListenerS20S0101000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.BlockUserResponse;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS123S0101000_19;
import kotlin.jvm.internal.ALambdaS33S0102000_29;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PrivacyUserPermissionDialogFragment extends BottomSheetDialogFragment implements InterfaceC2256481DDn, SceneInterface {
    public static final C0XKS Companion = new C0XKS();
    public Function2<? super Boolean, ? super Integer, Unit> callback;
    public DuxSwitch dailySwitch;
    public DoubleColorBallAnimationView doubleBallAnimationView;
    public SmartAvatarBorderView icon;
    public DuxSwitch mainSwitch;
    public DuxSwitch postSwitch;
    public boolean restrictSwitchOperation;
    public ViewGroup subContainer;
    public User user;
    public String type = "not_show";
    public String enterFrom = "";
    public final int LOWER_CONTAINER_HEIGHT = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 104, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/widget/PrivacyUserPermissionDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PrivacyUserPermissionDialogFragment";
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        mobShow();
    }

    private final void showLoading() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.doubleBallAnimationView;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.doubleBallAnimationView;
        if (doubleColorBallAnimationView2 != null) {
            doubleColorBallAnimationView2.startAnimate();
        }
        this.restrictSwitchOperation = true;
    }

    public final void dismissLoading() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.doubleBallAnimationView;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.stopAnimate();
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.doubleBallAnimationView;
        if (doubleColorBallAnimationView2 != null) {
            doubleColorBallAnimationView2.setVisibility(8);
        }
        this.restrictSwitchOperation = false;
    }

    private final void mobShow() {
        String str;
        String uid;
        if (Intrinsics.areEqual(this.type, "not_show")) {
            str = "exclude_work_list_click";
        } else {
            str = "mute_work_list_click";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        User user = this.user;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.widget.PrivacyUserPermissionDialogFragment", "com.ss.android.ugc.aweme.setting.ui.widget.PrivacyUserPermissionDialogFragment", "mobShow", "()V", "0");
    }

    public final boolean shouldShowDaily() {
        String uid;
        if (!PrivacyPermissionService.LIZIZ.LJJ() || !C19315810an.LJIIIZ(this.user)) {
            InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
            User user = this.user;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (!interfaceC19380410lDLIZ.LIZIZ("user_permission_dialog", uid) && ((!Intrinsics.areEqual(this.type, "not_show") || C192188100p.LIZ(1, this.user) != 1) && (!Intrinsics.areEqual(this.type, "not_see") || C192188100p.LIZ(2, this.user) != 1))) {
                return false;
            }
        }
        return true;
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4"));
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        IPadCustomViewService iPadCustomViewServiceLIZIZ = PadCustomViewServiceImpl.LIZIZ();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        BottomSheetDialog bottomSheetDialogLJIIJ = iPadCustomViewServiceLIZIZ.LJIIJ(this, contextRequireContext, R.style.__res_0x7f120ab6);
        setTransparentStatusBar(bottomSheetDialogLJIIJ.getWindow());
        bottomSheetDialogLJIIJ.setCanceledOnTouchOutside(true);
        return bottomSheetDialogLJIIJ;
    }

    private final void initAvatar(View view) {
        UrlModel avatarLarger;
        int i;
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f1w);
        User user = this.user;
        if (user != null) {
            avatarLarger = user.getAvatarLarger();
        } else {
            avatarLarger = null;
        }
        FrescoHelper.LJIIJJI(avatarLarger, remoteImageView);
        this.icon = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fiw);
        String str = this.type;
        if (Intrinsics.areEqual(str, "not_show")) {
            i = R.drawable.__res_0x7f084e5c;
        } else if (Intrinsics.areEqual(str, "not_see")) {
            i = R.drawable.__res_0x7f084e5b;
        } else {
            i = R.drawable.__res_0x7f084e59;
        }
        SmartAvatarBorderView smartAvatarBorderView = this.icon;
        if (smartAvatarBorderView != null) {
            smartAvatarBorderView.setActualImageResource(i);
        }
        SmartAvatarBorderView smartAvatarBorderView2 = this.icon;
        if (smartAvatarBorderView2 != null) {
            smartAvatarBorderView2.setBorderColor(R.color.__res_0x7f0618ca);
        }
    }

    public final void mobClick(String str) {
        String uid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        User user = this.user;
        String uid2 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
        User user2 = this.user;
        if (user2 != null) {
            uid2 = user2.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("is_friend", ObjectExtKt.toInt(interfaceC19380410lDLIZ.LIZIZ("PrivacyUserPermissionDialogFragment", uid2)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.widget.PrivacyUserPermissionDialogFragment", "com.ss.android.ugc.aweme.setting.ui.widget.PrivacyUserPermissionDialogFragment", "mobClick", "(Ljava/lang/String;)V", "0");
    }

    private final void initSwitch(View view) {
        Object parent;
        Object parent2;
        Object parent3;
        View view2;
        View view3;
        View view4;
        DuxSwitch duxSwitch = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qfc);
        if (duxSwitch != null) {
            setEnabledWithoutAlphaChange(duxSwitch, false);
        } else {
            duxSwitch = null;
        }
        this.mainSwitch = duxSwitch;
        DuxSwitch duxSwitch2 = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ud2);
        if (duxSwitch2 != null) {
            setEnabledWithoutAlphaChange(duxSwitch2, false);
        } else {
            duxSwitch2 = null;
        }
        this.postSwitch = duxSwitch2;
        DuxSwitch duxSwitch3 = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fl_);
        if (duxSwitch3 != null) {
            setEnabledWithoutAlphaChange(duxSwitch3, false);
        } else {
            duxSwitch3 = null;
        }
        this.dailySwitch = duxSwitch3;
        this.subContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ygr);
        DuxSwitch duxSwitch4 = this.mainSwitch;
        if (duxSwitch4 != null) {
            parent = duxSwitch4.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (view4 = (View) parent) != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view4, new ALambdaS922S0100000_38(this, 853));
        }
        DuxSwitch duxSwitch5 = this.postSwitch;
        if (duxSwitch5 != null) {
            parent2 = duxSwitch5.getParent();
        } else {
            parent2 = null;
        }
        if ((parent2 instanceof ViewGroup) && (view3 = (View) parent2) != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view3, new ALambdaS922S0100000_38(this, 854));
        }
        DuxSwitch duxSwitch6 = this.dailySwitch;
        if (duxSwitch6 != null) {
            parent3 = duxSwitch6.getParent();
        } else {
            parent3 = null;
        }
        if ((parent3 instanceof ViewGroup) && (view2 = (View) parent3) != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view2, new ALambdaS922S0100000_38(this, 855));
        }
        refreshSwitchState$default(this, false, 1, null);
    }

    private final void initText(View view) {
        String stringValue;
        String strLIZJ;
        String stringValue2;
        String str;
        String str2;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        if (Intrinsics.areEqual(this.type, "not_show")) {
            stringValue = SettingsManager.getInstance().getStringValue("privacy_not_show_dialog_title", "不让 @%s 看");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        } else {
            stringValue = SettingsManager.getInstance().getStringValue("privacy_not_see_dialog_title", "不看 @%s");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        }
        Object[] objArr = new Object[1];
        User user = this.user;
        if (user == null || (strLIZJ = UserNameUtils.LIZIZ(user, "")) == null) {
            strLIZJ = C19294910Tw.LIZJ(this.user, true, true);
        }
        objArr[0] = strLIZJ;
        String str3 = String.format(stringValue, Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        textView.setText(str3);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qfe);
        if (Intrinsics.areEqual(this.type, "not_show")) {
            stringValue2 = SettingsManager.getInstance().getStringValue("privacy_not_show_dialog_switch_content", "不让他(她)看");
            Intrinsics.checkNotNullExpressionValue(stringValue2, "getStringValue(...)");
        } else {
            stringValue2 = SettingsManager.getInstance().getStringValue("privacy_not_see_dialog_switch_content", "不看他(她)");
            Intrinsics.checkNotNullExpressionValue(stringValue2, "getStringValue(...)");
        }
        textView2.setText(C19294910Tw.LJII(this.user, stringValue2));
        if (shouldShowDaily()) {
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_subtitle);
            if (Intrinsics.areEqual(this.type, "not_show")) {
                str2 = "开启后，他(她)将看不到我发布的内容。";
            } else {
                str2 = "开启后，不会向我推荐他(她)的内容。";
            }
            textView3.setText(C19294910Tw.LJII(this.user, str2));
            return;
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_subtitle);
        if (Intrinsics.areEqual(this.type, "not_show")) {
            str = "开启后，他(她)将看不到我发布的作品。";
        } else {
            str = "开启后，不会向我推荐他(她)的作品。";
        }
        textView4.setText(C19294910Tw.LJII(this.user, str));
    }

    private final void refreshSwitchState(boolean z) {
        User user;
        boolean z2;
        User user2;
        boolean z3;
        DuxSwitch duxSwitch;
        boolean z4;
        User user3;
        User user4;
        if (!Intrinsics.areEqual(this.type, "not_show") ? !((user = this.user) == null || user.userNotSee != 1) : !((user4 = this.user) == null || user4.userNotShow != 2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!Intrinsics.areEqual(this.type, "not_show") ? !((user2 = this.user) == null || C192188100p.LIZ(2, user2) != 1) : !((user3 = this.user) == null || C192188100p.LIZ(1, user3) != 1)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (shouldShowDaily()) {
            DuxSwitch duxSwitch2 = this.mainSwitch;
            if (duxSwitch2 != null) {
                if (!z2 && !z3) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                duxSwitch2.setCheckedWithoutFeedback(z4);
            }
            DuxSwitch duxSwitch3 = this.postSwitch;
            if (duxSwitch3 != null) {
                duxSwitch3.setCheckedWithoutFeedback(z2);
            }
            DuxSwitch duxSwitch4 = this.dailySwitch;
            if (duxSwitch4 != null) {
                duxSwitch4.setCheckedWithoutFeedback(z3);
            }
        } else {
            DuxSwitch duxSwitch5 = this.mainSwitch;
            if (duxSwitch5 != null) {
                duxSwitch5.setCheckedWithoutFeedback(z2);
            }
        }
        if (shouldShowDaily() && (duxSwitch = this.mainSwitch) != null && duxSwitch.isChecked()) {
            animateContainerShow(this.subContainer, z);
        } else {
            animateContainerOff(this.subContainer, z);
        }
        DuxSwitch duxSwitch6 = this.mainSwitch;
        if (duxSwitch6 != null && duxSwitch6.isChecked()) {
            animateIndicatorOn(this.icon, z);
        } else {
            animateIndicatorOff(this.icon, z);
        }
        View view = getView();
        if (view != null) {
            initText(view);
        }
    }

    private final void setEnabledWithoutAlphaChange(DuxSwitch duxSwitch, boolean z) {
        if (duxSwitch != null) {
            duxSwitch.setEnabled(z);
            duxSwitch.setAlpha(1.0f);
        }
    }

    public final void mobClickAll(boolean z, boolean z2) {
        String str;
        String uid;
        if (z) {
            if (z2) {
                str = "click_unexclude_all";
            } else {
                str = "click_exclude_all";
            }
        } else if (z2) {
            str = "click_unmute_all";
        } else {
            str = "click_mute_all";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        User user = this.user;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.widget.PrivacyUserPermissionDialogFragment", "com.ss.android.ugc.aweme.setting.ui.widget.PrivacyUserPermissionDialogFragment", "mobClickAll", "(ZZ)V", "0");
    }

    public final String removeContentIfNeed(String str, boolean z) {
        if (!z) {
            return str;
        }
        return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "的内容", "", false, 4, (Object) null), "内容", "", false, 4, (Object) null), "的作品", "", false, 4, (Object) null), "作品", "", false, 4, (Object) null);
    }

    private final void animateContainerOff(final View view, boolean z) {
        if (view != null && view.getVisibility() == 0) {
            if (z) {
                view.setVisibility(8);
                return;
            }
            final int i = this.LOWER_CONTAINER_HEIGHT;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, 0);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS20S0101000_1(i, view, 24));
            valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfInt.setDuration(250L);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.03YJ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    view.setVisibility(8);
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = i;
                    }
                    view.setAlpha(1.0f);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    view.setVisibility(8);
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = i;
                    }
                    view.setAlpha(1.0f);
                }
            });
            valueAnimatorOfInt.start();
        }
    }

    private final void animateContainerShow(final View view, boolean z) {
        if (view != null && view.getVisibility() == 0) {
            return;
        }
        if (z) {
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        if (view != null) {
            view.setVisibility(0);
        }
        final int i = this.LOWER_CONTAINER_HEIGHT;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS20S0101000_1(i, view, 25));
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.setDuration(250L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.03YK
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator p0) {
                ViewGroup.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(p0, "p0");
                View view2 = view;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = view;
                if (view3 != null && (layoutParams = view3.getLayoutParams()) != null) {
                    layoutParams.height = i;
                }
                View view4 = view;
                if (view4 != null) {
                    view4.setAlpha(1.0f);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p0) {
                ViewGroup.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(p0, "p0");
                View view2 = view;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = view;
                if (view3 != null && (layoutParams = view3.getLayoutParams()) != null) {
                    layoutParams.height = i;
                }
                View view4 = view;
                if (view4 != null) {
                    view4.setAlpha(1.0f);
                }
            }
        });
        valueAnimatorOfInt.start();
    }

    private final void animateIndicatorOff(final View view, boolean z) {
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        if (view != null && view.getVisibility() == 0) {
            if (z) {
                view.setVisibility(8);
                return;
            }
            view.clearAnimation();
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(0.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(0.0f)) != null && (interpolator = viewPropertyAnimatorScaleY.setInterpolator(new DecelerateInterpolator())) != null && (duration = interpolator.setDuration(250L)) != null && (listener = duration.setListener(new AnimatorListenerAdapter() { // from class: X.03b1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view.setVisibility(8);
                    super.onAnimationEnd(animation);
                }
            })) != null) {
                listener.start();
            }
        }
    }

    private final void animateIndicatorOn(final View view, boolean z) {
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        if (view != null && view.getVisibility() == 0) {
            return;
        }
        if (z) {
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        if (view != null) {
            view.clearAnimation();
            view.setVisibility(0);
            if (view != null) {
                view.setScaleX(0.0f);
                view.setScaleY(0.0f);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) != null && (interpolator = viewPropertyAnimatorScaleY.setInterpolator(new DecelerateInterpolator())) != null && (duration = interpolator.setDuration(250L)) != null && (listener = duration.setListener(new AnimatorListenerAdapter() { // from class: X.03b2
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        view.setVisibility(0);
                        super.onAnimationEnd(animation);
                    }
                })) != null) {
                    listener.start();
                }
            }
        }
    }

    public final void mobDailyEvent(String str, String str2) {
        String uid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        eventMapBuilderNewBuilder.appendParam("is_friend", C1DCZ.LIZIZ.LIZ().LJI(this.user, "privacy_setting") ? 1 : 0);
        User user = this.user;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("to_status", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.widget.PrivacyUserPermissionDialogFragment", "com.ss.android.ugc.aweme.setting.ui.widget.PrivacyUserPermissionDialogFragment", "mobDailyEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Dialog dialog;
        Window window;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            dismissAllowingStateLoss();
            return;
        }
        FragmentActivity activity = getActivity();
        DoubleColorBallAnimationView doubleColorBallAnimationView = null;
        if (activity != null) {
            DoubleColorBallAnimationView doubleColorBallAnimationView2 = new DoubleColorBallAnimationView(activity, null);
            doubleColorBallAnimationView2.setVisibility(8);
            doubleColorBallAnimationView = doubleColorBallAnimationView2;
        }
        this.doubleBallAnimationView = doubleColorBallAnimationView;
        if (doubleColorBallAnimationView != null && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.container)) != null) {
            DoubleColorBallAnimationView doubleColorBallAnimationView3 = this.doubleBallAnimationView;
            float f = 27;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams.gravity = 17;
            viewGroup.addView(doubleColorBallAnimationView3, layoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f2l), new ACListenerS40S0100000_2(this, 3845));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fl__res_0x7f0a289f)).setText(BrandService.INSTANCE.getString("{social_brand}"));
        initAvatar(view);
        initText(view);
        initSwitch(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d29f9, viewGroup, false);
    }

    public final void requestBlock(final int i, final int i2, final boolean z) {
        if (!this.restrictSwitchOperation) {
            showLoading();
        }
        Observable.just(this.user).map(new AFunctionS470S0100000_38(new ALambdaS33S0102000_29(this, i, i2, 0), 29)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new Function1<BlockUserResponse, Unit>() { // from class: com.ss.android.ugc.aweme.setting.ui.widget.PrivacyUserPermissionDialogFragment.requestBlock.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.userservice.api.BlockUserResponse r10) {
                /*
                    Method dump skipped, instructions count: 290
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.widget.PrivacyUserPermissionDialogFragment.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
            }
        }, 140), new AConsumerS125S0100000_38((Function1) new ALambdaS123S0101000_19(this, i2, 17), 140));
    }

    public static /* synthetic */ void refreshSwitchState$default(PrivacyUserPermissionDialogFragment privacyUserPermissionDialogFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        privacyUserPermissionDialogFragment.refreshSwitchState(z);
    }
}
