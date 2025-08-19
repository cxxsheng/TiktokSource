package com.ss.android.ugc.aweme.discover.commodity.holder;

import X.C0YJO;
import X.C878070YPy;
import X.C938603ev;
import X.HandlerC878800YSt;
import X.InterfaceC872890Y6a;
import X.InterfaceC878080YPz;
import android.os.Looper;
import android.os.Message;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityCouponViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.commodity.coupon.Countdown;
import com.ss.android.ugc.aweme.discover.model.commodity.coupon.CouponInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.coupon.CouponText;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchCommodityCouponViewHolder extends C0YJO implements InterfaceC872890Y6a {
    public static final /* synthetic */ int S = 0;
    public final SmartImageView A;
    public final TextView B;
    public final TextView C;
    public final TextView D;
    public final TextView E;
    public final TextView F;
    public final TextView G;
    public final TextView H;
    public final TextView I;

    /* renamed from: J, reason: collision with root package name */
    public final FilterCornerBg f9363J;
    public final FilterCornerBg K;
    public final FilterCornerBg L;
    public final LinearLayout M;
    public final LinearLayout N;

    /* renamed from: O, reason: collision with root package name */
    public final LinearLayout f9364O;
    public boolean P;
    public final HandlerC878800YSt Q;
    public final int R;
    public final InterfaceC878080YPz w;
    public CouponInfo x;
    public SearchAggregateCommodity y;
    public final SmartImageView z;

    @Override // X.C0YJO
    public final void A2() {
    }

    @Override // X.C0YJO
    public final void C2(String buttonType, String str) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
    }

    @Override // X.C0YJO, X.InterfaceC877010YLw
    public final void LJJIL() {
    }

    public static final class Companion {

        public static final class CommodityCouponEvent extends BaseSearchMobEvent<CommodityCouponEvent> {
            public CommodityCouponEvent() {
                super("search_countdown_show");
            }
        }

        public static SearchCommodityCouponViewHolder LIZ(ViewGroup parent, Lifecycle lifecycle) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f4d, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new SearchCommodityCouponViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, lifecycle, new C878070YPy(false));
        }
    }

    public final void J2() {
        CouponText countdownEndText;
        QmiHandler.removeMessages2(this.Q, this.R);
        CouponInfo couponInfo = this.x;
        if (couponInfo == null) {
            return;
        }
        LinearLayout linearLayout = this.N;
        if (linearLayout != null) {
            M2(linearLayout, false);
        }
        TextView textView = this.F;
        if (textView != null) {
            Countdown countdown = couponInfo.getCountdown();
            if (countdown != null) {
                countdownEndText = countdown.getCountdownEndText();
            } else {
                countdownEndText = null;
            }
            L2(textView, countdownEndText);
        }
    }

    public final void K2() {
        Countdown countdown;
        CouponInfo couponInfo = this.x;
        if (couponInfo != null && (countdown = couponInfo.getCountdown()) != null) {
            int serverTime = NetworkUtils.getServerTime();
            Long endTime = countdown.getEndTime();
            if (endTime != null && serverTime < endTime.longValue()) {
                QmiHandler.removeMessages2(this.Q, this.R);
                sendEmptyMessage(this.R);
            } else {
                J2();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        this.P = false;
        QmiHandler.removeMessages2(this.Q, this.R);
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        InterfaceC878080YPz interfaceC878080YPz;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        this.P = true;
        K2();
        SearchAggregateCommodity searchAggregateCommodity = this.y;
        if (searchAggregateCommodity != null && (interfaceC878080YPz = this.w) != null) {
            interfaceC878080YPz.LIZ(LJJJIL(), this.itemView.getContext(), searchAggregateCommodity);
        }
    }

    public final void M2(View view, boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public final void L2(TextView textView, CouponText couponText) {
        boolean z;
        if (couponText != null) {
            z = true;
        } else {
            z = false;
        }
        M2(textView, z);
        if (couponText == null) {
            return;
        }
        if (couponText.getTextColor() != null) {
            try {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(couponText.getTextColor()));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.hol.sea44", "secou1te", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (couponText.getText() != null) {
            textView.setText(couponText.getText());
        }
        textView.getPaint().setFakeBoldText(Intrinsics.areEqual(couponText.isBold(), Boolean.TRUE));
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0200  */
    @Override // X.C0YJO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r13, int r14) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityCouponViewHolder.s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCommodityCouponViewHolder(View itemView, Lifecycle lifecycle, C878070YPy c878070YPy) {
        TextPaint paint;
        TextPaint paint2;
        TextPaint paint3;
        super(itemView, null, 254);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.w = c878070YPy;
        this.z = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_y_res_0x7f0a2637);
        this.A = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_7);
        this.B = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_8);
        this.C = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e___res_0x7f0a266b);
        this.D = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_k);
        this.E = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_m);
        this.F = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_c);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_f);
        this.G = textView;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_g);
        this.H = textView2;
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_h);
        this.I = textView3;
        FilterCornerBg filterCornerBg = (FilterCornerBg) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_9_res_0x7f0a2642);
        filterCornerBg.setTopRadius(C938603ev.LIZ(3));
        filterCornerBg.setBottomRadius(C938603ev.LIZ(3));
        this.f9363J = filterCornerBg;
        FilterCornerBg filterCornerBg2 = (FilterCornerBg) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e___res_0x7f0a2644);
        filterCornerBg2.setTopRadius(C938603ev.LIZ(3));
        filterCornerBg2.setBottomRadius(C938603ev.LIZ(3));
        this.K = filterCornerBg2;
        FilterCornerBg filterCornerBg3 = (FilterCornerBg) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_a);
        filterCornerBg3.setTopRadius(C938603ev.LIZ(3));
        filterCornerBg3.setBottomRadius(C938603ev.LIZ(3));
        this.L = filterCornerBg3;
        this.M = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_9);
        this.N = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_e);
        this.f9364O = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_7_res_0x7f0a2640);
        lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0YSu
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                SearchCommodityCouponViewHolder searchCommodityCouponViewHolder = this.a;
                if (!searchCommodityCouponViewHolder.P) {
                    return;
                }
                QmiHandler.removeMessages2(searchCommodityCouponViewHolder.Q, searchCommodityCouponViewHolder.R);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                SearchCommodityCouponViewHolder searchCommodityCouponViewHolder = this.a;
                if (!searchCommodityCouponViewHolder.P) {
                    return;
                }
                QmiHandler.removeMessages2(searchCommodityCouponViewHolder.Q, searchCommodityCouponViewHolder.R);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                SearchCommodityCouponViewHolder searchCommodityCouponViewHolder = this.a;
                if (!searchCommodityCouponViewHolder.P) {
                    return;
                }
                searchCommodityCouponViewHolder.K2();
            }
        });
        if (textView != null && (paint3 = textView.getPaint()) != null) {
            paint3.setFakeBoldText(true);
        }
        if (textView2 != null && (paint2 = textView2.getPaint()) != null) {
            paint2.setFakeBoldText(true);
        }
        if (textView3 != null && (paint = textView3.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0YSt
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Countdown countdown;
                Long endTime;
                String strValueOf;
                String strValueOf2;
                String strValueOf3;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                long serverTime = NetworkUtils.getServerTime();
                CouponInfo couponInfo = this.r.x;
                if (couponInfo != null && (countdown = couponInfo.getCountdown()) != null && (endTime = countdown.getEndTime()) != null) {
                    if (serverTime >= endTime.longValue()) {
                        this.r.J2();
                        return;
                    }
                    SearchCommodityCouponViewHolder searchCommodityCouponViewHolder = this.r;
                    TextView textView4 = searchCommodityCouponViewHolder.F;
                    if (textView4 != null) {
                        searchCommodityCouponViewHolder.M2(textView4, false);
                    }
                    SearchCommodityCouponViewHolder searchCommodityCouponViewHolder2 = this.r;
                    LinearLayout linearLayout = searchCommodityCouponViewHolder2.N;
                    if (linearLayout != null) {
                        searchCommodityCouponViewHolder2.M2(linearLayout, true);
                    }
                    long jLongValue = endTime.longValue() - serverTime;
                    long j = jLongValue / 3600;
                    long j2 = 60;
                    long j3 = jLongValue - ((j * j2) * j2);
                    long j4 = j3 / j2;
                    long j5 = j3 - (j2 * j4);
                    if (String.valueOf(j).length() < 2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('0');
                        sb.append(j);
                        strValueOf = StringBuilderCache.release(sb);
                    } else {
                        strValueOf = String.valueOf(j);
                    }
                    if (String.valueOf(j4).length() < 2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('0');
                        sb2.append(j4);
                        strValueOf2 = StringBuilderCache.release(sb2);
                    } else {
                        strValueOf2 = String.valueOf(j4);
                    }
                    if (String.valueOf(j5).length() < 2) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append('0');
                        sb3.append(j5);
                        strValueOf3 = StringBuilderCache.release(sb3);
                    } else {
                        strValueOf3 = String.valueOf(j5);
                    }
                    TextView textView5 = this.r.G;
                    if (textView5 != null) {
                        textView5.setText(strValueOf);
                    }
                    TextView textView6 = this.r.H;
                    if (textView6 != null) {
                        textView6.setText(strValueOf2);
                    }
                    TextView textView7 = this.r.I;
                    if (textView7 != null) {
                        textView7.setText(strValueOf3);
                    }
                    QmiHandler.removeMessages2(this, this.r.R);
                    sendEmptyMessageDelayed(this.r.R, 1000L);
                    return;
                }
                this.r.J2();
            }
        };
        QmiHandler.setName2(transmitHandler, "SearchCommodityCouponViewHolder_<init>_countdownHandler");
        this.Q = (HandlerC878800YSt) transmitHandler;
        this.R = 123;
    }
}
