package com.ss.android.ugc.aweme.services.external.plugin;

import com.ss.android.ml.process.bl.MLConfigModel;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;

/* loaded from: classes36.dex */
public interface IToolsByteNNHolder {
    void closeEngine();

    boolean createEngine(MappedByteBuffer mappedByteBuffer, MLConfigModel mLConfigModel);

    void inference(ByteBuffer byteBuffer, float[][] fArr, MLConfigModel mLConfigModel);

    void setLogTag(String str);

    void setScene(String str);
}
