package kotlin.jvm.internal;

import X.C083V;
import X.C20101313eC;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.plato.core.FeedDataContextMonitor;
import com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public class ALambdaS78S2100000_40 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS78S2100000_40 aLambdaS78S2100000_40) {
        ALog.e(aLambdaS78S2100000_40.s1, aLambdaS78S2100000_40.s0, (Throwable) aLambdaS78S2100000_40.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS78S2100000_40 aLambdaS78S2100000_40) {
        FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate = (FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS78S2100000_40.l2;
        String str = aLambdaS78S2100000_40.s1;
        return (C083V) iFeedDataContextDelegate.LJIIZILJ(str, "deleteByAid", new ALambdaS53S2100000_40(iFeedDataContextDelegate, aLambdaS78S2100000_40.s0, str, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS78S2100000_40 aLambdaS78S2100000_40) {
        FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate = (FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS78S2100000_40.l2;
        String str = aLambdaS78S2100000_40.s0;
        return (C083V) iFeedDataContextDelegate.LJIIZILJ(str, "deleteByUid", new ALambdaS53S2100000_40(iFeedDataContextDelegate, aLambdaS78S2100000_40.s1, str, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS78S2100000_40 aLambdaS78S2100000_40) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createScene ,sceneId = ");
        sb.append(aLambdaS78S2100000_40.s1);
        C20101313eC.LIZ("PMOperate_DVManager", StringBuilderCache.release(sb));
        ((DVideoPreloadManager) aLambdaS78S2100000_40.l2).LIZLLL.LJIJ(aLambdaS78S2100000_40.s1, aLambdaS78S2100000_40.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S2100000_40(String str, DVideoPreloadManager dVideoPreloadManager, String str2, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.l2 = dVideoPreloadManager;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S2100000_40(String str, String str2, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = th;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS78S2100000_40(com.ss.android.ugc.aweme.feed.plato.core.FeedDataContextMonitor.IFeedDataContextDelegate r3, java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 1 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l2 = r3
            r1.s0 = r4
            r1.s1 = r5
            r0 = 0
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l2 = r3
            r1.s1 = r4
            r1.s0 = r5
            r0 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS78S2100000_40.<init>(com.ss.android.ugc.aweme.feed.plato.core.FeedDataContextMonitor$IFeedDataContextDelegate, java.lang.String, java.lang.String, int):void");
    }
}
