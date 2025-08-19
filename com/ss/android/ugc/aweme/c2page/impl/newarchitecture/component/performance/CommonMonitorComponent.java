package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance;

import X.C01VX;
import X.C0LRY;
import X.C0ME3;
import X.C1230110i0U;
import X.C1230310i0o;
import X.C1230320i0p;
import X.C1230330i0q;
import X.C1748690vUu;
import X.C1B8J;
import X.C507850Jp6;
import X.C551960Le3;
import X.C569140MDt;
import X.InterfaceC551120Lch;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.monitor.C2FeedMonitor;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS22S0600000_12;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes20.dex */
public final class CommonMonitorComponent extends C1B8J {
    public final C2FeedMonitor b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final HashMap<C2CardContext, List<C1230110i0U>> g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;

    @Override // X.C1B8J
    public final void LJIJ() {
        C2ComposerImpl c2ComposerImpl;
        C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlowLJI;
        this.k = C1748690vUu.LIZIZ(LJIILIIL().getDataContext());
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1230110i0U.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS910S0100000_26(this, 17));
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C1230320i0p.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS910S0100000_26(this, 18));
        C0ME3 c0me3LJIILIIL3 = LJIILIIL();
        c0me3LJIILIIL3.WE0(Reflection.getOrCreateKotlinClass(C569140MDt.class), c0me3LJIILIIL3.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS897S0100000_13(this, 89));
        C0ME3 c0me3LJIILIIL4 = LJIILIIL();
        c0me3LJIILIIL4.WE0(Reflection.getOrCreateKotlinClass(C1230330i0q.class), c0me3LJIILIIL4.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS910S0100000_26(this, 19));
        C0ME3 c0me3LJIILIIL5 = LJIILIIL();
        c0me3LJIILIIL5.WE0(Reflection.getOrCreateKotlinClass(C0LRY.class), c0me3LJIILIIL5.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 119));
        C0ME3 c0me3LJIILIIL6 = LJIILIIL();
        if ((c0me3LJIILIIL6 instanceof C2ComposerImpl) && (c2ComposerImpl = (C2ComposerImpl) c0me3LJIILIIL6) != null && (c2FeedAbsFlowLJI = c2ComposerImpl.LJI()) != null) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            booleanRef2.element = true;
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = -1L;
            Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.element = -1L;
            Ref.LongRef longRef3 = new Ref.LongRef();
            longRef3.element = -1L;
            BaseDataFlowViewModel.this.c.observe(LJIILIIL().getFragment(), new C507850Jp6(new ALambdaS888S0100000_4(longRef, 148)));
            BaseDataFlowViewModel.this.e.observe(LJIILIIL().getFragment(), new C507850Jp6(new ALambdaS888S0100000_4(longRef2, 149)));
            c2FeedAbsFlowLJI.Ql1(new ALambdaS22S0600000_12(booleanRef, booleanRef2, longRef, this, longRef2, longRef3, 0));
            BaseDataFlowViewModel.this.i.observe(LJIILIIL().getFragment(), new C507850Jp6(new ALambdaS22S0600000_12(booleanRef, booleanRef2, longRef, this, longRef2, longRef3, 1)));
            c2FeedAbsFlowLJI.Il1(new C551960Le3(new ALambdaS22S0600000_12(booleanRef, booleanRef2, longRef, this, longRef2, longRef3, 2)));
            BaseDataFlowViewModel.this.f10125m.observe(LJIILIIL().getFragment(), new C507850Jp6(new ALambdaS22S0600000_12(longRef3, booleanRef, booleanRef2, longRef, this, longRef2, 3)));
            C0ME3 c0me3LJIILIIL7 = LJIILIIL();
            c0me3LJIILIIL7.WE0(Reflection.getOrCreateKotlinClass(C1230310i0o.class), c0me3LJIILIIL7.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS910S0100000_26(longRef3, 20));
            c2FeedAbsFlowLJI.H.observe(LJIILIIL().getFragment(), new C507850Jp6(new ALambdaS897S0100000_13(this, 90)));
        }
    }

    public CommonMonitorComponent(C2FeedMonitor c2FeedMonitor) {
        Intrinsics.checkNotNullParameter(c2FeedMonitor, "c2FeedMonitor");
        this.b = c2FeedMonitor;
        this.g = new HashMap<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063 A[PHI: r5
      0x0063: PHI (r5v1 boolean) = (r5v0 boolean), (r5v5 boolean) binds: [B:34:0x0060, B:8:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067 A[PHI: r4 r5
      0x0067: PHI (r4v1 boolean) = (r4v0 boolean), (r4v3 boolean) binds: [B:37:0x0064, B:11:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x0067: PHI (r5v2 boolean) = (r5v1 boolean), (r5v4 boolean) binds: [B:37:0x0064, B:11:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LJJIIJZLJL(X.C1230110i0U r8) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r8.LIZJ
            r7 = 1
            if (r6 == 0) goto L5f
            boolean r0 = X.C1BCM.LJIJ(r6)
            if (r0 != r7) goto L5f
            r5 = 1
        Lc:
            boolean r0 = X.C1BCM.LJIILL(r6)
            if (r0 != r7) goto L63
            r4 = 1
        L13:
            boolean r0 = X.C1BCM.LJI(r6)
            if (r0 != r7) goto L67
            r3 = 1
        L1a:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext r0 = r8.LIZ
            java.lang.String r1 = r0.j
            java.lang.String r0 = "card_type"
            r2.put(r0, r1)
            if (r5 == 0) goto L52
            java.lang.String r1 = "is_from_disk_cache"
        L2c:
            java.lang.String r0 = "data_source"
            r2.put(r0, r1)
            if (r6 == 0) goto L4f
            boolean r0 = X.C1BCM.LJIILIIL(r6)
            if (r0 != r7) goto L4f
            java.lang.String r1 = "1"
        L3b:
            java.lang.String r0 = "is_first_refresh"
            r2.put(r0, r1)
            if (r6 == 0) goto L4c
            java.lang.String r1 = X.C552300Leb.LIZ(r6)
        L46:
            java.lang.String r0 = "load_type"
            r2.put(r0, r1)
            return r2
        L4c:
            java.lang.String r1 = ""
            goto L46
        L4f:
            java.lang.String r1 = "0"
            goto L3b
        L52:
            if (r4 == 0) goto L57
            java.lang.String r1 = "is_from_single_feed"
            goto L2c
        L57:
            if (r3 == 0) goto L5c
            java.lang.String r1 = "is_from_c2_playable"
            goto L2c
        L5c:
            java.lang.String r1 = "is_from_new_load"
            goto L2c
        L5f:
            r5 = 0
            if (r6 == 0) goto L63
            goto Lc
        L63:
            r4 = 0
            if (r6 == 0) goto L67
            goto L13
        L67:
            r3 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonMonitorComponent.LJJIIJZLJL(X.0i0U):java.util.Map");
    }

    public static final void LJJIIZI(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.LongRef longRef, CommonMonitorComponent commonMonitorComponent, Ref.LongRef longRef2, Ref.LongRef longRef3, boolean z, boolean z2, boolean z3, Integer num) {
        long j;
        long j2;
        String str;
        if (!z) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        boolean z4 = booleanRef.element;
        String str2 = ProfileManager.VERSION;
        if (z4 && booleanRef2.element) {
            map.put("is_first_refresh", ProfileManager.VERSION);
        }
        if (z2) {
            map.put("cost_time", String.valueOf(System.currentTimeMillis() - longRef.element));
            if (booleanRef.element) {
                map.put("start_load_api", String.valueOf(longRef.element - commonMonitorComponent.b.LIZIZ));
                booleanRef.element = false;
            }
            j = longRef.element;
            j2 = 0;
        } else {
            map.put("cost_time", String.valueOf(System.currentTimeMillis() - longRef2.element));
            if (booleanRef2.element) {
                map.put("start_load_api", String.valueOf(longRef2.element - commonMonitorComponent.b.LIZIZ));
                booleanRef2.element = false;
            }
            j = longRef3.element;
            j2 = 0;
            longRef3.element = 0L;
        }
        if (j > j2) {
            map.put("2colorball_show_time", String.valueOf(System.currentTimeMillis() - j));
        }
        if (num != null) {
            map.put("api_item_count", String.valueOf(num.intValue()));
        }
        if (!z2) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_refresh", str);
        if (!z3) {
            str2 = "0";
        }
        map.put("is_success", str2);
        map.put("api_simkit_speed", String.valueOf(C01VX.LIZ().getSpeedInKBps()));
        commonMonitorComponent.b.LJIIIIZZ(map);
    }
}
