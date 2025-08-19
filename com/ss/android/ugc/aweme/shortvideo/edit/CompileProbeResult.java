package com.ss.android.ugc.aweme.shortvideo.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CompileProbeResult implements Parcelable, Serializable {
    public static final Parcelable.Creator<CompileProbeResult> CREATOR = new Parcelable.Creator<CompileProbeResult>() { // from class: X.0T5r
        @Override // android.os.Parcelable.Creator
        public final CompileProbeResult[] newArray(int i) {
            return new CompileProbeResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CompileProbeResult createFromParcel(Parcel parcel) {
            CompileProbeResult.ResultData resultDataCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            CompileProbeResult.ResultStatus resultStatusCreateFromParcel = CompileProbeResult.ResultStatus.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                resultDataCreateFromParcel = null;
            } else {
                resultDataCreateFromParcel = CompileProbeResult.ResultData.CREATOR.createFromParcel(parcel);
            }
            return new CompileProbeResult(resultStatusCreateFromParcel, resultDataCreateFromParcel);
        }
    };
    public final ResultData data;
    public final ResultStatus status;

    public final CompileProbeResult copy(ResultStatus status, ResultData resultData) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new CompileProbeResult(status, resultData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompileProbeResult)) {
            return false;
        }
        CompileProbeResult compileProbeResult = (CompileProbeResult) obj;
        return Intrinsics.areEqual(this.status, compileProbeResult.status) && Intrinsics.areEqual(this.data, compileProbeResult.data);
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        ResultData resultData = this.data;
        return iHashCode + (resultData == null ? 0 : resultData.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompileProbeResult(status=");
        sb.append(this.status);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.status.writeToParcel(dest, i);
        ResultData resultData = this.data;
        if (resultData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            resultData.writeToParcel(dest, i);
        }
    }

    public static final class ResultData implements Parcelable, Serializable {
        public static final Parcelable.Creator<ResultData> CREATOR = new Parcelable.Creator<ResultData>() { // from class: X.0T5s
            @Override // android.os.Parcelable.Creator
            public final CompileProbeResult.ResultData[] newArray(int i) {
                return new CompileProbeResult.ResultData[i];
            }

            @Override // android.os.Parcelable.Creator
            public final CompileProbeResult.ResultData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new CompileProbeResult.ResultData(parcel.readInt(), parcel.readFloat(), parcel.readFloat(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readDouble(), parcel.readInt(), parcel.readFloat(), parcel.readInt(), parcel.readString(), parcel.readFloat(), parcel.readFloat());
            }
        };
        public final String bitrateRange;
        public final int bitrateStrategy;
        public final int durationMs;
        public final int encodeHeight;
        public final int encodeWidth;
        public final int encoderType;
        public final int gop;
        public final int maxBitrate;
        public final float optBitrate;
        public final int optimizeCrf;
        public float preBitrateStatus;
        public final int preset;
        public final float psnr;
        public final double qpOffset;
        public final float resultBitrate;
        public float setHWOptBitrateResult;
        public final int settingCrf;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.durationMs), Float.valueOf(this.optBitrate), Float.valueOf(this.psnr), Integer.valueOf(this.encoderType), Integer.valueOf(this.encodeWidth), Integer.valueOf(this.encodeHeight), Integer.valueOf(this.maxBitrate), Integer.valueOf(this.preset), Integer.valueOf(this.settingCrf), Integer.valueOf(this.gop), Double.valueOf(this.qpOffset), Integer.valueOf(this.optimizeCrf), Float.valueOf(this.resultBitrate), Integer.valueOf(this.bitrateStrategy), this.bitrateRange, Float.valueOf(this.setHWOptBitrateResult), Float.valueOf(this.preBitrateStatus)};
        }

        public final ResultData copy(int i, float f, float f2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, double d, int i9, float f3, int i10, String bitrateRange, float f4, float f5) {
            Intrinsics.checkNotNullParameter(bitrateRange, "bitrateRange");
            return new ResultData(i, f, f2, i2, i3, i4, i5, i6, i7, i8, d, i9, f3, i10, bitrateRange, f4, f5);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ResultData) {
                return CheckNpe.checkEqual(((ResultData) obj).LIZ(), LIZ());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(LIZ());
        }

        public String toString() {
            return CheckNpe.toStringFormat("CompileProbeResult$ResultData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.durationMs);
            dest.writeFloat(this.optBitrate);
            dest.writeFloat(this.psnr);
            dest.writeInt(this.encoderType);
            dest.writeInt(this.encodeWidth);
            dest.writeInt(this.encodeHeight);
            dest.writeInt(this.maxBitrate);
            dest.writeInt(this.preset);
            dest.writeInt(this.settingCrf);
            dest.writeInt(this.gop);
            dest.writeDouble(this.qpOffset);
            dest.writeInt(this.optimizeCrf);
            dest.writeFloat(this.resultBitrate);
            dest.writeInt(this.bitrateStrategy);
            dest.writeString(this.bitrateRange);
            dest.writeFloat(this.setHWOptBitrateResult);
            dest.writeFloat(this.preBitrateStatus);
        }

        public final String getBitrateRange() {
            return this.bitrateRange;
        }

        public final int getBitrateStrategy() {
            return this.bitrateStrategy;
        }

        public final int getDurationMs() {
            return this.durationMs;
        }

        public final int getEncodeHeight() {
            return this.encodeHeight;
        }

        public final int getEncodeWidth() {
            return this.encodeWidth;
        }

        public final int getEncoderType() {
            return this.encoderType;
        }

        public final int getGop() {
            return this.gop;
        }

        public final int getMaxBitrate() {
            return this.maxBitrate;
        }

        public final float getOptBitrate() {
            return this.optBitrate;
        }

        public final int getOptimizeCrf() {
            return this.optimizeCrf;
        }

        public final float getPreBitrateStatus() {
            return this.preBitrateStatus;
        }

        public final int getPreset() {
            return this.preset;
        }

        public final float getPsnr() {
            return this.psnr;
        }

        public final double getQpOffset() {
            return this.qpOffset;
        }

        public final float getResultBitrate() {
            return this.resultBitrate;
        }

        public final float getSetHWOptBitrateResult() {
            return this.setHWOptBitrateResult;
        }

        public final int getSettingCrf() {
            return this.settingCrf;
        }

        public final void setPreBitrateStatus(float f) {
            this.preBitrateStatus = f;
        }

        public final void setSetHWOptBitrateResult(float f) {
            this.setHWOptBitrateResult = f;
        }

        public ResultData(int i, float f, float f2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, double d, int i9, float f3, int i10, String bitrateRange, float f4, float f5) {
            Intrinsics.checkNotNullParameter(bitrateRange, "bitrateRange");
            this.durationMs = i;
            this.optBitrate = f;
            this.psnr = f2;
            this.encoderType = i2;
            this.encodeWidth = i3;
            this.encodeHeight = i4;
            this.maxBitrate = i5;
            this.preset = i6;
            this.settingCrf = i7;
            this.gop = i8;
            this.qpOffset = d;
            this.optimizeCrf = i9;
            this.resultBitrate = f3;
            this.bitrateStrategy = i10;
            this.bitrateRange = bitrateRange;
            this.setHWOptBitrateResult = f4;
            this.preBitrateStatus = f5;
        }
    }

    public static final class ResultStatus implements Parcelable, Serializable {
        public static final Parcelable.Creator<ResultStatus> CREATOR = new Parcelable.Creator<ResultStatus>() { // from class: X.0T5q
            @Override // android.os.Parcelable.Creator
            public final CompileProbeResult.ResultStatus[] newArray(int i) {
                return new CompileProbeResult.ResultStatus[i];
            }

            @Override // android.os.Parcelable.Creator
            public final CompileProbeResult.ResultStatus createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new CompileProbeResult.ResultStatus(CompileProbeResult.State.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readInt(), parcel.readString());
            }
        };
        public final String msg;
        public final State state;
        public final int toolsCode;
        public final int veCode;

        public final Object[] LIZ() {
            return new Object[]{this.state, Integer.valueOf(this.veCode), Integer.valueOf(this.toolsCode), this.msg};
        }

        public final ResultStatus copy(State state, int i, int i2, String msg) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new ResultStatus(state, i, i2, msg);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ResultStatus) {
                return CheckNpe.checkEqual(((ResultStatus) obj).LIZ(), LIZ());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(LIZ());
        }

        public String toString() {
            return CheckNpe.toStringFormat("CompileProbeResult$ResultStatus:%s,%s,%s,%s", LIZ());
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.state.writeToParcel(dest, i);
            dest.writeInt(this.veCode);
            dest.writeInt(this.toolsCode);
            dest.writeString(this.msg);
        }

        public final String getMsg() {
            return this.msg;
        }

        public final State getState() {
            return this.state;
        }

        public final int getToolsCode() {
            return this.toolsCode;
        }

        public final int getVeCode() {
            return this.veCode;
        }

        public ResultStatus(State state, int i, int i2, String msg) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.state = state;
            this.veCode = i;
            this.toolsCode = i2;
            this.msg = msg;
        }
    }

    public final ResultData getData() {
        return this.data;
    }

    public final ResultStatus getStatus() {
        return this.status;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes46.dex */
    public static final class State implements Parcelable, Serializable {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State CANCEL;
        public static final Parcelable.Creator<State> CREATOR;
        public static final State ERROR;
        public static final State SUCCESS;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(name());
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("SUCCESS", 0);
            SUCCESS = state;
            State state2 = new State("ERROR", 1);
            ERROR = state2;
            State state3 = new State("CANCEL", 2);
            CANCEL = state3;
            State[] stateArr = {state, state2, state3};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
            CREATOR = new Parcelable.Creator<State>() { // from class: X.1Dm5
                @Override // android.os.Parcelable.Creator
                public final CompileProbeResult.State[] newArray(int i) {
                    return new CompileProbeResult.State[i];
                }

                @Override // android.os.Parcelable.Creator
                public final CompileProbeResult.State createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return CompileProbeResult.State.valueOf(parcel.readString());
                }
            };
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public CompileProbeResult(ResultStatus status, ResultData resultData) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.data = resultData;
    }
}
