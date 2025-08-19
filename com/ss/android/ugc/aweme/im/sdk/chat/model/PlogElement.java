package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMPlogTypeBlackListSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.PlogMsgUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogInValidContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemType;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PlogElement implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;
    public transient int index;

    @SerializedName("is_stream")
    public Boolean isStream = Boolean.FALSE;

    @SerializedName("mob_extra")
    public final Map<String, String> mobExtra;
    public transient PlogItemBaseContent realContent;

    @SerializedName("type")
    public String type;

    public final String getContent() {
        return this.content;
    }

    public final int getIndex() {
        return this.index;
    }

    public final Map<String, String> getMobExtra() {
        return this.mobExtra;
    }

    public final String getType() {
        return this.type;
    }

    public final Boolean isStream() {
        return this.isStream;
    }

    public final void generalRealContent() {
        if (getRealContent() == null) {
            Lazy lazy = PlogMsgUtils.LIZ;
            this.realContent = PlogMsgUtils.LIZIZ(this.type, this.content);
        }
    }

    public final PlogItemBaseContent getRealContent() {
        if (this.realContent == null) {
            Lazy lazy = PlogMsgUtils.LIZ;
            this.realContent = PlogMsgUtils.LIZIZ(this.type, this.content);
        }
        return this.realContent;
    }

    public int hashCode() {
        int iHashCode;
        String str = this.type;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        PlogItemBaseContent realContent = getRealContent();
        if (realContent != null) {
            iHashCode2 = realContent.hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean needDotSpan() {
        String str = this.type;
        PlogItemType plogItemType = PlogItemType.INSTANCE;
        if (!Intrinsics.areEqual(str, plogItemType.getBLOCKQUOTE()) && !Intrinsics.areEqual(this.type, plogItemType.getTEXT())) {
            return false;
        }
        return true;
    }

    public final boolean isStreamElement() {
        String str = this.type;
        PlogItemType plogItemType = PlogItemType.INSTANCE;
        if (!Intrinsics.areEqual(str, plogItemType.getBLOCKQUOTE()) && !Intrinsics.areEqual(this.type, plogItemType.getTEXT()) && !Intrinsics.areEqual(this.type, plogItemType.getTHINK())) {
            return false;
        }
        return true;
    }

    public final boolean isValid() {
        Object[] objArr;
        String[] strArr = ABIMPlogTypeBlackListSetting.LIZ;
        String str = this.type;
        if (str == null || (((objArr = (Object[]) ABIMPlogTypeBlackListSetting.LIZIZ.getValue()) != null && ArraysKt___ArraysKt.contains((String[]) objArr, str)) || Intrinsics.areEqual(this.type, PlogItemType.INSTANCE.getINVALID()) || (getRealContent() instanceof PlogInValidContent))) {
            return false;
        }
        return true;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setRealContent(PlogItemBaseContent plogItemBaseContent) {
        this.realContent = plogItemBaseContent;
    }

    public final void setStream(Boolean bool) {
        this.isStream = bool;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlogElement)) {
            return false;
        }
        PlogElement plogElement = (PlogElement) obj;
        if (Intrinsics.areEqual(this.type, plogElement.type) && Intrinsics.areEqual(getRealContent(), plogElement.getRealContent())) {
            return true;
        }
        return false;
    }
}
