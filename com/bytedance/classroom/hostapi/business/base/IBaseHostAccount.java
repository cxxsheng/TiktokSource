package com.bytedance.classroom.hostapi.business.base;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.classroom.hostapi.dependency.user.ILoginCallback;
import com.bytedance.classroom.hostapi.dependency.user.IUserInfoChangedListener;
import com.bytedance.classroom.hostapi.dependency.user.UserProfile;

/* loaded from: classes14.dex */
public interface IBaseHostAccount {
    boolean isLogin();

    boolean isNullUid(String str);

    void login(Activity activity, String str, String str2, Bundle bundle, ILoginCallback iLoginCallback);

    void logout(String str);

    void registerUserInfoChangedListener(IUserInfoChangedListener iUserInfoChangedListener);

    void unregisterUserInfoChangedListener(IUserInfoChangedListener iUserInfoChangedListener);

    UserProfile user();
}
