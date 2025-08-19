package com.ss.android.ugc.aweme.framework.services;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.storage.entity.LocalBasicUser;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes33.dex */
public interface ILocalBasicUserService {
    void cleanUserListCache(SceneType sceneType);

    String convertChineseToPinyin(String str);

    String convertChineseToPinyinInitial(String str);

    String convertPinyinToChinese(String str, String str2, String str3, String str4);

    void dealLocalBasicUserTaskOnAppLaunch();

    void deleteUser(String str, SceneType sceneType);

    void fetchAndUpdateDb(SceneType sceneType, int i);

    int getFetchStatus(SceneType sceneType);

    String getLocalBasicUserDisplayName(LocalBasicUser localBasicUser);

    String getLocalBasicUserRemarkName(LocalBasicUser localBasicUser);

    void initUserListCache(SceneType sceneType);

    void registerFetchBasicUserStatusChanged(SceneType sceneType, Observer<Integer> observer);

    void registerUpdateDatabaseFollowStatusTask();

    List<LocalBasicUser> searchUserList(String str, SceneType sceneType);

    void unregisterFetchBasicUserStatusChanged(SceneType sceneType, Observer<Integer> observer);

    void updateCacheFollowStatus(List<? extends User> list);

    void updateUserFollowStatus(String str, int i, SceneType sceneType);

    void updateUserRemarkName(String str, String str2, SceneType sceneType);
}
