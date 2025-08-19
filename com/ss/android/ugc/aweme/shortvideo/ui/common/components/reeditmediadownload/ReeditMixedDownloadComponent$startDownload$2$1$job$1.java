package com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload;

import X.C1898770zOy;
import X.C428040Gjf;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.vesdk.VEFileUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.File;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditMixedDownloadComponent$startDownload$2$1$job$1", f = "ReeditMixedDownloadComponent.kt", i = {0, 0, 0}, l = {191}, m = "invokeSuspend", n = {"$this$async", UGCMonitor.TYPE_VIDEO, "image"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class ReeditMixedDownloadComponent$startDownload$2$1$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends Integer>>, Object> {
    public final /* synthetic */ ImageUrlStruct $imageUrlStruct;
    public final /* synthetic */ int $index;
    public final /* synthetic */ String $saveDir;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ C428040Gjf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReeditMixedDownloadComponent$startDownload$2$1$job$1(ImageUrlStruct imageUrlStruct, int i, String str, C428040Gjf c428040Gjf, Continuation<? super ReeditMixedDownloadComponent$startDownload$2$1$job$1> continuation) {
        super(2, continuation);
        this.$imageUrlStruct = imageUrlStruct;
        this.$index = i;
        this.$saveDir = str;
        this.this$0 = c428040Gjf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ReeditMixedDownloadComponent$startDownload$2$1$job$1 reeditMixedDownloadComponent$startDownload$2$1$job$1 = new ReeditMixedDownloadComponent$startDownload$2$1$job$1(this.$imageUrlStruct, this.$index, this.$saveDir, this.this$0, continuation);
        reeditMixedDownloadComponent$startDownload$2$1$job$1.L$0 = obj;
        return reeditMixedDownloadComponent$startDownload$2$1$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends Integer>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<String, Integer>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, Integer>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditMixedDownloadComponent$startDownload$2$1$job$1$1", f = "ReeditMixedDownloadComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditMixedDownloadComponent$startDownload$2$1$job$1$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $outPath;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$outPath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$outPath, continuation);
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_deleteOnExit(C1898770zOy.LIZ(this.$outPath, false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Deferred deferredAsync$default;
        Deferred deferredAsync$default2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                deferredAsync$default2 = (Deferred) this.L$2;
                deferredAsync$default = (Deferred) this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            C428040Gjf c428040Gjf = this.this$0;
            ImageUrlStruct imageUrlStruct = this.$imageUrlStruct;
            int i2 = this.$index;
            String str = this.$saveDir;
            KProperty<Object>[] kPropertyArr = C428040Gjf.j;
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ReeditMixedDownloadComponent$startDownload$createVideoDownloadTask$1(imageUrlStruct, c428040Gjf, i2, str, null), 3, null);
            deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ReeditMixedDownloadComponent$startDownload$createImageDownloadTask$1(this.this$0, this.$imageUrlStruct, null, null), 3, null);
            Deferred[] deferredArr = {deferredAsync$default, deferredAsync$default2};
            this.L$0 = coroutineScope;
            this.L$1 = deferredAsync$default;
            this.L$2 = deferredAsync$default2;
            this.label = 1;
            if (AwaitKt.awaitAll(deferredArr, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        File fileLIZ = C1898770zOy.LIZ((String) ((Pair) deferredAsync$default2.getCompleted()).getFirst(), false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(VEFileUtils.getParentFilePath((String) ((Pair) deferredAsync$default2.getCompleted()).getFirst()));
        sb.append(File.separator);
        sb.append(FilesKt__UtilsKt.getNameWithoutExtension(fileLIZ));
        sb.append('_');
        sb.append(System.currentTimeMillis());
        sb.append(".jpg");
        String strRelease = StringBuilderCache.release(sb);
        int iEncodeMotionPhoto = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().encodeMotionPhoto((String) ((Pair) deferredAsync$default2.getCompleted()).getFirst(), (String) ((Pair) deferredAsync$default.getCompleted()).getFirst(), 0L, strRelease);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(strRelease, null), 2, null);
        if (iEncodeMotionPhoto == 0) {
            return TuplesKt.to(strRelease, Boxing.boxInt(1));
        }
        return TuplesKt.to(((Pair) deferredAsync$default.getCompleted()).getFirst(), Boxing.boxInt(2));
    }
}
