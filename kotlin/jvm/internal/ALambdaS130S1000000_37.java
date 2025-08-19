package kotlin.jvm.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class ALambdaS130S1000000_37 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return this.s0;
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS130S1000000_37 aLambdaS130S1000000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url is ");
        sb.append(aLambdaS130S1000000_37.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS130S1000000_37 aLambdaS130S1000000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url is ");
        sb.append(aLambdaS130S1000000_37.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS130S1000000_37 aLambdaS130S1000000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS130S1000000_37.s0);
        sb.append(" happened!");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS130S1000000_37 aLambdaS130S1000000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("use thread-pool do component generate:");
        sb.append(aLambdaS130S1000000_37.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS130S1000000_37 aLambdaS130S1000000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("use thread-pool do component generate:");
        sb.append(aLambdaS130S1000000_37.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS130S1000000_37 aLambdaS130S1000000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS130S1000000_37.s0);
        sb.append(" happened!");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS130S1000000_37 r8) {
        /*
            com.bytedance.locallife.tempo2.resourceloader.Tempo2DefaultResourceLoader r0 = com.bytedance.locallife.tempo2.resourceloader.Tempo2DefaultResourceLoader.LIZ
            java.lang.String r6 = r8.s0
            r0.getClass()
            java.lang.String r8 = "1"
            java.lang.String r7 = "java/lang/Throwable"
            java.lang.String r3 = "getResultFromRawHttp"
            java.lang.String r2 = "c.b.lo.tempo2.res1.Tempo2DefaultResourceLoader"
            okhttp3.OkHttpClient r1 = new okhttp3.OkHttpClient
            r1.<init>()
            okhttp3.Request$Builder r0 = new okhttp3.Request$Builder
            r0.<init>()
            r0.url(r6)
            okhttp3.Request r0 = r0.build()
            okhttp3.Call r0 = r1.newCall(r0)
            okhttp3.Response r1 = r0.execute()     // Catch: java.lang.Throwable -> L2c
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L2c
            goto L37
        L2c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r7, r8)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        L37:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            r4 = 0
            if (r0 == 0) goto L3f
            r1 = r4
        L3f:
            okhttp3.Response r1 = (okhttp3.Response) r1
            if (r1 == 0) goto L44
            goto L46
        L44:
            r5 = r4
            goto L50
        L46:
            okhttp3.ResponseBody r0 = r1.body()     // Catch: java.lang.Throwable -> L54
            if (r0 == 0) goto L44
            byte[] r5 = r0.bytes()     // Catch: java.lang.Throwable -> L54
        L50:
            kotlin.Result.m1866constructorimpl(r5)     // Catch: java.lang.Throwable -> L54
            goto L5f
        L54:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r7, r8)
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r5)
        L5f:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r5)
            if (r0 == 0) goto L66
            r5 = r4
        L66:
            byte[] r5 = (byte[]) r5
            X.0ptw r3 = new X.0ptw
            if (r1 == 0) goto Laf
            boolean r2 = r1.isSuccessful()
            java.lang.String r1 = r1.message()
            if (r1 != 0) goto L78
        L76:
            java.lang.String r1 = ""
        L78:
            java.lang.String r0 = "-1"
            r3.<init>(r1, r2, r0, r5)
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r3.LJFF = r6
            if (r5 == 0) goto Lac
            int r0 = r5.length
            long r0 = (long) r0
        L88:
            r3.LJII = r0
            java.lang.String r0 = "OkHttp"
            r3.LJIIIIZZ = r0
            byte[] r2 = r3.LIZ
            if (r2 == 0) goto Lab
            int r0 = r2.length
            if (r0 == 0) goto Lab
            com.bytedance.locallife.tempo2.resource.Type r1 = com.bytedance.locallife.tempo2.resource.Type.TEMPLATE
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.0ydE r0 = X.C1869180ydF.LIZJ
            r0.getClass()
            X.0ydF r0 = X.C1869170ydE.LIZ(r4, r2)
            if (r0 == 0) goto La9
            java.lang.String r4 = r0.LIZ
        La9:
            r3.LJIIJJI = r4
        Lab:
            return r3
        Lac:
            r0 = -1
            goto L88
        Laf:
            r2 = 0
            goto L76
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS130S1000000_37.invoke$6(kotlin.jvm.internal.ALambdaS130S1000000_37):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S1000000_37(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
