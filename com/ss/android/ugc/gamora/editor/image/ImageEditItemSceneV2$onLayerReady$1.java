package com.ss.android.ugc.gamora.editor.image;

import X.C0SCZ;
import X.C0SD9;
import X.C0SFO;
import X.C620802Nn;
import X.C721710SCo;
import X.C734120SkB;
import X.InterfaceC1777650wFc;
import Y.AComparatorS70S0000000_17;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.ImageEditItemSceneV2$onLayerReady$1", f = "ImageEditItemSceneV2.kt", i = {}, l = {342}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ImageEditItemSceneV2$onLayerReady$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $start;
    public final /* synthetic */ long $superTime;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ImageEditItemSceneV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditItemSceneV2$onLayerReady$1(ImageEditItemSceneV2 imageEditItemSceneV2, long j, long j2, Continuation<? super ImageEditItemSceneV2$onLayerReady$1> continuation) {
        super(2, continuation);
        this.this$0 = imageEditItemSceneV2;
        this.$start = j;
        this.$superTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageEditItemSceneV2$onLayerReady$1 imageEditItemSceneV2$onLayerReady$1 = new ImageEditItemSceneV2$onLayerReady$1(this.this$0, this.$start, this.$superTime, continuation);
        imageEditItemSceneV2$onLayerReady$1.L$0 = obj;
        return imageEditItemSceneV2$onLayerReady$1;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.this$0.LLLZI();
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass1(this.this$0, this.$start, this.$superTime, jCurrentTimeMillis, null), 2, null);
            this.label = 1;
            if (jobLaunch$default.join(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ImageEditItemSceneV2 imageEditItemSceneV2 = this.this$0;
        if (imageEditItemSceneV2.u1) {
            imageEditItemSceneV2.u1 = false;
            imageEditItemSceneV2.LLLZIL(false);
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.ImageEditItemSceneV2$onLayerReady$1$1", f = "ImageEditItemSceneV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.editor.image.ImageEditItemSceneV2$onLayerReady$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $launchMainTime;
        public final /* synthetic */ long $start;
        public final /* synthetic */ long $superTime;
        public int label;
        public final /* synthetic */ ImageEditItemSceneV2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ImageEditItemSceneV2 imageEditItemSceneV2, long j, long j2, long j3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = imageEditItemSceneV2;
            this.$start = j;
            this.$superTime = j2;
            this.$launchMainTime = j3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$start, this.$superTime, this.$launchMainTime, continuation);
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
                System.currentTimeMillis();
                ImageEditItemSceneV2 imageEditItemSceneV2 = this.this$0;
                if (!imageEditItemSceneV2.P1) {
                    imageEditItemSceneV2.P1 = true;
                    ArrayList arrayList = new ArrayList();
                    ImageEditBean imageEditBean = imageEditItemSceneV2.Z;
                    if (imageEditBean == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bean");
                        imageEditBean = null;
                    }
                    for (ImageStickerItemModel imageStickerItemModel : CollectionsKt___CollectionsKt.sortedWith(imageEditBean.getStickerInfo().getStickers(), new AComparatorS70S0000000_17(31))) {
                        if (imageStickerItemModel.getType() == 0) {
                            C0SFO c0sfoLIZLLL = C734120SkB.LIZLLL(imageEditItemSceneV2.LLLLLZ(imageStickerItemModel), new C0SCZ());
                            imageEditItemSceneV2.LLLLLILLIL(c0sfoLIZLLL);
                            arrayList.add(c0sfoLIZLLL);
                        } else if (imageStickerItemModel.getType() == 11) {
                            C0SFO c0sfoLIZLLL2 = C734120SkB.LIZLLL(imageEditItemSceneV2.LLLLLZ(imageStickerItemModel), new C0SCZ());
                            if (imageEditItemSceneV2.LLLLJ(c0sfoLIZLLL2)) {
                                arrayList.add(c0sfoLIZLLL2);
                            }
                        }
                    }
                    int i = C721710SCo.LIZJ;
                    C620802Nn.LIZ(new ALambdaS542S0200000_17(imageEditItemSceneV2, (ImageEditItemSceneV2) arrayList, (ArrayList<C0SFO>) 109));
                }
                System.currentTimeMillis();
                C0SD9 c0sd9 = this.this$0.R;
                if (c0sd9 != null) {
                    c0sd9.LJJJI(new InterfaceC1777650wFc() { // from class: X.0SCv
                        @Override // X.InterfaceC1777650wFc
                        public final void LIZ() {
                        }
                    }, true);
                }
                int i2 = C721710SCo.LIZJ;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
