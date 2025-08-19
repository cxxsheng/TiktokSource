package com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle;

import X.C1725460utR;
import X.C1725470utS;
import X.C1900090zR6;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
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
import kotlin.text.Regex;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleImageAssertDelegateKt$loadTickleLottieResource$2", f = "TickleImageAssertDelegate.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class TickleImageAssertDelegateKt$loadTickleLottieResource$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Boolean, ? extends Throwable>>, Object> {
    public final /* synthetic */ C1725470utS $state;
    public final /* synthetic */ LottieAnimationView $this_loadTickleLottieResource;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TickleImageAssertDelegateKt$loadTickleLottieResource$2(C1725470utS c1725470utS, LottieAnimationView lottieAnimationView, Continuation<? super TickleImageAssertDelegateKt$loadTickleLottieResource$2> continuation) {
        super(2, continuation);
        this.$state = c1725470utS;
        this.$this_loadTickleLottieResource = lottieAnimationView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TickleImageAssertDelegateKt$loadTickleLottieResource$2(this.$state, this.$this_loadTickleLottieResource, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Boolean, ? extends Throwable>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<Boolean, ? extends Throwable>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Boolean, ? extends Throwable>> continuation) {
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
            final C1725470utS c1725470utS = this.$state;
            final LottieAnimationView lottieAnimationView = this.$this_loadTickleLottieResource;
            this.L$0 = c1725470utS;
            this.L$1 = lottieAnimationView;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1725470utS.LJIIIZ);
            String str = File.separator;
            sb.append(str);
            sb.append("data.json");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1725470utS.LJIIIZ);
            sb2.append(str);
            sb2.append("images");
            String strRelease2 = StringBuilderCache.release(sb2);
            boolean zLIZ = C1900090zR6.LIZ(strRelease);
            boolean zLIZ2 = C1900090zR6.LIZ(strRelease2);
            IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("playEmojiBoomAnim check jsonExist:");
            sb3.append(zLIZ);
            sb3.append(" path: ");
            sb3.append(strRelease);
            sb3.append("imageFolderExist:");
            sb3.append(zLIZ2);
            sb3.append(" folderPath:");
            sb3.append(strRelease2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
            if (zLIZ) {
                LottieTask<LottieComposition> lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(new FileInputStream(strRelease), c1725470utS.LIZJ);
                lottieTaskFromJsonInputStream.addListener(new LottieListener() { // from class: X.0MlO
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj2) {
                        LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                        final C1725470utS c1725470utS2 = c1725470utS;
                        lottieAnimationView2.setImageAssetDelegate(new ImageAssetDelegate(c1725470utS2) { // from class: X.0zXY
                            public static final Regex c = new Regex("\\d+");
                            public final C1725470utS a;
                            public final List<String> b;

                            {
                                Intrinsics.checkNotNullParameter(c1725470utS2, "state");
                                this.a = c1725470utS2;
                                this.b = CollectionsKt___CollectionsKt.reversed(c1725470utS2.LJI);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:49:0x010d  */
                            @Override // com.airbnb.lottie.ImageAssetDelegate
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final android.graphics.Bitmap fetchBitmap(com.airbnb.lottie.LottieImageAsset r14) {
                                /*
                                    Method dump skipped, instructions count: 434
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1904090zXY.fetchBitmap(com.airbnb.lottie.LottieImageAsset):android.graphics.Bitmap");
                            }
                        });
                        lottieAnimationView.setComposition((LottieComposition) obj2);
                        IMGrowthAsyncExtKt.LJ(cancellableContinuationImpl, TuplesKt.to(Boolean.TRUE, null));
                        C1725460utR.LIZLLL(true, c1725470utS, null, null);
                    }
                });
                lottieTaskFromJsonInputStream.addFailureListener(new LottieListener() { // from class: X.0MlM
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj2) {
                        Throwable th = (Throwable) obj2;
                        IMGrowthAsyncExtKt.LJ(cancellableContinuationImpl, TuplesKt.to(Boolean.FALSE, th));
                        C1725460utR.LIZLLL(false, c1725470utS, 2, th.getMessage());
                    }
                });
            } else {
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("playEmojiBoomAnim error jsonExist:");
                sb4.append(zLIZ);
                sb4.append(" imageFolderExist:");
                sb4.append(zLIZ2);
                IMGrowthAsyncExtKt.LJ(cancellableContinuationImpl, TuplesKt.to(boolBoxBoolean, new RuntimeException(StringBuilderCache.release(sb4))));
                Integer numBoxInt = Boxing.boxInt(3);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("jsonExist:");
                sb5.append(zLIZ);
                sb5.append(" imageFolderExist:");
                sb5.append(zLIZ2);
                C1725460utR.LIZLLL(false, c1725470utS, numBoxInt, StringBuilderCache.release(sb5));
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
