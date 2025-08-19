package com.bytedance.android.ui.ec.widget.titlebar;

import X.C0XNL;
import X.C1395505Rm;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.base.widget.icon.IconImageView;
import com.bytedance.android.ui.base.widget.round.RoundConstraintLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class ECTitleBar extends RoundConstraintLayout {
    public Map<Integer, View> c;
    public CharSequence d;
    public CharSequence e;
    public CharSequence f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public ColorStateList l;

    /* renamed from: m, reason: collision with root package name */
    public ColorStateList f7314m;
    public ColorStateList n;
    public ColorStateList o;
    public Drawable p;
    public Drawable q;

    public final void E1() {
        if (this.i) {
            ColorStateList colorStateList = this.l;
            if (colorStateList != null) {
                IconImageView iconImageView = (IconImageView) D1(R.id.m8c);
                if (iconImageView != null) {
                    iconImageView.setIconColor(colorStateList);
                }
            } else {
                IconImageView iconImageView2 = (IconImageView) D1(R.id.m8c);
                if (iconImageView2 != null) {
                    IconImageView.LJIIIIZZ(iconImageView2);
                }
            }
        }
        if (this.j) {
            ColorStateList colorStateList2 = this.f7314m;
            if (colorStateList2 != null) {
                IconImageView iconImageView3 = (IconImageView) D1(R.id.nf__res_0x7f0a5a76);
                if (iconImageView3 != null) {
                    iconImageView3.setIconColor(colorStateList2);
                    return;
                }
                return;
            }
            IconImageView iconImageView4 = (IconImageView) D1(R.id.nf__res_0x7f0a5a76);
            if (iconImageView4 == null) {
                return;
            }
            IconImageView.LJIIIIZZ(iconImageView4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        final ArrayList arrayList = new ArrayList();
        View viewD1 = D1(R.id.m8c);
        if (viewD1 != null && viewD1.getVisibility() == 0) {
            arrayList.add(viewD1);
        }
        View viewD12 = D1(R.id.tv_left);
        if (viewD12 != null && viewD12.getVisibility() == 0) {
            arrayList.add(viewD12);
        }
        View viewD13 = D1(R.id.nf__res_0x7f0a5a76);
        if (viewD13 != null && viewD13.getVisibility() == 0) {
            arrayList.add(viewD13);
        }
        View viewD14 = D1(R.id.tv_right);
        if (viewD14 != null && viewD14.getVisibility() == 0) {
            arrayList.add(viewD14);
        }
        final int dimension = (int) getResources().getDimension(R.dimen.__res_0x7f07052b);
        final int dimension2 = (int) getResources().getDimension(R.dimen.__res_0x7f07052b);
        final C1395505Rm c1395505Rm = new C1395505Rm(this);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.045X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<View> list = arrayList;
                int i = dimension;
                int i2 = dimension2;
                C1395505Rm c1395505Rm2 = c1395505Rm;
                for (View view : list) {
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
                    int iWidth = (i - rect.width()) / 2;
                    int iHeight = (i2 - rect.height()) / 2;
                    if (iWidth < 0) {
                        iWidth = 0;
                    }
                    if (iHeight < 0) {
                        iHeight = 0;
                    }
                    rect.left -= iWidth;
                    rect.top -= iHeight;
                    rect.right += iWidth;
                    rect.bottom += iHeight;
                    TouchDelegate touchDelegate = new TouchDelegate(rect, view);
                    c1395505Rm2.getClass();
                    ((ArrayList) c1395505Rm2.LIZ).add(touchDelegate);
                }
                this.setTouchDelegate(c1395505Rm);
            }
        });
    }

    public final void setLeftIconClickListener(View.OnClickListener onClickListener) {
        View viewD1 = D1(R.id.m8c);
        if (viewD1 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewD1, onClickListener);
        }
    }

    public final void setLeftTextClickListener(View.OnClickListener onClickListener) {
        View viewD1 = D1(R.id.tv_left);
        if (viewD1 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewD1, onClickListener);
        }
    }

    public final void setRightIconClickListener(View.OnClickListener onClickListener) {
        View viewD1 = D1(R.id.nf__res_0x7f0a5a76);
        if (viewD1 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewD1, onClickListener);
        }
    }

    public final void setRightTextClickListener(View.OnClickListener onClickListener) {
        View viewD1 = D1(R.id.tv_right);
        if (viewD1 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewD1, onClickListener);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECTitleBar(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setLeftIconColor(int i) {
        IconImageView iconImageView;
        if (i != 0) {
            this.l = ColorStateList.valueOf(i);
        }
        ColorStateList colorStateList = this.l;
        if (colorStateList != null && (iconImageView = (IconImageView) D1(R.id.m8c)) != null) {
            iconImageView.setIconColor(colorStateList);
        }
    }

    public final void setLeftIconDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.p = drawable;
        AppCompatImageView appCompatImageView = (AppCompatImageView) D1(R.id.m8c);
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(drawable);
        }
        E1();
    }

    public final void setLeftText(CharSequence leftText) {
        Intrinsics.checkNotNullParameter(leftText, "leftText");
        this.f = leftText;
        TextView textView = (TextView) D1(R.id.tv_left);
        if (textView != null) {
            textView.setText(leftText);
        }
    }

    public final void setLeftTextColor(int i) {
        TextView textView;
        if (i != 0) {
            this.n = ColorStateList.valueOf(i);
        }
        ColorStateList colorStateList = this.n;
        if (colorStateList != null && (textView = (TextView) D1(R.id.tv_left)) != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public final void setRightIconColor(int i) {
        IconImageView iconImageView;
        if (i != 0) {
            this.f7314m = ColorStateList.valueOf(i);
        }
        ColorStateList colorStateList = this.f7314m;
        if (colorStateList != null && (iconImageView = (IconImageView) D1(R.id.nf__res_0x7f0a5a76)) != null) {
            iconImageView.setIconColor(colorStateList);
        }
    }

    public final void setRightIconDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.q = drawable;
        AppCompatImageView appCompatImageView = (AppCompatImageView) D1(R.id.nf__res_0x7f0a5a76);
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(drawable);
        }
        E1();
    }

    public final void setRightText(CharSequence rightText) {
        Intrinsics.checkNotNullParameter(rightText, "rightText");
        this.e = rightText;
        TextView textView = (TextView) D1(R.id.tv_right);
        if (textView != null) {
            textView.setText(rightText);
        }
    }

    public final void setRightTextColor(int i) {
        TextView textView;
        if (i != 0) {
            this.o = ColorStateList.valueOf(i);
        }
        ColorStateList colorStateList = this.o;
        if (colorStateList != null && (textView = (TextView) D1(R.id.tv_right)) != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public final void setTitleText(CharSequence titleText) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.d = titleText;
        TextView textView = (TextView) D1(R.id.tv_title);
        if (textView != null) {
            textView.setText(titleText);
        }
    }

    public final View D1(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.ui.base.widget.round.RoundConstraintLayout, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.tit.ECTitleBar", "com_bytedance_android_ui_ec_widget_titlebar_ECTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECTitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECTitleBar(Context context, AttributeSet attributeSet, int i) throws Throwable {
        TextView textView;
        TextView textView2;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new LinkedHashMap();
        this.d = "";
        this.e = "";
        this.f = "";
        this.i = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0da1, this, true);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040640, R.attr.__res_0x7f0406c3, R.attr.__res_0x7f040823, R.attr.__res_0x7f04082c, R.attr.__res_0x7f04082d, R.attr.__res_0x7f04082e, R.attr.__res_0x7f040968, R.attr.__res_0x7f040a8b, R.attr.__res_0x7f040a91, R.attr.__res_0x7f040b02, R.attr.__res_0x7f040b03, R.attr.__res_0x7f040b0b, R.attr.__res_0x7f040b0c, R.attr.__res_0x7f040c2e, R.attr.__res_0x7f040c42, R.attr.__res_0x7f040c47, R.attr.__res_0x7f040ddd});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            String string = typedArrayObtainStyledAttributes.getString(13);
            this.d = string == null ? "" : string;
            float dimension = typedArrayObtainStyledAttributes.getDimension(16, TypedValue.applyDimension(1, 17.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(5, TypedValue.applyDimension(1, 15.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float dimension3 = typedArrayObtainStyledAttributes.getDimension(12, TypedValue.applyDimension(1, 15.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            String string2 = typedArrayObtainStyledAttributes.getString(3);
            this.f = string2 == null ? "" : string2;
            String string3 = typedArrayObtainStyledAttributes.getString(6);
            this.e = string3 != null ? string3 : "";
            boolean z = typedArrayObtainStyledAttributes.getBoolean(14, this.g);
            this.g = z;
            boolean z2 = typedArrayObtainStyledAttributes.getBoolean(7, true);
            this.i = z2;
            boolean z3 = typedArrayObtainStyledAttributes.getBoolean(8, this.h);
            this.h = z3;
            boolean z4 = typedArrayObtainStyledAttributes.getBoolean(15, this.j);
            this.j = z4;
            boolean z5 = typedArrayObtainStyledAttributes.getBoolean(0, this.k);
            this.k = z5;
            this.l = typedArrayObtainStyledAttributes.getColorStateList(2);
            this.f7314m = typedArrayObtainStyledAttributes.getColorStateList(9);
            this.n = typedArrayObtainStyledAttributes.getColorStateList(4);
            this.o = typedArrayObtainStyledAttributes.getColorStateList(11);
            this.p = typedArrayObtainStyledAttributes.getDrawable(1);
            this.q = typedArrayObtainStyledAttributes.getDrawable(10);
            typedArrayObtainStyledAttributes.recycle();
            TextView textView3 = (TextView) D1(R.id.tv_title);
            if (textView3 != null) {
                textView3.setText(this.d);
                textView3.setTextSize(0, dimension);
            }
            if (z) {
                ImageView imageView = (ImageView) D1(R.id.m8c);
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                TextView textView4 = (TextView) D1(R.id.tv_left);
                if (textView4 != null) {
                    textView4.setVisibility(0);
                    textView4.setText(this.f);
                    textView4.setTextSize(0, dimension2);
                }
            } else if (z2) {
                ImageView imageView2 = (ImageView) D1(R.id.m8c);
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                View viewD1 = D1(R.id.tv_left);
                if (viewD1 != null) {
                    viewD1.setVisibility(8);
                }
            } else {
                ImageView imageView3 = (ImageView) D1(R.id.m8c);
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                View viewD12 = D1(R.id.tv_left);
                if (viewD12 != null) {
                    viewD12.setVisibility(8);
                }
            }
            if (z3) {
                ImageView imageView4 = (ImageView) D1(R.id.nf__res_0x7f0a5a76);
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
                TextView textView5 = (TextView) D1(R.id.tv_right);
                if (textView5 != null) {
                    textView5.setVisibility(0);
                    textView5.setText(this.e);
                    textView5.setTextSize(0, dimension3);
                }
            } else if (z4) {
                ImageView imageView5 = (ImageView) D1(R.id.nf__res_0x7f0a5a76);
                if (imageView5 != null) {
                    imageView5.setVisibility(0);
                }
                View viewD13 = D1(R.id.tv_right);
                if (viewD13 != null) {
                    viewD13.setVisibility(8);
                }
            } else {
                ImageView imageView6 = (ImageView) D1(R.id.nf__res_0x7f0a5a76);
                if (imageView6 != null) {
                    imageView6.setVisibility(8);
                }
                View viewD14 = D1(R.id.tv_right);
                if (viewD14 != null) {
                    viewD14.setVisibility(8);
                }
            }
            if (z5) {
                View viewD15 = D1(R.id.evc);
                if (viewD15 != null) {
                    viewD15.setVisibility(8);
                }
            } else {
                View viewD16 = D1(R.id.evc);
                if (viewD16 != null) {
                    viewD16.setVisibility(0);
                }
            }
            if (this.p != null && (appCompatImageView2 = (AppCompatImageView) D1(R.id.m8c)) != null) {
                appCompatImageView2.setImageDrawable(this.p);
            }
            if (this.q != null && (appCompatImageView = (AppCompatImageView) D1(R.id.nf__res_0x7f0a5a76)) != null) {
                appCompatImageView.setImageDrawable(this.q);
            }
            E1();
            ColorStateList colorStateList = this.n;
            if (colorStateList != null && (textView2 = (TextView) D1(R.id.tv_left)) != null) {
                textView2.setTextColor(colorStateList);
            }
            ColorStateList colorStateList2 = this.o;
            if (colorStateList2 != null && (textView = (TextView) D1(R.id.tv_right)) != null) {
                textView.setTextColor(colorStateList2);
            }
        }
    }
}
