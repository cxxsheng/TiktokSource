package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0FQE;
import X.C1729700v0H;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C1754620veT;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.proto.TipsExtra;
import com.ss.android.ugc.aweme.im.proto.TipsTemplate;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMLightInteractionNoticeSetting;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.relations.UIManager;
import com.ss.android.ugc.aweme.im.sdk.setting.ContentParseSetting;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes29.dex */
public class SystemContent extends BaseContent implements Parcelable {
    public static final Parcelable.Creator<SystemContent> CREATOR = new Parcelable.Creator<SystemContent>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SystemContent[] newArray(int i) {
            return new SystemContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SystemContent createFromParcel(Parcel parcel) {
            return new SystemContent(parcel);
        }
    };

    @SerializedName("mango_activity_type")
    public String activityType;

    @SerializedName("button_text_after")
    public String buttonAfter;

    @SerializedName("button_text_before")
    public String buttonBefore;

    @SerializedName("desc")
    public String desc;

    @SerializedName("dialog_type")
    public DialogKey[] dialogType;

    @SerializedName("Direction")
    public String direction;

    @SerializedName("unread")
    public int enterGroupApplyUnreadCount;

    @SerializedName("exam_templates")
    public ExamTemplete[] examTemplete;

    @SerializedName("fallback_tips")
    public String fallbackTips;

    @SerializedName("group_tips")
    public String groupNoticeTips;

    @SerializedName("hello_stickers")
    public List<Emoji> helloStickers;

    @SerializedName("hint_tips")
    public String hintTips;

    @SerializedName("cover_url")
    public String iconUrl;

    @SerializedName("is_can_push_flag")
    public int isCanPushFlag;

    @SerializedName("left_icon_url")
    public String leftIconUrl;

    @SerializedName("android_filter_max_version")
    public String maxVersion;

    @SerializedName("duoshan_android_filter_max_version")
    public String mayaMaxVersion;

    @SerializedName("duoshan_android_filter_min_version")
    public String mayaMinVersion;

    @SerializedName("android_filter_min_version")
    public String minVersion;

    @SerializedName("mob_ext")
    public Map<String, String> mobExt;

    @SerializedName("new_template")
    public Key[] newTemplate;

    @SerializedName("new_tips")
    public String newTips;

    @SerializedName("notice_text")
    public String noticeText;

    @SerializedName("pic_url")
    public String picUrl;

    @SerializedName("priority_sub_title")
    public String prioritySubTitle;

    @SerializedName("push_detail")
    public String pushDetail;

    @SerializedName("mango_reflow_channel")
    public String reflowChannel;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("schema_url")
    public String schema;

    @SerializedName("strong_template")
    public Key[] strongTemplate;

    @SerializedName("strong_tips")
    public String strongTips;

    @SerializedName("style")
    public String style;

    @SerializedName("template")
    public Key[] template;

    @SerializedName("tips")
    public String tips;

    @SerializedName("tips_android_filter_max_version")
    public String tipsMaxVersion;

    @SerializedName("tips_android_filter_min_version")
    public String tipsMinVersion;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("reward_toast_content")
    public RewardToastContent toastStruct;

    @SerializedName("urge_time_stamp")
    public long urgeTime;

    public static class StyleType {
        public static String FULL_ACTION = "full";
        public static String NO_ACTION = "no_action";
        public static String TEXT_ACTION = "text_action";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static class DialogKey implements Parcelable, Serializable {
        public static final Parcelable.Creator<DialogKey> CREATOR = new Parcelable.Creator<DialogKey>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.DialogKey.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public DialogKey[] newArray(int i) {
                return new DialogKey[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public DialogKey createFromParcel(Parcel parcel) {
                return new DialogKey(parcel);
            }
        };

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public String content;

        @SerializedName("key")
        public int key;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public DialogKey() {
        }

        public String getContent() {
            return this.content;
        }

        public int getKey() {
            return this.key;
        }

        public void setKey(int i) {
            this.key = i;
        }

        public DialogKey(Parcel parcel) {
            this.key = parcel.readInt();
            this.content = parcel.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.key);
            parcel.writeString(this.content);
        }
    }

    public static class ExamTemplete implements Parcelable, Serializable {
        public static final Parcelable.Creator<ExamTemplete> CREATOR = new Parcelable.Creator<ExamTemplete>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.ExamTemplete.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ExamTemplete[] newArray(int i) {
                return new ExamTemplete[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ExamTemplete createFromParcel(Parcel parcel) {
                return new ExamTemplete(parcel);
            }
        };

        @SerializedName("id")
        public int examId;

        @SerializedName("sub_id")
        public int examSubId;

        @SerializedName("url")
        public String examUrl;

        @SerializedName("ext")
        public String extStr;

        @SerializedName("try_times")
        public int maxExamTryTimes;

        @SerializedName("type")
        public int type;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public ExamTemplete() {
        }

        public int getExamId() {
            return this.examId;
        }

        public int getExamSubId() {
            return this.examSubId;
        }

        public String getExamUrl() {
            return this.examUrl;
        }

        public String getExtStr() {
            return this.extStr;
        }

        public int getMaxExamTryTimes() {
            return this.maxExamTryTimes;
        }

        public int getType() {
            return this.type;
        }

        public ExamTemplete(Parcel parcel) {
            this.examId = parcel.readInt();
            this.examSubId = parcel.readInt();
            this.examUrl = parcel.readString();
            this.maxExamTryTimes = parcel.readInt();
            this.extStr = parcel.readString();
            this.type = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.examId);
            parcel.writeInt(this.examSubId);
            parcel.writeString(this.examUrl);
            parcel.writeInt(this.maxExamTryTimes);
            parcel.writeString(this.extStr);
            parcel.writeInt(this.type);
        }
    }

    public static class Key implements Parcelable, Serializable {
        public static final Parcelable.Creator<Key> CREATOR = new Parcelable.Creator<Key>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.Key.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Key[] newArray(int i) {
                return new Key[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Key createFromParcel(Parcel parcel) {
                return new Key(parcel);
            }
        };

        @SerializedName("action")
        public int action;

        @SerializedName(MiPushMessage.KEY_EXTRA)
        public Map<String, String> extra;

        @SerializedName("index_local")
        public int indexLocal;

        @SerializedName("key")
        public String key;

        @SerializedName("link")
        public String link;

        @SerializedName("name")
        public String name;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int getAction() {
            return this.action;
        }

        public Map<String, String> getExtra() {
            return this.extra;
        }

        public int getIndexLocal() {
            return this.indexLocal;
        }

        public String getKey() {
            return this.key;
        }

        public String getLink() {
            return this.link;
        }

        public String getName() {
            return this.name;
        }

        public Key() {
            this.indexLocal = -1;
        }

        public void setAction(int i) {
            this.action = i;
        }

        public void setExtra(Map<String, String> map) {
            this.extra = map;
        }

        public void setIndexLocal(int i) {
            this.indexLocal = i;
        }

        public void setKey(String str) {
            this.key = str;
        }

        public void setLink(String str) {
            this.link = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public static Map<String, String> from(TipsExtra tipsExtra) {
            if (tipsExtra == null) {
                return null;
            }
            HashMap map = new HashMap();
            String str = tipsExtra.link_type;
            if (str != null) {
                map.put("link_type", str);
            }
            String str2 = tipsExtra.scene;
            if (str2 != null) {
                map.put(Scene.SCENE_SERVICE, str2);
            }
            return map;
        }

        public Key(Parcel parcel) {
            this.indexLocal = -1;
            this.key = parcel.readString();
            this.name = parcel.readString();
            this.link = parcel.readString();
            this.action = parcel.readInt();
            if (this.extra == null) {
                this.extra = new HashMap();
            }
            parcel.readMap(this.extra, HashMap.class.getClassLoader());
            this.indexLocal = parcel.readInt();
        }

        public static Key from(TipsTemplate tipsTemplate) {
            Key key = new Key();
            key.setKey(tipsTemplate.key);
            key.setAction(tipsTemplate.action.intValue());
            key.setLink(tipsTemplate.link);
            key.setName(tipsTemplate.name);
            key.setExtra(from(tipsTemplate.extra));
            return key;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.key);
            parcel.writeString(this.name);
            parcel.writeString(this.link);
            parcel.writeInt(this.action);
            parcel.writeMap(this.extra);
            parcel.writeInt(this.indexLocal);
        }
    }

    public SystemContent() {
    }

    public String getActivityType() {
        return this.activityType;
    }

    public String getButtonAfter() {
        return this.buttonAfter;
    }

    public String getButtonBefore() {
        return this.buttonBefore;
    }

    public String getDesc() {
        return this.desc;
    }

    public DialogKey[] getDialogType() {
        return this.dialogType;
    }

    public String getDirection() {
        return this.direction;
    }

    public int getEnterGroupApplyUnreadCount() {
        return this.enterGroupApplyUnreadCount;
    }

    public ExamTemplete[] getExamTemplete() {
        return this.examTemplete;
    }

    public String getFallbackTips() {
        return this.fallbackTips;
    }

    public String getGroupNoticeTips() {
        return this.groupNoticeTips;
    }

    public List<Emoji> getHelloStickers() {
        return this.helloStickers;
    }

    public String getHintTips() {
        return this.hintTips;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public int getIsCanPushFlag() {
        return this.isCanPushFlag;
    }

    public String getLeftIconUrl() {
        return this.leftIconUrl;
    }

    public Map<String, String> getMobExt() {
        return this.mobExt;
    }

    public Key[] getNewTemplate() {
        return this.newTemplate;
    }

    public String getNewTips() {
        return this.newTips;
    }

    public String getNoticeText() {
        return this.noticeText;
    }

    public String getPicUrl() {
        return this.picUrl;
    }

    public String getPrioritySubTitle() {
        return this.prioritySubTitle;
    }

    public String getPushDetail() {
        return this.pushDetail;
    }

    public String getReflowChannel() {
        return this.reflowChannel;
    }

    public RewardToastContent getRewardToastContent() {
        return this.toastStruct;
    }

    public String getScene() {
        return this.scene;
    }

    public String getSchema() {
        return this.schema;
    }

    public Key[] getStrongTemplate() {
        return this.strongTemplate;
    }

    public String getStrongTips() {
        return this.strongTips;
    }

    public String getStyle() {
        return this.style;
    }

    public Key[] getTemplate() {
        return this.template;
    }

    public String getTips() {
        return this.tips;
    }

    public String getTitle() {
        return this.title;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        return getSystemText(null, false);
    }

    public long getTipsMaxVersion() {
        return BaseContent.safelyReturnLong(this.tipsMaxVersion);
    }

    public long getTipsMinVersion() {
        return BaseContent.safelyReturnLong(this.tipsMinVersion);
    }

    public String wrapMsgCharSequenceHint() {
        return getSystemText(null, true);
    }

    public long getMaxVersion() {
        return DefaultFlavorService.LIZIZ().LJJIJIIJIL(this.maxVersion);
    }

    public long getMinVersion() {
        return DefaultFlavorService.LIZIZ().LJJIJIIJIL(this.minVersion);
    }

    public Map<String, String> getMobExtNotNull() {
        if (this.mobExt == null) {
            this.mobExt = new HashMap();
        }
        return this.mobExt;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public byte getParcelVersion() {
        return (byte) (((byte) ContentParseSetting.LIZJ().LJIILL()) + ContentParseSetting.LIZ());
    }

    public boolean isTypeRelatedToHuolongguoNotie() {
        if (this.type == 180) {
            return true;
        }
        return false;
    }

    public boolean isTypeRelatedToChatMilestone() {
        int i = this.type;
        if (i != 137 && i != 116 && i != 189 && i != 139 && i != 140 && i != 158 && i != 154) {
            return false;
        }
        return true;
    }

    public void setActivityType(String str) {
        this.activityType = str;
    }

    public void setButtonAfter(String str) {
        this.buttonAfter = str;
    }

    public void setButtonBefore(String str) {
        this.buttonBefore = str;
    }

    public void setDialogType(DialogKey[] dialogKeyArr) {
        this.dialogType = dialogKeyArr;
    }

    public void setFallbackTips(String str) {
        this.fallbackTips = str;
    }

    public void setGroupNoticeTips(String str) {
        this.groupNoticeTips = str;
    }

    public void setIsCanPushFlag(int i) {
        this.isCanPushFlag = i;
    }

    public void setNewTemplate(Key[] keyArr) {
        this.newTemplate = keyArr;
    }

    public void setNewTips(String str) {
        this.newTips = str;
    }

    public void setNoticeText(String str) {
        this.noticeText = str;
    }

    public void setPicUrl(String str) {
        this.picUrl = str;
    }

    public void setReflowChannel(String str) {
        this.reflowChannel = str;
    }

    public void setScene(String str) {
        this.scene = str;
    }

    public void setStyle(String str) {
        this.style = str;
    }

    public void setTemplate(Key[] keyArr) {
        this.template = keyArr;
    }

    public void setTips(String str) {
        this.tips = str;
    }

    private void updateGroupMuteNoticeTips(String str) {
        if (this.type == 9994) {
            C1754270vdu.LIZLLL().LJIILJJIL(this, str);
        }
    }

    private boolean placeHolderCanBeDrawable(Key key) {
        Map<String, String> map = key.extra;
        if (map != null && UIManager.LIZ(map.get("replace_drawable"))) {
            return true;
        }
        return false;
    }

    public static class LinkTypeExtra {
        public static boolean isSafeWarningLink(Key key) {
            if (key != null) {
                try {
                    if (key.getExtra() != null) {
                        return TextUtils.equals(key.extra.get("link_type"), "safe_warning");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sys15", "issafwarlin", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent fillContent(Message message) {
        if (message.isRecalled()) {
            return C1754270vdu.LIZIZ().LLIIIZ(message, true);
        }
        if (message.getMsgType() == 509) {
            return C1754270vdu.LIZIZ().LLIIIZ(message, false);
        }
        super.fillContent(message);
        return this;
    }

    public SystemContent(Parcel parcel) {
        super(parcel);
        this.tips = parcel.readString();
        this.hintTips = parcel.readString();
        Parcelable.Creator<Key> creator = Key.CREATOR;
        this.template = (Key[]) parcel.createTypedArray(creator);
        this.newTips = parcel.readString();
        this.newTemplate = (Key[]) parcel.createTypedArray(creator);
        this.fallbackTips = parcel.readString();
        this.strongTips = parcel.readString();
        this.strongTemplate = (Key[]) parcel.createTypedArray(creator);
        this.examTemplete = (ExamTemplete[]) parcel.createTypedArray(ExamTemplete.CREATOR);
        this.groupNoticeTips = parcel.readString();
        this.minVersion = parcel.readString();
        this.maxVersion = parcel.readString();
        this.tipsMinVersion = parcel.readString();
        this.tipsMaxVersion = parcel.readString();
        this.dialogType = (DialogKey[]) parcel.createTypedArray(DialogKey.CREATOR);
        this.iconUrl = parcel.readString();
        this.title = parcel.readString();
        this.desc = parcel.readString();
        this.schema = parcel.readString();
        if (this.mobExt == null) {
            this.mobExt = new HashMap();
        }
        parcel.readMap(this.mobExt, HashMap.class.getClassLoader());
        this.isCanPushFlag = parcel.readInt();
        this.direction = parcel.readString();
        this.urgeTime = parcel.readLong();
        this.pushDetail = parcel.readString();
        this.scene = parcel.readString();
        this.toastStruct = (RewardToastContent) parcel.readParcelable(RewardToastContent.class.getClassLoader());
        this.leftIconUrl = parcel.readString();
        this.style = parcel.readString();
        this.enterGroupApplyUnreadCount = parcel.readInt();
        this.mayaMinVersion = parcel.readString();
        this.mayaMaxVersion = parcel.readString();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044 A[Catch: Exception -> 0x004d, TRY_LEAVE, TryCatch #0 {Exception -> 0x004d, blocks: (B:14:0x003e, B:16:0x0044), top: B:21:0x003e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String getSystemText(java.lang.String r11, boolean r12) throws java.lang.NumberFormatException {
        /*
            r10 = this;
            java.lang.String r0 = r10.tips
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Lb
            java.lang.String r0 = r10.tips
            return r0
        Lb:
            r10.updateGroupMuteNoticeTips(r11)
            java.lang.String r8 = r10.tips
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key[] r7 = r10.template
            if (r7 == 0) goto L5c
            int r6 = r7.length
            r9 = 0
            r5 = 0
        L17:
            if (r5 >= r6) goto L5c
            r2 = r7[r5]
            java.lang.String r0 = r2.getKey()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L59
            r0 = 0
            r10.updateUserActionKeyName(r2, r11, r0)
            r0 = 1
            java.lang.String r8 = r10.updateLightInteractionKeyName(r2, r8, r0)
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = r2.getKey()
            r1[r9] = r0
            java.lang.String r0 = "{{%s}}"
            java.lang.String r1 = java.lang.String.format(r0, r1)
            if (r12 == 0) goto L44
            boolean r0 = r10.placeHolderCanBeDrawable(r2)     // Catch: java.lang.Exception -> L4d
            if (r0 != 0) goto L59
        L44:
            java.lang.String r0 = r2.getName()     // Catch: java.lang.Exception -> L4d
            java.lang.String r8 = r8.replace(r1, r0)     // Catch: java.lang.Exception -> L4d
            goto L59
        L4d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.sd.cha.mo.sys11"
            java.lang.String r0 = "gsyste"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L59:
            int r5 = r5 + 1
            goto L17
        L5c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.getSystemText(java.lang.String, boolean):java.lang.String");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeBaseToParcel(parcel, i);
        parcel.writeString(this.tips);
        parcel.writeString(this.hintTips);
        parcel.writeTypedArray(this.template, i);
        parcel.writeString(this.newTips);
        parcel.writeTypedArray(this.newTemplate, i);
        parcel.writeString(this.fallbackTips);
        parcel.writeString(this.strongTips);
        parcel.writeTypedArray(this.strongTemplate, i);
        parcel.writeTypedArray(this.examTemplete, i);
        parcel.writeString(this.groupNoticeTips);
        parcel.writeString(this.minVersion);
        parcel.writeString(this.maxVersion);
        parcel.writeString(this.tipsMinVersion);
        parcel.writeString(this.tipsMaxVersion);
        parcel.writeTypedArray(this.dialogType, i);
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.title);
        parcel.writeString(this.desc);
        parcel.writeString(this.schema);
        parcel.writeMap(this.mobExt);
        parcel.writeInt(this.isCanPushFlag);
        parcel.writeString(this.direction);
        parcel.writeLong(this.urgeTime);
        parcel.writeString(this.pushDetail);
        parcel.writeString(this.scene);
        parcel.writeParcelable(this.toastStruct, i);
        parcel.writeString(this.leftIconUrl);
        parcel.writeString(this.style);
        parcel.writeInt(this.enterGroupApplyUnreadCount);
        parcel.writeString(this.mayaMinVersion);
        parcel.writeString(this.mayaMaxVersion);
    }

    public String updateLightInteractionKeyName(Key key, String str, boolean z) {
        EntryLightInteractionConf entryLightInteractionConfLIZ;
        if (((Boolean) IMLightInteractionNoticeSetting.LIZ.getValue()).booleanValue() && key.getAction() == 26 && key.getExtra() != null) {
            String str2 = key.getExtra().get("light_interaction_path");
            String str3 = key.getExtra().get("sec_uid");
            if (!TextUtils.isEmpty(str2) && (entryLightInteractionConfLIZ = LightInteractionService.LIZIZ.LIZ(str2, str3, null, false)) != null && !TextUtils.isEmpty(entryLightInteractionConfLIZ.LJFF())) {
                key.setName(entryLightInteractionConfLIZ.LJFF());
            }
            if (TextUtils.isEmpty(key.getName()) || z) {
                return str.replace(String.format(" {{%s}}", key.getKey()), "");
            }
        }
        return str;
    }

    public void updateUserActionKeyName(Key key, String str, Message message) throws NumberFormatException {
        long j;
        String str2;
        String str3 = str;
        if (key.getAction() == 12 && key.getExtra() != null) {
            String str4 = key.getExtra().get("cur_user_replace");
            Boolean boolValueOf = Boolean.valueOf(TextUtils.equals(key.getExtra().get("cur_user_replace_me"), ProfileManager.VERSION));
            Boolean boolValueOf2 = Boolean.valueOf(TextUtils.equals(key.getExtra().get("need_quote"), ProfileManager.VERSION));
            String str5 = key.getExtra().get("uid");
            String str6 = key.getExtra().get("sec_uid");
            boolean zEquals = TextUtils.equals(key.getExtra().get("is_pet"), ProfileManager.VERSION);
            try {
                j = Long.parseLong(str5);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sys11", "uusactkna", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (j == -1) {
                int i = this.type;
                if (i != 120) {
                    if (i == 116) {
                        String str7 = key.getExtra().get("conversation_id");
                        if (!TextUtils.isEmpty(str7)) {
                            str3 = str7;
                        }
                        String strLJIILJJIL = C1729700v0H.LJIILJJIL(C1754620veT.LJ(str3), "session.name", null, str3, key.getName());
                        if (!TextUtils.isEmpty(strLJIILJJIL)) {
                            key.setName(strLJIILJJIL);
                        }
                    } else if (i == 128) {
                        String str8 = key.getExtra().get("conversation_id");
                        if (!TextUtils.isEmpty(str8)) {
                            str3 = str8;
                        }
                        String strLJIILJJIL2 = C1729700v0H.LJIILJJIL(C1754620veT.LJ(str3), "session.name", null, str3, key.getName());
                        if (!TextUtils.isEmpty(strLJIILJJIL2)) {
                            key.setName(strLJIILJJIL2);
                        }
                    }
                }
            } else if (boolValueOf.booleanValue() && TextUtils.equals(C0FQE.LIZ(), str5)) {
                key.setName(C1740710vI2.LIZJ().getApplicationContext().getResources().getString(R.string.__res_0x7f114bac));
            } else if (str4 != null && ((str4.equals(ProfileManager.VERSION) || str4.equals("true")) && C0FQE.LIZ().equals(str5))) {
                key.setName(C1740710vI2.LIZJ().getApplicationContext().getResources().getString(R.string.__res_0x7f114197));
            } else if (zEquals) {
                String strLJIJ = C1729700v0H.LJIJ(j, str6, str3, key.getName());
                if (boolValueOf2.booleanValue()) {
                    strLJIJ = "\"" + strLJIJ + "\"";
                }
                key.setName(strLJIJ);
            } else {
                if (TextUtils.isEmpty(str3)) {
                    str2 = "session.name";
                } else {
                    str2 = "member.name";
                }
                String strLJIILJJIL3 = C1729700v0H.LJIILJJIL(j, str2, str6, str3, key.getName());
                if (boolValueOf2.booleanValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("\"");
                    sb.append(strLJIILJJIL3);
                    sb.append("\"");
                    strLJIILJJIL3 = StringBuilderCache.release(sb);
                }
                key.setName(strLJIILJJIL3);
            }
        }
        if (message != null && key.getExtra() != null && ProfileManager.VERSION.equals(key.getExtra().get("use_peer_user_name")) && message.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
            String strLJIIZILJ = C1729700v0H.LJIIZILJ("message.notice", C1754620veT.LJ(message.getConversationId()), null, null, null, 60);
            if (!TextUtils.isEmpty(strLJIIZILJ)) {
                key.setName(strLJIIZILJ);
            }
        }
    }

    public String wrapMsgHint(boolean z, boolean z2, String str, String str2) {
        return getSystemText(str2, false);
    }

    public String wrapMsgHint(boolean z, boolean z2, String str, String str2, boolean z3) {
        return getSystemText(str2, z3);
    }
}
