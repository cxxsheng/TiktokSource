package com.ss.android.ugc.aweme.framework.services;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.storage.entity.LocalBasicUser;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.LocalBasicUserServiceImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LocalBasicUserService implements ILocalBasicUserService {
    public static final LocalBasicUserService INSTANCE = new LocalBasicUserService();
    public final /* synthetic */ ILocalBasicUserService $$delegate_0 = LocalBasicUserServiceImpl.createILocalBasicUserServicebyMonsterPlugin(false);

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void cleanUserListCache(SceneType sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        this.$$delegate_0.cleanUserListCache(sceneType);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public String convertChineseToPinyin(String str) {
        return this.$$delegate_0.convertChineseToPinyin(str);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public String convertChineseToPinyinInitial(String str) {
        return this.$$delegate_0.convertChineseToPinyinInitial(str);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public String convertPinyinToChinese(String str, String str2, String str3, String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        return this.$$delegate_0.convertPinyinToChinese(str, str2, str3, keyword);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void dealLocalBasicUserTaskOnAppLaunch() {
        this.$$delegate_0.dealLocalBasicUserTaskOnAppLaunch();
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void deleteUser(String secUid, SceneType sceneType) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        this.$$delegate_0.deleteUser(secUid, sceneType);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void fetchAndUpdateDb(SceneType sceneType, int i) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        this.$$delegate_0.fetchAndUpdateDb(sceneType, i);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public int getFetchStatus(SceneType sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        return this.$$delegate_0.getFetchStatus(sceneType);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public String getLocalBasicUserDisplayName(LocalBasicUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return this.$$delegate_0.getLocalBasicUserDisplayName(user);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public String getLocalBasicUserRemarkName(LocalBasicUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return this.$$delegate_0.getLocalBasicUserRemarkName(user);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void initUserListCache(SceneType sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        this.$$delegate_0.initUserListCache(sceneType);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void registerFetchBasicUserStatusChanged(SceneType sceneType, Observer<Integer> fetchBasicUserStatusChangedListener) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(fetchBasicUserStatusChangedListener, "fetchBasicUserStatusChangedListener");
        this.$$delegate_0.registerFetchBasicUserStatusChanged(sceneType, fetchBasicUserStatusChangedListener);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void registerUpdateDatabaseFollowStatusTask() {
        this.$$delegate_0.registerUpdateDatabaseFollowStatusTask();
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public List<LocalBasicUser> searchUserList(String keyWord, SceneType sceneType) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        return this.$$delegate_0.searchUserList(keyWord, sceneType);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void unregisterFetchBasicUserStatusChanged(SceneType sceneType, Observer<Integer> fetchBasicUserStatusChangedListener) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(fetchBasicUserStatusChangedListener, "fetchBasicUserStatusChangedListener");
        this.$$delegate_0.unregisterFetchBasicUserStatusChanged(sceneType, fetchBasicUserStatusChangedListener);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void updateCacheFollowStatus(List<? extends User> list) {
        this.$$delegate_0.updateCacheFollowStatus(list);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void updateUserFollowStatus(String secUid, int i, SceneType sceneType) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        this.$$delegate_0.updateUserFollowStatus(secUid, i, sceneType);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void updateUserRemarkName(String secUid, String remarkName, SceneType sceneType) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(remarkName, "remarkName");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        this.$$delegate_0.updateUserRemarkName(secUid, remarkName, sceneType);
    }
}
