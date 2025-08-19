package com.ss.android.ugc.aweme.story.model;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes3.dex */
public class Story implements Cloneable {
    public List<Aweme> awemes;

    @SerializedName("skylight_display_tag")
    public String skyLightDisplayTag;

    @SerializedName("status")
    public int status;

    @SerializedName("type")
    public int type;

    @SerializedName("update_time")
    public long updateTime;

    @SerializedName("user_info")
    public User userInfo;

    public void setRead() {
        this.status = 1;
    }

    public List<Aweme> getAwemes() {
        return this.awemes;
    }

    public int getStatus() {
        return this.status;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public User getUserInfo() {
        return this.userInfo;
    }

    public boolean isRead() {
        if (this.status == 1) {
            return true;
        }
        return false;
    }

    public boolean isStory() {
        if (this.type == 0) {
            return true;
        }
        return false;
    }

    public String getLiveUid() {
        User user = this.userInfo;
        if (user == null) {
            return "";
        }
        return user.getLiveUid();
    }

    public boolean isFollowing() {
        if (this.type == 2) {
            return true;
        }
        return false;
    }

    public boolean isLive() {
        int i = this.type;
        if (i == 1 || i == 5 || i == 6) {
            return true;
        }
        return false;
    }

    public boolean isNewLiveType() {
        int i = this.type;
        if (i != 5 && i != 6) {
            return false;
        }
        return true;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Story m980clone() {
        try {
            return (Story) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.mo.sto52", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public String getUid() {
        if (getUserInfo() == null) {
            return null;
        }
        return getUserInfo().getUid();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Story{status=");
        sb.append(this.status);
        sb.append(", userInfo=");
        sb.append(this.userInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAwemes(List<Aweme> list) {
        this.awemes = list;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public void setUserInfo(User user) {
        this.userInfo = user;
    }
}
