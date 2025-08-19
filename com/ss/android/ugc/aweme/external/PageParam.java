package com.ss.android.ugc.aweme.external;

import X.C2193261Alt;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PageParam implements Parcelable {
    public static final C2193261Alt CREATOR = new Parcelable.Creator<PageParam>() { // from class: X.1Alt
        @Override // android.os.Parcelable.Creator
        public final PageParam[] newArray(int i) {
            return new PageParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PageParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PageParam(parcel);
        }
    };
    public String collectionSucceedToastString;
    public String disableDeleteBtnQueueName;
    public boolean enableDialogSplit;
    public boolean enablePlayModeSwitch;
    public boolean enablePreload;
    public boolean enableShoot;
    public boolean enableSyncPreload;
    public MDPageKey pageKey;
    public String pageTitle;
    public PlayMode playMode;
    public boolean playWhenEnter;
    public boolean releaseWhenExit;
    public boolean removeNoOriginDataSet;
    public boolean stopWhenExit;
    public boolean toMeTabWhenExit;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getCollectionSucceedToastString() {
        return this.collectionSucceedToastString;
    }

    public final String getDisableDeleteBtnQueueName() {
        return this.disableDeleteBtnQueueName;
    }

    public final boolean getEnableDialogSplit() {
        return this.enableDialogSplit;
    }

    public final boolean getEnablePlayModeSwitch() {
        return this.enablePlayModeSwitch;
    }

    public final boolean getEnablePreload() {
        return this.enablePreload;
    }

    public final boolean getEnableShoot() {
        return this.enableShoot;
    }

    public final boolean getEnableSyncPreload() {
        return this.enableSyncPreload;
    }

    public final MDPageKey getPageKey() {
        return this.pageKey;
    }

    public final String getPageTitle() {
        return this.pageTitle;
    }

    public final PlayMode getPlayMode() {
        return this.playMode;
    }

    public final boolean getPlayWhenEnter() {
        return this.playWhenEnter;
    }

    public final boolean getReleaseWhenExit() {
        return this.releaseWhenExit;
    }

    public final boolean getRemoveNoOriginDataSet() {
        return this.removeNoOriginDataSet;
    }

    public final boolean getStopWhenExit() {
        return this.stopWhenExit;
    }

    public final boolean getToMeTabWhenExit() {
        return this.toMeTabWhenExit;
    }

    public PageParam() {
        this.releaseWhenExit = true;
        this.pageTitle = "音乐";
        this.enablePlayModeSwitch = true;
        this.disableDeleteBtnQueueName = "single";
        this.playMode = PlayMode.LIST_LOOP;
        this.collectionSucceedToastString = "收藏成功，添加到歌单";
    }

    public final PageParam buildEnableDialogSplit(boolean z) {
        this.enableDialogSplit = z;
        return this;
    }

    public final PageParam buildEnablePlayModeSwitch(boolean z) {
        this.enablePlayModeSwitch = z;
        return this;
    }

    public final PageParam buildEnablePreload(boolean z) {
        this.enablePreload = z;
        return this;
    }

    public final PageParam buildEnableShoot(boolean z) {
        this.enableShoot = z;
        return this;
    }

    public final PageParam buildPlayWhenEnter(boolean z) {
        this.playWhenEnter = z;
        return this;
    }

    public final PageParam buildReleaseWhenExit(boolean z) {
        this.releaseWhenExit = z;
        return this;
    }

    public final PageParam buildRemoveNoOriginDataSet(boolean z) {
        this.removeNoOriginDataSet = z;
        return this;
    }

    public final PageParam buildStopWhenExit(boolean z) {
        this.stopWhenExit = z;
        return this;
    }

    public final PageParam buildToMeTabWhenExit(boolean z) {
        this.toMeTabWhenExit = z;
        return this;
    }

    public final PageParam enableSyncPreload(boolean z) {
        this.enableSyncPreload = z;
        return this;
    }

    public final void setEnableDialogSplit(boolean z) {
        this.enableDialogSplit = z;
    }

    public final void setEnablePlayModeSwitch(boolean z) {
        this.enablePlayModeSwitch = z;
    }

    public final void setEnablePreload(boolean z) {
        this.enablePreload = z;
    }

    public final void setEnableShoot(boolean z) {
        this.enableShoot = z;
    }

    public final void setEnableSyncPreload(boolean z) {
        this.enableSyncPreload = z;
    }

    public final void setPageKey(MDPageKey mDPageKey) {
        this.pageKey = mDPageKey;
    }

    public final void setPlayWhenEnter(boolean z) {
        this.playWhenEnter = z;
    }

    public final void setReleaseWhenExit(boolean z) {
        this.releaseWhenExit = z;
    }

    public final void setRemoveNoOriginDataSet(boolean z) {
        this.removeNoOriginDataSet = z;
    }

    public final void setStopWhenExit(boolean z) {
        this.stopWhenExit = z;
    }

    public final void setToMeTabWhenExit(boolean z) {
        this.toMeTabWhenExit = z;
    }

    public final PageParam buildCollectionSucceedToastString(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.collectionSucceedToastString = name;
        return this;
    }

    public final PageParam buildDisableDeleteBtnQueueName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.disableDeleteBtnQueueName = name;
        return this;
    }

    public final PageParam buildPageKey(MDPageKey pageKey) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        this.pageKey = pageKey;
        return this;
    }

    public final PageParam buildPageTitle(String pageTitle) {
        Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
        this.pageTitle = pageTitle;
        return this;
    }

    public final PageParam buildPlayMode(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        this.playMode = playMode;
        return this;
    }

    public final void setCollectionSucceedToastString(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.collectionSucceedToastString = str;
    }

    public final void setDisableDeleteBtnQueueName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.disableDeleteBtnQueueName = str;
    }

    public final void setPageTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageTitle = str;
    }

    public final void setPlayMode(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "<set-?>");
        this.playMode = playMode;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageParam(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.releaseWhenExit = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.stopWhenExit = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.playWhenEnter = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.enableShoot = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.enablePreload = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.enableSyncPreload = z6;
        String string = parcel.readString();
        this.pageTitle = string == null ? "音乐" : string;
        String string2 = parcel.readString();
        this.disableDeleteBtnQueueName = string2 == null ? "single" : string2;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.enablePlayModeSwitch = z7;
        Serializable serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.queue.PlayMode");
        this.playMode = (PlayMode) serializable;
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.removeNoOriginDataSet = z8;
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.enableDialogSplit = z9;
        String string3 = parcel.readString();
        this.collectionSucceedToastString = string3 == null ? "收藏成功，添加到歌单" : string3;
        this.toMeTabWhenExit = parcel.readByte() != 0;
        this.pageKey = (MDPageKey) parcel.readParcelable(MDPageKey.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeByte(this.releaseWhenExit ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.stopWhenExit ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.playWhenEnter ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableShoot ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enablePreload ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableSyncPreload ? (byte) 1 : (byte) 0);
        parcel.writeString(this.pageTitle);
        parcel.writeString(this.disableDeleteBtnQueueName);
        parcel.writeByte(this.enablePlayModeSwitch ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.playMode);
        parcel.writeByte(this.removeNoOriginDataSet ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableDialogSplit ? (byte) 1 : (byte) 0);
        parcel.writeString(this.collectionSucceedToastString);
        parcel.writeByte(this.toMeTabWhenExit ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.pageKey, i);
    }
}
