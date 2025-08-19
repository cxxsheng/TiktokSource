package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.widget.newauction;

import X.C0XNL;
import X.C1886380z4z;
import X.C612440NtP;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECAuctionInfo;
import com.bytedance.android.ec.model.utils.ECTimeUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class AuctionStatusView extends ConstraintLayout implements TickListener {
    public final ECDraweeView a;
    public final TextView b;
    public final Lazy c;
    public final Lazy d;
    public long e;
    public Function0<Unit> f;
    public ECAuctionInfo g;

    private final GradientDrawable getCallRoundBg() {
        return (GradientDrawable) this.c.getValue();
    }

    private final long getCountDownSeconds() {
        return (this.e - SystemClock.elapsedRealtime()) / 1000;
    }

    private final GradientDrawable getNormalRoundBg() {
        return (GradientDrawable) this.d.getValue();
    }

    private final String getCountDownText() {
        String strRelease = null;
        try {
            long jElapsedRealtime = this.e - SystemClock.elapsedRealtime();
            if (jElapsedRealtime < 1000) {
                return null;
            }
            StringBuilder sb = StringBuilderCache.get();
            long j = 60;
            sb.append(StringsKt__StringsKt.padStart(String.valueOf((jElapsedRealtime / 1000) / j), 2, '0'));
            sb.append(':');
            sb.append(StringsKt__StringsKt.padStart(String.valueOf((jElapsedRealtime / 1000) % j), 2, '0'));
            strRelease = StringBuilderCache.release(sb);
            return strRelease;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pro30.re.w.newauction.AuctionStatusView", "getCountDownText", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return strRelease;
        }
    }

    public final boolean E1(Long l) {
        long jElapsedRealtime;
        if (l != null) {
            jElapsedRealtime = l.longValue();
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        ECAuctionInfo eCAuctionInfo = this.g;
        if (eCAuctionInfo != null) {
            this.e = ECTimeUtil.INSTANCE.convertServerToLocalTimeSinceBoot(eCAuctionInfo.getEndTime());
            if (eCAuctionInfo.getStatus() == 2 && this.e - jElapsedRealtime >= 1000) {
                return true;
            }
            return false;
        }
        return false;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.pro30.re.w.newauction.AuctionStatusView", "com_bytedance_android_livesdk_livecommerce_room_widgets_promotion_card_refactor_widget_newauction_AuctionStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(ECAuctionInfo eCAuctionInfo) {
        GradientDrawable normalRoundBg;
        ECDraweeView eCDraweeView = this.a;
        ECUrlModel statusIcon = eCAuctionInfo.getStatusIcon();
        C1886380z4z.LJII.getClass();
        ImageHelper.LIZIZ(eCDraweeView, statusIcon, C612440NtP.LIZIZ("auction_card_status_icon"), null, null, null, null);
        setBackgroundColor(0);
        if (eCAuctionInfo.getStatus() == 2) {
            String countDownText = getCountDownText();
            if (countDownText != null && countDownText.length() > 0) {
                this.b.setVisibility(0);
                this.b.setText(countDownText);
                if (eCAuctionInfo.getStatus() == 2) {
                    if ((this.e - SystemClock.elapsedRealtime()) / 1000 <= 10) {
                        normalRoundBg = getCallRoundBg();
                    } else {
                        normalRoundBg = getNormalRoundBg();
                    }
                    setBackground(normalRoundBg);
                    return;
                }
                setBackgroundColor(0);
                return;
            }
            this.b.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.shopping.api.common.TickListener
    public final boolean onTick(long j) throws JSONException {
        ECAuctionInfo eCAuctionInfo;
        long jOptLong;
        if (E1(Long.valueOf(j)) && (eCAuctionInfo = this.g) != null) {
            D1(eCAuctionInfo);
            if (getCountDownSeconds() == 10) {
                ECMegaUrlDataUtils eCMegaUrlDataUtils = ECMegaUrlDataUtils.INSTANCE;
                JSONObject megaObjectById = eCMegaUrlDataUtils.getMegaObjectById("ecom_auction_toast_timestamp");
                if (megaObjectById != null) {
                    jOptLong = megaObjectById.optLong("timestamp");
                } else {
                    jOptLong = 0;
                }
                if (System.currentTimeMillis() - jOptLong > 2000) {
                    ECToast eCToast = ECToast.INSTANCE;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    eCToast.showToast(context, PluginResourcesKt.string(context2, R.string.__res_0x7f1182a2), null);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("timestamp", System.currentTimeMillis());
                    eCMegaUrlDataUtils.setMegaObjectById("ecom_auction_toast_timestamp", jSONObject);
                    return true;
                }
                return true;
            }
            return true;
        }
        ECAuctionInfo eCAuctionInfo2 = this.g;
        if (eCAuctionInfo2 != null) {
            D1(eCAuctionInfo2);
        }
        Function0<Unit> function0 = this.f;
        if (function0 != null) {
            function0.invoke();
            return false;
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuctionStatusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuctionStatusView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(192));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(193));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0c5e, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nlp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ya_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
