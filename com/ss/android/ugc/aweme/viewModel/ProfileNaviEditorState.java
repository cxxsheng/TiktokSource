package com.ss.android.ugc.aweme.viewModel;

import X.C18ED;
import X.C2187001Abn;
import X.C2187251AcC;
import X.C2187331AcK;
import X.InterfaceC2186531Ab2;
import X.InterfaceC2187131Ac0;
import com.bytedance.ies.logic.model.ProfileNaviTab;
import com.bytedance.ies.logic.model.api.response.ProfileNaviUserConfigUpdaterResponse;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ProfileNaviEditorState implements State {
    public boolean animationStarted;
    public String avatarPictureKey;
    public String bodyPictureKey;
    public List<? extends Effect> collections;
    public Integer curBusinessScene;
    public final String curDownloadFinishEffectId;
    public int curHighTabIndex;
    public int curSecondTabIndex;
    public C2187251AcC currentMessage;
    public String customBgmId;
    public C2187331AcK editCategory;
    public int editorFrom;
    public String editorPlaceHolderKey;
    public String editorPlaceHolderWithEmotionKey;
    public final EffectChannelResponse effectChannelResponse;
    public final Integer effectLoadingFinish;
    public final String enterEmotionKey;
    public int enterFrom;
    public HashMap<String, String> fontEndItemMap;
    public HashMap<String, String> fontInspirationMap;
    public boolean hasEdited;
    public boolean hasEditedEmotion;
    public String headStickerPath;
    public List<? extends InterfaceC2186531Ab2> highTabList;
    public String ignoreHiddens;
    public boolean isClosePageAfterDone;
    public boolean isDisableCompleteButton;
    public boolean isDownLoading;
    public boolean isEditorFinish;
    public boolean isEmotionTab;
    public Boolean isForceToDisableCompleteButton;
    public boolean isHeadEffectLoaded;
    public boolean isNaviModelReady;
    public boolean isNightMode;
    public boolean isShowSummerActivityButton;
    public boolean isVirtualRolePage;
    public Boolean landingFriendPageFlag;
    public String lastSelectedCollectionKey;
    public String lastSelectedHeadKey;
    public String lastSelectedMakeupKey;
    public final Integer loadFinish;
    public boolean naviDoneLoading;
    public String necessaryEffects;
    public String necessaryToast;
    public List<? extends InterfaceC2187131Ac0> parentCategoryList;
    public String pluginPath;
    public List<C18ED> prePluginPaths;
    public String publishPlaceHolderKey;
    public String publishPlaceHolderWithEmotionKey;
    public boolean setUpConfigChanged;
    public C2187001Abn starterAvatarSelected;
    public List<? extends ProfileNaviTab> tabList;
    public String updateCategoryKey;
    public Long updateConfigTime;
    public ProfileNaviUserConfigUpdaterResponse userConfig;

    public final C2187331AcK component12() {
        return null;
    }

    public final ProfileNaviEditorState copy(List<? extends ProfileNaviTab> list, List<? extends InterfaceC2186531Ab2> list2, int i, int i2, List<? extends InterfaceC2187131Ac0> list3, C2187251AcC c2187251AcC, String str, String str2, List<C18ED> list4, String str3, String str4, C2187331AcK c2187331AcK, ProfileNaviUserConfigUpdaterResponse profileNaviUserConfigUpdaterResponse, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i3, boolean z9, boolean z10, Integer num, List<? extends Effect> list5, HashMap<String, String> map, HashMap<String, String> map2, Integer num2, String str5, boolean z11, boolean z12, Boolean bool, String str6, boolean z13, boolean z14, String str7, Boolean bool2, Integer num3, C2187001Abn c2187001Abn, int i4, String str8, Long l, String str9, String str10, String str11, String str12, boolean z15, String str13, String str14, String str15, String str16, String str17, String str18, EffectChannelResponse effectChannelResponse) {
        return new ProfileNaviEditorState(list, list2, i, i2, list3, c2187251AcC, str, str2, list4, str3, str4, c2187331AcK, profileNaviUserConfigUpdaterResponse, z, z2, z3, z4, z5, z6, z7, z8, i3, z9, z10, num, list5, map, map2, num2, str5, z11, z12, bool, str6, z13, z14, str7, bool2, num3, c2187001Abn, i4, str8, l, str9, str10, str11, str12, z15, str13, str14, str15, str16, str17, str18, effectChannelResponse);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNaviEditorState)) {
            return false;
        }
        ProfileNaviEditorState profileNaviEditorState = (ProfileNaviEditorState) obj;
        return Intrinsics.areEqual(this.tabList, profileNaviEditorState.tabList) && Intrinsics.areEqual(this.highTabList, profileNaviEditorState.highTabList) && this.curSecondTabIndex == profileNaviEditorState.curSecondTabIndex && this.curHighTabIndex == profileNaviEditorState.curHighTabIndex && Intrinsics.areEqual(this.parentCategoryList, profileNaviEditorState.parentCategoryList) && Intrinsics.areEqual(this.currentMessage, profileNaviEditorState.currentMessage) && Intrinsics.areEqual(this.headStickerPath, profileNaviEditorState.headStickerPath) && Intrinsics.areEqual(this.pluginPath, profileNaviEditorState.pluginPath) && Intrinsics.areEqual(this.prePluginPaths, profileNaviEditorState.prePluginPaths) && Intrinsics.areEqual(this.avatarPictureKey, profileNaviEditorState.avatarPictureKey) && Intrinsics.areEqual(this.bodyPictureKey, profileNaviEditorState.bodyPictureKey) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.userConfig, profileNaviEditorState.userConfig) && this.naviDoneLoading == profileNaviEditorState.naviDoneLoading && this.animationStarted == profileNaviEditorState.animationStarted && this.setUpConfigChanged == profileNaviEditorState.setUpConfigChanged && this.isHeadEffectLoaded == profileNaviEditorState.isHeadEffectLoaded && this.isEditorFinish == profileNaviEditorState.isEditorFinish && this.isEmotionTab == profileNaviEditorState.isEmotionTab && this.hasEdited == profileNaviEditorState.hasEdited && this.hasEditedEmotion == profileNaviEditorState.hasEditedEmotion && this.enterFrom == profileNaviEditorState.enterFrom && this.isNightMode == profileNaviEditorState.isNightMode && this.isVirtualRolePage == profileNaviEditorState.isVirtualRolePage && Intrinsics.areEqual(this.loadFinish, profileNaviEditorState.loadFinish) && Intrinsics.areEqual(this.collections, profileNaviEditorState.collections) && Intrinsics.areEqual(this.fontEndItemMap, profileNaviEditorState.fontEndItemMap) && Intrinsics.areEqual(this.fontInspirationMap, profileNaviEditorState.fontInspirationMap) && Intrinsics.areEqual(this.effectLoadingFinish, profileNaviEditorState.effectLoadingFinish) && Intrinsics.areEqual(this.enterEmotionKey, profileNaviEditorState.enterEmotionKey) && this.isShowSummerActivityButton == profileNaviEditorState.isShowSummerActivityButton && this.isDisableCompleteButton == profileNaviEditorState.isDisableCompleteButton && Intrinsics.areEqual(this.isForceToDisableCompleteButton, profileNaviEditorState.isForceToDisableCompleteButton) && Intrinsics.areEqual(this.curDownloadFinishEffectId, profileNaviEditorState.curDownloadFinishEffectId) && this.isNaviModelReady == profileNaviEditorState.isNaviModelReady && this.isDownLoading == profileNaviEditorState.isDownLoading && Intrinsics.areEqual(this.updateCategoryKey, profileNaviEditorState.updateCategoryKey) && Intrinsics.areEqual(this.landingFriendPageFlag, profileNaviEditorState.landingFriendPageFlag) && Intrinsics.areEqual(this.curBusinessScene, profileNaviEditorState.curBusinessScene) && Intrinsics.areEqual(this.starterAvatarSelected, profileNaviEditorState.starterAvatarSelected) && this.editorFrom == profileNaviEditorState.editorFrom && Intrinsics.areEqual(this.customBgmId, profileNaviEditorState.customBgmId) && Intrinsics.areEqual(this.updateConfigTime, profileNaviEditorState.updateConfigTime) && Intrinsics.areEqual(this.editorPlaceHolderKey, profileNaviEditorState.editorPlaceHolderKey) && Intrinsics.areEqual(this.editorPlaceHolderWithEmotionKey, profileNaviEditorState.editorPlaceHolderWithEmotionKey) && Intrinsics.areEqual(this.publishPlaceHolderKey, profileNaviEditorState.publishPlaceHolderKey) && Intrinsics.areEqual(this.publishPlaceHolderWithEmotionKey, profileNaviEditorState.publishPlaceHolderWithEmotionKey) && this.isClosePageAfterDone == profileNaviEditorState.isClosePageAfterDone && Intrinsics.areEqual(this.ignoreHiddens, profileNaviEditorState.ignoreHiddens) && Intrinsics.areEqual(this.necessaryEffects, profileNaviEditorState.necessaryEffects) && Intrinsics.areEqual(this.necessaryToast, profileNaviEditorState.necessaryToast) && Intrinsics.areEqual(this.lastSelectedCollectionKey, profileNaviEditorState.lastSelectedCollectionKey) && Intrinsics.areEqual(this.lastSelectedHeadKey, profileNaviEditorState.lastSelectedHeadKey) && Intrinsics.areEqual(this.lastSelectedMakeupKey, profileNaviEditorState.lastSelectedMakeupKey) && Intrinsics.areEqual(this.effectChannelResponse, profileNaviEditorState.effectChannelResponse);
    }

    public final C2187331AcK getEditCategory() {
        return null;
    }

    public int hashCode() {
        List<? extends ProfileNaviTab> list = this.tabList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<? extends InterfaceC2186531Ab2> list2 = this.highTabList;
        int iHashCode2 = (((((iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31) + this.curSecondTabIndex) * 31) + this.curHighTabIndex) * 31;
        List<? extends InterfaceC2187131Ac0> list3 = this.parentCategoryList;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        C2187251AcC c2187251AcC = this.currentMessage;
        int iHashCode4 = (iHashCode3 + (c2187251AcC == null ? 0 : c2187251AcC.hashCode())) * 31;
        String str = this.headStickerPath;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pluginPath;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C18ED> list4 = this.prePluginPaths;
        int iHashCode7 = (iHashCode6 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str3 = this.avatarPictureKey;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bodyPictureKey;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31 * 31;
        ProfileNaviUserConfigUpdaterResponse profileNaviUserConfigUpdaterResponse = this.userConfig;
        int iHashCode10 = (((((((((((((((((((((((iHashCode9 + (profileNaviUserConfigUpdaterResponse == null ? 0 : profileNaviUserConfigUpdaterResponse.hashCode())) * 31) + (this.naviDoneLoading ? 1231 : 1237)) * 31) + (this.animationStarted ? 1231 : 1237)) * 31) + (this.setUpConfigChanged ? 1231 : 1237)) * 31) + (this.isHeadEffectLoaded ? 1231 : 1237)) * 31) + (this.isEditorFinish ? 1231 : 1237)) * 31) + (this.isEmotionTab ? 1231 : 1237)) * 31) + (this.hasEdited ? 1231 : 1237)) * 31) + (this.hasEditedEmotion ? 1231 : 1237)) * 31) + this.enterFrom) * 31) + (this.isNightMode ? 1231 : 1237)) * 31) + (this.isVirtualRolePage ? 1231 : 1237)) * 31;
        Integer num = this.loadFinish;
        int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
        List<? extends Effect> list5 = this.collections;
        int iHashCode12 = (iHashCode11 + (list5 == null ? 0 : list5.hashCode())) * 31;
        HashMap<String, String> map = this.fontEndItemMap;
        int iHashCode13 = (iHashCode12 + (map == null ? 0 : map.hashCode())) * 31;
        HashMap<String, String> map2 = this.fontInspirationMap;
        int iHashCode14 = (iHashCode13 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Integer num2 = this.effectLoadingFinish;
        int iHashCode15 = (iHashCode14 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.enterEmotionKey;
        int iHashCode16 = (((((iHashCode15 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.isShowSummerActivityButton ? 1231 : 1237)) * 31) + (this.isDisableCompleteButton ? 1231 : 1237)) * 31;
        Boolean bool = this.isForceToDisableCompleteButton;
        int iHashCode17 = (iHashCode16 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.curDownloadFinishEffectId;
        int iHashCode18 = (((((iHashCode17 + (str6 == null ? 0 : str6.hashCode())) * 31) + (this.isNaviModelReady ? 1231 : 1237)) * 31) + (this.isDownLoading ? 1231 : 1237)) * 31;
        String str7 = this.updateCategoryKey;
        int iHashCode19 = (iHashCode18 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool2 = this.landingFriendPageFlag;
        int iHashCode20 = (iHashCode19 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num3 = this.curBusinessScene;
        int iHashCode21 = (iHashCode20 + (num3 == null ? 0 : num3.hashCode())) * 31;
        C2187001Abn c2187001Abn = this.starterAvatarSelected;
        int iHashCode22 = (((iHashCode21 + (c2187001Abn == null ? 0 : c2187001Abn.hashCode())) * 31) + this.editorFrom) * 31;
        String str8 = this.customBgmId;
        int iHashCode23 = (iHashCode22 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Long l = this.updateConfigTime;
        int iHashCode24 = (iHashCode23 + (l == null ? 0 : l.hashCode())) * 31;
        String str9 = this.editorPlaceHolderKey;
        int iHashCode25 = (iHashCode24 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.editorPlaceHolderWithEmotionKey;
        int iHashCode26 = (iHashCode25 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.publishPlaceHolderKey;
        int iHashCode27 = (iHashCode26 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.publishPlaceHolderWithEmotionKey;
        int iHashCode28 = (((iHashCode27 + (str12 == null ? 0 : str12.hashCode())) * 31) + (this.isClosePageAfterDone ? 1231 : 1237)) * 31;
        String str13 = this.ignoreHiddens;
        int iHashCode29 = (iHashCode28 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.necessaryEffects;
        int iHashCode30 = (iHashCode29 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.necessaryToast;
        int iHashCode31 = (iHashCode30 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.lastSelectedCollectionKey;
        int iHashCode32 = (iHashCode31 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.lastSelectedHeadKey;
        int iHashCode33 = (iHashCode32 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.lastSelectedMakeupKey;
        int iHashCode34 = (iHashCode33 + (str18 == null ? 0 : str18.hashCode())) * 31;
        EffectChannelResponse effectChannelResponse = this.effectChannelResponse;
        return iHashCode34 + (effectChannelResponse != null ? effectChannelResponse.hashCode() : 0);
    }

    public final void setEditCategory(C2187331AcK c2187331AcK) {
    }

    public String toString() {
        return "ProfileNaviEditorState(tabList=" + this.tabList + ", highTabList=" + this.highTabList + ", curSecondTabIndex=" + this.curSecondTabIndex + ", curHighTabIndex=" + this.curHighTabIndex + ", parentCategoryList=" + this.parentCategoryList + ", currentMessage=" + this.currentMessage + ", headStickerPath=" + this.headStickerPath + ", pluginPath=" + this.pluginPath + ", prePluginPaths=" + this.prePluginPaths + ", avatarPictureKey=" + this.avatarPictureKey + ", bodyPictureKey=" + this.bodyPictureKey + ", editCategory=null, userConfig=" + this.userConfig + ", naviDoneLoading=" + this.naviDoneLoading + ", animationStarted=" + this.animationStarted + ", setUpConfigChanged=" + this.setUpConfigChanged + ", isHeadEffectLoaded=" + this.isHeadEffectLoaded + ", isEditorFinish=" + this.isEditorFinish + ", isEmotionTab=" + this.isEmotionTab + ", hasEdited=" + this.hasEdited + ", hasEditedEmotion=" + this.hasEditedEmotion + ", enterFrom=" + this.enterFrom + ", isNightMode=" + this.isNightMode + ", isVirtualRolePage=" + this.isVirtualRolePage + ", loadFinish=" + this.loadFinish + ", collections=" + this.collections + ", fontEndItemMap=" + this.fontEndItemMap + ", fontInspirationMap=" + this.fontInspirationMap + ", effectLoadingFinish=" + this.effectLoadingFinish + ", enterEmotionKey=" + this.enterEmotionKey + ", isShowSummerActivityButton=" + this.isShowSummerActivityButton + ", isDisableCompleteButton=" + this.isDisableCompleteButton + ", isForceToDisableCompleteButton=" + this.isForceToDisableCompleteButton + ", curDownloadFinishEffectId=" + this.curDownloadFinishEffectId + ", isNaviModelReady=" + this.isNaviModelReady + ", isDownLoading=" + this.isDownLoading + ", updateCategoryKey=" + this.updateCategoryKey + ", landingFriendPageFlag=" + this.landingFriendPageFlag + ", curBusinessScene=" + this.curBusinessScene + ", starterAvatarSelected=" + this.starterAvatarSelected + ", editorFrom=" + this.editorFrom + ", customBgmId=" + this.customBgmId + ", updateConfigTime=" + this.updateConfigTime + ", editorPlaceHolderKey=" + this.editorPlaceHolderKey + ", editorPlaceHolderWithEmotionKey=" + this.editorPlaceHolderWithEmotionKey + ", publishPlaceHolderKey=" + this.publishPlaceHolderKey + ", publishPlaceHolderWithEmotionKey=" + this.publishPlaceHolderWithEmotionKey + ", isClosePageAfterDone=" + this.isClosePageAfterDone + ", ignoreHiddens=" + this.ignoreHiddens + ", necessaryEffects=" + this.necessaryEffects + ", necessaryToast=" + this.necessaryToast + ", lastSelectedCollectionKey=" + this.lastSelectedCollectionKey + ", lastSelectedHeadKey=" + this.lastSelectedHeadKey + ", lastSelectedMakeupKey=" + this.lastSelectedMakeupKey + ", effectChannelResponse=" + this.effectChannelResponse + ')';
    }

    public final boolean getAnimationStarted() {
        return this.animationStarted;
    }

    public final String getAvatarPictureKey() {
        return this.avatarPictureKey;
    }

    public final String getBodyPictureKey() {
        return this.bodyPictureKey;
    }

    public final List<Effect> getCollections() {
        return this.collections;
    }

    public final Integer getCurBusinessScene() {
        return this.curBusinessScene;
    }

    public final String getCurDownloadFinishEffectId() {
        return this.curDownloadFinishEffectId;
    }

    public final int getCurHighTabIndex() {
        return this.curHighTabIndex;
    }

    public final int getCurSecondTabIndex() {
        return this.curSecondTabIndex;
    }

    public final C2187251AcC getCurrentMessage() {
        return this.currentMessage;
    }

    public final String getCustomBgmId() {
        return this.customBgmId;
    }

    public final int getEditorFrom() {
        return this.editorFrom;
    }

    public final String getEditorPlaceHolderKey() {
        return this.editorPlaceHolderKey;
    }

    public final String getEditorPlaceHolderWithEmotionKey() {
        return this.editorPlaceHolderWithEmotionKey;
    }

    public final EffectChannelResponse getEffectChannelResponse() {
        return this.effectChannelResponse;
    }

    public final Integer getEffectLoadingFinish() {
        return this.effectLoadingFinish;
    }

    public final String getEnterEmotionKey() {
        return this.enterEmotionKey;
    }

    public final int getEnterFrom() {
        return this.enterFrom;
    }

    public final HashMap<String, String> getFontEndItemMap() {
        return this.fontEndItemMap;
    }

    public final HashMap<String, String> getFontInspirationMap() {
        return this.fontInspirationMap;
    }

    public final boolean getHasEdited() {
        return this.hasEdited;
    }

    public final boolean getHasEditedEmotion() {
        return this.hasEditedEmotion;
    }

    public final String getHeadStickerPath() {
        return this.headStickerPath;
    }

    public final List<InterfaceC2186531Ab2> getHighTabList() {
        return this.highTabList;
    }

    public final String getIgnoreHiddens() {
        return this.ignoreHiddens;
    }

    public final Boolean getLandingFriendPageFlag() {
        return this.landingFriendPageFlag;
    }

    public final String getLastSelectedCollectionKey() {
        return this.lastSelectedCollectionKey;
    }

    public final String getLastSelectedHeadKey() {
        return this.lastSelectedHeadKey;
    }

    public final String getLastSelectedMakeupKey() {
        return this.lastSelectedMakeupKey;
    }

    public final Integer getLoadFinish() {
        return this.loadFinish;
    }

    public final boolean getNaviDoneLoading() {
        return this.naviDoneLoading;
    }

    public final String getNecessaryEffects() {
        return this.necessaryEffects;
    }

    public final String getNecessaryToast() {
        return this.necessaryToast;
    }

    public final List<InterfaceC2187131Ac0> getParentCategoryList() {
        return this.parentCategoryList;
    }

    public final String getPluginPath() {
        return this.pluginPath;
    }

    public final List<C18ED> getPrePluginPaths() {
        return this.prePluginPaths;
    }

    public final String getPublishPlaceHolderKey() {
        return this.publishPlaceHolderKey;
    }

    public final String getPublishPlaceHolderWithEmotionKey() {
        return this.publishPlaceHolderWithEmotionKey;
    }

    public final boolean getSetUpConfigChanged() {
        return this.setUpConfigChanged;
    }

    public final C2187001Abn getStarterAvatarSelected() {
        return this.starterAvatarSelected;
    }

    public final List<ProfileNaviTab> getTabList() {
        return this.tabList;
    }

    public final String getUpdateCategoryKey() {
        return this.updateCategoryKey;
    }

    public final Long getUpdateConfigTime() {
        return this.updateConfigTime;
    }

    public final ProfileNaviUserConfigUpdaterResponse getUserConfig() {
        return this.userConfig;
    }

    public final boolean isClosePageAfterDone() {
        return this.isClosePageAfterDone;
    }

    public final boolean isDisableCompleteButton() {
        return this.isDisableCompleteButton;
    }

    public final boolean isDownLoading() {
        return this.isDownLoading;
    }

    public final boolean isEditorFinish() {
        return this.isEditorFinish;
    }

    public final boolean isEmotionTab() {
        return this.isEmotionTab;
    }

    public final Boolean isForceToDisableCompleteButton() {
        return this.isForceToDisableCompleteButton;
    }

    public final boolean isHeadEffectLoaded() {
        return this.isHeadEffectLoaded;
    }

    public final boolean isNaviModelReady() {
        return this.isNaviModelReady;
    }

    public final boolean isNightMode() {
        return this.isNightMode;
    }

    public final boolean isShowSummerActivityButton() {
        return this.isShowSummerActivityButton;
    }

    public final boolean isVirtualRolePage() {
        return this.isVirtualRolePage;
    }

    public ProfileNaviEditorState() {
        this(null, null, -1, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, false, 0, false, false, 0, null, null, null, 0, null, false, false, null, null, false, false, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, null, null, null, null, null);
    }

    public final void setAnimationStarted(boolean z) {
        this.animationStarted = z;
    }

    public final void setAvatarPictureKey(String str) {
        this.avatarPictureKey = str;
    }

    public final void setBodyPictureKey(String str) {
        this.bodyPictureKey = str;
    }

    public final void setClosePageAfterDone(boolean z) {
        this.isClosePageAfterDone = z;
    }

    public final void setCollections(List<? extends Effect> list) {
        this.collections = list;
    }

    public final void setCurBusinessScene(Integer num) {
        this.curBusinessScene = num;
    }

    public final void setCurHighTabIndex(int i) {
        this.curHighTabIndex = i;
    }

    public final void setCurSecondTabIndex(int i) {
        this.curSecondTabIndex = i;
    }

    public final void setCurrentMessage(C2187251AcC c2187251AcC) {
        this.currentMessage = c2187251AcC;
    }

    public final void setCustomBgmId(String str) {
        this.customBgmId = str;
    }

    public final void setDisableCompleteButton(boolean z) {
        this.isDisableCompleteButton = z;
    }

    public final void setDownLoading(boolean z) {
        this.isDownLoading = z;
    }

    public final void setEditorFinish(boolean z) {
        this.isEditorFinish = z;
    }

    public final void setEditorFrom(int i) {
        this.editorFrom = i;
    }

    public final void setEditorPlaceHolderKey(String str) {
        this.editorPlaceHolderKey = str;
    }

    public final void setEditorPlaceHolderWithEmotionKey(String str) {
        this.editorPlaceHolderWithEmotionKey = str;
    }

    public final void setEmotionTab(boolean z) {
        this.isEmotionTab = z;
    }

    public final void setEnterFrom(int i) {
        this.enterFrom = i;
    }

    public final void setFontEndItemMap(HashMap<String, String> map) {
        this.fontEndItemMap = map;
    }

    public final void setFontInspirationMap(HashMap<String, String> map) {
        this.fontInspirationMap = map;
    }

    public final void setForceToDisableCompleteButton(Boolean bool) {
        this.isForceToDisableCompleteButton = bool;
    }

    public final void setHasEdited(boolean z) {
        this.hasEdited = z;
    }

    public final void setHasEditedEmotion(boolean z) {
        this.hasEditedEmotion = z;
    }

    public final void setHeadEffectLoaded(boolean z) {
        this.isHeadEffectLoaded = z;
    }

    public final void setHeadStickerPath(String str) {
        this.headStickerPath = str;
    }

    public final void setHighTabList(List<? extends InterfaceC2186531Ab2> list) {
        this.highTabList = list;
    }

    public final void setIgnoreHiddens(String str) {
        this.ignoreHiddens = str;
    }

    public final void setLandingFriendPageFlag(Boolean bool) {
        this.landingFriendPageFlag = bool;
    }

    public final void setLastSelectedCollectionKey(String str) {
        this.lastSelectedCollectionKey = str;
    }

    public final void setLastSelectedHeadKey(String str) {
        this.lastSelectedHeadKey = str;
    }

    public final void setLastSelectedMakeupKey(String str) {
        this.lastSelectedMakeupKey = str;
    }

    public final void setNaviDoneLoading(boolean z) {
        this.naviDoneLoading = z;
    }

    public final void setNaviModelReady(boolean z) {
        this.isNaviModelReady = z;
    }

    public final void setNecessaryEffects(String str) {
        this.necessaryEffects = str;
    }

    public final void setNecessaryToast(String str) {
        this.necessaryToast = str;
    }

    public final void setNightMode(boolean z) {
        this.isNightMode = z;
    }

    public final void setParentCategoryList(List<? extends InterfaceC2187131Ac0> list) {
        this.parentCategoryList = list;
    }

    public final void setPluginPath(String str) {
        this.pluginPath = str;
    }

    public final void setPrePluginPaths(List<C18ED> list) {
        this.prePluginPaths = list;
    }

    public final void setPublishPlaceHolderKey(String str) {
        this.publishPlaceHolderKey = str;
    }

    public final void setPublishPlaceHolderWithEmotionKey(String str) {
        this.publishPlaceHolderWithEmotionKey = str;
    }

    public final void setSetUpConfigChanged(boolean z) {
        this.setUpConfigChanged = z;
    }

    public final void setShowSummerActivityButton(boolean z) {
        this.isShowSummerActivityButton = z;
    }

    public final void setStarterAvatarSelected(C2187001Abn c2187001Abn) {
        this.starterAvatarSelected = c2187001Abn;
    }

    public final void setTabList(List<? extends ProfileNaviTab> list) {
        this.tabList = list;
    }

    public final void setUpdateCategoryKey(String str) {
        this.updateCategoryKey = str;
    }

    public final void setUpdateConfigTime(Long l) {
        this.updateConfigTime = l;
    }

    public final void setUserConfig(ProfileNaviUserConfigUpdaterResponse profileNaviUserConfigUpdaterResponse) {
        this.userConfig = profileNaviUserConfigUpdaterResponse;
    }

    public final void setVirtualRolePage(boolean z) {
        this.isVirtualRolePage = z;
    }

    public ProfileNaviEditorState(List<? extends ProfileNaviTab> list, List<? extends InterfaceC2186531Ab2> list2, int i, int i2, List<? extends InterfaceC2187131Ac0> list3, C2187251AcC c2187251AcC, String str, String str2, List<C18ED> list4, String str3, String str4, C2187331AcK c2187331AcK, ProfileNaviUserConfigUpdaterResponse profileNaviUserConfigUpdaterResponse, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i3, boolean z9, boolean z10, Integer num, List<? extends Effect> list5, HashMap<String, String> map, HashMap<String, String> map2, Integer num2, String str5, boolean z11, boolean z12, Boolean bool, String str6, boolean z13, boolean z14, String str7, Boolean bool2, Integer num3, C2187001Abn c2187001Abn, int i4, String str8, Long l, String str9, String str10, String str11, String str12, boolean z15, String str13, String str14, String str15, String str16, String str17, String str18, EffectChannelResponse effectChannelResponse) {
        this.tabList = list;
        this.highTabList = list2;
        this.curSecondTabIndex = i;
        this.curHighTabIndex = i2;
        this.parentCategoryList = list3;
        this.currentMessage = c2187251AcC;
        this.headStickerPath = str;
        this.pluginPath = str2;
        this.prePluginPaths = list4;
        this.avatarPictureKey = str3;
        this.bodyPictureKey = str4;
        this.userConfig = profileNaviUserConfigUpdaterResponse;
        this.naviDoneLoading = z;
        this.animationStarted = z2;
        this.setUpConfigChanged = z3;
        this.isHeadEffectLoaded = z4;
        this.isEditorFinish = z5;
        this.isEmotionTab = z6;
        this.hasEdited = z7;
        this.hasEditedEmotion = z8;
        this.enterFrom = i3;
        this.isNightMode = z9;
        this.isVirtualRolePage = z10;
        this.loadFinish = num;
        this.collections = list5;
        this.fontEndItemMap = map;
        this.fontInspirationMap = map2;
        this.effectLoadingFinish = num2;
        this.enterEmotionKey = str5;
        this.isShowSummerActivityButton = z11;
        this.isDisableCompleteButton = z12;
        this.isForceToDisableCompleteButton = bool;
        this.curDownloadFinishEffectId = str6;
        this.isNaviModelReady = z13;
        this.isDownLoading = z14;
        this.updateCategoryKey = str7;
        this.landingFriendPageFlag = bool2;
        this.curBusinessScene = num3;
        this.starterAvatarSelected = c2187001Abn;
        this.editorFrom = i4;
        this.customBgmId = str8;
        this.updateConfigTime = l;
        this.editorPlaceHolderKey = str9;
        this.editorPlaceHolderWithEmotionKey = str10;
        this.publishPlaceHolderKey = str11;
        this.publishPlaceHolderWithEmotionKey = str12;
        this.isClosePageAfterDone = z15;
        this.ignoreHiddens = str13;
        this.necessaryEffects = str14;
        this.necessaryToast = str15;
        this.lastSelectedCollectionKey = str16;
        this.lastSelectedHeadKey = str17;
        this.lastSelectedMakeupKey = str18;
        this.effectChannelResponse = effectChannelResponse;
    }
}
