package com.ss.android.ugc.gamora.editor.effectsticker.utils;

import X.C0UBY;
import X.C1766520vxf;
import X.C1G2S;
import X.C772280UBb;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEImageTemplateEffectUtil;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.nleimage.jni.ResourceType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.editor.effectsticker.davinci.DavinciAPI;
import com.ss.ugc.android.davinciresource.jni.DAVBatchResourceFetchCallback;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import com.ss.ugc.android.davinciresource.jni.LokiResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import com.ss.ugc.android.davinciresource.jni.MediaResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.VecPtrDAVResource;
import java.io.File;
import java.util.ArrayList;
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

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.effectsticker.utils.CreativeEffectImageTemplateService$preloadFixResource$1", f = "CreativeEffectImageTemplateService.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class CreativeEffectImageTemplateService$preloadFixResource$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public CreativeEffectImageTemplateService$preloadFixResource$1(Continuation<? super CreativeEffectImageTemplateService$preloadFixResource$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreativeEffectImageTemplateService$preloadFixResource$1(continuation);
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
            DavinciAPI.LIZ.LIZLLL();
            C1G2S.LIZ.LIZ();
            C1766520vxf.LIZ.LIZ();
            final C0UBY c0uby = new C0UBY();
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            if (cancellableContinuationImpl.isActive()) {
                try {
                    VecPtrDAVResource vecPtrDAVResource = new VecPtrDAVResource();
                    final ArrayList arrayList = new ArrayList();
                    final ArrayList arrayList2 = new ArrayList();
                    final ArrayList arrayList3 = new ArrayList();
                    for (String str : c0uby.LIZ) {
                        DAVResource dAVResource = new DAVResource(new MediaResourceProtocol(NLEImageSwigJNI.FixedResourceIds_GetMuseId(str)).toResourceId());
                        vecPtrDAVResource.add(dAVResource);
                        arrayList3.add(dAVResource.getResourceId());
                        arrayList.add(ResourceType.kResourceTypeLoki);
                        arrayList2.add(str);
                    }
                    for (Pair<String, String> pair : C0UBY.LIZIZ) {
                        DAVResource dAVResource2 = new DAVResource(new LokiResourceProtocol(pair.getSecond()).toResourceId());
                        vecPtrDAVResource.add(dAVResource2);
                        arrayList3.add(dAVResource2.getResourceId());
                        arrayList.add(ResourceType.kResourceTypeFont);
                        arrayList2.add(pair.getSecond());
                    }
                    if (!vecPtrDAVResource.isEmpty()) {
                        final AtomicInteger atomicInteger = new AtomicInteger(vecPtrDAVResource.size());
                        System.currentTimeMillis();
                        DAVBatchResourceFetchCallback dAVBatchResourceFetchCallback = new DAVBatchResourceFetchCallback() { // from class: X.0UBa
                            @Override // com.ss.ugc.android.davinciresource.jni.DAVBatchResourceFetchCallback
                            public final void onSuccess(DAVResource dAVResource3) {
                                String resourceId;
                                String resourceFile;
                                System.currentTimeMillis();
                                ArrayList<String> arrayList4 = arrayList3;
                                String str2 = "";
                                if (dAVResource3 == null || (resourceId = dAVResource3.getResourceId()) == null) {
                                    resourceId = "";
                                }
                                int iIndexOf = arrayList4.indexOf(resourceId);
                                if (iIndexOf >= 0 && iIndexOf < arrayList3.size()) {
                                    C772280UBb c772280UBb = C772280UBb.LIZLLL;
                                    String str3 = arrayList2.get(iIndexOf);
                                    Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                                    if (dAVResource3 != null && (resourceFile = dAVResource3.getResourceFile()) != null) {
                                        str2 = resourceFile;
                                    }
                                    c772280UBb.getClass();
                                    c772280UBb.LIZJ.put(str3, str2);
                                    if (arrayList.get(iIndexOf) == ResourceType.kResourceTypeFont && dAVResource3 != null) {
                                        C0UBY c0uby2 = c0uby;
                                        String resourceFile2 = dAVResource3.getResourceFile();
                                        c0uby2.getClass();
                                        String strLIZIZ = C0UBY.LIZIZ(resourceFile2);
                                        if (!TextUtils.isEmpty(strLIZIZ)) {
                                            String str4 = arrayList2.get(iIndexOf);
                                            Intrinsics.checkNotNullExpressionValue(str4, "get(...)");
                                            String resourceFile3 = dAVResource3.getResourceFile();
                                            Intrinsics.checkNotNull(strLIZIZ);
                                            String absolutePath = new File(resourceFile3, strLIZIZ).getAbsolutePath();
                                            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                            c772280UBb.LIZJ.put(str4, absolutePath);
                                        }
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
                        DavinciAPI.LIZ.LIZIZ(vecPtrDAVResource, mapStringString, dAVBatchResourceFetchCallback);
                    } else if (cancellableContinuationImpl.isActive()) {
                        Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                        Result.m1866constructorimpl(boolBoxBoolean);
                        cancellableContinuationImpl.resumeWith(boolBoxBoolean);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.ut.res36", "prefix2res2", "java/lang/Exception", ProfileManager.VERSION);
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
        NLEImageTemplateEffectUtil.LIZ(C772280UBb.LIZLLL);
        return Unit.INSTANCE;
    }
}
