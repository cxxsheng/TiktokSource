package com.ss.android.ugc.aweme.shortvideo.widget;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C05U6;
import X.C0XNL;
import X.InterfaceC1386040m3z;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class AvDraftPublishView extends LinearLayout {
    public final View a;
    public final View b;
    public final View c;
    public final TextView d;
    public final TextView e;
    public final View f;
    public final ImageView g;
    public final TextView h;
    public InterfaceC1386040m3z i;
    public long j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AvDraftPublishView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final long getClickPublishTime() {
        return this.j;
    }

    public final void LJ() {
        View view = this.a;
        if (view != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams((int) UIUtils.dip2Px(context, 44.0f), -1));
        }
        View view2 = this.a;
        if (view2 != null) {
            view2.setBackground(null);
        }
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.__res_0x7f08303b);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.e.setCompoundDrawables(null, drawable, null, null);
        this.e.setCompoundDrawablePadding(0);
        this.e.setTextSize(11.0f);
    }

    public final void setClickPublishTime(long j) {
        this.j = j;
    }

    public final void setPublishBackground(int i) {
        this.b.setBackgroundResource(i);
    }

    public final void setPublishButtonText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.d.setText(text);
    }

    public final void setPublishTextColor(Integer num) {
        if (num != null) {
            this.d.setTextColor(num.intValue());
        }
    }

    public final void LIZ(boolean z) {
        if (z) {
            this.d.setAlpha(1.0f);
            this.e.setAlpha(1.0f);
        } else {
            this.d.setAlpha(0.34f);
            this.e.setAlpha(0.34f);
        }
    }

    public final void LIZIZ(final Function0<Unit> publish) {
        Intrinsics.checkNotNullParameter(publish, "publish");
        C05U6.LIZ(this.b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0TJC
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.d.setClickPublishTime(System.currentTimeMillis());
                publish.invoke();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1000L);
            }
        });
    }

    public final void LIZJ(final Function0<Unit> save) {
        Intrinsics.checkNotNullParameter(save, "save");
        C05U6.LIZ(this.a);
        View view = this.a;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0TJE
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1000L);
                }

                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    save.invoke();
                }
            });
        }
    }

    public final void setPublishButtonText(int i) {
        this.d.setText(getContext().getString(i));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.AvDraftPublishView", "com_ss_android_ugc_aweme_shortvideo_widget_AvDraftPublishView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPublishIcon(int i) {
        Drawable drawable = getContext().getResources().getDrawable(i);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.d.setCompoundDrawables(drawable, null, null, null);
        TextView textView = this.d;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setCompoundDrawablePadding((int) UIUtils.dip2Px(context, 4.0f));
    }

    public final void LIZLLL(int i, String contentString) {
        Intrinsics.checkNotNullParameter(contentString, "contentString");
        this.b.setContentDescription(getContext().getString(i));
        if (!StringsKt__StringsKt.isBlank(contentString)) {
            this.b.setContentDescription(contentString);
        }
    }

    public final void LJFF(int i, boolean z) {
        if (z) {
            setPublishIcon(R.drawable.__res_0x7f08278d);
            this.d.setText(getContext().getString(R.string.__res_0x7f1171f5));
            this.d.setContentDescription(getContext().getString(R.string.__res_0x7f1171f5));
        } else {
            setPublishIcon(R.drawable.__res_0x7f082a1c);
            if (i == 0) {
                return;
            }
            this.d.setText(getContext().getString(i));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AvDraftPublishView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.j = -1L;
        setOrientation(0);
        LinearLayout.inflate(context, R.layout.__res_0x7f0d0285, this);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ghs);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gh__res_0x7f0a2e4c);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_z_res_0x7f0a84e2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gic);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u7a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jlr);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lkn);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2a0_res_0x7f0ab831);
    }
}
