package com.bytedance.ttcjpaysdk.code.skm.api.depend.imagex;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import java.util.List;

/* loaded from: classes35.dex */
public interface ImageXService extends ICJService {
    void uploadImg(Context context, List<byte[]> list, ImageXConfig imageXConfig, ImageXUploadResultCallback imageXUploadResultCallback);
}
