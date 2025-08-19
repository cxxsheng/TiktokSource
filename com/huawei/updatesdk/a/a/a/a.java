package com.huawei.updatesdk.a.a.a;

import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: classes3.dex */
public final class a {
    public static final a a = new a();
    public final Queue<byte[]> b = new ArrayDeque(0);

    public static a a() {
        return a;
    }

    public void a(byte[] bArr) {
        if (bArr.length == 65536) {
            synchronized (this.b) {
                if (this.b.size() < 32 && !this.b.offer(bArr)) {
                    com.huawei.updatesdk.a.a.b.a.a.a.a("ByteArrayPool", "releaseBytes false");
                }
            }
        }
    }

    public byte[] b() {
        byte[] bArrPoll;
        synchronized (this.b) {
            bArrPoll = this.b.poll();
        }
        return bArrPoll == null ? new byte[LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP] : bArrPoll;
    }
}
