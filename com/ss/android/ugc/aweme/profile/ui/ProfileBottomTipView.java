package com.ss.android.ugc.aweme.profile.ui;

import X.C05MP;
import X.C0XNL;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ProfileBottomTipView extends LinearLayout implements View.OnClickListener {
    public RemoteImageView a;
    public TextView b;
    public ImageView c;
    public C05MP d;

    public final RemoteImageView getIconView() {
        RemoteImageView remoteImageView = this.a;
        if (remoteImageView == null) {
            return null;
        }
        return remoteImageView;
    }

    public final void setClickListener(C05MP l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.d = l;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ProfileBottomTipView.class.getName());
            LIZ(this, view);
        }
    }

    public final void setTipContent(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextView");
            textView = null;
        }
        textView.setText(text);
    }

    private final void setTextViewMarginStart(float f) {
        TextView textView = this.b;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextView");
            textView = null;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(PandaViewUtils.LJIIL(f));
        TextView textView3 = this.b;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextView");
        } else {
            textView2 = textView3;
        }
        ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams2).leftMargin = PandaViewUtils.LJIIL(f);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.ProfileBottomTipView", "com_ss_android_ugc_aweme_profile_ui_ProfileBottomTipView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setIconImage(UrlModel urlModel) {
        RemoteImageView remoteImageView = null;
        if (urlModel == null) {
            setTextViewMarginStart(16.0f);
            RemoteImageView remoteImageView2 = this.a;
            if (remoteImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIconView");
            } else {
                remoteImageView = remoteImageView2;
            }
            remoteImageView.setVisibility(8);
            return;
        }
        RemoteImageView remoteImageView3 = this.a;
        if (remoteImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIconView");
            remoteImageView3 = null;
        }
        FrescoHelper.LJIIJJI(urlModel, remoteImageView3);
        setTextViewMarginStart(8.0f);
        RemoteImageView remoteImageView4 = this.a;
        if (remoteImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIconView");
        } else {
            remoteImageView = remoteImageView4;
        }
        remoteImageView.setVisibility(0);
    }

    public final void setIconImage(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res://");
        sb.append(getContext().getPackageName());
        sb.append('/');
        sb.append(i);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        RemoteImageView remoteImageView = this.a;
        RemoteImageView remoteImageView2 = null;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIconView");
            remoteImageView = null;
        }
        remoteImageView.setImageURI(uri);
        setTextViewMarginStart(8.0f);
        RemoteImageView remoteImageView3 = this.a;
        if (remoteImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIconView");
        } else {
            remoteImageView2 = remoteImageView3;
        }
        remoteImageView2.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileBottomTipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout.inflate(getContext(), R.layout.__res_0x7f0d2a30, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        RemoteImageView remoteImageView = this.a;
        ImageView imageView = null;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIconView");
            remoteImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, this);
        TextView textView = this.b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextView");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        ImageView imageView2 = this.c;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCloseView");
        } else {
            imageView = imageView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
    }

    public static void LIZ(ProfileBottomTipView profileBottomTipView, View view) {
        Integer numValueOf;
        C05MP c05mp;
        profileBottomTipView.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() != R.id.iv_icon && numValueOf.intValue() != R.id.tv_content) {
                if (numValueOf.intValue() == R.id.iv_close && (c05mp = profileBottomTipView.d) != null) {
                    c05mp.onCloseClick();
                }
            } else {
                C05MP c05mp2 = profileBottomTipView.d;
                if (c05mp2 != null) {
                    c05mp2.onItemClick();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(profileBottomTipView.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.ProfileBottomTipView", "com_ss_android_ugc_aweme_profile_ui_ProfileBottomTipView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(float f, float f2, float f3, float f4) {
        RemoteImageView remoteImageView = this.a;
        RemoteImageView remoteImageView2 = null;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIconView");
            remoteImageView = null;
        }
        remoteImageView.getLayoutParams().width = PandaViewUtils.LJIIL(f);
        RemoteImageView remoteImageView3 = this.a;
        if (remoteImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIconView");
            remoteImageView3 = null;
        }
        remoteImageView3.getLayoutParams().height = PandaViewUtils.LJIIL(f2);
        RemoteImageView remoteImageView4 = this.a;
        if (remoteImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIconView");
            remoteImageView4 = null;
        }
        ViewGroup.LayoutParams layoutParams = remoteImageView4.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(PandaViewUtils.LJIIL(f3));
        RemoteImageView remoteImageView5 = this.a;
        if (remoteImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIconView");
            remoteImageView5 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = remoteImageView5.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams2).leftMargin = PandaViewUtils.LJIIL(f3);
        RemoteImageView remoteImageView6 = this.a;
        if (remoteImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIconView");
            remoteImageView6 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = remoteImageView6.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams3).topMargin = PandaViewUtils.LJIIL(f4);
        RemoteImageView remoteImageView7 = this.a;
        if (remoteImageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIconView");
        } else {
            remoteImageView2 = remoteImageView7;
        }
        ViewGroup.LayoutParams layoutParams4 = remoteImageView2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams4).bottomMargin = PandaViewUtils.LJIIL(f4);
    }
}
