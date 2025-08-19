package com.ss.android.ugc.aweme.privacy.permissionpanel;

import X.C0WTF;
import X.C2255661DAj;
import android.content.DialogInterface;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionAwemeType;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PermissionPanelParams {
    public static final C2255661DAj Companion = new Object() { // from class: X.1DAj
    };
    public final boolean allowRecommend;
    public final String awemeId;
    public final int awemeType;
    public final boolean banDismissAfterClick;
    public final Function0<Boolean> blockPermissionChangeAction;
    public final int bottomWindowAnimRes;
    public final List<PermissionItemType> disablePermissionItemTypeList;
    public final List<String> dontShareSelectUidList;
    public final List<User> excludeUserList;
    public final Map<String, Object> extraMobMap;
    public final boolean fromSocialCamera;
    public final boolean hasScheduledPublish;
    public final Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> initAdvancedSettingsAction;
    public final int initPermission;
    public LifecycleOwner innerLifecycleOwner;
    public final boolean isCompilation;
    public final boolean isCouldModifyCommentPermission;
    public final boolean isDyliteNewChallenge;
    public final boolean isFromAdAuth;
    public final boolean isLivePlayBack;
    public final boolean isMeteor;
    public final boolean isMoment;
    public final Boolean isNeedTopBar;
    public final boolean isPaidToWatch;
    public final boolean isShouldShowRewardPermission;
    public final boolean isSpecifyAdType;
    public final boolean isStory;
    public final boolean isTipForPrivacy;
    public final boolean needRequestPartSee;
    public final boolean needShowAdvanceSettingsItem;
    public final boolean needShowHeaderText;
    public final boolean needShowPanelDescription;
    public final boolean needShowPanelFooter;
    public final boolean needShowPanelTitle;
    public final boolean needStore;
    public final DialogInterface.OnDismissListener onDismissListener;
    public final Function1<PermissionPanelResult, Unit> onResultListener;
    public final LifecycleOwner outerLifecycleOwner;
    public C0WTF panelContext;
    public final List<User> partSeeUserList;
    public final PermissionAwemeType permissionAwemeType;
    public final PermissionPanelScene scene;
    public final boolean shouldShowCloseFriendsGuide;

    public final PermissionPanelParams copy(LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2, C0WTF panelContext, String str, int i, PermissionAwemeType permissionAwemeType, int i2, PermissionPanelScene scene, boolean z, int i3, Boolean bool, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Function0<Boolean> function0, List<PermissionItemType> disablePermissionItemTypeList, boolean z7, Function1<? super PermissionPanelResult, Unit> function1, DialogInterface.OnDismissListener onDismissListener, Function3<? super Boolean, ? super Integer, ? super PopupWindow.OnDismissListener, Unit> function3, List<String> dontShareSelectUidList, List<User> excludeUserList, List<User> partSeeUserList, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, Map<String, ? extends Object> extraMobMap) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        Intrinsics.checkNotNullParameter(permissionAwemeType, "permissionAwemeType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(disablePermissionItemTypeList, "disablePermissionItemTypeList");
        Intrinsics.checkNotNullParameter(dontShareSelectUidList, "dontShareSelectUidList");
        Intrinsics.checkNotNullParameter(excludeUserList, "excludeUserList");
        Intrinsics.checkNotNullParameter(partSeeUserList, "partSeeUserList");
        Intrinsics.checkNotNullParameter(extraMobMap, "extraMobMap");
        return new PermissionPanelParams(lifecycleOwner, lifecycleOwner2, panelContext, str, i, permissionAwemeType, i2, scene, z, i3, bool, z2, z3, z4, z5, z6, function0, disablePermissionItemTypeList, z7, function1, onDismissListener, function3, dontShareSelectUidList, excludeUserList, partSeeUserList, z8, z9, z10, z11, z12, z13, z14, z15, z16, z17, z18, z19, z20, z21, z22, z23, z24, extraMobMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PermissionPanelParams)) {
            return false;
        }
        PermissionPanelParams permissionPanelParams = (PermissionPanelParams) obj;
        return Intrinsics.areEqual(this.outerLifecycleOwner, permissionPanelParams.outerLifecycleOwner) && Intrinsics.areEqual(this.innerLifecycleOwner, permissionPanelParams.innerLifecycleOwner) && Intrinsics.areEqual(this.panelContext, permissionPanelParams.panelContext) && Intrinsics.areEqual(this.awemeId, permissionPanelParams.awemeId) && this.awemeType == permissionPanelParams.awemeType && this.permissionAwemeType == permissionPanelParams.permissionAwemeType && this.initPermission == permissionPanelParams.initPermission && this.scene == permissionPanelParams.scene && this.needShowPanelFooter == permissionPanelParams.needShowPanelFooter && this.bottomWindowAnimRes == permissionPanelParams.bottomWindowAnimRes && Intrinsics.areEqual(this.isNeedTopBar, permissionPanelParams.isNeedTopBar) && this.needShowPanelDescription == permissionPanelParams.needShowPanelDescription && this.needShowPanelTitle == permissionPanelParams.needShowPanelTitle && this.needShowHeaderText == permissionPanelParams.needShowHeaderText && this.needShowAdvanceSettingsItem == permissionPanelParams.needShowAdvanceSettingsItem && this.needStore == permissionPanelParams.needStore && Intrinsics.areEqual(this.blockPermissionChangeAction, permissionPanelParams.blockPermissionChangeAction) && Intrinsics.areEqual(this.disablePermissionItemTypeList, permissionPanelParams.disablePermissionItemTypeList) && this.banDismissAfterClick == permissionPanelParams.banDismissAfterClick && Intrinsics.areEqual(this.onResultListener, permissionPanelParams.onResultListener) && Intrinsics.areEqual(this.onDismissListener, permissionPanelParams.onDismissListener) && Intrinsics.areEqual(this.initAdvancedSettingsAction, permissionPanelParams.initAdvancedSettingsAction) && Intrinsics.areEqual(this.dontShareSelectUidList, permissionPanelParams.dontShareSelectUidList) && Intrinsics.areEqual(this.excludeUserList, permissionPanelParams.excludeUserList) && Intrinsics.areEqual(this.partSeeUserList, permissionPanelParams.partSeeUserList) && this.isStory == permissionPanelParams.isStory && this.isMoment == permissionPanelParams.isMoment && this.isMeteor == permissionPanelParams.isMeteor && this.isCouldModifyCommentPermission == permissionPanelParams.isCouldModifyCommentPermission && this.isShouldShowRewardPermission == permissionPanelParams.isShouldShowRewardPermission && this.isLivePlayBack == permissionPanelParams.isLivePlayBack && this.isSpecifyAdType == permissionPanelParams.isSpecifyAdType && this.allowRecommend == permissionPanelParams.allowRecommend && this.isTipForPrivacy == permissionPanelParams.isTipForPrivacy && this.isPaidToWatch == permissionPanelParams.isPaidToWatch && this.isCompilation == permissionPanelParams.isCompilation && this.isFromAdAuth == permissionPanelParams.isFromAdAuth && this.isDyliteNewChallenge == permissionPanelParams.isDyliteNewChallenge && this.shouldShowCloseFriendsGuide == permissionPanelParams.shouldShowCloseFriendsGuide && this.needRequestPartSee == permissionPanelParams.needRequestPartSee && this.hasScheduledPublish == permissionPanelParams.hasScheduledPublish && this.fromSocialCamera == permissionPanelParams.fromSocialCamera && Intrinsics.areEqual(this.extraMobMap, permissionPanelParams.extraMobMap);
    }

    public int hashCode() {
        LifecycleOwner lifecycleOwner = this.outerLifecycleOwner;
        int iHashCode = (lifecycleOwner == null ? 0 : lifecycleOwner.hashCode()) * 31;
        LifecycleOwner lifecycleOwner2 = this.innerLifecycleOwner;
        int iHashCode2 = (((iHashCode + (lifecycleOwner2 == null ? 0 : lifecycleOwner2.hashCode())) * 31) + this.panelContext.hashCode()) * 31;
        String str = this.awemeId;
        int iHashCode3 = (((((((((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.awemeType) * 31) + this.permissionAwemeType.hashCode()) * 31) + this.initPermission) * 31) + this.scene.hashCode()) * 31) + (this.needShowPanelFooter ? 1231 : 1237)) * 31) + this.bottomWindowAnimRes) * 31;
        Boolean bool = this.isNeedTopBar;
        int iHashCode4 = (((((((((((iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31) + (this.needShowPanelDescription ? 1231 : 1237)) * 31) + (this.needShowPanelTitle ? 1231 : 1237)) * 31) + (this.needShowHeaderText ? 1231 : 1237)) * 31) + (this.needShowAdvanceSettingsItem ? 1231 : 1237)) * 31) + (this.needStore ? 1231 : 1237)) * 31;
        Function0<Boolean> function0 = this.blockPermissionChangeAction;
        int iHashCode5 = (((((iHashCode4 + (function0 == null ? 0 : function0.hashCode())) * 31) + this.disablePermissionItemTypeList.hashCode()) * 31) + (this.banDismissAfterClick ? 1231 : 1237)) * 31;
        Function1<PermissionPanelResult, Unit> function1 = this.onResultListener;
        int iHashCode6 = (iHashCode5 + (function1 == null ? 0 : function1.hashCode())) * 31;
        DialogInterface.OnDismissListener onDismissListener = this.onDismissListener;
        int iHashCode7 = (iHashCode6 + (onDismissListener == null ? 0 : onDismissListener.hashCode())) * 31;
        Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> function3 = this.initAdvancedSettingsAction;
        return ((((((((((((((((((((((((((((((((((((((((((iHashCode7 + (function3 != null ? function3.hashCode() : 0)) * 31) + this.dontShareSelectUidList.hashCode()) * 31) + this.excludeUserList.hashCode()) * 31) + this.partSeeUserList.hashCode()) * 31) + (this.isStory ? 1231 : 1237)) * 31) + (this.isMoment ? 1231 : 1237)) * 31) + (this.isMeteor ? 1231 : 1237)) * 31) + (this.isCouldModifyCommentPermission ? 1231 : 1237)) * 31) + (this.isShouldShowRewardPermission ? 1231 : 1237)) * 31) + (this.isLivePlayBack ? 1231 : 1237)) * 31) + (this.isSpecifyAdType ? 1231 : 1237)) * 31) + (this.allowRecommend ? 1231 : 1237)) * 31) + (this.isTipForPrivacy ? 1231 : 1237)) * 31) + (this.isPaidToWatch ? 1231 : 1237)) * 31) + (this.isCompilation ? 1231 : 1237)) * 31) + (this.isFromAdAuth ? 1231 : 1237)) * 31) + (this.isDyliteNewChallenge ? 1231 : 1237)) * 31) + (this.shouldShowCloseFriendsGuide ? 1231 : 1237)) * 31) + (this.needRequestPartSee ? 1231 : 1237)) * 31) + (this.hasScheduledPublish ? 1231 : 1237)) * 31) + (this.fromSocialCamera ? 1231 : 1237)) * 31) + this.extraMobMap.hashCode();
    }

    public String toString() {
        return "PermissionPanelParams(outerLifecycleOwner=" + this.outerLifecycleOwner + ", innerLifecycleOwner=" + this.innerLifecycleOwner + ", panelContext=" + this.panelContext + ", awemeId=" + this.awemeId + ", awemeType=" + this.awemeType + ", permissionAwemeType=" + this.permissionAwemeType + ", initPermission=" + this.initPermission + ", scene=" + this.scene + ", needShowPanelFooter=" + this.needShowPanelFooter + ", bottomWindowAnimRes=" + this.bottomWindowAnimRes + ", isNeedTopBar=" + this.isNeedTopBar + ", needShowPanelDescription=" + this.needShowPanelDescription + ", needShowPanelTitle=" + this.needShowPanelTitle + ", needShowHeaderText=" + this.needShowHeaderText + ", needShowAdvanceSettingsItem=" + this.needShowAdvanceSettingsItem + ", needStore=" + this.needStore + ", blockPermissionChangeAction=" + this.blockPermissionChangeAction + ", disablePermissionItemTypeList=" + this.disablePermissionItemTypeList + ", banDismissAfterClick=" + this.banDismissAfterClick + ", onResultListener=" + this.onResultListener + ", onDismissListener=" + this.onDismissListener + ", initAdvancedSettingsAction=" + this.initAdvancedSettingsAction + ", dontShareSelectUidList=" + this.dontShareSelectUidList + ", excludeUserList=" + this.excludeUserList + ", partSeeUserList=" + this.partSeeUserList + ", isStory=" + this.isStory + ", isMoment=" + this.isMoment + ", isMeteor=" + this.isMeteor + ", isCouldModifyCommentPermission=" + this.isCouldModifyCommentPermission + ", isShouldShowRewardPermission=" + this.isShouldShowRewardPermission + ", isLivePlayBack=" + this.isLivePlayBack + ", isSpecifyAdType=" + this.isSpecifyAdType + ", allowRecommend=" + this.allowRecommend + ", isTipForPrivacy=" + this.isTipForPrivacy + ", isPaidToWatch=" + this.isPaidToWatch + ", isCompilation=" + this.isCompilation + ", isFromAdAuth=" + this.isFromAdAuth + ", isDyliteNewChallenge=" + this.isDyliteNewChallenge + ", shouldShowCloseFriendsGuide=" + this.shouldShowCloseFriendsGuide + ", needRequestPartSee=" + this.needRequestPartSee + ", hasScheduledPublish=" + this.hasScheduledPublish + ", fromSocialCamera=" + this.fromSocialCamera + ", extraMobMap=" + this.extraMobMap + ')';
    }

    public final boolean getAllowRecommend() {
        return this.allowRecommend;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final int getAwemeType() {
        return this.awemeType;
    }

    public final boolean getBanDismissAfterClick() {
        return this.banDismissAfterClick;
    }

    public final Function0<Boolean> getBlockPermissionChangeAction() {
        return this.blockPermissionChangeAction;
    }

    public final int getBottomWindowAnimRes() {
        return this.bottomWindowAnimRes;
    }

    public final List<PermissionItemType> getDisablePermissionItemTypeList() {
        return this.disablePermissionItemTypeList;
    }

    public final List<String> getDontShareSelectUidList() {
        return this.dontShareSelectUidList;
    }

    public final List<User> getExcludeUserList() {
        return this.excludeUserList;
    }

    public final Map<String, Object> getExtraMobMap() {
        return this.extraMobMap;
    }

    public final boolean getFromSocialCamera() {
        return this.fromSocialCamera;
    }

    public final boolean getHasScheduledPublish() {
        return this.hasScheduledPublish;
    }

    public final Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> getInitAdvancedSettingsAction() {
        return this.initAdvancedSettingsAction;
    }

    public final int getInitPermission() {
        return this.initPermission;
    }

    public final LifecycleOwner getInnerLifecycleOwner() {
        return this.innerLifecycleOwner;
    }

    public final boolean getNeedRequestPartSee() {
        return this.needRequestPartSee;
    }

    public final boolean getNeedShowAdvanceSettingsItem() {
        return this.needShowAdvanceSettingsItem;
    }

    public final boolean getNeedShowHeaderText() {
        return this.needShowHeaderText;
    }

    public final boolean getNeedShowPanelDescription() {
        return this.needShowPanelDescription;
    }

    public final boolean getNeedShowPanelFooter() {
        return this.needShowPanelFooter;
    }

    public final boolean getNeedShowPanelTitle() {
        return this.needShowPanelTitle;
    }

    public final boolean getNeedStore() {
        return this.needStore;
    }

    public final DialogInterface.OnDismissListener getOnDismissListener() {
        return this.onDismissListener;
    }

    public final Function1<PermissionPanelResult, Unit> getOnResultListener() {
        return this.onResultListener;
    }

    public final LifecycleOwner getOuterLifecycleOwner() {
        return this.outerLifecycleOwner;
    }

    public final C0WTF getPanelContext() {
        return this.panelContext;
    }

    public final List<User> getPartSeeUserList() {
        return this.partSeeUserList;
    }

    public final PermissionAwemeType getPermissionAwemeType() {
        return this.permissionAwemeType;
    }

    public final PermissionPanelScene getScene() {
        return this.scene;
    }

    public final boolean getShouldShowCloseFriendsGuide() {
        return this.shouldShowCloseFriendsGuide;
    }

    public final boolean isCompilation() {
        return this.isCompilation;
    }

    public final boolean isCouldModifyCommentPermission() {
        return this.isCouldModifyCommentPermission;
    }

    public final boolean isDyliteNewChallenge() {
        return this.isDyliteNewChallenge;
    }

    public final boolean isFromAdAuth() {
        return this.isFromAdAuth;
    }

    public final boolean isLivePlayBack() {
        return this.isLivePlayBack;
    }

    public final boolean isMeteor() {
        return this.isMeteor;
    }

    public final boolean isMoment() {
        return this.isMoment;
    }

    public final Boolean isNeedTopBar() {
        return this.isNeedTopBar;
    }

    public final boolean isPaidToWatch() {
        return this.isPaidToWatch;
    }

    public final boolean isShouldShowRewardPermission() {
        return this.isShouldShowRewardPermission;
    }

    public final boolean isSpecifyAdType() {
        return this.isSpecifyAdType;
    }

    public final boolean isStory() {
        return this.isStory;
    }

    public final boolean isTipForPrivacy() {
        return this.isTipForPrivacy;
    }

    public final boolean isPublishScene() {
        PermissionPanelScene permissionPanelScene = this.scene;
        if (permissionPanelScene != PermissionPanelScene.PUBLISH && permissionPanelScene != PermissionPanelScene.DRAFT) {
            return false;
        }
        return true;
    }

    public final boolean isConsumerScene() {
        PermissionPanelScene permissionPanelScene = this.scene;
        if (permissionPanelScene != PermissionPanelScene.DETAIL && permissionPanelScene != PermissionPanelScene.LONG_PRESS_MENU && permissionPanelScene != PermissionPanelScene.MODIFY) {
            return false;
        }
        return true;
    }

    public final FragmentManager getFragmentManager() {
        FragmentActivity fragmentActivity;
        Fragment fragment;
        FragmentManager childFragmentManager;
        LifecycleOwner lifecycleOwner = this.outerLifecycleOwner;
        if ((lifecycleOwner instanceof Fragment) && (fragment = (Fragment) lifecycleOwner) != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
            return childFragmentManager;
        }
        LifecycleOwner lifecycleOwner2 = this.outerLifecycleOwner;
        if (!(lifecycleOwner2 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) lifecycleOwner2) == null) {
            return null;
        }
        return fragmentActivity.getSupportFragmentManager();
    }

    public final boolean useNewPermissionStatus() {
        int i;
        if (!this.isStory && (i = this.initPermission) != 146 && i != 164 && !PrivacyPermissionService.LIZIZ.LJJLIIIJJI(Integer.valueOf(i)) && !this.fromSocialCamera) {
            return false;
        }
        return true;
    }

    public PermissionPanelParams() {
        this(null, null, new C0WTF(), null, 0, PermissionAwemeType.NORMAL, PermissionItemType.NONE.getValue(), PermissionPanelScene.DETAIL, false, -1, null, false, false, false, false, false, null, new ArrayList(), false, null, null, null, new ArrayList(), new ArrayList(), new ArrayList(), false, false, false, false, false, false, false, true, false, false, false, false, false, false, false, false, false, new LinkedHashMap());
    }

    public static final class Builder {
        public String awemeId;
        public int awemeType;
        public boolean banDismissAfterClick;
        public Function0<Boolean> blockPermissionChangeAction;
        public boolean fromSocialCamera;
        public boolean hasScheduledPublish;
        public Function3<? super Boolean, ? super Integer, ? super PopupWindow.OnDismissListener, Unit> initAdvancedSettingsAction;
        public boolean isCompilation;
        public boolean isCouldModifyCommentPermission;
        public boolean isDyliteNewChallenge;
        public boolean isFromAdAuth;
        public boolean isLivePlayBack;
        public boolean isMeteor;
        public boolean isMoment;
        public Boolean isNeedTopBar;
        public boolean isPaidToWatch;
        public boolean isShouldShowRewardPermission;
        public boolean isSpecifyAdType;
        public boolean isStory;
        public boolean isTipForPrivacy;
        public boolean needRequestPartSee;
        public boolean needShowAdvanceSettingsItem;
        public boolean needShowHeaderText;
        public boolean needShowPanelDescription;
        public boolean needShowPanelFooter;
        public boolean needShowPanelTitle;
        public boolean needStore;
        public DialogInterface.OnDismissListener onDismissListener;
        public Function1<? super PermissionPanelResult, Unit> onResultListener;
        public LifecycleOwner outerLifecycleOwner;
        public boolean shouldShowCloseFriendsGuide;
        public PermissionAwemeType permissionAwemeType = PermissionAwemeType.NORMAL;
        public int initPermission = PermissionItemType.NONE.getValue();
        public PermissionPanelScene scene = PermissionPanelScene.DETAIL;
        public int bottomWindowAnimRes = -1;
        public List<PermissionItemType> disablePermissionItemTypeList = new ArrayList();
        public List<String> dontShareSelectUidList = new ArrayList();
        public List<User> excludeUserList = new ArrayList();
        public List<User> partSeeUserList = new ArrayList();
        public boolean allowRecommend = true;
        public Map<String, ? extends Object> extraMobMap = new LinkedHashMap();

        public final PermissionPanelParams build() {
            return new PermissionPanelParams(this.outerLifecycleOwner, null, new C0WTF(), this.awemeId, this.awemeType, this.permissionAwemeType, this.initPermission, this.scene, this.needShowPanelFooter, this.bottomWindowAnimRes, this.isNeedTopBar, this.needShowPanelDescription, this.needShowPanelTitle, this.needShowHeaderText, this.needShowAdvanceSettingsItem, this.needStore, this.blockPermissionChangeAction, this.disablePermissionItemTypeList, this.banDismissAfterClick, this.onResultListener, this.onDismissListener, this.initAdvancedSettingsAction, this.dontShareSelectUidList, this.excludeUserList, this.partSeeUserList, this.isStory, this.isMoment, this.isMeteor, this.isCouldModifyCommentPermission, this.isShouldShowRewardPermission, this.isLivePlayBack, this.isSpecifyAdType, this.allowRecommend, this.isTipForPrivacy, this.isPaidToWatch, this.isCompilation, this.isFromAdAuth, this.isDyliteNewChallenge, this.shouldShowCloseFriendsGuide, this.needRequestPartSee, this.hasScheduledPublish, this.fromSocialCamera, this.extraMobMap);
        }

        public final Builder allowRecommend(boolean z) {
            this.allowRecommend = z;
            return this;
        }

        public final Builder awemeId(String str) {
            this.awemeId = str;
            return this;
        }

        public final Builder awemeType(int i) {
            this.awemeType = i;
            return this;
        }

        public final Builder banDismissAfterClick(boolean z) {
            this.banDismissAfterClick = z;
            return this;
        }

        public final Builder blockPermissionChangeAction(Function0<Boolean> function0) {
            this.blockPermissionChangeAction = function0;
            return this;
        }

        public final Builder bottomWindowAnimRes(int i) {
            this.bottomWindowAnimRes = i;
            return this;
        }

        public final Builder fromSocialCamera(boolean z) {
            this.fromSocialCamera = z;
            return this;
        }

        public final Builder hasScheduledPublish(boolean z) {
            this.hasScheduledPublish = z;
            return this;
        }

        public final Builder initAdvancedSettingsAction(Function3<? super Boolean, ? super Integer, ? super PopupWindow.OnDismissListener, Unit> function3) {
            this.initAdvancedSettingsAction = function3;
            return this;
        }

        public final Builder initPermission(int i) {
            this.initPermission = i;
            return this;
        }

        public final Builder isCompilation(boolean z) {
            this.isCompilation = z;
            return this;
        }

        public final Builder isCouldModifyCommentPermission(boolean z) {
            this.isCouldModifyCommentPermission = z;
            return this;
        }

        public final Builder isDyliteNewChallenge(boolean z) {
            this.isDyliteNewChallenge = z;
            return this;
        }

        public final Builder isFromAdAuth(boolean z) {
            this.isFromAdAuth = z;
            return this;
        }

        public final Builder isLivePlayBack(boolean z) {
            this.isLivePlayBack = z;
            return this;
        }

        public final Builder isMeteor(boolean z) {
            this.isMeteor = z;
            return this;
        }

        public final Builder isMoment(boolean z) {
            this.isMoment = z;
            return this;
        }

        public final Builder isNeedTopBar(Boolean bool) {
            this.isNeedTopBar = bool;
            return this;
        }

        public final Builder isPaidToWatch(boolean z) {
            this.isPaidToWatch = z;
            return this;
        }

        public final Builder isShouldShowRewardPermission(boolean z) {
            this.isShouldShowRewardPermission = z;
            return this;
        }

        public final Builder isSpecifyAdType(boolean z) {
            this.isSpecifyAdType = z;
            return this;
        }

        public final Builder isStory(boolean z) {
            this.isStory = z;
            return this;
        }

        public final Builder isTipForPrivacy(boolean z) {
            this.isTipForPrivacy = z;
            return this;
        }

        public final Builder lifecycleOwner(LifecycleOwner lifecycleOwner) {
            this.outerLifecycleOwner = lifecycleOwner;
            return this;
        }

        public final Builder needRequestPartSee(boolean z) {
            this.needRequestPartSee = z;
            return this;
        }

        public final Builder needShowAdvanceSettingsItem(boolean z) {
            this.needShowAdvanceSettingsItem = z;
            return this;
        }

        public final Builder needShowHeaderText(boolean z) {
            this.needShowHeaderText = z;
            return this;
        }

        public final Builder needShowPanelDescription(boolean z) {
            this.needShowPanelDescription = z;
            return this;
        }

        public final Builder needShowPanelFooter(boolean z) {
            this.needShowPanelFooter = z;
            return this;
        }

        public final Builder needShowPanelTitle(boolean z) {
            this.needShowPanelTitle = z;
            return this;
        }

        public final Builder needStore(boolean z) {
            this.needStore = z;
            return this;
        }

        public final Builder onDismissListener(DialogInterface.OnDismissListener onDismissListener) {
            this.onDismissListener = onDismissListener;
            return this;
        }

        public final Builder onResultListener(Function1<? super PermissionPanelResult, Unit> function1) {
            this.onResultListener = function1;
            return this;
        }

        public final Builder shouldShowCloseFriendsGuide(boolean z) {
            this.shouldShowCloseFriendsGuide = z;
            return this;
        }

        public final Builder permissionAwemeType(PermissionAwemeType permissionAwemeType) {
            Intrinsics.checkNotNullParameter(permissionAwemeType, "permissionAwemeType");
            this.permissionAwemeType = permissionAwemeType;
            return this;
        }

        public final Builder scene(PermissionPanelScene scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            this.scene = scene;
            return this;
        }

        public final Builder disablePermissionItemTypeList(List<? extends PermissionItemType> types) {
            Intrinsics.checkNotNullParameter(types, "types");
            this.disablePermissionItemTypeList = CollectionsKt___CollectionsKt.toMutableList((Collection) types);
            return this;
        }

        public final Builder dontShareSelectUidList(List<String> uidList) {
            Intrinsics.checkNotNullParameter(uidList, "uidList");
            this.dontShareSelectUidList = CollectionsKt___CollectionsKt.toMutableList((Collection) uidList);
            return this;
        }

        public final Builder excludeUserList(List<? extends User> userList) {
            Intrinsics.checkNotNullParameter(userList, "userList");
            this.excludeUserList = CollectionsKt___CollectionsKt.toMutableList((Collection) userList);
            return this;
        }

        public final Builder extraMobMap(Map<String, ? extends Object> extraMobMap) {
            Intrinsics.checkNotNullParameter(extraMobMap, "extraMobMap");
            this.extraMobMap = MapsKt__MapsKt.toMutableMap(extraMobMap);
            return this;
        }

        public final Builder partSeeUserList(List<? extends User> userList) {
            Intrinsics.checkNotNullParameter(userList, "userList");
            this.partSeeUserList = CollectionsKt___CollectionsKt.toMutableList((Collection) userList);
            return this;
        }
    }

    public final void setInnerLifecycleOwner(LifecycleOwner lifecycleOwner) {
        this.innerLifecycleOwner = lifecycleOwner;
    }

    public final void setPanelContext(C0WTF c0wtf) {
        Intrinsics.checkNotNullParameter(c0wtf, "<set-?>");
        this.panelContext = c0wtf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PermissionPanelParams(LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2, C0WTF panelContext, String str, int i, PermissionAwemeType permissionAwemeType, int i2, PermissionPanelScene scene, boolean z, int i3, Boolean bool, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Function0<Boolean> function0, List<PermissionItemType> disablePermissionItemTypeList, boolean z7, Function1<? super PermissionPanelResult, Unit> function1, DialogInterface.OnDismissListener onDismissListener, Function3<? super Boolean, ? super Integer, ? super PopupWindow.OnDismissListener, Unit> function3, List<String> dontShareSelectUidList, List<User> excludeUserList, List<User> partSeeUserList, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, Map<String, ? extends Object> extraMobMap) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        Intrinsics.checkNotNullParameter(permissionAwemeType, "permissionAwemeType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(disablePermissionItemTypeList, "disablePermissionItemTypeList");
        Intrinsics.checkNotNullParameter(dontShareSelectUidList, "dontShareSelectUidList");
        Intrinsics.checkNotNullParameter(excludeUserList, "excludeUserList");
        Intrinsics.checkNotNullParameter(partSeeUserList, "partSeeUserList");
        Intrinsics.checkNotNullParameter(extraMobMap, "extraMobMap");
        this.outerLifecycleOwner = lifecycleOwner;
        this.innerLifecycleOwner = lifecycleOwner2;
        this.panelContext = panelContext;
        this.awemeId = str;
        this.awemeType = i;
        this.permissionAwemeType = permissionAwemeType;
        this.initPermission = i2;
        this.scene = scene;
        this.needShowPanelFooter = z;
        this.bottomWindowAnimRes = i3;
        this.isNeedTopBar = bool;
        this.needShowPanelDescription = z2;
        this.needShowPanelTitle = z3;
        this.needShowHeaderText = z4;
        this.needShowAdvanceSettingsItem = z5;
        this.needStore = z6;
        this.blockPermissionChangeAction = function0;
        this.disablePermissionItemTypeList = disablePermissionItemTypeList;
        this.banDismissAfterClick = z7;
        this.onResultListener = function1;
        this.onDismissListener = onDismissListener;
        this.initAdvancedSettingsAction = function3;
        this.dontShareSelectUidList = dontShareSelectUidList;
        this.excludeUserList = excludeUserList;
        this.partSeeUserList = partSeeUserList;
        this.isStory = z8;
        this.isMoment = z9;
        this.isMeteor = z10;
        this.isCouldModifyCommentPermission = z11;
        this.isShouldShowRewardPermission = z12;
        this.isLivePlayBack = z13;
        this.isSpecifyAdType = z14;
        this.allowRecommend = z15;
        this.isTipForPrivacy = z16;
        this.isPaidToWatch = z17;
        this.isCompilation = z18;
        this.isFromAdAuth = z19;
        this.isDyliteNewChallenge = z20;
        this.shouldShowCloseFriendsGuide = z21;
        this.needRequestPartSee = z22;
        this.hasScheduledPublish = z23;
        this.fromSocialCamera = z24;
        this.extraMobMap = extraMobMap;
    }
}
