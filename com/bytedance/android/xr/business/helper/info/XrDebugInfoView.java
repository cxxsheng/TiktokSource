package com.bytedance.android.xr.business.helper.info;

import X.AnonymousClass0595;
import X.AnonymousClass0596;
import X.C0XNL;
import X.C1822560xQ3;
import X.C450301iM;
import Y.ACListenerS0S1200000_2;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class XrDebugInfoView extends LinearLayout {
    public static final /* synthetic */ int g = 0;
    public final String a;
    public final RecyclerView b;
    public final List<Pair<XrDebugInfoType, AppCompatTextView>> c;
    public final AnonymousClass0596 d;
    public XrRoomInfo e;
    public boolean f;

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
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.h.inf7.XrDebugInfoView", "com_bytedance_android_xr_business_helper_info_XrDebugInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0596] */
    public XrDebugInfoView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "[xr_helper] XrDebugInfoView";
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new RecyclerView.Adapter<AnonymousClass0595>(context) { // from class: X.0596
            public final List<AnonymousClass0597> a;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return ((ArrayList) this.a).size();
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = new ArrayList();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new AnonymousClass0595(parent);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                AnonymousClass0595 holder = (AnonymousClass0595) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                AnonymousClass0597 anonymousClass0597 = (AnonymousClass0597) ((ArrayList) this.a).get(i);
                String key = anonymousClass0597.LIZ;
                String value = anonymousClass0597.LIZIZ;
                boolean z = anonymousClass0597.LIZJ;
                boolean z2 = anonymousClass0597.LIZLLL;
                XrRoomInfo roomInfo = anonymousClass0597.LJ;
                holder.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
                if (z) {
                    C1822360xPj.LJFF(holder.b);
                    C1822360xPj.LJI(holder.d);
                    holder.d.setText(value);
                    return;
                }
                C1822360xPj.LJI(holder.b);
                holder.b.setText(key);
                if (z2) {
                    C1822360xPj.LJI(holder.c);
                    holder.c.setText(value);
                    C1822360xPj.LJI(holder.e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.e, new ACListenerS0S1200000_2(roomInfo, holder, key, 35));
                    return;
                }
                C1822360xPj.LJI(holder.d);
                holder.d.setText(value);
            }
        };
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4554, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pbw);
        this.b = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wlt);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mgx);
        new ArrayAdapter(context, R.layout.__res_0x7f0d4553).addAll(C450301iM.LIZ.getEmail_list());
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 4675));
        }
        arrayList.add(TuplesKt.to(XrDebugInfoType.TYPE_ROOM, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1ki_res_0x7f0ab367)));
        arrayList.add(TuplesKt.to(XrDebugInfoType.TYPE_PARTICIPANTS, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1j__res_0x7f0ab35c)));
        arrayList.add(TuplesKt.to(XrDebugInfoType.TYPE_SETTINGS, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1kq_res_0x7f0ab36f)));
        arrayList.add(TuplesKt.to(XrDebugInfoType.TYPE_PERFORMANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1j__res_0x7f0ab35e)));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) pair.getSecond(), new ACListenerS16S0200000_2(pair, this, 1294));
        }
    }

    public final void LIZ(XrDebugInfoType type, XrRoomInfo xrRoomInfo) {
        Intrinsics.checkNotNullParameter(type, "type");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showDebugInfo type: ");
        sb.append(type);
        C1822560xQ3.LIZLLL(xrRtcLogger, str, StringBuilderCache.release(sb), null, 4);
        setVisibility(0);
        this.e = xrRoomInfo;
        if (!this.f) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(XQContext.INSTANCE.getContextSecurity());
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.setAdapter(this.d);
            }
            RecyclerView recyclerView2 = this.b;
            if (recyclerView2 != null) {
                recyclerView2.setLayoutManager(linearLayoutManager);
            }
            RecyclerView recyclerView3 = this.b;
            if (recyclerView3 != null) {
                recyclerView3.addItemDecoration(new DividerItemDecoration(getContext(), 1));
            }
            this.f = true;
        }
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Object first = pair.getFirst();
            TextView textView = (TextView) pair.getSecond();
            if (first != XrDebugInfoType.TYPE_ALOG) {
                if (first == type) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f06253f));
                    textView.setTypeface(Typeface.defaultFromStyle(1));
                } else {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060601));
                    textView.setTypeface(Typeface.defaultFromStyle(0));
                }
            }
        }
        if (xrRoomInfo != null) {
            getClass();
            xrRoomInfo.getClass();
        }
    }
}
