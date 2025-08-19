package com.ss.android.ugc.aweme.memories.serviceimpl;

import X.C0S48;
import X.C1387700m6f;
import X.C1883160yzn;
import X.C2268221DjV;
import X.C817760Vvn;
import X.InterfaceC679930Qey;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.download.component_api.service.IDownloadService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.importpipeline.ImportProcessor;
import com.ss.android.ugc.aweme.memories.publish.MemoriesDownloader;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPublishService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesPublishSettings;
import com.ss.android.ugc.aweme.shortvideo.edit.MemoriesMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS55S0100100_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public final class MemoriesPublishServiceImpl implements IMemoriesPublishService {
    public Job LIZ;
    public Job LIZIZ;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl$toPublishMemories$1", f = "MemoriesPublishServiceImpl.kt", i = {0, 0, 0, 2, 2, 2, 2, 2}, l = {117, 238, 251, 275, 298, 340}, m = "invokeSuspend", n = {"$this$launch", "cancelTag", "dialog", "cancelTag", "dialog", "effectiveResources", Scene.SCENE_SERVICE, "creationId"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4"})
    /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl$toPublishMemories$1, reason: invalid class name */
    /* loaded from: classes24.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ ArrayList<Memento> $mementos;
        public final /* synthetic */ MemoriesPublishSettings $publishSettings;
        public final /* synthetic */ long $timestamp;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ArrayList<Memento> arrayList, long j, MemoriesPublishSettings memoriesPublishSettings, Activity activity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mementos = arrayList;
            this.$timestamp = j;
            this.$publishSettings = memoriesPublishSettings;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = MemoriesPublishServiceImpl.this.new AnonymousClass1(this.$mementos, this.$timestamp, this.$publishSettings, this.$activity, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:110:0x038c  */
        /* JADX WARN: Removed duplicated region for block: B:132:0x03ea  */
        /* JADX WARN: Removed duplicated region for block: B:137:0x0403  */
        /* JADX WARN: Removed duplicated region for block: B:157:0x0495  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x00b3  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x00d8  */
        /* JADX WARN: Removed duplicated region for block: B:194:0x061b  */
        /* JADX WARN: Removed duplicated region for block: B:201:0x063c  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
        /* JADX WARN: Removed duplicated region for block: B:244:0x081b  */
        /* JADX WARN: Removed duplicated region for block: B:264:0x08be  */
        /* JADX WARN: Removed duplicated region for block: B:280:0x0910  */
        /* JADX WARN: Removed duplicated region for block: B:283:0x0948  */
        /* JADX WARN: Removed duplicated region for block: B:286:0x097f  */
        /* JADX WARN: Removed duplicated region for block: B:287:0x0981  */
        /* JADX WARN: Removed duplicated region for block: B:288:0x0983  */
        /* JADX WARN: Type inference failed for: r1v58, types: [T, java.util.concurrent.CopyOnWriteArrayList] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r76) throws java.lang.InterruptedException {
            /*
                Method dump skipped, instructions count: 2468
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl$toPublishMemories$1$1", f = "MemoriesPublishServiceImpl.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl$toPublishMemories$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes45.dex */
        public static final class C03091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Activity $activity;
            public final /* synthetic */ AtomicBoolean $cancelTag;
            public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $dialog;
            public int label;
            public final /* synthetic */ MemoriesPublishServiceImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03091(AtomicBoolean atomicBoolean, Ref.ObjectRef<InterfaceC679930Qey> objectRef, Activity activity, MemoriesPublishServiceImpl memoriesPublishServiceImpl, Continuation<? super C03091> continuation) {
                super(2, continuation);
                this.$cancelTag = atomicBoolean;
                this.$dialog = objectRef;
                this.$activity = activity;
                this.this$0 = memoriesPublishServiceImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03091(this.$cancelTag, this.$dialog, this.$activity, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference failed for: r0v11, types: [T, X.0Qey] */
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
                    this.label = 1;
                    if (DelayKt.delay(400L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (this.$cancelTag.get()) {
                    return Unit.INSTANCE;
                }
                Ref.ObjectRef<InterfaceC679930Qey> objectRef = this.$dialog;
                Activity activity = this.$activity;
                CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                final AtomicBoolean atomicBoolean = this.$cancelTag;
                final MemoriesPublishServiceImpl memoriesPublishServiceImpl = this.this$0;
                creativeStyleProgressBuilder.LIZ.LIZJ = C817760Vvn.LJFF(R.string.__res_0x7f1157a7);
                creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE_AFTER_5S);
                C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
                c1883160yzn.LIZLLL = true;
                c1883160yzn.LJII = new ACListenerS16S0200000_2(atomicBoolean, memoriesPublishServiceImpl, 784);
                c1883160yzn.LJI = new DialogInterface.OnCancelListener() { // from class: X.04sJ
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        atomicBoolean.set(true);
                        memoriesPublishServiceImpl.LIZ();
                    }
                };
                ?? LIZ = CreativeStyleProgressFactory.LIZ(activity, 1015, creativeStyleProgressBuilder);
                LIZ.show();
                objectRef.element = LIZ;
                return Unit.INSTANCE;
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl$toPublishMemories$1$11", f = "MemoriesPublishServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl$toPublishMemories$1$11, reason: invalid class name */
        /* loaded from: classes5.dex */
        public static final class AnonymousClass11 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Activity $activity;
            public final /* synthetic */ AtomicBoolean $cancelTag;
            public final /* synthetic */ CreationData $creationData;
            public final /* synthetic */ String $creationId;
            public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $dialog;
            public final /* synthetic */ InfiniComposer $infiniComposer;
            public final /* synthetic */ long $timestamp;
            public int label;
            public final /* synthetic */ MemoriesPublishServiceImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass11(Activity activity, InfiniComposer infiniComposer, CreationData creationData, MemoriesPublishServiceImpl memoriesPublishServiceImpl, String str, long j, AtomicBoolean atomicBoolean, Ref.ObjectRef<InterfaceC679930Qey> objectRef, Continuation<? super AnonymousClass11> continuation) {
                super(2, continuation);
                this.$activity = activity;
                this.$infiniComposer = infiniComposer;
                this.$creationData = creationData;
                this.this$0 = memoriesPublishServiceImpl;
                this.$creationId = str;
                this.$timestamp = j;
                this.$cancelTag = atomicBoolean;
                this.$dialog = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass11(this.$activity, this.$infiniComposer, this.$creationData, this.this$0, this.$creationId, this.$timestamp, this.$cancelTag, this.$dialog, continuation);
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
                    AnonymousClass1.invokeSuspend$dismissDialog(this.this$0, this.$cancelTag, this.$activity, this.$dialog);
                    C2268221DjV.LIZ().LJJIIJ().LJIILL(this.$activity, this.$infiniComposer, this.$creationData, null);
                    MemoriesPublishServiceImpl memoriesPublishServiceImpl = this.this$0;
                    C0S48 c0s48 = ImportProcessor.LJIILLIIL;
                    String str = this.$creationId;
                    c0s48.getClass();
                    ImportProcessor importProcessorLIZ = C0S48.LIZ(str);
                    long j = this.$timestamp;
                    memoriesPublishServiceImpl.getClass();
                    CreativeMonitorExperiment.LJII("happy_new_year_memories_imported", new ALambdaS55S0100100_29(j, importProcessorLIZ, 9));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl$toPublishMemories$1$12", f = "MemoriesPublishServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl$toPublishMemories$1$12, reason: invalid class name */
        /* loaded from: classes5.dex */
        public static final class AnonymousClass12 extends SuspendLambda implements Function2<Intent, Continuation<? super Boolean>, Object> {
            public final /* synthetic */ Activity $activity;
            public final /* synthetic */ AtomicBoolean $cancelTag;
            public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $dialog;
            public final /* synthetic */ VideoComposer $memoriesComposer;
            public final /* synthetic */ MemoriesMobModel $mobModel;
            public final /* synthetic */ long $timestamp;
            public /* synthetic */ Object L$0;
            public int label;
            public final /* synthetic */ MemoriesPublishServiceImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass12(AtomicBoolean atomicBoolean, MemoriesMobModel memoriesMobModel, MemoriesPublishServiceImpl memoriesPublishServiceImpl, VideoComposer videoComposer, long j, Activity activity, Ref.ObjectRef<InterfaceC679930Qey> objectRef, Continuation<? super AnonymousClass12> continuation) {
                super(2, continuation);
                this.$cancelTag = atomicBoolean;
                this.$mobModel = memoriesMobModel;
                this.this$0 = memoriesPublishServiceImpl;
                this.$memoriesComposer = videoComposer;
                this.$timestamp = j;
                this.$activity = activity;
                this.$dialog = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass12 anonymousClass12 = new AnonymousClass12(this.$cancelTag, this.$mobModel, this.this$0, this.$memoriesComposer, this.$timestamp, this.$activity, this.$dialog, continuation);
                anonymousClass12.L$0 = obj;
                return anonymousClass12;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Intent intent, Continuation<? super Boolean> continuation) {
                return ((BaseContinuationImpl) create(intent, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Intent intent = (Intent) this.L$0;
                    boolean z = this.$cancelTag.get();
                    AnonymousClass1.invokeSuspend$dismissDialog(this.this$0, this.$cancelTag, this.$activity, this.$dialog);
                    MemoriesMobModel memoriesMobModel = this.$mobModel;
                    if (!(memoriesMobModel instanceof Parcelable)) {
                        memoriesMobModel = null;
                    }
                    intent.putExtra("memories_mob_model", (Parcelable) memoriesMobModel);
                    MemoriesPublishServiceImpl memoriesPublishServiceImpl = this.this$0;
                    C0S48 c0s48 = ImportProcessor.LJIILLIIL;
                    String creationId = this.$memoriesComposer.getCreationId();
                    c0s48.getClass();
                    ImportProcessor importProcessorLIZ = C0S48.LIZ(creationId);
                    long j = this.$timestamp;
                    memoriesPublishServiceImpl.getClass();
                    CreativeMonitorExperiment.LJII("happy_new_year_memories_imported", new ALambdaS55S0100100_29(j, importProcessorLIZ, 9));
                    return Boxing.boxBoolean(!z);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl$toPublishMemories$1$2", f = "MemoriesPublishServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl$toPublishMemories$1$2, reason: invalid class name */
        /* loaded from: classes45.dex */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Activity $activity;
            public final /* synthetic */ int $failedSize;
            public final /* synthetic */ ArrayList<Memento> $mementos;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Activity activity, int i, ArrayList<Memento> arrayList, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$activity = activity;
                this.$failedSize = i;
                this.$mementos = arrayList;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$activity, this.$failedSize, this.$mementos, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String strRelease;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Activity activity = this.$activity;
                    StringBuilder sb = StringBuilderCache.get();
                    if (this.$failedSize == this.$mementos.size()) {
                        strRelease = "所有";
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.$failedSize);
                        sb2.append((char) 20010);
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    sb.append(strRelease);
                    sb.append("资源下载失败");
                    CreativeStyleToastFactory.LIZJ(activity, StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl$toPublishMemories$1$9", f = "MemoriesPublishServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl$toPublishMemories$1$9, reason: invalid class name */
        /* loaded from: classes5.dex */
        public static final class AnonymousClass9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Activity $activity;
            public final /* synthetic */ AtomicBoolean $cancelTag;
            public final /* synthetic */ CreationData $creationData;
            public final /* synthetic */ Ref.ObjectRef<InterfaceC679930Qey> $dialog;
            public final /* synthetic */ InfiniComposer $infiniComposer;
            public final /* synthetic */ long $timestamp;
            public int label;
            public final /* synthetic */ MemoriesPublishServiceImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass9(Activity activity, InfiniComposer infiniComposer, CreationData creationData, MemoriesPublishServiceImpl memoriesPublishServiceImpl, AtomicBoolean atomicBoolean, Ref.ObjectRef<InterfaceC679930Qey> objectRef, long j, Continuation<? super AnonymousClass9> continuation) {
                super(2, continuation);
                this.$activity = activity;
                this.$infiniComposer = infiniComposer;
                this.$creationData = creationData;
                this.this$0 = memoriesPublishServiceImpl;
                this.$cancelTag = atomicBoolean;
                this.$dialog = objectRef;
                this.$timestamp = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass9(this.$activity, this.$infiniComposer, this.$creationData, this.this$0, this.$cancelTag, this.$dialog, this.$timestamp, continuation);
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
                    AnonymousClass1.invokeSuspend$dismissDialog(this.this$0, this.$cancelTag, this.$activity, this.$dialog);
                    C2268221DjV.LIZ().LJJIIJ().LJIILL(this.$activity, this.$infiniComposer, this.$creationData, null);
                    String creationId = this.$creationData.getEditContextModel().getCreationId();
                    if (creationId == null) {
                        return null;
                    }
                    MemoriesPublishServiceImpl memoriesPublishServiceImpl = this.this$0;
                    long j = this.$timestamp;
                    ImportProcessor.LJIILLIIL.getClass();
                    ImportProcessor importProcessorLIZ = C0S48.LIZ(creationId);
                    memoriesPublishServiceImpl.getClass();
                    CreativeMonitorExperiment.LJII("happy_new_year_memories_imported", new ALambdaS55S0100100_29(j, importProcessorLIZ, 9));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public static final void invokeSuspend$dismissDialog(MemoriesPublishServiceImpl memoriesPublishServiceImpl, AtomicBoolean atomicBoolean, Activity activity, Ref.ObjectRef<InterfaceC679930Qey> objectRef) {
            InterfaceC679930Qey interfaceC679930Qey;
            InterfaceC679930Qey interfaceC679930Qey2;
            Job job = memoriesPublishServiceImpl.LIZ;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            atomicBoolean.set(true);
            if (!activity.isFinishing() && (interfaceC679930Qey = objectRef.element) != null && interfaceC679930Qey.isShowing() && (interfaceC679930Qey2 = objectRef.element) != null) {
                interfaceC679930Qey2.dismiss();
            }
        }
    }

    public final void LIZ() {
        ReentrantLock reentrantLock = MemoriesDownloader.LIZJ;
        C1387700m6f.LJI("MemoriesDownloader pauseAll");
        IDownloadService downloadService = DownloadServiceManager.INSTANCE.getDownloadService();
        ConcurrentHashMap<Memento, Integer> concurrentHashMap = MemoriesDownloader.LJ;
        Collection<Integer> collectionValues = concurrentHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        downloadService.pauseAll(CollectionsKt___CollectionsKt.toList(collectionValues));
        concurrentHashMap.clear();
        Job job = this.LIZ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.LIZIZ;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.LIZ = null;
        this.LIZIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPublishService
    public final void toPublishMemories(Activity activity, Aweme aweme, MemoriesPublishSettings publishSettings) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(publishSettings, "publishSettings");
        Memento mementoLIZIZ = MemoriesDataCenter.LIZIZ(aweme);
        if (mementoLIZIZ == null) {
            return;
        }
        toPublishMemories(activity, CollectionsKt__CollectionsKt.arrayListOf(mementoLIZIZ), publishSettings);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPublishService
    public final void toPublishMemories(Activity activity, ArrayList<Memento> mementos, MemoriesPublishSettings publishSettings) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mementos, "mementos");
        Intrinsics.checkNotNullParameter(publishSettings, "publishSettings");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (mementos.isEmpty()) {
            return;
        }
        if (mementos.size() == 1) {
            Aweme playerAweme = mementos.get(0).getPlayerAweme();
            if (playerAweme == null) {
                return;
            }
            List<ImageUrlStruct> list = playerAweme.images;
            if (list != null) {
                iIndexOf = list.indexOf(mementos.get(0).getImageUrlStruct());
            } else {
                iIndexOf = -1;
            }
            playerAweme.getShareLocalData().setDailyPhotosSharePos(iIndexOf);
        }
        LIZ();
        this.LIZIZ = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(mementos, jCurrentTimeMillis, publishSettings, activity, null), 3, null);
    }
}
