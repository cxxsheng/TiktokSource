package com.ss.android.ugc.aweme.im.compatible;

import X.C01FZ;
import X.C0K4F;
import X.C1754050vdY;
import X.C1918770zvE;
import X.C20548215Lx;
import X.C568800MCl;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.FireWidgetGuideFrequencyConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareTaskRecord;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ChatRoomKevaConfig {
    public static final C20548215Lx Companion = new C20548215Lx();
    public static volatile ChatRoomKevaConfig sInstance;
    public static volatile long uid;
    public final Keva didKeva;
    public final Gson gson;
    public final String keyCloseFriendNoticeShowData;
    public final Keva uidKeva;

    @JvmStatic
    public static final ChatRoomKevaConfig get() {
        Companion.getClass();
        return C20548215Lx.LIZ();
    }

    public final C01FZ getCloseFriendNoticeShowData() {
        try {
            return (C01FZ) this.gson.fromJson(this.uidKeva.getString("closeFriendNoticeShowData", ""), C01FZ.class);
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final FireWidgetGuideFrequencyConfig getFireWidgetDialogFrequency() {
        try {
            return (FireWidgetGuideFrequencyConfig) this.gson.fromJson(this.uidKeva.getString("fireWidgetDialogFrequency", ""), FireWidgetGuideFrequencyConfig.class);
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final FireWidgetGuideFrequencyConfig getFireWidgetDialogFrequencyNew() {
        try {
            return (FireWidgetGuideFrequencyConfig) this.gson.fromJson(this.uidKeva.getString("fireWidgetDialogFrequencyNew", ""), FireWidgetGuideFrequencyConfig.class);
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final FireWidgetGuideFrequencyConfig getFireWidgetTopbarFrequency() {
        try {
            return (FireWidgetGuideFrequencyConfig) this.gson.fromJson(this.uidKeva.getString("fireWidgetTopbarFrequency", ""), FireWidgetGuideFrequencyConfig.class);
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final boolean getHasShowDanmuEmojiAnimation() {
        return this.didKeva.getBoolean("hasShowDanmuEmojiAnimation", false);
    }

    public final FireWidgetGuideFrequencyConfig getPetWidgetWebpDialogFrequency() {
        try {
            return (FireWidgetGuideFrequencyConfig) this.gson.fromJson(this.uidKeva.getString("petWidgetWebpDialogFrequency", ""), FireWidgetGuideFrequencyConfig.class);
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final C1918770zvE getSelectASRLanguage() {
        try {
            return (C1918770zvE) this.gson.fromJson(this.uidKeva.getString("selectASRLanguage", ""), C1918770zvE.class);
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final ShareTaskRecord getShareVideoTask() {
        try {
            return (ShareTaskRecord) this.gson.fromJson(this.uidKeva.getString("shareVideoTask", ""), ShareTaskRecord.class);
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public final void setCloseFriendNoticeShowData(C01FZ c01fz) {
        try {
            this.uidKeva.storeString("closeFriendNoticeShowData", this.gson.toJson(c01fz));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setFireWidgetDialogFrequency(FireWidgetGuideFrequencyConfig fireWidgetGuideFrequencyConfig) {
        try {
            this.uidKeva.storeString("fireWidgetDialogFrequency", this.gson.toJson(fireWidgetGuideFrequencyConfig));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setFireWidgetDialogFrequencyNew(FireWidgetGuideFrequencyConfig fireWidgetGuideFrequencyConfig) {
        try {
            this.uidKeva.storeString("fireWidgetDialogFrequencyNew", this.gson.toJson(fireWidgetGuideFrequencyConfig));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setFireWidgetTopbarFrequency(FireWidgetGuideFrequencyConfig fireWidgetGuideFrequencyConfig) {
        try {
            this.uidKeva.storeString("fireWidgetTopbarFrequency", this.gson.toJson(fireWidgetGuideFrequencyConfig));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setHasShowDanmuEmojiAnimation(boolean z) {
        this.didKeva.storeBoolean("hasShowDanmuEmojiAnimation", z);
    }

    public final void setPetWidgetWebpDialogFrequency(FireWidgetGuideFrequencyConfig fireWidgetGuideFrequencyConfig) {
        try {
            this.uidKeva.storeString("petWidgetWebpDialogFrequency", this.gson.toJson(fireWidgetGuideFrequencyConfig));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setSelectASRLanguage(C1918770zvE c1918770zvE) {
        try {
            this.uidKeva.storeString("selectASRLanguage", this.gson.toJson(c1918770zvE));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final void setShareVideoTask(ShareTaskRecord shareTaskRecord) {
        try {
            this.uidKeva.storeString("shareVideoTask", this.gson.toJson(shareTaskRecord));
        } catch (Exception e) {
            e.toString();
        }
    }

    public final Keva getDidKeva() {
        return this.didKeva;
    }

    public final Gson getGson() {
        return this.gson;
    }

    public final Keva getUidKeva() {
        return this.uidKeva;
    }

    public ChatRoomKevaConfig() {
        GsonUtil.LIZ.getClass();
        this.gson = GsonUtil.LIZJ();
        Keva keva = C1754050vdY.LJ().LIZ;
        Intrinsics.checkNotNullExpressionValue(keva, "getUidSp(...)");
        this.uidKeva = keva;
        Keva keva2 = C1754050vdY.LJ().LIZIZ;
        Intrinsics.checkNotNullExpressionValue(keva2, "getDidSp(...)");
        this.didKeva = keva2;
        this.keyCloseFriendNoticeShowData = "KEY_CLOSE_FRIEND_NOTICE_DATA";
        uid = C568800MCl.LIZLLL();
    }

    public final C01FZ getChatCFNoticeShowData(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.keyCloseFriendNoticeShowData);
        sb.append(conversationId);
        return (C01FZ) C0K4F.LIZIZ(C01FZ.class, keva.getString(StringBuilderCache.release(sb), ""));
    }

    public final void setChatCFNoticeShowData(String conversationId, C01FZ closeFriendNoticeShowData) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(closeFriendNoticeShowData, "closeFriendNoticeShowData");
        String strLIZJ = C0K4F.LIZJ(closeFriendNoticeShowData);
        if (strLIZJ == null) {
            return;
        }
        Keva keva = this.uidKeva;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.keyCloseFriendNoticeShowData);
        sb.append(conversationId);
        keva.storeString(StringBuilderCache.release(sb), strLIZJ);
    }
}
