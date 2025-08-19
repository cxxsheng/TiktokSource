package com.ss.android.ugc.aweme.video.simplayer.tt;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.ArrayList;

/* loaded from: classes36.dex */
public interface IVideoThumbAbility {
    boolean enable();

    Bitmap getThumbBitmap(String str, Rect rect);

    void startDownloadThumbs(String str);

    void startDownloadThumbs(ArrayList<String> arrayList);
}
