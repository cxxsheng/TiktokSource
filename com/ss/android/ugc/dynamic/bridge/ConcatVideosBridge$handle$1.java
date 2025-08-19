package com.ss.android.ugc.dynamic.bridge;

import X.C2268221DjV;
import X.C505260Jkv;
import X.InterfaceC528300Kgz;
import X.InterfaceC528330Kh2;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.dynamic.bridge.ConcatVideosBridge$handle$1", f = "ConcatVideosBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ConcatVideosBridge$handle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CompletionBlock<InterfaceC528330Kh2> $callback;
    public final /* synthetic */ InterfaceC528300Kgz $params;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConcatVideosBridge$handle$1(InterfaceC528300Kgz interfaceC528300Kgz, CompletionBlock<InterfaceC528330Kh2> completionBlock, Continuation<? super ConcatVideosBridge$handle$1> continuation) {
        super(2, continuation);
        this.$params = interfaceC528300Kgz;
        this.$callback = completionBlock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConcatVideosBridge$handle$1(this.$params, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("compile_");
            sb.append(new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()));
            sb.append(".mp4");
            String strRelease = StringBuilderCache.release(sb);
            String strLJ = C2268221DjV.LIZ().LIZ().getFileProvider().LJ("dynamic_video_cache");
            FileUtils.ensureDirExists(new File(strLJ));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strLJ);
            sb2.append('/');
            sb2.append(strRelease);
            String strRelease2 = StringBuilderCache.release(sb2);
            List<String> videoList = this.$params.getVideoList();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(videoList, 10));
            Iterator<T> it = videoList.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt__StringsKt.removePrefix((String) it.next(), (CharSequence) "file:///"));
            }
            int iConcatVideo = VEUtils.concatVideo((String[]) arrayList.toArray(new String[0]), strRelease2);
            if (iConcatVideo == 0) {
                CompletionBlock<InterfaceC528330Kh2> completionBlock = this.$callback;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC528330Kh2.class);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("file:///");
                sb3.append(strRelease2);
                ((InterfaceC528330Kh2) xBaseModelCreateXModel).setVideoID(StringBuilderCache.release(sb3));
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                C505260Jkv.LIZ(0, "aweme_dynamic_strucutual_record_video_cancat", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error", null)));
            } else {
                CompletionBlock<InterfaceC528330Kh2> completionBlock2 = this.$callback;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("concat failed, result=");
                sb4.append(iConcatVideo);
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, StringBuilderCache.release(sb4), null, 4, null);
                C505260Jkv.LIZ(iConcatVideo, "aweme_dynamic_strucutual_record_video_cancat", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error", null)));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
