package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.AbstractC753930Tb2;
import X.C0LAF;
import X.C0R93;
import X.C0T42;
import X.C0T7L;
import X.C0TZ9;
import X.C0TZX;
import X.C1FEY;
import X.C2268221DjV;
import X.C744950T3y;
import X.C751810TUi;
import X.InterfaceC1900670zS2;
import X.InterfaceC2221041Bpb;
import android.app.Application;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$MixedMaterialsAutoClearCachePlanSwitch;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptTestManager;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes11.dex */
public final class AutoClearCacheTask extends AbstractC753930Tb2 {
    public static final C0TZ9 b = new Object() { // from class: X.0TZ9
    };
    public static final LruCache<String, Long> c = new LruCache<>(50);
    public final C751810TUi a = new C751810TUi("AutoClearCacheTask");

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        long jLongValue;
        File[] fileArrListFiles;
        Unit unit;
        File fileLIZIZ;
        String module;
        Object next;
        int originBitrate;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            if (next2 instanceof C0TZX) {
                if (next2 != null) {
                    C0TZX c0tzx = (C0TZX) next2;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next3 = it2.next();
                        if (next3 instanceof C744950T3y) {
                            if (next3 != null) {
                                C744950T3y c744950T3y = (C744950T3y) next3;
                                int i = c0tzx.LJIIJJI;
                                Lazy lazy = InfiniPublishExpOptExperiments$MixedMaterialsAutoClearCachePlanSwitch.LIZ;
                                if (i == 0) {
                                    this.a.LIZIZ("ab close");
                                    ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, true);
                                    return;
                                }
                                boolean zBooleanValue = ((Boolean) InfiniPublishExpOptTestManager.TestAutoClearCacheSpanSwitch.LIZ.getValue()).booleanValue();
                                C0TZ9 c0tz9 = b;
                                String creationId = c744950T3y.LIZ.getEditContextModel().getCreationId();
                                if (creationId == null) {
                                    creationId = UUID.randomUUID().toString();
                                    Intrinsics.checkNotNullExpressionValue(creationId, "toString(...)");
                                }
                                int i2 = c0tzx.LJIIJJI;
                                synchronized (c0tz9) {
                                    LruCache<String, Long> lruCache = c;
                                    Long l = lruCache.get(creationId);
                                    if (l != null) {
                                        jLongValue = l.longValue();
                                    } else {
                                        jLongValue = 0;
                                    }
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    if (zBooleanValue) {
                                        jLongValue = 0;
                                    }
                                    if (jCurrentTimeMillis - jLongValue <= TimeUnit.MINUTES.toMillis(i2)) {
                                        this.a.LIZIZ("span check failed");
                                        ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, true);
                                        return;
                                    }
                                    lruCache.put(creationId, Long.valueOf(jCurrentTimeMillis));
                                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                    int i3 = c0tzx.LJIIJJI;
                                    if (i3 == 2 || i3 == 3) {
                                        this.a.LIZIZ("clear inner");
                                        booleanRef.element = true;
                                        String creationId2 = c744950T3y.LIZ.getEditContextModel().getCreationId();
                                        if (creationId2 != null && creationId2.length() > 0) {
                                            try {
                                                Intrinsics.checkNotNullParameter(creationId2, "creationId");
                                                for (String str : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{C2268221DjV.LIZ().LJJIIJ().LJIIL(creationId2), C2268221DjV.LIZ().LJJIIJ().LJJJ(creationId2)})) {
                                                    this.a.LIZIZ("clear inner dir: " + str);
                                                    File file = new File(str);
                                                    if (file.exists() && (fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: X.0TZ8
                                                        @Override // java.io.FilenameFilter
                                                        public final boolean accept(File file2, String fileName) {
                                                            Intrinsics.checkNotNull(fileName);
                                                            Intrinsics.checkNotNullParameter(fileName, "fileName");
                                                            if (!StringsKt__StringsJVMKt.startsWith$default(fileName, "synthesis_", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(fileName, "parallel_upload_synthesis_", false, 2, null)) {
                                                                return false;
                                                            }
                                                            return true;
                                                        }
                                                    })) != null) {
                                                        for (File file2 : fileArrListFiles) {
                                                            this.a.LIZIZ("clear inner file: " + file2.getName());
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                                        }
                                                    }
                                                }
                                                Result.m1866constructorimpl(Unit.INSTANCE);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.inf.tas.com.aut19", "cleinncac2", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }
                                    }
                                    final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                                    int i4 = c0tzx.LJIIJJI;
                                    Lazy lazy2 = InfiniPublishExpOptExperiments$MixedMaterialsAutoClearCachePlanSwitch.LIZ;
                                    if (i4 == 1 || i4 == 3) {
                                        long j = 0;
                                        for (InfiniPackData infiniPackData : c744950T3y.LIZ.getEditorData().getPackData()) {
                                            int i5 = C0T7L.LIZ[infiniPackData.getMode().ordinal()];
                                            if (i5 != 1 && i5 != 2) {
                                                C751810TUi c751810TUi = this.a;
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(infiniPackData.getUuid());
                                                sb.append(" image size ");
                                                sb.append(Config.DEFAULT_MAX_FILE_LENGTH);
                                                c751810TUi.LIZIZ(StringBuilderCache.release(sb));
                                                j += Config.DEFAULT_MAX_FILE_LENGTH;
                                            } else {
                                                int iLIZJ = InfiniPackDataReviewerExtKt.LIZJ(infiniPackData);
                                                Iterator<T> it3 = infiniPackData.getOriginDataList().iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        if (((InfiniClipOriginalData) next).getOriginBitrate() > 0) {
                                                            break;
                                                        }
                                                    } else {
                                                        next = null;
                                                        break;
                                                    }
                                                }
                                                InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) next;
                                                if (infiniClipOriginalData != null) {
                                                    originBitrate = infiniClipOriginalData.getOriginBitrate();
                                                } else {
                                                    originBitrate = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                                                }
                                                int i6 = (((iLIZJ / 1000) * originBitrate) / 8) * 1024;
                                                C751810TUi c751810TUi2 = this.a;
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append(infiniPackData.getUuid());
                                                sb2.append(" video size ");
                                                sb2.append(i6);
                                                c751810TUi2.LIZIZ(StringBuilderCache.release(sb2));
                                                j += i6;
                                            }
                                        }
                                        C751810TUi c751810TUi3 = this.a;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("total needSize=");
                                        sb3.append(j);
                                        c751810TUi3.LIZIZ(StringBuilderCache.release(sb3));
                                        Application applicationLIZIZ = C2268221DjV.LIZIZ();
                                        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                                        long jMin = Math.min(C0LAF.LIZJ(applicationLIZIZ), Long.MAX_VALUE);
                                        if (zBooleanValue) {
                                            j = jMin * 2;
                                        }
                                        C751810TUi c751810TUi4 = this.a;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("clear outer needSize:");
                                        sb4.append(j);
                                        sb4.append(" availableSize:");
                                        sb4.append(jMin);
                                        c751810TUi4.LIZIZ(StringBuilderCache.release(sb4));
                                        if (j > jMin) {
                                            booleanRef2.element = true;
                                            try {
                                                List<InterfaceC2221041Bpb> storageList = StorageManagerService.LIZ().getStorageList();
                                                if (storageList != null) {
                                                    ArrayList arrayList = new ArrayList();
                                                    for (Object obj : storageList) {
                                                        InterfaceC2221041Bpb interfaceC2221041Bpb = (InterfaceC2221041Bpb) obj;
                                                        if (interfaceC2221041Bpb != null) {
                                                            module = interfaceC2221041Bpb.getModule();
                                                        } else {
                                                            module = null;
                                                        }
                                                        if (Intrinsics.areEqual("CACHE", module)) {
                                                            arrayList.add(obj);
                                                        }
                                                    }
                                                    ArrayList arrayList2 = new ArrayList();
                                                    Iterator it4 = arrayList.iterator();
                                                    while (it4.hasNext()) {
                                                        Object next4 = it4.next();
                                                        InterfaceC2221041Bpb interfaceC2221041Bpb2 = (InterfaceC2221041Bpb) next4;
                                                        if (interfaceC2221041Bpb2 != null && (fileLIZIZ = interfaceC2221041Bpb2.LIZIZ()) != null) {
                                                            InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
                                                            String sShortVideoDir = C1FEY.LJFF;
                                                            Intrinsics.checkNotNullExpressionValue(sShortVideoDir, "sShortVideoDir");
                                                            if (!FilesKt__UtilsKt.startsWith(fileLIZIZ, fileProvider.getFile(sShortVideoDir))) {
                                                            }
                                                        }
                                                        arrayList2.add(next4);
                                                    }
                                                    Iterator it5 = arrayList2.iterator();
                                                    while (it5.hasNext()) {
                                                        InterfaceC2221041Bpb interfaceC2221041Bpb3 = (InterfaceC2221041Bpb) it5.next();
                                                        if (interfaceC2221041Bpb3 instanceof IStorageManagerService.StorageClearScene) {
                                                            ((IStorageManagerService.StorageClearScene) interfaceC2221041Bpb3).markerClearScene("PublishClearCacheTask");
                                                        }
                                                        if (interfaceC2221041Bpb3 != null) {
                                                            interfaceC2221041Bpb3.LIZJ();
                                                        }
                                                    }
                                                    unit = Unit.INSTANCE;
                                                } else {
                                                    unit = null;
                                                }
                                                Result.m1866constructorimpl(unit);
                                            } catch (Throwable th2) {
                                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.wa.inf.tas.com.aut19", "cle1out1cac2", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                                            }
                                        }
                                    }
                                    CreativeMonitorExperiment.LJII("auto_clear_cache_task", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.AutoClearCacheTask$run$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                                            EventMapBuilder creativeMobEvent = eventMapBuilder;
                                            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                                            creativeMobEvent.appendParam("clear_outer", booleanRef2.element ? 1 : 0);
                                            creativeMobEvent.appendParam("clear_inner", booleanRef.element ? 1 : 0);
                                            return Unit.INSTANCE;
                                        }
                                    });
                                    ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, false);
                                    return;
                                }
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.CreationDataContainer");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.infini.InfiniMixedMaterialsPublisher.PublisherConfig");
    }
}
