package com.ss.android.ugc.aweme.sharer.ui.bar;

import X.C0XNL;
import X.C552050LeC;
import X.InterfaceC549230LZe;
import Y.ASListenerS6S0100000_13;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class ShareActionBar extends FrameLayout implements InterfaceC549230LZe {
    public List<? extends SheetAction> a;
    public InterfaceC549230LZe b;
    public final C552050LeC c;
    public final RecyclerView d;
    public final LinearLayoutManager e;
    public final Set<String> f;

    public final void LIZJ() {
        List<? extends SheetAction> list = this.a;
        if (list != null && !list.isEmpty()) {
            int iFindLastVisibleItemPosition = this.e.findLastVisibleItemPosition();
            int iFindFirstVisibleItemPosition = this.e.findFirstVisibleItemPosition();
            if (iFindLastVisibleItemPosition < 0 || iFindFirstVisibleItemPosition < 0 || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                return;
            }
            while (true) {
                SheetAction sheetAction = this.a.get(iFindFirstVisibleItemPosition);
                if (!this.f.contains(sheetAction.key())) {
                    InterfaceC549230LZe interfaceC549230LZe = this.b;
                    if (interfaceC549230LZe != null) {
                        interfaceC549230LZe.LIZIZ(sheetAction);
                    }
                    this.f.add(sheetAction.key());
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    sheetAction.onFirstVisibleToUser(context);
                }
                if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                    iFindFirstVisibleItemPosition++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC549230LZe
    public final void LIZ(SheetAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC549230LZe interfaceC549230LZe = this.b;
        if (interfaceC549230LZe != null) {
            interfaceC549230LZe.LIZ(action);
        }
    }

    @Override // X.InterfaceC549230LZe
    public final void LIZIZ(SheetAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC549230LZe interfaceC549230LZe = this.b;
        if (interfaceC549230LZe != null) {
            interfaceC549230LZe.LIZIZ(action);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha10.ui.bar6.ShareActionBar", "com_ss_android_ugc_aweme_sharer_ui_bar_ShareActionBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareActionBar(Context ctx, AttributeSet attributeSet) throws Throwable {
        super(ctx, attributeSet);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.a = CollectionsKt__CollectionsKt.emptyList();
        this.f = new LinkedHashSet();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d20e2, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t__res_0x7f0a0389);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = recyclerView;
        C552050LeC c552050LeC = new C552050LeC(this);
        this.c = c552050LeC;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(ctx, 0, false);
        this.e = linearLayoutManager;
        List<? extends SheetAction> actions = this.a;
        Intrinsics.checkNotNullParameter(actions, "actions");
        c552050LeC.b = actions;
        c552050LeC.notifyDataSetChanged();
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(c552050LeC);
        recyclerView.addOnScrollListener(new ASListenerS6S0100000_13(this, 8));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0LeB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ();
            }
        }, 300L);
    }
}
