package com.ss.android.ugc.aweme.video.preload.model;

import X.C20013913Ck;
import X.C20014113Cm;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes36.dex */
public class PreloadStrategyConfig implements Parcelable {
    public static final Parcelable.Creator<PreloadStrategyConfig> CREATOR = new C445510HSg(PreloadStrategyConfig.class);

    @SerializedName("danger_buffer_threshold")
    public int dangerBufferThreshold;

    @SerializedName("enable_buffer_threshold")
    public int enableBufferPreload;

    @SerializedName("network_lower")
    public long networkLower;

    @SerializedName("network_upper")
    public long networkUpper;

    @SerializedName("secure_buffer_threshold")
    public int secureBufferThreshold;

    @SerializedName("tasks")
    public List<PreloadTask> tasks;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.networkLower);
        parcel.writeLong(this.networkUpper);
        parcel.writeTypedList(this.tasks);
        parcel.writeInt(this.dangerBufferThreshold);
        parcel.writeInt(this.secureBufferThreshold);
        parcel.writeInt(this.enableBufferPreload);
    }

    public PreloadStrategyConfig() {
    }

    public static PreloadStrategyConfig getDefault() {
        return C20013913Ck.LIZ;
    }

    public int getDangerBufferThreshold() {
        return this.dangerBufferThreshold;
    }

    public long getNetworkLower() {
        return this.networkLower;
    }

    public long getNetworkUpper() {
        return this.networkUpper;
    }

    public int getSecureBufferThreshold() {
        return this.secureBufferThreshold;
    }

    public boolean isEnableBufferPreload() {
        if (this.enableBufferPreload == 1) {
            return true;
        }
        return false;
    }

    public List<PreloadTask> getTasks() {
        if (this.tasks == null) {
            this.tasks = Collections.emptyList();
        }
        return this.tasks;
    }

    public void clearFlag() {
        List<PreloadTask> list = this.tasks;
        if (list != null) {
            Iterator<PreloadTask> it = list.iterator();
            while (it.hasNext()) {
                it.next().alreadyPreload = false;
            }
        }
    }

    public String taskToJson() {
        List<PreloadTask> list = this.tasks;
        if (C20014113Cm.LIZ == null) {
            C20014113Cm.LIZ = new Gson();
        }
        return GsonProtectorUtils.toJson(C20014113Cm.LIZ, list);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadStrategyConfig{tasks=");
        List<PreloadTask> list = this.tasks;
        if (C20014113Cm.LIZ == null) {
            C20014113Cm.LIZ = new Gson();
        }
        sb.append(GsonProtectorUtils.toJson(C20014113Cm.LIZ, list));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public PreloadStrategyConfig(Parcel parcel) {
        this.networkLower = parcel.readLong();
        this.networkUpper = parcel.readLong();
        this.tasks = parcel.createTypedArrayList(PreloadTask.CREATOR);
        this.dangerBufferThreshold = parcel.readInt();
        this.secureBufferThreshold = parcel.readInt();
        this.enableBufferPreload = parcel.readInt();
    }

    public static PreloadStrategyConfig convertOldConfig(int i, int i2) {
        PreloadStrategyConfig preloadStrategyConfig = new PreloadStrategyConfig();
        preloadStrategyConfig.tasks = Collections.singletonList(new PreloadTask(i, i2));
        return preloadStrategyConfig;
    }
}
