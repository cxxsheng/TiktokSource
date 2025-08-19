package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SubscribeFeedTemplateModel {
    public static final Companion Companion = new Companion();
    public final String popupContent;
    public final String popupPicDesc;
    public final String popupPicUrl;

    private Object[] getObjects() {
        return new Object[]{this.popupContent, this.popupPicUrl, this.popupPicDesc};
    }

    public final SubscribeFeedTemplateModel copy(String popupContent, String popupPicUrl, String popupPicDesc) {
        Intrinsics.checkNotNullParameter(popupContent, "popupContent");
        Intrinsics.checkNotNullParameter(popupPicUrl, "popupPicUrl");
        Intrinsics.checkNotNullParameter(popupPicDesc, "popupPicDesc");
        return new SubscribeFeedTemplateModel(popupContent, popupPicUrl, popupPicDesc);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SubscribeFeedTemplateModel) {
            return CheckNpe.checkEqual(((SubscribeFeedTemplateModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SubscribeFeedTemplateModel:%s,%s,%s", getObjects());
    }

    public final String getPopupContent() {
        return this.popupContent;
    }

    public final String getPopupPicDesc() {
        return this.popupPicDesc;
    }

    public final String getPopupPicUrl() {
        return this.popupPicUrl;
    }

    public static final class Companion {
        public final SubscribeFeedTemplateModel parseTemplate(JSONObject jSONObject) {
            String strOptString;
            String strOptString2;
            String strOptString3 = null;
            if (jSONObject != null) {
                strOptString3 = jSONObject.optString("popup_content");
            }
            String str = "";
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            if (jSONObject == null || (strOptString = jSONObject.optString("popup_pic_url")) == null) {
                strOptString = "";
            }
            if (jSONObject != null && (strOptString2 = jSONObject.optString("popup_pic_desc")) != null) {
                str = strOptString2;
            }
            return new SubscribeFeedTemplateModel(strOptString3, strOptString, str);
        }
    }

    public SubscribeFeedTemplateModel(String popupContent, String popupPicUrl, String popupPicDesc) {
        Intrinsics.checkNotNullParameter(popupContent, "popupContent");
        Intrinsics.checkNotNullParameter(popupPicUrl, "popupPicUrl");
        Intrinsics.checkNotNullParameter(popupPicDesc, "popupPicDesc");
        this.popupContent = popupContent;
        this.popupPicUrl = popupPicUrl;
        this.popupPicDesc = popupPicDesc;
    }
}
