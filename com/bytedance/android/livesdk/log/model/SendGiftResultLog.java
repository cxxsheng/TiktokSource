package com.bytedance.android.livesdk.log.model;

import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.IProp;

/* loaded from: classes27.dex */
public class SendGiftResultLog {
    public final long LIZ;
    public final long LIZIZ;
    public final ILiteGiftProtocol LIZJ;
    public final IProp LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;

    public ILiteGiftProtocol getGift() {
        return this.LIZJ;
    }

    public SendGiftResultLog(long j, ILiteGiftProtocol iLiteGiftProtocol, long j2, IProp iProp, int i, long j3, long j4, long j5, long j6) {
        this.LIZ = j;
        this.LIZJ = iLiteGiftProtocol;
        this.LIZIZ = j2;
        this.LIZLLL = iProp;
        this.LJ = j3;
        this.LJFF = j4;
        this.LJI = j5;
        this.LJII = j6;
    }
}
