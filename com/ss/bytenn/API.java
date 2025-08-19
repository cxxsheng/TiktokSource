package com.ss.bytenn;

import com.ss.bytenn.Tensor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;

/* loaded from: classes36.dex */
public class API {
    public static String TAG = "BYTENN.API";
    public long engineHandle;
    public int modelBufferSize;

    public enum NNErrorCode {
        NO_ERROR,
        ERR_MEMORY_ALLOC,
        NOT_IMPLEMENTED,
        ERR_UNEXPECTED,
        ERR_DATANOMATCH,
        INPUT_DATA_ERROR,
        CALL_BACK_STOP,
        BACKEND_FALLBACK,
        NULL_POINTER,
        INVALID_POINTER,
        INVALID_MODEL,
        INFER_SIZE_ERROR,
        NOT_SUPPORT,
        DESTROYED_ERROR,
        WRONG_LICENSE,
        BROKEN_MODEL,
        EARLY_STOP,
        LIBRARY_NOT_LOAD
    }

    public enum OptimizerType {
        SGD,
        RMSProp,
        ADAM
    }

    public static native long nativeCreateEngineInstance();

    public static native int nativeDestroyEngine(long j);

    public static native Tensor nativeGetEngineGradient(long j, String str);

    public static native Tensor[] nativeGetEngineOutputs(long j);

    public static native Tensor nativeGetEngineWeight(long j, String str);

    public static native Tensor[] nativeGetInputConfig(long j);

    public static native int nativeInference(long j);

    public static native int nativeInitEngine(long j, ByteNNConfig byteNNConfig);

    public static native int nativeReInferShape(long j, int i, int i2);

    public static native int nativeReInferShapeTensors(long j, Tensor[] tensorArr);

    public static native int nativeReleaseEngine(long j);

    public static native int nativeSaveModel(long j, ByteBuffer byteBuffer);

    public static native int nativeSetEngineInputs(long j, Tensor[] tensorArr);

    public static native int nativeSetEngineLabel(long j, Tensor[] tensorArr);

    public static native int nativeSetEngineLossLayer(long j, LossInfo[] lossInfoArr);

    public static native int nativeSetEngineWeight(long j, Tensor tensor);

    public static native int nativeSetOptimizer(long j, int i, float f, String[] strArr);

    public static native float nativeStep(long j);

    public float Step() {
        return nativeStep(this.engineHandle);
    }

    public NNErrorCode Inference() {
        return NNErrorCode.values()[nativeInference(this.engineHandle)];
    }

    public NNErrorCode ReleaseEngine() {
        return NNErrorCode.values()[nativeReleaseEngine(this.engineHandle)];
    }

    public NNErrorCode CreateEngine() {
        long jNativeCreateEngineInstance = nativeCreateEngineInstance();
        this.engineHandle = jNativeCreateEngineInstance;
        if (jNativeCreateEngineInstance == 0) {
            return NNErrorCode.ERR_MEMORY_ALLOC;
        }
        return NNErrorCode.NO_ERROR;
    }

    public NNErrorCode DestroyEngine() {
        NNErrorCode nNErrorCode = NNErrorCode.values()[nativeDestroyEngine(this.engineHandle)];
        this.engineHandle = 0L;
        return nNErrorCode;
    }

    public NNErrorCode GetEngineOutputs(ArrayList<Tensor> arrayList) {
        Tensor[] tensorArrNativeGetEngineOutputs = nativeGetEngineOutputs(this.engineHandle);
        if (tensorArrNativeGetEngineOutputs != null && tensorArrNativeGetEngineOutputs.length > 0) {
            for (Tensor tensor : tensorArrNativeGetEngineOutputs) {
                arrayList.add(tensor);
            }
            return NNErrorCode.NO_ERROR;
        }
        return NNErrorCode.ERR_UNEXPECTED;
    }

    public NNErrorCode ReInferShapeTensors(ArrayList<Tensor> arrayList) {
        return NNErrorCode.values()[nativeReInferShapeTensors(this.engineHandle, (Tensor[]) arrayList.toArray(new Tensor[arrayList.size()]))];
    }

    public NNErrorCode SaveModel(ByteBuffer byteBuffer) {
        if (byteBuffer != null && byteBuffer.isDirect() && byteBuffer.capacity() >= this.modelBufferSize) {
            return NNErrorCode.values()[nativeSaveModel(this.engineHandle, byteBuffer)];
        }
        return NNErrorCode.INPUT_DATA_ERROR;
    }

    public NNErrorCode SetEngineInputs(ArrayList<Tensor> arrayList) {
        return NNErrorCode.values()[nativeSetEngineInputs(this.engineHandle, (Tensor[]) arrayList.toArray(new Tensor[arrayList.size()]))];
    }

    public NNErrorCode SetEngineLabel(ArrayList<Tensor> arrayList) {
        return NNErrorCode.values()[nativeSetEngineLabel(this.engineHandle, (Tensor[]) arrayList.toArray(new Tensor[arrayList.size()]))];
    }

    public NNErrorCode SetEngineWeight(Tensor tensor) {
        if (tensor != null && tensor.getData().isDirect()) {
            return NNErrorCode.values()[nativeSetEngineWeight(this.engineHandle, tensor)];
        }
        return NNErrorCode.INPUT_DATA_ERROR;
    }

    public NNErrorCode SetLossLayer(ArrayList<LossInfo> arrayList) {
        return NNErrorCode.values()[nativeSetEngineLossLayer(this.engineHandle, (LossInfo[]) arrayList.toArray(new LossInfo[arrayList.size()]))];
    }

    public NNErrorCode GetEngineInputConfig(ArrayList<Tensor> arrayList) {
        long j = this.engineHandle;
        if (j == 0) {
            return NNErrorCode.NULL_POINTER;
        }
        Tensor[] tensorArrNativeGetInputConfig = nativeGetInputConfig(j);
        if (tensorArrNativeGetInputConfig != null && tensorArrNativeGetInputConfig.length > 0) {
            arrayList.clear();
            for (Tensor tensor : tensorArrNativeGetInputConfig) {
                tensor.getData().order(ByteOrder.nativeOrder());
                arrayList.add(tensor);
            }
            return NNErrorCode.NO_ERROR;
        }
        return NNErrorCode.ERR_UNEXPECTED;
    }

    public NNErrorCode InitEngine(ByteNNConfig byteNNConfig) {
        if (byteNNConfig == null) {
            return NNErrorCode.INPUT_DATA_ERROR;
        }
        int iNativeInitEngine = nativeInitEngine(this.engineHandle, byteNNConfig);
        NNErrorCode nNErrorCode = NNErrorCode.NO_ERROR;
        if (nNErrorCode != NNErrorCode.values()[iNativeInitEngine]) {
            return NNErrorCode.values()[iNativeInitEngine];
        }
        this.modelBufferSize = byteNNConfig.getModelBufferSize();
        return nNErrorCode;
    }

    public NNErrorCode ReInferShape(int i, int i2) {
        return NNErrorCode.values()[nativeReInferShape(this.engineHandle, i2, i)];
    }

    public NNErrorCode GetEngineGradient(String str, Tensor tensor) throws Exception {
        if (tensor == null) {
            return NNErrorCode.INPUT_DATA_ERROR;
        }
        Tensor tensorNativeGetEngineGradient = nativeGetEngineGradient(this.engineHandle, str);
        if (tensorNativeGetEngineGradient == null) {
            return NNErrorCode.INPUT_DATA_ERROR;
        }
        tensor.setBatch(tensorNativeGetEngineGradient.getBatch());
        tensor.setChannel(tensorNativeGetEngineGradient.getChannel());
        tensor.setHeight(tensorNativeGetEngineGradient.getHeight());
        tensor.setWidth(tensorNativeGetEngineGradient.getWidth());
        tensor.setData(tensorNativeGetEngineGradient.getData());
        tensor.setDataFormat(Tensor.DataFormat.values()[tensorNativeGetEngineGradient.getOrdinalOfDataFormat()]);
        tensor.setDataType(Tensor.DataType.values()[tensorNativeGetEngineGradient.getOrdinalOfDataType()]);
        tensor.setName(tensorNativeGetEngineGradient.getName());
        return NNErrorCode.NO_ERROR;
    }

    public NNErrorCode GetEngineWeight(String str, Tensor tensor) throws Exception {
        if (tensor == null) {
            return NNErrorCode.INPUT_DATA_ERROR;
        }
        Tensor tensorNativeGetEngineWeight = nativeGetEngineWeight(this.engineHandle, str);
        if (tensorNativeGetEngineWeight == null) {
            return NNErrorCode.INPUT_DATA_ERROR;
        }
        tensor.setBatch(tensorNativeGetEngineWeight.getBatch());
        tensor.setChannel(tensorNativeGetEngineWeight.getChannel());
        tensor.setHeight(tensorNativeGetEngineWeight.getHeight());
        tensor.setWidth(tensorNativeGetEngineWeight.getWidth());
        tensor.setData(tensorNativeGetEngineWeight.getData());
        tensor.setDataFormat(Tensor.DataFormat.values()[tensorNativeGetEngineWeight.getOrdinalOfDataFormat()]);
        tensor.setDataType(Tensor.DataType.values()[tensorNativeGetEngineWeight.getOrdinalOfDataType()]);
        tensor.setName(tensorNativeGetEngineWeight.getName());
        return NNErrorCode.NO_ERROR;
    }

    public NNErrorCode SetOptimizer(OptimizerType optimizerType, float f, ArrayList<String> arrayList) {
        return NNErrorCode.values()[nativeSetOptimizer(this.engineHandle, optimizerType.ordinal(), f, (String[]) arrayList.toArray(new String[arrayList.size()]))];
    }
}
