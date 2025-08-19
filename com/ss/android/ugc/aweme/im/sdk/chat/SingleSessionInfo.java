package com.ss.android.ugc.aweme.im.sdk.chat;

import O.O;
import X.C0FF8;
import X.C1754620veT;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import com.ss.android.ugc.aweme.im.service.model.IMChatExt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class SingleSessionInfo extends SessionInfo {
    public String aiChatExt;
    public Long avatarUid;
    public IMChatExt chatExt;
    public FormatChatInfo formatRoomInfo;
    public IMUser fromUser;
    public IMAdLog imAdLog;
    public boolean isUserFake;
    public String shareUserId;
    public HashSet<Long> singleLogSet;
    public boolean strangerCanSendPic;

    public final String getAiChatExt() {
        return this.aiChatExt;
    }

    public final Long getAvatarUid() {
        return this.avatarUid;
    }

    public final IMChatExt getChatExt() {
        return this.chatExt;
    }

    public final FormatChatInfo getFormatRoomInfo() {
        return this.formatRoomInfo;
    }

    public final IMUser getFromUser() {
        return this.fromUser;
    }

    public final IMAdLog getImAdLog() {
        return this.imAdLog;
    }

    public final String getShareUserId() {
        return this.shareUserId;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo
    public IMUser getSingleChatFromUser() {
        return this.fromUser;
    }

    public final HashSet<Long> getSingleLogSet() {
        return this.singleLogSet;
    }

    public final boolean getStrangerCanSendPic() {
        return this.strangerCanSendPic;
    }

    public final boolean isUserFake() {
        return this.isUserFake;
    }

    public final IMChatExt LIZ() {
        if (this.chatExt == null) {
            this.chatExt = new IMChatExt();
        }
        return this.chatExt;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo
    public List<Long> getSingleChatFromRoleIds() {
        IMUser iMUser = this.fromUser;
        if (iMUser != null) {
            return iMUser.getRoleIds();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo
    public String getSingleChatFromSecUserId() {
        IMUser iMUser = this.fromUser;
        if (iMUser != null) {
            return iMUser.getSecUid();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo
    public String getSingleChatFromUserId() {
        IMUser iMUser = this.fromUser;
        if (iMUser != null) {
            return iMUser.getUid();
        }
        return null;
    }

    public final void replaceFakeUser() {
        IMUser iMUser = this.fromUser;
        if (iMUser != null) {
            if (!iMUser.isFake() && !this.isUserFake) {
                return;
            }
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = iMUser.getUid();
            c0ff8.LIZ.LIZIZ = iMUser.getSecUid();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "SingleSessionInfo-replaceFakeUser";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS918S0100000_34(this, 771));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo
    public String toString() {
        String logString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(" \n shareUserId: ");
        sb.append(this.shareUserId);
        sb.append("\n fromUser: ");
        IMUser iMUser = this.fromUser;
        if (iMUser != null) {
            logString = iMUser.toLogString();
        } else {
            logString = null;
        }
        sb.append(logString);
        sb.append("\n ");
        return StringBuilderCache.release(sb);
    }

    public final void fillWithImUser() {
        IMUser iMUser = this.fromUser;
        if (iMUser == null) {
            return;
        }
        setRelationTag(iMUser.getFollowStatus());
        String uid = iMUser.getUid();
        String str = this.shareUserId;
        if (str == null || str.length() == 0) {
            this.shareUserId = uid;
        }
        if (getConversationId().length() == 0 && uid != null && uid.length() != 0) {
            try {
                long j = Long.parseLong(uid);
                if (j > 0) {
                    setConversationId(C1754620veT.LIZIZ(j));
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.sin13", "fil1wimus", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.e(th);
            }
            IMLog.LIZJ(O.C("fillWithImUser uid invalid: ", uid));
        }
    }

    public final void setAiChatExt(String str) {
        this.aiChatExt = str;
    }

    public final void setAvatarUid(Long l) {
        this.avatarUid = l;
    }

    public final void setChatExt(IMChatExt iMChatExt) {
        this.chatExt = iMChatExt;
    }

    public final void setFormatRoomInfo(FormatChatInfo formatChatInfo) {
        this.formatRoomInfo = formatChatInfo;
    }

    public final void setFromUser(IMUser iMUser) {
        this.fromUser = iMUser;
    }

    public final void setImAdLog(IMAdLog iMAdLog) {
        this.imAdLog = iMAdLog;
    }

    public final void setShareUserId(String str) {
        this.shareUserId = str;
    }

    public final void setSingleLogSet(HashSet<Long> hashSet) {
        this.singleLogSet = hashSet;
    }

    public final void setStrangerCanSendPic(boolean z) {
        this.strangerCanSendPic = z;
    }

    public final void setUserFake(boolean z) {
        this.isUserFake = z;
    }

    public final void fillChatExt(String str, String str2) {
        String str3;
        IMChatExt iMChatExtLIZ;
        IMChatExt iMChatExtLIZ2;
        IMChatExt iMChatExtLIZ3;
        IMChatExt iMChatExtLIZ4 = LIZ();
        if (iMChatExtLIZ4 != null) {
            str3 = iMChatExtLIZ4.ext;
        } else {
            str3 = null;
        }
        if ((str3 == null || str3.length() == 0) && (iMChatExtLIZ = LIZ()) != null) {
            iMChatExtLIZ.ext = str;
        }
        if (str2 != null && str2.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                String strOptString = jSONObject.optString("commerce_scene", "");
                String strOptString2 = jSONObject.optString("action_scene", "");
                if (strOptString != null && strOptString.length() != 0 && (iMChatExtLIZ3 = LIZ()) != null) {
                    iMChatExtLIZ3.commerceScene = strOptString;
                }
                if (strOptString2 != null && strOptString2.length() != 0 && (iMChatExtLIZ2 = LIZ()) != null) {
                    iMChatExtLIZ2.actionScene = strOptString2;
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.sin13", "fil1cha3ext1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                return;
            }
        }
        IMLog.LIZJ("extraJson is null");
    }
}
