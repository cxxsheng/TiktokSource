package com.ss.android.ugc.aweme.album.repo;

import X.C1868270ybm;
import X.C1G59;
import X.C418110GKw;
import X.C678060Qbx;
import X.C678130Qc4;
import X.C678150Qc6;
import X.InterfaceC678110Qc2;
import Y.AConsumerS103S0100000_16;
import android.content.Context;
import android.os.SystemClock;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.mediachoose.data.MediaRepository;
import com.ss.android.ugc.aweme.album.repo.OldMediaRepoManager;
import com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS67S0201000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class OldMediaRepoManager {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(100));
    public final String LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath();

    public final Context LIZ() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Context) value;
    }

    public static void LIZIZ(OldMediaRepoManager oldMediaRepoManager, int i, int i2, C678060Qbx c678060Qbx, C678130Qc4 c678130Qc4) {
        oldMediaRepoManager.getClass();
        C1868270ybm.LIZJ.LJII(new RuntimeException("loadMediaForAB"));
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraChooseFragment MediaManager loadMediaForAB mediaCacheType: ");
        sb.append(3);
        sb.append(" pageSize: ");
        sb.append(i);
        sb.append(" page: ");
        sb.append(i2);
        sb.append(" pageCallBack: ");
        sb.append(true);
        C1G59.LJIILIIL(c418110GKw, StringBuilderCache.release(sb));
        MediaRepository value = MediaRepository.e.getValue();
        C678150Qc6 c678150Qc6 = new C678150Qc6(3, i, i2);
        Intrinsics.checkNotNull(c678130Qc4);
        value.LJJ(c678150Qc6, c678130Qc4, false).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS489S0200000_16(c678060Qbx, c678130Qc4, 36), 2), new AConsumerS103S0100000_16((Function1) new ALambdaS67S0201000_16(c678060Qbx, 3, c678130Qc4, 0), 2));
    }

    public final void LIZJ(final int i, final int i2, final int i3, final boolean z, final boolean z2, final InterfaceC678110Qc2 interfaceC678110Qc2, final int i4) {
        final long jUptimeMillis = SystemClock.uptimeMillis();
        SettingsManager.getInstance().getBooleanValue("enable_query_media_read_count_opt", true);
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call real LoadMedia scene:");
        sb.append(i4);
        c1868270ybm.LJIIJJI("MediaManager", StringBuilderCache.release(sb));
        c1868270ybm.LJII(new RuntimeException("realLoadMedia"));
        Task.call(new Callable() { // from class: X.0RYF
            @Override // java.util.concurrent.Callable
            public final Object call() {
                boolean z3;
                List listLJFF;
                System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                C0RYG c0ryg = new C0RYG(null, 0L, 0L, null, null, null, false, false, 1023);
                final boolean zLIZ = C019L.LIZ();
                final OldMediaRepoManager oldMediaRepoManager = this;
                c0ryg.LJIIIZ = new InterfaceC567700M8f() { // from class: X.0M8c
                    @Override // X.InterfaceC567700M8f
                    public final boolean LIZ(MediaModel mediaModel) {
                        String fileLocalUriPath;
                        String str;
                        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
                        if (zLIZ) {
                            OldMediaRepoManager oldMediaRepoManager2 = oldMediaRepoManager;
                            oldMediaRepoManager2.getClass();
                            if (FileAdapterUtils.LJIJJLI(mediaModel.getFileLocalUriPath())) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(oldMediaRepoManager2.LIZIZ);
                                sb2.append(File.separator);
                                sb2.append(mediaModel.getRelativePath());
                                sb2.append(mediaModel.getFileName());
                                fileLocalUriPath = StringBuilderCache.release(sb2);
                                str = "toString(...)";
                            } else {
                                fileLocalUriPath = mediaModel.getFileLocalUriPath();
                                str = "getFileLocalUriPath(...)";
                            }
                            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, str);
                            boolean zExists = new File(fileLocalUriPath).exists();
                            if (!zExists && !(zExists = FileUtils.LIZJ(mediaModel.getFileLocalUriPath()))) {
                                CreativeMonitorExperiment.LJII("event_album_query_file_not_exist_hit", new ALambdaS138S1100000_13(mediaModel, fileLocalUriPath, 2));
                            }
                            return !zExists;
                        }
                        return false;
                    }
                };
                boolean z4 = true;
                if (z && C019O.LIZ()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i5 = i;
                if (1 == i5) {
                    c0ryg.LJI = z2;
                    c0ryg.LJII = z3;
                    c0ryg.LJIIIIZZ = true;
                    MediaQueryBusinessManager.LIZIZ.getClass();
                    arrayList.addAll(C677870Qbe.LIZ().LIZ(this.LIZ(), i2, i3, c0ryg, i4));
                } else {
                    if (4 == i5) {
                        MediaQueryBusinessManager.LIZIZ.getClass();
                        arrayList.addAll(C677870Qbe.LIZ().LIZIZ(this.LIZ(), i2, i3, c0ryg, i4));
                        return arrayList;
                    }
                    if (3 == i5) {
                        c0ryg.LJI = z2;
                        c0ryg.LJII = z3;
                        MediaQueryBusinessManager.LIZIZ.getClass();
                        arrayList.addAll(C677870Qbe.LIZ().LIZ(this.LIZ(), i2, i3, c0ryg, i4));
                        return arrayList;
                    }
                    if (2 == i5) {
                        MediaQueryBusinessManager.LIZIZ.getClass();
                        MediaQueryBusinessManager mediaQueryBusinessManagerLIZ = C677870Qbe.LIZ();
                        Context context = this.LIZ();
                        int i6 = i2;
                        int i7 = i3;
                        int i8 = i4;
                        mediaQueryBusinessManagerLIZ.getClass();
                        Intrinsics.checkNotNullParameter(context, "context");
                        mediaQueryBusinessManagerLIZ.LIZJ(i8, 3);
                        new ArrayList();
                        C0RYH c0ryhLJIIIZ = C703580Rc1.LJIIIZ(c0ryg, i7, i6);
                        String str = c0ryhLJIIIZ.LIZJ;
                        if (str != null && str.length() != 0) {
                            z4 = false;
                        }
                        String[] strArr = null;
                        String strLIZ = "mime_type like ?";
                        if (!z4) {
                            String str2 = c0ryhLJIIIZ.LIZJ;
                            if (str2 != null) {
                                strLIZ = C0RYJ.LIZ(str2, "mime_type like ?");
                            } else {
                                strLIZ = null;
                            }
                        }
                        c0ryhLJIIIZ.LIZJ = strLIZ;
                        c0ryhLJIIIZ.LIZLLL.add("%gif%");
                        if (c0ryhLJIIIZ.LIZLLL.size() > 0) {
                            strArr = (String[]) c0ryhLJIIIZ.LIZLLL.toArray(new String[0]);
                        }
                        if (i6 == -1) {
                            if (FileAdapterUtils.LJIL()) {
                                listLJFF = C703580Rc1.LJI(context, c0ryhLJIIIZ.LIZJ, strArr, c0ryhLJIIIZ.LIZ, -1, -1, c0ryg);
                            } else {
                                listLJFF = C703580Rc1.LJFF(context, c0ryhLJIIIZ.LIZJ, strArr, c0ryhLJIIIZ.LIZ, c0ryg);
                            }
                        } else if (FileAdapterUtils.LJIL()) {
                            listLJFF = C703580Rc1.LJI(context, c0ryhLJIIIZ.LIZJ, strArr, c0ryhLJIIIZ.LIZ, i6, i7 * i6, c0ryg);
                        } else {
                            String str3 = c0ryhLJIIIZ.LIZJ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(c0ryhLJIIIZ.LIZ);
                            sb2.append(c0ryhLJIIIZ.LIZIZ);
                            listLJFF = C703580Rc1.LJFF(context, str3, strArr, StringBuilderCache.release(sb2), c0ryg);
                        }
                        arrayList.addAll(listLJFF);
                        return arrayList;
                    }
                    if (i5 == 0) {
                        c0ryg.LJI = z2;
                        c0ryg.LJII = z3;
                        c0ryg.LJIIIIZZ = true;
                        MediaQueryBusinessManager.LIZIZ.getClass();
                        List<MediaModel> listLIZ = C677870Qbe.LIZ().LIZ(this.LIZ(), i2, i3, c0ryg, i4);
                        arrayList.addAll(C677870Qbe.LIZ().LIZIZ(this.LIZ(), i2, i3, null, i4));
                        arrayList.addAll(listLIZ);
                        CollectionsKt__MutableCollectionsJVMKt.sort(arrayList);
                        return arrayList;
                    }
                    if (5 == i5) {
                        c0ryg.LJI = z2;
                        c0ryg.LJII = z3;
                        MediaQueryBusinessManager.LIZIZ.getClass();
                        arrayList.addAll(C677870Qbe.LIZ().LIZ(this.LIZ(), i2, i3, c0ryg, i4));
                        return arrayList;
                    }
                }
                return arrayList;
            }
        }, ThreadPoolHelper.getIOExecutor()).continueWith(new Continuation() { // from class: X.0Qc3
            @Override // bolts.Continuation
            public final Object then(Task task) {
                boolean z3;
                Intrinsics.checkNotNullParameter(task, "task");
                C418110GKw c418110GKw = C418110GKw.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CameraChooseFragment MediaManager task cancel: ");
                sb2.append(task.isCancelled());
                sb2.append(" fault: ");
                sb2.append(task.isFaulted());
                sb2.append(" pageCallBack: ");
                if (interfaceC678110Qc2 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                sb2.append(z3);
                sb2.append(" queryScene: ");
                sb2.append(i4);
                sb2.append(' ');
                C1G59.LJIILIIL(c418110GKw, StringBuilderCache.release(sb2));
                if (!task.isCancelled() && !task.isFaulted()) {
                    C0QMR.LIZ(i, null, true, ((List) task.getResult()).size(), Long.valueOf(jUptimeMillis));
                    InterfaceC678110Qc2 interfaceC678110Qc22 = interfaceC678110Qc2;
                    if (interfaceC678110Qc22 != null) {
                        interfaceC678110Qc22.LJJZZIII(true, i, (List) task.getResult(), C678130Qc4.LIZ);
                    }
                } else {
                    if (task.isFaulted()) {
                        C0QMR.LIZ(i, task.getError(), false, ((List) task.getResult()).size(), Long.valueOf(jUptimeMillis));
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("CameraChooseFragment MediaManager task error: ");
                    sb3.append(task.getError());
                    C1G59.LJIILIIL(c418110GKw, StringBuilderCache.release(sb3));
                    InterfaceC678110Qc2 interfaceC678110Qc23 = interfaceC678110Qc2;
                    if (interfaceC678110Qc23 != null) {
                        interfaceC678110Qc23.LJJZZIII(false, i, null, C678130Qc4.LIZ);
                        return null;
                    }
                }
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
