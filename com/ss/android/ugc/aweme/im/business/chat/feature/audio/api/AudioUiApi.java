package com.ss.android.ugc.aweme.im.business.chat.feature.audio.api;

import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface AudioUiApi extends ExposeApi {
    void exitRecord();

    boolean isSlideUpASRState();

    boolean isSlideUpReleaseState();

    void notifyAlready60s();

    void onSpeechEngineStop(int i);

    void onSpeechRecognize(String str, boolean z, int i);

    void onTouch(View view, MotionEvent motionEvent, float f, float f2, float f3, String str);

    void setCountDownFrom10s(long j);

    void setVisibility(int i);

    void setVolumeLevel(float f);

    void showTooShortError();
}
