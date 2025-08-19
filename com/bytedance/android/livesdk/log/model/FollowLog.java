package com.bytedance.android.livesdk.log.model;

import com.bytedance.android.livesdk.log.filter.IMiddlewareFollowFilter;
import java.util.Map;

/* loaded from: classes39.dex */
public class FollowLog {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public int LJ;
    public Scene LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;

    public void setFollow(boolean z) {
    }

    /* loaded from: classes34.dex */
    public enum Scene {
        LeftTop("普通直播间左上角关注", "left_up"),
        ProfileCard("资料卡关注", "personal_card"),
        LongPressPanel("长按面板关注", "in_room_long_press"),
        EndRoomWidget("关播页关注主播", "live_end_head"),
        JoinFansClubAutoFollow("加入粉丝团自动关注", "fansgroup"),
        MicRoomLeftTop("麦序房关注当前上麦主播", "mic_on"),
        PK("pk关注对面主播", "pk_button"),
        MULTI_ANCHOR("主播连线关注对面主播", "multi_window"),
        MEDIA_ANCHOR("媒体连线关注对面主播", "media_window");

        public final String description;
        public final String followEntrancePage;

        public String getFollowEntrancePage() {
            return this.followEntrancePage;
        }

        Scene(String str, String str2) {
            this.description = str;
            this.followEntrancePage = str2;
        }
    }

    public Scene getFollowScene() {
        return this.LJFF;
    }

    public String getFollowSceneString() {
        return this.LJI;
    }

    public String getFollowSource() {
        return this.LIZ;
    }

    public String getFollowTarget() {
        return this.LJII;
    }

    public String getFollowType() {
        return this.LIZJ;
    }

    public String getFollowUserIdStr() {
        return this.LIZIZ;
    }

    public String getIsCurrentAnchor() {
        return this.LJIIIIZZ;
    }

    public String getPreviewSource() {
        return this.LIZLLL;
    }

    public int getTargetIsAnchor() {
        return this.LJ;
    }

    public void setFollowSource(String str) {
        this.LIZ = str;
    }

    public void setFollowType(String str) {
        this.LIZJ = str;
    }

    public void setFollowUserIdStr(String str) {
        this.LIZIZ = str;
    }

    public void setIsAnchor(int i) {
        this.LJ = i;
    }

    public void setPreviewSource(String str) {
        this.LIZLLL = str;
    }

    public FollowLog(int i) {
        this.LJ = i;
    }

    public FollowLog(String str, String str2) {
        this.LJ = -1;
        this.LIZ = str;
        this.LIZIZ = str2;
    }

    public FollowLog setFollowScene(String str, String str2, String str3) {
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
        return this;
    }

    public FollowLog setFollowScene(Scene scene, String str, String str2) {
        this.LJFF = scene;
        this.LJII = str;
        this.LJIIIIZZ = str2;
        return this;
    }

    public FollowLog(String str, String str2, int i) {
        this.LJ = -1;
        this.LIZ = str;
        this.LIZIZ = String.valueOf(str2);
        this.LJ = i;
    }

    public static void injectFollowSceneParams(Map<String, String> map, Scene scene, String str, String str2) {
        IMiddlewareFollowFilter.Companion.injectFollowSceneParams(map, scene.getFollowEntrancePage(), str, str2);
    }
}
