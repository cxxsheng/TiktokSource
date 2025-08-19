package com.tt.miniapp.process.manager.base;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class ProcessCreateInfo {
    public static final Companion Companion = new Companion();
    public final int childCount;
    public final int childId;
    public final int mainId;
    public final int processIndex;
    public final long startTs;

    @JvmStatic
    public static final ProcessCreateInfo create(int i, long j, int i2, int i3) {
        return Companion.create(i, j, i2, i3);
    }

    @JvmStatic
    public static final ProcessCreateInfo create(int i, long j, int i2, int i3, int i4) {
        return Companion.create(i, j, i2, i3, i4);
    }

    @JvmStatic
    public static final ProcessCreateInfo toFileName(String str) {
        return Companion.toFileName(str);
    }

    public final String toFileName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process_");
        sb.append(this.mainId);
        sb.append('_');
        sb.append(this.startTs);
        sb.append('_');
        sb.append(this.childId);
        sb.append('_');
        sb.append(this.childCount);
        sb.append('_');
        sb.append(this.processIndex);
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        @JvmStatic
        public final ProcessCreateInfo toFileName(String fileName) {
            int i;
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            if (!StringsKt__StringsJVMKt.startsWith$default(fileName, "process", false, 2, null)) {
                return null;
            }
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) fileName, new String[]{"_"}, false, 0, 6, (Object) null);
            if (!listSplit$default.isEmpty() && listSplit$default.size() == 6) {
                try {
                    int i2 = Integer.parseInt((String) listSplit$default.get(1));
                    long j = Long.parseLong((String) listSplit$default.get(2));
                    int i3 = Integer.parseInt((String) listSplit$default.get(3));
                    int i4 = Integer.parseInt((String) listSplit$default.get(4));
                    if (listSplit$default.size() == 6) {
                        i = Integer.parseInt((String) listSplit$default.get(5));
                    } else {
                        i = 0;
                    }
                    return new ProcessCreateInfo(i2, j, i3, i4, i);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.pro3.man.ba.pro176", "tfina", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e("ProcessManager", "ProcessCreateInfo err:", th);
                    return null;
                }
            }
            BdpLogger.e("ProcessManager", "ProcessCreateInfo fileName err:", fileName);
            return null;
        }

        @JvmStatic
        public final ProcessCreateInfo create(int i, long j, int i2, int i3) {
            return create(i, j, i2, i3, 0);
        }

        @JvmStatic
        public final ProcessCreateInfo create(int i, long j, int i2, int i3, int i4) {
            return new ProcessCreateInfo(i, j, i2, i3, i4);
        }
    }

    public ProcessCreateInfo(int i, long j, int i2, int i3, int i4) {
        this.mainId = i;
        this.startTs = j;
        this.childId = i2;
        this.childCount = i3;
        this.processIndex = i4;
    }
}
