package com.ss.android.ugc.aweme.sharer.ui.bar;

import X.C0XNL;
import X.C1427705bc;
import X.InterfaceC1094210eTI;
import X.InterfaceC1427605bb;
import Y.ASListenerS0S0100000_2;
import android.content.Context;
import android.content.res.TypedArray;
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
import defpackage.v2;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ShareChannelBar extends FrameLayout implements InterfaceC1427605bb {
    public List<? extends InterfaceC1094210eTI> a;
    public InterfaceC1427605bb b;
    public final C1427705bc c;
    public final Set<InterfaceC1094210eTI> d;

    @Override // X.InterfaceC1427605bb
    public final void LIZ(InterfaceC1094210eTI channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        InterfaceC1427605bb interfaceC1427605bb = this.b;
        if (interfaceC1427605bb != null) {
            interfaceC1427605bb.LIZ(channel);
        }
    }

    @Override // X.InterfaceC1427605bb
    public final void onChannelClicked(InterfaceC1094210eTI channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        InterfaceC1427605bb interfaceC1427605bb = this.b;
        if (interfaceC1427605bb != null) {
            interfaceC1427605bb.onChannelClicked(channel);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha10.ui.bar6.ShareChannelBar", "com_ss_android_ugc_aweme_sharer_ui_bar_ShareChannelBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareChannelBar(Context ctx, AttributeSet attributeSet) throws Throwable {
        int i;
        super(ctx, attributeSet);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.a = CollectionsKt__CollectionsKt.emptyList();
        this.d = new LinkedHashSet();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0407bd, R.attr.__res_0x7f040917});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int color = typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061900));
        boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        if (z) {
            i = R.layout.__res_0x7f0d20ea;
        } else {
            i = R.layout.__res_0x7f0d20e5;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dck);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1427705bc c1427705bc = new C1427705bc(this, false, false, color, z);
        this.c = c1427705bc;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(ctx, 0, false);
        List<? extends InterfaceC1094210eTI> channels = this.a;
        Intrinsics.checkNotNullParameter(channels, "channels");
        c1427705bc.f = channels;
        c1427705bc.notifyDataSetChanged();
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(c1427705bc);
        recyclerView.addOnScrollListener(new ASListenerS0S0100000_2(this, 10));
    }
}
