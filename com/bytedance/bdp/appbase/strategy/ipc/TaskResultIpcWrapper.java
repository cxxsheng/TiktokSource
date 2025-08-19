package com.bytedance.bdp.appbase.strategy.ipc;

import X.C474740Icn;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.strategy.PitayaPackageInfo;
import com.bytedance.bdp.appbase.strategy.StrategyError;
import com.bytedance.bdp.appbase.strategy.StrategyManager;
import com.bytedance.bdp.appbase.strategy.ipc.TaskResultIpcWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class TaskResultIpcWrapper implements Parcelable {
    public static final C474740Icn CREATOR = new Parcelable.Creator<TaskResultIpcWrapper>() { // from class: X.0Icn
        @Override // android.os.Parcelable.Creator
        public final TaskResultIpcWrapper[] newArray(int i) {
            return new TaskResultIpcWrapper[i];
        }

        public static JSONObject LIZ(Parcel parcel) {
            boolean z;
            String string = parcel.readString();
            if (string != null && string.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    return new JSONObject(string);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.str.ip.tas43", "reajson", "org/json/JSONException", ProfileManager.VERSION);
                    return null;
                }
            }
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final TaskResultIpcWrapper createFromParcel(Parcel parcel) {
            boolean z;
            StrategyError strategyError;
            PitayaPackageInfo pitayaPackageInfo;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = false;
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            StrategyManager.Strategy strategy = null;
            if (parcel.readByte() == 1) {
                String string = parcel.readString();
                int i = parcel.readInt();
                int i2 = parcel.readInt();
                String string2 = parcel.readString();
                ArrayList arrayList = new ArrayList();
                parcel.readStringList(arrayList);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                strategyError = new StrategyError(string, i, i2, string2, arrayList);
            } else {
                strategyError = null;
            }
            JSONObject jSONObjectLIZ = LIZ(parcel);
            JSONObject jSONObjectLIZ2 = LIZ(parcel);
            if (parcel.readByte() == 1) {
                if (parcel.readByte() == 1) {
                    String string3 = parcel.readString();
                    if (parcel.readByte() != 0) {
                        z2 = true;
                    }
                    JSONObject jSONObjectLIZ3 = LIZ(parcel);
                    if (string3 == null) {
                        string3 = "";
                    }
                    strategy = new StrategyManager.Strategy(string3, z2, jSONObjectLIZ3);
                }
                pitayaPackageInfo = new PitayaPackageInfo(strategy, parcel.readString(), parcel.readString(), parcel.readString(), Integer.valueOf(parcel.readInt()), Integer.valueOf(parcel.readInt()), parcel.readString(), null);
            } else {
                pitayaPackageInfo = null;
            }
            return new TaskResultIpcWrapper(z, strategyError, jSONObjectLIZ, jSONObjectLIZ2, pitayaPackageInfo);
        }
    };
    public final boolean a;
    public final StrategyError b;
    public final JSONObject c;
    public final JSONObject d;
    public final PitayaPackageInfo e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TaskResultIpcWrapper)) {
            return false;
        }
        TaskResultIpcWrapper taskResultIpcWrapper = (TaskResultIpcWrapper) obj;
        return this.a == taskResultIpcWrapper.a && Intrinsics.areEqual(this.b, taskResultIpcWrapper.b) && Intrinsics.areEqual(this.c, taskResultIpcWrapper.c) && Intrinsics.areEqual(this.d, taskResultIpcWrapper.d) && Intrinsics.areEqual(this.e, taskResultIpcWrapper.e);
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        StrategyError strategyError = this.b;
        int iHashCode = (i + (strategyError == null ? 0 : strategyError.hashCode())) * 31;
        JSONObject jSONObject = this.c;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.d;
        int iHashCode3 = (iHashCode2 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        PitayaPackageInfo pitayaPackageInfo = this.e;
        return iHashCode3 + (pitayaPackageInfo != null ? pitayaPackageInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskResultIpcWrapper(success=");
        sb.append(this.a);
        sb.append(", error=");
        sb.append(this.b);
        sb.append(", outputData=");
        sb.append(this.c);
        sb.append(", extraParams=");
        sb.append(this.d);
        sb.append(", packageInfo=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final StrategyError getError() {
        return this.b;
    }

    public final JSONObject getExtraParams() {
        return this.d;
    }

    public final JSONObject getOutputData() {
        return this.c;
    }

    public final PitayaPackageInfo getPackageInfo() {
        return this.e;
    }

    public final boolean getSuccess() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        int iIntValue = 1;
        int iIntValue2 = 0;
        if (this.b != null) {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.b.getDomain());
            parcel.writeInt(this.b.getCode());
            parcel.writeInt(this.b.LIZJ);
            parcel.writeString(this.b.getSummary());
            parcel.writeStringList(this.b.LJ);
        } else {
            parcel.writeByte((byte) 0);
        }
        JSONObject jSONObject = this.c;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = null;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        parcel.writeString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        JSONObject jSONObject2 = this.d;
        if (jSONObject2 != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
        }
        parcel.writeString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        if (this.e != null) {
            parcel.writeByte((byte) 1);
            StrategyManager.Strategy strategy = this.e.getStrategy();
            if (strategy != null) {
                parcel.writeByte((byte) 1);
                parcel.writeString(strategy.getName());
                parcel.writeByte(strategy.getEnable() ? (byte) 1 : (byte) 0);
                JSONObject extra = strategy.getExtra();
                if (extra != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(extra);
                }
                parcel.writeString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3);
            } else {
                parcel.writeByte((byte) 0);
            }
            parcel.writeString(this.e.LIZIZ);
            parcel.writeString(this.e.LIZJ);
            parcel.writeString(this.e.LIZLLL);
            Integer num = this.e.LJ;
            if (num != null) {
                iIntValue = num.intValue();
            }
            parcel.writeInt(iIntValue);
            Integer num2 = this.e.LJFF;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            }
            parcel.writeInt(iIntValue2);
            parcel.writeString(this.e.LJI);
            return;
        }
        parcel.writeByte((byte) 0);
    }

    public TaskResultIpcWrapper(boolean z, StrategyError strategyError, JSONObject jSONObject, JSONObject jSONObject2, PitayaPackageInfo pitayaPackageInfo) {
        this.a = z;
        this.b = strategyError;
        this.c = jSONObject;
        this.d = jSONObject2;
        this.e = pitayaPackageInfo;
    }
}
