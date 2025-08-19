package com.bytedance.ies.android.loki_component.resource;

import X.C12ZD;
import X.C1489360okd;
import X.C1519230pWo;
import X.C1529560pnT;
import X.C1544500qBZ;
import X.C1561110qcM;
import X.C1561180qcT;
import X.C1561200qcV;
import X.C1565490qjQ;
import X.C1574880qyZ;
import X.C5786027h;
import X.InterfaceC1561190qcU;
import X.InterfaceC1574630qyA;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttm.player.MediaPlayer;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.ALambdaS347S0300000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class ResourceLoader implements InterfaceC1574630qyA {
    public static final /* synthetic */ int LIZLLL = 0;
    public final GeckoResCheckUtils LIZ;
    public final Lazy LIZIZ;
    public final C1565490qjQ LIZJ;

    public ResourceLoader(C1565490qjQ c1565490qjQ) {
        Context applicationContext;
        this.LIZJ = c1565490qjQ;
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null) {
            applicationContext = iHostContextDepend.getApplicationContext();
        } else {
            applicationContext = null;
        }
        this.LIZ = new GeckoResCheckUtils(applicationContext, c1565490qjQ != null ? c1565490qjQ.LIZ : null);
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 141));
    }

    public final File LJFF(C1561180qcT c1561180qcT) {
        Object obj;
        File fileLIZIZ = this.LIZ.LIZIZ(c1561180qcT.LIZIZ, c1561180qcT.LIZJ);
        Object obj2 = null;
        if (fileLIZIZ == null || !fileLIZIZ.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(fileLIZIZ);
            try {
                int iAvailable = fileInputStream.available();
                CloseableKt.closeFinally(fileInputStream, null);
                Object obj3 = fileLIZIZ;
                if (iAvailable == 0) {
                    obj3 = null;
                }
                Result.m1866constructorimpl(obj3);
                obj = obj3;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.ie.a.lok24.res2.ResourceLoader", "loadGeckoFile", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                        CloseableKt.closeFinally(fileInputStream, th);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = null;
                }
            }
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.ie.a.lok24.res2.ResourceLoader", "loadGeckoFile", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th4);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        return (File) obj2;
    }

    public static void LJII(String str, Map map) {
        C1519230pWo.LIZ(16, "lynx_resource_loader", str, null, null, map);
    }

    public static C1561200qcV LJIIIZ(File file, Throwable th) {
        return new C1561200qcV(file, null, null, ResourceType.DISK, ResourceFrom.GECKO, th);
    }

    @Override // X.InterfaceC1574630qyA
    public final RequestOperation LIZ(String url, RequestParams params) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        Forest forest = (Forest) this.LIZIZ.getValue();
        if (forest != null) {
            return forest.createSyncRequest(url, params);
        }
        return null;
    }

    public final void LIZLLL(C1561180qcT c1561180qcT, InterfaceC1561190qcU interfaceC1561190qcU) {
        Object objCreateFailure;
        LJII("loadAsync_from_forest", null);
        interfaceC1561190qcU.LJ();
        try {
            LJI(c1561180qcT, new ALambdaS254S0300000_31(this, c1561180qcT, interfaceC1561190qcU, 6), new ALambdaS254S0300000_31(this, c1561180qcT, interfaceC1561190qcU, 7));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.lok24.res2.ResourceLoader", "fromForest", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadAsync_from_forest failed: ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            LJII(StringBuilderCache.release(sb), null);
            interfaceC1561190qcU.LIZ(thM1869exceptionOrNullimpl.getMessage());
            interfaceC1561190qcU.LJFF(new C1561200qcV(null, null, null, ResourceType.DISK, ResourceFrom.UNKNOWN, thM1869exceptionOrNullimpl));
        }
    }

    public final void LJ(C1561180qcT c1561180qcT, Function1<? super C1561200qcV, Unit> function1) {
        int i = c1561180qcT.LJ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    function1.invoke(LJIIIZ(LJFF(c1561180qcT), null));
                    return;
                }
            } else {
                C1489360okd.LIZ(c1561180qcT.LJFF, c1561180qcT.LIZIZ, new ALambdaS347S0300000_31(this, c1561180qcT, function1, 5));
                return;
            }
        }
        if (this.LIZ.LIZ(c1561180qcT.LIZIZ, c1561180qcT.LIZJ)) {
            function1.invoke(LJIIIZ(LJFF(c1561180qcT), null));
            C1489360okd.LIZ(c1561180qcT.LJFF, c1561180qcT.LIZIZ, null);
        } else {
            if (c1561180qcT.LJ == 3) {
                function1.invoke(LJIIIZ(null, new Exception("file not exist, dynamic=CHECK_UPDATE_ASYNC")));
                C1489360okd.LIZ(c1561180qcT.LJFF, c1561180qcT.LIZIZ, null);
                return;
            }
            String str = c1561180qcT.LIZLLL;
            if (str != null && LoaderUtils.INSTANCE.isNotNullOrEmpty(str)) {
                function1.invoke(LJIIIZ(null, new Exception("gecko resource hasn't downloaded")));
            }
            C1489360okd.LIZ(c1561180qcT.LJFF, c1561180qcT.LIZIZ, new ALambdaS347S0300000_31(this, c1561180qcT, function1, 4));
        }
    }

    @Override // X.InterfaceC1574630qyA
    public final void LIZJ(InterfaceC1561190qcU callback, String str) {
        C1561180qcT c1561180qcT;
        int iIntValue;
        String str2;
        int iIntValue2;
        int iIntValue3;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        C1574880qyZ c1574880qyZLIZ;
        String str3;
        Object objCreateFailure;
        int iIntValue4;
        String str4;
        int iIntValue5;
        int iIntValue6;
        boolean z;
        Integer intOrNull4;
        Integer intOrNull5;
        Integer intOrNull6;
        String str5;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "Uri.parse(url)");
        int i = 0;
        String str6 = null;
        if (!Intrinsics.areEqual(uri.getScheme(), "http") && !Intrinsics.areEqual(uri.getScheme(), "https")) {
            if (!uri.isHierarchical()) {
                c1561180qcT = new C1561180qcT(str6, str6, str6, str6, str6, i, i, i, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
            } else {
                C1565490qjQ c1565490qjQ = this.LIZJ;
                if (c1565490qjQ == null || (str5 = c1565490qjQ.LIZ) == null || str5.length() <= 0) {
                    LJII("uri to config: access key is null", null);
                }
                String strLIZIZ = C5786027h.LIZIZ(uri);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uri to config: sUrl = ");
                sb.append(strLIZIZ);
                LJII(StringBuilderCache.release(sb), null);
                String queryParameter = uri.getQueryParameter("channel");
                String queryParameter2 = uri.getQueryParameter("bundle");
                if (queryParameter == null || queryParameter.length() == 0 || queryParameter2 == null || queryParameter2.length() == 0) {
                    Pair pairLIZ = C5786027h.LIZ(strLIZIZ);
                    if (pairLIZ != null) {
                        queryParameter = (String) pairLIZ.getFirst();
                        queryParameter2 = (String) pairLIZ.getSecond();
                    } else {
                        queryParameter = null;
                        queryParameter2 = null;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("uri to config: channel = ");
                sb2.append(queryParameter);
                sb2.append(", bundle = ");
                sb2.append(queryParameter2);
                LJII(StringBuilderCache.release(sb2), null);
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString()");
                String queryParameter3 = uri.getQueryParameter("dynamic");
                if (queryParameter3 != null && (intOrNull6 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter3)) != null) {
                    iIntValue4 = intOrNull6.intValue();
                } else {
                    iIntValue4 = 1;
                }
                C1565490qjQ c1565490qjQ2 = this.LIZJ;
                if (c1565490qjQ2 != null) {
                    str4 = c1565490qjQ2.LIZ;
                } else {
                    str4 = null;
                }
                String queryParameter4 = uri.getQueryParameter("only_forest");
                if (queryParameter4 != null && (intOrNull5 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter4)) != null) {
                    iIntValue5 = intOrNull5.intValue();
                } else {
                    iIntValue5 = 0;
                }
                String queryParameter5 = uri.getQueryParameter("use_ttnet");
                if (queryParameter5 != null && (intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter5)) != null) {
                    iIntValue6 = intOrNull4.intValue();
                } else {
                    iIntValue6 = 0;
                }
                C1565490qjQ c1565490qjQ3 = this.LIZJ;
                if (c1565490qjQ3 != null) {
                    z = c1565490qjQ3.LIZIZ;
                } else {
                    z = false;
                }
                c1561180qcT = new C1561180qcT(string, queryParameter, queryParameter2, strLIZIZ, str4, iIntValue4, iIntValue5, z, iIntValue6);
            }
        } else {
            String string2 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString()");
            String queryParameter6 = uri.getQueryParameter("channel");
            String queryParameter7 = uri.getQueryParameter("bundle");
            String string3 = uri.toString();
            String queryParameter8 = uri.getQueryParameter("dynamic");
            if (queryParameter8 != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter8)) != null) {
                iIntValue = intOrNull3.intValue();
            } else {
                iIntValue = 1;
            }
            C1565490qjQ c1565490qjQ4 = this.LIZJ;
            if (c1565490qjQ4 != null) {
                str2 = c1565490qjQ4.LIZ;
            } else {
                str2 = null;
            }
            String queryParameter9 = uri.getQueryParameter("only_forest");
            if (queryParameter9 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter9)) != null) {
                iIntValue2 = intOrNull2.intValue();
            } else {
                iIntValue2 = 0;
            }
            String queryParameter10 = uri.getQueryParameter("use_ttnet");
            if (queryParameter10 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter10)) != null) {
                iIntValue3 = intOrNull.intValue();
            } else {
                iIntValue3 = 0;
            }
            c1561180qcT = new C1561180qcT(string2, queryParameter6, queryParameter7, string3, str2, iIntValue, iIntValue2, iIntValue3, 256);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("loadAsyncFromSchema uri config: ");
        sb3.append(c1561180qcT);
        LJII(StringBuilderCache.release(sb3), null);
        if (c1561180qcT.LJI > 0 || c1561180qcT.LJIIIIZZ || ((c1574880qyZLIZ = C12ZD.LIZLLL.LIZ()) != null && c1574880qyZLIZ.LJIILIIL())) {
            LIZLLL(c1561180qcT, callback);
            return;
        }
        String str7 = c1561180qcT.LJFF;
        if (str7 != null && str7.length() > 0 && (str3 = c1561180qcT.LIZIZ) != null && str3.length() > 0) {
            callback.onStartGetResultFromGecko();
            LJII("loadAsync_from_gecko", null);
            try {
                LJ(c1561180qcT, new ALambdaS254S0300000_31(this, c1561180qcT, callback, 8));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.lok24.res2.ResourceLoader", "loasinn", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl == null) {
                return;
            }
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            LJII("loadAsync_from_gecko_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", message)));
            callback.onFailGetResultFromGecko(message);
            callback.LJFF(LJIIIZ(LJFF(c1561180qcT), thM1869exceptionOrNullimpl));
            return;
        }
        LIZLLL(c1561180qcT, callback);
    }

    public final void LJI(C1561180qcT c1561180qcT, Function1<? super C1561110qcM, Unit> function1, Function1<? super Throwable, Unit> function12) {
        C1574880qyZ c1574880qyZLIZ;
        C1574880qyZ c1574880qyZLIZ2;
        String url = c1561180qcT.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadWithForest: url = ");
        sb.append(url);
        LJII(StringBuilderCache.release(sb), null);
        if (url == null && ((c1574880qyZLIZ2 = C12ZD.LIZLLL.LIZ()) == null || !c1574880qyZLIZ2.LJIILIIL())) {
            function12.invoke(new Throwable("cdnUrl is null"));
            return;
        }
        RequestParams requestParams = new RequestParams(Scene.LYNX_TEMPLATE);
        requestParams.LIZLLL = true;
        requestParams.setEnableMemoryCache(Boolean.TRUE);
        String str = c1561180qcT.LJFF;
        if (str == null) {
            str = "";
        }
        requestParams.setAccessKey(str);
        requestParams.setChannel(c1561180qcT.LIZIZ);
        requestParams.setBundle(c1561180qcT.LIZJ);
        requestParams.LJFF = c1561180qcT.LJIIIIZZ;
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && iHostContextDepend.isDebuggable() && (c1574880qyZLIZ = C12ZD.LIZLLL.LIZ()) != null && c1574880qyZLIZ.LIZ()) {
            requestParams.setOnlyOnline(true);
            Boolean bool = Boolean.FALSE;
            requestParams.setEnableMemoryCache(bool);
            requestParams.setEnableCDNCache(bool);
        }
        if (c1561180qcT.LJII > 0) {
            LJII("loadWithForest: netWorker = TTNet", null);
            requestParams.LJIILLIIL = NetWorker.TTNet;
        }
        String strLIZ = C1529560pnT.LIZ(url, requestParams);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadWithForest: surl = ");
        sb2.append(strLIZ);
        LJII(StringBuilderCache.release(sb2), null);
        if (url != null) {
            if (strLIZ != null) {
                if (true ^ Intrinsics.areEqual(strLIZ, url)) {
                    requestParams.LIZIZ().put("resource_url", url);
                }
                url = strLIZ;
            }
        } else if (strLIZ != null) {
            url = strLIZ;
        } else if (url == null) {
            url = c1561180qcT.LIZ;
        }
        ALambdaS254S0300000_31 aLambdaS254S0300000_31 = new ALambdaS254S0300000_31(this, function12, function1, 9);
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.LIZIZ.getValue() == null) {
            LJII("[warn]: forest is null", null);
        }
        Forest forest = (Forest) this.LIZIZ.getValue();
        if (forest != null) {
            forest.fetchResourceAsync(url, requestParams, aLambdaS254S0300000_31);
        }
    }

    @Override // X.InterfaceC1574630qyA
    public final File LIZIZ(String str, String str2, String str3) {
        boolean z;
        boolean z2;
        boolean z3;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        File file = null;
        if (z) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
            String scheme = uri.getScheme();
            if ((!Intrinsics.areEqual("http", scheme)) && (!Intrinsics.areEqual("https", scheme))) {
                return null;
            }
            String path = uri.getPath();
            if (path != null) {
                String queryParameter = uri.getQueryParameter("prefix");
                if (queryParameter != null && queryParameter.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('/');
                    sb.append(queryParameter);
                    sb.append('/');
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) path, new String[]{StringBuilderCache.release(sb)}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() < 2) {
                        return null;
                    }
                    String str4 = (String) listSplit$default.get(1);
                    if (str4.length() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        return null;
                    }
                    List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{"/"}, false, 2, 2, (Object) null);
                    if (listSplit$default2.size() < 2 || !this.LIZ.LIZ((String) listSplit$default2.get(0), (String) listSplit$default2.get(1))) {
                        return null;
                    }
                    return this.LIZ.LIZIZ((String) listSplit$default2.get(0), (String) listSplit$default2.get(1));
                }
                LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
                if (loaderUtils.isNotNullOrEmpty(str2) && loaderUtils.isNotNullOrEmpty(str3) && this.LIZ.LIZ(str2, str3)) {
                    return this.LIZ.LIZIZ(str2, str3);
                }
                file = null;
                List listSplit$default3 = StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 2, 2, (Object) null);
                if (listSplit$default3.size() < 2) {
                    return null;
                }
                if (this.LIZ.LIZ((String) listSplit$default3.get(0), (String) listSplit$default3.get(1))) {
                    return this.LIZ.LIZIZ((String) listSplit$default3.get(0), (String) listSplit$default3.get(1));
                }
            }
            return file;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.lok24.res2.ResourceLoader", "geckoFromIntercept", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}
