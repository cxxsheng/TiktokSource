package com.minigame.merge.miniapphost.ubasicbase.stark.download.impl;

import X.C494910JMg;
import X.C494970JMm;
import X.InterfaceC494980JMn;
import X.InterfaceC494990JMo;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapphost.ubasicbase.stark.download.base.DownloadState;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ADownloadTask implements InterfaceC494980JMn, Serializable {
    public static final C494910JMg Companion = new C494910JMg();
    public static final String TAG = ADownloadTask.class.getName();
    public final InterfaceC494990JMo adapterStark;
    public InterfaceC494980JMn callback;
    public boolean callbackStartOnce;
    public final C494970JMm dlData;
    public long downloadBeginTime;
    public long downloadDuration;
    public InterfaceC494980JMn internalCallback;
    public boolean isForce;
    public int loadedCount;
    public long loadedSize;
    public int priority;
    public ConcurrentMap<String, ADownloadTask> subTaskMap;
    public DownloadState taskState;
    public long totalSize;

    public ADownloadTask() {
        throw null;
    }

    public final void clear() {
        this.callback = null;
    }

    public void onDownloadAction(ADownloadTask aDownloadTask, String action, Object obj) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    public void onDownloadPrepare(ADownloadTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
    }

    public final InterfaceC494990JMo getAdapterStark() {
        return this.adapterStark;
    }

    public final C494970JMm getDlData() {
        return this.dlData;
    }

    public final long getDownloadDuration() {
        return this.downloadDuration;
    }

    public final int getLoadedCount() {
        return this.loadedCount;
    }

    public final long getLoadedSize() {
        return this.loadedSize;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final ConcurrentMap<String, ADownloadTask> getSubTaskMap() {
        return this.subTaskMap;
    }

    public final DownloadState getTaskState() {
        return this.taskState;
    }

    public final long getTotalSize() {
        return this.totalSize;
    }

    public final boolean isForce() {
        return this.isForce;
    }

    public final Object getArg() {
        return this.dlData.LIZJ;
    }

    public final String getDownloadType() {
        return this.dlData.LJFF;
    }

    public final Object getExtraArg() {
        return this.dlData.LIZIZ;
    }

    public final LinkedHashMap<String, String> getExtraHeaders() {
        return this.dlData.LJI;
    }

    public final String getFileName() {
        return this.dlData.LJ;
    }

    public final String getMd5() {
        return this.dlData.LIZLLL;
    }

    public final int getSubTaskCount() {
        return this.subTaskMap.size();
    }

    public final String getTaskId() {
        return this.dlData.LIZ;
    }

    public final boolean hasSubTask() {
        if (this.subTaskMap.size() > 0) {
            return true;
        }
        return false;
    }

    public final void cancel$minigame_basic_release() {
        Iterator<ADownloadTask> it = this.subTaskMap.values().iterator();
        while (it.hasNext()) {
            it.next().cancel$minigame_basic_release();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task {");
        sb.append(getTaskId());
        sb.append("} canceled");
        StringBuilderCache.release(sb);
        this.adapterStark.cancel();
    }

    public final List<String> getBackUpUrls() {
        List<String> list = this.dlData.LJII;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            int size = list.size();
            if (size <= 1) {
                return new ArrayList();
            }
            List<String> list2 = this.dlData.LJII;
            Intrinsics.checkNotNull(list2);
            return list2.subList(1, size - 1);
        }
        return new ArrayList();
    }

    public final List<String> getOtherSavePaths() {
        List<String> list = this.dlData.LJIIIIZZ;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            int size = list.size();
            if (size <= 1) {
                return new ArrayList();
            }
            List<String> list2 = this.dlData.LJIIIIZZ;
            Intrinsics.checkNotNull(list2);
            return list2.subList(1, size - 1);
        }
        return new ArrayList();
    }

    public final String getSavePath() {
        List<String> list = this.dlData.LJIIIIZZ;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (!list.isEmpty()) {
                List<String> list2 = this.dlData.LJIIIIZZ;
                Intrinsics.checkNotNull(list2);
                return list2.get(0);
            }
            return null;
        }
        return null;
    }

    public final String getUrl() {
        List<String> list = this.dlData.LJII;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (!list.isEmpty()) {
                List<String> list2 = this.dlData.LJII;
                Intrinsics.checkNotNull(list2);
                return list2.get(0);
            }
            return null;
        }
        return null;
    }

    public final void pause$minigame_basic_release() {
        Iterator<ADownloadTask> it = this.subTaskMap.values().iterator();
        while (it.hasNext()) {
            it.next().pause$minigame_basic_release();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task {");
        sb.append(getTaskId());
        sb.append("} paused");
        StringBuilderCache.release(sb);
        this.adapterStark.pause();
    }

    public final void resume$minigame_basic_release() {
        Iterator<ADownloadTask> it = this.subTaskMap.values().iterator();
        while (it.hasNext()) {
            it.next().resume$minigame_basic_release();
        }
        DownloadState downloadState = this.taskState;
        if (downloadState == DownloadState.PAUSED || downloadState == DownloadState.ERROR) {
            this.adapterStark.resume();
        }
    }

    public final void start$minigame_basic_release() {
        ThreadMethodProxy.currentThread();
        this.downloadBeginTime = System.currentTimeMillis();
        DownloadState downloadState = this.taskState;
        if (downloadState != DownloadState.IDLE && downloadState != DownloadState.ERROR) {
            if (downloadState == DownloadState.PAUSED) {
                this.adapterStark.resume();
                Iterator<ADownloadTask> it = this.subTaskMap.values().iterator();
                while (it.hasNext()) {
                    it.next().start$minigame_basic_release();
                }
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task {");
        sb.append(getTaskId());
        sb.append("} started");
        StringBuilderCache.release(sb);
        this.callbackStartOnce = false;
        this.adapterStark.LIZ(this);
        if (hasSubTask()) {
            Iterator<ADownloadTask> it2 = this.subTaskMap.values().iterator();
            while (it2.hasNext()) {
                it2.next().start$minigame_basic_release();
            }
        }
    }

    public final void setForce(boolean z) {
        this.isForce = z;
    }

    public final void setLoadedCount(int i) {
        this.loadedCount = i;
    }

    public final void setLoadedSize(long j) {
        this.loadedSize = j;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setTotalSize(long j) {
        this.totalSize = j;
    }

    public final ADownloadTask withForce(boolean z) {
        this.isForce = z;
        return this;
    }

    public final ADownloadTask withPriority(int i) {
        this.priority = i;
        return this;
    }

    public void onDownloadCancel(ADownloadTask aDownloadTask) {
        this.taskState = DownloadState.CANCELED;
    }

    public final void setCallback(InterfaceC494980JMn callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    public final void setInternalCallback(InterfaceC494980JMn callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.internalCallback = callback;
    }

    public final void setSubTaskMap(ConcurrentMap<String, ADownloadTask> concurrentMap) {
        Intrinsics.checkNotNullParameter(concurrentMap, "<set-?>");
        this.subTaskMap = concurrentMap;
    }

    public final void setTaskState(DownloadState downloadState) {
        Intrinsics.checkNotNullParameter(downloadState, "<set-?>");
        this.taskState = downloadState;
    }

    public final ADownloadTask withCallback(InterfaceC494980JMn callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        return this;
    }

    public final ADownloadTask withArg(Object arg) {
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.dlData.LIZJ = arg;
        return this;
    }

    public final ADownloadTask withExtraArg(Object arg) {
        Intrinsics.checkNotNullParameter(arg, "arg");
        this.dlData.LIZIZ = arg;
        return this;
    }

    public final ADownloadTask withExtraHeaders(LinkedHashMap<String, String> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.dlData.LJI = headers;
        return this;
    }

    public final ADownloadTask withMd5(String md5) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.dlData.LIZLLL = md5;
        return this;
    }

    public final ADownloadTask withType(String dlType) {
        Intrinsics.checkNotNullParameter(dlType, "dlType");
        C494970JMm c494970JMm = this.dlData;
        c494970JMm.getClass();
        c494970JMm.LJFF = dlType;
        return this;
    }

    public final boolean LIZ(ADownloadTask aDownloadTask) {
        if (aDownloadTask.getTaskId() == getTaskId()) {
            return false;
        }
        return this.subTaskMap.containsKey(aDownloadTask.getTaskId());
    }

    public final ADownloadTask withSubTask(ADownloadTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        task.withCallback(this);
        this.subTaskMap.put(task.getTaskId(), task);
        return this;
    }

    @Override // X.InterfaceC494980JMn
    public void onDownloadStart(ADownloadTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (LIZ(task) && !this.callbackStartOnce) {
            this.callbackStartOnce = true;
            this.taskState = DownloadState.DOWNLOADING;
            InterfaceC494980JMn interfaceC494980JMn = this.callback;
            if (interfaceC494980JMn != null) {
                Intrinsics.checkNotNull(interfaceC494980JMn);
                interfaceC494980JMn.onDownloadStart(this);
            }
            InterfaceC494980JMn interfaceC494980JMn2 = this.internalCallback;
            if (interfaceC494980JMn2 != null) {
                Intrinsics.checkNotNull(interfaceC494980JMn2);
                interfaceC494980JMn2.onDownloadStart(this);
                return;
            }
            return;
        }
        this.taskState = DownloadState.DOWNLOADING;
        InterfaceC494980JMn interfaceC494980JMn3 = this.callback;
        if (interfaceC494980JMn3 != null) {
            Intrinsics.checkNotNull(interfaceC494980JMn3);
            interfaceC494980JMn3.onDownloadStart(this);
        }
        InterfaceC494980JMn interfaceC494980JMn4 = this.internalCallback;
        if (interfaceC494980JMn4 != null) {
            Intrinsics.checkNotNull(interfaceC494980JMn4);
            interfaceC494980JMn4.onDownloadStart(this);
        }
    }

    @Override // X.InterfaceC494980JMn
    public void onDownloadSuccess(ADownloadTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (LIZ(task)) {
            this.loadedCount++;
            Iterator<ADownloadTask> it = this.subTaskMap.values().iterator();
            while (it.hasNext()) {
                if (it.next().taskState != DownloadState.DOWNLOADED) {
                    return;
                }
            }
        } else {
            this.downloadDuration = System.currentTimeMillis() - this.downloadBeginTime;
        }
        this.taskState = DownloadState.DOWNLOADED;
        InterfaceC494980JMn interfaceC494980JMn = this.callback;
        if (interfaceC494980JMn != null) {
            Intrinsics.checkNotNull(interfaceC494980JMn);
            interfaceC494980JMn.onDownloadSuccess(this);
        }
        InterfaceC494980JMn interfaceC494980JMn2 = this.internalCallback;
        if (interfaceC494980JMn2 != null) {
            Intrinsics.checkNotNull(interfaceC494980JMn2);
            interfaceC494980JMn2.onDownloadSuccess(this);
        }
    }

    public final ADownloadTask withArgs(Object arg, Object extraData) {
        Intrinsics.checkNotNullParameter(arg, "arg");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        C494970JMm c494970JMm = this.dlData;
        c494970JMm.LIZJ = arg;
        c494970JMm.LIZIZ = arg;
        return this;
    }

    @Override // X.InterfaceC494980JMn
    public void onDownloadError(ADownloadTask aDownloadTask, int i, String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.taskState = DownloadState.ERROR;
        this.downloadDuration = System.currentTimeMillis() - this.downloadBeginTime;
        InterfaceC494980JMn interfaceC494980JMn = this.callback;
        if (interfaceC494980JMn != null) {
            Intrinsics.checkNotNull(interfaceC494980JMn);
            interfaceC494980JMn.onDownloadError(this, i, errMsg);
        }
        InterfaceC494980JMn interfaceC494980JMn2 = this.internalCallback;
        if (interfaceC494980JMn2 != null) {
            Intrinsics.checkNotNull(interfaceC494980JMn2);
            interfaceC494980JMn2.onDownloadError(this, i, errMsg);
        }
        if (hasSubTask()) {
            for (ADownloadTask aDownloadTask2 : this.subTaskMap.values()) {
                if (aDownloadTask2.taskState == DownloadState.DOWNLOADING) {
                    aDownloadTask2.taskState = DownloadState.ERROR;
                }
            }
        }
    }

    @Override // X.InterfaceC494980JMn
    public void onDownloadPaused(ADownloadTask aDownloadTask, long j, long j2) {
        if (aDownloadTask != null && LIZ(aDownloadTask)) {
            Iterator<ADownloadTask> it = this.subTaskMap.values().iterator();
            while (it.hasNext()) {
                if (it.next().taskState != DownloadState.PAUSED) {
                    return;
                }
            }
            this.taskState = DownloadState.PAUSED;
            long j3 = 0;
            long j4 = 0;
            for (ADownloadTask aDownloadTask2 : this.subTaskMap.values()) {
                j3 += (int) aDownloadTask2.loadedSize;
                j4 += (int) aDownloadTask2.totalSize;
            }
            InterfaceC494980JMn interfaceC494980JMn = this.callback;
            if (interfaceC494980JMn != null) {
                Intrinsics.checkNotNull(interfaceC494980JMn);
                interfaceC494980JMn.onDownloadPaused(this, j3, j4);
            }
            InterfaceC494980JMn interfaceC494980JMn2 = this.internalCallback;
            if (interfaceC494980JMn2 != null) {
                Intrinsics.checkNotNull(interfaceC494980JMn2);
                interfaceC494980JMn2.onDownloadPaused(this, j3, j4);
                return;
            }
            return;
        }
        this.taskState = DownloadState.PAUSED;
        InterfaceC494980JMn interfaceC494980JMn3 = this.callback;
        if (interfaceC494980JMn3 != null) {
            Intrinsics.checkNotNull(interfaceC494980JMn3);
            interfaceC494980JMn3.onDownloadPaused(this, j, j2);
        }
        InterfaceC494980JMn interfaceC494980JMn4 = this.internalCallback;
        if (interfaceC494980JMn4 != null) {
            Intrinsics.checkNotNull(interfaceC494980JMn4);
            interfaceC494980JMn4.onDownloadPaused(this, j, j2);
        }
    }

    @Override // X.InterfaceC494980JMn
    public void onDownloadProgress(ADownloadTask task, long j, long j2) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (LIZ(task)) {
            long j3 = 0;
            long j4 = 0;
            for (ADownloadTask aDownloadTask : this.subTaskMap.values()) {
                j3 += aDownloadTask.loadedSize;
                j4 += aDownloadTask.totalSize;
            }
            this.loadedSize = j3;
            this.totalSize = j4;
            InterfaceC494980JMn interfaceC494980JMn = this.callback;
            if (interfaceC494980JMn != null) {
                interfaceC494980JMn.onDownloadProgress(this, j3, j4);
            }
            InterfaceC494980JMn interfaceC494980JMn2 = this.internalCallback;
            if (interfaceC494980JMn2 != null) {
                interfaceC494980JMn2.onDownloadProgress(this, j3, j4);
                return;
            }
            return;
        }
        this.loadedSize = j;
        this.totalSize = j2;
        InterfaceC494980JMn interfaceC494980JMn3 = this.callback;
        if (interfaceC494980JMn3 != null) {
            interfaceC494980JMn3.onDownloadProgress(this, j, j2);
        }
        InterfaceC494980JMn interfaceC494980JMn4 = this.internalCallback;
        if (interfaceC494980JMn4 != null) {
            interfaceC494980JMn4.onDownloadProgress(this, j, j2);
        }
    }

    public ADownloadTask(InterfaceC494990JMo interfaceC494990JMo, String str, String str2, String str3, List list, List list2, DefaultConstructorMarker defaultConstructorMarker) {
        this.adapterStark = interfaceC494990JMo;
        DownloadState downloadState = DownloadState.IDLE;
        this.taskState = downloadState;
        this.subTaskMap = new ConcurrentHashMap();
        this.taskState = downloadState;
        this.dlData = new C494970JMm(str, str2, str3, list, list2);
    }
}
