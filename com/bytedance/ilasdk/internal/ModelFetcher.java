package com.bytedance.ilasdk.internal;

import O.O;
import X.C1775490wC8;
import android.net.Uri;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.LogSeverity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.DownloadableModelSupportResourceFinder;
import com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener;
import com.ss.android.ugc.effectmanager.model.LocalModelInfo;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes30.dex */
public final class ModelFetcher {
    public static Function1<? super Map<String, ? extends LocalModelInfo>, Unit> LIZ;

    public static Map LIZJ(String[] strArr) {
        Object objCreateFailure;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(strArr.length), 16));
        int length = strArr.length;
        int i = 0;
        String path = "";
        while (i < length) {
            String str = strArr[i];
            i++;
            try {
                path = Uri.parse(DownloadableModelSupportResourceFinder.findResourceUri(null, str)).getPath();
                if (path == null) {
                    path = "";
                }
                Result.m1866constructorimpl(path);
                objCreateFailure = path;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ila.in.ModelFetcher", "generateLocalModelInfoCache", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1872isFailureimpl(objCreateFailure);
            linkedHashMap.put(str, path);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), LocalModelInfo.fromFile((String) entry.getValue()));
        }
        Function1<? super Map<String, ? extends LocalModelInfo>, Unit> function1 = LIZ;
        if (function1 != null) {
            function1.invoke(linkedHashMap2);
        }
        return linkedHashMap2;
    }

    public static Pair LIZLLL(String[] strArr) {
        boolean z;
        Object objCreateFailure;
        String path;
        Uri uri;
        C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
        if (c1775490wC8 != null) {
            int iSwigValue = LogSeverity.kLogError.swigValue();
            String string = Arrays.toString(strArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
            c1775490wC8.print(iSwigValue, "ILA-[Fetcher]", Intrinsics.stringPlus("requireModelNames = ", string));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (strArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        int length = strArr.length;
        int i = 0;
        while (i < length) {
            String str = strArr[i];
            i++;
            try {
                String path2 = Uri.parse(DownloadableModelSupportResourceFinder.findResourceUri(null, str)).getPath();
                LocalModelInfo localModelInfoFromFile = LocalModelInfo.fromFile(path2);
                if (path2 != null && localModelInfoFromFile.getMD5() != null) {
                    linkedHashMap.put(str, localModelInfoFromFile);
                } else {
                    z2 = false;
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ila.in.ModelFetcher", "generateRequiredLocalModelInfoCache", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                z2 = false;
            }
            C1775490wC8 c1775490wC82 = ILASDKImpl.LJIIJJI;
            if (c1775490wC82 != null) {
                int iSwigValue2 = LogSeverity.kLogError.swigValue();
                new StringBuilder();
                LocalModelInfo localModelInfo = (LocalModelInfo) linkedHashMap.get(str);
                if (localModelInfo == null || (uri = localModelInfo.getUri()) == null || (path = uri.getPath()) == null) {
                    path = "";
                }
                c1775490wC82.print(iSwigValue2, "ILA-[Fetcher]", O.C(str, " path = ", path));
            }
        }
        return TuplesKt.to(linkedHashMap, Boolean.valueOf(z2));
    }

    public static void LIZ(String[] modelNames, Function0 function0, Function1 function1) {
        Intrinsics.checkNotNullParameter(modelNames, "modelNames");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ModelFetcher$fetchModels$1(modelNames, SystemClock.elapsedRealtime(), function0, function1, null), 2, null);
    }

    public static void LIZIZ(final Function1 function1, final Function1 function12, final String[] strArr) {
        if (DownloadableModelSupport.isInitialized()) {
            DownloadableModelSupport.getInstance().fetchResourcesWithModelNames(0, strArr, new FetchResourcesListener() { // from class: X.0wCA
                @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                public final void onSuccess() {
                    ILASDKImpl.LIZIZ.getClass();
                    C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
                    if (c1775490wC8 != null) {
                        int iSwigValue = LogSeverity.kLogInfo.swigValue();
                        String string = Arrays.toString(strArr);
                        Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
                        c1775490wC8.print(iSwigValue, "ILA-[Fetcher]", Intrinsics.stringPlus("fetch model onSuccess, model list = ", string));
                    }
                    function1.invoke(Boolean.FALSE);
                }

                @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                public final void onFailed(Exception exc) {
                    String message;
                    ILASDKImpl.LIZIZ.getClass();
                    C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
                    if (c1775490wC8 != null) {
                        int iSwigValue = LogSeverity.kLogError.swigValue();
                        if (exc == null) {
                            message = null;
                        } else {
                            message = exc.getMessage();
                        }
                        c1775490wC8.print(iSwigValue, "ILA-[Fetcher]", Intrinsics.stringPlus("fetch model onFailed: ", message));
                    }
                    function12.invoke(exc);
                }
            });
        } else {
            function12.invoke(new IllegalAccessException("DownloadableModelSupport not inited!"));
        }
    }
}
