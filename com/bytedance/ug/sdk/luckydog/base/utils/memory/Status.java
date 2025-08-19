package com.bytedance.ug.sdk.luckydog.base.utils.memory;

import X.C1260020imj;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.base.utils.memory.Status;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;

/* loaded from: classes21.dex */
public final class Status extends ProcFile {
    public static final Parcelable.Creator<Status> CREATOR = new Parcelable.Creator<Status>() { // from class: X.0imj
        @Override // android.os.Parcelable.Creator
        public final Status[] newArray(int i) {
            return new Status[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Status createFromParcel(Parcel parcel) {
            return new Status(parcel, null);
        }
    };

    public Status() {
        throw null;
    }

    public int getGid() {
        try {
            return Integer.parseInt(getValue("Gid").split("\\s+")[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ba.ut.mem.Status", "ggid", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    public int getUid() {
        try {
            return Integer.parseInt(getValue("Uid").split("\\s+")[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ba.ut.mem.Status", "getUid", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    public Status(String str) {
        super(str);
    }

    public static Status get(int i) {
        return new Status(String.format(Locale.ENGLISH, "/proc/%d/status", Integer.valueOf(i)));
    }

    public String getValue(String str) {
        for (String str2 : this.content.split("\n")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.COLON_SEPARATOR);
            if (str2.startsWith(StringBuilderCache.release(sb))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(Constants.COLON_SEPARATOR);
                return str2.split(StringBuilderCache.release(sb2))[1].trim();
            }
        }
        return null;
    }

    public Status(Parcel parcel, C1260020imj c1260020imj) {
        super(parcel);
    }
}
