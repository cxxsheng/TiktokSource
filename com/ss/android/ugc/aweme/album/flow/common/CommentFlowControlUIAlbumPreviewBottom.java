package com.ss.android.ugc.aweme.album.flow.common;

import X.C0XNL;
import X.C861903Ig;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommentFlowControlUIAlbumPreviewBottom extends FlowControlUIAlbumPreviewBottom {
    public DmtTextView a;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumPreviewBottom
    public DmtTextView getSureTextView() {
        return this.a;
    }

    public final DmtTextView getTextView() {
        return this.a;
    }

    public final void setTextView(DmtTextView dmtTextView) {
        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
        this.a = dmtTextView;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.flo.com.CommentFlowControlUIAlbumPreviewBottom", "com_ss_android_ugc_aweme_album_flow_common_CommentFlowControlUIAlbumPreviewBottom_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFlowControlUIAlbumPreviewBottom(Context context, MutableLiveData<Integer> mutableLiveData) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setVisibility(8);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1f19, (ViewGroup) null);
        viewInflate.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewInflate.getContext(), R.color.Transparent));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ea__res_0x7f0a2099);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
        if (mutableLiveData != null) {
            mutableLiveData.observe((ComponentActivity) context, new C861903Ig(new ALambdaS885S0100000_1(this, 58)));
        }
    }
}
