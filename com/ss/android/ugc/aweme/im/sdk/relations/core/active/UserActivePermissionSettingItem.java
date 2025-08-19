package com.ss.android.ugc.aweme.im.sdk.relations.core.active;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class UserActivePermissionSettingItem extends FrameLayout {
    public int a;
    public int b;
    public boolean c;
    public String d;
    public final AppCompatImageView e;
    public final DmtTextView f;
    public final AppCompatImageView g;
    public final AppCompatImageView h;

    public final String getDefaultContentDescription() {
        return this.d;
    }

    public final View getIvEidt() {
        return this.e;
    }

    public final int getMPermission() {
        return this.a;
    }

    public final int getMSelectNumber() {
        return this.b;
    }

    public final boolean getMSelected() {
        return this.c;
    }

    public final void setMPermission(int i) {
        this.a = i;
    }

    public final void setMSelectNumber(int i) {
        this.b = i;
    }

    public final void setMSelected(boolean z) {
        this.c = z;
    }

    public final void setDefaultContentDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
    }

    public final String LIZ(int i) {
        String string = getContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.co.act8.UserActivePermissionSettingItem", "com_ss_android_ugc_aweme_im_sdk_relations_core_active_UserActivePermissionSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSelect(boolean z) {
        this.c = z;
        if (z) {
            AppCompatImageView appCompatImageView = this.h;
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(0);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.d);
            sb.append(LIZ(R.string.__res_0x7f114ca2));
            sb.append(LIZ(R.string.__res_0x7f114c97));
            setContentDescription(StringBuilderCache.release(sb));
        } else {
            AppCompatImageView appCompatImageView2 = this.h;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setVisibility(8);
            }
        }
        LIZIZ(this.a, this.b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserActivePermissionSettingItem(Context context, AttributeSet attributeSet) throws Throwable {
        View view;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = "";
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0406ee});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19fe, this, true);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            if (!z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yum).setVisibility(8);
            }
            this.e = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mw_);
            this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
            this.g = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_icon);
            this.h = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kbx);
        }
        AppCompatImageView appCompatImageView = this.e;
        Object parent = appCompatImageView != null ? appCompatImageView.getParent() : null;
        if ((parent instanceof View) && (view = (View) parent) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.045E
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object parent2;
                    Rect rect = new Rect();
                    AppCompatImageView appCompatImageView2 = this.a.e;
                    if (appCompatImageView2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(appCompatImageView2, rect);
                    }
                    int iDp2px = UnitUtils.dp2px(14.0d);
                    rect.left -= iDp2px;
                    rect.top -= iDp2px;
                    rect.right += iDp2px;
                    rect.bottom += iDp2px;
                    AppCompatImageView appCompatImageView3 = this.a.e;
                    if (appCompatImageView3 != null) {
                        parent2 = appCompatImageView3.getParent();
                    } else {
                        parent2 = null;
                    }
                    Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                    ((View) parent2).setTouchDelegate(new TouchDelegate(rect, this.a.e));
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r9, int r10) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActivePermissionSettingItem.LIZIZ(int, int):void");
    }
}
