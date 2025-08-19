package com.bytedance.android.livesdk.log;

import X.C04YG;
import X.C06ZD;
import X.InterfaceC1702406ep;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS31S0100100_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ContentDurationLogger {
    public final DataCenter LIZ;
    public long LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;

    public final void LIZ() {
        boolean z;
        InterfaceC1702406ep<C06ZD> interfaceC1702406epAm1;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.LIZ, 0L, 2);
        if (roomContextLIZLLL != null && roomContextLIZLLL.LLFZ()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ALogger.i("ContentDurationLogger", "Report content duration failed for non-vs room.");
            return;
        }
        if (this.LIZLLL) {
            ALogger.i("ContentDurationLogger", "Report content duration failed for duplicate reporting.");
            return;
        }
        if (this.LIZIZ > 0 && this.LIZJ > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Start reporting content duration for contentId ");
            sb.append(this.LIZJ);
            sb.append(" with duration ");
            sb.append(j);
            sb.append(" ms");
            ALogger.i("ContentDurationLogger", StringBuilderCache.release(sb));
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (interfaceC1702406epAm1 = roomContextLIZLLL2.am1()) != null) {
                interfaceC1702406epAm1.LIZ(new ALambdaS31S0100100_2(this, j, 5));
            }
            this.LIZIZ = jCurrentTimeMillis;
            this.LIZLLL = true;
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Report content duration failed for invalid startTime: ");
        sb2.append(this.LIZIZ);
        sb2.append(" or contentId: ");
        sb2.append(this.LIZJ);
        sb2.append('.');
        ALogger.i("ContentDurationLogger", StringBuilderCache.release(sb2));
    }

    public ContentDurationLogger(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(long r7) {
        /*
            r6 = this;
            X.04YG r4 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            com.bytedance.ies.sdk.widgets.DataCenter r3 = r6.LIZ
            r0 = 2
            r1 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r4, r3, r1, r0)
            r5 = 0
            if (r0 == 0) goto L1f
            boolean r3 = r0.LLFZ()
            r0 = 1
            if (r3 != r0) goto L1f
        L15:
            java.lang.String r4 = "ContentDurationLogger"
            if (r0 != 0) goto L21
            java.lang.String r0 = "Start recording content duration failed for non-vs room."
            com.bytedance.android.live.core.log.ALogger.i(r4, r0)
            return
        L1f:
            r0 = 0
            goto L15
        L21:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Start recording content duration for contentId "
            r3.append(r0)
            r3.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            com.bytedance.android.live.core.log.ALogger.i(r4, r0)
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 <= 0) goto L40
            long r1 = r6.LIZJ
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 == 0) goto L40
            r6.LIZJ = r7
        L40:
            r6.LIZLLL = r5
            long r0 = java.lang.System.currentTimeMillis()
            r6.LIZIZ = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.log.ContentDurationLogger.LIZIZ(long):void");
    }
}
