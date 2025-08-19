package com.bytedance.ies.android.rifle.resourceloaderx;

import O.O;
import X.C823530WCe;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.buffer.stream.BufferOutputStream;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.net.Response;
import com.bytedance.ies.android.base.runtime.depend.INetworkDepend;
import com.bytedance.ies.android.base.runtime.network.RequestMethod;
import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.global.OnUpdateListener;
import com.bytedance.ies.android.rifle.initializer.depend.global.ResourceLoadType;
import com.bytedance.ies.bullet.kit.resourceloader.GeckoXDepender;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class GeckoXResourceLoadStrategy implements IResourceLoadStrategy {
    public final GeckoXDepender LIZ;
    public static final C823530WCe LIZLLL = new C823530WCe();
    public static final String LIZIZ = "GeckoXResourceLoadStrategy";
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(135));

    @Override // com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy
    public final ILoaderDepender getDepender() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy
    public final ResourceLoadType getGeckoType() {
        return ResourceLoadType.GECKOX;
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy
    public final Object getNetworkImpl() {
        return new INetWork() { // from class: X.0qdB
            @Override // com.bytedance.geckox.net.INetWork
            public final Response doGet(String str) throws Exception {
                int iIntValue;
                if (str != null) {
                    C1561650qdE c1561650qdE = new C1561650qdE(str);
                    c1561650qdE.LIZJ = true;
                    AbstractC1518490pVc abstractC1518490pVcLIZ = c1561650qdE.LIZ();
                    if (abstractC1518490pVcLIZ != null) {
                        LinkedHashMap<String, String> linkedHashMapLIZLLL = abstractC1518490pVcLIZ.LIZLLL();
                        String strLJ = abstractC1518490pVcLIZ.LJ();
                        Integer numLIZJ = abstractC1518490pVcLIZ.LIZJ();
                        if (numLIZJ != null) {
                            iIntValue = numLIZJ.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        return new Response(linkedHashMapLIZLLL, strLJ, iIntValue, abstractC1518490pVcLIZ.LIZ());
                    }
                    return null;
                }
                throw new Exception("Cannot access this host");
            }

            @Override // com.bytedance.geckox.net.INetWork
            public final Response doPost(String str, List<Pair<String, String>> list) throws Exception {
                int iIntValue;
                if (str != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            Object obj = pair.first;
                            Intrinsics.checkExpressionValueIsNotNull(obj, "it.first");
                            Object obj2 = pair.second;
                            Intrinsics.checkExpressionValueIsNotNull(obj2, "it.second");
                            linkedHashMap.put(obj, obj2);
                        }
                    }
                    C1561650qdE c1561650qdE = new C1561650qdE(str);
                    c1561650qdE.LIZJ = true;
                    c1561650qdE.LIZLLL = linkedHashMap;
                    AbstractC1518490pVc abstractC1518490pVcLIZIZ = c1561650qdE.LIZIZ();
                    if (abstractC1518490pVcLIZIZ != null) {
                        LinkedHashMap<String, String> linkedHashMapLIZLLL = abstractC1518490pVcLIZIZ.LIZLLL();
                        String strLJ = abstractC1518490pVcLIZIZ.LJ();
                        Integer numLIZJ = abstractC1518490pVcLIZIZ.LIZJ();
                        if (numLIZJ != null) {
                            iIntValue = numLIZJ.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        return new Response(linkedHashMapLIZLLL, strLJ, iIntValue, abstractC1518490pVcLIZIZ.LIZ());
                    }
                    return null;
                }
                throw new Exception("Cannot access this host");
            }

            @Override // com.bytedance.geckox.net.INetWork
            public final Response doPost(String str, String str2) throws Exception {
                byte[] bytes;
                int iIntValue;
                if (str != null) {
                    C1561650qdE c1561650qdE = new C1561650qdE(str);
                    c1561650qdE.LIZJ = true;
                    c1561650qdE.LJFF = "application/json";
                    Response response = null;
                    if (str2 != null) {
                        Charset charsetForName = Charset.forName("UTF-8");
                        Intrinsics.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(charsetName)");
                        bytes = str2.getBytes(charsetForName);
                        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                    } else {
                        bytes = null;
                    }
                    c1561650qdE.LJ = bytes;
                    AbstractC1518490pVc abstractC1518490pVcLIZIZ = c1561650qdE.LIZIZ();
                    if (abstractC1518490pVcLIZIZ != null) {
                        LinkedHashMap<String, String> linkedHashMapLIZLLL = abstractC1518490pVcLIZIZ.LIZLLL();
                        String strLJ = abstractC1518490pVcLIZIZ.LJ();
                        Integer numLIZJ = abstractC1518490pVcLIZIZ.LIZJ();
                        if (numLIZJ != null) {
                            iIntValue = numLIZJ.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        response = new Response(linkedHashMapLIZLLL, strLJ, iIntValue, abstractC1518490pVcLIZIZ.LIZ());
                    }
                    return response;
                }
                throw new Exception("Cannot access this host");
            }

            @Override // com.bytedance.geckox.net.INetWork
            public final void downloadFile(String str, long j, BufferOutputStream bufferOutputStream) throws Throwable {
                if (str == null) {
                    return;
                }
                C1561650qdE c1561650qdE = new C1561650qdE(str);
                c1561650qdE.LIZJ = true;
                RequestMethod method = RequestMethod.DOWNLOAD;
                Intrinsics.checkNotNullParameter(method, "method");
                INetworkDepend iNetworkDepend = C1561650qdE.LJIIIIZZ;
                BufferedInputStream bufferedInputStream = null;
                if (iNetworkDepend != null) {
                    AbstractC1561630qdC abstractC1561630qdCRequestForStream = iNetworkDepend.requestForStream(method, c1561650qdE);
                    try {
                        if (abstractC1561630qdCRequestForStream != null) {
                            try {
                                new Ref.IntRef();
                                byte[] bArr = new byte[4096];
                                InputStream inputStreamLIZIZ = abstractC1561630qdCRequestForStream.LIZIZ();
                                if (inputStreamLIZIZ != null) {
                                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStreamLIZIZ);
                                    while (true) {
                                        try {
                                            int i = inputStreamLIZIZ.read(bArr, 0, 4096);
                                            if (i == -1) {
                                                break;
                                            } else {
                                                bufferOutputStream.write(bArr, 0, i);
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.gec5.GeckoXNetworkImpl", "dowfi", "java/lang/Exception", ProfileManager.VERSION);
                                            new StringBuilder();
                                            throw new RuntimeException(O.C("downloadFile failed, code: ", Integer.valueOf(abstractC1561630qdCRequestForStream.LIZJ()), ", url:", str, ", caused by:", e.getMessage()), e);
                                        } catch (Throwable th) {
                                            th = th;
                                            bufferedInputStream = bufferedInputStream2;
                                            abstractC1561630qdCRequestForStream.LIZ();
                                            if (bufferedInputStream != null) {
                                                bufferedInputStream.close();
                                            }
                                            throw th;
                                        }
                                    }
                                    bufferedInputStream = bufferedInputStream2;
                                }
                                abstractC1561630qdCRequestForStream.LIZ();
                                if (bufferedInputStream != null) {
                                    bufferedInputStream.close();
                                }
                            } catch (Exception e2) {
                                e = e2;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        };
    }

    public GeckoXResourceLoadStrategy() {
        LIZLLL.getClass();
        Lazy lazy = LIZJ;
        KProperty[] kPropertyArr = C823530WCe.LIZ;
        this.LIZ = (GeckoXDepender) lazy.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9  */
    @Override // com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String loadPrefetchConfig(com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend r16) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.android.rifle.resourceloaderx.GeckoXResourceLoadStrategy.loadPrefetchConfig(com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend):java.lang.String");
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy
    public final void updateHighPriority(IResourceLoadDepend iResourceLoadDepend, List<String> list) {
        GeckoXDepender geckoXDepender = this.LIZ;
        if (geckoXDepender != null) {
            TaskConfig taskConfig = new TaskConfig(iResourceLoadDepend.getGeckoAccessKey());
            taskConfig.setUseInteraction(1);
            geckoXDepender.geckoUpdateHighPriority(taskConfig, list);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.bullet.kit.resourceloader.GeckoXDepender");
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy
    public final void checkUpdate(IResourceLoadDepend iResourceLoadDepend, List<String> list, final OnUpdateListener onUpdateListener) {
        GeckoXDepender geckoXDepender = this.LIZ;
        TaskConfig taskConfig = new TaskConfig(iResourceLoadDepend.getGeckoAccessKey());
        taskConfig.setUseInteraction(1);
        geckoXDepender.checkUpdate(taskConfig, list, new com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener() { // from class: X.0q5z
            @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener
            public final void onUpdateFailed(List<String> list2, Throwable th) {
                OnUpdateListener onUpdateListener2 = onUpdateListener;
                if (onUpdateListener2 != null) {
                    onUpdateListener2.onUpdateFailed(list2, th);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener
            public final void onUpdateSuccess(List<String> list2, String str) {
                OnUpdateListener onUpdateListener2 = onUpdateListener;
                if (onUpdateListener2 != null) {
                    onUpdateListener2.onUpdateSuccess(list2, str);
                }
            }
        });
    }
}
