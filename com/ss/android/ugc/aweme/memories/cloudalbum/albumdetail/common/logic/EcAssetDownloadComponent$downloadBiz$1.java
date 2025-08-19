package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import X.C1DRD;
import X.C2260271DSc;
import X.C501180JeL;
import X.C527570Kfo;
import X.C527610Kfs;
import X.C527750Kg6;
import X.C528780Khl;
import X.C528790Khm;
import X.C528800Khn;
import X.C739390Ssg;
import X.InterfaceC428000Gjb;
import X.InterfaceC527650Kfw;
import X.InterfaceC679930Qey;
import Y.ACListenerS540S0100000_12;
import android.app.Activity;
import android.content.res.Resources;
import cn.ever.cloud.sdk.entity.EcTask;
import cn.ever.cloud.sdk.entity.EcTaskItem;
import cn.ever.cloud.sdk.entity.EcTaskProgress;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcTaskStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent$downloadBiz$1", f = "EcAssetDownloadComponent.kt", i = {}, l = {CameraPositionSearchWaitTime.DEFAULT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EcAssetDownloadComponent$downloadBiz$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C527610Kfs $config;
    public final /* synthetic */ List<C528800Khn> $downloadList;
    public final /* synthetic */ InterfaceC527650Kfw $listener;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EcAssetDownloadComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcAssetDownloadComponent$downloadBiz$1(EcAssetDownloadComponent ecAssetDownloadComponent, List<C528800Khn> list, C527610Kfs c527610Kfs, InterfaceC527650Kfw interfaceC527650Kfw, Continuation<? super EcAssetDownloadComponent$downloadBiz$1> continuation) {
        super(2, continuation);
        this.this$0 = ecAssetDownloadComponent;
        this.$downloadList = list;
        this.$config = c527610Kfs;
        this.$listener = interfaceC527650Kfw;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EcAssetDownloadComponent$downloadBiz$1 ecAssetDownloadComponent$downloadBiz$1 = new EcAssetDownloadComponent$downloadBiz$1(this.this$0, this.$downloadList, this.$config, this.$listener, continuation);
        ecAssetDownloadComponent$downloadBiz$1.L$0 = obj;
        return ecAssetDownloadComponent$downloadBiz$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent$downloadBiz$1$1", f = "EcAssetDownloadComponent.kt", i = {0, 0, 0}, l = {215, 222}, m = "invokeSuspend", n = {"taskEvent", "itemEvent", "downloadStatus"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent$downloadBiz$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function3<EcTask, EcTaskItem, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C527610Kfs $config;
        public final /* synthetic */ List<C528800Khn> $downloadList;
        public final /* synthetic */ InterfaceC527650Kfw $listener;
        public /* synthetic */ Object L$0;
        public /* synthetic */ Object L$1;
        public Object L$2;
        public int label;
        public final /* synthetic */ EcAssetDownloadComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EcAssetDownloadComponent ecAssetDownloadComponent, C527610Kfs c527610Kfs, InterfaceC527650Kfw interfaceC527650Kfw, List<C528800Khn> list, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.this$0 = ecAssetDownloadComponent;
            this.$config = c527610Kfs;
            this.$listener = interfaceC527650Kfw;
            this.$downloadList = list;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(EcTask ecTask, EcTaskItem ecTaskItem, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$config, this.$listener, this.$downloadList, continuation);
            anonymousClass1.L$0 = ecTask;
            anonymousClass1.L$1 = ecTaskItem;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x00f5 A[RETURN] */
        /* JADX WARN: Type inference failed for: r0v22, types: [T, com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcTaskStatus] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instructions count: 254
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent$downloadBiz$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent$downloadBiz$1$1$1", f = "EcAssetDownloadComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent$downloadBiz$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ C527610Kfs $config;
            public final /* synthetic */ List<C528800Khn> $downloadList;
            public final /* synthetic */ Ref.ObjectRef<EcTaskStatus> $downloadStatus;
            public final /* synthetic */ EcTaskItem $itemEvent;
            public final /* synthetic */ InterfaceC527650Kfw $listener;
            public final /* synthetic */ EcTask $taskEvent;
            public int label;
            public final /* synthetic */ EcAssetDownloadComponent this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03041(Ref.ObjectRef<EcTaskStatus> objectRef, EcAssetDownloadComponent ecAssetDownloadComponent, EcTask ecTask, C527610Kfs c527610Kfs, List<C528800Khn> list, InterfaceC527650Kfw interfaceC527650Kfw, EcTaskItem ecTaskItem, Continuation<? super C03041> continuation) {
                super(2, continuation);
                this.$downloadStatus = objectRef;
                this.this$0 = ecAssetDownloadComponent;
                this.$taskEvent = ecTask;
                this.$config = c527610Kfs;
                this.$downloadList = list;
                this.$listener = interfaceC527650Kfw;
                this.$itemEvent = ecTaskItem;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03041(this.$downloadStatus, this.this$0, this.$taskEvent, this.$config, this.$downloadList, this.$listener, this.$itemEvent, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r10v0, types: [java.util.List<X.0Khn>] */
            /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r10v2, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r8v1, types: [com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
                List<EcTaskItem> listEmptyList;
                InterfaceC428000Gjb interfaceC428000Gjb;
                String str;
                float f;
                EcTaskProgress progress;
                Long bytesDone;
                EcTaskProgress progress2;
                Long bytesTotal;
                long jLongValue;
                EcTaskProgress progress3;
                Long bytesTotal2;
                EcTask ecTask;
                InterfaceC428000Gjb interfaceC428000Gjb2;
                EcTaskProgress progress4;
                EcTask ecTask2;
                EcTaskProgress progress5;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    EcTaskStatus ecTaskStatus = this.$downloadStatus.element;
                    if (ecTaskStatus == null || (ecTaskStatus == EcTaskStatus.FAILED && (((ecTask2 = this.$taskEvent) != null && (progress5 = ecTask2.getProgress()) != null && this.this$0.j.size() == progress5.getItemDone()) || !this.$config.LJ))) {
                        EcTask ecTask3 = this.$taskEvent;
                        if (ecTask3 == null || (listEmptyList = ecTask3.getFailedList()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
                        Iterator it = listEmptyList.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((EcTaskItem) it.next()).getAssetId());
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[download] failed, size = ");
                        sb.append(arrayList.size());
                        C501180JeL.LIZ(StringBuilderCache.release(sb));
                        ?? arrayList2 = this.$downloadList;
                        if (!arrayList.isEmpty()) {
                            List<C528800Khn> list = this.$downloadList;
                            arrayList2 = new ArrayList();
                            for (Object obj2 : list) {
                                C528780Khl c528780Khl = ((C528800Khn) obj2).LIZ;
                                if (c528780Khl != null) {
                                    str = c528780Khl.LIZIZ;
                                } else {
                                    str = null;
                                }
                                if (CollectionsKt___CollectionsKt.contains(arrayList, str)) {
                                    arrayList2.add(obj2);
                                }
                            }
                        }
                        EcAssetDownloadComponent ecAssetDownloadComponent = this.this$0;
                        C527610Kfs c527610Kfs = this.$config;
                        ecAssetDownloadComponent.getClass();
                        if (c527610Kfs.LIZJ && !C527750Kg6.LIZ) {
                            InterfaceC428000Gjb interfaceC428000Gjb3 = ecAssetDownloadComponent.o;
                            if (interfaceC428000Gjb3 != null && interfaceC428000Gjb3.isShowing() && (interfaceC428000Gjb = ecAssetDownloadComponent.o) != null) {
                                interfaceC428000Gjb.dismiss();
                            }
                            InterfaceC428000Gjb interfaceC428000Gjb4 = ecAssetDownloadComponent.p;
                            if (interfaceC428000Gjb4 != null) {
                                interfaceC428000Gjb4.dismiss();
                            }
                            Activity activity = ecAssetDownloadComponent.d;
                            int size = arrayList2.size();
                            ALambdaS537S0200000_12 aLambdaS537S0200000_12 = new ALambdaS537S0200000_12(ecAssetDownloadComponent, (EcAssetDownloadComponent) arrayList2, (List<C528800Khn>) 54);
                            ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(ecAssetDownloadComponent, 183);
                            Intrinsics.checkNotNullParameter(activity, "<this>");
                            String string = activity.getResources().getString(R.string.__res_0x7f1114fa);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String str2 = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(size)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                            C1DRD c1drd = new C1DRD();
                            C2260271DSc c2260271DSc = c1drd.LIZ;
                            c2260271DSc.LJIILL = false;
                            c2260271DSc.LIZIZ = str2;
                            c1drd.LIZ(activity.getString(R.string.__res_0x7f1114d9), new ACListenerS540S0100000_12(aLambdaS843S0100000_12, 23));
                            c1drd.LIZIZ(activity.getString(R.string.__res_0x7f111532), new ACListenerS540S0100000_12(aLambdaS537S0200000_12, 24));
                            InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(activity, 1007, c1drd);
                            interfaceC428000GjbLIZ.show();
                            ecAssetDownloadComponent.p = interfaceC428000GjbLIZ;
                        }
                        this.this$0.s0(this.$config, arrayList2, this.$listener, this.$itemEvent, arrayList);
                        return Unit.INSTANCE;
                    }
                    if (this.$downloadStatus.element == EcTaskStatus.IDLE && (((ecTask = this.$taskEvent) != null && (progress4 = ecTask.getProgress()) != null && this.this$0.j.size() == progress4.getItemDone()) || !this.$config.LJ)) {
                        C501180JeL.LIZ("[download] success");
                        this.this$0.u0();
                        EcAssetDownloadComponent ecAssetDownloadComponent2 = this.this$0;
                        C527610Kfs c527610Kfs2 = this.$config;
                        ecAssetDownloadComponent2.getClass();
                        if (c527610Kfs2.LIZJ) {
                            InterfaceC428000Gjb interfaceC428000Gjb5 = ecAssetDownloadComponent2.o;
                            if (interfaceC428000Gjb5 != null && interfaceC428000Gjb5.isShowing() && (interfaceC428000Gjb2 = ecAssetDownloadComponent2.o) != null) {
                                interfaceC428000Gjb2.dismiss();
                            }
                            CreativeStyleToastFactory.LIZJ(ecAssetDownloadComponent2.d, C739390Ssg.LIZJ(R.string.__res_0x7f1114fe));
                        }
                        InterfaceC527650Kfw interfaceC527650Kfw = this.$listener;
                        if (interfaceC527650Kfw != null) {
                            interfaceC527650Kfw.onSuccess();
                        }
                        return Unit.INSTANCE;
                    }
                    if (this.$config.LIZJ) {
                        EcTask ecTask4 = this.$taskEvent;
                        long jLongValue2 = 0;
                        if (ecTask4 != null && (progress2 = ecTask4.getProgress()) != null && (bytesTotal = progress2.getBytesTotal()) != null && bytesTotal.longValue() > 0) {
                            EcTask ecTask5 = this.$taskEvent;
                            if (ecTask5 != null && (progress3 = ecTask5.getProgress()) != null && (bytesTotal2 = progress3.getBytesTotal()) != null) {
                                jLongValue = bytesTotal2.longValue();
                            } else {
                                jLongValue = 100;
                            }
                            f = jLongValue;
                        } else {
                            f = 100.0f;
                        }
                        InterfaceC679930Qey interfaceC679930Qey = this.this$0.n;
                        if (interfaceC679930Qey != null) {
                            EcTask ecTask6 = this.$taskEvent;
                            if (ecTask6 != null && (progress = ecTask6.getProgress()) != null && (bytesDone = progress.getBytesDone()) != null) {
                                jLongValue2 = bytesDone.longValue();
                            }
                            interfaceC679930Qey.T1((int) ((jLongValue2 / f) * 100));
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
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
            EcAssetDownloadComponent ecAssetDownloadComponent = this.this$0;
            long j = ((C528790Khm) ecAssetDownloadComponent.e.getValue(ecAssetDownloadComponent, EcAssetDownloadComponent.f11196t[0])).LIZIZ;
            List<C528800Khn> list = this.$downloadList;
            EcAssetDownloadComponent ecAssetDownloadComponent2 = this.this$0;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C528800Khn c528800Khn : list) {
                C527570Kfo c527570Kfo = ecAssetDownloadComponent2.r;
                if (c527570Kfo != null) {
                    C528780Khl c528780Khl = c528800Khn.LIZ;
                    HashMap<String, String> map = c527570Kfo.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c527570Kfo.LIZ);
                    sb.append('-');
                    String str2 = null;
                    if (c528780Khl != null) {
                        str2 = c528780Khl.LIZIZ;
                    }
                    sb.append(str2);
                    String strRelease = StringBuilderCache.release(sb);
                    if (c528780Khl != null && Boolean.valueOf(c528780Khl.LJII()) != null) {
                        if (c528780Khl.LJII()) {
                            str = UGCMonitor.TYPE_VIDEO;
                        } else {
                            str = UGCMonitor.TYPE_PHOTO;
                        }
                    } else {
                        str = "unknown";
                    }
                    map.put(strRelease, str);
                }
                C528780Khl c528780Khl2 = c528800Khn.LIZ;
                Intrinsics.checkNotNull(c528780Khl2);
                arrayList.add(c528780Khl2);
            }
            CloudAlbumInnerService cloudAlbumInnerService = (CloudAlbumInnerService) this.this$0.g.getValue();
            C527610Kfs c527610Kfs = this.$config;
            File file = c527610Kfs.LJI;
            EcAssetDownloadComponent ecAssetDownloadComponent3 = this.this$0;
            Mutex mutex = ecAssetDownloadComponent3.l;
            C527570Kfo c527570Kfo2 = ecAssetDownloadComponent3.r;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(ecAssetDownloadComponent3, c527610Kfs, this.$listener, this.$downloadList, null);
            this.label = 1;
            if (cloudAlbumInnerService.LJIJ(coroutineScope, file, mutex, c527570Kfo2, j, arrayList, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
