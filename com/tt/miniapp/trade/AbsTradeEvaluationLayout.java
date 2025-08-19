package com.tt.miniapp.trade;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class AbsTradeEvaluationLayout extends FrameLayout {
    public MicroAppCommentOverviewModel currentData;
    public TradeEvaluationHelper tradeEvaluationHelper;

    public boolean com_tt_miniapp_trade_AbsTradeEvaluationLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public abstract int getLayoutResId();

    public abstract TextView getScoreTextView();

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_trade_AbsTradeEvaluationLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final MicroAppCommentOverviewModel getCurrentData() {
        return this.currentData;
    }

    public final TradeEvaluationHelper getTradeEvaluationHelper() {
        return this.tradeEvaluationHelper;
    }

    public final void setCurrentData(MicroAppCommentOverviewModel microAppCommentOverviewModel) {
        this.currentData = microAppCommentOverviewModel;
    }

    public final void setTradeEvaluationHelper(TradeEvaluationHelper tradeEvaluationHelper) {
        this.tradeEvaluationHelper = tradeEvaluationHelper;
    }

    public void updateInner(MicroAppCommentOverviewModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        updateScore(data);
    }

    public final String getFormattedTotalCount(long j) {
        if (j > 9999) {
            if ((j / 1000) % 10 == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(j / 10000);
                sb.append((char) 19975);
                return StringBuilderCache.release(sb);
            }
            String str = String.format(Locale.US, "%.1f万", Arrays.copyOf(new Object[]{Double.valueOf(j / 10000.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        return String.valueOf(j);
    }

    public final void update(MicroAppCommentOverviewModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (TradeEvaluationRequestKt.canShow(data)) {
            setVisibility(0);
            if (!Intrinsics.areEqual(data, this.currentData)) {
                if (this.currentData == null) {
                    TradeEvaluationHelper tradeEvaluationHelper = this.tradeEvaluationHelper;
                    if (tradeEvaluationHelper != null) {
                        tradeEvaluationHelper.reportTradeEvaluationCacheMonitor(-1);
                    }
                } else {
                    TradeEvaluationHelper tradeEvaluationHelper2 = this.tradeEvaluationHelper;
                    if (tradeEvaluationHelper2 != null) {
                        tradeEvaluationHelper2.reportTradeEvaluationCacheMonitor(-2);
                    }
                }
                this.currentData = data;
                updateInner(data);
                return;
            }
            TradeEvaluationHelper tradeEvaluationHelper3 = this.tradeEvaluationHelper;
            if (tradeEvaluationHelper3 == null) {
                return;
            }
            tradeEvaluationHelper3.reportTradeEvaluationCacheMonitor(1);
            return;
        }
        setVisibility(8);
    }

    public final void updateScore(MicroAppCommentOverviewModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        double formattedScore = TradeEvaluationRequestKt.getFormattedScore(data);
        if (formattedScore != 0.0d && TradeEvaluationRequestKt.getShowType(data) == 1) {
            getScoreTextView().setVisibility(0);
            getScoreTextView().setText(getContext().getString(R.string.__res_0x7f115b2b, String.valueOf(formattedScore)));
        } else {
            getScoreTextView().setVisibility(8);
        }
    }

    public static boolean com_tt_miniapp_trade_AbsTradeEvaluationLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AbsTradeEvaluationLayout absTradeEvaluationLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(absTradeEvaluationLayout.com_tt_miniapp_trade_AbsTradeEvaluationLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, absTradeEvaluationLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.tra16.AbsTradeEvaluationLayout", "com_tt_miniapp_trade_AbsTradeEvaluationLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsTradeEvaluationLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(getLayoutResId(), this);
        setVisibility(8);
    }
}
