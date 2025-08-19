package com.ss.android.ugc.aweme.aicreation.lora;

import X.C373410Edk;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.AICreationCreateProcessOptDownloadEffectCoverConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$clearCachedImages$1", f = "AICreationLoraPreDownloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AICreationLoraPreDownloader$clearCachedImages$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ File $folder;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationLoraPreDownloader$clearCachedImages$1(File file, Continuation<? super AICreationLoraPreDownloader$clearCachedImages$1> continuation) {
        super(2, continuation);
        this.$folder = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationLoraPreDownloader$clearCachedImages$1(this.$folder, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        int size;
        Lazy lazy;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                File[] fileArrListFiles = this.$folder.listFiles();
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                arrayList = new ArrayList();
                for (File file : fileArrListFiles) {
                    if (file.isFile()) {
                        arrayList.add(file);
                    }
                }
                size = arrayList.size();
                lazy = AICreationCreateProcessOptDownloadEffectCoverConfig.LIZIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aic.lor.AICreationLoraPreDownloader$clearCachedImages$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (size <= ((C373410Edk) lazy.getValue()).LIZ()) {
                return Unit.INSTANCE;
            }
            Iterator it = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.02QQ
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((File) t2).lastModified()), Long.valueOf(((File) t3).lastModified()));
                }
            }), arrayList.size() - ((C373410Edk) lazy.getValue()).LIZ()).iterator();
            while (it.hasNext()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete((File) it.next());
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
