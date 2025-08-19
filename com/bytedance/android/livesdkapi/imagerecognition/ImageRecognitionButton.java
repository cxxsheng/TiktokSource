package com.bytedance.android.livesdkapi.imagerecognition;

import android.view.View;

/* loaded from: classes34.dex */
public interface ImageRecognitionButton {
    boolean canShow();

    boolean canShowRedDot();

    String getBtmToken(View view);

    int getDescRes();

    int getIconRes();

    int getScene();

    void onClick(View view);

    void onHide();

    void onShow();
}
