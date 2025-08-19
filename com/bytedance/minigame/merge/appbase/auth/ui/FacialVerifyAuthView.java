package com.bytedance.minigame.merge.appbase.auth.ui;

import X.C0XNL;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.appbase.auth.ui.BaseView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class FacialVerifyAuthView extends BasePermissionView {
    public CheckBox mCheckBox;
    public FrameLayout mFlCheckbox;
    public ImageView mIvCheckBox;
    public TextView mTvPermissionName;
    public TextView mTvPermissionSubTitle;
    public TextView mTvProtocol;

    private final void initView() throws Resources.NotFoundException {
        String string;
        if (!this.property.permissionInfo.isEmpty()) {
            PermissionInfoEntity permissionInfoEntity = this.property.permissionInfo.get(0);
            String string2 = permissionInfoEntity.permissionName;
            if (TextUtils.isEmpty(string2)) {
                string2 = this.activity.getResources().getString(R.string.__res_0x7f115c38);
                Intrinsics.checkNotNullExpressionValue(string2, "activity.resources.getSt…igame_auth_facial_verify)");
            }
            TextView textView = this.mTvPermissionName;
            CheckBox checkBox = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvPermissionName");
                textView = null;
            }
            textView.setText(string2);
            SandboxJsonObject sandboxJsonObject = permissionInfoEntity.extraData;
            if (sandboxJsonObject != null) {
                string = sandboxJsonObject.getString("name");
            } else {
                string = "";
            }
            String string3 = permissionInfoEntity.permissionSuffix;
            if (TextUtils.isEmpty(string3)) {
                string3 = this.activity.getResources().getString(R.string.__res_0x7f115c39);
                Intrinsics.checkNotNullExpressionValue(string3, "activity.resources.getSt…_auth_facial_verify_desc)");
            }
            TextView textView2 = this.mTvPermissionSubTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvPermissionSubTitle");
                textView2 = null;
            }
            String str = String.format(string3, Arrays.copyOf(new Object[]{string}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView2.setText(str);
            String string4 = UIUtils.getString(this.activity, R.string.__res_0x7f115c3b);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(activity, R.st…ial_verify_protocol_text)");
            SpannableString spannableStringValueOf = SpannableString.valueOf(string4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableStringValueOf, new ClickableSpan() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.FacialVerifyAuthView.initView.2
                @Override // android.text.style.ClickableSpan
                public void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    BaseView.AuthViewEventListener mEventListener = FacialVerifyAuthView.this.getMEventListener();
                    if (mEventListener != null) {
                        mEventListener.onAuthEvent(AuthEvent.EVENT_FACIAL_VERIFY_PROTOCOL_CLICK, null);
                    }
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66000000"));
                    ds.setUnderlineText(true);
                }
            }, string4.length() - 4, string4.length(), 17);
            TextView textView3 = this.mTvProtocol;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvProtocol");
                textView3 = null;
            }
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
            TextView textView4 = this.mTvProtocol;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvProtocol");
                textView4 = null;
            }
            textView4.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.activity.getResources(), R.color.__res_0x7f0613cf));
            TextView textView5 = this.mTvProtocol;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvProtocol");
                textView5 = null;
            }
            textView5.setText(spannableStringValueOf);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(getMStyle().color.positiveColor);
            Drawable drawable = this.activity.getResources().getDrawable(R.drawable.__res_0x7f08478a);
            Intrinsics.checkNotNullExpressionValue(drawable, "activity.resources.getDr…_auth_cb_unchecked_black)");
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{android.R.attr.state_checked}, gradientDrawable);
            stateListDrawable.addState(new int[]{-16842912}, drawable);
            CheckBox checkBox2 = this.mCheckBox;
            if (checkBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCheckBox");
                checkBox2 = null;
            }
            checkBox2.setBackground(stateListDrawable);
            CheckBox checkBox3 = this.mCheckBox;
            if (checkBox3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCheckBox");
                checkBox3 = null;
            }
            checkBox3.setChecked(false);
            getMAllowButton().setEnabled(false);
            FrameLayout frameLayout = this.mFlCheckbox;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFlCheckbox");
                frameLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.FacialVerifyAuthView.initView.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_bytedance_minigame_merge_appbase_auth_ui_FacialVerifyAuthView$initView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_bytedance_minigame_merge_appbase_auth_ui_FacialVerifyAuthView$initView$3__onClick$___twin___(View view) {
                    CheckBox checkBox4 = FacialVerifyAuthView.this.mCheckBox;
                    if (checkBox4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCheckBox");
                        checkBox4 = null;
                    }
                    checkBox4.performClick();
                }

                public static void com_bytedance_minigame_merge_appbase_auth_ui_FacialVerifyAuthView$initView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_auth_ui_FacialVerifyAuthView$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                        com_bytedance_minigame_merge_appbase_auth_ui_FacialVerifyAuthView$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_auth_ui_FacialVerifyAuthView$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                    String simpleName;
                    anonymousClass3.com_bytedance_minigame_merge_appbase_auth_ui_FacialVerifyAuthView$initView$3__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass3.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.FacialVerifyAuthView$initView$3", "com_bytedance_minigame_merge_appbase_auth_ui_FacialVerifyAuthView$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            CheckBox checkBox4 = this.mCheckBox;
            if (checkBox4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCheckBox");
            } else {
                checkBox = checkBox4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.FacialVerifyAuthView.initView.4
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    ImageView imageView = null;
                    if (z) {
                        ImageView imageView2 = FacialVerifyAuthView.this.mIvCheckBox;
                        if (imageView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mIvCheckBox");
                        } else {
                            imageView = imageView2;
                        }
                        imageView.setVisibility(0);
                        FacialVerifyAuthView.this.getMAllowButton().setEnabled(true);
                        return;
                    }
                    ImageView imageView3 = FacialVerifyAuthView.this.mIvCheckBox;
                    if (imageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mIvCheckBox");
                    } else {
                        imageView = imageView3;
                    }
                    imageView.setVisibility(4);
                    FacialVerifyAuthView.this.getMAllowButton().setEnabled(false);
                }
            });
            return;
        }
        throw new RuntimeException("permission info is null");
    }

    @Override // com.bytedance.minigame.merge.appbase.auth.ui.BasePermissionView
    public View renderSub(LayoutInflater layoutInflater) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        View view = layoutInflater.inflate(R.layout.__res_0x7f0d254a, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rb0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById<TextVi…_auth_tv_permission_name)");
        this.mTvPermissionName = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rb2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "view.findViewById<TextVi…h_tv_permission_subtitle)");
        this.mTvPermissionSubTitle = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rbi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "view.findViewById<FrameL…_auth_fl_checkbox_select)");
        this.mFlCheckbox = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ra9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "view.findViewById<CheckBox>(R.id.minigame_auth_cb)");
        this.mCheckBox = (CheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rbj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "view.findViewById<ImageV…inigame_auth_iv_checkbox)");
        this.mIvCheckBox = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rbz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "view.findViewById<TextVi…v_facial_verify_protocol)");
        this.mTvProtocol = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        initView();
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacialVerifyAuthView(Activity activity, AuthViewProperty property) {
        super(activity, property);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
    }
}
