package com.ss.bytenn;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.bytenn.ByteNNConfig;
import java.nio.ByteBuffer;

/* loaded from: classes36.dex */
public class ByteNNConfig implements Parcelable {
    public static final Parcelable.Creator<ByteNNConfig> CREATOR = new Parcelable.Creator<ByteNNConfig>() { // from class: X.13AS
        @Override // android.os.Parcelable.Creator
        public final ByteNNConfig[] newArray(int i) {
            return new ByteNNConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ByteNNConfig createFromParcel(Parcel parcel) {
            return new ByteNNConfig(parcel);
        }
    };
    public ForwardType forwardType;
    public String[] inputNames;
    public ByteBuffer model;
    public String modelName;
    public int numThread;
    public String oclKernelBinPath;
    public String[] outputNames;

    public enum ForwardType {
        CPU,
        GPU,
        DSP,
        NPU,
        Auto,
        METAL,
        OPENCL,
        OPENGL,
        VULKAN,
        CUDA,
        CoreML
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getModelBufferSize() {
        return this.model.capacity();
    }

    public int getOrdinalOfForwardType() {
        return this.forwardType.ordinal();
    }

    public ByteNNConfig() {
        this.numThread = 1;
        this.forwardType = ForwardType.CPU;
        this.oclKernelBinPath = "";
        this.modelName = "";
    }

    public void setThreadNum(int i) {
        this.numThread = i;
    }

    public ByteNNConfig(Parcel parcel) {
        this.numThread = 1;
        this.forwardType = ForwardType.values()[parcel.readInt()];
        parcel.readByteArray(null);
        this.model = ByteBuffer.wrap(null);
        parcel.readStringArray(this.inputNames);
        this.oclKernelBinPath = parcel.readString();
        this.modelName = parcel.readString();
        parcel.readStringArray(this.outputNames);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.forwardType.ordinal());
        parcel.writeByteArray(new byte[this.model.remaining()]);
        parcel.writeStringArray(this.inputNames);
        parcel.writeString(this.oclKernelBinPath);
        parcel.writeString(this.modelName);
        parcel.writeStringArray(this.outputNames);
    }

    public void init(ForwardType forwardType, ByteBuffer byteBuffer, String[] strArr, String str, String str2) throws Exception {
        this.forwardType = forwardType;
        if (strArr != null) {
            this.inputNames = strArr;
        } else {
            this.inputNames = new String[0];
        }
        if (byteBuffer.isDirect()) {
            this.model = byteBuffer;
            this.oclKernelBinPath = str;
            this.modelName = str2;
            return;
        }
        throw new Exception("ByteBuffer must be direct");
    }

    public void init(ForwardType forwardType, ByteBuffer byteBuffer, String[] strArr, String[] strArr2, String str, String str2) throws Exception {
        this.forwardType = forwardType;
        if (strArr != null) {
            this.inputNames = strArr;
        } else {
            this.inputNames = new String[0];
        }
        if (strArr2 != null) {
            this.outputNames = strArr2;
        } else {
            this.outputNames = new String[0];
        }
        if (byteBuffer.isDirect()) {
            this.model = byteBuffer;
            this.oclKernelBinPath = str;
            this.modelName = str2;
            return;
        }
        throw new Exception("ByteBuffer must be direct");
    }
}
