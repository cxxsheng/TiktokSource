package com.ss.android.ugc.aweme.services.clonex;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ProfileNaviParam implements Parcelable {
    public String actionPoseApplyKey;
    public String activityExtraJson;
    public String activityVideoType;
    public ProfileAnchorInfo anchorInfo;
    public String applyKey;
    public String autoSave;
    public boolean autoSwitchAvatar;
    public String backgroundApplyKey;
    public String checkDaily;
    public String dailyHint;
    public int destination;
    public String effectNameEditPanel;
    public boolean enableDailyForce;
    public String enterEditorSecondTab;
    public String enterFrom;
    public String enterMethod;
    public String enterScene;
    public String exclusiveGroups;
    public String fontEndSchema;
    public String guideCheckPublishToast;
    public String hashtags;
    public boolean hideChangeBackground;
    public boolean hideChangeFriends;
    public boolean hidePublishToDaily;
    public String ignoreHiddens;
    public List<LightInteractModel> interactList;
    public boolean isClosePageAfterDone;
    public boolean isNightMode;
    public String mentions;
    public String missionInfoJson;
    public String necessaryEffects;
    public String necessaryToast;
    public String previewHint;
    public String publishButtonTitle;
    public boolean skipCreatedRedirection;
    public String switchDefaultActionToast;
    public String traceExtraJson;
    public String userName;
    public String userState;
    public List<UserStruct> users;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<ProfileNaviParam> CREATOR = new Creator();

    /* loaded from: classes5.dex */
    public static final class Creator implements Parcelable.Creator<ProfileNaviParam> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProfileNaviParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(UserStruct.CREATOR.createFromParcel(parcel));
            }
            String string4 = parcel.readString();
            boolean z = parcel.readInt() != 0;
            boolean z2 = parcel.readInt() != 0;
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            boolean z3 = parcel.readInt() != 0;
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            int i4 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i4);
            for (int i5 = 0; i5 != i4; i5++) {
                arrayList2.add(LightInteractModel.CREATOR.createFromParcel(parcel));
            }
            return new ProfileNaviParam(i, string, string2, string3, arrayList, string4, z, z2, string5, string6, string7, string8, string9, z3, string10, string11, string12, string13, arrayList2, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : ProfileAnchorInfo.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProfileNaviParam[] newArray(int i) {
            return new ProfileNaviParam[i];
        }
    }

    @JvmStatic
    public static final ProfileNaviParam build(Function1<? super ProfileNaviParam, Unit> function1) {
        return Companion.build(function1);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.destination);
        dest.writeString(this.enterFrom);
        dest.writeString(this.enterMethod);
        dest.writeString(this.enterScene);
        List<UserStruct> list = this.users;
        dest.writeInt(list.size());
        Iterator<UserStruct> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
        dest.writeString(this.enterEditorSecondTab);
        dest.writeInt(this.autoSwitchAvatar ? 1 : 0);
        dest.writeInt(this.isNightMode ? 1 : 0);
        dest.writeString(this.fontEndSchema);
        dest.writeString(this.actionPoseApplyKey);
        dest.writeString(this.activityVideoType);
        dest.writeString(this.activityExtraJson);
        dest.writeString(this.guideCheckPublishToast);
        dest.writeInt(this.isClosePageAfterDone ? 1 : 0);
        dest.writeString(this.effectNameEditPanel);
        dest.writeString(this.applyKey);
        dest.writeString(this.userName);
        dest.writeString(this.userState);
        List<LightInteractModel> list2 = this.interactList;
        dest.writeInt(list2.size());
        Iterator<LightInteractModel> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, i);
        }
        dest.writeInt(this.hideChangeFriends ? 1 : 0);
        dest.writeInt(this.hideChangeBackground ? 1 : 0);
        dest.writeInt(this.hidePublishToDaily ? 1 : 0);
        dest.writeString(this.switchDefaultActionToast);
        dest.writeString(this.exclusiveGroups);
        dest.writeString(this.hashtags);
        dest.writeString(this.mentions);
        dest.writeString(this.backgroundApplyKey);
        dest.writeString(this.missionInfoJson);
        dest.writeString(this.publishButtonTitle);
        dest.writeString(this.dailyHint);
        dest.writeString(this.checkDaily);
        dest.writeString(this.autoSave);
        dest.writeString(this.previewHint);
        dest.writeString(this.ignoreHiddens);
        ProfileAnchorInfo profileAnchorInfo = this.anchorInfo;
        if (profileAnchorInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            profileAnchorInfo.writeToParcel(dest, i);
        }
        dest.writeInt(this.skipCreatedRedirection ? 1 : 0);
        dest.writeString(this.necessaryEffects);
        dest.writeString(this.necessaryToast);
        dest.writeInt(this.enableDailyForce ? 1 : 0);
        dest.writeString(this.traceExtraJson);
    }

    public final String getActionPoseApplyKey() {
        return this.actionPoseApplyKey;
    }

    public final String getActivityExtraJson() {
        return this.activityExtraJson;
    }

    public final String getActivityVideoType() {
        return this.activityVideoType;
    }

    public final ProfileAnchorInfo getAnchorInfo() {
        return this.anchorInfo;
    }

    public final String getApplyKey() {
        return this.applyKey;
    }

    public final String getAutoSave() {
        return this.autoSave;
    }

    public final boolean getAutoSwitchAvatar() {
        return this.autoSwitchAvatar;
    }

    public final String getBackgroundApplyKey() {
        return this.backgroundApplyKey;
    }

    public final String getCheckDaily() {
        return this.checkDaily;
    }

    public final String getDailyHint() {
        return this.dailyHint;
    }

    public final int getDestination() {
        return this.destination;
    }

    public final String getEffectNameEditPanel() {
        return this.effectNameEditPanel;
    }

    public final boolean getEnableDailyForce() {
        return this.enableDailyForce;
    }

    public final String getEnterEditorSecondTab() {
        return this.enterEditorSecondTab;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEnterScene() {
        return this.enterScene;
    }

    public final String getExclusiveGroups() {
        return this.exclusiveGroups;
    }

    public final String getFontEndSchema() {
        return this.fontEndSchema;
    }

    public final String getGuideCheckPublishToast() {
        return this.guideCheckPublishToast;
    }

    public final String getHashtags() {
        return this.hashtags;
    }

    public final boolean getHideChangeBackground() {
        return this.hideChangeBackground;
    }

    public final boolean getHideChangeFriends() {
        return this.hideChangeFriends;
    }

    public final boolean getHidePublishToDaily() {
        return this.hidePublishToDaily;
    }

    public final String getIgnoreHiddens() {
        return this.ignoreHiddens;
    }

    public final List<LightInteractModel> getInteractList() {
        return this.interactList;
    }

    public final String getMentions() {
        return this.mentions;
    }

    public final String getMissionInfoJson() {
        return this.missionInfoJson;
    }

    public final String getNecessaryEffects() {
        return this.necessaryEffects;
    }

    public final String getNecessaryToast() {
        return this.necessaryToast;
    }

    public final String getPreviewHint() {
        return this.previewHint;
    }

    public final String getPublishButtonTitle() {
        return this.publishButtonTitle;
    }

    public final boolean getSkipCreatedRedirection() {
        return this.skipCreatedRedirection;
    }

    public final String getSwitchDefaultActionToast() {
        return this.switchDefaultActionToast;
    }

    public final String getTraceExtraJson() {
        return this.traceExtraJson;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String getUserState() {
        return this.userState;
    }

    public final List<UserStruct> getUsers() {
        return this.users;
    }

    public final boolean isClosePageAfterDone() {
        return this.isClosePageAfterDone;
    }

    public final boolean isNightMode() {
        return this.isNightMode;
    }

    public ProfileNaviParam() {
        this(1, "", "", null, CollectionsKt__CollectionsKt.emptyList(), null, false, false, null, null, null, null, null, false, null, "", "", "", CollectionsKt__CollectionsKt.emptyList(), false, false, false, null, null, null, null, "", null, null, null, null, null, null, null, null, false, null, null, false, null);
    }

    public final void setActionPoseApplyKey(String str) {
        this.actionPoseApplyKey = str;
    }

    public final void setActivityExtraJson(String str) {
        this.activityExtraJson = str;
    }

    public final void setActivityVideoType(String str) {
        this.activityVideoType = str;
    }

    public final void setAnchorInfo(ProfileAnchorInfo profileAnchorInfo) {
        this.anchorInfo = profileAnchorInfo;
    }

    public final void setAutoSave(String str) {
        this.autoSave = str;
    }

    public final void setAutoSwitchAvatar(boolean z) {
        this.autoSwitchAvatar = z;
    }

    public final void setCheckDaily(String str) {
        this.checkDaily = str;
    }

    public final void setClosePageAfterDone(boolean z) {
        this.isClosePageAfterDone = z;
    }

    public final void setDailyHint(String str) {
        this.dailyHint = str;
    }

    public final void setDestination(int i) {
        this.destination = i;
    }

    public final void setEffectNameEditPanel(String str) {
        this.effectNameEditPanel = str;
    }

    public final void setEnableDailyForce(boolean z) {
        this.enableDailyForce = z;
    }

    public final void setEnterEditorSecondTab(String str) {
        this.enterEditorSecondTab = str;
    }

    public final void setEnterScene(String str) {
        this.enterScene = str;
    }

    public final void setExclusiveGroups(String str) {
        this.exclusiveGroups = str;
    }

    public final void setFontEndSchema(String str) {
        this.fontEndSchema = str;
    }

    public final void setGuideCheckPublishToast(String str) {
        this.guideCheckPublishToast = str;
    }

    public final void setHashtags(String str) {
        this.hashtags = str;
    }

    public final void setHideChangeBackground(boolean z) {
        this.hideChangeBackground = z;
    }

    public final void setHideChangeFriends(boolean z) {
        this.hideChangeFriends = z;
    }

    public final void setHidePublishToDaily(boolean z) {
        this.hidePublishToDaily = z;
    }

    public final void setIgnoreHiddens(String str) {
        this.ignoreHiddens = str;
    }

    public final void setMentions(String str) {
        this.mentions = str;
    }

    public final void setMissionInfoJson(String str) {
        this.missionInfoJson = str;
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

    public final void setPreviewHint(String str) {
        this.previewHint = str;
    }

    public final void setPublishButtonTitle(String str) {
        this.publishButtonTitle = str;
    }

    public final void setSkipCreatedRedirection(boolean z) {
        this.skipCreatedRedirection = z;
    }

    public final void setSwitchDefaultActionToast(String str) {
        this.switchDefaultActionToast = str;
    }

    public final void setTraceExtraJson(String str) {
        this.traceExtraJson = str;
    }

    public final void setApplyKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.applyKey = str;
    }

    public final void setBackgroundApplyKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.backgroundApplyKey = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setInteractList(List<LightInteractModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.interactList = list;
    }

    public final void setUserName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userName = str;
    }

    public final void setUserState(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userState = str;
    }

    public final void setUsers(List<UserStruct> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.users = list;
    }

    /* loaded from: classes5.dex */
    public static final class Companion {
        @JvmStatic
        public final ProfileNaviParam build(Function1<? super ProfileNaviParam, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            ProfileNaviParam profileNaviParam = new ProfileNaviParam(1, "", "", null, CollectionsKt__CollectionsKt.emptyList(), null, false, false, null, null, null, null, null, false, null, "", "", "", CollectionsKt__CollectionsKt.emptyList(), false, false, false, null, null, null, null, "", null, null, null, null, null, null, null, null, false, null, null, false, null);
            block.invoke(profileNaviParam);
            return profileNaviParam;
        }
    }

    public ProfileNaviParam(int i, String enterFrom, String enterMethod, String str, List<UserStruct> users, String str2, boolean z, boolean z2, String str3, String str4, String str5, String str6, String str7, boolean z3, String str8, String applyKey, String userName, String userState, List<LightInteractModel> interactList, boolean z4, boolean z5, boolean z6, String str9, String str10, String str11, String str12, String backgroundApplyKey, String str13, String str14, String str15, String str16, String str17, String str18, String str19, ProfileAnchorInfo profileAnchorInfo, boolean z7, String str20, String str21, boolean z8, String str22) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(applyKey, "applyKey");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(interactList, "interactList");
        Intrinsics.checkNotNullParameter(backgroundApplyKey, "backgroundApplyKey");
        this.destination = i;
        this.enterFrom = enterFrom;
        this.enterMethod = enterMethod;
        this.enterScene = str;
        this.users = users;
        this.enterEditorSecondTab = str2;
        this.autoSwitchAvatar = z;
        this.isNightMode = z2;
        this.fontEndSchema = str3;
        this.actionPoseApplyKey = str4;
        this.activityVideoType = str5;
        this.activityExtraJson = str6;
        this.guideCheckPublishToast = str7;
        this.isClosePageAfterDone = z3;
        this.effectNameEditPanel = str8;
        this.applyKey = applyKey;
        this.userName = userName;
        this.userState = userState;
        this.interactList = interactList;
        this.hideChangeFriends = z4;
        this.hideChangeBackground = z5;
        this.hidePublishToDaily = z6;
        this.switchDefaultActionToast = str9;
        this.exclusiveGroups = str10;
        this.hashtags = str11;
        this.mentions = str12;
        this.backgroundApplyKey = backgroundApplyKey;
        this.missionInfoJson = str13;
        this.publishButtonTitle = str14;
        this.dailyHint = str15;
        this.checkDaily = str16;
        this.autoSave = str17;
        this.previewHint = str18;
        this.ignoreHiddens = str19;
        this.anchorInfo = profileAnchorInfo;
        this.skipCreatedRedirection = z7;
        this.necessaryEffects = str20;
        this.necessaryToast = str21;
        this.enableDailyForce = z8;
        this.traceExtraJson = str22;
    }
}
