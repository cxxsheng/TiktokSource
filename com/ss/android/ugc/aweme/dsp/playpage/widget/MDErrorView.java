package com.ss.android.ugc.aweme.dsp.playpage.widget;

import X.C0XNL;
import X.C1900440zRf;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.DspLargeFontAdaptionExp;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.ui.DspLargeFontUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MDErrorView extends LinearLayout {
    public ImageView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public String e;
    public String f;
    public String g;

    public final void LIZ() {
        TextView textView;
        ImageView imageView = this.a;
        if (imageView != null) {
            Lazy lazy = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(imageView, null);
        }
        if (DspLargeFontAdaptionExp.LIZ() && (textView = this.d) != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = -2;
            }
            int iLIZLLL = C1900440zRf.LIZLLL(R.dimen.__res_0x7f070759);
            textView.setPadding(0, iLIZLLL, 0, iLIZLLL);
        }
    }

    public final void LIZIZ() {
        if (!TiktokSkinHelper.isNightMode()) {
            return;
        }
        getContext().getApplicationInfo();
        ImageView imageView = this.a;
        if (imageView != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageDrawable(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0840bf));
        }
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(ResourcesCompat.getColor(getResources(), R.color.TextReverse, getContext().getTheme()));
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setTextColor(ResourcesCompat.getColor(getResources(), R.color.TextReverse3, getContext().getTheme()));
        }
        TextView textView3 = this.d;
        if (textView3 != null) {
            textView3.setTextColor(ResourcesCompat.getColor(textView3.getResources(), R.color.TextReverse, textView3.getContext().getTheme()));
            textView3.setBackgroundResource(R.drawable.__res_0x7f084593);
        }
    }

    public final void setLogo(int i) {
        ImageView imageView = this.a;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    public final void setRetryClickListener(View.OnClickListener onClickListener) {
        TextView textView = this.d;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, onClickListener);
        }
    }

    public final void setImageVisibility(boolean z) {
        int i;
        ImageView imageView = this.a;
        if (imageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    public final void setLogoLight(int i) {
        ImageView imageView = this.a;
        if (imageView != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageDrawable(ThemeHelperKt.getLightDrawable(context, i));
        }
    }

    public final void setLogoNight(int i) {
        ImageView imageView = this.a;
        if (imageView != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageDrawable(ThemeHelperKt.getNightDrawable(context, i));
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
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.w.MDErrorView", "com_ss_android_ugc_aweme_dsp_playpage_widget_MDErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public MDErrorView(Context context, AttributeSet attributeSet) throws Throwable {
        String string;
        String string2;
        CharSequence text;
        CharSequence text2;
        CharSequence text3;
        super(context, attributeSet, 0);
        setOrientation(1);
        setGravity(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2457, this, true);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.logo);
        this.a = imageView;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f0840bf);
        }
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hv__res_0x7f0a36c9);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hv__res_0x7f0a36c8);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hv_);
        TextView textView = this.b;
        String string3 = null;
        if (textView != null && (text3 = textView.getText()) != null) {
            string = text3.toString();
        } else {
            string = null;
        }
        this.e = string;
        TextView textView2 = this.c;
        if (textView2 != null && (text2 = textView2.getText()) != null) {
            string2 = text2.toString();
        } else {
            string2 = null;
        }
        this.f = string2;
        TextView textView3 = this.d;
        if (textView3 != null && (text = textView3.getText()) != null) {
            string3 = text.toString();
        }
        this.g = string3;
    }

    public final void LIZJ(String str, String str2, String str3) {
        if (str != null) {
            if (str.length() == 0) {
                TextView textView = this.b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            } else {
                TextView textView2 = this.b;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                TextView textView3 = this.b;
                if (textView3 != null) {
                    textView3.setText(str);
                }
            }
        }
        if (str2 != null) {
            if (str2.length() == 0) {
                TextView textView4 = this.c;
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
            } else {
                TextView textView5 = this.c;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
                TextView textView6 = this.c;
                if (textView6 != null) {
                    textView6.setText(str2);
                }
            }
        }
        if (str3 != null) {
            if (str3.length() == 0) {
                TextView textView7 = this.d;
                if (textView7 != null) {
                    textView7.setVisibility(8);
                    return;
                }
                return;
            }
            TextView textView8 = this.d;
            if (textView8 != null) {
                textView8.setVisibility(0);
            }
            TextView textView9 = this.d;
            if (textView9 == null) {
                return;
            }
            textView9.setText(str3);
        }
    }
}
