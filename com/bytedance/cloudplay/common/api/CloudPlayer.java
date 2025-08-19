package com.bytedance.cloudplay.common.api;

import android.view.View;
import com.bytedance.cloudplay.common.model.CloudPlayerInfo;
import com.bytedance.cloudplay.common.render.ProcessorType;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* loaded from: classes35.dex */
public interface CloudPlayer {
    void disableGestureRecognizer(boolean z);

    void enableAudio(boolean z);

    void enableVideoFrame(boolean z);

    CloudPlayerInfo getInfo();

    String getName();

    View getView();

    void hideKeyboard();

    void initConfig(CloudPlayerConfig cloudPlayerConfig, CloudPlayerListener cloudPlayerListener);

    boolean isPlaying();

    void pause();

    void play();

    void resume();

    void sendCustomMessage(String str, Function4<? super Boolean, ? super Integer, ? super String, ? super String, Unit> function4);

    void setVideoProcessor(ProcessorType processorType);

    void showKeyboard(boolean z);

    void stop();

    int switchRemoteSimulcastStreamType(int i);
}
