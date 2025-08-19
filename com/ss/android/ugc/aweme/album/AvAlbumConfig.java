package com.ss.android.ugc.aweme.album;

import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AvAlbumConfig implements Serializable {
    public int columnsCount;
    public boolean forceLandingImageMode;
    public String musicId;
    public boolean onlyOneKeyMv;
    public ArrayList<String> selectMediaPath;
    public String tabName = "";
    public String tabFlag = "";
    public boolean forceImageModeCanSwitchVideo = true;
    public String bindChallengeId = "";
    public boolean showQuickShootIconInFlashMob = true;

    public final String getBindChallengeId() {
        return this.bindChallengeId;
    }

    public final int getColumnsCount() {
        return this.columnsCount;
    }

    public final boolean getForceImageModeCanSwitchVideo() {
        return this.forceImageModeCanSwitchVideo;
    }

    public final boolean getForceLandingImageMode() {
        return this.forceLandingImageMode;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final boolean getOnlyOneKeyMv() {
        return this.onlyOneKeyMv;
    }

    public final ArrayList<String> getSelectMediaPath() {
        return this.selectMediaPath;
    }

    public final boolean getShowQuickShootIconInFlashMob() {
        return this.showQuickShootIconInFlashMob;
    }

    public final String getTabFlag() {
        return this.tabFlag;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final void setColumnsCount(int i) {
        this.columnsCount = i;
    }

    public final void setForceImageModeCanSwitchVideo(boolean z) {
        this.forceImageModeCanSwitchVideo = z;
    }

    public final void setForceLandingImageMode(boolean z) {
        this.forceLandingImageMode = z;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setOnlyOneKeyMv(boolean z) {
        this.onlyOneKeyMv = z;
    }

    public final void setSelectMediaPath(ArrayList<String> arrayList) {
        this.selectMediaPath = arrayList;
    }

    public final void setShowQuickShootIconInFlashMob(boolean z) {
        this.showQuickShootIconInFlashMob = z;
    }

    public final void setBindChallengeId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bindChallengeId = str;
    }

    public final void setTabFlag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tabFlag = str;
    }

    public final void setTabName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tabName = str;
    }
}
