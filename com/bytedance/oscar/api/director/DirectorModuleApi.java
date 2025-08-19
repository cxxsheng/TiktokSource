package com.bytedance.oscar.api.director;

/* loaded from: classes14.dex */
public interface DirectorModuleApi {

    public enum CaptureType {
        ERROR,
        CASEAI,
        LOCAL,
        UNKNOWN
    }

    void addKillAppGesture();

    void deleteRecordPermission();

    CaptureType finishCapture();

    AccountInfo getPersonalAccountList(String str);

    AccountInfo getPublicAccountList();

    String getUserAccountName();

    boolean isCapturing();

    boolean saveAccountInfo(String str, String str2, String str3, String str4, int i);

    String saveToLocal(String str, String str2, String str3, String str4, boolean z);

    void startCapture();

    void startRecord();

    void uploadGestureData();
}
