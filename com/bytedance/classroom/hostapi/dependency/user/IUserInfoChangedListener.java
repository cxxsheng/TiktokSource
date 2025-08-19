package com.bytedance.classroom.hostapi.dependency.user;

/* loaded from: classes36.dex */
public interface IUserInfoChangedListener {
    void onUserInfoUpdate(UserProfile userProfile, UserProfile userProfile2);

    void onUserLogin(UserProfile userProfile);

    void onUserLogout(UserProfile userProfile);

    void onUserSwitched(UserProfile userProfile, UserProfile userProfile2);
}
