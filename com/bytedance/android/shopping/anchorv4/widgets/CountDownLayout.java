package com.bytedance.android.shopping.anchorv4.widgets;

import X.C04WG;
import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.FontStyle;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.ActivityTime;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.commerce.base.drawable.IGradientDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CountDownLayout extends FrameLayout {
    public Map<Integer, View> a;
    public final List<TextView> b;
    public final List<TextView> c;

    public final View LIZ(int i) {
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.wid.CountDownLayout", "com_bytedance_android_shopping_anchorv4_widgets_CountDownLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(ActivityTime activityTime) {
        int line;
        if (activityTime == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        UICountDown.Companion companion = UICountDown.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UICountDown countDown = companion.getCountDown(context, TimeUnit.SECONDS.toMillis(activityTime.getEndTime() - (System.currentTimeMillis() / 1000)), false);
        View viewLIZ = LIZ(R.id.w8);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(8);
        }
        TextElement activityDesc = activityTime.getActivityDesc();
        if (activityDesc != null) {
            TextElementView textElementView = (TextElementView) LIZ(R.id.w8);
            if (textElementView != null) {
                textElementView.LJIJJ(activityDesc);
            }
            View viewLIZ2 = LIZ(R.id.w8);
            if (viewLIZ2 != null) {
                viewLIZ2.setVisibility(0);
            }
        }
        if (countDown.getDay() > 0) {
            TextView textView = (TextView) LIZ(R.id.v__res_0x7f0a03cd);
            if (textView != null) {
                textView.setText(countDown.getDayString());
            }
            String dayString = countDown.getDayString();
            if (dayString != null && dayString.length() >= 3) {
                TextView textView2 = (TextView) LIZ(R.id.v__res_0x7f0a03cd);
                if (textView2 != null) {
                    textView2.setPadding(C357840Dtj.LIZIZ(2), C357840Dtj.LIZIZ(0), C357840Dtj.LIZIZ(2), C357840Dtj.LIZIZ(0));
                }
            } else {
                TextView textView3 = (TextView) LIZ(R.id.v__res_0x7f0a03cd);
                if (textView3 != null) {
                    textView3.setPadding(C357840Dtj.LIZIZ(0), C357840Dtj.LIZIZ(0), C357840Dtj.LIZIZ(0), C357840Dtj.LIZIZ(0));
                }
            }
            View viewLIZ3 = LIZ(R.id.v__res_0x7f0a03cd);
            if (viewLIZ3 != null) {
                viewLIZ3.setVisibility(0);
            }
            View viewLIZ4 = LIZ(R.id.v__res_0x7f0a03ce);
            if (viewLIZ4 != null) {
                viewLIZ4.setVisibility(0);
            }
        } else {
            View viewLIZ5 = LIZ(R.id.v__res_0x7f0a03cd);
            if (viewLIZ5 != null) {
                viewLIZ5.setVisibility(8);
            }
            View viewLIZ6 = LIZ(R.id.v__res_0x7f0a03ce);
            if (viewLIZ6 != null) {
                viewLIZ6.setVisibility(8);
            }
        }
        TextView textView4 = (TextView) LIZ(R.id.wa);
        if (textView4 != null) {
            textView4.setText(countDown.getHourString());
        }
        View viewLIZ7 = LIZ(R.id.wa);
        if (viewLIZ7 != null) {
            viewLIZ7.setVisibility(0);
        }
        View viewLIZ8 = LIZ(R.id.v__res_0x7f0a03cb);
        if (viewLIZ8 != null) {
            viewLIZ8.setVisibility(0);
        }
        TextView textView5 = (TextView) LIZ(R.id.wb);
        if (textView5 != null) {
            textView5.setText(countDown.getMinuteString());
        }
        View viewLIZ9 = LIZ(R.id.wb);
        if (viewLIZ9 != null) {
            viewLIZ9.setVisibility(0);
        }
        View viewLIZ10 = LIZ(R.id.v_);
        if (viewLIZ10 != null) {
            viewLIZ10.setVisibility(0);
        }
        TextView textView6 = (TextView) LIZ(R.id.wc);
        if (textView6 != null) {
            textView6.setText(countDown.getSecondString());
        }
        View viewLIZ11 = LIZ(R.id.wc);
        if (viewLIZ11 != null) {
            viewLIZ11.setVisibility(0);
        }
        FontStyle countDownTextStyle = activityTime.getCountDownTextStyle();
        if (countDownTextStyle != null) {
            for (TextView textView7 : this.b) {
                if (textView7 != null) {
                    textView7.setTextSize(countDownTextStyle.getFontSize());
                    if (countDownTextStyle.getLine() >= 1) {
                        line = countDownTextStyle.getLine();
                    } else {
                        line = UserPublishActiveness.INVALID_VALUE;
                    }
                    textView7.setMaxLines(line);
                    textView7.setEllipsize(TextUtils.TruncateAt.END);
                    textView7.setTextColor(C04WG.LIZ(0, countDownTextStyle.getTextColor()));
                    if (countDownTextStyle.getFontWeight() >= 500) {
                        textView7.setTypeface(textView7.getTypeface(), 1);
                    }
                }
            }
        }
        final String countDownTextBgColor = activityTime.getCountDownTextBgColor();
        if (countDownTextBgColor != null) {
            for (View view : this.c) {
                if (view != null) {
                    view.setBackgroundDrawable(DrawableDslKt.shapeDrawable(new Function1<IGradientDrawable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.widgets.CountDownLayout$bindNumViewBgColor$bgDrawable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(IGradientDrawable iGradientDrawable) {
                            IGradientDrawable shapeDrawable = iGradientDrawable;
                            Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
                            shapeDrawable.setSolidColor(C04WG.LIZ(0, countDownTextBgColor));
                            shapeDrawable.corners(AFLambdaS359S0000000_7.get$arr$(146));
                            return Unit.INSTANCE;
                        }
                    }));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CountDownLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        FrameLayout.inflate(context, R.layout.__res_0x7f0d33fb, this);
        this.b = CollectionsKt__CollectionsKt.listOf((Object[]) new TextView[]{LIZ(R.id.v__res_0x7f0a03cd), LIZ(R.id.v__res_0x7f0a03ce), LIZ(R.id.wa), LIZ(R.id.v__res_0x7f0a03cb), LIZ(R.id.wb), LIZ(R.id.v_), LIZ(R.id.wc)});
        this.c = CollectionsKt__CollectionsKt.listOf((Object[]) new TextView[]{LIZ(R.id.v__res_0x7f0a03cd), LIZ(R.id.wa), LIZ(R.id.wb), LIZ(R.id.wc)});
    }
}
