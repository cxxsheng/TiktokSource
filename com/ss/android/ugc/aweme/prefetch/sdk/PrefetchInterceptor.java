package com.ss.android.ugc.aweme.prefetch.sdk;

import X.C1002310c54;
import X.C1016660cSD;
import X.C1016670cSE;
import X.C1016680cSF;
import android.net.Uri;
import android.text.TextUtils;
import androidx.collection.RenamedLruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Invocation;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PrefetchInterceptor implements Interceptor {
    public final boolean a;
    public String b = "";
    public boolean c = true;

    public PrefetchInterceptor(boolean z) {
        this.a = z;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) throws Exception {
        Invocation invocation;
        Method method;
        String strJoinToString$default;
        SsResponse<?> ssResponse;
        SsResponse<?> ssResponseProceed;
        SsResponse<?> ssResponseProceed2 = null;
        Integer numValueOf = null;
        ssResponseProceed2 = null;
        ssResponseProceed2 = null;
        if (chain == null) {
            return null;
        }
        Request request = chain.request();
        if (request != null && (invocation = (Invocation) request.tag(Invocation.class)) != null && (method = invocation.method()) != null) {
            if (this.b.length() == 0) {
                Uri uri = Uri.parse(chain.request().getUrl());
                String queryParameter = uri.getQueryParameter(Scene.SCENE_SERVICE);
                if (queryParameter == null) {
                    if (!TextUtils.isEmpty(uri.getQueryParameter("product_id"))) {
                        queryParameter = "goods_detail_page";
                    } else {
                        queryParameter = "";
                    }
                }
                this.b = queryParameter;
            }
            List<?> listArguments = invocation.arguments();
            if (listArguments == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listArguments, Constants.ACCEPT_TIME_SEPARATOR_SERVER, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(252), 30, null)) == null) {
                strJoinToString$default = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(method.getName());
            sb.append('(');
            sb.append(strJoinToString$default);
            sb.append(')');
            String strRelease = StringBuilderCache.release(sb);
            RenamedLruCache<String, C1016670cSE> renamedLruCache = C1016680cSF.LIZ;
            C1016670cSE c1016670cSE = renamedLruCache.get(strRelease);
            if (c1016670cSE == null) {
                LIZ(this, false, false, false, 6);
                if (!this.a) {
                    RenamedLruCache<String, Boolean> renamedLruCache2 = C1016680cSF.LIZIZ;
                    synchronized (renamedLruCache2) {
                        renamedLruCache2.put(strRelease, Boolean.TRUE);
                    }
                }
                try {
                    SsResponse<?> ssResponseProceed3 = chain.proceed(chain.request());
                    if (!this.a) {
                        RenamedLruCache<String, Boolean> renamedLruCache3 = C1016680cSF.LIZIZ;
                        synchronized (renamedLruCache3) {
                            renamedLruCache3.remove(strRelease);
                        }
                    }
                    this.c = false;
                    return ssResponseProceed3;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pre3.sd.pre75", "int", "java/lang/Exception", ProfileManager.VERSION);
                    throw e;
                }
            }
            if (!this.a) {
                LIZ(this, true, false, false, 6);
                c1016670cSE.LJ++;
                synchronized (c1016670cSE) {
                    int i = c1016670cSE.LJ - 1;
                    c1016670cSE.LJ = i;
                    c1016670cSE.LJFF = true;
                    C1016660cSD c1016660cSD = c1016670cSE.LIZ;
                    if (c1016670cSE.LIZLLL <= 0 && i <= 0) {
                        renamedLruCache.remove(strRelease);
                    }
                    if (c1016660cSD != null && c1016660cSD.LIZ == 200) {
                        this.c = false;
                        ssResponseProceed = c1016660cSD.LIZIZ;
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("取值逻辑错误，或者CODE错误");
                        if (c1016660cSD != null) {
                            numValueOf = Integer.valueOf(c1016660cSD.LIZ);
                        }
                        sb2.append(numValueOf);
                        StringBuilderCache.release(sb2);
                        Throwable th = c1016670cSE.LIZIZ;
                        if (th == null) {
                            ssResponseProceed = chain.proceed(chain.request());
                        } else {
                            throw th;
                        }
                    }
                }
                return ssResponseProceed;
            }
            c1016670cSE.LIZLLL++;
            synchronized (c1016670cSE) {
                c1016670cSE.LIZLLL--;
                if (c1016670cSE.LJFF) {
                    LIZ(this, false, false, true, 3);
                } else if (c1016670cSE.LIZJ) {
                    LIZ(this, false, true, false, 5);
                    if (c1016670cSE.LIZLLL <= 0 && c1016670cSE.LJ <= 0 && c1016670cSE.LJFF) {
                        renamedLruCache.remove(strRelease);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("重复预请求，拿到第一个预请求结果");
                    C1016660cSD c1016660cSD2 = c1016670cSE.LIZ;
                    if (c1016660cSD2 != null) {
                        ssResponse = c1016660cSD2.LIZIZ;
                    } else {
                        ssResponse = null;
                    }
                    sb3.append(ssResponse);
                    StringBuilderCache.release(sb3);
                    C1016660cSD c1016660cSD3 = c1016670cSE.LIZ;
                    if (c1016660cSD3 != null) {
                        ssResponseProceed2 = c1016660cSD3.LIZIZ;
                    }
                } else {
                    RenamedLruCache<String, Boolean> renamedLruCache4 = C1016680cSF.LIZIZ;
                    synchronized (renamedLruCache4) {
                        if (Intrinsics.areEqual(renamedLruCache4.get(strRelease), Boolean.TRUE)) {
                            LIZ(this, false, false, true, 3);
                            renamedLruCache4.remove(strRelease);
                        } else {
                            LIZ(this, false, false, false, 7);
                            try {
                                ssResponseProceed2 = chain.proceed(chain.request());
                                int iCode = ssResponseProceed2.code();
                                Intrinsics.checkNotNull(ssResponseProceed2);
                                c1016670cSE.LIZ = new C1016660cSD(iCode, ssResponseProceed2);
                                c1016670cSE.LIZJ = true;
                                this.c = false;
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pre3.sd.pre75", "int", "java/lang/Throwable", ProfileManager.VERSION);
                                c1016670cSE.LIZIZ = th2;
                                throw th2;
                            }
                        }
                    }
                }
            }
            return ssResponseProceed2;
        }
        return chain.proceed(chain.request());
    }

    public static void LIZ(PrefetchInterceptor prefetchInterceptor, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        if (prefetchInterceptor.c) {
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, prefetchInterceptor.b), TuplesKt.to("isPrefetch", String.valueOf(prefetchInterceptor.a)));
            if (prefetchInterceptor.a) {
                mapMutableMapOf.put("lateRequest", String.valueOf(z3));
                mapMutableMapOf.put("repeatRequest", String.valueOf(z2));
            } else {
                mapMutableMapOf.put("hasFocus", String.valueOf(z));
            }
            C1002310c54.LIZJ("PRE_REQUEST_MOB", mapMutableMapOf);
        }
    }
}
