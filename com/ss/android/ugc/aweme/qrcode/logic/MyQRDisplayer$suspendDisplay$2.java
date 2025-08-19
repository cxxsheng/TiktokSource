package com.ss.android.ugc.aweme.qrcode.logic;

import X.C2227308hI;
import X.C395590FWg;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.qrcode.experiments.QRCodeUpdateFlashOptSetting;
import com.ss.android.ugc.aweme.qrcode.experiments.QrCodeConfigExperiments;
import com.ss.android.ugc.aweme.qrcode.logic.MyQRDisplayer;
import com.ss.android.ugc.aweme.qrcode.logic.MyQRImageFileCache;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.logic.MyQRDisplayer$suspendDisplay$2", f = "MyQRDisplayer.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MyQRDisplayer$suspendDisplay$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $cacheScene;
    public final /* synthetic */ ImageView $iv;
    public final /* synthetic */ UrlModel $urlModel;
    public int label;
    public final /* synthetic */ MyQRDisplayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyQRDisplayer$suspendDisplay$2(MyQRDisplayer myQRDisplayer, UrlModel urlModel, String str, ImageView imageView, Continuation<? super MyQRDisplayer$suspendDisplay$2> continuation) {
        super(2, continuation);
        this.this$0 = myQRDisplayer;
        this.$urlModel = urlModel;
        this.$cacheScene = str;
        this.$iv = imageView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MyQRDisplayer$suspendDisplay$2(this.this$0, this.$urlModel, this.$cacheScene, this.$iv, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.logic.MyQRDisplayer$suspendDisplay$2$1", f = "MyQRDisplayer.kt", i = {}, l = {72, 74}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.qrcode.logic.MyQRDisplayer$suspendDisplay$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ MyQRImageFileCache $fileCacheImpl;
        public final /* synthetic */ boolean $hasCache;
        public final /* synthetic */ ImageView $iv;
        public final /* synthetic */ UrlModel $urlModel;
        public int label;
        public final /* synthetic */ MyQRDisplayer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MyQRDisplayer myQRDisplayer, ImageView imageView, UrlModel urlModel, boolean z, MyQRImageFileCache myQRImageFileCache, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = myQRDisplayer;
            this.$iv = imageView;
            this.$urlModel = urlModel;
            this.$hasCache = z;
            this.$fileCacheImpl = myQRImageFileCache;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$iv, this.$urlModel, this.$hasCache, this.$fileCacheImpl, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                if (((Boolean) QRCodeUpdateFlashOptSetting.LIZ.getValue()).booleanValue()) {
                    final MyQRDisplayer myQRDisplayer = this.this$0;
                    final ImageView imageView = this.$iv;
                    final UrlModel urlModel = this.$urlModel;
                    final boolean z = this.$hasCache;
                    final MyQRImageFileCache myQRImageFileCache = this.$fileCacheImpl;
                    this.label = 1;
                    myQRDisplayer.getClass();
                    final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                    final String uri = urlModel.getUri();
                    Lighten.load(C2227308hI.LIZ(urlModel)).loadBitmap(new ImageLoadListener() { // from class: X.0FWi
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCanceled() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(myQRDisplayer.LIZLLL);
                            sb.append(", url loadBitmap onCanceled");
                            RelationLog.i("qr_log", StringBuilderCache.release(sb));
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onProgress(float f) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(myQRDisplayer.LIZLLL);
                            sb.append(", url loadBitmap onProgress");
                            RelationLog.i("qr_log", StringBuilderCache.release(sb));
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            MyQRImageFileCache myQRImageFileCache2;
                            C1275970jCS.LIZ(bitmap);
                            ImageView imageView2 = imageView;
                            if (imageView2 != null) {
                                imageView2.setImageBitmap(bitmap);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(myQRDisplayer.LIZLLL);
                            sb.append(", url loadBitmap success, remember uri, ");
                            sb.append(uri);
                            RelationLog.i("qr_log", StringBuilderCache.release(sb));
                            MyQRDisplayer myQRDisplayer2 = myQRDisplayer;
                            String str = uri;
                            if (str == null) {
                                str = "";
                            }
                            myQRDisplayer2.LIZJ = str;
                            C087U c087uLIZ = C087V.LIZ(myQRDisplayer2.LIZ);
                            if (c087uLIZ != null) {
                                c087uLIZ.Yk1();
                            }
                            if (!z) {
                                myQRDisplayer.getClass();
                                MyQRDisplayer.LIZIZ(1, null);
                            }
                            if (myQRDisplayer.LIZIZ && (myQRImageFileCache2 = myQRImageFileCache) != null) {
                                myQRImageFileCache2.LIZJ(urlModel);
                            }
                            Continuation<Unit> continuation = safeContinuation;
                            Unit unit = Unit.INSTANCE;
                            Result.m1866constructorimpl(unit);
                            continuation.resumeWith(unit);
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            Exception runtimeException;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(myQRDisplayer.LIZLLL);
                            sb.append(", url loadBitmap onFailed");
                            RelationLog.i("qr_log", StringBuilderCache.release(sb));
                            boolean z2 = false;
                            if (!z) {
                                MyQRDisplayer myQRDisplayer2 = myQRDisplayer;
                                String message = null;
                                if (!(th instanceof Exception) || (runtimeException = (Exception) th) == null) {
                                    if (th != null) {
                                        message = th.getMessage();
                                    }
                                    runtimeException = new RuntimeException(message);
                                }
                                myQRDisplayer2.getClass();
                                MyQRDisplayer.LIZIZ(0, runtimeException);
                            }
                            MyQRImageFileCache myQRImageFileCache2 = myQRImageFileCache;
                            if (myQRImageFileCache2 != null) {
                                final File fileLIZ = myQRImageFileCache2.LIZ();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(myQRDisplayer.LIZLLL);
                                sb2.append(" url loadBitmap failed, try use file cache, exist=");
                                if (fileLIZ != null) {
                                    z2 = true;
                                }
                                sb2.append(z2);
                                RelationLog.i("qr_log", StringBuilderCache.release(sb2));
                                if (fileLIZ != null) {
                                    final ImageView imageView2 = imageView;
                                    FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0BeH
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(fileLIZ);
                                            lightenImageRequestBuilderLoad.intoImageView(imageView2);
                                            lightenImageRequestBuilderLoad.display();
                                        }
                                    });
                                }
                            }
                            Continuation<Unit> continuation = safeContinuation;
                            Unit unit = Unit.INSTANCE;
                            Result.m1866constructorimpl(unit);
                            continuation.resumeWith(unit);
                        }
                    });
                    Object orThrow = safeContinuation.getOrThrow();
                    if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (orThrow != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        orThrow = Unit.INSTANCE;
                    }
                    if (orThrow == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    final MyQRDisplayer myQRDisplayer2 = this.this$0;
                    final ImageView imageView2 = this.$iv;
                    final UrlModel urlModel2 = this.$urlModel;
                    final boolean z2 = this.$hasCache;
                    final MyQRImageFileCache myQRImageFileCache2 = this.$fileCacheImpl;
                    this.label = 2;
                    myQRDisplayer2.getClass();
                    final SafeContinuation safeContinuation2 = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                    final String uri2 = urlModel2.getUri();
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel2));
                    if (imageView2 instanceof SmartImageView) {
                        lightenImageRequestBuilderLoad.LJIILLIIL = 0;
                        lightenImageRequestBuilderLoad.into((ISmartImageView) imageView2);
                    } else {
                        lightenImageRequestBuilderLoad.intoImageView(imageView2);
                    }
                    lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0FWj
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onRelease(Uri uri3) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(myQRDisplayer2.LIZLLL);
                            sb.append(", url display onRelease");
                            RelationLog.i("qr_log", StringBuilderCache.release(sb));
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onIntermediateImageFailed(Uri uri3, Throwable th) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(myQRDisplayer2.LIZLLL);
                            sb.append(", url display onIntermediateImageFailed");
                            RelationLog.i("qr_log", StringBuilderCache.release(sb));
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onIntermediateImageSet(Uri uri3, ImageInfo imageInfo) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(myQRDisplayer2.LIZLLL);
                            sb.append(", url display onIntermediateImageSet");
                            RelationLog.i("qr_log", StringBuilderCache.release(sb));
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onStart(Uri uri3, View view) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(myQRDisplayer2.LIZLLL);
                            sb.append(", url display onStart, uri=");
                            sb.append(uri2);
                            RelationLog.i("qr_log", StringBuilderCache.release(sb));
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri3, View view, Throwable th) {
                            Exception runtimeException;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(myQRDisplayer2.LIZLLL);
                            sb.append(", url display onFailed");
                            RelationLog.i("qr_log", StringBuilderCache.release(sb));
                            boolean z3 = false;
                            if (!z2) {
                                MyQRDisplayer myQRDisplayer3 = myQRDisplayer2;
                                String message = null;
                                if (!(th instanceof Exception) || (runtimeException = (Exception) th) == null) {
                                    if (th != null) {
                                        message = th.getMessage();
                                    }
                                    runtimeException = new RuntimeException(message);
                                }
                                myQRDisplayer3.getClass();
                                MyQRDisplayer.LIZIZ(0, runtimeException);
                            }
                            MyQRImageFileCache myQRImageFileCache3 = myQRImageFileCache2;
                            if (myQRImageFileCache3 != null) {
                                final File fileLIZ = myQRImageFileCache3.LIZ();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(myQRDisplayer2.LIZLLL);
                                sb2.append(" url display failed, try use file cache, exist=");
                                if (fileLIZ != null) {
                                    z3 = true;
                                }
                                sb2.append(z3);
                                RelationLog.i("qr_log", StringBuilderCache.release(sb2));
                                if (fileLIZ != null) {
                                    final ImageView imageView3 = imageView2;
                                    FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0BeG
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(fileLIZ);
                                            lightenImageRequestBuilderLoad2.intoImageView(imageView3);
                                            lightenImageRequestBuilderLoad2.display();
                                        }
                                    });
                                }
                            }
                            Continuation<Unit> continuation = safeContinuation2;
                            Unit unit = Unit.INSTANCE;
                            Result.m1866constructorimpl(unit);
                            continuation.resumeWith(unit);
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri3, View view, ImageInfo imageInfo, Animatable animatable) {
                            MyQRImageFileCache myQRImageFileCache3;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(myQRDisplayer2.LIZLLL);
                            sb.append(", url display success, remember uri, ");
                            sb.append(uri2);
                            RelationLog.i("qr_log", StringBuilderCache.release(sb));
                            MyQRDisplayer myQRDisplayer3 = myQRDisplayer2;
                            String str = uri2;
                            if (str == null) {
                                str = "";
                            }
                            myQRDisplayer3.LIZJ = str;
                            C087U c087uLIZ = C087V.LIZ(myQRDisplayer3.LIZ);
                            if (c087uLIZ != null) {
                                c087uLIZ.Yk1();
                            }
                            if (!z2) {
                                myQRDisplayer2.getClass();
                                MyQRDisplayer.LIZIZ(1, null);
                            }
                            if (myQRDisplayer2.LIZIZ && (myQRImageFileCache3 = myQRImageFileCache2) != null) {
                                myQRImageFileCache3.LIZJ(urlModel2);
                            }
                            Continuation<Unit> continuation = safeContinuation2;
                            Unit unit = Unit.INSTANCE;
                            Result.m1866constructorimpl(unit);
                            continuation.resumeWith(unit);
                        }
                    });
                    Object orThrow2 = safeContinuation2.getOrThrow();
                    if (orThrow2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (orThrow2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        orThrow2 = Unit.INSTANCE;
                    }
                    if (orThrow2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        MyQRImageFileCache myQRImageFileCache;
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
            if (Lighten.LIZ() != null) {
                List<String> urlList = this.$urlModel.getUrlList();
                if (urlList != null) {
                    if ((urlList instanceof Collection) && urlList.isEmpty()) {
                        z = false;
                    } else {
                        Iterator<T> it = urlList.iterator();
                        while (it.hasNext()) {
                            if (C395590FWg.LIZ((String) it.next())) {
                                z = true;
                                break;
                            }
                        }
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (this.$cacheScene.length() > 0 && QrCodeConfigExperiments.LIZ().LJIIIIZZ()) {
                    myQRImageFileCache = new MyQRImageFileCache(this.this$0.LIZLLL, this.$cacheScene);
                } else {
                    myQRImageFileCache = null;
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$iv, this.$urlModel, z, myQRImageFileCache, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.this$0.LIZLLL);
                sb.append(", skip save because lighten not init");
                RelationLog.i("qr_log", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
