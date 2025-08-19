package com.ss.android.ugc.aweme.services.photo;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.photo.PhotoContext;

/* loaded from: classes5.dex */
public interface IPhotoProcessService {

    public interface IPhotoServiceListener {
        void onSaved(int i, PhotoContext photoContext);

        void onWaterMakerAdded(Bitmap bitmap);
    }

    void photoAddStoryWaterMarker(String str, String str2, IPhotoServiceListener iPhotoServiceListener);

    void photoAddWaterMarker(Bitmap bitmap, IPhotoServiceListener iPhotoServiceListener);
}
