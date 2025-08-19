package com.ss.android.ugc.aweme.geofencing;

import X.C0XNL;
import X.C427150GiE;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.widgetcompat.RemoteImageView;
import defpackage.v2;

/* loaded from: classes11.dex */
public class PublishSettingItem extends LinearLayout {
    public final RemoteImageView a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;
    public final View e;
    public final TextView f;
    public final View g;
    public final ImageView h;
    public final FrameLayout i;

    public int getLayoutID() {
        return R.layout.__res_0x7f0d02af;
    }

    public int getPointColor() {
        return -1;
    }

    public void setEnable(boolean z) {
    }

    public ImageView getIconRight() {
        return this.h;
    }

    public RemoteImageView getLeftDrawableView() {
        return this.a;
    }

    public void setDrawableLeft(Drawable drawable) {
        this.a.setImageDrawable(drawable);
    }

    public void setDrawableRight(int i) {
        this.h.setImageResource(i);
    }

    public void setRightIconListener(View.OnClickListener onClickListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, onClickListener);
    }

    public void setSubtitle(String str) {
        this.f.setText(str);
    }

    public void setSubtitleAlpha(float f) {
        this.f.setAlpha(f);
    }

    public void setTitleSpannable(SpannableString spannableString) {
        this.c.setText(spannableString);
    }

    public void setDrawableLeft(int i) {
        this.a.setImageResource(i);
    }

    public void setDrawableRight(Drawable drawable) {
        this.h.setImageDrawable(drawable);
    }

    public final void setSubTitleTextColor(int i) {
        this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
    }

    public void setSubtitle(int i) {
        this.f.setText(i);
    }

    public void setTitle(String str) {
        this.c.setText(str);
        this.c.setCompoundDrawables(null, null, null, null);
    }

    public void setSingleLine(boolean z) {
        if (z) {
            this.c.setSingleLine(true);
        } else {
            this.c.setSingleLine(false);
        }
        this.c.setEllipsize(TextUtils.TruncateAt.END);
    }

    public void setSubtitleMaxWidth(int i) {
        this.f.setSingleLine();
        this.f.setEllipsize(TextUtils.TruncateAt.END);
        this.f.setMaxWidth(i);
    }

    public void setTitle(int i) {
        this.c.setText(i);
        this.c.setCompoundDrawables(null, null, null, null);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.geofencing.PublishSettingItem", "com_ss_android_ugc_aweme_geofencing_PublishSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setSubtitleLeftMargin(double d) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f.getLayoutParams();
        layoutParams.leftMargin = C427150GiE.LIZIZ(getContext(), d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams);
        this.f.setSingleLine();
        this.f.setEllipsize(TextUtils.TruncateAt.END);
    }

    public void setTagText(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.d.setVisibility(0);
            this.d.setText(str);
            this.e.setVisibility(0);
        } else {
            this.d.setVisibility(8);
            this.e.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PublishSettingItem(android.content.Context r6, android.util.AttributeSet r7) {
        /*
            r5 = this;
            r2 = 0
            r5.<init>(r6, r7, r2)
            boolean r0 = com.ss.android.ugc.aweme.property.PublishLayoutImprove.LIZIZ
            r3 = 1
            if (r0 == 0) goto Lb5
            boolean r0 = r6 instanceof X.C0QLV
            if (r0 == 0) goto Lb5
            r1 = r6
            X.0QLV r1 = (X.C0QLV) r1
            X.0cU2 r0 = r1.getInflater()
            boolean r0 = r0 instanceof X.C1180380giH
            if (r0 == 0) goto Lb5
            X.0cU2 r1 = r1.getInflater()
            X.0giH r1 = (X.C1180380giH) r1
            int r0 = r5.getLayoutID()
            android.view.View r0 = r1.getView(r0, r5, r3)
            r5.g = r0
        L28:
            r0 = 2131396596(0x7f0a87f4, float:1.8413937E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            com.ss.android.ugc.aweme.widgetcompat.RemoteImageView r0 = (com.ss.android.ugc.aweme.widgetcompat.RemoteImageView) r0
            r5.a = r0
            r0 = 2131396592(0x7f0a87f0, float:1.841393E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5.c = r0
            r0 = 2131396633(0x7f0a8819, float:1.8414012E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5.d = r0
            r0 = 2131396587(0x7f0a87eb, float:1.841392E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            r5.e = r0
            r0 = 2131396630(0x7f0a8816, float:1.8414006E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5.f = r0
            r0 = 2131396594(0x7f0a87f2, float:1.8413933E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r5.b = r4
            r0 = 2131380927(0x7f0a4abf, float:1.8382157E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r5.h = r0
            r0 = 2131395052(0x7f0a81ec, float:1.8410806E38)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            r0 = 2131396618(0x7f0a880a, float:1.8413982E38)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            r0 = 2131399075(0x7f0a91a3, float:1.8418965E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r5.i = r0
            int r1 = r5.getPointColor()
            r0 = -1
            if (r1 != r0) goto L92
            r2 = 1
        L92:
            r0 = 2131241527(0x7f082a37, float:1.809942E38)
            android.graphics.drawable.Drawable r3 = androidx.appcompat.content.res.AppCompatResources.getDrawable(r6, r0)
            if (r2 != 0) goto La2
            int r2 = r5.getPointColor()
            if (r3 != 0) goto La6
            r3 = 0
        La2:
            r4.setImageDrawable(r3)
            return
        La6:
            android.graphics.drawable.Drawable r3 = r3.mutate()
            android.graphics.PorterDuffColorFilter r1 = new android.graphics.PorterDuffColorFilter
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_IN
            r1.<init>(r2, r0)
            r3.setColorFilter(r1)
            goto La2
        Lb5:
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r6)
            int r0 = r5.getLayoutID()
            android.view.View r0 = r1.inflate(r0, r5)
            r5.g = r0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.geofencing.PublishSettingItem.<init>(android.content.Context, android.util.AttributeSet):void");
    }
}
