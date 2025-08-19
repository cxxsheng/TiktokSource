package com.bytedance.aweme.novel.api.container;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;

/* loaded from: classes26.dex */
public interface INovelContainerService {
    void LIZ(Uri uri, Context context, Fragment fragment);

    void onLoadStart(Uri uri, Context context);

    void onLoadSuccess(Uri uri, Context context);
}
