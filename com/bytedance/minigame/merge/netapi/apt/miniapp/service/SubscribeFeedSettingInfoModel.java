package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SubscribeFeedSettingInfoModel {
    public static final Companion Companion = new Companion();
    public final boolean isSubscribe;
    public final String subSwitchDesc;
    public final String subSwitchTitle;
    public final SubscribeFeedTemplateModel subscribeTemplate;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isSubscribe), this.subSwitchTitle, this.subSwitchDesc, this.subscribeTemplate};
    }

    public final SubscribeFeedSettingInfoModel copy(boolean z, String subSwitchTitle, String subSwitchDesc, SubscribeFeedTemplateModel subscribeTemplate) {
        Intrinsics.checkNotNullParameter(subSwitchTitle, "subSwitchTitle");
        Intrinsics.checkNotNullParameter(subSwitchDesc, "subSwitchDesc");
        Intrinsics.checkNotNullParameter(subscribeTemplate, "subscribeTemplate");
        return new SubscribeFeedSettingInfoModel(z, subSwitchTitle, subSwitchDesc, subscribeTemplate);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SubscribeFeedSettingInfoModel) {
            return CheckNpe.checkEqual(((SubscribeFeedSettingInfoModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SubscribeFeedSettingInfoModel:%s,%s,%s,%s", getObjects());
    }

    public final String getSubSwitchDesc() {
        return this.subSwitchDesc;
    }

    public final String getSubSwitchTitle() {
        return this.subSwitchTitle;
    }

    public final SubscribeFeedTemplateModel getSubscribeTemplate() {
        return this.subscribeTemplate;
    }

    public final boolean isSubscribe() {
        return this.isSubscribe;
    }

    public static final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedSettingInfoModel parse(org.json.JSONObject r8) {
            /*
                r7 = this;
                r6 = 0
                if (r8 == 0) goto L3b
                java.lang.String r0 = "sub_switch_info"
                org.json.JSONObject r1 = r8.optJSONObject(r0)
                if (r1 == 0) goto L3c
                java.lang.String r0 = "is_subscribe"
                boolean r5 = r1.optBoolean(r0)
                java.lang.String r0 = "sub_switch_title"
                java.lang.String r4 = r1.optString(r0)
            L17:
                java.lang.String r3 = ""
                if (r4 != 0) goto L1c
                r4 = r3
            L1c:
                if (r1 == 0) goto L27
                java.lang.String r0 = "sub_switch_desc"
                java.lang.String r0 = r1.optString(r0)
                if (r0 == 0) goto L27
                r3 = r0
            L27:
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedSettingInfoModel r2 = new com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedSettingInfoModel
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedTemplateModel$Companion r1 = com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedTemplateModel.Companion
                if (r8 == 0) goto L33
                java.lang.String r0 = "sub_popup_info"
                org.json.JSONObject r6 = r8.optJSONObject(r0)
            L33:
                com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedTemplateModel r0 = r1.parseTemplate(r6)
                r2.<init>(r5, r4, r3, r0)
                return r2
            L3b:
                r1 = r6
            L3c:
                r5 = 0
                r4 = r6
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedSettingInfoModel.Companion.parse(org.json.JSONObject):com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedSettingInfoModel");
        }
    }

    public SubscribeFeedSettingInfoModel(boolean z, String subSwitchTitle, String subSwitchDesc, SubscribeFeedTemplateModel subscribeTemplate) {
        Intrinsics.checkNotNullParameter(subSwitchTitle, "subSwitchTitle");
        Intrinsics.checkNotNullParameter(subSwitchDesc, "subSwitchDesc");
        Intrinsics.checkNotNullParameter(subscribeTemplate, "subscribeTemplate");
        this.isSubscribe = z;
        this.subSwitchTitle = subSwitchTitle;
        this.subSwitchDesc = subSwitchDesc;
        this.subscribeTemplate = subscribeTemplate;
    }
}
