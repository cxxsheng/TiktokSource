package com.bytedance.timon.log.codec_v2;

import X.C1250410iXE;
import X.C1296300jjF;
import X.C1296400jjP;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes21.dex */
public final class Primer implements TagBody {
    public static final C1296400jjP Companion = new Object() { // from class: X.0jjP
    };
    public final long startTime;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.startTime)};
    }

    public final Primer copy(long j) {
        return new Primer(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Primer) {
            return CheckNpe.checkEqual(((Primer) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Primer:%s", getObjects());
    }

    public final long getStartTime() {
        return this.startTime;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public Tag getTag() {
        return Tag.Primer;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public int length() {
        return C1250410iXE.LIZ(this);
    }

    public Primer(long j) {
        this.startTime = j;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public void pack(C1296300jjF c1296300jjF) {
        c1296300jjF.LJIIIIZZ(this.startTime);
    }
}
