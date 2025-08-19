package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream;

import X.C1746760vRn;
import X.InterfaceC1746800vRr;
import X.InterfaceC1746860vRx;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImStreamMsgSpeedSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt;

/* loaded from: classes29.dex */
public final class ImTyperWriterNew implements InterfaceC1746800vRr {
    public final StringBuilder LIZ = new StringBuilder();
    public int LIZIZ;
    public Long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final double LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public long LJIIJJI;
    public InterfaceC1746860vRx LJIIL;
    public boolean LJIILIIL;

    @Override // X.InterfaceC1746800vRr
    public final void LIZLLL(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public ImTyperWriterNew() {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        Lazy lazy = ImStreamMsgSpeedSettings.LIZIZ;
        Long lLIZ = ((C1746760vRn) lazy.getValue()).LIZ();
        if (lLIZ != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 100;
        }
        this.LIZLLL = jLongValue;
        Long lLIZJ = ((C1746760vRn) lazy.getValue()).LIZJ();
        if (lLIZJ != null) {
            jLongValue2 = lLIZJ.longValue();
        } else {
            jLongValue2 = 30;
        }
        this.LJ = jLongValue2;
        Long lLIZIZ = ((C1746760vRn) lazy.getValue()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue3 = lLIZIZ.longValue();
        } else {
            jLongValue3 = 120;
        }
        this.LJFF = jLongValue3;
        this.LJI = 16.666666666666668d;
        this.LJIIJJI = jLongValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.ImTyperWriterNew.LJFF():void");
    }

    @Override // X.InterfaceC1746800vRr
    public final void LJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LJII = true;
        this.LJIIIIZZ = false;
        InterfaceC1746860vRx interfaceC1746860vRx = this.LJIIL;
        if (interfaceC1746860vRx != null) {
            interfaceC1746860vRx.LIZIZ();
        }
    }

    @Override // X.InterfaceC1746800vRr
    public final void LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC1746860vRx interfaceC1746860vRx = this.LJIIL;
        if (interfaceC1746860vRx != null && !this.LJIIIIZZ) {
            this.LJII = false;
            interfaceC1746860vRx.LIZ();
            LJFF();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImTyperWriter start error, isLoop: ");
            sb.append(this.LJIIIIZZ);
            IMLog.i(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1746800vRr
    public final void LIZJ(Message message, InterfaceC1746860vRx callBack) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LJIIL = callBack;
    }

    @Override // X.InterfaceC1746800vRr
    public final void LIZIZ(Message message, String sourceText, boolean z, int i, Long l) {
        long jMax;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        if (sourceText.length() == this.LIZ.length() && z == this.LJIILIIL) {
            return;
        }
        if (l != null) {
            this.LJIIJJI = RangesKt___RangesKt.coerceIn(l.longValue(), this.LJ, this.LJFF);
        } else if (i == 1) {
            if (this.LIZJ == null) {
                this.LIZJ = Long.valueOf(System.currentTimeMillis());
                this.LJIIJ = sourceText.length();
                this.LJIIIZ = true;
            } else {
                this.LJIIIZ = false;
            }
            int length = sourceText.length();
            Long l2 = this.LIZJ;
            if (l2 != null) {
                long jLongValue = l2.longValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i2 = length - this.LJIIJ;
                if (i2 >= 1 && !this.LJIIIZ && jCurrentTimeMillis > jLongValue) {
                    long j = jCurrentTimeMillis - jLongValue;
                    long j2 = j / i2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Stream speed = ");
                    sb.append(j2);
                    sb.append(", currentTime - streamStartTime = ");
                    sb.append(j);
                    sb.append(", flush size = ");
                    sb.append(i2);
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    jMax = Math.max(j2, this.LJ);
                } else {
                    jMax = this.LIZLLL;
                }
            } else {
                jMax = this.LIZLLL;
            }
            this.LJIIJJI = jMax;
        }
        if (this.LIZ.length() < sourceText.length()) {
            StringsKt.clear(this.LIZ);
            this.LIZ.append(sourceText);
        }
        this.LJIILIIL = z;
    }
}
