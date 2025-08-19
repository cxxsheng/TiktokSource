package com.ss.android.ugc.aweme.im;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class IMRecognizeSenseEntryData implements Serializable {
    public final String enterFrom;
    public final Map<String, String> feParams;
    public final FacialGuessShootInfo senseConfig;

    public final IMRecognizeSenseEntryData copy(String str, Map<String, String> map, FacialGuessShootInfo facialGuessShootInfo) {
        return new IMRecognizeSenseEntryData(str, map, facialGuessShootInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMRecognizeSenseEntryData)) {
            return false;
        }
        IMRecognizeSenseEntryData iMRecognizeSenseEntryData = (IMRecognizeSenseEntryData) obj;
        return Intrinsics.areEqual(this.enterFrom, iMRecognizeSenseEntryData.enterFrom) && Intrinsics.areEqual(this.feParams, iMRecognizeSenseEntryData.feParams) && Intrinsics.areEqual(this.senseConfig, iMRecognizeSenseEntryData.senseConfig);
    }

    public int hashCode() {
        String str = this.enterFrom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.feParams;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        FacialGuessShootInfo facialGuessShootInfo = this.senseConfig;
        return iHashCode2 + (facialGuessShootInfo != null ? facialGuessShootInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMRecognizeSenseEntryData(enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", feParams=");
        sb.append(this.feParams);
        sb.append(", senseConfig=");
        sb.append(this.senseConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Map<String, String> getFeParams() {
        return this.feParams;
    }

    public final FacialGuessShootInfo getSenseConfig() {
        return this.senseConfig;
    }

    public IMRecognizeSenseEntryData() {
        this("", null, new FacialGuessShootInfo("请拍摄一张清晰人脸", "请确保光线充足", "确保正对手机，脸部无遮挡，光照充足", "未识别到清晰人脸", "请确保图片仅包含单人且正脸清晰可见", "人脸审核不通过", "重新选择", "确认并生成测试题", "请确保所使用的图片具有合法授权", "未识别到清晰人脸\n请确保单人且正脸清晰可见", "人脸审核不通过\n请重新拍摄或上传", "重新拍摄", "重试", "92915515", "92915514", Float.valueOf(10.0f), Float.valueOf(20.0f), Float.valueOf(20.0f), Float.valueOf(0.7f), "点击这里调整美颜参数", "测试题不存在或被删除", "我知道了"));
    }

    public IMRecognizeSenseEntryData(String str, Map<String, String> map, FacialGuessShootInfo facialGuessShootInfo) {
        this.enterFrom = str;
        this.feParams = map;
        this.senseConfig = facialGuessShootInfo;
    }
}
