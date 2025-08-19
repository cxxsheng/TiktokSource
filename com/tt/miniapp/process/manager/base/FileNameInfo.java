package com.tt.miniapp.process.manager.base;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.process.manager.base.LaunchStatus;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class FileNameInfo {
    public static final Companion Companion = new Companion();
    public final long activeRt;
    public final Integer activityId;
    public final String appId;
    public final int indexId;
    public final boolean isForeground;
    public final int mainId;
    public final Integer processId;
    public final LaunchStatus status;
    public final String uniqueId;
    public final long versionCode;

    @JvmStatic
    public static final FileNameInfo create(int i, int i2, String str, LaunchStatus launchStatus, boolean z, long j, long j2, Integer num, Integer num2, String str2) {
        return Companion.create(i, i2, str, launchStatus, z, j, j2, num, num2, str2);
    }

    @JvmStatic
    public static final FileNameInfo toFileName(String str) {
        return Companion.toFileName(str);
    }

    public final String toFileName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.indexId);
        sb.append('_');
        sb.append(this.mainId);
        sb.append('_');
        sb.append(this.appId);
        sb.append('_');
        sb.append(this.status.name);
        sb.append('_');
        sb.append(this.processId);
        sb.append('_');
        sb.append(this.activityId);
        sb.append('_');
        sb.append(this.uniqueId);
        sb.append('_');
        sb.append(this.versionCode);
        sb.append('_');
        sb.append(this.isForeground);
        sb.append('_');
        sb.append(this.activeRt);
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        @JvmStatic
        public final FileNameInfo toFileName(String fileName) {
            Integer numValueOf;
            Integer numValueOf2;
            String str;
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) fileName, new String[]{"_"}, false, 0, 6, (Object) null);
            if (!listSplit$default.isEmpty() && listSplit$default.size() == 10) {
                try {
                    int i = Integer.parseInt((String) listSplit$default.get(0));
                    int i2 = Integer.parseInt((String) listSplit$default.get(1));
                    String str2 = (String) listSplit$default.get(2);
                    LaunchStatus launchStatus = LaunchStatus.Companion.toLaunchStatus((String) listSplit$default.get(3));
                    if (launchStatus == null) {
                        return null;
                    }
                    if (launchStatus.compareTo(LaunchStatus.Env.INSTANCE) >= 0) {
                        if (Intrinsics.areEqual(listSplit$default.get(4), "null")) {
                            BdpLogger.e("ProcessManager", "splitFileName status err:", launchStatus, "filename:", fileName);
                            return null;
                        }
                        numValueOf = Integer.valueOf(Integer.parseInt((String) listSplit$default.get(4)));
                    } else {
                        numValueOf = null;
                    }
                    if (!Intrinsics.areEqual(listSplit$default.get(5), "null")) {
                        numValueOf2 = Integer.valueOf(Integer.parseInt((String) listSplit$default.get(5)));
                    } else {
                        numValueOf2 = null;
                    }
                    if (!Intrinsics.areEqual(listSplit$default.get(6), "null")) {
                        str = (String) listSplit$default.get(6);
                    } else {
                        str = null;
                    }
                    return new FileNameInfo(i, i2, str2, launchStatus, Boolean.parseBoolean((String) listSplit$default.get(8)), Long.parseLong((String) listSplit$default.get(7)), Long.parseLong((String) listSplit$default.get(9)), numValueOf, numValueOf2, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.pro3.man.ba.fil43", "tfina", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e("ProcessManager", "splitFileName err:", th);
                    return null;
                }
            }
            BdpLogger.e("ProcessManager", "splitFileName fileName err:", fileName);
            return null;
        }

        @JvmStatic
        public final FileNameInfo create(int i, int i2, String appId, LaunchStatus status, boolean z, long j, long j2, Integer num, Integer num2, String str) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(status, "status");
            if (status.compareTo(LaunchStatus.Env.INSTANCE) >= 0 && num == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FileNameInfo processId(");
                sb.append(num);
                sb.append(") must not be null");
                throw new Exception(StringBuilderCache.release(sb));
            }
            return new FileNameInfo(i, i2, appId, status, z, j, j2, num, num2, str);
        }
    }

    public FileNameInfo(int i, int i2, String str, LaunchStatus launchStatus, boolean z, long j, long j2, Integer num, Integer num2, String str2) {
        this.indexId = i;
        this.mainId = i2;
        this.appId = str;
        this.status = launchStatus;
        this.isForeground = z;
        this.versionCode = j;
        this.activeRt = j2;
        this.processId = num;
        this.activityId = num2;
        this.uniqueId = str2;
    }
}
