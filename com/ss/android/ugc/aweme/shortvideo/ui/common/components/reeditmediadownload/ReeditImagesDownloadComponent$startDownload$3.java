package com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload;

import X.C0TF3;
import X.C2274291DtI;
import X.InterfaceC370560EXz;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditImagesDownloadComponent$startDownload$3", f = "ReeditImagesDownloadComponent.kt", i = {0}, l = {98, 131}, m = "invokeSuspend", n = {"pathList"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class ReeditImagesDownloadComponent$startDownload$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC370560EXz $callback;
    public final /* synthetic */ List<ImageUrlStruct> $images;
    public Object L$0;
    public int label;
    public final /* synthetic */ ReeditImagesDownloadComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReeditImagesDownloadComponent$startDownload$3(List<ImageUrlStruct> list, ReeditImagesDownloadComponent reeditImagesDownloadComponent, InterfaceC370560EXz interfaceC370560EXz, Continuation<? super ReeditImagesDownloadComponent$startDownload$3> continuation) {
        super(2, continuation);
        this.$images = list;
        this.this$0 = reeditImagesDownloadComponent;
        this.$callback = interfaceC370560EXz;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReeditImagesDownloadComponent$startDownload$3(this.$images, this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditImagesDownloadComponent$startDownload$3$1", f = "ReeditImagesDownloadComponent.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditImagesDownloadComponent$startDownload$3$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<IndexedValue<? extends String>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC370560EXz $callback;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ ReeditImagesDownloadComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ReeditImagesDownloadComponent reeditImagesDownloadComponent, InterfaceC370560EXz interfaceC370560EXz, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = reeditImagesDownloadComponent;
            this.$callback = interfaceC370560EXz;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$callback, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(IndexedValue<? extends String> indexedValue, Continuation<? super Unit> continuation) {
            return invoke2((IndexedValue<String>) indexedValue, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(IndexedValue<String> indexedValue, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(indexedValue, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditImagesDownloadComponent$startDownload$3$1$1", f = "ReeditImagesDownloadComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditImagesDownloadComponent$startDownload$3$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ InterfaceC370560EXz $callback;
            public final /* synthetic */ int $index;
            public final /* synthetic */ String $path;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03751(InterfaceC370560EXz interfaceC370560EXz, int i, String str, Continuation<? super C03751> continuation) {
                super(2, continuation);
                this.$callback = interfaceC370560EXz;
                this.$index = i;
                this.$path = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03751(this.$callback, this.$index, this.$path, continuation);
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
                    this.$callback.LIZ(this.$index, this.$path);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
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
                IndexedValue indexedValue = (IndexedValue) this.L$0;
                int index = indexedValue.getIndex();
                String str = (String) indexedValue.getValue();
                C0TF3 c0tf3 = this.this$0.e;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download single success ");
                sb.append(index);
                sb.append(' ');
                sb.append(str);
                c0tf3.LIZJ(StringBuilderCache.release(sb));
                MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                C03751 c03751 = new C03751(this.$callback, index, str, null);
                this.label = 1;
                if (BuildersKt.withContext(immediate, c03751, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditImagesDownloadComponent$startDownload$3$2", f = "ReeditImagesDownloadComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditImagesDownloadComponent$startDownload$3$2, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super IndexedValue<? extends String>>, Throwable, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ ReeditImagesDownloadComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ReeditImagesDownloadComponent reeditImagesDownloadComponent, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.this$0 = reeditImagesDownloadComponent;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super IndexedValue<? extends String>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super IndexedValue<String>>) flowCollector, th, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super IndexedValue<String>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass2(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.e.LIZJ("download all success");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditImagesDownloadComponent$startDownload$3$6", f = "ReeditImagesDownloadComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditImagesDownloadComponent$startDownload$3$6, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC370560EXz $callback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(InterfaceC370560EXz interfaceC370560EXz, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$callback = interfaceC370560EXz;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.$callback, continuation);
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
                this.$callback.LIZIZ();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws UnsupportedBranchException {
        final String[] strArr;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strArr = (String[]) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            strArr = new String[this.$images.size()];
            this.this$0.e.LIZJ("download start");
            Flow flowOnCompletion = FlowKt.onCompletion(FlowKt.onEach(this.this$0.c.LJ(this.$images), new AnonymousClass1(this.this$0, this.$callback, null)), new AnonymousClass2(this.this$0, null));
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0Gjr
                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    IndexedValue indexedValue = (IndexedValue) obj2;
                    strArr[indexedValue.getIndex()] = indexedValue.getValue();
                    return Unit.INSTANCE;
                }
            };
            this.L$0 = strArr;
            this.label = 1;
            if (flowOnCompletion.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.e.LIZJ("prepare data");
        IAVPublishService iAVPublishServicePublishService = AVExternalServiceImpl.LIZ().publishService();
        Activity activityLJ = C2274291DtI.LJ(this.this$0);
        ReeditImagesDownloadComponent reeditImagesDownloadComponent = this.this$0;
        ObjectContainer objectContainer = reeditImagesDownloadComponent.a;
        String creationId = ((PublishPageParams) reeditImagesDownloadComponent.b.getValue(reeditImagesDownloadComponent, ReeditImagesDownloadComponent.h[0])).a.getCreationId();
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(TuplesKt.to(str, Boxing.boxInt(1)));
        }
        BaseShortVideoContext baseShortVideoContextImportMediaToCreationData = iAVPublishServicePublishService.importMediaToCreationData(activityLJ, objectContainer, creationId, arrayList, false);
        if (baseShortVideoContextImportMediaToCreationData instanceof CreationData) {
            this.this$0.e.LIZJ("prepare data success");
            CreationData creationData = (CreationData) baseShortVideoContextImportMediaToCreationData;
            List<InfiniPackData> packData = creationData.getEditorData().getPackData();
            List<ImageUrlStruct> list = this.$images;
            int i2 = 0;
            for (Object obj2 : packData) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                UploadData.Image imageUploadData = ((InfiniPackData) obj2).getSyntheticData().getImageUploadData();
                ImageUrlStruct imageUrlStruct = list.get(i2);
                String str2 = imageUrlStruct.uri;
                if (str2 == null) {
                    str2 = "";
                }
                imageUploadData.setUploadTosKey(str2);
                imageUploadData.setWidth(imageUrlStruct.width);
                imageUploadData.setHeight(imageUrlStruct.height);
                i2 = i3;
            }
            ReeditImagesDownloadComponent reeditImagesDownloadComponent2 = this.this$0;
            PublishData publishData = ((PublishPageParams) reeditImagesDownloadComponent2.b.getValue(reeditImagesDownloadComponent2, ReeditImagesDownloadComponent.h[0])).a;
            if (!(publishData instanceof EditModelPublishData)) {
                if (publishData instanceof CreationDataPublishData) {
                    ((CreationDataPublishData) publishData).getCreationData().getEditorData().syncPackData(creationData.getEditorData().getPackData());
                    this.this$0.f = true;
                    MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                    AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.$callback, null);
                    this.L$0 = null;
                    this.label = 2;
                    if (BuildersKt.withContext(immediate, anonymousClass6, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException();
            }
            ((EditModelPublishData) publishData).getEditModel();
            throw new UnsupportedBranchException();
        }
        throw new ClassCastException("tmpCreationData is not CreationData");
    }
}
