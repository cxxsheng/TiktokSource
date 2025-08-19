package com.bytedance.minigame.merge.appbase.auth.ui;

import X.C0XNL;
import X.C491450J8y;
import X.C496360JRv;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public final class RealNameAuthView extends BasePermissionView {
    public final String AUTH_SERVICE_URL;
    public final String PRIVACY_SERVICE_URL;
    public final String USER_PROTOCOL_URL;
    public final BdpAppContext appContext;
    public ImageView checkView;
    public TextView mContentHintView;
    public TextView mContentView;
    public CheckBox mProtocolCb;
    public View protocolContainerView;
    public View subView;
    public View toastLayout;

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    private final void applyProperty() {
        float f;
        PermissionInfoEntity permissionInfoEntity = this.property.permissionInfo.get(0);
        if (!DevicesUtil.isScreenPortrait(this.activity)) {
            f = 4.0f;
        } else {
            f = 8.0f;
        }
        TextView textView = this.mContentHintView;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentHintView");
            textView = null;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) UIUtils.dip2Px(this.activity, f);
        TextView textView2 = this.mContentView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            textView2 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams2).topMargin = (int) UIUtils.dip2Px(this.activity, f);
        TextView textView3 = this.mContentView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            textView3 = null;
        }
        textView3.setText(permissionInfoEntity.permissionName);
        if (!TextUtils.isEmpty(permissionInfoEntity.permissionSuffix)) {
            TextView textView4 = this.mContentHintView;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContentHintView");
                textView4 = null;
            }
            textView4.setText(permissionInfoEntity.permissionSuffix);
            TextView textView5 = this.mContentHintView;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContentHintView");
                textView5 = null;
            }
            textView5.getLayoutParams().height = (int) UIUtils.dip2Px(this.activity, 65.0f);
        }
        View view2 = this.protocolContainerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("protocolContainerView");
            view2 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
        layoutParams4.topMargin = (int) UIUtils.dip2Px(this.activity, 10.0f);
        layoutParams4.height = (int) UIUtils.dip2Px(this.activity, 20.0f);
        View view3 = this.subView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subView");
            view3 = null;
        }
        setProtocolTextView(view3);
        View view4 = this.subView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subView");
        } else {
            view = view4;
        }
        setCheckBoxView(view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMAllowButton(), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.RealNameAuthView.applyProperty.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                ViewEventTracker.onViewClick(view5);
                com_bytedance_minigame_merge_appbase_auth_ui_RealNameAuthView$applyProperty$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view5);
            }

            public final void com_bytedance_minigame_merge_appbase_auth_ui_RealNameAuthView$applyProperty$1__onClick$___twin___(View view5) {
                CheckBox checkBox = RealNameAuthView.this.mProtocolCb;
                if (checkBox == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mProtocolCb");
                    checkBox = null;
                }
                if (!checkBox.isChecked()) {
                    RealNameAuthView realNameAuthView = RealNameAuthView.this;
                    String strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f115b75);
                    Intrinsics.checkNotNullExpressionValue(strLJIIJJI, "getString(R.string.micro…th_vi_protocol_unchecked)");
                    realNameAuthView.setToast(strLJIIJJI);
                    return;
                }
                PermissionInfoEntity permissionInfoEntity2 = RealNameAuthView.this.property.permissionInfo.get(0);
                AppAuthResultListener mResultListener = RealNameAuthView.this.getMResultListener();
                if (mResultListener == null) {
                    return;
                }
                mResultListener.onGranted(CollectionsKt__CollectionsJVMKt.listOf(new AppAuthResultListener.PermissionEntity(permissionInfoEntity2.permissionKey, true)), null);
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_RealNameAuthView$applyProperty$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view5) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_auth_ui_RealNameAuthView$applyProperty$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view5);
                } else {
                    OperateMonitor.onClick(view5, anonymousClass1.getClass().getName());
                    com_bytedance_minigame_merge_appbase_auth_ui_RealNameAuthView$applyProperty$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view5);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_RealNameAuthView$applyProperty$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view5) {
                String simpleName;
                anonymousClass1.com_bytedance_minigame_merge_appbase_auth_ui_RealNameAuthView$applyProperty$1__onClick$___twin___(view5);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view5 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view5.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.RealNameAuthView$applyProperty$1", "com_bytedance_minigame_merge_appbase_auth_ui_RealNameAuthView$applyProperty$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void setToast(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        DuxToast.showText(this.activity, text, 17, 0, 0, 0, 0);
    }

    private final void setCheckBoxView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q2f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById(R.id.m…p_m_checkbox_select_area)");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getMglPositiveColor()));
        Drawable drawable = view.getContext().getDrawable(R.drawable.__res_0x7f0847fe);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, gradientDrawable);
        stateListDrawable.addState(new int[]{-16842912}, drawable);
        CheckBox checkBox = this.mProtocolCb;
        CheckBox checkBox2 = null;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProtocolCb");
            checkBox = null;
        }
        checkBox.setBackground(stateListDrawable);
        CheckBox checkBox3 = this.mProtocolCb;
        if (checkBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProtocolCb");
            checkBox3 = null;
        }
        checkBox3.setChecked(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.RealNameAuthView.setCheckBoxView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_bytedance_minigame_merge_appbase_auth_ui_RealNameAuthView$setCheckBoxView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public final void com_bytedance_minigame_merge_appbase_auth_ui_RealNameAuthView$setCheckBoxView$1__onClick$___twin___(View view2) {
                CheckBox checkBox4 = RealNameAuthView.this.mProtocolCb;
                if (checkBox4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mProtocolCb");
                    checkBox4 = null;
                }
                checkBox4.performClick();
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_RealNameAuthView$setCheckBoxView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2429381 viewOnClickListenerC2429381, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_auth_ui_RealNameAuthView$setCheckBoxView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2429381, view2);
                } else {
                    OperateMonitor.onClick(view2, viewOnClickListenerC2429381.getClass().getName());
                    com_bytedance_minigame_merge_appbase_auth_ui_RealNameAuthView$setCheckBoxView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2429381, view2);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_RealNameAuthView$setCheckBoxView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2429381 viewOnClickListenerC2429381, View view2) {
                String simpleName;
                viewOnClickListenerC2429381.com_bytedance_minigame_merge_appbase_auth_ui_RealNameAuthView$setCheckBoxView$1__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2429381.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.RealNameAuthView$setCheckBoxView$1", "com_bytedance_minigame_merge_appbase_auth_ui_RealNameAuthView$setCheckBoxView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        CheckBox checkBox4 = this.mProtocolCb;
        if (checkBox4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProtocolCb");
        } else {
            checkBox2 = checkBox4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(checkBox2, new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.RealNameAuthView.setCheckBoxView.2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ImageView imageView = null;
                if (z) {
                    ImageView imageView2 = RealNameAuthView.this.checkView;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("checkView");
                    } else {
                        imageView = imageView2;
                    }
                    imageView.setVisibility(0);
                    return;
                }
                ImageView imageView3 = RealNameAuthView.this.checkView;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checkView");
                } else {
                    imageView = imageView3;
                }
                imageView.setVisibility(4);
            }
        });
    }

    private final void setProtocolTextView(View view) {
        String serverProtocolStr = C496360JRv.LJIIJJI(R.string.__res_0x7f115867);
        String userProtocolStr = C496360JRv.LJIIJJI(R.string.__res_0x7f115868);
        String privacyProtocolStr = C496360JRv.LJIIJJI(R.string.__res_0x7f115866);
        String content = ResUtils.getString(R.string.__res_0x7f115b74, serverProtocolStr, userProtocolStr, privacyProtocolStr);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q1a);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.RealNameAuthView$setProtocolTextView$authServiceProtocol$1
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
                ds.setColor(ViewCompat.MEASURED_STATE_MASK);
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(Uri.encode(this.this$0.AUTH_SERVICE_URL));
                sb.append("&title=");
                sb.append(Uri.encode(C496360JRv.LJIIJJI(R.string.__res_0x7f11589f)));
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
                sb2.append("://webview?url=");
                sb2.append(strRelease);
                C491450J8y.LJIIIZ(this.this$0.getAppContext(), this.this$0.activity, StringBuilderCache.release(sb2), null);
            }
        };
        ClickableSpan clickableSpan2 = new ClickableSpan() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.RealNameAuthView$setProtocolTextView$userProtocol$1
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
                ds.setColor(ViewCompat.MEASURED_STATE_MASK);
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
                sb.append("://webview?url=");
                sb.append(this.this$0.USER_PROTOCOL_URL);
                C491450J8y.LJIIIZ(this.this$0.getAppContext(), this.this$0.activity, StringBuilderCache.release(sb), null);
            }
        };
        ClickableSpan clickableSpan3 = new ClickableSpan() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.RealNameAuthView$setProtocolTextView$privacyProtocol$1
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
                ds.setColor(ViewCompat.MEASURED_STATE_MASK);
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
                sb.append("://webview?url=");
                sb.append(this.this$0.PRIVACY_SERVICE_URL);
                C491450J8y.LJIIIZ(this.this$0.getAppContext(), this.this$0.activity, StringBuilderCache.release(sb), null);
            }
        };
        Intrinsics.checkNotNullExpressionValue(content, "content");
        Intrinsics.checkNotNullExpressionValue(serverProtocolStr, "serverProtocolStr");
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) content, serverProtocolStr, 0, false, 6, (Object) null);
        int length = serverProtocolStr.length() + iIndexOf$default;
        Intrinsics.checkNotNullExpressionValue(userProtocolStr, "userProtocolStr");
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) content, userProtocolStr, 0, false, 6, (Object) null);
        int length2 = userProtocolStr.length() + iIndexOf$default2;
        Intrinsics.checkNotNullExpressionValue(privacyProtocolStr, "privacyProtocolStr");
        int iIndexOf$default3 = StringsKt__StringsKt.indexOf$default((CharSequence) content, privacyProtocolStr, 0, false, 6, (Object) null);
        int length3 = userProtocolStr.length() + iIndexOf$default3;
        spannableStringBuilder.setSpan(clickableSpan, iIndexOf$default, length, 33);
        spannableStringBuilder.setSpan(clickableSpan2, iIndexOf$default2, length2, 33);
        spannableStringBuilder.setSpan(clickableSpan3, iIndexOf$default3, length3, 33);
        textView.setHighlightColor(0);
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // com.bytedance.minigame.merge.appbase.auth.ui.BasePermissionView
    public View renderSub(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        View viewInflate = layoutInflater.inflate(R.layout.__res_0x7f0d2551, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "layoutInflater.inflate(R…uth_protoco_single, null)");
        this.subView = viewInflate;
        View viewInflate2 = layoutInflater.inflate(R.layout.__res_0x7f0d2556, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "layoutInflater.inflate(R…ssion_toast_layout, null)");
        this.toastLayout = viewInflate2;
        View view = this.subView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rbn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "subView.findViewById(R.i…game_auth_normal_content)");
        this.mContentView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.subView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.rbh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "subView.findViewById(R.i…igame_auth_extra_content)");
        this.mContentHintView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = this.subView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.qwc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "subView.findViewById(R.i…gl_protocol_container_ll)");
        this.protocolContainerView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view4 = this.subView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.q6d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "subView.findViewById(R.i…rivacy_protocol_checkbox)");
        this.mProtocolCb = (CheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view5 = this.subView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subView");
            view5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.q6e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "subView.findViewById(R.i…roapp_m_protocol_checked)");
        this.checkView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        applyProperty();
        View view6 = this.subView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subView");
            return null;
        }
        return view6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealNameAuthView(BdpAppContext appContext, Activity activity, AuthViewProperty property) {
        super(activity, property);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
        this.appContext = appContext;
        this.AUTH_SERVICE_URL = "https://lf26-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/micro_game_face_info/auth-service-protocol.html";
        this.USER_PROTOCOL_URL = "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/micro_game_face_info/platofrm-user-service-protocol.html";
        this.PRIVACY_SERVICE_URL = "https://lf26-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/micro_game_face_info/platofrm-privacy-policy.html";
    }
}
