package com.ss.android.ugc.core.fastloader.inject;

import X.C1GNE;
import X.C1GNL;
import X.C2335931GPc;
import X.C2335941GPd;
import X.C2335951GPe;
import X.C2335971GPg;
import X.C2336001GPj;
import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.core.fastloader.FastLoaderManager;
import com.ss.android.ugc.core.fastloader.cache.CacheDataWrap;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class InjectServiceImpl implements IInjectService {
    public static final InjectServiceImpl LIZLLL = new InjectServiceImpl();
    public static final List<C2336001GPj> LIZ = new ArrayList();
    public static final List<C2336001GPj> LIZIZ = new ArrayList();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(233));

    @Override // com.ss.android.ugc.core.fastloader.inject.IInjectService
    public final C2336001GPj LIZ(Call<?> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        for (C2336001GPj c2336001GPj : LIZ) {
            if (Intrinsics.areEqual(c2336001GPj.LJII, call)) {
                return c2336001GPj;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.core.fastloader.inject.IInjectService
    public final SsResponse<?> LIZIZ(Interceptor.Chain chain) throws IOException {
        String strLIZ;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Call call = chain.call();
        Intrinsics.checkNotNullExpressionValue(call, "chain.call()");
        C2336001GPj c2336001GPjLIZ = LIZ(call);
        SsResponse<?> ssResponseProceed = chain.proceed(chain.request());
        Intrinsics.checkNotNull(c2336001GPjLIZ);
        Intrinsics.checkNotNull(c2336001GPjLIZ);
        if (c2336001GPjLIZ.LJI.length() > 0) {
            strLIZ = c2336001GPjLIZ.LJI;
        } else {
            strLIZ = c2336001GPjLIZ.LIZ();
        }
        C2335971GPg c2335971GPg = c2336001GPjLIZ.LJFF;
        Object objBody = ssResponseProceed.body();
        Intrinsics.checkNotNullExpressionValue(objBody, "response.body()");
        putInjectData(strLIZ, c2335971GPg, objBody);
        return ssResponseProceed;
    }

    @Override // com.ss.android.ugc.core.fastloader.inject.IInjectService
    public final C2336001GPj LIZJ(Call<?> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            C2336001GPj c2336001GPj = (C2336001GPj) it.next();
            if (Intrinsics.areEqual(c2336001GPj.LJII, call)) {
                return c2336001GPj;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.core.fastloader.inject.IInjectService
    public final CacheDataWrap LIZLLL(Call<?> call) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(call, "call");
        C2336001GPj c2336001GPjLIZJ = LIZJ(call);
        if (c2336001GPjLIZJ == null) {
            return null;
        }
        C2335971GPg c2335971GPg = c2336001GPjLIZJ.LJFF;
        Intrinsics.checkNotNull(c2336001GPjLIZJ);
        if (c2336001GPjLIZJ.LJI.length() > 0) {
            strLIZ = c2336001GPjLIZJ.LJI;
        } else {
            strLIZ = c2336001GPjLIZJ.LIZ();
        }
        CacheDataWrap cacheDataWrapFetchInjectedData = fetchInjectedData(strLIZ, c2335971GPg);
        if (cacheDataWrapFetchInjectedData != null && cacheDataWrapFetchInjectedData.getResponse() != null) {
            c2335971GPg.getClass();
        }
        return cacheDataWrapFetchInjectedData;
    }

    @Override // com.ss.android.ugc.core.fastloader.inject.IInjectService
    public final CacheDataWrap fetchInjectedData(String requestKey, C2335971GPg config) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(config, "config");
        C2335951GPe c2335951GPe = (C2335951GPe) LIZJ.getValue();
        c2335951GPe.getClass();
        CacheDataWrap cacheDataWrapLIZ = c2335951GPe.LIZ.LIZ(requestKey);
        if (cacheDataWrapLIZ == null && config.LIZ) {
            return c2335951GPe.LIZIZ.LIZ(requestKey);
        }
        return cacheDataWrapLIZ;
    }

    @Override // com.ss.android.ugc.core.fastloader.inject.IInjectService
    public final void putInjectData(String requestKey, C2335971GPg injectConfig, Object data) throws IOException {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(injectConfig, "injectConfig");
        Intrinsics.checkNotNullParameter(data, "data");
        C2335951GPe c2335951GPe = (C2335951GPe) LIZJ.getValue();
        c2335951GPe.getClass();
        C1GNE c1gne = c2335951GPe.LIZ;
        CacheDataWrap data2 = C1GNL.LIZ(data);
        c1gne.getClass();
        Intrinsics.checkNotNullParameter(data2, "data");
        c1gne.LIZ.put(requestKey, data2);
        if (injectConfig.LIZ) {
            C2335931GPc c2335931GPc = c2335951GPe.LIZIZ;
            String json = null;
            if (data instanceof TypedInput) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(((TypedInput) data).in()));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb.append(line);
                        }
                    }
                    bufferedReader.close();
                    json = sb.toString();
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.co.fastloader.ca.ICacheDataSourceKt", "pad", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                if (C2335941GPd.LIZ == null) {
                    C2335941GPd.LIZ = new Gson();
                }
                json = GsonProtectorUtils.toJson(C2335941GPd.LIZ, data);
            }
            String name = data.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "data.javaClass.name");
            CacheDataWrap cacheDataWrap = new CacheDataWrap(System.currentTimeMillis(), data, json, name);
            c2335931GPc.getClass();
            Context context = FastLoaderManager.INSTANCE.getContext();
            if (context != null) {
                String spName = c2335931GPc.LIZ;
                if (C2335941GPd.LIZ == null) {
                    C2335941GPd.LIZ = new Gson();
                }
                String json2 = GsonProtectorUtils.toJson(C2335941GPd.LIZ, cacheDataWrap);
                Intrinsics.checkNotNullExpressionValue(json2, "GsonUtil.toJson(data)");
                Intrinsics.checkNotNullParameter(spName, "spName");
                int size = 0;
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, spName, 0);
                if (sharedPreferences != null) {
                    Map<String, ?> all = sharedPreferences.getAll();
                    if (all != null) {
                        size = all.size();
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    if (size >= 10) {
                        if (editorEdit != null) {
                            editorEdit.clear();
                        } else {
                            return;
                        }
                    } else if (editorEdit == null) {
                        return;
                    }
                    SharedPreferences.Editor editorPutString = editorEdit.putString(requestKey, json2);
                    if (editorPutString != null) {
                        editorPutString.apply();
                    }
                }
            }
        }
    }
}
