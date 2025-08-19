package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd;

import com.bytedance.memoryx.StringBuilderCache;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CmdResult {
    public final boolean LIZ;
    public boolean LIZIZ;
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmdResult)) {
            return false;
        }
        CmdResult cmdResult = (CmdResult) obj;
        return this.LIZ == cmdResult.LIZ && this.LIZIZ == cmdResult.LIZIZ && Intrinsics.areEqual(this.LIZJ, cmdResult.LIZJ);
    }

    public final int hashCode() {
        return ((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        if (this.LIZIZ) {
            str = "async";
        } else {
            str = SyncSampleEntry.TYPE;
        }
        sb.append(str);
        sb.append(" process ");
        sb.append(this.LIZ);
        sb.append(' ');
        String strRelease = "";
        if (!Intrinsics.areEqual(this.LIZJ, "")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" => ");
            sb2.append(this.LIZJ);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(String temResultMsg) {
        Intrinsics.checkNotNullParameter(temResultMsg, "temResultMsg");
        this.LIZJ = temResultMsg;
    }

    public CmdResult(boolean z, boolean z2, String resultMsg) {
        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = resultMsg;
    }
}
