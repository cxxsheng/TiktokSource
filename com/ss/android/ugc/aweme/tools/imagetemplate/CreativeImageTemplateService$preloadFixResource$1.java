package com.ss.android.ugc.aweme.tools.imagetemplate;

import X.C1G2S;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.nleimage.jni.ResourceType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.imagetemplate.davinci.DavinciAPI;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResourceManager;
import com.ss.ugc.android.davinciresource.jni.DAVBatchResourceFetchCallback;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import com.ss.ugc.android.davinciresource.jni.LokiResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import com.ss.ugc.android.davinciresource.jni.MediaResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.VecPtrDAVResource;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.CreativeImageTemplateService$preloadFixResource$1", f = "CreativeImageTemplateService.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class CreativeImageTemplateService$preloadFixResource$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public CreativeImageTemplateService$preloadFixResource$1(Continuation<? super CreativeImageTemplateService$preloadFixResource$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreativeImageTemplateService$preloadFixResource$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            DavinciAPI.LIZ.LJFF();
            C1G2S.LIZ.LIZ();
            final ResourceManager resourceManager = new ResourceManager();
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            if (cancellableContinuationImpl.isActive()) {
                try {
                    VecPtrDAVResource vecPtrDAVResource = new VecPtrDAVResource();
                    final ArrayList arrayList = new ArrayList();
                    final ArrayList arrayList2 = new ArrayList();
                    final ArrayList arrayList3 = new ArrayList();
                    for (String str : resourceManager.LIZLLL) {
                        DAVResource dAVResource = new DAVResource(new MediaResourceProtocol(NLEImageSwigJNI.FixedResourceIds_GetMuseId(str)).toResourceId());
                        vecPtrDAVResource.add(dAVResource);
                        arrayList3.add(dAVResource.getResourceId());
                        arrayList.add(ResourceType.kResourceTypeLoki);
                        arrayList2.add(str);
                    }
                    for (Pair<String, String> pair : ResourceManager.LJ) {
                        DAVResource dAVResource2 = new DAVResource(new LokiResourceProtocol(pair.getSecond()).toResourceId());
                        vecPtrDAVResource.add(dAVResource2);
                        arrayList3.add(dAVResource2.getResourceId());
                        arrayList.add(ResourceType.kResourceTypeFont);
                        arrayList2.add(pair.getSecond());
                    }
                    if (!vecPtrDAVResource.isEmpty()) {
                        final AtomicInteger atomicInteger = new AtomicInteger(vecPtrDAVResource.size());
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        DAVBatchResourceFetchCallback dAVBatchResourceFetchCallback = new DAVBatchResourceFetchCallback() { // from class: X.0UBZ
                            @Override // com.ss.ugc.android.davinciresource.jni.DAVBatchResourceFetchCallback
                            public final void onSuccess(DAVResource dAVResource3) {
                                String resourceId;
                                String resourceId2;
                                String resourceFile;
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                C544310LGg c544310LGg = C544310LGg.LIZJ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[downloadResources:onSuccess] total cost:");
                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                sb.append(", resource:");
                                if (dAVResource3 != null) {
                                    resourceId = dAVResource3.getResourceId();
                                } else {
                                    resourceId = null;
                                }
                                sb.append(resourceId);
                                c544310LGg.LIZ(StringBuilderCache.release(sb));
                                ArrayList<String> arrayList4 = arrayList3;
                                String str2 = "";
                                if (dAVResource3 == null || (resourceId2 = dAVResource3.getResourceId()) == null) {
                                    resourceId2 = "";
                                }
                                int iIndexOf = arrayList4.indexOf(resourceId2);
                                if (iIndexOf >= 0 && iIndexOf < arrayList3.size()) {
                                    ConcurrentHashMap<String, String> concurrentHashMapLIZLLL = resourceManager.LIZLLL();
                                    String str3 = arrayList2.get(iIndexOf);
                                    if (dAVResource3 != null && (resourceFile = dAVResource3.getResourceFile()) != null) {
                                        str2 = resourceFile;
                                    }
                                    concurrentHashMapLIZLLL.put(str3, str2);
                                    if (arrayList.get(iIndexOf) == ResourceType.kResourceTypeFont && dAVResource3 != null) {
                                        ResourceManager resourceManager2 = resourceManager;
                                        String resourceFile2 = dAVResource3.getResourceFile();
                                        resourceManager2.getClass();
                                        String strLIZJ = ResourceManager.LIZJ(resourceFile2);
                                        if (!TextUtils.isEmpty(strLIZJ)) {
                                            ConcurrentHashMap<String, String> concurrentHashMapLIZLLL2 = resourceManager.LIZLLL();
                                            String str4 = arrayList2.get(iIndexOf);
                                            String resourceFile3 = dAVResource3.getResourceFile();
                                            Intrinsics.checkNotNull(strLIZJ);
                                            concurrentHashMapLIZLLL2.put(str4, new File(resourceFile3, strLIZJ).getAbsolutePath());
                                        }
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("[downloadResource:findFontPath] find font path cost:");
                                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                                        c544310LGg.LIZ(StringBuilderCache.release(sb2));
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
                            public final void onError(DAVResource dAVResource3, int i2) {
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
                        Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                        Result.m1866constructorimpl(boolBoxBoolean);
                        cancellableContinuationImpl.resumeWith(boolBoxBoolean);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.ut.res36", "prefix2res2", "java/lang/Exception", ProfileManager.VERSION);
                    if (cancellableContinuationImpl.isActive()) {
                        Boolean boolBoxBoolean2 = Boxing.boxBoolean(false);
                        Result.m1866constructorimpl(boolBoxBoolean2);
                        cancellableContinuationImpl.resumeWith(boolBoxBoolean2);
                    }
                }
            }
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
