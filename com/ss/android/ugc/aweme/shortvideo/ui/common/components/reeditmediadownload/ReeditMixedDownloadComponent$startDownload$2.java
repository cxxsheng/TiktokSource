package com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload;

import X.C0TF3;
import X.C2274291DtI;
import X.C428040Gjf;
import X.C680150QfK;
import X.C749750TMk;
import X.InterfaceC428020Gjd;
import X.InterfaceC679930Qey;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.infini.LivePhotoSaveLocalSwitch;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditMixedDownloadComponent$startDownload$2", f = "ReeditMixedDownloadComponent.kt", i = {}, l = {221, 223}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ReeditMixedDownloadComponent$startDownload$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC428020Gjd $callback;
    public final /* synthetic */ List<ImageUrlStruct> $images;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C428040Gjf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReeditMixedDownloadComponent$startDownload$2(List<ImageUrlStruct> list, C428040Gjf c428040Gjf, InterfaceC428020Gjd interfaceC428020Gjd, Continuation<? super ReeditMixedDownloadComponent$startDownload$2> continuation) {
        super(2, continuation);
        this.$images = list;
        this.this$0 = c428040Gjf;
        this.$callback = interfaceC428020Gjd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ReeditMixedDownloadComponent$startDownload$2 reeditMixedDownloadComponent$startDownload$2 = new ReeditMixedDownloadComponent$startDownload$2(this.$images, this.this$0, this.$callback, continuation);
        reeditMixedDownloadComponent$startDownload$2.L$0 = obj;
        return reeditMixedDownloadComponent$startDownload$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditMixedDownloadComponent$startDownload$2$2", f = "ReeditMixedDownloadComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditMixedDownloadComponent$startDownload$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Pair<String, Integer>> $result;
        public int label;
        public final /* synthetic */ C428040Gjf this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C428040Gjf c428040Gjf, List<Pair<String, Integer>> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = c428040Gjf;
            this.$result = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws UnsupportedBranchException {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC679930Qey interfaceC679930Qey = this.this$0.i;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                IAVPublishService iAVPublishServicePublishService = AVExternalServiceImpl.LIZ().publishService();
                Activity activityLJ = C2274291DtI.LJ(this.this$0);
                C428040Gjf c428040Gjf = this.this$0;
                ObjectContainer objectContainer = c428040Gjf.a;
                C680150QfK c680150QfK = c428040Gjf.b;
                KProperty<?>[] kPropertyArr = C428040Gjf.j;
                BaseShortVideoContext baseShortVideoContextImportMediaToCreationData = iAVPublishServicePublishService.importMediaToCreationData(activityLJ, objectContainer, ((PublishPageParams) c680150QfK.getValue(c428040Gjf, kPropertyArr[0])).a.getCreationId(), this.$result, true);
                if (!(baseShortVideoContextImportMediaToCreationData instanceof CreationData)) {
                    return Unit.INSTANCE;
                }
                this.this$0.e = true;
                C428040Gjf c428040Gjf2 = this.this$0;
                PublishData publishData = ((PublishPageParams) c428040Gjf2.b.getValue(c428040Gjf2, kPropertyArr[0])).a;
                if (!(publishData instanceof EditModelPublishData)) {
                    if (publishData instanceof CreationDataPublishData) {
                        ((CreationDataPublishData) publishData).getCreationData().setEditorData(((CreationData) baseShortVideoContextImportMediaToCreationData).getEditorData());
                        Function0<Unit> function0 = this.this$0.g;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        this.this$0.g = null;
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException();
                }
                ((EditModelPublishData) publishData).getEditModel();
                throw new UnsupportedBranchException();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object objAwaitAll = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objAwaitAll);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwaitAll);
        } else {
            ResultKt.throwOnFailure(objAwaitAll);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ArrayList arrayList = new ArrayList();
            String strLJFF = C749750TMk.LJFF();
            List<ImageUrlStruct> list = this.$images;
            C428040Gjf c428040Gjf = this.this$0;
            InterfaceC428020Gjd interfaceC428020Gjd = this.$callback;
            int i2 = 0;
            for (Object obj2 : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ImageUrlStruct imageUrlStruct = (ImageUrlStruct) obj2;
                if (list.size() == 1 && imageUrlStruct.clipType == 5 && imageUrlStruct.livePhotoType == 1 && (LivePhotoSaveLocalSwitch.LIZ() & 4) != 0) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ReeditMixedDownloadComponent$startDownload$2$1$job$1(imageUrlStruct, i2, strLJFF, c428040Gjf, null), 3, null));
                } else if (imageUrlStruct.video != null) {
                    KProperty<Object>[] kPropertyArr = C428040Gjf.j;
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ReeditMixedDownloadComponent$startDownload$createVideoDownloadTask$1(imageUrlStruct, c428040Gjf, i2, strLJFF, null), 3, null));
                } else {
                    C0TF3 c0tf3 = c428040Gjf.d;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download image ");
                    sb.append(i2);
                    sb.append(' ');
                    List<String> list2 = imageUrlStruct.urlList;
                    if (list2 != null) {
                        str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    c0tf3.LIZJ(StringBuilderCache.release(sb));
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ReeditMixedDownloadComponent$startDownload$createImageDownloadTask$1(c428040Gjf, imageUrlStruct, new ALambdaS946S0100000_9(interfaceC428020Gjd, 55), null), 3, null));
                }
                i2 = i3;
            }
            this.label = 1;
            objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, (List) objAwaitAll, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
