package com.ss.android.ugc.aweme.choosemusic.fragment;

import X.C0RYG;
import X.C1DPZ;
import X.C532600Knv;
import X.C703600Rc3;
import X.C703610Rc4;
import android.content.Context;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.music.new_model.From;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVLocalMediaService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel$fetchLocalAudio$3", f = "ChooseMusicDataModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ChooseMusicDataModel$fetchLocalAudio$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C532600Knv>>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Function1<C703610Rc4, Boolean> $filter;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChooseMusicDataModel$fetchLocalAudio$3(Context context, Function1<? super C703610Rc4, Boolean> function1, Continuation<? super ChooseMusicDataModel$fetchLocalAudio$3> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$filter = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChooseMusicDataModel$fetchLocalAudio$3(this.$context, this.$filter, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C532600Knv>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C532600Knv>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C532600Knv>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IAVLocalMediaService iAVLocalMediaServiceLocalMediaService;
        List<MediaModel> musicList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$context == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            C0RYG c0ryg = new C0RYG(null, 0L, 0L, null, "mime_type in ('audio/mpeg','audio/wav', 'audio/mpeg3','audio/x-mpeg-3', 'video/x-mpeg')", null, false, false, 1007);
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAVLocalMediaServiceLocalMediaService = orNull.localMediaService()) != null && (musicList = iAVLocalMediaServiceLocalMediaService.getMusicList(this.$context, -1, -1, c0ryg, "local_music")) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(musicList, 10));
                Iterator<T> it = musicList.iterator();
                while (it.hasNext()) {
                    arrayList.add(C703600Rc3.LIZ((MediaModel) it.next()));
                }
                Function1<C703610Rc4, Boolean> function1 = this.$filter;
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (function1 == 0 || ((Boolean) function1.invoke(next)).booleanValue()) {
                        arrayList2.add(next);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    C703610Rc4 c703610Rc4 = (C703610Rc4) it3.next();
                    C532600Knv c532600Knv = new C532600Knv();
                    C1DPZ.LIZ(c532600Knv, c703610Rc4);
                    From from = From.LOCAL;
                    Intrinsics.checkNotNullParameter(from, "<set-?>");
                    c532600Knv.LJIIIIZZ = from;
                    arrayList3.add(c532600Knv);
                }
                return arrayList3;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
