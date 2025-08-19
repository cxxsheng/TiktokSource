package com.ss.android.ugc.aweme.commercialize.service;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* loaded from: classes12.dex */
public interface IRifleAdPreloadService {
    View LIZ(Activity activity, int i, ViewGroup viewGroup, boolean z);

    void LIZIZ();

    void LIZJ(Activity activity);

    void LIZLLL(Map<String, int[]> map);

    View getContainerLoadingView(Context context);

    void unbind();
}
