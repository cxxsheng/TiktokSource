package com.bytedance.android.livesdkapi.imagerecognition;

import android.content.Context;
import com.bytedance.android.livesdkapi.depend.model.live.imagerecognition.StreamRecognitionResponse;
import java.util.Map;

/* loaded from: classes27.dex */
public interface ImageRecognitionBusiness {
    ScaleConfig getScaleConfig();

    void onInjectExtra(Context context, ImageRecognitionEntry imageRecognitionEntry, StreamRecognitionResponse streamRecognitionResponse, Map<String, Object> map);

    ImageRecognitionButton provide(ImageRecognitionEntry imageRecognitionEntry);
}
