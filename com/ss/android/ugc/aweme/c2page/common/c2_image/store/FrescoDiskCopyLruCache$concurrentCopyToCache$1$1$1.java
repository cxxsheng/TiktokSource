package com.ss.android.ugc.aweme.c2page.common.c2_image.store;

import X.C1294300jg1;
import X.C2226908hE;
import X.C501050Je8;
import X.C534790KrS;
import X.C534820KrV;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.memory.PooledByteBufferInputStream;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.c2page.common.c2_image.store.C2LocalImgInfo;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.File;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.common.c2_image.store.FrescoDiskCopyLruCache$concurrentCopyToCache$1$1$1", f = "FrescoDiskCopyLruCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FrescoDiskCopyLruCache$concurrentCopyToCache$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C2LocalImgInfo>, Object> {
    public final /* synthetic */ C1294300jg1 $diskCache;
    public final /* synthetic */ C501050Je8 $model;
    public int label;
    public final /* synthetic */ C534820KrV this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrescoDiskCopyLruCache$concurrentCopyToCache$1$1$1(C534820KrV c534820KrV, C1294300jg1 c1294300jg1, C501050Je8 c501050Je8, Continuation<? super FrescoDiskCopyLruCache$concurrentCopyToCache$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = c534820KrV;
        this.$diskCache = c1294300jg1;
        this.$model = c501050Je8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FrescoDiskCopyLruCache$concurrentCopyToCache$1$1$1(this.this$0, this.$diskCache, this.$model, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C2LocalImgInfo> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v0, types: [T, com.ss.android.ugc.aweme.c2page.common.c2_image.store.C2LocalImgInfo] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        final String str2;
        boolean z;
        C2226908hE c2226908hE;
        List<String> list;
        Object next;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final C534820KrV c534820KrV = this.this$0;
            final C1294300jg1 c1294300jg1 = this.$diskCache;
            Intrinsics.checkNotNull(c1294300jg1);
            C501050Je8 c501050Je8 = this.$model;
            c534820KrV.getClass();
            if (c501050Je8 != null && (c2226908hE = c501050Je8.LIZIZ) != null && (list = c2226908hE.LIZIZ) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        Intrinsics.checkNotNull((String) next);
                        if (!StringsKt__StringsJVMKt.startsWith$default(r6, "file://", false, 2, null)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                str = (String) next;
            } else {
                str = null;
                if (c501050Je8 == null) {
                    str2 = null;
                }
                z = true;
                if (z && str != null && str.length() != 0) {
                    Uri uri = Uri.parse(str);
                    if (StringExtKt.isNotNullOrEmpty(C534790KrS.LIZLLL(str2, c534820KrV.LIZ))) {
                        return new C2LocalImgInfo(1, 0L, Double.valueOf(0.0d), 0, null);
                    }
                    if (FrescoHelper.isDownloaded(uri)) {
                        String imageFilePath = FrescoHelper.getImageFilePath(str);
                        Intrinsics.checkNotNull(imageFilePath);
                        if (imageFilePath.length() == 0) {
                            C2LocalImgInfo c2LocalImgInfo = new C2LocalImgInfo(-1, 0L, Double.valueOf(0.0d), 0, null);
                            c2LocalImgInfo.setError("sourceFilePath is empty");
                            return c2LocalImgInfo;
                        }
                        return c534820KrV.LIZ(c1294300jg1, new FileInputStream(new File(imageFilePath)), str2);
                    }
                    if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                        final CountDownLatch countDownLatch = new CountDownLatch(1);
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = new C2LocalImgInfo(-1, 0L, Double.valueOf(0.0d), 0, null);
                        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        objectRef2.element = "";
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ImagePipelineFactory.getInstance().getImagePipeline().fetchEncodedImage(ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build(), null).subscribe(new DataSubscriber<CloseableReference<PooledByteBuffer>>() { // from class: X.0L1y
                            @Override // com.facebook.datasource.DataSubscriber
                            public final void onProgressUpdate(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                            }

                            @Override // com.facebook.datasource.DataSubscriber
                            public final void onCancellation(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                                objectRef2.element = "download onCancellation";
                                countDownLatch.countDown();
                            }

                            @Override // com.facebook.datasource.DataSubscriber
                            public final void onFailure(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                                objectRef2.element = "download onFailure";
                                dataSource.close();
                                countDownLatch.countDown();
                            }

                            /* JADX WARN: Type inference failed for: r0v17, types: [T, com.ss.android.ugc.aweme.c2page.common.c2_image.store.C2LocalImgInfo] */
                            /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
                            @Override // com.facebook.datasource.DataSubscriber
                            public final void onNewResult(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                                try {
                                    try {
                                        if (dataSource.isFinished()) {
                                            CloseableReference<PooledByteBuffer> result = dataSource.getResult();
                                            if (result != null) {
                                                Ref.ObjectRef<C2LocalImgInfo> objectRef3 = objectRef;
                                                C534820KrV c534820KrV2 = c534820KrV;
                                                C1294300jg1 c1294300jg12 = c1294300jg1;
                                                String str3 = str2;
                                                Throwable th = null;
                                                try {
                                                    PooledByteBufferInputStream pooledByteBufferInputStream = new PooledByteBufferInputStream(result.get());
                                                    try {
                                                        objectRef3.element = c534820KrV2.LIZ(c1294300jg12, pooledByteBufferInputStream, str3);
                                                        CloseableKt.closeFinally(pooledByteBufferInputStream, null);
                                                        CloseableKt.closeFinally(result, null);
                                                    } finally {
                                                        th = th;
                                                    }
                                                } catch (Throwable th2) {
                                                    try {
                                                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.c2p.com.c2_image.sto.FrescoDiskCopyLruCache$downLoadToLruDisk$1", "onNewResult", "java/lang/Throwable", ProfileManager.VERSION);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                    }
                                                    try {
                                                        throw th2;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        th = th2;
                                                        CloseableKt.closeFinally(result, th);
                                                        throw th;
                                                    }
                                                }
                                            }
                                        } else {
                                            objectRef2.element = "download isFinished is false";
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.com.c2_image.sto.FrescoDiskCopyLruCache$downLoadToLruDisk$1", "onNewResult", "java/lang/Exception", ProfileManager.VERSION);
                                        Ref.ObjectRef<String> objectRef4 = objectRef2;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("download onNewResult error: ");
                                        sb.append(e.getMessage());
                                        objectRef4.element = StringBuilderCache.release(sb);
                                    }
                                } finally {
                                    dataSource.close();
                                    countDownLatch.countDown();
                                }
                            }
                        }, CallerThreadExecutor.getInstance());
                        try {
                            if (countDownLatch.getCount() > 0 && !countDownLatch.await(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS)) {
                                objectRef2.element = "download time out";
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2p.com.c2_image.sto.FrescoDiskCopyLruCache", "downLoadToLruDisk", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("latch countDown error: ");
                            sb.append(th.getMessage());
                            objectRef2.element = StringBuilderCache.release(sb);
                        }
                        C2LocalImgInfo c2LocalImgInfo2 = (C2LocalImgInfo) objectRef.element;
                        c2LocalImgInfo2.setFromNet(1);
                        c2LocalImgInfo2.setCost(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        c2LocalImgInfo2.setError((String) objectRef2.element);
                        return c2LocalImgInfo2;
                    }
                    return new C2LocalImgInfo(-1, 0L, Double.valueOf(0.0d), 0, "network is not available");
                }
                return new C2LocalImgInfo(-1, 0L, Double.valueOf(0.0d), 0, "key is null");
            }
            str2 = c501050Je8.LIZ;
            if (str2 != null && str2.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
            }
            return new C2LocalImgInfo(-1, 0L, Double.valueOf(0.0d), 0, "key is null");
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
