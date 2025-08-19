package com.ss.android.ugc.aweme.im.utils;

import X.C0IF4;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import java.io.File;
import java.io.FileInputStream;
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
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.utils.SimpleLottieDelegateKt$loadLottieResource$2", f = "SimpleLottieDelegate.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SimpleLottieDelegateKt$loadLottieResource$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ String $baseFolderPath;
    public final /* synthetic */ String $imageRelativePath;
    public final /* synthetic */ String $jsonRelativePath;
    public final /* synthetic */ LottieAnimationView $this_loadLottieResource;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleLottieDelegateKt$loadLottieResource$2(String str, String str2, String str3, LottieAnimationView lottieAnimationView, Continuation<? super SimpleLottieDelegateKt$loadLottieResource$2> continuation) {
        super(2, continuation);
        this.$baseFolderPath = str;
        this.$jsonRelativePath = str2;
        this.$imageRelativePath = str3;
        this.$this_loadLottieResource = lottieAnimationView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SimpleLottieDelegateKt$loadLottieResource$2(this.$baseFolderPath, this.$jsonRelativePath, this.$imageRelativePath, this.$this_loadLottieResource, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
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
            final String str = this.$baseFolderPath;
            String str2 = this.$jsonRelativePath;
            String str3 = this.$imageRelativePath;
            final LottieAnimationView lottieAnimationView = this.$this_loadLottieResource;
            this.L$0 = str;
            this.L$1 = str2;
            this.L$2 = str3;
            this.L$3 = lottieAnimationView;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            String str4 = File.separator;
            sb.append(str4);
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(str4);
            sb2.append(str3);
            File file = new File(StringBuilderCache.release(sb2));
            File file2 = new File(strRelease);
            if (file.exists() && file2.exists()) {
                LottieTask<LottieComposition> lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(new FileInputStream(strRelease), C0IF4.LIZJ(file2));
                lottieTaskFromJsonInputStream.addListener(new LottieListener() { // from class: X.0MlU
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj2) {
                        LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                        final String str5 = str;
                        lottieAnimationView2.setImageAssetDelegate(new ImageAssetDelegate(str5) { // from class: X.0zXT
                            public final String a;

                            {
                                Intrinsics.checkNotNullParameter(str5, "lottieFolderPath");
                                this.a = str5;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:44:0x00bd  */
                            @Override // com.airbnb.lottie.ImageAssetDelegate
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final android.graphics.Bitmap fetchBitmap(com.airbnb.lottie.LottieImageAsset r9) {
                                /*
                                    r8 = this;
                                    r3 = 0
                                    if (r9 != 0) goto L4
                                    return r3
                                L4:
                                    android.graphics.BitmapFactory$Options r4 = new android.graphics.BitmapFactory$Options
                                    r4.<init>()
                                    r6 = 1
                                    r4.inScaled = r6
                                    r0 = 160(0xa0, float:2.24E-43)
                                    r4.inDensity = r0
                                    X.1HgY r0 = X.C2368421Hgj.LIZJ
                                    boolean r0 = r0.LIZ
                                    if (r0 == 0) goto L1d
                                    boolean r0 = r9.canDownSampleBitmap
                                    if (r0 == 0) goto L1d
                                    r0 = 2
                                    r4.inSampleSize = r0
                                L1d:
                                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L45
                                    java.lang.String r0 = r8.a     // Catch: java.lang.Exception -> L45
                                    r2.append(r0)     // Catch: java.lang.Exception -> L45
                                    java.lang.String r1 = java.io.File.separator     // Catch: java.lang.Exception -> L45
                                    r2.append(r1)     // Catch: java.lang.Exception -> L45
                                    java.lang.String r0 = r9.getDirName()     // Catch: java.lang.Exception -> L45
                                    r2.append(r0)     // Catch: java.lang.Exception -> L45
                                    r2.append(r1)     // Catch: java.lang.Exception -> L45
                                    java.lang.String r0 = r9.getFileName()     // Catch: java.lang.Exception -> L45
                                    r2.append(r0)     // Catch: java.lang.Exception -> L45
                                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Exception -> L45
                                    android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0, r4)     // Catch: java.lang.Exception -> L45
                                    goto L57
                                L45:
                                    r5 = move-exception
                                    java.lang.String r4 = "c.s.a.u.aw.i.ut.sim64"
                                    java.lang.String r2 = "fetbit"
                                    java.lang.String r1 = "java/lang/Exception"
                                    java.lang.String r0 = "1"
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)
                                    r1 = 14
                                    r0 = 0
                                    X.C559630LqQ.LJI(r5, r0, r0, r1)
                                L57:
                                    X.1HgY r1 = X.C2368421Hgj.LIZJ
                                    boolean r0 = r1.LIZ
                                    if (r0 == 0) goto Ld8
                                    int r4 = r9.getWidth()
                                    int r5 = r9.getHeight()
                                    if (r3 == 0) goto Ld8
                                    if (r4 <= 0) goto Ld8
                                    if (r5 <= 0) goto Ld8
                                    boolean r0 = r1.LJFF
                                    java.lang.String r7 = "createScaledBitmap(...)"
                                    if (r0 == 0) goto Lc0
                                    boolean r0 = X.C2367691HfY.LIZIZ()
                                    if (r0 == 0) goto Lbd
                                    int r2 = r9.getWidth()
                                    int r1 = r9.getHeight()
                                    r0 = 32
                                    if (r2 < r0) goto Lbd
                                    if (r1 < r0) goto Lbd
                                    int r2 = r4 / 2
                                    int r1 = r5 / 2
                                L89:
                                    int r0 = r3.getWidth()
                                    if (r0 > r2) goto Lb2
                                    int r0 = r3.getHeight()
                                    if (r0 > r1) goto Lb2
                                    r1 = r3
                                L96:
                                    int r0 = r1.getWidth()
                                    if (r0 < r4) goto La2
                                    int r0 = r1.getHeight()
                                    if (r0 >= r5) goto La4
                                La2:
                                    r9.bitmapHasBeenOptMemory = r6
                                La4:
                                    boolean r0 = X.C2368421Hgj.LIZ
                                    if (r0 == 0) goto Lb1
                                    int r0 = r3.getWidth()
                                    if (r0 != r4) goto Lb1
                                    r3.getHeight()
                                Lb1:
                                    return r1
                                Lb2:
                                    android.graphics.Bitmap r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r3, r2, r1, r6)
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r7)
                                    r3.recycle()
                                    goto L96
                                Lbd:
                                    r2 = r4
                                    r1 = r5
                                    goto L89
                                Lc0:
                                    int r0 = r3.getWidth()
                                    if (r0 != r4) goto Lcd
                                    int r0 = r3.getHeight()
                                    if (r0 != r5) goto Lcd
                                    return r3
                                Lcd:
                                    android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r3, r4, r5, r6)
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)
                                    r3.recycle()
                                    return r0
                                Ld8:
                                    return r3
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1904040zXT.fetchBitmap(com.airbnb.lottie.LottieImageAsset):android.graphics.Bitmap");
                            }
                        });
                        lottieAnimationView.setComposition((LottieComposition) obj2);
                        IMGrowthAsyncExtKt.LJ(cancellableContinuationImpl, Boolean.TRUE);
                    }
                });
                lottieTaskFromJsonInputStream.addFailureListener(new LottieListener() { // from class: X.0MlV
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj2) {
                        IMGrowthAsyncExtKt.LJ(cancellableContinuationImpl, Boolean.FALSE);
                    }
                });
            } else {
                IMGrowthAsyncExtKt.LJ(cancellableContinuationImpl, Boxing.boxBoolean(false));
            }
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
