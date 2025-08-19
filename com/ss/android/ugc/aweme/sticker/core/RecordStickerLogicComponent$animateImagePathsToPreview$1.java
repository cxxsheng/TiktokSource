package com.ss.android.ugc.aweme.sticker.core;

import O.O;
import X.C0R63;
import X.C1DWT;
import X.C1G59;
import androidx.appcompat.app.AppCompatActivity;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerMessageModule;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent$animateImagePathsToPreview$1", f = "RecordStickerLogicComponent.kt", i = {0}, l = {2539}, m = "invokeSuspend", n = {"viewModel"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class RecordStickerLogicComponent$animateImagePathsToPreview$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<MediaData> $curMediaList;
    public final /* synthetic */ List<MediaData> $preMediaList;
    public final /* synthetic */ Effect $sticker;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ RecordStickerLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordStickerLogicComponent$animateImagePathsToPreview$1(List<MediaData> list, RecordStickerLogicComponent recordStickerLogicComponent, List<MediaData> list2, Effect effect, Continuation<? super RecordStickerLogicComponent$animateImagePathsToPreview$1> continuation) {
        super(2, continuation);
        this.$curMediaList = list;
        this.this$0 = recordStickerLogicComponent;
        this.$preMediaList = list2;
        this.$sticker = effect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecordStickerLogicComponent$animateImagePathsToPreview$1 recordStickerLogicComponent$animateImagePathsToPreview$1 = new RecordStickerLogicComponent$animateImagePathsToPreview$1(this.$curMediaList, this.this$0, this.$preMediaList, this.$sticker, continuation);
        recordStickerLogicComponent$animateImagePathsToPreview$1.L$0 = obj;
        return recordStickerLogicComponent$animateImagePathsToPreview$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UploadPicStickerMessageModule uploadPicStickerMessageModule;
        boolean z;
        Object objAwaitAll = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                uploadPicStickerMessageModule = (UploadPicStickerMessageModule) this.L$0;
                ResultKt.throwOnFailure(objAwaitAll);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objAwaitAll);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (this.$curMediaList.isEmpty()) {
                return Unit.INSTANCE;
            }
            RecordStickerLogicComponent recordStickerLogicComponent = this.this$0;
            uploadPicStickerMessageModule = (UploadPicStickerMessageModule) C0R63.LIZJ(recordStickerLogicComponent.a, recordStickerLogicComponent.b).get(UploadPicStickerMessageModule.class);
            uploadPicStickerMessageModule.Yk1().setValue(Boxing.boxBoolean(true));
            List<MediaData> list = this.$curMediaList;
            RecordStickerLogicComponent recordStickerLogicComponent2 = this.this$0;
            Effect effect = this.$sticker;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new RecordStickerLogicComponent$animateImagePathsToPreview$1$deferred$1$1(recordStickerLogicComponent2, (MediaData) it.next(), effect, null), 3, null));
            }
            this.L$0 = uploadPicStickerMessageModule;
            this.label = 1;
            objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list2 = (List) objAwaitAll;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z = true;
        } else {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!((Boolean) ((Pair) it2.next()).getSecond()).booleanValue()) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        if (z) {
            uploadPicStickerMessageModule.Yk1().setValue(Boxing.boxBoolean(false));
            if (!this.$preMediaList.isEmpty()) {
                IEffectController iEffectControllerN0 = this.this$0.N0();
                List<MediaData> list3 = this.$preMediaList;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it3 = list3.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((MediaData) it3.next()).LJIIIZ);
                }
                List<MediaData> list4 = this.$preMediaList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                Iterator<T> it4 = list4.iterator();
                while (it4.hasNext()) {
                    it4.next();
                    arrayList3.add("");
                }
                iEffectControllerN0.LJJJJI(arrayList2, arrayList3);
            }
            IEffectController iEffectControllerN02 = this.this$0.N0();
            List<MediaData> list5 = this.$curMediaList;
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it5 = list5.iterator();
            while (it5.hasNext()) {
                arrayList4.add(((MediaData) it5.next()).LJIIIZ);
            }
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it6 = list2.iterator();
            while (it6.hasNext()) {
                arrayList5.add(((Pair) it6.next()).getFirst());
            }
            int iLJJJJI = iEffectControllerN02.LJJJJI(arrayList4, arrayList5);
            this.this$0.b1 = this.$curMediaList.size();
            C1DWT c1dwt = C1DWT.LIZIZ;
            Integer numValueOf = Integer.valueOf(iLJJJJI);
            List<MediaData> list6 = this.$curMediaList;
            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
            Iterator<T> it7 = list6.iterator();
            while (it7.hasNext()) {
                arrayList6.add(((MediaData) it7.next()).LJIIIZ);
            }
            C1G59.LJIILJJIL(c1dwt, "aigc_unify", O.C("animateImageToPreview ret: ", numValueOf, ", key: ", CollectionsKt___CollectionsKt.joinToString$default(arrayList6, "\n", null, null, 0, null, null, 62, null), ", resultPath: ", CollectionsKt___CollectionsKt.joinToString$default(list2, "\n", null, null, 0, null, null, 62, null)));
        } else {
            AppCompatActivity appCompatActivity = this.this$0.b;
            CreativeStyleToastFactory.LIZJ(appCompatActivity, appCompatActivity.getString(R.string.__res_0x7f1100ca));
            uploadPicStickerMessageModule.Yk1().setValue(Boxing.boxBoolean(false));
            if (!this.$preMediaList.isEmpty()) {
                IEffectController iEffectControllerN03 = this.this$0.N0();
                List<MediaData> list7 = this.$preMediaList;
                ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list7, 10));
                Iterator<T> it8 = list7.iterator();
                while (it8.hasNext()) {
                    arrayList7.add(((MediaData) it8.next()).LJIIIZ);
                }
                List<MediaData> list8 = this.$preMediaList;
                ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list8, 10));
                Iterator<T> it9 = list8.iterator();
                while (it9.hasNext()) {
                    it9.next();
                    arrayList8.add("");
                }
                iEffectControllerN03.LJJJJI(arrayList7, arrayList8);
            }
        }
        return Unit.INSTANCE;
    }
}
