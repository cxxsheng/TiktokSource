package com.ss.android.ugc.aweme.aigc.node;

import X.C0GFD;
import X.C0GHA;
import X.C0R93;
import X.C2268221DjV;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.node.InpaintingDownloadResourceTask$run$1", f = "InpaintingDownloadResourceTask.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {"result", "fileNames"}, s = {"L$4", "L$5"})
/* loaded from: classes2.dex */
public final class InpaintingDownloadResourceTask$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $downloadUrls;
    public final /* synthetic */ C0R93 $nodeCallback;
    public final /* synthetic */ String $targetDir;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public final /* synthetic */ InpaintingDownloadResourceTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InpaintingDownloadResourceTask$run$1(List<String> list, InpaintingDownloadResourceTask inpaintingDownloadResourceTask, String str, C0R93 c0r93, Continuation<? super InpaintingDownloadResourceTask$run$1> continuation) {
        super(2, continuation);
        this.$downloadUrls = list;
        this.this$0 = inpaintingDownloadResourceTask;
        this.$targetDir = str;
        this.$nodeCallback = c0r93;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InpaintingDownloadResourceTask$run$1(this.$downloadUrls, this.this$0, this.$targetDir, this.$nodeCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        List<String> list;
        InpaintingDownloadResourceTask inpaintingDownloadResourceTask;
        String str;
        C0R93 c0r93;
        ArrayList arrayList;
        Collection collection;
        Object objLJIIJJI = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    Collection collection2 = (List) this.L$5;
                    arrayList = (ArrayList) this.L$4;
                    c0r93 = (C0R93) this.L$3;
                    str = (String) this.L$2;
                    inpaintingDownloadResourceTask = (InpaintingDownloadResourceTask) this.L$1;
                    list = (List) this.L$0;
                    ResultKt.throwOnFailure(objLJIIJJI);
                    collection = collection2;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objLJIIJJI);
                list = this.$downloadUrls;
                inpaintingDownloadResourceTask = this.this$0;
                str = this.$targetDir;
                c0r93 = this.$nodeCallback;
                arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (String str2 : list) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download_");
                    sb.append(Md5Utils.hexDigest(str2));
                    arrayList2.add(StringBuilderCache.release(sb));
                }
                C0GHA c0ghaLIZIZ = C2268221DjV.LIZ().LJJJI().LIZIZ();
                C0GFD c0gfdInvoke = inpaintingDownloadResourceTask.a.LIZ.invoke();
                AFLambdaS305S0000000_9.get$arr$(122);
                AFLambdaS362S0000000_9.get$arr$(58);
                this.L$0 = list;
                this.L$1 = inpaintingDownloadResourceTask;
                this.L$2 = str;
                this.L$3 = c0r93;
                this.L$4 = arrayList;
                this.L$5 = arrayList2;
                this.label = 1;
                objLJIIJJI = c0ghaLIZIZ.LJIIJJI(c0gfdInvoke, list, arrayList2, str, this);
                collection = arrayList2;
                if (objLJIIJJI == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Iterator it = ((List) objLJIIJJI).iterator();
            while (it.hasNext()) {
                ((Boolean) it.next()).booleanValue();
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
            int i2 = 0;
            for (Object obj2 : collection) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str3 = list.get(i2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(File.separator);
                sb2.append((String) obj2);
                arrayList3.add(new Pair(str3, StringBuilderCache.release(sb2)));
                i2 = i3;
            }
            arrayList.addAll(arrayList3);
            inpaintingDownloadResourceTask.b.LIZ.invoke(arrayList);
            c0r93.LIZIZ(null, false);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aig.nod.InpaintingDownloadResourceTask$run$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C0R93 c0r932 = this.$nodeCallback;
        InpaintingDownloadResourceTask inpaintingDownloadResourceTask2 = this.this$0;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            c0r932.LIZJ(-10004, new Throwable(inpaintingDownloadResourceTask2.c + " Failed, download exception: " + thM1869exceptionOrNullimpl.getMessage()));
        }
        return Unit.INSTANCE;
    }
}
