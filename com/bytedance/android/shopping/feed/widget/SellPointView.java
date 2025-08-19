package com.bytedance.android.shopping.feed.widget;

import X.C0XNL;
import X.C10894047t;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.response.anchorv3.ProductLeaderBoardEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes53.dex */
public final class SellPointView extends OneRowLinearLayout {
    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0 && view != null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
            layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        super.addView(view);
    }

    @Override // com.bytedance.android.shopping.feed.widget.OneRowLinearLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.SellPointView", "com_bytedance_android_shopping_feed_widget_SellPointView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(PromotionProductStruct promotion) {
        String goodRatio;
        ProductLeaderBoardEntryStruct leaderBoardEntry;
        String content;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        PromotionProductAuthorEntriesStruct entryInfo = promotion.getEntryInfo();
        if (entryInfo != null && (leaderBoardEntry = entryInfo.getLeaderBoardEntry()) != null) {
            Integer rank = leaderBoardEntry.getRank();
            if (rank != null && rank.intValue() > 0) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                content = PluginResourcesKt.string(context, R.string.__res_0x7f1118bf, leaderBoardEntry.getContent(), String.valueOf(leaderBoardEntry.getRank()));
            } else {
                content = leaderBoardEntry.getContent();
            }
            if (content != null) {
                ResourceHelper.Companion companion = ResourceHelper.Companion;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                addView(LIZIZ(companion.getColor(context2, R.color.__res_0x7f06086a), null, content, false));
            }
        }
        PromotionProductCommentsStruct commentInfo = promotion.getCommentInfo();
        if (commentInfo != null && (goodRatio = commentInfo.getGoodRatio()) != null) {
            Integer numValueOf = Integer.valueOf((int) Double.parseDouble(goodRatio));
            if (numValueOf.intValue() > 0) {
                int iIntValue = numValueOf.intValue();
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                String strString = PluginResourcesKt.string(context3, R.string.__res_0x7f111879, Integer.valueOf(iIntValue));
                ResourceHelper.Companion companion2 = ResourceHelper.Companion;
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                addView(LIZIZ(companion2.getColor(context4, R.color.__res_0x7f0619b6), null, strString, false));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SellPointView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.047t, android.view.View, android.widget.TextView] */
    public final C10894047t LIZIZ(int i, Integer num, String content, boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ?? r3 = new AppCompatTextView(context, null, 0) { // from class: X.047t
            public final RectF a;
            public final float b;
            public final Paint c;

            public final void setBorderAndTextColor(int i2) {
                this.c.setColor(i2);
                setTextColor(i2);
                invalidate();
            }

            public final void setBorderColor(int i2) {
                this.c.setColor(i2);
                invalidate();
            }

            @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.SellPointItemView", "com_bytedance_android_shopping_feed_widget_SellPointItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.widget.TextView, android.view.View
            public final void onDraw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                super.onDraw(canvas);
                RectF rectF = this.a;
                float f = this.b;
                rectF.set(f, f, getWidth() - this.b, getHeight() - this.b);
                float f2 = 2;
                canvas.drawRoundRect(this.a, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), this.c);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, attributeSet, i);
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = new RectF();
                new Path();
                float f = 2;
                this.b = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / f;
                Paint paint = new Paint(1);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(paint.getStrokeWidth());
                paint.setColor(-65536);
                this.c = paint;
                float f2 = 4;
                setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                setTextSize(1, 10.0f);
            }
        };
        r3.setBorderAndTextColor(i);
        if (num != null) {
            num.intValue();
            r3.setBorderColor(num.intValue());
        }
        if (z) {
            float f = 4;
            float f2 = 0;
            r3.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, new LinearLayout.LayoutParams(-2, -1));
        r3.setText(content);
        return r3;
    }
}
