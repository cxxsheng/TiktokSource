package com.tt.miniapp.guide.entity;

import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GuideCondition {

    @SerializedName("extra_data")
    public String extraData;

    @SerializedName("image_url")
    public String imageUrl;

    @SerializedName("jump_schema")
    public String jumpSchema;

    @SerializedName("left_button")
    public String leftButton;

    @SerializedName("name")
    public String name;

    @SerializedName("priority")
    public int priority;

    @SerializedName("right_button")
    public String rightButton;

    @SerializedName("satisfied_trigger_check")
    public TriggerConditionStruct satisfiedTriggerCheck;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("trigger_check")
    public List<TriggerConditionStruct> triggerChecks;

    public final class TriggerData implements Serializable {

        @SerializedName("allow_page")
        public List<AllowPageInfo> allowPage = CollectionsKt__CollectionsKt.emptyList();

        @SerializedName("need_phone")
        public boolean needPhoneAuthority;

        public final class AllowPageInfo implements Serializable {

            @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
            public String path = "";

            @SerializedName("path_type")
            public String type = "";

            public final String getPath() {
                return this.path;
            }

            public final String getType() {
                return this.type;
            }

            public final void setPath(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.path = str;
            }

            public final void setType(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.type = str;
            }

            public AllowPageInfo() {
            }
        }

        public final List<AllowPageInfo> getAllowPage() {
            return this.allowPage;
        }

        public final boolean getNeedPhoneAuthority() {
            return this.needPhoneAuthority;
        }

        public final void setNeedPhoneAuthority(boolean z) {
            this.needPhoneAuthority = z;
        }

        public final void setAllowPage(List<AllowPageInfo> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.allowPage = list;
        }

        public TriggerData() {
        }
    }

    public final class Extra {

        @SerializedName("use_lynx")
        public boolean useLynx;

        @SerializedName("lynx_schema")
        public String lynxSchema = "";

        @SerializedName("guidance_type")
        public String guidanceType = "";

        @SerializedName("left_button_bury")
        public String leftButtonBury = "";

        @SerializedName("right_button_bury")
        public String rightButtonBury = "";

        public final String getGuidanceType() {
            return this.guidanceType;
        }

        public final String getLeftButtonBury() {
            return this.leftButtonBury;
        }

        public final String getLynxSchema() {
            return this.lynxSchema;
        }

        public final String getRightButtonBury() {
            return this.rightButtonBury;
        }

        public final boolean getUseLynx() {
            return this.useLynx;
        }

        public final void setUseLynx(boolean z) {
            this.useLynx = z;
        }

        public final void setGuidanceType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.guidanceType = str;
        }

        public final void setLeftButtonBury(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.leftButtonBury = str;
        }

        public final void setLynxSchema(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.lynxSchema = str;
        }

        public final void setRightButtonBury(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.rightButtonBury = str;
        }

        public Extra() {
        }
    }

    public final class TriggerConditionStruct {

        @SerializedName("trigger_data")
        public int triggerData;

        @SerializedName("trigger_path")
        public TriggerData triggerPath;

        @SerializedName("trigger_priority")
        public int triggerPriority;

        @SerializedName("trigger_status")
        public int triggerStatus;

        @SerializedName("trigger_type")
        public int triggerType;

        @SerializedName("trigger_name")
        public String triggerName = "";

        @SerializedName("trigger_for")
        public List<String> triggerFor = CollectionsKt__CollectionsKt.emptyList();

        public final int getTriggerData() {
            return this.triggerData;
        }

        public final List<String> getTriggerFor() {
            return this.triggerFor;
        }

        public final String getTriggerName() {
            return this.triggerName;
        }

        public final TriggerData getTriggerPath() {
            return this.triggerPath;
        }

        public final int getTriggerPriority() {
            return this.triggerPriority;
        }

        public final int getTriggerStatus() {
            return this.triggerStatus;
        }

        public final int getTriggerType() {
            return this.triggerType;
        }

        public final void setTriggerData(int i) {
            this.triggerData = i;
        }

        public final void setTriggerPriority(int i) {
            this.triggerPriority = i;
        }

        public final void setTriggerStatus(int i) {
            this.triggerStatus = i;
        }

        public final void setTriggerType(int i) {
            this.triggerType = i;
        }

        public final void setTriggerFor(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.triggerFor = list;
        }

        public final void setTriggerName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.triggerName = str;
        }

        public final void setTriggerPath(TriggerData triggerData) {
            Intrinsics.checkNotNullParameter(triggerData, "<set-?>");
            this.triggerPath = triggerData;
        }

        public TriggerConditionStruct() {
            this.triggerPath = GuideCondition.this.new TriggerData();
        }
    }

    public final String getExtraData() {
        return this.extraData;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getJumpSchema() {
        return this.jumpSchema;
    }

    public final String getLeftButton() {
        return this.leftButton;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getRightButton() {
        return this.rightButton;
    }

    public final TriggerConditionStruct getSatisfiedTriggerCheck() {
        return this.satisfiedTriggerCheck;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<TriggerConditionStruct> getTriggerChecks() {
        return this.triggerChecks;
    }

    public final void setExtraData(String str) {
        this.extraData = str;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setJumpSchema(String str) {
        this.jumpSchema = str;
    }

    public final void setLeftButton(String str) {
        this.leftButton = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setRightButton(String str) {
        this.rightButton = str;
    }

    public final void setSatisfiedTriggerCheck(TriggerConditionStruct triggerConditionStruct) {
        this.satisfiedTriggerCheck = triggerConditionStruct;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTriggerChecks(List<TriggerConditionStruct> list) {
        this.triggerChecks = list;
    }
}
