package com.ss.android.ugc.aweme.playable.feed.view;

import X.C0XNL;
import Y.ACListenerS29S1100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PlayableComplianceView extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    private final TextView getAppPermissionTextView() {
        return (TextView) this.c.getValue();
    }

    private final TextView getAppPrivacyTextView() {
        return (TextView) this.d.getValue();
    }

    private final TextView getCompanyNameTextView() {
        return (TextView) this.a.getValue();
    }

    private final TextView getVersionTextView() {
        return (TextView) this.b.getValue();
    }

    private final void setAppPermissionTextView(String str) {
        TextView appPermissionTextView = getAppPermissionTextView();
        if (appPermissionTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appPermissionTextView, new ACListenerS29S1100000_2(this, str, 34));
        }
    }

    private final void setAppPrivacyTextView(String str) {
        TextView appPrivacyTextView = getAppPrivacyTextView();
        if (appPrivacyTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appPrivacyTextView, new ACListenerS29S1100000_2(this, str, 35));
        }
    }

    private final void setCompanyNameTextView(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开发者：");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        TextView companyNameTextView = getCompanyNameTextView();
        if (companyNameTextView != null) {
            companyNameTextView.setText(strRelease);
        }
    }

    private final void setVersionTextView(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("版本：");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        TextView versionTextView = getVersionTextView();
        if (versionTextView != null) {
            versionTextView.setText(strRelease);
        }
    }

    public final void D1(PkgInfos pkgInfos) {
        String developerName;
        String versionName;
        String permissionUrl;
        String policyUrl = null;
        if (pkgInfos != null) {
            developerName = pkgInfos.getDeveloperName();
        } else {
            developerName = null;
        }
        setCompanyNameTextView(developerName);
        if (pkgInfos != null) {
            versionName = pkgInfos.getVersionName();
        } else {
            versionName = null;
        }
        setVersionTextView(versionName);
        if (pkgInfos != null) {
            permissionUrl = pkgInfos.getPermissionUrl();
        } else {
            permissionUrl = null;
        }
        setAppPermissionTextView(permissionUrl);
        if (pkgInfos != null) {
            policyUrl = pkgInfos.getPolicyUrl();
        }
        setAppPrivacyTextView(policyUrl);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableComplianceView", "com_ss_android_ugc_aweme_playable_feed_view_PlayableComplianceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayableComplianceView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS870S0100000_39(this, 516));
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS870S0100000_39(this, 517));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS870S0100000_39(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS870S0100000_39(this, 515));
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2803, this);
    }
}
