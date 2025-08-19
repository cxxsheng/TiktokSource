package com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback;

/* loaded from: classes30.dex */
public interface RecordStateCallback {
    void onGameRecordStateError(String str, String str2);

    void onGameRecordStateInterrupted(String str, String str2);

    void onGameRecordStatePause(String str);

    void onGameRecordStateResume(String str);

    void onGameRecordStateStart(String str);

    void onGameRecordStateStop(String str, String str2);
}
