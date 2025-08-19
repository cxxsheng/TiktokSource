package com.ss.android.ugc.aweme.backflow;

import X.C0XNL;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.backflow.experiment.ImShareReflowDialogExp;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.ShareExtraInfo;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharerView extends LinearLayout {
    public static final /* synthetic */ int e = 0;
    public RemoteImageView a;
    public TextView b;
    public TextView c;
    public Schema d;

    public final void setTextSize(float f) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextSize(2, f);
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setTextSize(2, f);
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bac.SharerView", "com_ss_android_ugc_aweme_backflow_SharerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3340, this);
        this.a = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x6__res_0x7f0a9db4);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x6_);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x6__res_0x7f0a9db7);
    }

    public final void LIZ(Schema scheme, boolean z) {
        boolean z2;
        String shareUserName;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        this.d = scheme;
        if (((Number) ImShareReflowDialogExp.LIZ.getValue()).intValue() == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        Schema schema = null;
        if (z2) {
            Schema schema2 = this.d;
            if (schema2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mScheme");
                schema2 = null;
            }
            ShareExtraInfo shareExtraInfo = schema2.getShareExtraInfo();
            if (shareExtraInfo != null) {
                shareUserName = shareExtraInfo.getShareUserNameWithRemark();
            } else {
                shareUserName = null;
            }
        } else {
            Schema schema3 = this.d;
            if (schema3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mScheme");
                schema3 = null;
            }
            shareUserName = schema3.getShareUserName();
        }
        if (this.d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mScheme");
        }
        if (!TextUtils.isEmpty(shareUserName)) {
            TextView textView = this.b;
            Intrinsics.checkNotNull(textView);
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                sb.append(shareUserName);
                shareUserName = StringBuilderCache.release(sb);
            }
            textView.setText(shareUserName);
            Schema schema4 = this.d;
            if (schema4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mScheme");
                schema4 = null;
            }
            if (schema4.getShareUserAvatar() != null && !z) {
                RemoteImageView remoteImageView = this.a;
                Intrinsics.checkNotNull(remoteImageView);
                Schema schema5 = this.d;
                if (schema5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mScheme");
                } else {
                    schema = schema5;
                }
                FrescoHelper.LJIIJJI(schema.getShareUserAvatar(), remoteImageView);
                return;
            }
            RemoteImageView remoteImageView2 = this.a;
            Intrinsics.checkNotNull(remoteImageView2);
            remoteImageView2.setVisibility(8);
            return;
        }
        setVisibility(8);
    }
}
