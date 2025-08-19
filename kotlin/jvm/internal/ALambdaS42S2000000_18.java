package kotlin.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes11.dex */
public class ALambdaS42S2000000_18 extends Lambda implements Function0 {
    public final int $t;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS42S2000000_18 aLambdaS42S2000000_18) {
        int i = 0;
        if (aLambdaS42S2000000_18.s0 != null && Intrinsics.areEqual(aLambdaS42S2000000_18.s1, "sticker_aigc") && StringsKt__StringsJVMKt.startsWith$default(aLambdaS42S2000000_18.s0, "prop_inspiration", false, 2, null)) {
            i = 1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS42S2000000_18 aLambdaS42S2000000_18) {
        int i = 0;
        if (aLambdaS42S2000000_18.s0 != null && ((Intrinsics.areEqual(aLambdaS42S2000000_18.s1, "lora_ai") || Intrinsics.areEqual(aLambdaS42S2000000_18.s1, "lora_ai_ugc")) && StringsKt__StringsJVMKt.startsWith$default(aLambdaS42S2000000_18.s0, "prop_inspiration", false, 2, null))) {
            i = 1;
        }
        return Integer.valueOf(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS42S2000000_18 r5) {
        /*
            java.lang.String r4 = r5.s0
            java.lang.String r3 = r5.s1
            com.ss.android.ugc.aweme.services.outside.IAvOutsideService r0 = com.ss.android.ugc.aweme.AvOutsideServiceImpl.LIZ()
            com.ss.android.ugc.aweme.services.outside.IAvOutsidePublishService r0 = r0.publishService()
            boolean r0 = r0.appSupportPublish()
            if (r0 != 0) goto L5b
            kotlin.jvm.internal.ALambdaS25S2000000_18 r1 = new kotlin.jvm.internal.ALambdaS25S2000000_18
            r0 = 6
            r1.<init>(r4, r3, r0)
            java.lang.String r0 = "blockEnterCreativePage"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            kotlin.Lazy r0 = dmt.av.video.router.CreativeRouterBlockWhiteList.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r3)
            if (r0 != 0) goto L5b
            X.0KkS r2 = X.C530450KkS.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "block enter page:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " shootWay:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJI(r2, r0)
            r0 = 865(0x361, float:1.212E-42)
            kotlin.jvm.internal.AFLambdaS314S0000000_16 r2 = kotlin.jvm.internal.AFLambdaS314S0000000_16.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS314S0000000_16 r2 = (kotlin.jvm.internal.AFLambdaS314S0000000_16) r2
            r0 = 0
            com.ss.android.ugc.aweme.utils.ThreadExtensionKt.LIZLLL(r0, r2)
            r0 = 0
        L56:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L5b:
            r0 = 1
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS42S2000000_18.invoke$2(kotlin.jvm.internal.ALambdaS42S2000000_18):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S2000000_18(String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
