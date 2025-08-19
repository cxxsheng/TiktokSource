package com.ss.android.ugc.aweme.privacy.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CommonPanelParams {
    public static final Companion Companion = new Companion(0);
    public boolean autoSelectLastUser;
    public Aweme aweme;
    public String awemeId;
    public String bottomText;
    public int enterFrom;
    public boolean justSearchFriends;
    public Observable<LastSelectInfo> lastSelectData;
    public List<User> lastSelectList;
    public int listPageSize;
    public String mEnterFrom;
    public int maxSelectSize;
    public boolean needFilterBlackList;
    public boolean needFilterNotSeeMe;
    public int searchPageSize;
    public Function5<? super Integer, ? super User, ? super Boolean, ? super List<User>, ? super List<User>, Boolean> selfCheck;
    public String title;
    public UserSelectCallBack userSelectCallBack;
    public UserSelectSceneConfig userSelectSceneConfig;

    @Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "LongPressCheckPanelParams.build()", imports = {""}))
    public static final class Builder {
        public boolean autoSelectLastUser;
        public Aweme aweme;
        public String awemeId;
        public String bottomText;
        public final UserSelectCallBack callBack;
        public int enterFrom;
        public boolean justSearchFriends;
        public Observable<LastSelectInfo> lastSelectData;
        public List<User> lastSelectList;
        public int listPageSize;
        public String mEnterFrom;
        public int maxSelectSize;
        public boolean needFilterBlackList;
        public boolean needFilterNotSeeMe;
        public int searchPageSize;
        public Function5<? super Integer, ? super User, ? super Boolean, ? super List<User>, ? super List<User>, Boolean> selfCheck;
        public String title;
        public UserSelectSceneConfig userSelectSceneConfig;

        public final boolean getAutoSelectLastUser() {
            return this.autoSelectLastUser;
        }

        public final Aweme getAweme() {
            return this.aweme;
        }

        public final String getAwemeId() {
            return this.awemeId;
        }

        public final String getBottomText() {
            return this.bottomText;
        }

        public final UserSelectCallBack getCallBack() {
            return this.callBack;
        }

        public final int getEnterFrom() {
            return this.enterFrom;
        }

        public final boolean getJustSearchFriends() {
            return this.justSearchFriends;
        }

        public final Observable<LastSelectInfo> getLastSelectData() {
            return this.lastSelectData;
        }

        public final List<User> getLastSelectList() {
            return this.lastSelectList;
        }

        public final int getListPageSize() {
            return this.listPageSize;
        }

        public final String getMEnterFrom() {
            return this.mEnterFrom;
        }

        public final int getMaxSelectSize() {
            return this.maxSelectSize;
        }

        public final boolean getNeedFilterBlackList() {
            return this.needFilterBlackList;
        }

        public final boolean getNeedFilterNotSeeMe() {
            return this.needFilterNotSeeMe;
        }

        public final int getSearchPageSize() {
            return this.searchPageSize;
        }

        public final Function5<Integer, User, Boolean, List<User>, List<User>, Boolean> getSelfCheck() {
            return this.selfCheck;
        }

        public final String getTitle() {
            return this.title;
        }

        public final UserSelectSceneConfig getUserSelectSceneConfig() {
            return this.userSelectSceneConfig;
        }

        public final CommonPanelParams build() {
            return new CommonPanelParams(this);
        }

        public final void setAutoSelectLastUser(boolean z) {
            this.autoSelectLastUser = z;
        }

        public final void setAweme(Aweme aweme) {
            this.aweme = aweme;
        }

        public final void setAwemeId(String str) {
            this.awemeId = str;
        }

        public final void setEnterFrom(int i) {
            this.enterFrom = i;
        }

        public final void setJustSearchFriends(boolean z) {
            this.justSearchFriends = z;
        }

        public final void setLastSelectList(List<User> list) {
            this.lastSelectList = list;
        }

        public final void setListPageSize(int i) {
            this.listPageSize = i;
        }

        public final void setMEnterFrom(String str) {
            this.mEnterFrom = str;
        }

        public final void setMaxSelectSize(int i) {
            this.maxSelectSize = i;
        }

        public final void setNeedFilterBlackList(boolean z) {
            this.needFilterBlackList = z;
        }

        public final void setNeedFilterNotSeeMe(boolean z) {
            this.needFilterNotSeeMe = z;
        }

        public final void setSearchPageSize(int i) {
            this.searchPageSize = i;
        }

        public final void setSelfCheck(Function5<? super Integer, ? super User, ? super Boolean, ? super List<User>, ? super List<User>, Boolean> function5) {
            this.selfCheck = function5;
        }

        public final void setBottomText(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.bottomText = str;
        }

        public final void setLastSelectData(Observable<LastSelectInfo> observable) {
            Intrinsics.checkNotNullParameter(observable, "<set-?>");
            this.lastSelectData = observable;
        }

        public final void setTitle(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.title = str;
        }

        public final void setUserSelectSceneConfig(UserSelectSceneConfig userSelectSceneConfig) {
            Intrinsics.checkNotNullParameter(userSelectSceneConfig, "<set-?>");
            this.userSelectSceneConfig = userSelectSceneConfig;
        }

        public Builder(UserSelectCallBack callBack) {
            Intrinsics.checkNotNullParameter(callBack, "callBack");
            this.callBack = callBack;
            this.title = "";
            this.bottomText = "";
            this.maxSelectSize = 100;
            this.searchPageSize = 20;
            this.listPageSize = 30;
            this.needFilterNotSeeMe = true;
            this.autoSelectLastUser = true;
            Observable<LastSelectInfo> observableEmpty = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
            this.lastSelectData = observableEmpty;
            this.lastSelectList = new ArrayList();
            this.userSelectSceneConfig = new UserSelectSceneConfig(0);
        }
    }

    public final boolean getAutoSelectLastUser() {
        return this.autoSelectLastUser;
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getBottomText() {
        return this.bottomText;
    }

    public final int getEnterFrom() {
        return this.enterFrom;
    }

    public final boolean getJustSearchFriends() {
        return this.justSearchFriends;
    }

    public final Observable<LastSelectInfo> getLastSelectData() {
        return this.lastSelectData;
    }

    public final List<User> getLastSelectList() {
        return this.lastSelectList;
    }

    public final int getListPageSize() {
        return this.listPageSize;
    }

    public final String getMEnterFrom() {
        return this.mEnterFrom;
    }

    public final int getMaxSelectSize() {
        return this.maxSelectSize;
    }

    public final boolean getNeedFilterBlackList() {
        return this.needFilterBlackList;
    }

    public final boolean getNeedFilterNotSeeMe() {
        return this.needFilterNotSeeMe;
    }

    public final int getSearchPageSize() {
        return this.searchPageSize;
    }

    public final Function5<Integer, User, Boolean, List<User>, List<User>, Boolean> getSelfCheck() {
        return this.selfCheck;
    }

    public final String getTitle() {
        return this.title;
    }

    public final UserSelectCallBack getUserSelectCallBack() {
        return this.userSelectCallBack;
    }

    public final UserSelectSceneConfig getUserSelectSceneConfig() {
        return this.userSelectSceneConfig;
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public CommonPanelParams() {
        this.title = "";
        this.bottomText = "";
    }

    public final void setAutoSelectLastUser(boolean z) {
        this.autoSelectLastUser = z;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setEnterFrom(int i) {
        this.enterFrom = i;
    }

    public final void setJustSearchFriends(boolean z) {
        this.justSearchFriends = z;
    }

    public final void setLastSelectData(Observable<LastSelectInfo> observable) {
        this.lastSelectData = observable;
    }

    public final void setLastSelectList(List<User> list) {
        this.lastSelectList = list;
    }

    public final void setListPageSize(int i) {
        this.listPageSize = i;
    }

    public final void setMEnterFrom(String str) {
        this.mEnterFrom = str;
    }

    public final void setMaxSelectSize(int i) {
        this.maxSelectSize = i;
    }

    public final void setNeedFilterBlackList(boolean z) {
        this.needFilterBlackList = z;
    }

    public final void setNeedFilterNotSeeMe(boolean z) {
        this.needFilterNotSeeMe = z;
    }

    public final void setSearchPageSize(int i) {
        this.searchPageSize = i;
    }

    public final void setSelfCheck(Function5<? super Integer, ? super User, ? super Boolean, ? super List<User>, ? super List<User>, Boolean> function5) {
        this.selfCheck = function5;
    }

    public final void setUserSelectCallBack(UserSelectCallBack userSelectCallBack) {
        this.userSelectCallBack = userSelectCallBack;
    }

    public final void setUserSelectSceneConfig(UserSelectSceneConfig userSelectSceneConfig) {
        this.userSelectSceneConfig = userSelectSceneConfig;
    }

    public final void setBottomText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bottomText = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public CommonPanelParams(Builder builder) {
        this();
        this.title = builder.getTitle();
        this.bottomText = builder.getBottomText();
        this.aweme = builder.getAweme();
        this.awemeId = builder.getAwemeId();
        this.mEnterFrom = builder.getMEnterFrom();
        this.maxSelectSize = builder.getMaxSelectSize();
        this.searchPageSize = builder.getSearchPageSize();
        this.listPageSize = builder.getListPageSize();
        this.needFilterBlackList = builder.getNeedFilterBlackList();
        this.needFilterNotSeeMe = builder.getNeedFilterNotSeeMe();
        this.autoSelectLastUser = builder.getAutoSelectLastUser();
        this.lastSelectData = builder.getLastSelectData();
        this.lastSelectList = builder.getLastSelectList();
        this.justSearchFriends = builder.getJustSearchFriends();
        this.userSelectCallBack = builder.getCallBack();
        this.selfCheck = builder.getSelfCheck();
        this.userSelectSceneConfig = builder.getUserSelectSceneConfig();
        this.enterFrom = builder.getEnterFrom();
    }
}
