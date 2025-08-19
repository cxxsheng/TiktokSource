package com.tt.miniapp.trade;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class TradeEvaluationLayoutV1 extends AbsTradeEvaluationLayout {
    public Map<Integer, View> _$_findViewCache;
    public View.OnClickListener commentTotalCountClickListener;

    public boolean com_tt_miniapp_trade_TradeEvaluationLayoutV1__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.trade.AbsTradeEvaluationLayout
    public int getLayoutResId() {
        return R.layout.__res_0x7f0d2522;
    }

    @Override // com.tt.miniapp.trade.AbsTradeEvaluationLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_trade_TradeEvaluationLayoutV1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.tt.miniapp.trade.AbsTradeEvaluationLayout
    public TextView getScoreTextView() {
        return (TextView) _$_findCachedViewById(R.id.sk__res_0x7f0a7ac5);
    }

    public final void setCommentTotalCountClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.commentTotalCountClickListener = listener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TradeEvaluationLayoutV1(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.tt.miniapp.trade.AbsTradeEvaluationLayout
    public void updateInner(MicroAppCommentOverviewModel data) {
        long totalCount;
        String string;
        MicroAppChooseCommentModel microAppChooseCommentModel;
        String text;
        Intrinsics.checkNotNullParameter(data, "data");
        super.updateInner(data);
        if (TradeEvaluationRequestKt.getShowType(data) == 2) {
            _$_findCachedViewById(R.id.ed__res_0x7f0a2111).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id.ed__res_0x7f0a2111)).setText(getContext().getString(R.string.__res_0x7f115b28));
            _$_findCachedViewById(R.id.djd).setVisibility(8);
            return;
        }
        MicroAppCommentRatingModel rating = data.getRating();
        if (rating != null) {
            totalCount = rating.getTotalCount();
        } else {
            totalCount = 0;
        }
        if (TradeEvaluationRequestKt.canShowChooseComment(data)) {
            _$_findCachedViewById(R.id.ed__res_0x7f0a2111).setVisibility(8);
            _$_findCachedViewById(R.id.djd).setVisibility(0);
            TextView textView = (TextView) _$_findCachedViewById(R.id.dje);
            Context context = getContext();
            Object[] objArr = new Object[1];
            List<MicroAppChooseCommentModel> chooseCommentList = data.getChooseCommentList();
            if (chooseCommentList != null && (microAppChooseCommentModel = (MicroAppChooseCommentModel) CollectionsKt___CollectionsKt.firstOrNull((List) chooseCommentList)) != null && (text = microAppChooseCommentModel.getText()) != null) {
                string = StringsKt__StringsKt.trim((CharSequence) text).toString();
            } else {
                string = null;
            }
            objArr[0] = string;
            textView.setText(context.getString(R.string.__res_0x7f115b25, objArr));
            updateCommentTotalCount((TextView) _$_findCachedViewById(R.id.ed_), totalCount);
            return;
        }
        _$_findCachedViewById(R.id.ed__res_0x7f0a2111).setVisibility(0);
        _$_findCachedViewById(R.id.djd).setVisibility(8);
        updateCommentTotalCount((TextView) _$_findCachedViewById(R.id.ed__res_0x7f0a2111), totalCount);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TradeEvaluationLayoutV1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_tt_miniapp_trade_TradeEvaluationLayoutV1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(TradeEvaluationLayoutV1 tradeEvaluationLayoutV1, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(tradeEvaluationLayoutV1.com_tt_miniapp_trade_TradeEvaluationLayoutV1__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, tradeEvaluationLayoutV1);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.tra16.TradeEvaluationLayoutV1", "com_tt_miniapp_trade_TradeEvaluationLayoutV1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void updateCommentTotalCount(TextView textView, long j) {
        if (j != 0) {
            textView.setVisibility(0);
            textView.setText(getContext().getString(R.string.__res_0x7f115b27, getFormattedTotalCount(j)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.tt.miniapp.trade.TradeEvaluationLayoutV1.updateCommentTotalCount.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_trade_TradeEvaluationLayoutV1$updateCommentTotalCount$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_trade_TradeEvaluationLayoutV1$updateCommentTotalCount$1__onClick$___twin___(View view) {
                    View.OnClickListener onClickListener = TradeEvaluationLayoutV1.this.commentTotalCountClickListener;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                }

                public static void com_tt_miniapp_trade_TradeEvaluationLayoutV1$updateCommentTotalCount$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_trade_TradeEvaluationLayoutV1$updateCommentTotalCount$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                        com_tt_miniapp_trade_TradeEvaluationLayoutV1$updateCommentTotalCount$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    }
                }

                public static void com_tt_miniapp_trade_TradeEvaluationLayoutV1$updateCommentTotalCount$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    anonymousClass1.com_tt_miniapp_trade_TradeEvaluationLayoutV1$updateCommentTotalCount$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.tra16.TradeEvaluationLayoutV1$updateCommentTotalCount$1", "com_tt_miniapp_trade_TradeEvaluationLayoutV1$updateCommentTotalCount$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            return;
        }
        textView.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradeEvaluationLayoutV1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
    }
}
