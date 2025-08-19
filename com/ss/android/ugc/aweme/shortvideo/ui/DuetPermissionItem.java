package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DuetPermissionItem extends ConstraintLayout {
    public Map<Integer, View> a;

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.DuetPermissionItem", "com_ss_android_ugc_aweme_shortvideo_ui_DuetPermissionItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuetPermissionItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void H1(DuetPermissionItem duetPermissionItem, boolean z) {
        if (z) {
            ((ImageView) duetPermissionItem.D1(R.id.kbx)).setVisibility(0);
        } else {
            ((ImageView) duetPermissionItem.D1(R.id.kbx)).setVisibility(8);
        }
    }

    public static void E1(DuetPermissionItem duetPermissionItem, int i) {
        duetPermissionItem.getClass();
        StringBuilder sb = new StringBuilder();
        if (i != 0) {
            if (i != 1) {
                if (i == 3) {
                    String string = duetPermissionItem.getContext().getString(R.string.__res_0x7f1164b2);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    sb.append(string);
                }
            } else {
                String string2 = duetPermissionItem.getContext().getString(R.string.__res_0x7f11b5d8);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                sb.append(string2);
            }
        } else {
            String string3 = duetPermissionItem.getContext().getString(R.string.open_duet_permission);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            sb.append(string3);
        }
        ((TextView) duetPermissionItem.D1(R.id.tv_title)).setText(sb.toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuetPermissionItem(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1df2, this, true);
    }
}
