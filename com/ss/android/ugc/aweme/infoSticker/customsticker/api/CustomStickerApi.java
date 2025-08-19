package com.ss.android.ugc.aweme.infoSticker.customsticker.api;

import com.bytedance.retrofit2.http.Multipart;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.retrofit2.mime.TypedFile;
import io.reactivex.Observable;

/* loaded from: classes19.dex */
public interface CustomStickerApi {
    @Multipart
    @POST("/media/api/pic/iss")
    Observable<CutoutResponse> cutoutSticker(@Part("file") TypedFile typedFile);
}
