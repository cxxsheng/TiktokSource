package com.ss.android.ugc.aweme.innerpush.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("inner_push_action_text")
/* loaded from: classes17.dex */
public final class InnerPushActionTextExperiment {
    public static final InnerPushActionTextExperiment INSTANCE = new InnerPushActionTextExperiment();

    @Group(isDefault = true, value = "默认配置")
    public static final ActionConfig DEFAULT = new ActionConfig(Boolean.FALSE, null, null);
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(722));

    public static final class ActionConfig {

        @SerializedName("default_text")
        public String defaultText;

        @SerializedName("enable")
        public Boolean enable;

        @SerializedName("skip_rule")
        public List<ExemptConfig> skipRule;

        public final ActionConfig copy(Boolean bool, String str, List<ExemptConfig> list) {
            return new ActionConfig(bool, str, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActionConfig)) {
                return false;
            }
            ActionConfig actionConfig = (ActionConfig) obj;
            return Intrinsics.areEqual(this.enable, actionConfig.enable) && Intrinsics.areEqual(this.defaultText, actionConfig.defaultText) && Intrinsics.areEqual(this.skipRule, actionConfig.skipRule);
        }

        public int hashCode() {
            Boolean bool = this.enable;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            String str = this.defaultText;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            List<ExemptConfig> list = this.skipRule;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ActionConfig(enable=");
            sb.append(this.enable);
            sb.append(", defaultText=");
            sb.append(this.defaultText);
            sb.append(", skipRule=");
            sb.append(this.skipRule);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDefaultText() {
            return this.defaultText;
        }

        public final Boolean getEnable() {
            return this.enable;
        }

        public final List<ExemptConfig> getSkipRule() {
            return this.skipRule;
        }

        public ActionConfig() {
            this(Boolean.FALSE, null, null);
        }

        public final void setDefaultText(String str) {
            this.defaultText = str;
        }

        public final void setEnable(Boolean bool) {
            this.enable = bool;
        }

        public final void setSkipRule(List<ExemptConfig> list) {
            this.skipRule = list;
        }

        public ActionConfig(Boolean bool, String str, List<ExemptConfig> list) {
            this.enable = bool;
            this.defaultText = str;
            this.skipRule = list;
        }
    }

    public static final class ExemptConfig {

        @SerializedName("group")
        public String group;

        @SerializedName("template_id")
        public String templateId;

        @SerializedName("type")
        public String type;

        public final ExemptConfig copy(String str, String str2, String str3) {
            return new ExemptConfig(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ExemptConfig)) {
                return false;
            }
            ExemptConfig exemptConfig = (ExemptConfig) obj;
            return Intrinsics.areEqual(this.group, exemptConfig.group) && Intrinsics.areEqual(this.type, exemptConfig.type) && Intrinsics.areEqual(this.templateId, exemptConfig.templateId);
        }

        public int hashCode() {
            String str = this.group;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.type;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.templateId;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ExemptConfig(group=");
            sb.append(this.group);
            sb.append(", type=");
            sb.append(this.type);
            sb.append(", templateId=");
            sb.append(this.templateId);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getGroup() {
            return this.group;
        }

        public final String getTemplateId() {
            return this.templateId;
        }

        public final String getType() {
            return this.type;
        }

        public ExemptConfig() {
            this(null, null, null);
        }

        public final void setGroup(String str) {
            this.group = str;
        }

        public final void setTemplateId(String str) {
            this.templateId = str;
        }

        public final void setType(String str) {
            this.type = str;
        }

        public ExemptConfig(String str, String str2, String str3) {
            this.group = str;
            this.type = str2;
            this.templateId = str3;
        }
    }

    public final ActionConfig getValue() {
        return (ActionConfig) value$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getDefaultText(com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage r10) {
        /*
            r9 = this;
            r8 = 0
            if (r10 == 0) goto Lc5
            java.lang.Long r0 = r10.getTemplateId()
        L7:
            java.lang.String r7 = ""
            if (r0 == 0) goto Ld3
            com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo r0 = r10.getTemplateInfo()
            if (r0 == 0) goto Lc2
            java.lang.String r0 = r0.getGroupTag()
        L15:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Ld3
            com.ss.android.ugc.aweme.innerpush.ab.InnerPushActionTextExperiment$ActionConfig r0 = r9.getValue()
            java.lang.Boolean r1 = r0.getEnable()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Ld3
            com.ss.android.ugc.aweme.innerpush.ab.InnerPushActionTextExperiment$ActionConfig r0 = r9.getValue()
            java.lang.String r0 = r0.getDefaultText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Ld3
            com.ss.android.ugc.aweme.innerpush.ab.InnerPushActionTextExperiment$ActionConfig r0 = r9.getValue()
            java.util.List r0 = r0.getSkipRule()
            if (r0 == 0) goto Lc8
            java.util.Iterator r6 = r0.iterator()
        L47:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lc8
            java.lang.Object r4 = r6.next()
            com.ss.android.ugc.aweme.innerpush.ab.InnerPushActionTextExperiment$ExemptConfig r4 = (com.ss.android.ugc.aweme.innerpush.ab.InnerPushActionTextExperiment.ExemptConfig) r4
            java.lang.String r0 = r4.getGroup()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r5 = 1
            if (r0 != 0) goto Lc0
            java.lang.String r1 = r4.getGroup()
            com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo r0 = r10.getTemplateInfo()
            if (r0 == 0) goto Lbe
            java.lang.String r0 = r0.getGroupTag()
        L6c:
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto Lc0
            r3 = 0
        L73:
            java.lang.String r0 = r4.getType()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lbc
            java.lang.String r1 = r4.getType()
            com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo r0 = r10.getTemplateInfo()
            if (r0 == 0) goto Lba
            java.lang.String r0 = r0.getTypeTag()
        L8b:
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto Lbc
            r2 = 0
        L92:
            java.lang.String r0 = r4.getTemplateId()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lb1
            java.lang.String r1 = r4.getTemplateId()
            java.lang.Long r0 = r10.getTemplateId()
            if (r0 == 0) goto Lb8
            java.lang.String r0 = r0.toString()
        Laa:
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto Lb1
            r5 = 0
        Lb1:
            if (r3 == 0) goto L47
            if (r2 == 0) goto L47
            if (r5 == 0) goto L47
            return r7
        Lb8:
            r0 = r8
            goto Laa
        Lba:
            r0 = r8
            goto L8b
        Lbc:
            r2 = 1
            goto L92
        Lbe:
            r0 = r8
            goto L6c
        Lc0:
            r3 = 1
            goto L73
        Lc2:
            r0 = r8
            goto L15
        Lc5:
            r0 = r8
            goto L7
        Lc8:
            com.ss.android.ugc.aweme.innerpush.ab.InnerPushActionTextExperiment$ActionConfig r0 = r9.getValue()
            java.lang.String r0 = r0.getDefaultText()
            if (r0 == 0) goto Ld3
            return r0
        Ld3:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.innerpush.ab.InnerPushActionTextExperiment.getDefaultText(com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage):java.lang.String");
    }
}
