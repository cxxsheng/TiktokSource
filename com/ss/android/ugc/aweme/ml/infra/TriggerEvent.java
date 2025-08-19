package com.ss.android.ugc.aweme.ml.infra;

import X.C199865131w;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class TriggerEvent implements Parcelable {
    public static final Parcelable.Creator<TriggerEvent> CREATOR = new C445510HSg(TriggerEvent.class);
    public static final C199865131w Companion = new Object() { // from class: X.131w
    };
    public static final TriggerEvent TRIGGER_BY_CUSTOM;
    public static final TriggerEvent TRIGGER_BY_PREDICT_RUN;
    public static final TriggerEvent TRIGGER_SAVE_NOWAIT_REPORT;

    @SerializedName("delay")
    public long delay;
    public String event;
    public List<String> fieldList;

    @SerializedName("field_name_map")
    public JsonObject fieldNameMap;

    @SerializedName("fields")
    public String fields;

    @SerializedName("filter")
    public String filter;

    @SerializedName("gap_cnt")
    public int gapCnt;
    public int gapTimes;

    @SerializedName("interval")
    public long interval;

    @SerializedName("no_need_wait_next_real_cnt")
    public boolean noNeedWaitNextRealCnt;

    @SerializedName("only_run_in_front")
    public boolean onlyRunInFront;

    @SerializedName("repeat_cnt")
    public int repeatCnt;
    public int runTimes;

    @SerializedName(SyncSampleEntry.TYPE)
    public boolean sync;
    public TriggerEventType type;

    public TriggerEvent(Parcel parcel) {
        this.event = parcel.readString();
        this.type = (TriggerEventType) parcel.readParcelable(TriggerEventType.class.getClassLoader());
        this.filter = parcel.readString();
        this.delay = parcel.readLong();
        this.repeatCnt = parcel.readInt();
        this.gapCnt = parcel.readInt();
        this.sync = parcel.readByte() != 0;
        this.interval = parcel.readLong();
        this.onlyRunInFront = parcel.readByte() != 0;
        this.fields = parcel.readString();
        this.fieldNameMap = (JsonObject) parcel.readParcelable(JsonObject.class.getClassLoader());
        this.noNeedWaitNextRealCnt = parcel.readByte() != 0;
        this.runTimes = parcel.readInt();
        this.gapTimes = parcel.readInt();
        this.fieldList = parcel.createStringArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.event);
        parcel.writeParcelable(this.type, i);
        parcel.writeString(this.filter);
        parcel.writeLong(this.delay);
        parcel.writeInt(this.repeatCnt);
        parcel.writeInt(this.gapCnt);
        parcel.writeByte(this.sync ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.interval);
        parcel.writeByte(this.onlyRunInFront ? (byte) 1 : (byte) 0);
        parcel.writeString(this.fields);
        parcel.writeParcelable(this.fieldNameMap, i);
        parcel.writeByte(this.noNeedWaitNextRealCnt ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.runTimes);
        parcel.writeInt(this.gapTimes);
        parcel.writeStringList(this.fieldList);
    }

    public final long getDelay() {
        return this.delay;
    }

    public final String getEvent() {
        return this.event;
    }

    public final JsonObject getFieldNameMap() {
        return this.fieldNameMap;
    }

    public final String getFields() {
        return this.fields;
    }

    public final String getFilter() {
        return this.filter;
    }

    public final int getGapCnt() {
        return this.gapCnt;
    }

    public final int getGapTimes() {
        return this.gapTimes;
    }

    public final long getInterval() {
        return this.interval;
    }

    public final boolean getNoNeedWaitNextRealCnt() {
        return this.noNeedWaitNextRealCnt;
    }

    public final boolean getOnlyRunInFront() {
        return this.onlyRunInFront;
    }

    public final int getRepeatCnt() {
        return this.repeatCnt;
    }

    public final int getRunTimes() {
        return this.runTimes;
    }

    public final boolean getSync() {
        return this.sync;
    }

    public final TriggerEventType getType() {
        return this.type;
    }

    public String toString() {
        return super.toString();
    }

    public final List<String> getFieldList() {
        String str;
        if (this.fieldList == null && (str = this.fields) != null) {
            this.fieldList = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null);
        }
        return this.fieldList;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.131w] */
    static {
        TriggerEventType triggerEventType = TriggerEventType.CUSTOM;
        TRIGGER_BY_PREDICT_RUN = new TriggerEvent("trigger_by_predict_run", triggerEventType);
        TRIGGER_BY_CUSTOM = new TriggerEvent("trigger_by_custom", triggerEventType);
        TRIGGER_SAVE_NOWAIT_REPORT = new TriggerEvent("trigger_save_nowait_report", triggerEventType);
    }

    public final void setDelay(long j) {
        this.delay = j;
    }

    public final void setFieldNameMap(JsonObject jsonObject) {
        this.fieldNameMap = jsonObject;
    }

    public final void setFields(String str) {
        this.fields = str;
    }

    public final void setFilter(String str) {
        this.filter = str;
    }

    public final void setGapCnt(int i) {
        this.gapCnt = i;
    }

    public final void setGapTimes(int i) {
        this.gapTimes = i;
    }

    public final void setInterval(long j) {
        this.interval = j;
    }

    public final void setNoNeedWaitNextRealCnt(boolean z) {
        this.noNeedWaitNextRealCnt = z;
    }

    public final void setOnlyRunInFront(boolean z) {
        this.onlyRunInFront = z;
    }

    public final void setRepeatCnt(int i) {
        this.repeatCnt = i;
    }

    public final void setRunTimes(int i) {
        this.runTimes = i;
    }

    public final void setSync(boolean z) {
        this.sync = z;
    }

    public final void setEvent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.event = str;
    }

    public final void setType(TriggerEventType triggerEventType) {
        Intrinsics.checkNotNullParameter(triggerEventType, "<set-?>");
        this.type = triggerEventType;
    }

    public TriggerEvent(String event, TriggerEventType type) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(type, "type");
        this.event = event;
        this.type = type;
        this.repeatCnt = UserPublishActiveness.INVALID_VALUE;
        this.interval = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }
}
