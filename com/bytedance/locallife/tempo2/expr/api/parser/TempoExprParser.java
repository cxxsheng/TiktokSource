package com.bytedance.locallife.tempo2.expr.api.parser;

import X.C1869910yeQ;
import X.C1GIV;
import X.C2334101GIb;
import X.C2334111GIc;
import androidx.core.view.MotionEventCompat;
import com.bytedance.locallife.tempo2.expr.api.error.TempoExprException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class TempoExprParser {
    public static int LIZJ(int i) {
        switch (i) {
            case 3:
            case 4:
                return 120;
            case 5:
            case 6:
            case 7:
                return 130;
            case 8:
                return 140;
            case 9:
            case 10:
            case 11:
            case 12:
                return 100;
            case 13:
            case 14:
                return 90;
            case 15:
            case 18:
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
            case MotionEventCompat.AXIS_TILT /* 25 */:
            default:
                return 0;
            case 16:
                return 50;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return 40;
            case 19:
                return 80;
            case 20:
                return 60;
            case 21:
                return 70;
            case MotionEventCompat.AXIS_GAS /* 22 */:
            case 26:
                return 180;
            case 24:
                return BuildConfig.VERSION_CODE;
        }
    }

    public static void LIZ(C2334101GIb c2334101GIb) {
        int iLIZJ = c2334101GIb.LIZJ((byte) 97);
        c2334101GIb.LJ.LIZ((byte) 99);
        LJ(c2334101GIb, 50);
        c2334101GIb.LJFF(iLIZJ);
    }

    public static TempoExprException LIZLLL(String errorCode, String msg) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(msg, "msg");
        return new TempoExprException(errorCode, msg);
    }

    public static C1GIV LIZIZ(String expr, C1869910yeQ c1869910yeQ) {
        Intrinsics.checkNotNullParameter(expr, "expr");
        C2334101GIb c2334101GIb = new C2334101GIb(new C2334111GIc(expr), c1869910yeQ);
        c2334101GIb.LIZ();
        LJ(c2334101GIb, 0);
        if (c2334101GIb.LIZLLL.LIZ == 32) {
            return new C1GIV(c2334101GIb.LJ, c2334101GIb.LJFF);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid token: ");
        sb.append(c2334101GIb.LIZLLL);
        throw LIZLLL("parser_needless_token", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(X.C2334101GIb r15, int r16) {
        /*
            Method dump skipped, instructions count: 1236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.expr.api.parser.TempoExprParser.LJ(X.1GIb, int):void");
    }
}
