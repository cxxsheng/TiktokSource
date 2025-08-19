package com.ixigua.xgmediachooser.chooser.view.permission;

import X.AbstractViewOnClickListenerC680810QgO;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.ixigua.xgmediachooser.chooser.view.permission.MediaChooserPermissionController;
import com.ixigua.xgmediachooser.chooser.view.permission.XGMediaChooserPermissionView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class XGMediaChooserPermissionView extends LinearLayout {
    public final TextView a;
    public MediaChooserPermissionController b;
    public final View c;
    public View d;

    public final View getBackBtn() {
        return this.d;
    }

    public final MediaChooserPermissionController getPermissionController() {
        return this.b;
    }

    public final void setBackBtn(View view) {
        this.d = view;
    }

    public final void setPermissionController(MediaChooserPermissionController mediaChooserPermissionController) {
        this.b = mediaChooserPermissionController;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XGMediaChooserPermissionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractViewOnClickListenerC680810QgO abstractViewOnClickListenerC680810QgO = new AbstractViewOnClickListenerC680810QgO() { // from class: X.0QgK
            @Override // X.AbstractViewOnClickListenerC680810QgO
            public final void LIZ(View v) {
                MediaChooserPermissionController mediaChooserPermissionController;
                Intrinsics.checkNotNullParameter(v, "v");
                XGMediaChooserPermissionView xGMediaChooserPermissionView = this.e;
                xGMediaChooserPermissionView.getClass();
                int id = v.getId();
                TextView textView = xGMediaChooserPermissionView.a;
                if (textView != null && id == textView.getId()) {
                    MediaChooserPermissionController mediaChooserPermissionController2 = xGMediaChooserPermissionView.b;
                    if (mediaChooserPermissionController2 != null) {
                        mediaChooserPermissionController2.LIZIZ();
                        return;
                    }
                    return;
                }
                View view = xGMediaChooserPermissionView.d;
                if (view == null || id != view.getId() || (mediaChooserPermissionController = xGMediaChooserPermissionView.b) == null) {
                    return;
                }
                mediaChooserPermissionController.LIZIZ.gE();
            }
        };
        View.inflate(getContext(), R.layout.__res_0x7f0d4513, this);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y6m);
        this.a = textView;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bjw);
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, abstractViewOnClickListenerC680810QgO);
        }
        View view = this.d;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, abstractViewOnClickListenerC680810QgO);
        }
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_2_res_0x7f0a7ead);
    }
}
