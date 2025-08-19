package com.ss.android.ugc.aweme.bizmodule.diamond.monitor;

import X.C972830bJW;
import X.C989550bkU;
import X.C989560bkV;
import X.InterfaceC989540bkT;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DopDiamondTraceHelper {
    public static final C972830bJW<DopDiamondTraceHelper> LJIIIIZZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(151));
    public final NearbyPageType LIZ;
    public long LIZIZ;
    public long LIZJ;
    public final C989550bkU LIZLLL;
    public String LJ;
    public volatile InterfaceC989540bkT LJFF;
    public volatile List<InterfaceC989540bkT> LJI;
    public volatile NearbySettingResponse LJII;

    public final C989560bkV LIZJ() {
        InterfaceC989540bkT interfaceC989540bkT = this.LJFF;
        if (!(interfaceC989540bkT instanceof C989560bkV)) {
            interfaceC989540bkT = null;
        }
        return (C989560bkV) interfaceC989540bkT;
    }

    public final void LIZLLL() {
        ((ArrayList) this.LJI).clear();
        this.LJII = null;
        this.LJFF = this.LIZLLL;
        this.LJ = "before_request";
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0bkT, X.0bkU] */
    public DopDiamondTraceHelper(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        ?? r1 = new InterfaceC989540bkT() { // from class: X.0bkU
            @Override // X.InterfaceC989540bkT
            public final String LIZ() {
                return "invalid";
            }

            @Override // X.InterfaceC989540bkT
            public final void LIZIZ(long j) {
            }
        };
        this.LIZLLL = r1;
        this.LJ = "before_request";
        this.LJFF = r1;
        this.LJI = new ArrayList();
    }

    public final void LJ(NearbySettingResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        LIZ("before_request", null, null);
        LJFF("settings_request");
        LIZ("settings_request", null, response);
        LJFF("before_sdk_process");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = "phase"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = r8.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 == 0) goto L35
            X.0bkT r0 = r8.LJFF
            java.lang.String r0 = r0.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r0 != 0) goto L35
            long r0 = android.os.SystemClock.elapsedRealtime()
            r8.LIZIZ = r0
            int r0 = r9.hashCode()
            r2 = 0
            switch(r0) {
                case -1037850774: goto L36;
                case 138445427: goto L48;
                case 883162794: goto L56;
                case 1176299983: goto L64;
                default: goto L28;
            }
        L28:
            X.0bkU r1 = r8.LIZLLL
        L2a:
            r8.LJFF = r1
            java.util.List<X.0bkT> r1 = r8.LJI
            X.0bkT r0 = r8.LJFF
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
        L35:
            return
        L36:
            java.lang.String r0 = "sdk_process"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L28
            X.0bkV r1 = new X.0bkV
            java.lang.String r6 = ""
            r7 = r6
            r4 = r2
            r1.<init>(r2, r4, r6, r7)
            goto L2a
        L48:
            java.lang.String r0 = "settings_request"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L28
            X.0awh r1 = new X.0awh
            r1.<init>(r2)
            goto L2a
        L56:
            java.lang.String r0 = "before_sdk_process"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L28
            X.0awi r1 = new X.0awi
            r1.<init>(r2)
            goto L2a
        L64:
            java.lang.String r0 = "before_request"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L28
            long r0 = r8.LIZIZ
            r8.LIZJ = r0
            X.0awj r1 = new X.0awj
            r1.<init>(r2)
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.diamond.monitor.DopDiamondTraceHelper.LJFF(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r7, java.lang.Long r8, com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse r9) {
        /*
            r6 = this;
            java.lang.String r0 = "phase"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0bkT r0 = r6.LJFF
            java.lang.String r0 = r0.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 != 0) goto L12
            return
        L12:
            java.lang.String r5 = r6.LJ
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r4 = r5.hashCode()
            r0 = 138445427(0x8408273, float:5.793124E-34)
            java.lang.String r3 = "before_sdk_process"
            java.lang.String r2 = "settings_request"
            java.lang.String r1 = "before_request"
            if (r4 == r0) goto L87
            r0 = 883162794(0x34a3feaa, float:3.0546408E-7)
            if (r4 == r0) goto L7e
            r0 = 1176299983(0x461ce9cf, float:10042.452)
            if (r4 != r0) goto L8d
            boolean r0 = r5.equals(r1)
            if (r0 == 0) goto L8d
            r3 = r2
        L39:
            r6.LJ = r3
            if (r8 == 0) goto L79
            long r1 = r8.longValue()
        L41:
            long r3 = r6.LIZIZ
            long r1 = r1 - r3
            X.0bkT r0 = r6.LJFF
            r0.LIZIZ(r1)
            if (r9 == 0) goto L4d
            r6.LJII = r9
        L4d:
            X.0bkT r0 = r6.LJFF
            boolean r0 = r0 instanceof X.C989560bkV
            if (r0 == 0) goto L73
            if (r8 == 0) goto L74
            long r8 = r8.longValue()
        L59:
            long r0 = r6.LIZJ
            long r8 = r8 - r0
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.List<X.0bkT> r0 = r6.LJI
            r7.addAll(r0)
            com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse r5 = r6.LJII
            X.0bkX r4 = new X.0bkX
            r4.<init>()
            bolts.Task.callInBackground(r4)
            r6.LIZLLL()
        L73:
            return
        L74:
            long r8 = android.os.SystemClock.elapsedRealtime()
            goto L59
        L79:
            long r1 = android.os.SystemClock.elapsedRealtime()
            goto L41
        L7e:
            boolean r0 = r5.equals(r3)
            if (r0 == 0) goto L8d
            java.lang.String r3 = "sdk_process"
            goto L39
        L87:
            boolean r0 = r5.equals(r2)
            if (r0 != 0) goto L39
        L8d:
            r3 = r1
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.diamond.monitor.DopDiamondTraceHelper.LIZ(java.lang.String, java.lang.Long, com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse):void");
    }
}
