package dmt.av.video.record;

import X.AbstractC2313591FaU;
import X.C0LAF;
import X.C1339120kqJ;
import X.C1FEY;
import X.C1G59;
import X.C2268221DjV;
import X.InterfaceC1900670zS2;
import X.InterfaceC2221041Bpb;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.property.ToolsShootCleanStorage;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.storage.constants.StorageType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "dmt.av.video.record.RecordConditionCheck__RecordConditionCheckKt$checkLowStorageAndClean$1", f = "RecordConditionCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class RecordConditionCheck__RecordConditionCheckKt$checkLowStorageAndClean$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ long $sdAvailableSizeMB;
    public final /* synthetic */ long $timeMustEnd;
    public final /* synthetic */ long $timeStartClean;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordConditionCheck__RecordConditionCheckKt$checkLowStorageAndClean$1(Activity activity, long j, long j2, long j3, Continuation<? super RecordConditionCheck__RecordConditionCheckKt$checkLowStorageAndClean$1> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.$timeMustEnd = j;
        this.$timeStartClean = j2;
        this.$sdAvailableSizeMB = j3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordConditionCheck__RecordConditionCheckKt$checkLowStorageAndClean$1(this.$activity, this.$timeMustEnd, this.$timeStartClean, this.$sdAvailableSizeMB, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        File fileLIZIZ;
        String module;
        File fileLIZIZ2;
        String module2;
        String module3;
        String module4;
        String module5;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Activity activity = this.$activity;
            long j = this.$timeMustEnd;
            try {
                List<InterfaceC2221041Bpb> storageList = StorageManagerService.LIZ().getStorageList();
                int iLIZ = ToolsShootCleanStorage.LIZ();
                ?? arrayList = 0;
                arrayList = 0;
                arrayList = 0;
                if (iLIZ != 1) {
                    if (iLIZ != 2) {
                        if (iLIZ == 3) {
                            if (storageList != null) {
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj2 : storageList) {
                                    InterfaceC2221041Bpb interfaceC2221041Bpb = (InterfaceC2221041Bpb) obj2;
                                    String string = StorageType.CACHE.toString();
                                    if (interfaceC2221041Bpb != null) {
                                        module4 = interfaceC2221041Bpb.getModule();
                                    } else {
                                        module4 = null;
                                    }
                                    if (!Intrinsics.areEqual(string, module4)) {
                                        String string2 = StorageType.RESOURCE.toString();
                                        if (interfaceC2221041Bpb != null) {
                                            module5 = interfaceC2221041Bpb.getModule();
                                        } else {
                                            module5 = null;
                                        }
                                        if (Intrinsics.areEqual(string2, module5)) {
                                        }
                                    }
                                    arrayList2.add(obj2);
                                }
                                arrayList = arrayList2;
                            }
                        } else {
                            arrayList = CollectionsKt__CollectionsKt.emptyList();
                        }
                    } else if (storageList != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : storageList) {
                            InterfaceC2221041Bpb interfaceC2221041Bpb2 = (InterfaceC2221041Bpb) obj3;
                            String string3 = StorageType.CACHE.toString();
                            if (interfaceC2221041Bpb2 != null) {
                                module2 = interfaceC2221041Bpb2.getModule();
                            } else {
                                module2 = null;
                            }
                            if (!Intrinsics.areEqual(string3, module2)) {
                                String string4 = StorageType.RESOURCE.toString();
                                if (interfaceC2221041Bpb2 != null) {
                                    module3 = interfaceC2221041Bpb2.getModule();
                                } else {
                                    module3 = null;
                                }
                                if (Intrinsics.areEqual(string4, module3)) {
                                }
                            }
                            arrayList3.add(obj3);
                        }
                        arrayList = new ArrayList();
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            InterfaceC2221041Bpb interfaceC2221041Bpb3 = (InterfaceC2221041Bpb) next;
                            if (interfaceC2221041Bpb3 != null && (fileLIZIZ2 = interfaceC2221041Bpb3.LIZIZ()) != null) {
                                InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                                String sShortVideoDir = C1FEY.LJFF;
                                Intrinsics.checkNotNullExpressionValue(sShortVideoDir, "sShortVideoDir");
                                if (!FilesKt__UtilsKt.startsWith(fileLIZIZ2, fileProvider.getFile(sShortVideoDir))) {
                                }
                            }
                            arrayList.add(next);
                        }
                    }
                } else if (storageList != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj4 : storageList) {
                        if (!(((InterfaceC2221041Bpb) obj4) instanceof AbstractC2313591FaU)) {
                            arrayList4.add(obj4);
                        }
                    }
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        InterfaceC2221041Bpb interfaceC2221041Bpb4 = (InterfaceC2221041Bpb) next2;
                        String string5 = StorageType.CACHE.toString();
                        if (interfaceC2221041Bpb4 != null) {
                            module = interfaceC2221041Bpb4.getModule();
                        } else {
                            module = null;
                        }
                        if (Intrinsics.areEqual(string5, module)) {
                            arrayList5.add(next2);
                        }
                    }
                    arrayList = new ArrayList();
                    Iterator it3 = arrayList5.iterator();
                    while (it3.hasNext()) {
                        Object next3 = it3.next();
                        InterfaceC2221041Bpb interfaceC2221041Bpb5 = (InterfaceC2221041Bpb) next3;
                        if (interfaceC2221041Bpb5 != null && (fileLIZIZ = interfaceC2221041Bpb5.LIZIZ()) != null) {
                            InterfaceC1900670zS2 fileProvider2 = C2268221DjV.LIZ().LIZ().getFileProvider();
                            String sShortVideoDir2 = C1FEY.LJFF;
                            Intrinsics.checkNotNullExpressionValue(sShortVideoDir2, "sShortVideoDir");
                            if (!FilesKt__UtilsKt.startsWith(fileLIZIZ, fileProvider2.getFile(sShortVideoDir2))) {
                            }
                        }
                        arrayList.add(next3);
                    }
                }
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                ?? r1 = StringBuilderCache.get();
                r1.append("RecordCheck checkLowStorageAndClean, clean storageList:");
                r1.append(arrayList);
                C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(r1));
                if (arrayList != 0) {
                    for (InterfaceC2221041Bpb interfaceC2221041Bpb6 : arrayList) {
                        if (Intrinsics.areEqual(ActivityStack.getPreviousActivity(), activity)) {
                            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("RecordCheck checkLowStorageAndClean, jump out record page, skip clean storage:");
                            sb.append(interfaceC2221041Bpb6);
                            C1G59.LJI(c1339120kqJ2, StringBuilderCache.release(sb));
                        } else if (System.currentTimeMillis() > j) {
                            C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("RecordCheck checkLowStorageAndClean, timeout, skip clean storage:");
                            sb2.append(interfaceC2221041Bpb6);
                            C1G59.LJI(c1339120kqJ3, StringBuilderCache.release(sb2));
                        } else {
                            C1339120kqJ c1339120kqJ4 = C1339120kqJ.LIZIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("RecordCheck checkLowStorageAndClean, clean storage:");
                            sb3.append(interfaceC2221041Bpb6);
                            C1G59.LIZJ(c1339120kqJ4, StringBuilderCache.release(sb3));
                            if (interfaceC2221041Bpb6 instanceof IStorageManagerService.StorageClearScene) {
                                ((IStorageManagerService.StorageClearScene) interfaceC2221041Bpb6).markerClearScene("RecordConditionCheck");
                            }
                            if (interfaceC2221041Bpb6 != null) {
                                interfaceC2221041Bpb6.LIZJ();
                            }
                        }
                    }
                }
            } catch (Exception e) {
                C1G59.LJIIIIZZ(C1339120kqJ.LIZIZ, "RecordCheck checkLowStorageAndClean", e);
            }
            long j2 = 1024;
            final long jLIZJ = (C0LAF.LIZJ(this.$activity) / j2) / j2;
            final long jCurrentTimeMillis = System.currentTimeMillis() - this.$timeStartClean;
            final long j3 = this.$timeMustEnd;
            final long j4 = this.$sdAvailableSizeMB;
            CreativeMonitorExperiment.LJII("tools_clean_storage", new Function1<EventMapBuilder, Unit>() { // from class: dmt.av.video.record.RecordConditionCheck__RecordConditionCheckKt$checkLowStorageAndClean$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    boolean z;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("type", "record_condition_check");
                    creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                    if (System.currentTimeMillis() > j3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    creativeMobEvent.appendParam("is_time_out", Boolean.valueOf(z));
                    creativeMobEvent.appendParam("clean_size", jLIZJ - j4);
                    creativeMobEvent.appendParam("current_storage", j4);
                    return Unit.INSTANCE;
                }
            });
            C1339120kqJ c1339120kqJ5 = C1339120kqJ.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("RecordCheck checkLowStorageAndClean end, clean cache duration:");
            sb4.append(jCurrentTimeMillis);
            sb4.append(" sdAvailableSizeMbAtEnd:");
            sb4.append(jLIZJ);
            C1G59.LIZJ(c1339120kqJ5, StringBuilderCache.release(sb4));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
