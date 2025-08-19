package com.ss.android.ugc.aweme.feed.danmaku.pendant;

import X.C527430Kfa;
import com.ss.android.ugc.aweme.feed.danmaku.pendant.RemoteResource;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class ExtractLottieJsonSaver extends AbstractResourceSaver {
    @Override // com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver
    public final String LIZIZ(RemoteResource resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        return "json";
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver
    public final boolean LIZLLL(RemoteResource resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        if (resource.LIZJ != RemoteResource.Type.LOTTIE || !StringsKt__StringsKt.contains$default((CharSequence) resource.LIZ, '.', false, 2, (Object) null)) {
            return false;
        }
        return StringsKt__StringsJVMKt.endsWith$default(resource.LIZ, ".json", false, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtractLottieJsonSaver(UnzipResourceSaver unzipResourceSaver, C527430Kfa mapper) {
        super(unzipResourceSaver, mapper);
        Intrinsics.checkNotNullParameter(mapper, "mapper");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    @Override // com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(com.ss.android.ugc.aweme.feed.danmaku.pendant.RemoteResource r8, java.io.File r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.io.IOException {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.feed.danmaku.pendant.ExtractLottieJsonSaver$savePackageInternal$1
            if (r0 == 0) goto L6e
            r6 = r10
            com.ss.android.ugc.aweme.feed.danmaku.pendant.ExtractLottieJsonSaver$savePackageInternal$1 r6 = (com.ss.android.ugc.aweme.feed.danmaku.pendant.ExtractLottieJsonSaver$savePackageInternal$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6e
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r2 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r1 = 1
            if (r0 == 0) goto L31
            if (r0 != r1) goto L74
            java.lang.Object r4 = r6.L$1
            java.io.File r4 = (java.io.File) r4
            java.lang.Object r0 = r6.L$0
            kotlin.ResultKt.throwOnFailure(r2)
        L28:
            r0.getClass()
            com.ss.android.ugc.aweme.feed.danmaku.pendant.AbstractResourceSaver.LIZJ(r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L31:
            kotlin.ResultKt.throwOnFailure(r2)
            X.0Kfa r0 = r7.LIZIZ
            java.io.File r4 = r0.LIZ(r8)
            boolean r0 = r4.exists()
            if (r0 != 0) goto L43
            r4.mkdirs()
        L43:
            java.io.File r3 = new java.io.File
            java.lang.String r0 = "config.json"
            r3.<init>(r4, r0)
            com.bytedance.common.utility.io.IOUtils.copyFile(r9, r3)
            r6.L$0 = r7
            r6.L$1 = r4
            r6.label = r1
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.feed.danmaku.pendant.ExtractLottieJsonSaver$extractJsonImages$2 r1 = new com.ss.android.ugc.aweme.feed.danmaku.pendant.ExtractLottieJsonSaver$extractJsonImages$2
            r0 = 0
            r1.<init>(r3, r7, r0)
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 == r0) goto L69
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L69:
            if (r1 != r5) goto L6c
            return r5
        L6c:
            r0 = r7
            goto L28
        L6e:
            com.ss.android.ugc.aweme.feed.danmaku.pendant.ExtractLottieJsonSaver$savePackageInternal$1 r6 = new com.ss.android.ugc.aweme.feed.danmaku.pendant.ExtractLottieJsonSaver$savePackageInternal$1
            r6.<init>(r7, r10)
            goto L12
        L74:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.pendant.ExtractLottieJsonSaver.LJFF(com.ss.android.ugc.aweme.feed.danmaku.pendant.RemoteResource, java.io.File, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
