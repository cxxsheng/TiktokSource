package com.ss.android.ugc.aweme.comment.param;

import X.C1053770dQ4;
import X.C1054220dQn;
import java.io.Serializable;

/* loaded from: classes18.dex */
public class FriendRoomCommentMobParams implements Serializable {
    public static final long serialVersionUID = -7150201040164277431L;
    public String actionType;
    public long anchorId;
    public String belongUserType;
    public String coPlayUserType;
    public String enterFromMerge;
    public String enterMethod;
    public String functionType;
    public String groupId;
    public String privacyStatus;
    public long roomId;
    public String tabName;
    public String videoEnterFrom;

    public String getActionType() {
        return this.actionType;
    }

    public long getAnchorId() {
        return this.anchorId;
    }

    public String getBelongUserType() {
        return this.belongUserType;
    }

    public String getCoPlayUserType() {
        return this.coPlayUserType;
    }

    public String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public String getEnterMethod() {
        return this.enterMethod;
    }

    public String getFunctionType() {
        return this.functionType;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public String getPrivacyStatus() {
        return this.privacyStatus;
    }

    public long getRoomId() {
        return this.roomId;
    }

    public String getTabName() {
        return this.tabName;
    }

    public String getVideoEnterFrom() {
        return this.videoEnterFrom;
    }

    public static C1053770dQ4 newBuilder() {
        return new C1053770dQ4();
    }

    public FriendRoomCommentMobParams(C1053770dQ4 c1053770dQ4, C1054220dQn c1054220dQn) {
        this.functionType = c1053770dQ4.LIZ;
        this.anchorId = c1053770dQ4.LIZIZ;
        this.roomId = c1053770dQ4.LIZJ;
        this.privacyStatus = c1053770dQ4.LIZLLL;
        this.groupId = c1053770dQ4.LJ;
        this.enterFromMerge = c1053770dQ4.LJFF;
        this.enterMethod = c1053770dQ4.LJI;
        this.actionType = c1053770dQ4.LJII;
        this.coPlayUserType = c1053770dQ4.LJIIIIZZ;
        this.belongUserType = c1053770dQ4.LJIIIZ;
        this.videoEnterFrom = c1053770dQ4.LJIIJ;
        this.tabName = c1053770dQ4.LJIIJJI;
    }
}
