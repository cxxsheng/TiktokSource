package com.ss.android.ugc.aweme.setting.ui;

import O.O;
import X.C0HHR;
import X.C0T9N;
import X.C0W1G;
import X.C1273204rn;
import X.C1463505hO;
import X.C1464905hc;
import X.C2227308hI;
import X.C2256591DDy;
import X.InterfaceC2256481DDn;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.setting.ui.PrivacySettingCommonDialogFragment;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PrivacySettingCommonDialogFragment extends BottomSheetDialogFragment implements C0W1G, InterfaceC2256481DDn, SceneInterface {
    public static final C1463505hO Companion = new Object() { // from class: X.05hO
    };
    public Map<Integer, View> _$_findViewCache;
    public UrlModel avatarImageUrl;
    public Function1<? super DialogFragment, Unit> cancelCallBack;
    public Function1<? super DialogFragment, Unit> clickBlankCallBack;
    public Integer closedImageResId;
    public SpannableString descSpanText;
    public CharSequence descriptionText;
    public Function1<? super DialogFragment, Unit> dismissCallBack;
    public Integer imageAuxResId;
    public Integer imageStyle;
    public boolean isIndicatorOn;
    public boolean isNewStyle;
    public boolean isSwitchOn;
    public View mContainerView;
    public Integer rectImageResId;
    public Function1<? super C0W1G, Unit> switchClickCallBack;
    public String switchContentText;
    public String titleText;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/PrivacySettingCommonDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PrivacySettingCommonDialogFragment";
    }

    public final UrlModel getAvatarImageUrl() {
        return this.avatarImageUrl;
    }

    public final Function1<DialogFragment, Unit> getCancelCallBack() {
        return this.cancelCallBack;
    }

    public final Function1<DialogFragment, Unit> getClickBlankCallBack() {
        return this.clickBlankCallBack;
    }

    public final Integer getClosedImageResId() {
        return this.closedImageResId;
    }

    public final SpannableString getDescSpanText() {
        return this.descSpanText;
    }

    public final CharSequence getDescriptionText() {
        return this.descriptionText;
    }

    public final Function1<DialogFragment, Unit> getDismissCallBack() {
        return this.dismissCallBack;
    }

    public final Integer getImageAuxResId() {
        return this.imageAuxResId;
    }

    public final Integer getImageStyle() {
        return this.imageStyle;
    }

    public final Integer getRectImageResId() {
        return this.rectImageResId;
    }

    public final Function1<C0W1G, Unit> getSwitchClickCallBack() {
        return this.switchClickCallBack;
    }

    public final String getSwitchContentText() {
        return this.switchContentText;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public boolean isIndicatorOn() {
        return this.isIndicatorOn;
    }

    public final boolean isNewStyle() {
        return this.isNewStyle;
    }

    @Override // X.C0W1G
    public boolean isSwitchOn() {
        return this.isSwitchOn;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public PrivacySettingCommonDialogFragment() {
        this._$_findViewCache = new LinkedHashMap();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        log("dismiss");
    }

    public final boolean isAccessibilityEnable() {
        AccessibilityManager accessibilityManager;
        Context context = getContext();
        Object systemService = null;
        if (context != null) {
            systemService = context.getSystemService("accessibility");
        }
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null) {
            return accessibilityManager.isEnabled();
        }
        return false;
    }

    private final void initListener() {
        setCancelable(true);
        ((DmtSettingSwitch) _$_findCachedViewById(R.id._0nw_res_0x7f0aad94)).setEnableTouch(false);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.zn__res_0x7f0aa757);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS16S0200000_2(view_$_findCachedViewById, this, 1016));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.f2i), new ACListenerS40S0100000_2(this, 3801));
    }

    private final void setExpand() {
        View rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        BottomSheetBehavior bottomSheetBehaviorFrom;
        View view = getView();
        if (view == null || (rootView = view.getRootView()) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ehu)) == null || (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById)) == null) {
            return;
        }
        bottomSheetBehaviorFrom.setState(3);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View viewFindViewById;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            viewFindViewById.setContentDescription("返回");
            viewFindViewById.setImportantForAccessibility(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3802));
        }
    }

    private final void initView() {
        ((TextView) _$_findCachedViewById(R.id.eny)).setText(this.titleText);
        if (this.descSpanText != null) {
            ((TextView) _$_findCachedViewById(R.id.f22)).setMovementMethod(LinkMovementMethod.getInstance());
            ((TextView) _$_findCachedViewById(R.id.f22)).setText(this.descSpanText);
        } else {
            ((TextView) _$_findCachedViewById(R.id.f22)).setText(this.descriptionText);
        }
        ((TextView) _$_findCachedViewById(R.id.f22)).setMovementMethod(LinkMovementMethod.getInstance());
        ((TextView) _$_findCachedViewById(R.id.f22)).setHighlightColor(0);
        ((TextView) _$_findCachedViewById(R.id.zoa)).setText(this.switchContentText);
        ((DmtSettingSwitch) _$_findCachedViewById(R.id._0nw_res_0x7f0aad94)).setOnCheckedChangeListener(new DmtSettingSwitch.OnCheckedChangeListener() { // from class: X.05hN
            @Override // com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch.OnCheckedChangeListener
            public final void onCheckedChanged(DmtSettingSwitch dmtSettingSwitch, boolean z) {
                PrivacySettingCommonDialogFragment privacySettingCommonDialogFragment = this.LIZ;
                Intrinsics.checkNotNull(dmtSettingSwitch);
                String strBuildContentDescription = privacySettingCommonDialogFragment.buildContentDescription(dmtSettingSwitch);
                if (strBuildContentDescription != null) {
                    C1463605hP.LIZ(dmtSettingSwitch, strBuildContentDescription);
                }
            }
        });
        Integer num = this.imageStyle;
        if (num != null && num.intValue() == 1) {
            _$_findCachedViewById(R.id.f10).setVisibility(0);
            _$_findCachedViewById(R.id.f3t).setVisibility(8);
            UrlModel urlModel = this.avatarImageUrl;
            if (urlModel != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                lightenImageRequestBuilderLoad.into((ISmartImageView) _$_findCachedViewById(R.id.f1z));
                lightenImageRequestBuilderLoad.display();
                ((ImageView) _$_findCachedViewById(R.id.f1x)).setVisibility(0);
            }
            Integer num2 = this.imageAuxResId;
            if (num2 != null) {
                ((ImageView) _$_findCachedViewById(R.id.f1x)).setImageResource(num2.intValue());
            }
        } else {
            _$_findCachedViewById(R.id.f10).setVisibility(8);
            _$_findCachedViewById(R.id.f3t).setVisibility(0);
            SmartAvatarBorderView smartAvatarBorderView = (SmartAvatarBorderView) _$_findCachedViewById(R.id.f3q);
            smartAvatarBorderView.setBorderColor(R.color.__res_0x7f0618ca);
            Integer num3 = this.imageAuxResId;
            if (num3 != null) {
                smartAvatarBorderView.setActualImageResource(num3.intValue());
            }
            Integer num4 = this.rectImageResId;
            if (num4 != null) {
                ((AppCompatImageView) _$_findCachedViewById(R.id.f3s)).setImageResource(num4.intValue());
                ((ImageView) _$_findCachedViewById(R.id.f3s)).setVisibility(0);
            }
        }
        ((DmtSettingSwitch) _$_findCachedViewById(R.id._0nw_res_0x7f0aad94)).setChecked(isSwitchOn());
        updateContentDescription(_$_findCachedViewById(R.id.zn__res_0x7f0aa757), getContentDescription(isSwitchOn()));
        setIndicatorStatus(isIndicatorOn());
        changeDialogRectLogo(isIndicatorOn());
        setExpand();
    }

    public final void setAvatarImageUrl(UrlModel urlModel) {
        this.avatarImageUrl = urlModel;
    }

    public final void setCancelCallBack(Function1<? super DialogFragment, Unit> function1) {
        this.cancelCallBack = function1;
    }

    public final void setClickBlankCallBack(Function1<? super DialogFragment, Unit> function1) {
        this.clickBlankCallBack = function1;
    }

    public final void setClosedImageResId(Integer num) {
        this.closedImageResId = num;
    }

    public final void setDescSpanText(SpannableString spannableString) {
        this.descSpanText = spannableString;
    }

    public final void setDescriptionText(CharSequence charSequence) {
        this.descriptionText = charSequence;
    }

    public final void setDismissCallBack(Function1<? super DialogFragment, Unit> function1) {
        this.dismissCallBack = function1;
    }

    public final void setImageAuxResId(Integer num) {
        this.imageAuxResId = num;
    }

    public final void setImageStyle(Integer num) {
        this.imageStyle = num;
    }

    public final void setNewStyle(boolean z) {
        this.isNewStyle = z;
    }

    public final void setRectImageResId(Integer num) {
        this.rectImageResId = num;
    }

    public final void setSwitchClickCallBack(Function1<? super C0W1G, Unit> function1) {
        this.switchClickCallBack = function1;
    }

    public final void setSwitchContentText(String str) {
        this.switchContentText = str;
    }

    public final void setTitleText(String str) {
        this.titleText = str;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Function1<? super DialogFragment, Unit> function1 = this.dismissCallBack;
        if (function1 != null) {
            function1.invoke(this);
        }
        super.onDismiss(dialog);
    }

    @Override // X.C0W1G
    public void setIndicatorOn(boolean z) {
        this.isIndicatorOn = z;
        setIndicatorStatus(z);
        changeDialogRectLogo(z);
    }

    private final void log(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivacySettingDialog:");
        sb.append(this.titleText);
        sb.append(", ");
        sb.append(str);
        RelationLog.i("private_setting_log", StringBuilderCache.release(sb));
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4"));
        }
    }

    @Override // X.C0W1G
    public void setSwitchOn(boolean z) {
        this.isSwitchOn = z;
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) _$_findCachedViewById(R.id._0nw_res_0x7f0aad94);
        if (dmtSettingSwitch != null) {
            dmtSettingSwitch.setChecked(z);
        }
        updateContentDescription(_$_findCachedViewById(R.id.zn__res_0x7f0aa757), getContentDescription(z));
    }

    private final void changeDialogRectLogo(boolean z) {
        Integer num;
        Integer num2;
        Integer num3 = this.imageStyle;
        if ((num3 == null || num3.intValue() != 1) && (num = this.closedImageResId) != null && (num2 = this.rectImageResId) != null) {
            if (z) {
                int iIntValue = num.intValue();
                AppCompatImageView appCompatImageView = (AppCompatImageView) _$_findCachedViewById(R.id.f3s);
                if (appCompatImageView != null) {
                    appCompatImageView.setImageResource(iIntValue);
                    return;
                }
                return;
            }
            int iIntValue2 = num2.intValue();
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) _$_findCachedViewById(R.id.f3s);
            if (appCompatImageView2 == null) {
                return;
            }
            appCompatImageView2.setImageResource(iIntValue2);
        }
    }

    private final void setIndicatorStatus(boolean z) {
        if (z) {
            Integer num = this.imageStyle;
            if (num != null && num.intValue() == 1) {
                animateIndicatorOn(_$_findCachedViewById(R.id.f1x));
                return;
            } else {
                animateIndicatorOn(_$_findCachedViewById(R.id.f3q));
                return;
            }
        }
        Integer num2 = this.imageStyle;
        if (num2 != null && num2.intValue() == 1) {
            animateIndicatorOff(_$_findCachedViewById(R.id.f1x));
        } else {
            animateIndicatorOff(_$_findCachedViewById(R.id.f3q));
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final String buildContentDescription(DmtSettingSwitch dmtSettingSwitch) {
        int i;
        String string = null;
        if (!isAccessibilityEnable()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(this.switchContentText)) {
            sb.append(this.switchContentText);
        }
        boolean zIsChecked = dmtSettingSwitch.isChecked();
        Context context = dmtSettingSwitch.getContext();
        if (zIsChecked) {
            if (context != null) {
                i = R.string.__res_0x7f111ef5;
                string = context.getString(i);
            }
        } else if (context != null) {
            i = R.string.__res_0x7f111ef4;
            string = context.getString(i);
        }
        sb.append(string);
        return sb.toString();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        log("onCreateDialog");
        IPadCustomViewService iPadCustomViewServiceLIZIZ = PadCustomViewServiceImpl.LIZIZ();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        BottomSheetDialog bottomSheetDialogLJIIJ = iPadCustomViewServiceLIZIZ.LJIIJ(this, contextRequireContext, R.style.__res_0x7f120ab6);
        setTransparentStatusBar(bottomSheetDialogLJIIJ.getWindow());
        return bottomSheetDialogLJIIJ;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrivacySettingCommonDialogFragment(C1464905hc builder) {
        this();
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.titleText = builder.LIZ;
        this.descriptionText = builder.LIZIZ;
        this.descSpanText = builder.LIZJ;
        this.imageStyle = Integer.valueOf(builder.LIZLLL);
        this.rectImageResId = builder.LJ;
        this.avatarImageUrl = null;
        this.imageAuxResId = builder.LJFF;
        this.closedImageResId = null;
        this.switchClickCallBack = builder.LJI;
        this.cancelCallBack = builder.LJII;
        this.dismissCallBack = builder.LJIIIIZZ;
        this.switchContentText = builder.LJIIJJI;
        this.isNewStyle = false;
        setSwitchOn(builder.LJIIIZ);
        setIndicatorOn(builder.LJIIJ);
        this.clickBlankCallBack = null;
    }

    private final void animateIndicatorOff(final View view) {
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        if (view != null && view.getVisibility() == 0) {
            view.clearAnimation();
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(0.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(0.0f)) != null && (interpolator = viewPropertyAnimatorScaleY.setInterpolator(new DecelerateInterpolator())) != null && (duration = interpolator.setDuration(250L)) != null && (listener = duration.setListener(new AnimatorListenerAdapter() { // from class: X.03az
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view2 = view;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    super.onAnimationEnd(animation);
                }
            })) != null) {
                listener.start();
            }
        }
    }

    private final void animateIndicatorOn(final View view) {
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        if (view != null) {
            view.clearAnimation();
            view.setVisibility(0);
            if (view != null) {
                view.setScaleX(0.0f);
                view.setScaleY(0.0f);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) != null && (interpolator = viewPropertyAnimatorScaleY.setInterpolator(new DecelerateInterpolator())) != null && (duration = interpolator.setDuration(250L)) != null && (listener = duration.setListener(new AnimatorListenerAdapter() { // from class: X.03b0
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view2 = view;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                        super.onAnimationEnd(animation);
                    }
                })) != null) {
                    listener.start();
                }
            }
        }
    }

    private final String getContentDescription(boolean z) {
        CharSequence text;
        String str;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        DmtTextView dmtTextView = (DmtTextView) _$_findCachedViewById(R.id.zoa);
        CharSequence text2 = null;
        if (dmtTextView != null) {
            text = dmtTextView.getText();
        } else {
            text = null;
        }
        if (!TextUtils.isEmpty(text)) {
            DmtTextView dmtTextView2 = (DmtTextView) _$_findCachedViewById(R.id.zoa);
            if (dmtTextView2 != null) {
                text2 = dmtTextView2.getText();
            }
            spannableStringBuilder.append(text2);
        }
        if (z) {
            str = "已开启";
        } else {
            str = "已关闭";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(str);
        spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
        spannableStringBuilder.append((CharSequence) " 开关");
        String string = spannableStringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.C0W1G
    public void showDialog(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        show(manager, str);
    }

    private final void updateContentDescription(View view, final String str) {
        if (view != null && !TextUtils.isEmpty(str)) {
            C0HHR.LJ(view, new C0T9N() { // from class: X.05hM
                @Override // X.C0T9N
                public final void LIZ(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    accessibilityNodeInfoCompat.setClassName(Button.class.getName());
                    accessibilityNodeInfoCompat.setContentDescription(str);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!TextUtils.isEmpty(this.titleText) && !isStateSaved()) {
            super.onViewCreated(view, bundle);
            if (bundle != null) {
                dismissAllowingStateLoss();
            } else {
                initView();
                initListener();
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        log("show");
        try {
            super.show(manager, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.pri37", "s", "java/lang/Exception", ProfileManager.VERSION);
            log(O.C("show error, ", e.getMessage()));
            CrashlyticsWrapper.logException(e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32ab, viewGroup, false);
        this.mContainerView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
