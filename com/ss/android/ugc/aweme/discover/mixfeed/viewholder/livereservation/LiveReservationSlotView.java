package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.livereservation;

import X.C0XNL;
import X.C875390YFq;
import X.C877860YPd;
import X.C877870YPe;
import X.C877880YPf;
import X.C938603ev;
import X.InterfaceC877910YPi;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.livereservation.LiveReservationSlotView;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class LiveReservationSlotView extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public C877870YPe c;

    private final RecyclerView getList() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final C877880YPf getItemStrategy() {
        return (C877880YPf) this.b.getValue();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        if (configuration != null) {
            int i = C877860YPd.LIZIZ;
            C877860YPd.LIZIZ = (int) ((((int) C938603ev.LIZ(configuration.screenWidthDp)) - (UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 15.0f) * 2)) / 3);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0YPg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LiveReservationSlotView liveReservationSlotView = this.a;
                    C877870YPe c877870YPe = liveReservationSlotView.c;
                    if (c877870YPe != null) {
                        LiveReservationSlotView.D1(liveReservationSlotView, c877870YPe.LIZ, c877870YPe.LIZIZ, c877870YPe.LIZJ);
                    }
                }
            });
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.liv433.LiveReservationSlotView", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_livereservation_LiveReservationSlotView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveReservationSlotView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveReservationSlotView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 462));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(context, 461));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3156, this, true);
    }

    public static void D1(LiveReservationSlotView liveReservationSlotView, String str, List liveReservation, ItemMobParam itemMobParam) {
        InterfaceC877910YPi c877860YPd;
        liveReservationSlotView.getClass();
        Intrinsics.checkNotNullParameter(liveReservation, "liveReservation");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        C877870YPe c877870YPe = liveReservationSlotView.c;
        if (c877870YPe == null) {
            liveReservationSlotView.c = new C877870YPe(str, liveReservation, itemMobParam);
        } else {
            Intrinsics.checkNotNull(c877870YPe);
            c877870YPe.LIZ = str;
            c877870YPe.LIZIZ = liveReservation;
            c877870YPe.LIZJ = itemMobParam;
        }
        C877880YPf itemStrategy = liveReservationSlotView.getItemStrategy();
        itemStrategy.getClass();
        int size = liveReservation.size();
        if (size != 1 && size != 2) {
            c877860YPd = new C877860YPd(itemStrategy.LIZ);
        } else {
            final Context context = itemStrategy.LIZ;
            c877860YPd = new InterfaceC877910YPi(context) { // from class: X.0YPh
                public final Context LIZ;

                @Override // X.InterfaceC877910YPi
                public final int LJ() {
                    return R.layout.__res_0x7f0d3158;
                }

                @Override // X.InterfaceC877910YPi
                public final int getItemWidth() {
                    return -1;
                }

                @Override // X.InterfaceC877910YPi
                public final int LIZLLL() {
                    return (int) UIUtils.dip2Px(this.LIZ, 48.0f);
                }

                @Override // X.InterfaceC877910YPi
                public final int getItemHeight() {
                    return (int) UIUtils.dip2Px(this.LIZ, 74.0f);
                }

                @Override // X.InterfaceC877910YPi
                public final RecyclerView.LayoutManager getLayoutManager() {
                    return new LinearLayoutManager(this.LIZ, 1, false);
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.LIZ = context;
                }
            };
        }
        itemStrategy.LIZIZ = c877860YPd;
        liveReservationSlotView.getList().setLayoutManager(liveReservationSlotView.getItemStrategy().getLayoutManager());
        C875390YFq c875390YFq = new C875390YFq(liveReservationSlotView);
        liveReservationSlotView.getList().setAdapter(c875390YFq);
        c875390YFq.b = itemMobParam;
        c875390YFq.c = false;
        ((ArrayList) c875390YFq.a).clear();
        ((ArrayList) c875390YFq.a).addAll(liveReservation);
        c875390YFq.notifyDataSetChanged();
    }
}
