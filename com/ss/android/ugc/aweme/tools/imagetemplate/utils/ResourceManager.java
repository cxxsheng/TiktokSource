package com.ss.android.ugc.aweme.tools.imagetemplate.utils;

import X.C772290UBc;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.nleimage.jni.Resource;
import com.bytedance.ies.nleimage.jni.ResourceHandler;
import com.bytedance.ies.nleimage.jni.ResourceVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.imagetemplate.davinci.DavinciAPI;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.NLEImageCloudResType;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResourceManager;
import com.ss.ugc.android.davinciresource.jni.ArtistResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.DAVBatchResourceFetchCallback;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import com.ss.ugc.android.davinciresource.jni.LokiResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import com.ss.ugc.android.davinciresource.jni.MediaResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.VecPtrDAVResource;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes11.dex */
public final class ResourceManager extends ResourceHandler {
    public static final List<Pair<String, String>> LJ = CollectionsKt__CollectionsKt.emptyList();
    public String LIZIZ;
    public String LIZ = "video_edit_page";
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(704));
    public final List<String> LIZLLL = CollectionsKt__CollectionsKt.emptyList();

    public final ConcurrentHashMap<String, String> LIZLLL() {
        return (ConcurrentHashMap) this.LIZJ.getValue();
    }

    public static String LIZJ(String str) {
        String[] list;
        if (str == null || (list = new File(str).list(new FilenameFilter() { // from class: X.0UBl
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                Intrinsics.checkNotNull(str2);
                if (StringsKt__StringsJVMKt.endsWith(str2, ".ttf", true) || StringsKt__StringsJVMKt.endsWith$default(str2, ".otf", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(str2, ".ttc", false, 2, null)) {
                    return true;
                }
                return false;
            }
        })) == null || list.length == 0) {
            return null;
        }
        return (String) ArraysKt___ArraysKt.first(list);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b8 A[PHI: r0
      0x00b8: PHI (r0v12 java.lang.String) = (r0v8 java.lang.String), (r0v23 java.lang.String) binds: [B:24:0x00b5, B:8:0x0048] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // com.bytedance.ies.nleimage.jni.ResourceHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String GetResource(com.bytedance.ies.nleimage.jni.Resource r7) {
        /*
            r6 = this;
            java.lang.String r0 = "resource"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r1 = r7.LIZJ()
            java.lang.String r0 = "getResource_id(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = r7.LIZIZ()
            java.lang.String r5 = "getEffect_id(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            com.bytedance.ies.nleimage.jni.ResourceType r0 = r7.LIZLLL()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int[] r1 = X.C772290UBc.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            java.lang.String r4 = ""
            switch(r0) {
                case 1: goto L85;
                case 2: goto L8d;
                case 3: goto L8d;
                case 4: goto L2b;
                case 5: goto L2b;
                case 6: goto La7;
                case 7: goto La7;
                case 8: goto L2c;
                default: goto L2b;
            }
        L2b:
            return r4
        L2c:
            java.util.concurrent.ConcurrentHashMap r1 = r6.LIZLLL()
            java.lang.String r0 = r7.LIZIZ()
            boolean r0 = r1.containsKey(r0)
            if (r0 == 0) goto L4b
            java.util.concurrent.ConcurrentHashMap r1 = r6.LIZLLL()
            java.lang.String r0 = r7.LIZIZ()
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto Lb8
            return r4
        L4b:
            java.lang.String r3 = r6.LIZIZ
            java.lang.String r2 = r7.LIZIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)
            if (r3 == 0) goto L2b
            java.io.File r1 = new java.io.File
            r1.<init>(r3)
            X.0UBi r0 = new X.0UBi
            r0.<init>()
            java.lang.String[] r2 = r1.list(r0)
            if (r2 == 0) goto L2b
            int r0 = r2.length
            if (r0 == 0) goto L2b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = java.io.File.separator
            r1.append(r0)
            java.lang.Object r0 = kotlin.collections.ArraysKt.first(r2)
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r0 == 0) goto L2b
            return r0
        L85:
            java.lang.String r4 = r7.LIZJ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            return r4
        L8d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r6.LIZIZ
            r1.append(r0)
            r0 = 47
            r1.append(r0)
            java.lang.String r0 = r7.LIZJ()
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r4
        La7:
            java.util.concurrent.ConcurrentHashMap r1 = r6.LIZLLL()
            java.lang.String r0 = r7.LIZIZ()
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto Lb8
            return r4
        Lb8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResourceManager.GetResource(com.bytedance.ies.nleimage.jni.Resource):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0094 A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:13:0x0035, B:14:0x004d, B:16:0x0055, B:35:0x00d3, B:30:0x007e, B:31:0x0094, B:33:0x00a3, B:34:0x00bd, B:19:0x0062, B:36:0x0104, B:38:0x010c, B:39:0x0137), top: B:43:0x0035 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.bytedance.ies.nleimage.jni.ResourceVector r22, kotlin.coroutines.Continuation<? super java.lang.Boolean> r23) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResourceManager.LIZIZ(com.bytedance.ies.nleimage.jni.ResourceVector, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object LIZ(ResourceVector resourceVector, final List<? extends NLEImageCloudResType> list, Continuation<? super Boolean> continuation) {
        boolean z;
        DAVResource dAVResource;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (cancellableContinuationImpl.isActive()) {
            if (resourceVector.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                Result.m1866constructorimpl(boolBoxBoolean);
                cancellableContinuationImpl.resumeWith(boolBoxBoolean);
            } else {
                ArrayList arrayList = (ArrayList) list;
                if (resourceVector.size() != arrayList.size()) {
                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(false);
                    Result.m1866constructorimpl(boolBoxBoolean2);
                    cancellableContinuationImpl.resumeWith(boolBoxBoolean2);
                } else {
                    try {
                        VecPtrDAVResource vecPtrDAVResource = new VecPtrDAVResource();
                        final ArrayList arrayList2 = new ArrayList();
                        final ArrayList arrayList3 = new ArrayList();
                        Iterator<Resource> it = resourceVector.iterator();
                        int i = 0;
                        while (it.hasNext()) {
                            Resource next = it.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Resource resource = next;
                            int i3 = C772290UBc.LIZIZ[((NLEImageCloudResType) arrayList.get(i)).ordinal()];
                            if (i3 != 1 && i3 != 2) {
                                if (i3 != 3) {
                                    if (i3 == 4) {
                                        dAVResource = new DAVResource(new MediaResourceProtocol(NLEImageSwigJNI.FixedResourceIds_GetMuseId(resource.LIZJ())).toResourceId());
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    dAVResource = new DAVResource(new ArtistResourceProtocol(resource.LIZIZ()).toResourceId());
                                }
                            } else {
                                dAVResource = new DAVResource(new LokiResourceProtocol(resource.LIZIZ()).toResourceId());
                            }
                            vecPtrDAVResource.add(dAVResource);
                            arrayList3.add(dAVResource.getResourceId());
                            arrayList2.add(resource.LIZIZ());
                            i = i2;
                        }
                        if (!vecPtrDAVResource.isEmpty()) {
                            final AtomicInteger atomicInteger = new AtomicInteger(vecPtrDAVResource.size());
                            final long jCurrentTimeMillis = System.currentTimeMillis();
                            DAVBatchResourceFetchCallback dAVBatchResourceFetchCallback = new DAVBatchResourceFetchCallback() { // from class: X.0UBX
                                @Override // com.ss.ugc.android.davinciresource.jni.DAVBatchResourceFetchCallback
                                public final void onSuccess(DAVResource dAVResource2) {
                                    String resourceId;
                                    String resourceId2;
                                    String resourceFile;
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    C544310LGg c544310LGg = C544310LGg.LIZJ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("[downloadResources:onSuccess] total cost:");
                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                    sb.append(" resource:");
                                    String resourceId3 = null;
                                    if (dAVResource2 != null) {
                                        resourceId = dAVResource2.getResourceId();
                                    } else {
                                        resourceId = null;
                                    }
                                    sb.append(resourceId);
                                    c544310LGg.LIZ(StringBuilderCache.release(sb));
                                    ArrayList<String> arrayList4 = arrayList3;
                                    String str = "";
                                    if (dAVResource2 == null || (resourceId2 = dAVResource2.getResourceId()) == null) {
                                        resourceId2 = "";
                                    }
                                    int iIndexOf = arrayList4.indexOf(resourceId2);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("index = ");
                                    sb2.append(iIndexOf);
                                    sb2.append(", resourceId = ");
                                    if (dAVResource2 != null) {
                                        resourceId3 = dAVResource2.getResourceId();
                                    }
                                    sb2.append(resourceId3);
                                    StringBuilderCache.release(sb2);
                                    if (iIndexOf >= 0 && iIndexOf < arrayList3.size()) {
                                        ConcurrentHashMap<String, String> concurrentHashMapLIZLLL = this.LIZLLL();
                                        String str2 = arrayList2.get(iIndexOf);
                                        if (dAVResource2 != null && (resourceFile = dAVResource2.getResourceFile()) != null) {
                                            str = resourceFile;
                                        }
                                        concurrentHashMapLIZLLL.put(str2, str);
                                        if (list.get(iIndexOf) == NLEImageCloudResType.NLEImageCloudResFont && dAVResource2 != null) {
                                            ResourceManager resourceManager = this;
                                            String resourceFile2 = dAVResource2.getResourceFile();
                                            resourceManager.getClass();
                                            String strLIZJ = ResourceManager.LIZJ(resourceFile2);
                                            if (!TextUtils.isEmpty(strLIZJ)) {
                                                ConcurrentHashMap<String, String> concurrentHashMapLIZLLL2 = this.LIZLLL();
                                                String str3 = arrayList2.get(iIndexOf);
                                                String resourceFile3 = dAVResource2.getResourceFile();
                                                Intrinsics.checkNotNull(strLIZJ);
                                                concurrentHashMapLIZLLL2.put(str3, new File(resourceFile3, strLIZJ).getAbsolutePath());
                                            }
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("[downloadResource:findFontPath] find font path cost:");
                                            sb3.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                                            c544310LGg.LIZ(StringBuilderCache.release(sb3));
                                        }
                                    }
                                    if (atomicInteger.decrementAndGet() == 0 && cancellableContinuationImpl.isActive()) {
                                        CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                                        Boolean bool = Boolean.TRUE;
                                        Result.m1866constructorimpl(bool);
                                        cancellableContinuation.resumeWith(bool);
                                    }
                                }

                                @Override // com.ss.ugc.android.davinciresource.jni.DAVBatchResourceFetchCallback
                                public final void onError(DAVResource dAVResource2, int i4) {
                                    if (atomicInteger.decrementAndGet() == 0 && cancellableContinuationImpl.isActive()) {
                                        CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                                        Boolean bool = Boolean.TRUE;
                                        Result.m1866constructorimpl(bool);
                                        cancellableContinuation.resumeWith(bool);
                                    }
                                }
                            };
                            MapStringString mapStringString = new MapStringString();
                            mapStringString.put((Object) "cache_valid_time", (Object) "604800000");
                            DavinciAPI.LIZ.LIZJ(vecPtrDAVResource, mapStringString, dAVBatchResourceFetchCallback);
                        } else if (cancellableContinuationImpl.isActive()) {
                            Boolean boolBoxBoolean3 = Boxing.boxBoolean(true);
                            Result.m1866constructorimpl(boolBoxBoolean3);
                            cancellableContinuationImpl.resumeWith(boolBoxBoolean3);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.ut.res36", "dowbatres8", "java/lang/Exception", ProfileManager.VERSION);
                        if (cancellableContinuationImpl.isActive()) {
                            Boolean boolBoxBoolean4 = Boxing.boxBoolean(false);
                            Result.m1866constructorimpl(boolBoxBoolean4);
                            cancellableContinuationImpl.resumeWith(boolBoxBoolean4);
                        }
                    }
                }
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
