package com.ss.android.ugc.aweme.closefriends.relation;

import X.C117Q;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CloseFriendsInviteDialogConfig implements Serializable {
    public static final C117Q Companion = new Object() { // from class: X.117Q
    };
    public String cameraPreviousPage;
    public String choosePreviousPage;
    public String highLightUid;
    public String insertUid;
    public boolean isChooseEnterFromUseDialogScene;
    public boolean isClickTopIcon;
    public boolean isFromCamera;
    public boolean isfromRebuild;
    public final String mobEnterFrom;
    public String momentPreviousPage;
    public boolean needWidgetGuide;
    public String publishBtnText;
    public final String scene;

    public final String getCameraPreviousPage() {
        return this.cameraPreviousPage;
    }

    public final String getChoosePreviousPage() {
        return this.choosePreviousPage;
    }

    public final String getHighLightUid() {
        return this.highLightUid;
    }

    public final String getInsertUid() {
        return this.insertUid;
    }

    public final boolean getIsfromRebuild() {
        return this.isfromRebuild;
    }

    public final String getMobEnterFrom() {
        return this.mobEnterFrom;
    }

    public final String getMomentPreviousPage() {
        return this.momentPreviousPage;
    }

    public final boolean getNeedWidgetGuide() {
        return this.needWidgetGuide;
    }

    public final String getPublishBtnText() {
        return this.publishBtnText;
    }

    public final String getScene() {
        return this.scene;
    }

    public final boolean isChooseEnterFromUseDialogScene() {
        return this.isChooseEnterFromUseDialogScene;
    }

    public final boolean isClickTopIcon() {
        return this.isClickTopIcon;
    }

    public final boolean isFromCamera() {
        return this.isFromCamera;
    }

    public CloseFriendsInviteDialogConfig() {
        this("moment_popup", "close_friends_moment_popup");
    }

    public final void setChooseEnterFromUseDialogScene(boolean z) {
        this.isChooseEnterFromUseDialogScene = z;
    }

    public final void setChoosePreviousPage(String str) {
        this.choosePreviousPage = str;
    }

    public final void setClickTopIcon(boolean z) {
        this.isClickTopIcon = z;
    }

    public final void setFromCamera(boolean z) {
        this.isFromCamera = z;
    }

    public final void setIsfromRebuild(boolean z) {
        this.isfromRebuild = z;
    }

    public final void setMomentPreviousPage(String str) {
        this.momentPreviousPage = str;
    }

    public final void setNeedWidgetGuide(boolean z) {
        this.needWidgetGuide = z;
    }

    public final void setPublishBtnText(String str) {
        this.publishBtnText = str;
    }

    public final void setCameraPreviousPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cameraPreviousPage = str;
    }

    public final void setHighLightUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.highLightUid = str;
    }

    public final void setInsertUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.insertUid = str;
    }

    public CloseFriendsInviteDialogConfig(String scene, String mobEnterFrom) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(mobEnterFrom, "mobEnterFrom");
        this.scene = scene;
        this.mobEnterFrom = mobEnterFrom;
        this.highLightUid = "";
        this.insertUid = "";
        this.cameraPreviousPage = "";
    }
}
