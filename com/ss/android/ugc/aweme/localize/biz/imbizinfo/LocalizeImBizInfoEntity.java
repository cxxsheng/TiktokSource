package com.ss.android.ugc.aweme.localize.biz.imbizinfo;

import X.C378860EmX;
import X.InterfaceC377530EkO;
import X.InterfaceC378910Emc;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.WebcastSpInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.FormatData;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes33.dex */
public final class LocalizeImBizInfoEntity implements InterfaceC377530EkO, InterfaceC378910Emc {
    public static final C378860EmX Companion = new Object() { // from class: X.0EmX
    };
    public static final Lazy<Type> roleIdListTypeToken$delegate = LazyKt__LazyJVMKt.lazy((LocalizeImBizInfoEntity$Companion$roleIdListTypeToken$2) new Function0<Type>() { // from class: com.ss.android.ugc.aweme.localize.biz.imbizinfo.LocalizeImBizInfoEntity$Companion$roleIdListTypeToken$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Type invoke() {
            return new TypeToken<List<? extends Long>>() { // from class: X.01o8
            }.getType();
        }
    });

    @SerializedName("alias_nickname")
    public String aiAliasNickName;

    @SerializedName("ai_double_ascription_sec_uid")
    public String aiDoubleAscriptionSecUid;

    @SerializedName("ai_double_sec_uid")
    public String aiDoubleSecUid;

    @SerializedName("avatar_format")
    public FormatData aiFormatData;
    public transient String aiFormatDataString;

    @SerializedName("avatar_signature")
    public String aiSignature;

    @SerializedName("ai_single_chat")
    public int aiSingleChat;

    @SerializedName("bless_end_time")
    public long blessEndTime;

    @SerializedName("bot_extra_info")
    public IMUser.BotExtraInfo botExtraInfo;
    public transient String botExtraInfoStr;

    @SerializedName("deleted")
    public int deleted;

    @SerializedName("has_e_account_role")
    public boolean hasEAccountRole;
    public transient String imRoleIdListString;

    @SerializedName("main_ai_double")
    public boolean isAiDoubleMain;

    @SerializedName("image_send_exempt")
    public boolean isImageExempt;

    @SerializedName("is_im_oversea_user")
    public int isOverSeaUser;

    @SerializedName("modify_time")
    public long modifyTime;

    @SerializedName("im_role_ids")
    public List<Long> roleIds;

    @SerializedName("role_tag")
    public String roleTag;

    @SerializedName("sync_time")
    public long syncTime;

    @SerializedName("uid")
    public String uid;

    @SerializedName("webcast_sp_info")
    public WebcastSpInfo webcastSpInfo;
    public transient String webcastSpInfoString;

    @SerializedName("im_activeness")
    public int imActiveLevel = -1;

    @SerializedName("can_share_message")
    public int shareStatus = 1;
    public transient long lastUpdateUserLabelInfoTime = -1;

    @Override // X.InterfaceC377530EkO
    public void deserialize() {
    }

    public final String getAiAliasNickName() {
        return this.aiAliasNickName;
    }

    public final String getAiDoubleAscriptionSecUid() {
        return this.aiDoubleAscriptionSecUid;
    }

    public final String getAiDoubleSecUid() {
        return this.aiDoubleSecUid;
    }

    public final String getAiFormatDataString() {
        return this.aiFormatDataString;
    }

    public final String getAiSignature() {
        return this.aiSignature;
    }

    public final int getAiSingleChat() {
        return this.aiSingleChat;
    }

    public final long getBlessEndTime() {
        return this.blessEndTime;
    }

    public final String getBotExtraInfoStr() {
        return this.botExtraInfoStr;
    }

    @Override // X.InterfaceC377530EkO
    public int getDeleted() {
        return this.deleted;
    }

    public final boolean getHasEAccountRole() {
        return this.hasEAccountRole;
    }

    public final int getImActiveLevel() {
        return this.imActiveLevel;
    }

    public final String getImRoleIdListString() {
        return this.imRoleIdListString;
    }

    public final long getLastUpdateUserLabelInfoTime() {
        return this.lastUpdateUserLabelInfoTime;
    }

    @Override // X.InterfaceC377530EkO
    public long getModifyTime() {
        return this.modifyTime;
    }

    public final String getRoleTag() {
        return this.roleTag;
    }

    public final int getShareStatus() {
        return this.shareStatus;
    }

    public long getSyncTime() {
        return this.syncTime;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getWebcastSpInfoString() {
        return this.webcastSpInfoString;
    }

    public final boolean isAiDoubleMain() {
        return this.isAiDoubleMain;
    }

    public final boolean isImageExempt() {
        return this.isImageExempt;
    }

    public final int isOverSeaUser() {
        return this.isOverSeaUser;
    }

    @Override // X.InterfaceC377530EkO
    public String getPrimaryKey() {
        String str = this.uid;
        if (str == null) {
            return "";
        }
        return str;
    }

    private final Gson getGson() {
        return GsonProvider.CC.get().getGson();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(uid:");
        sb.append(this.uid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FormatData getAiFormatData() {
        Object objCreateFailure;
        FormatData formatData = this.aiFormatData;
        if (formatData != null) {
            return formatData;
        }
        String str = this.aiFormatDataString;
        if (str != null && str.length() > 0) {
            Object obj = null;
            if (1 != 0) {
                try {
                    objCreateFailure = (FormatData) getGson().fromJson(str, FormatData.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.biz.imbizinfo.LocalizeImBizInfoEntity", "getAiFormatData", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                this.aiFormatData = (FormatData) obj;
            }
        }
        return this.aiFormatData;
    }

    public final IMUser.BotExtraInfo getBotExtraInfo() {
        Object objCreateFailure;
        IMUser.BotExtraInfo botExtraInfo = this.botExtraInfo;
        if (botExtraInfo != null) {
            return botExtraInfo;
        }
        String str = this.botExtraInfoStr;
        if (str != null && str.length() > 0) {
            Object obj = null;
            if (1 != 0) {
                try {
                    objCreateFailure = (IMUser.BotExtraInfo) getGson().fromJson(str, IMUser.BotExtraInfo.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.biz.imbizinfo.LocalizeImBizInfoEntity", "getBotExtraInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                this.botExtraInfo = (IMUser.BotExtraInfo) obj;
            }
        }
        return this.botExtraInfo;
    }

    public final List<Long> getRoleIds() {
        boolean z;
        Object objCreateFailure;
        List<Long> list = this.roleIds;
        if (list != null) {
            return list;
        }
        String str = this.imRoleIdListString;
        if (str != null) {
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            Object obj = null;
            if (!z) {
                str = null;
            }
            if (str != null) {
                try {
                    Gson gson = getGson();
                    Companion.getClass();
                    objCreateFailure = (List) gson.fromJson(str, roleIdListTypeToken$delegate.getValue());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.biz.imbizinfo.LocalizeImBizInfoEntity", "getRoleIds", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                this.roleIds = (List) obj;
            }
        }
        return this.roleIds;
    }

    public final WebcastSpInfo getWebcastSpInfo() {
        Object objCreateFailure;
        WebcastSpInfo webcastSpInfo = this.webcastSpInfo;
        if (webcastSpInfo != null) {
            return webcastSpInfo;
        }
        String str = this.webcastSpInfoString;
        if (str != null && str.length() > 0) {
            Object obj = null;
            if (1 != 0) {
                try {
                    objCreateFailure = (WebcastSpInfo) getGson().fromJson(str, WebcastSpInfo.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.biz.imbizinfo.LocalizeImBizInfoEntity", "getWebcastSpInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                this.webcastSpInfo = (WebcastSpInfo) obj;
            }
        }
        return this.webcastSpInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC377530EkO
    public void serialize() {
        Object objCreateFailure;
        Object objCreateFailure2;
        String str;
        Object objCreateFailure3;
        String str2;
        String str3;
        List<Long> roleIds = getRoleIds();
        String str4 = null;
        if (roleIds == null || !(!roleIds.isEmpty())) {
            roleIds = null;
        }
        try {
            objCreateFailure = getGson().toJson(roleIds);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.biz.imbizinfo.LocalizeImBizInfoEntity", "ser6", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        this.imRoleIdListString = (String) objCreateFailure;
        WebcastSpInfo webcastSpInfo = getWebcastSpInfo();
        if (webcastSpInfo != null) {
            try {
                objCreateFailure2 = getGson().toJson(webcastSpInfo);
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.localize.biz.imbizinfo.LocalizeImBizInfoEntity", "ser6", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                objCreateFailure2 = null;
            }
            str = (String) objCreateFailure2;
        } else {
            str = null;
        }
        this.webcastSpInfoString = str;
        FormatData aiFormatData = getAiFormatData();
        if (aiFormatData != null) {
            try {
                objCreateFailure3 = getGson().toJson(aiFormatData);
                Result.m1866constructorimpl(objCreateFailure3);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.localize.biz.imbizinfo.LocalizeImBizInfoEntity", "ser6", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure3 = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(objCreateFailure3);
            }
            if (Result.m1872isFailureimpl(objCreateFailure3)) {
                objCreateFailure3 = null;
            }
            str2 = (String) objCreateFailure3;
        } else {
            str2 = null;
        }
        this.aiFormatDataString = str2;
        IMUser.BotExtraInfo botExtraInfo = getBotExtraInfo();
        if (botExtraInfo != null) {
            try {
                String json = getGson().toJson(botExtraInfo);
                Result.m1866constructorimpl(json);
                str3 = json;
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.localize.biz.imbizinfo.LocalizeImBizInfoEntity", "ser6", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure4 = ResultKt.createFailure(th4);
                Result.m1866constructorimpl(objCreateFailure4);
                str3 = objCreateFailure4;
            }
            if (!Result.m1872isFailureimpl(str3)) {
                str4 = str3;
            }
            str4 = str4;
        }
        this.botExtraInfoStr = str4;
    }

    public final void setAiAliasNickName(String str) {
        this.aiAliasNickName = str;
    }

    public final void setAiDoubleAscriptionSecUid(String str) {
        this.aiDoubleAscriptionSecUid = str;
    }

    public final void setAiDoubleMain(boolean z) {
        this.isAiDoubleMain = z;
    }

    public final void setAiDoubleSecUid(String str) {
        this.aiDoubleSecUid = str;
    }

    public final void setAiFormatData(FormatData formatData) {
        this.aiFormatData = formatData;
    }

    public final void setAiFormatDataString(String str) {
        this.aiFormatDataString = str;
    }

    public final void setAiSignature(String str) {
        this.aiSignature = str;
    }

    public final void setAiSingleChat(int i) {
        this.aiSingleChat = i;
    }

    public final void setBlessEndTime(long j) {
        this.blessEndTime = j;
    }

    public final void setBotExtraInfo(IMUser.BotExtraInfo botExtraInfo) {
        this.botExtraInfo = botExtraInfo;
    }

    public final void setBotExtraInfoStr(String str) {
        this.botExtraInfoStr = str;
    }

    @Override // X.InterfaceC377530EkO
    public void setDeleted(int i) {
        this.deleted = i;
    }

    public final void setHasEAccountRole(boolean z) {
        this.hasEAccountRole = z;
    }

    public final void setImActiveLevel(int i) {
        this.imActiveLevel = i;
    }

    public final void setImRoleIdListString(String str) {
        this.imRoleIdListString = str;
    }

    public final void setImageExempt(boolean z) {
        this.isImageExempt = z;
    }

    public final void setLastUpdateUserLabelInfoTime(long j) {
        this.lastUpdateUserLabelInfoTime = j;
    }

    @Override // X.InterfaceC377530EkO
    public void setModifyTime(long j) {
        this.modifyTime = j;
    }

    public final void setOverSeaUser(int i) {
        this.isOverSeaUser = i;
    }

    public final void setRoleIds(List<Long> list) {
        this.roleIds = list;
    }

    public final void setRoleTag(String str) {
        this.roleTag = str;
    }

    public final void setShareStatus(int i) {
        this.shareStatus = i;
    }

    @Override // X.InterfaceC377530EkO
    public void setSyncTime(long j) {
        this.syncTime = j;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void setWebcastSpInfo(WebcastSpInfo webcastSpInfo) {
        this.webcastSpInfo = webcastSpInfo;
    }

    public final void setWebcastSpInfoString(String str) {
        this.webcastSpInfoString = str;
    }
}
