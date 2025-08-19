package kotlin.jvm.internal;

import X.C20101313eC;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public class ALambdaS11S1102000_40 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S1102000_40 aLambdaS11S1102000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("move media to SC ,sceneId = ");
        sb.append(aLambdaS11S1102000_40.s0);
        sb.append(" , fromPosition = ");
        sb.append(aLambdaS11S1102000_40.i2);
        sb.append(", toPosition = ");
        sb.append(aLambdaS11S1102000_40.i3);
        C20101313eC.LIZ("PMOperate_DVManager", StringBuilderCache.release(sb));
        ((DVideoPreloadManager) aLambdaS11S1102000_40.l1).LIZLLL.LJIL(aLambdaS11S1102000_40.s0, aLambdaS11S1102000_40.i2, aLambdaS11S1102000_40.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S1102000_40 aLambdaS11S1102000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove media to SC ,sceneId = ");
        sb.append(aLambdaS11S1102000_40.s0);
        sb.append(" , startPotion = ");
        sb.append(aLambdaS11S1102000_40.i3);
        sb.append(", count = ");
        sb.append(aLambdaS11S1102000_40.i2);
        C20101313eC.LIZ("PMOperate_DVManager", StringBuilderCache.release(sb));
        ((DVideoPreloadManager) aLambdaS11S1102000_40.l1).LIZLLL.LJ(aLambdaS11S1102000_40.s0, aLambdaS11S1102000_40.i3, aLambdaS11S1102000_40.i2);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS11S1102000_40(java.lang.String r3, int r4, int r5, com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager r6, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            if (r7 == 0) goto L12
            r1 = r2
            r1.s0 = r3
            r1.i3 = r4
            r1.i2 = r5
            r1.l1 = r6
            r0 = 0
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.s0 = r3
            r1.i2 = r4
            r1.i3 = r5
            r1.l1 = r6
            r0 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS11S1102000_40.<init>(java.lang.String, int, int, com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager, int):void");
    }
}
