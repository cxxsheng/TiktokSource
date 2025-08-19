package com.bytedance.kmp.live.bean.live_tab.skylight;

import X.C373850EeS;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.User;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AppointmentItem {
    public static final Companion Companion = new Companion();
    public Room LIZ;
    public final User LIZIZ;
    public Integer LIZJ;

    public static final class Companion {
        public final KSerializer<AppointmentItem> serializer() {
            return C373850EeS.LIZ;
        }
    }

    public AppointmentItem() {
        this.LIZJ = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0038, code lost:
    
        if (r5.LIZIZ != null) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.bytedance.kmp.live.bean.live_tab.skylight.AppointmentItem r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 != 0) goto L4
            return r3
        L4:
            com.bytedance.kmp.live.bean.Room r1 = r4.LIZ
            if (r1 == 0) goto L1a
            com.bytedance.kmp.live.bean.Room r0 = r5.LIZ
            if (r0 == 0) goto L1e
        Lc:
            r2 = 1
            if (r1 == 0) goto L1f
            com.bytedance.kmp.live.bean.Room r0 = r5.LIZ
            if (r0 == 0) goto L1f
            boolean r0 = r1.LIZ(r0)
            if (r0 == r2) goto L1f
            return r3
        L1a:
            com.bytedance.kmp.live.bean.Room r0 = r5.LIZ
            if (r0 == 0) goto Lc
        L1e:
            return r3
        L1f:
            com.bytedance.kmp.live.bean.User r1 = r4.LIZIZ
            if (r1 == 0) goto L36
            com.bytedance.kmp.live.bean.User r0 = r5.LIZIZ
            if (r0 == 0) goto L3a
            com.bytedance.kmp.live.bean.User r0 = r5.LIZIZ
            if (r0 == 0) goto L3b
            java.lang.String r1 = r1.LIZJ
            java.lang.String r0 = r0.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L3b
            return r3
        L36:
            com.bytedance.kmp.live.bean.User r0 = r5.LIZIZ
            if (r0 == 0) goto L3b
        L3a:
            return r3
        L3b:
            java.lang.Integer r1 = r4.LIZJ
            java.lang.Integer r0 = r5.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L46
            return r3
        L46:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.bean.live_tab.skylight.AppointmentItem.LIZ(com.bytedance.kmp.live.bean.live_tab.skylight.AppointmentItem):boolean");
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public AppointmentItem(int i, Room room, User user, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C373850EeS.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = room;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = user;
        }
        if ((i & 4) == 0) {
            this.LIZJ = 0;
        } else {
            this.LIZJ = num;
        }
    }
}
