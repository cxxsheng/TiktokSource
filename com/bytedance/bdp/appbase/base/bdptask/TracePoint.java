package com.bytedance.bdp.appbase.base.bdptask;

import X.C2269971DmK;
import X.C2270171Dme;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.TracePoint;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class TracePoint implements Parcelable {
    public static final C2269971DmK CREATOR = new Parcelable.Creator<TracePoint>() { // from class: X.1DmK
        @Override // android.os.Parcelable.Creator
        public final TracePoint[] newArray(int i) {
            return new TracePoint[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TracePoint createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TracePoint(parcel);
        }
    };
    public static final AtomicLong SCH_ID = new AtomicLong(1000);
    public final int event;
    public String pName;
    public int pid;
    public long pointId;
    public final String sub;
    public String tName;
    public int tid;
    public long time;
    public final String trace;

    @JvmStatic
    public static final String getEventName(int i) {
        CREATOR.getClass();
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : "D" : "S" : "I" : "R";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getPName() {
        return this.pName;
    }

    public final int getPid() {
        return this.pid;
    }

    public final long getPointId() {
        return this.pointId;
    }

    public final String getTName() {
        return this.tName;
    }

    public final int getTid() {
        return this.tid;
    }

    public final long getTime() {
        return this.time;
    }

    public final String getEventKey() {
        if (this.event == 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getEventKeyName());
            sb.append('#');
            sb.append(System.currentTimeMillis() - this.time);
            return StringBuilderCache.release(sb);
        }
        return getEventKeyName();
    }

    public final String getEventKeyName() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        C2269971DmK c2269971DmK = CREATOR;
        int i = this.event;
        c2269971DmK.getClass();
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = "";
                    } else {
                        str = "D";
                    }
                } else {
                    str = "S";
                }
            } else {
                str = "I";
            }
        } else {
            str = "R";
        }
        sb.append(str);
        sb.append('.');
        sb.append(this.pointId);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final boolean isEnable(int i) {
        CREATOR.getClass();
        if (i == 1 || i == 2) {
            return true;
        }
        if (i != 3 && i != 4) {
            return false;
        }
        return C2270171Dme.LJ();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TracePoint(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        string = string == null ? "" : string;
        String string2 = parcel.readString();
        this(string, string2 == null ? "" : string2, parcel.readInt());
        this.time = parcel.readLong();
        this.pointId = parcel.readLong();
        this.pid = parcel.readInt();
        String string3 = parcel.readString();
        this.pName = string3 == null ? "" : string3;
        this.tid = parcel.readInt();
        String string4 = parcel.readString();
        this.tName = string4 != null ? string4 : "";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.trace);
        parcel.writeString(this.sub);
        parcel.writeInt(this.event);
        parcel.writeLong(this.time);
        parcel.writeLong(this.pointId);
        parcel.writeInt(this.pid);
        parcel.writeString(this.pName);
        parcel.writeInt(this.tid);
        parcel.writeString(this.tName);
    }

    public TracePoint(String trace, String sub, int i) throws IOException {
        long jCurrentTimeMillis;
        int iMyPid;
        String name;
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(sub, "sub");
        this.trace = trace;
        this.sub = sub;
        this.event = i;
        if (C2270171Dme.LJ()) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        this.time = jCurrentTimeMillis;
        this.pointId = C2270171Dme.LJ() ? SCH_ID.getAndIncrement() : 0L;
        if (C2270171Dme.LJ()) {
            iMyPid = Process.myPid();
        } else {
            iMyPid = 0;
        }
        this.pid = iMyPid;
        String curSimpleProcessName = ProcessUtil.getCurSimpleProcessName(BdpBaseApp.getApplication());
        Intrinsics.checkNotNullExpressionValue(curSimpleProcessName, "getCurSimpleProcessName(…BaseApp.getApplication())");
        this.pName = curSimpleProcessName;
        this.tid = C2270171Dme.LJ() ? Process.myTid() : 0;
        if (C2270171Dme.LJ()) {
            name = ThreadMethodProxy.currentThread().getName();
            Intrinsics.checkNotNullExpressionValue(name, "currentThread().name");
        } else {
            name = "";
        }
        this.tName = name;
    }
}
