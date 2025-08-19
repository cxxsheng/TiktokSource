package com.bytedance.android.livesdkapi.feed;

import android.app.Activity;
import java.util.Map;

/* loaded from: classes52.dex */
public interface IPersonalizedContext {
    Map<String, String> LIZ();

    void LIZIZ();

    long LIZJ();

    void configCurrentContentCategory(Activity activity, int i);

    void configPreviewLandscapeEnter(boolean z);

    void onItemShow(int i);
}
