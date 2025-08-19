package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes42.dex */
public class BaseRedPacketContent extends BaseContent {

    @SerializedName("cover_id")
    public String coverId;

    @SerializedName("cover_sub_title")
    public String coverSubTitle;

    @SerializedName("cover_url")
    public String coverUrl;

    @SerializedName("order_no")
    public String orderNo;

    @SerializedName("owner_id")
    public String ownerId;
    public transient String picturePath;

    @SerializedName("redpacket_no")
    public String redPacketNo;

    @SerializedName("redpacket_type")
    public int redPacketType;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("cover_type")
    public String coverType = "";

    @SerializedName("open_mode")
    public String openMode = "0";

    @SerializedName("open_command")
    public String openCommand = "";

    @SerializedName("recv_user_ids")
    public String recvUserIds = "";

    @SerializedName("redpacket_channel")
    public int redPacketChannel = -1;

    public String getCoverId() {
        return this.coverId;
    }

    public String getCoverSubTitle() {
        return this.coverSubTitle;
    }

    public String getCoverType() {
        return this.coverType;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public String getOpenCommand() {
        return this.openCommand;
    }

    public String getOpenMode() {
        return this.openMode;
    }

    public String getOrderNo() {
        return this.orderNo;
    }

    public String getRecvUserIds() {
        return this.recvUserIds;
    }

    public int getRedPacketChannel() {
        return this.redPacketChannel;
    }

    public String getRedPacketNo() {
        return this.redPacketNo;
    }

    public int getRedPacketType() {
        return this.redPacketType;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public String getTitle() {
        return this.title;
    }

    public Boolean isAudioType() {
        return Boolean.valueOf(TextUtils.equals(this.openMode, "2"));
    }

    public Boolean isCommandType() {
        return Boolean.valueOf(TextUtils.equals(this.openMode, ProfileManager.VERSION));
    }

    public boolean isFansCreatorRedPacket() {
        if (this.type == 7401) {
            return true;
        }
        return false;
    }

    public Boolean isShootType() {
        return Boolean.valueOf(TextUtils.equals(this.openMode, "3"));
    }

    public long getOwnerId() {
        String str = this.ownerId;
        if (str == null) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.bas243", "gowid", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return 0L;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (this.type == 14001) {
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f1147e1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1147e1));
        sb.append(this.title);
        return StringBuilderCache.release(sb);
    }

    public void setCoverId(String str) {
        this.coverId = str;
    }

    public void setCoverSubTitle(String str) {
        this.coverSubTitle = str;
    }

    public void setCoverType(String str) {
        this.coverType = str;
    }

    public void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public void setOpenCommand(String str) {
        this.openCommand = str;
    }

    public void setOpenMode(String str) {
        this.openMode = str;
    }

    public void setOrderNo(String str) {
        this.orderNo = str;
    }

    public void setPicturePath(String str) {
        this.picturePath = str;
    }

    public void setRecvUserIds(String str) {
        this.recvUserIds = str;
    }

    public void setRedPacketChannel(int i) {
        this.redPacketChannel = i;
    }

    public void setRedPacketNo(String str) {
        this.redPacketNo = str;
    }

    public void setRedPacketType(int i) {
        this.redPacketType = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getPicturePath(Message message) {
        if (!TextUtils.isEmpty(this.picturePath)) {
            return this.picturePath;
        }
        if (message != null) {
            return message.getLocalExt().get("ext_picture_local_path");
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint4RefMode(int i) {
        if (i == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1147e1));
            sb.append(this.title);
            return StringBuilderCache.release(sb);
        }
        return C1740710vI2.LIZJ().getString(R.string.__res_0x7f1147e1);
    }
}
