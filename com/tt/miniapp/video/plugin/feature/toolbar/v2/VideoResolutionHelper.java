package com.tt.miniapp.video.plugin.feature.toolbar.v2;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoRef;
import com.tt.miniapp.component.nativeview.api.DefinitionDetailEntity;
import java.util.Locale;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class VideoResolutionHelper {
    public static final EncryptedResolutionPair[] ENCRYPTED_RESOLUTION_ARRAY;
    public static final ResolutionConfig[] RESOLUTION_INFO_ARRAY;

    /* loaded from: classes30.dex */
    public static class ResolutionInfo {
        public long bitrate;
        public long fileSize;
        public Resolution resolution;
        public String url;

        public int hashCode() {
            return Objects.hash(this.resolution, this.url, Long.valueOf(this.bitrate), Long.valueOf(this.fileSize));
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ResolutionInfo{resolution=");
            sb.append(this.resolution);
            sb.append(", url='");
            sb.append(this.url);
            sb.append('\'');
            sb.append(", bitrate=");
            sb.append(this.bitrate);
            sb.append(", fileSize=");
            sb.append(this.fileSize);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public JSONObject toJSONObject() throws JSONException {
            JSONObject jSONObject;
            try {
                jSONObject = new JSONObject();
            } catch (Exception e) {
                e = e;
                jSONObject = null;
            }
            try {
                Resolution resolution = this.resolution;
                if (resolution != null) {
                    jSONObject.put("resolution", resolution.toString(VideoRef.TYPE_VIDEO).toUpperCase(Locale.ROOT));
                }
                String str = this.url;
                if (str != null) {
                    jSONObject.put("url", str);
                }
                long j = this.bitrate;
                if (j != 0) {
                    jSONObject.put("bitrate", j);
                }
                long j2 = this.fileSize;
                if (j2 != 0) {
                    jSONObject.put("fileSize", j2);
                    return jSONObject;
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.to.v2.VideoResolutionHelper$ResolutionInfo", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("VideoResolutionHelper", e.getMessage());
                return jSONObject;
            }
            return jSONObject;
        }

        public ResolutionInfo(Resolution resolution) {
            this.resolution = resolution;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ResolutionInfo resolutionInfo = (ResolutionInfo) obj;
            if (this.bitrate == resolutionInfo.bitrate && this.fileSize == resolutionInfo.fileSize && this.resolution == resolutionInfo.resolution && Objects.equals(this.url, resolutionInfo.url)) {
                return true;
            }
            return false;
        }

        public ResolutionInfo(Resolution resolution, String str, long j, long j2) {
            this.resolution = resolution;
            this.url = str;
            this.bitrate = j;
            this.fileSize = j2;
        }
    }

    static {
        Resolution resolution = Resolution.High;
        Resolution resolution2 = Resolution.Standard;
        RESOLUTION_INFO_ARRAY = new ResolutionConfig[]{new ResolutionConfig(Resolution.FourK, R.string.__res_0x7f115b49, R.string.__res_0x7f115b4a), new ResolutionConfig(Resolution.TwoK, R.string.__res_0x7f115b43, R.string.__res_0x7f115b44), new ResolutionConfig(Resolution.ExtremelyHigh, R.string.__res_0x7f115b41, R.string.__res_0x7f115b42), new ResolutionConfig(Resolution.SuperHigh, R.string.__res_0x7f115b4b, R.string.__res_0x7f115b4c), new ResolutionConfig(resolution, R.string.__res_0x7f115b47, R.string.__res_0x7f115b48), new ResolutionConfig(resolution2, R.string.__res_0x7f115b45, R.string.__res_0x7f115b46)};
        ENCRYPTED_RESOLUTION_ARRAY = new EncryptedResolutionPair[]{new EncryptedResolutionPair(resolution2, Resolution.L_Standard), new EncryptedResolutionPair(resolution, Resolution.H_High)};
    }

    public static int getResolutionIndex(Resolution resolution) {
        if (resolution == null) {
            return -1;
        }
        int i = 0;
        while (true) {
            ResolutionConfig[] resolutionConfigArr = RESOLUTION_INFO_ARRAY;
            if (i >= resolutionConfigArr.length) {
                return -1;
            }
            if (resolution.equals(resolutionConfigArr[i].index)) {
                return i;
            }
            i++;
        }
    }

    public static ResolutionInfo[] resolutionArray2resolutionInfoArray(Resolution[] resolutionArr) {
        if (resolutionArr != null && resolutionArr.length != 0) {
            ResolutionInfo[] resolutionInfoArr = new ResolutionInfo[resolutionArr.length];
            for (int i = 0; i < resolutionArr.length; i++) {
                resolutionInfoArr[i] = new ResolutionInfo(resolutionArr[i], null, 0L, 0L);
            }
            sortResolutionInfoArray(resolutionInfoArr);
            return resolutionInfoArr;
        }
        return null;
    }

    public static ResolutionInfo[] sortAndFilter(ResolutionInfo[] resolutionInfoArr) {
        if (resolutionInfoArr != null && resolutionInfoArr.length != 0) {
            int length = RESOLUTION_INFO_ARRAY.length;
            ResolutionInfo[] resolutionInfoArr2 = new ResolutionInfo[length];
            int i = 0;
            for (int i2 = 0; i2 < resolutionInfoArr.length; i2++) {
                int resolutionIndex = getResolutionIndex(resolutionInfoArr[i2].resolution);
                if (resolutionIndex >= 0) {
                    resolutionInfoArr2[resolutionIndex] = resolutionInfoArr[i2];
                    i++;
                }
            }
            resolutionInfoArr = new ResolutionInfo[i];
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                ResolutionInfo resolutionInfo = resolutionInfoArr2[i4];
                if (resolutionInfo != null) {
                    resolutionInfoArr[i3] = resolutionInfo;
                    i3++;
                }
            }
        }
        return resolutionInfoArr;
    }

    public static void sortResolutionInfoArray(ResolutionInfo[] resolutionInfoArr) {
        if (resolutionInfoArr != null && resolutionInfoArr.length != 0) {
            int i = 0;
            while (i < resolutionInfoArr.length) {
                int i2 = i + 1;
                for (int i3 = i2; i3 < resolutionInfoArr.length; i3++) {
                    if (getResolutionIndex(resolutionInfoArr[i].resolution) < getResolutionIndex(resolutionInfoArr[i3].resolution)) {
                        ResolutionInfo resolutionInfo = resolutionInfoArr[i];
                        resolutionInfoArr[i] = resolutionInfoArr[i3];
                        resolutionInfoArr[i3] = resolutionInfo;
                    }
                }
                i = i2;
            }
        }
    }

    public static Resolution string2Resolution(String str) {
        String upperCase;
        if (str == null) {
            return null;
        }
        for (ResolutionConfig resolutionConfig : RESOLUTION_INFO_ARRAY) {
            if (resolutionConfig.index.toString(VideoRef.TYPE_VIDEO) != null) {
                upperCase = resolutionConfig.index.toString(VideoRef.TYPE_VIDEO).toUpperCase();
            } else {
                upperCase = "";
            }
            if (upperCase.startsWith(str)) {
                return resolutionConfig.index;
            }
        }
        return null;
    }

    public static ResolutionInfo[] entityArray2ResolutionInfoArray(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            ResolutionInfo[] resolutionInfoArr = new ResolutionInfo[jSONArray.length()];
            int i = 0;
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                DefinitionDetailEntity definitionDetailEntity = new DefinitionDetailEntity();
                definitionDetailEntity.name = jSONObjectOptJSONObject.optString("name");
                definitionDetailEntity.url = jSONObjectOptJSONObject.optString("url");
                Resolution resolutionString2Resolution = string2Resolution(definitionDetailEntity.name);
                if (resolutionString2Resolution != null && !TextUtils.isEmpty(definitionDetailEntity.url)) {
                    resolutionInfoArr[i] = new ResolutionInfo(resolutionString2Resolution, definitionDetailEntity.url, jSONObjectOptJSONObject.optLong("bitrate"), jSONObjectOptJSONObject.optLong("fileSize"));
                    i++;
                }
            }
            ResolutionInfo[] resolutionInfoArr2 = new ResolutionInfo[i];
            System.arraycopy(resolutionInfoArr, 0, resolutionInfoArr2, 0, i);
            sortResolutionInfoArray(resolutionInfoArr2);
            return resolutionInfoArr2;
        }
        return null;
    }

    public static class EncryptedResolutionPair {
        public Resolution backup;
        public Resolution main;

        public EncryptedResolutionPair(Resolution resolution, Resolution resolution2) {
            this.main = resolution;
            this.backup = resolution2;
        }
    }

    public static Resolution fixResolution(Resolution resolution, ResolutionInfo[] resolutionInfoArr) {
        if (resolution != null && resolutionInfoArr != null && resolutionInfoArr.length != 0) {
            for (EncryptedResolutionPair encryptedResolutionPair : ENCRYPTED_RESOLUTION_ARRAY) {
                if (resolution.equals(encryptedResolutionPair.backup)) {
                    resolution = encryptedResolutionPair.main;
                }
            }
            for (ResolutionInfo resolutionInfo : resolutionInfoArr) {
                if (resolution.equals(resolutionInfo.resolution)) {
                    return resolution;
                }
            }
        }
        return resolution;
    }

    public static String getItemText(Context context, Resolution resolution) {
        if (context == null || resolution == null) {
            return null;
        }
        for (EncryptedResolutionPair encryptedResolutionPair : ENCRYPTED_RESOLUTION_ARRAY) {
            if (resolution.equals(encryptedResolutionPair.backup)) {
                resolution = encryptedResolutionPair.main;
            }
        }
        for (ResolutionConfig resolutionConfig : RESOLUTION_INFO_ARRAY) {
            if (resolution.equals(resolutionConfig.index)) {
                return context.getString(resolutionConfig.itemTextRes);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLabelText: unknown resolution ");
        sb.append(resolution);
        BdpLogger.w("VideoResolutionHelper", StringBuilderCache.release(sb));
        return null;
    }

    public static String getLabelText(Context context, Resolution resolution) {
        if (context == null) {
            return "清晰度";
        }
        if (resolution == null) {
            return context.getString(R.string.__res_0x7f115b40);
        }
        for (EncryptedResolutionPair encryptedResolutionPair : ENCRYPTED_RESOLUTION_ARRAY) {
            if (resolution.equals(encryptedResolutionPair.backup)) {
                resolution = encryptedResolutionPair.main;
            }
        }
        for (ResolutionConfig resolutionConfig : RESOLUTION_INFO_ARRAY) {
            if (resolution.equals(resolutionConfig.index)) {
                return context.getString(resolutionConfig.labelTextRes);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLabelText: unknown resolution ");
        sb.append(resolution);
        BdpLogger.w("VideoResolutionHelper", StringBuilderCache.release(sb));
        return null;
    }

    public static class ResolutionConfig {
        public Resolution index;
        public int itemTextRes;
        public int labelTextRes;

        public ResolutionConfig(Resolution resolution, int i, int i2) {
            this.index = resolution;
            this.labelTextRes = i;
            this.itemTextRes = i2;
        }
    }
}
