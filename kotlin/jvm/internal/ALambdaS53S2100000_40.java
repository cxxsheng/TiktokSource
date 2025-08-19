package kotlin.jvm.internal;

import X.C083V;
import com.ss.android.ugc.aweme.feed.data.FeedDataOperation;
import com.ss.android.ugc.aweme.feed.plato.core.FeedDataContextMonitor;
import kotlin.jvm.functions.Function1;

/* loaded from: classes36.dex */
public class ALambdaS53S2100000_40 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS53S2100000_40 aLambdaS53S2100000_40, Object obj) {
        String string;
        FeedDataOperation feedDataOperation = (FeedDataOperation) obj;
        C083V c083vLJIIJ = ((FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS53S2100000_40.l2).LIZIZ.LJIIJ(aLambdaS53S2100000_40.s0, aLambdaS53S2100000_40.s1);
        String str = aLambdaS53S2100000_40.s0;
        if (feedDataOperation != null) {
            if (c083vLJIIJ == null || (string = Integer.valueOf(c083vLJIIJ.LIZJ).toString()) == null) {
                string = "-999";
            }
            feedDataOperation.appendParam("status_code", string);
            if (str == null) {
                str = "";
            }
            feedDataOperation.appendParam("aid", str);
        }
        return c083vLJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS53S2100000_40 aLambdaS53S2100000_40, Object obj) {
        String string;
        FeedDataOperation feedDataOperation = (FeedDataOperation) obj;
        C083V c083vLJIILIIL = ((FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS53S2100000_40.l2).LIZIZ.LJIILIIL(aLambdaS53S2100000_40.s1, aLambdaS53S2100000_40.s0);
        String str = aLambdaS53S2100000_40.s1;
        if (feedDataOperation != null) {
            if (c083vLJIILIIL == null || (string = Integer.valueOf(c083vLJIILIIL.LIZJ).toString()) == null) {
                string = "-999";
            }
            feedDataOperation.appendParam("status_code", string);
            if (str == null) {
                str = "";
            }
            feedDataOperation.appendParam("uid", str);
        }
        return c083vLJIILIIL;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS53S2100000_40(com.ss.android.ugc.aweme.feed.plato.core.FeedDataContextMonitor.IFeedDataContextDelegate r3, java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            if (r6 == 0) goto L10
            r1 = r2
            r1.l2 = r3
            r1.s1 = r4
            r1.s0 = r5
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l2 = r3
            r1.s0 = r4
            r1.s1 = r5
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS53S2100000_40.<init>(com.ss.android.ugc.aweme.feed.plato.core.FeedDataContextMonitor$IFeedDataContextDelegate, java.lang.String, java.lang.String, int):void");
    }
}
