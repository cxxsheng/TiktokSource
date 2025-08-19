package com.bytedance.locallife.tempo2.resourceloader;

import X.C1533570ptw;
import X.C1533580ptx;
import X.C1533610pu0;
import X.C1869810yeG;
import X.InterfaceC1533620pu1;
import android.net.Uri;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.locallife.tempo2.utils.ThreadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.res.ForestConfigSeriveImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes26.dex */
public final class Tempo2DefaultResourceLoader implements InterfaceC1533620pu1 {
    public static final Tempo2DefaultResourceLoader LIZ = new Tempo2DefaultResourceLoader();
    public static final C1533580ptx LIZIZ;
    public static final String LIZJ;
    public static final Lazy LIZLLL;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ptx] */
    static {
        final int i = ((int) Runtime.getRuntime().totalMemory()) / 12;
        LIZIZ = new LruCache<String, C1533570ptw>(i) { // from class: X.0ptx
            /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0024 A[PHI: r2
              0x0024: PHI (r2v1 int) = (r2v0 int), (r2v5 int) binds: [B:16:0x0021, B:8:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // android.util.LruCache
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final int sizeOf(java.lang.String r5, X.C1533570ptw r6) {
                /*
                    r4 = this;
                    X.0ptw r6 = (X.C1533570ptw) r6
                    r3 = 0
                    if (r6 == 0) goto L20
                    byte[] r0 = r6.LIZ
                    if (r0 == 0) goto L20
                    int r2 = r0.length
                La:
                    java.lang.String r1 = r6.LIZLLL
                    if (r1 == 0) goto L24
                    java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8
                    byte[] r1 = r1.getBytes(r0)
                    java.lang.String r0 = "getBytes(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    int r0 = r1.length
                L1a:
                    int r2 = r2 + r0
                    if (r6 == 0) goto L1e
                    r3 = 2
                L1e:
                    int r2 = r2 + r3
                    return r2
                L20:
                    r2 = 0
                    if (r6 == 0) goto L24
                    goto La
                L24:
                    r0 = 0
                    goto L1a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1533580ptx.sizeOf(java.lang.Object, java.lang.Object):int");
            }
        };
        LIZJ = ForestConfigSeriveImpl.LIZJ().LIZ();
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(205));
    }

    @Override // X.InterfaceC1533620pu1
    public final C1533570ptw LIZ(String uri) {
        C1533570ptw c1533570ptw;
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1533610pu0 c1533610pu0LIZLLL = LIZLLL(uri);
        if (c1533610pu0LIZLLL == null || c1533610pu0LIZLLL.LIZ.length() == 0 || (c1533570ptw = LIZIZ.get(c1533610pu0LIZLLL.LIZ)) == null) {
            return null;
        }
        c1533570ptw.LIZJ = true;
        c1533570ptw.LJIIIIZZ = "cache";
        LIZJ(c1533610pu0LIZLLL, c1533570ptw);
        return c1533570ptw;
    }

    public static C1533610pu0 LIZLLL(String str) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        Uri uri = Uri.parse(str);
        if (!Intrinsics.areEqual("aweme", uri.getScheme()) || !Intrinsics.areEqual("tempo", uri.getHost()) || (queryParameter = uri.getQueryParameter("channel")) == null || queryParameter.length() == 0 || (queryParameter2 = uri.getQueryParameter("bundle")) == null || queryParameter2.length() == 0 || (queryParameter3 = uri.getQueryParameter("prefix")) == null || queryParameter3.length() == 0) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ);
        sb.append(queryParameter3);
        sb.append('/');
        sb.append(queryParameter);
        sb.append('/');
        sb.append(queryParameter2);
        return new C1533610pu0(StringBuilderCache.release(sb), queryParameter, queryParameter2);
    }

    public static void LIZJ(C1533610pu0 c1533610pu0, C1533570ptw c1533570ptw) {
        if (System.currentTimeMillis() - c1533570ptw.LJIIJ <= 60000) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new Tempo2DefaultResourceLoader$checkUpdate$1(c1533610pu0, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1533570ptw LJFF(com.bytedance.forest.model.Response r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.resourceloader.Tempo2DefaultResourceLoader.LJFF(com.bytedance.forest.model.Response, java.lang.String):X.0ptw");
    }

    public static Object LJ(C1533610pu0 c1533610pu0, C1869810yeG c1869810yeG, Continuation continuation) {
        Response responseExecute = null;
        RequestParams requestParams = new RequestParams(null, 1, null);
        requestParams.setDisableBuiltin(true);
        requestParams.setLoadRetryTimes(3);
        requestParams.LJIILIIL = true;
        requestParams.setEnableMemoryCache(Boxing.boxBoolean(true));
        requestParams.setEnableCDNCache(Boxing.boxBoolean(true));
        requestParams.setChannel(c1533610pu0.LIZIZ);
        requestParams.setBundle(c1533610pu0.LIZJ);
        String str = c1533610pu0.LIZ;
        Forest forest = (Forest) LIZLLL.getValue();
        if (forest != null) {
            String str2 = c1533610pu0.LIZ;
            requestParams.setDisableCdn(true);
            RequestOperation requestOperationCreateSyncRequest = forest.createSyncRequest(str2, requestParams);
            if (requestOperationCreateSyncRequest != null) {
                responseExecute = requestOperationCreateSyncRequest.execute();
            }
        }
        C1533570ptw c1533570ptwLJFF = LJFF(responseExecute, str);
        byte[] bArr = c1533570ptwLJFF.LIZ;
        if (bArr != null && bArr.length != 0) {
            return c1533570ptwLJFF;
        }
        return ThreadUtils.LIZ.LIZJ(c1869810yeG, new ALambdaS556S0200000_31(c1533610pu0, requestParams, 55), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008d  */
    /* JADX WARN: Type inference failed for: r3v6, types: [X.0pty] */
    @Override // X.InterfaceC1533620pu1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.lang.String r10, com.bytedance.locallife.tempo2.resource.Type r11, X.C1869810yeG r12, kotlin.coroutines.Continuation<? super X.C1533570ptw> r13) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.resourceloader.Tempo2DefaultResourceLoader.LIZIZ(java.lang.String, com.bytedance.locallife.tempo2.resource.Type, X.0yeG, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
