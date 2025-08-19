package kotlin.jvm.internal;

import X.C1031260cpl;
import X.C1263250irw;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCachePrePickExp;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheRefactorAB;
import com.ss.android.ugc.aweme.feed.cache.loader.store.provider.FeedCacheProvider;
import com.ss.android.ugc.aweme.legoImp.task.memory.hprof.HprofUploadImpl;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public class ALambdaS36S0200100_27 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS36S0200100_27 r5, java.lang.Object r6) {
        /*
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r6.length()
            r4 = 1
            r3 = 0
            if (r0 <= 0) goto L3f
            java.lang.Object r2 = r5.l1
            com.ss.android.ugc.aweme.feed.cache.loader.store.provider.FeedCacheProvider r2 = (com.ss.android.ugc.aweme.feed.cache.loader.store.provider.FeedCacheProvider) r2
            long r0 = r5.j2
            java.lang.String r0 = r2.LJFF(r0, r6, r3)
            if (r0 == 0) goto L3f
            int r0 = r0.length()
            if (r0 <= 0) goto L3f
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.feed.cache.loader.store.provider.FeedCacheProvider r0 = (com.ss.android.ugc.aweme.feed.cache.loader.store.provider.FeedCacheProvider) r0
            java.lang.Object r2 = r5.l0
            java.util.List r2 = (java.util.List) r2
            r0.getClass()
            int r1 = r2.size()
            int r0 = r0.LIZIZ
            if (r1 >= r0) goto L3f
            boolean r0 = r2.add(r6)
            if (r0 == 0) goto L3f
        L3a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L3f:
            r4 = 0
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS36S0200100_27.invoke$0(kotlin.jvm.internal.ALambdaS36S0200100_27, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS36S0200100_27 aLambdaS36S0200100_27, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = (String) ((Ref.ObjectRef) aLambdaS36S0200100_27.l0).element;
        if (str != null && str.length() > 0) {
            return Boolean.FALSE;
        }
        ((Ref.ObjectRef) aLambdaS36S0200100_27.l0).element = ((FeedCacheProvider) aLambdaS36S0200100_27.l1).LJFF(aLambdaS36S0200100_27.j2, it, false);
        String str2 = (String) ((Ref.ObjectRef) aLambdaS36S0200100_27.l0).element;
        if (str2 != null && str2.length() > 0) {
            return Boolean.valueOf(!FeedCachePrePickExp.LIZ());
        }
        if (FeedCacheRefactorAB.LIZIZ()) {
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS36S0200100_27 aLambdaS36S0200100_27, Object obj) {
        int i;
        Boolean bool = (Boolean) obj;
        HprofUploadImpl.LIZJ.decrementAndGet();
        String strLIZJ = ((C1263250irw) ((Triple) aLambdaS36S0200100_27.l1).getThird()).LIZJ();
        if (bool.booleanValue()) {
            i = 10;
        } else {
            i = 11;
        }
        C1031260cpl.LIZ(i, System.currentTimeMillis() - aLambdaS36S0200100_27.j2, strLIZJ, null);
        if (bool.booleanValue() && ((File) aLambdaS36S0200100_27.l0).exists()) {
            FileUtils.LJIIZILJ((File) aLambdaS36S0200100_27.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS36S0200100_27) (LINE:67239943) kotlin.jvm.internal.ALambdaS36S0200100_27.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS36S0200100_27(Triple triple, Triple<? extends File, String, C1263250irw> triple2, long j, File file) {
        Object obj;
        super(1);
        this.$t = file;
        this.l1 = triple;
        this.j2 = triple2;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS36S0200100_27) (LINE:67305479) kotlin.jvm.internal.ALambdaS36S0200100_27.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS36S0200100_27(FeedCacheProvider feedCacheProvider, FeedCacheProvider feedCacheProvider2, long j, List<String> list) {
        Object obj;
        super(1);
        this.$t = list;
        this.l1 = feedCacheProvider;
        this.j2 = feedCacheProvider2;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS36S0200100_27) (LINE:67371008) kotlin.jvm.internal.ALambdaS36S0200100_27.$t int, block:B:2:0x0000 */
    public ALambdaS36S0200100_27(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, FeedCacheProvider feedCacheProvider, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = objectRef;
        this.l1 = objectRef2;
        this.j2 = feedCacheProvider;
    }
}
