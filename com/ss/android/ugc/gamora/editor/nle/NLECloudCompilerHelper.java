package com.ss.android.ugc.gamora.editor.nle;

import X.C1776250wDM;
import X.C19865612hH;
import X.C19865712hI;
import X.C1G59;
import X.C2311271FSg;
import X.C3171014s;
import X.InterfaceC2311281FSh;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import com.bytedance.ies.nle.editor_jni.INLEHTTPClientDelegateWrapper;
import com.bytedance.ies.nle.editor_jni.NLEMediaRemoteJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.gamora.editor.nle.CloudCompilerTask;
import com.ss.android.ugc.gamora.editor.nle.NLECloudCompilerHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS99S1000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes47.dex */
public final class NLECloudCompilerHelper {
    public static final Lazy<NLECloudCompilerHelper> LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS348S0000000_50.get$arr$(689));
    public boolean LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final C2311271FSg LIZLLL;

    public final Map<String, List<InterfaceC2311281FSh>> LIZLLL() {
        return (Map) this.LIZJ.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1FSg] */
    public NLECloudCompilerHelper() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS300S0000000_4.get$arr$(1009));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(871));
        this.LIZLLL = new LruCache<String, CloudCompilerTask>() { // from class: X.1FSg
            {
                super(2);
            }

            @Override // android.util.LruCache
            public final void entryRemoved(boolean z, String str, CloudCompilerTask cloudCompilerTask, CloudCompilerTask cloudCompilerTask2) {
                String str2 = str;
                CloudCompilerTask cloudCompilerTask3 = cloudCompilerTask;
                if (z) {
                    if (cloudCompilerTask3 != null) {
                        C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "NLECloudCompiler", "nle cloud compiler cancel");
                        C19865612hH c19865612hH = cloudCompilerTask3.LIZ;
                        if (c19865612hH != null) {
                            c19865612hH.LIZ();
                        }
                        Job job = cloudCompilerTask3.LIZJ;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        NLECloudCompilerHelper nLECloudCompilerHelper = this.LIZ;
                        Intrinsics.checkNotNull(str2);
                        nLECloudCompilerHelper.LIZJ(str2);
                    }
                }
            }
        };
    }

    public final void LJFF() {
        C19865712hI c19865712hI = C19865712hI.LIZ;
        synchronized (c19865712hI) {
            if (!C19865712hI.LIZIZ) {
                NLE.LIZLLL.LIZ(CollectionsKt__CollectionsKt.arrayListOf("ttvesdk", "NLEMediaRemoteJni"));
                INLEHTTPClientDelegateWrapper iNLEHTTPClientDelegateWrapper = C19865712hI.LIZJ;
                if (iNLEHTTPClientDelegateWrapper != null) {
                    NLEMediaRemoteJniJNI.NLENetworkClientDelegateWrapper_setHttpClientWrapper(INLEHTTPClientDelegateWrapper.getCPtr(iNLEHTTPClientDelegateWrapper), iNLEHTTPClientDelegateWrapper);
                }
                C19865712hI.LIZIZ = true;
            }
        }
        if (!this.LIZ) {
            this.LIZ = true;
            c19865712hI.LIZ(new NLENetworkTTNetClient());
        }
    }

    public final synchronized void LIZJ(String originVideoResourceId) {
        Intrinsics.checkNotNullParameter(originVideoResourceId, "originVideoResourceId");
        if (!TextUtils.isEmpty(originVideoResourceId)) {
            LIZLLL().remove(originVideoResourceId);
            remove(originVideoResourceId);
        }
    }

    public final synchronized List<InterfaceC2311281FSh> LJ(String originVideoResourceId) {
        Intrinsics.checkNotNullParameter(originVideoResourceId, "originVideoResourceId");
        if (TextUtils.isEmpty(originVideoResourceId)) {
            return null;
        }
        return LIZLLL().get(originVideoResourceId);
    }

    public final synchronized void LIZ(String originVideoResourceId) {
        Intrinsics.checkNotNullParameter(originVideoResourceId, "originVideoResourceId");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        C1G59.LJIILJJIL(c1776250wDM, "NLECloudCompilerHelper", "cancelTask");
        if (!TextUtils.isEmpty(originVideoResourceId)) {
            CloudCompilerTask cloudCompilerTask = get(originVideoResourceId);
            if (cloudCompilerTask != null) {
                C1G59.LJIILJJIL(c1776250wDM, "NLECloudCompiler", "nle cloud compiler cancel");
                C19865612hH c19865612hH = cloudCompilerTask.LIZ;
                if (c19865612hH != null) {
                    c19865612hH.LIZ();
                }
                Job job = cloudCompilerTask.LIZJ;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
            }
            LIZJ(originVideoResourceId);
        }
    }

    public final synchronized void LIZIZ(String originVideoResourceId) {
        Intrinsics.checkNotNullParameter(originVideoResourceId, "originVideoResourceId");
        if (TextUtils.isEmpty(originVideoResourceId)) {
            return;
        }
        List<InterfaceC2311281FSh> list = LIZLLL().get(originVideoResourceId);
        if (list != null) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) new ALambdaS99S1000000_50("edit_page", 22));
        }
    }

    public final synchronized void LJI(NLEModel nLEModel, String str, String str2, InterfaceC2311281FSh listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        C1G59.LJIILJJIL(c1776250wDM, "NLECloudCompilerHelper", Log.getStackTraceString(new Throwable()));
        if (!C3171014s.LIZ()) {
            listener.LIZ(999, "experiment_close");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryCloudCompilerVid originVideoResourceId is ");
        sb.append(str);
        C1G59.LJIILJJIL(c1776250wDM, "NLECloudCompilerHelper", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            listener.LIZ(1002, "origin_id_is_null");
            return;
        }
        if (((Map) this.LIZIZ.getValue()).containsKey(str)) {
            C1G59.LJIILJJIL(c1776250wDM, "NLECloudCompilerHelper", "queryCloudCompilerVid hit cache");
            listener.LIZIZ((String) ((Map) this.LIZIZ.getValue()).get(str));
            return;
        }
        if (LIZLLL().containsKey(str)) {
            C1G59.LJIILJJIL(c1776250wDM, "NLECloudCompilerHelper", "queryCloudCompilerVid task in progress");
            List<InterfaceC2311281FSh> list = LIZLLL().get(str);
            if (list != null) {
                list.add(listener);
            }
            return;
        }
        if (nLEModel == null) {
            C1G59.LJII(c1776250wDM, "NLECloudCompilerHelper", "queryCloudCompilerVid request error, nleModel is null");
            listener.LIZ(1001, "nle_model_is_null");
            return;
        }
        LJFF();
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(listener);
        Map<String, List<InterfaceC2311281FSh>> mapLIZLLL = LIZLLL();
        Intrinsics.checkNotNull(str);
        mapLIZLLL.put(str, arrayListArrayListOf);
        CloudCompilerTask cloudCompilerTask = new CloudCompilerTask();
        put(str, cloudCompilerTask);
        C1G59.LJIILJJIL(c1776250wDM, "NLECloudCompilerHelper", "queryCloudCompilerVid start request");
        cloudCompilerTask.LIZIZ(nLEModel, str, str2);
    }
}
