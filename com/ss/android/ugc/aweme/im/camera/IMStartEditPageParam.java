package com.ss.android.ugc.aweme.im.camera;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMStartEditPageParam implements Serializable {
    public final ImShootBaseData baseData;
    public String contentSource;
    public String contentType;
    public String customBtnText;
    public List<InputMediaInfo> editMediaList;
    public int enterMode;
    public boolean forceUseIncreaseMode;
    public boolean optEncode;
    public int requestCode;

    public final IMStartEditPageParam copy(ImShootBaseData baseData, int i, boolean z, String str, String str2, int i2, List<InputMediaInfo> list, String str3, boolean z2) {
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        return new IMStartEditPageParam(baseData, i, z, str, str2, i2, list, str3, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMStartEditPageParam)) {
            return false;
        }
        IMStartEditPageParam iMStartEditPageParam = (IMStartEditPageParam) obj;
        return Intrinsics.areEqual(this.baseData, iMStartEditPageParam.baseData) && this.enterMode == iMStartEditPageParam.enterMode && this.forceUseIncreaseMode == iMStartEditPageParam.forceUseIncreaseMode && Intrinsics.areEqual(this.contentSource, iMStartEditPageParam.contentSource) && Intrinsics.areEqual(this.contentType, iMStartEditPageParam.contentType) && this.requestCode == iMStartEditPageParam.requestCode && Intrinsics.areEqual(this.editMediaList, iMStartEditPageParam.editMediaList) && Intrinsics.areEqual(this.customBtnText, iMStartEditPageParam.customBtnText) && this.optEncode == iMStartEditPageParam.optEncode;
    }

    public int hashCode() {
        int iHashCode = ((((this.baseData.hashCode() * 31) + this.enterMode) * 31) + (this.forceUseIncreaseMode ? 1231 : 1237)) * 31;
        String str = this.contentSource;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.contentType;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.requestCode) * 31;
        List<InputMediaInfo> list = this.editMediaList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.customBtnText;
        return ((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.optEncode ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMStartEditPageParam(baseData=");
        sb.append(this.baseData);
        sb.append(", enterMode=");
        sb.append(this.enterMode);
        sb.append(", forceUseIncreaseMode=");
        sb.append(this.forceUseIncreaseMode);
        sb.append(", contentSource=");
        sb.append(this.contentSource);
        sb.append(", contentType=");
        sb.append(this.contentType);
        sb.append(", requestCode=");
        sb.append(this.requestCode);
        sb.append(", editMediaList=");
        sb.append(this.editMediaList);
        sb.append(", customBtnText=");
        sb.append(this.customBtnText);
        sb.append(", optEncode=");
        sb.append(this.optEncode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ImShootBaseData getBaseData() {
        return this.baseData;
    }

    public final String getContentSource() {
        return this.contentSource;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getCustomBtnText() {
        return this.customBtnText;
    }

    public final List<InputMediaInfo> getEditMediaList() {
        return this.editMediaList;
    }

    public final int getEnterMode() {
        return this.enterMode;
    }

    public final boolean getForceUseIncreaseMode() {
        return this.forceUseIncreaseMode;
    }

    public final boolean getOptEncode() {
        return this.optEncode;
    }

    public final int getRequestCode() {
        return this.requestCode;
    }

    public IMStartEditPageParam() {
        this(new ImShootBaseData(), 0, false, null, null, -1, null, null, false);
    }

    public final void setContentSource(String str) {
        this.contentSource = str;
    }

    public final void setContentType(String str) {
        this.contentType = str;
    }

    public final void setCustomBtnText(String str) {
        this.customBtnText = str;
    }

    public final void setEditMediaList(List<InputMediaInfo> list) {
        this.editMediaList = list;
    }

    public final void setEnterMode(int i) {
        this.enterMode = i;
    }

    public final void setForceUseIncreaseMode(boolean z) {
        this.forceUseIncreaseMode = z;
    }

    public final void setOptEncode(boolean z) {
        this.optEncode = z;
    }

    public final void setRequestCode(int i) {
        this.requestCode = i;
    }

    public IMStartEditPageParam(ImShootBaseData baseData, int i, boolean z, String str, String str2, int i2, List<InputMediaInfo> list, String str3, boolean z2) {
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        this.baseData = baseData;
        this.enterMode = i;
        this.forceUseIncreaseMode = z;
        this.contentSource = str;
        this.contentType = str2;
        this.requestCode = i2;
        this.editMediaList = list;
        this.customBtnText = str3;
        this.optEncode = z2;
    }
}
