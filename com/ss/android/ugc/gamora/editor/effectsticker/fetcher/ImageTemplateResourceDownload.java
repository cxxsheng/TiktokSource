package com.ss.android.ugc.gamora.editor.effectsticker.fetcher;

import X.AbstractC772000U9z;
import X.C0S5E;
import X.C0UBY;
import X.C2395391Ij8;
import X.C771990U9y;
import X.InterfaceC378960Emh;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import com.ss.android.ugc.gamora.editor.effectsticker.davinci.DavinciAPI;
import com.ss.android.ugc.gamora.editor.effectsticker.davinci.DavinciDownloader;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.Triple;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS2S1210100_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes11.dex */
public final class ImageTemplateResourceDownload implements CoroutineScope {
    public static final /* synthetic */ int d = 0;
    public final /* synthetic */ CoroutineScope a = CoroutineScopeKt.plus(CoroutineScopeKt.MainScope(), Dispatchers.getMain().getImmediate());
    public final ConcurrentHashMap<String, Job> b = new ConcurrentHashMap<>();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(906));

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a.getCoroutineContext();
    }

    public ImageTemplateResourceDownload() {
        DavinciAPI.LIZ.LIZLLL();
    }

    public final void LIZ(TemplateItem templateItem, InterfaceC378960Emh<AbstractC772000U9z> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (templateItem == null) {
            C0S5E.LIZJ.LJ("image template not exist");
            callback.onComplete(new C771990U9y(-1000, "模版不存在"));
            return;
        }
        String strValueOf = String.valueOf(templateItem.LIZJ());
        if (this.b.containsKey(strValueOf)) {
            Job job = this.b.get(strValueOf);
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.b.remove(strValueOf);
        }
        this.b.put(strValueOf, BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImageTemplateResourceDownload$download$applyJob$2(callback, this, strValueOf, templateItem, null), 2, null));
    }

    public final Object LIZIZ(String mediaId, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (cancellableContinuationImpl.isActive()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C0S5E c0s5e = C0S5E.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[loadTemplateResource:downloadTemplate] start ======> start download template = ");
            sb.append(mediaId);
            c0s5e.LIZ(StringBuilderCache.release(sb));
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                ((C0UBY) this.c.getValue()).getClass();
                Intrinsics.checkNotNullParameter(mediaId, "mediaId");
                DavinciAPI davinciAPI = DavinciAPI.LIZ;
                boolean zLIZ = davinciAPI.LIZ(C2395391Ij8.LIZ(mediaId, DavinciDownloader.DAVType.MEDIA));
                C0UBY c0uby = (C0UBY) this.c.getValue();
                final ALambdaS2S1210100_18 aLambdaS2S1210100_18 = new ALambdaS2S1210100_18(mediaId, (String) jCurrentTimeMillis, (long) zLIZ, (boolean) objectRef, (Ref.ObjectRef<Triple<String, String, Boolean>>) cancellableContinuationImpl, (CancellableContinuation<? super Triple<String, String, Boolean>>) 0);
                c0uby.getClass();
                davinciAPI.LIZJ(mediaId, new DAVResourceFetchCallback() { // from class: X.0UA4
                    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
                    public final void onProgress(int i) {
                    }

                    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
                    public final void onError(int i) {
                        aLambdaS2S1210100_18.invoke(null);
                    }

                    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
                    public final void onSuccess(DAVResource dAVResource) {
                        aLambdaS2S1210100_18.invoke(dAVResource);
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.fet.ima41", "dowtem", "java/lang/Exception", ProfileManager.VERSION);
                C0S5E c0s5e2 = C0S5E.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[loadTemplateResource:downloadTemplate] failed ======> ");
                sb2.append(e.getMessage());
                c0s5e2.LJ(StringBuilderCache.release(sb2));
                if (cancellableContinuationImpl.isActive()) {
                    Object obj = objectRef.element;
                    Result.m1866constructorimpl(obj);
                    cancellableContinuationImpl.resumeWith(obj);
                }
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.lang.String r18, java.lang.String r19, kotlin.jvm.functions.Function2 r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.effectsticker.fetcher.ImageTemplateResourceDownload.LIZJ(java.lang.String, java.lang.String, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
