package com.ss.android.ugc.gamora.editor.effectsticker.davinci;

import X.C2395391Ij8;
import com.ss.android.ugc.gamora.editor.effectsticker.davinci.DavinciDownloader;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.ResDirManager;
import com.ss.ugc.android.ckresource.database.DBManagerFactory;
import com.ss.ugc.android.davinciresource.DavinciResource;
import com.ss.ugc.android.davinciresource.DavinciResourceLibraryLoader;
import com.ss.ugc.android.davinciresource.jni.DAVBatchResourceFetchCallback;
import com.ss.ugc.android.davinciresource.jni.DAVLogLevel;
import com.ss.ugc.android.davinciresource.jni.DAVLoggerListener;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback;
import com.ss.ugc.android.davinciresource.jni.DAVUnZipFunc;
import com.ss.ugc.android.davinciresource.jni.IDAVHTTPClientDelegateWrapper;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import com.ss.ugc.android.davinciresource.jni.VecPtrDAVResource;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class DavinciAPI {
    public static final DavinciAPI LIZ = new DavinciAPI();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static boolean LJI;

    static {
        DavinciResourceLibraryLoader.INSTANCE.loadLibrary();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(665));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(288));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(664));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(564));
        LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS351S0000000_53.get$arr$(373));
    }

    public final void LIZLLL() {
        if (LJI) {
            return;
        }
        DavinciResource davinciResource = DavinciResource.INSTANCE;
        davinciResource.setHttpClient((IDAVHTTPClientDelegateWrapper) LIZIZ.getValue());
        davinciResource.setUnZipper((DAVUnZipFunc) LIZJ.getValue());
        davinciResource.setDbManagerFactory((DBManagerFactory) LIZLLL.getValue());
        davinciResource.setLogLevel(DAVLogLevel.LEVEL_DEBUG);
        davinciResource.setLogger((DAVLoggerListener) LJ.getValue());
        davinciResource.setExecutor(new DavinciDownloadExecutor());
        LJI = true;
    }

    public final boolean LIZ(DAVResource resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        return ((DavinciDownloader) LJFF.getValue()).LIZ(resource);
    }

    public final void LIZJ(String mediaId, DAVResourceFetchCallback callback) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((DavinciDownloader) LJFF.getValue()).LIZIZ(C2395391Ij8.LIZ(mediaId, DavinciDownloader.DAVType.MEDIA), new MapStringString(), callback);
    }

    public final void LIZIZ(VecPtrDAVResource resourceList, MapStringString extraParams, final DAVBatchResourceFetchCallback callback) {
        Intrinsics.checkNotNullParameter(resourceList, "resourceList");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final DavinciDownloader davinciDownloader = (DavinciDownloader) LJFF.getValue();
        davinciDownloader.getClass();
        ResDirManager.LJFF();
        final AtomicInteger atomicInteger = new AtomicInteger(resourceList.size());
        DAVBatchResourceFetchCallback dAVBatchResourceFetchCallback = new DAVBatchResourceFetchCallback() { // from class: X.1IjA
            @Override // com.ss.ugc.android.davinciresource.jni.DAVBatchResourceFetchCallback
            public final void onSuccess(DAVResource dAVResource) {
                callback.onSuccess(dAVResource);
                if (atomicInteger.decrementAndGet() == 0) {
                    davinciDownloader.LIZLLL.remove(this);
                }
            }

            @Override // com.ss.ugc.android.davinciresource.jni.DAVBatchResourceFetchCallback
            public final void onError(DAVResource dAVResource, int i) {
                callback.onError(dAVResource, i);
                if (atomicInteger.decrementAndGet() == 0) {
                    davinciDownloader.LIZLLL.remove(this);
                }
            }
        };
        davinciDownloader.LIZLLL.add(dAVBatchResourceFetchCallback);
        davinciDownloader.LIZ.fetchBatchResource(resourceList, extraParams, dAVBatchResourceFetchCallback);
    }
}
