package com.tt.miniapp.util;

import X.C473900IbR;
import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.MultiOptional;
import com.bytedance.bdp.appbase.chain.MultiResult;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.netapi.apt.commonBasic.service.AbsImageXRequester;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS50S0310000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BlankViewUtil {
    public static String mLastErrorLog;
    public static final BlankViewUtil INSTANCE = new BlankViewUtil();
    public static final AbsImageXRequester imageXRequester = new AbsImageXRequester();
    public static final Lazy useOldModel$delegate = LazyKt__LazyJVMKt.lazy((BlankViewUtil$useOldModel$2) new Function0<Boolean>() { // from class: com.tt.miniapp.util.BlankViewUtil$useOldModel$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("partial_blank_detect_host_ab_config");
            boolean zOptBoolean = true;
            if (settingJson != null) {
                zOptBoolean = settingJson.optBoolean("partial_blank_detect_open", true);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Bitmap.Config DEF_QUALITY = Bitmap.Config.ARGB_8888;

    public static final class DetectResult {
        public ArrayList<String> bboxs;
        public Bitmap bitmap;
        public ArrayList<String> classLabels;
        public long detectDuration;
        public String errMsg;
        public String imageUri;
        public boolean isCloseApp;
        public boolean isFullBlank;
        public boolean isFullBlankSuccess;
        public boolean isPartialBlank;
        public boolean isPartialBlankSuccess;
        public String model;
        public long partialBlankDetectDuration;
        public ArrayList<Float> scores;
        public long screenshotDuration;
        public int snapshotFunType;
        public long totalDuration;
        public Throwable tr;
        public long uploadDuration;

        public final DetectResult copy(boolean z, boolean z2, boolean z3, boolean z4, String model, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<Float> arrayList3, String str, Throwable th, String errMsg, long j, long j2, long j3, long j4, long j5, boolean z5, int i, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            return new DetectResult(z, z2, z3, z4, model, arrayList, arrayList2, arrayList3, str, th, errMsg, j, j2, j3, j4, j5, z5, i, bitmap);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DetectResult)) {
                return false;
            }
            DetectResult detectResult = (DetectResult) obj;
            return this.isFullBlankSuccess == detectResult.isFullBlankSuccess && this.isPartialBlankSuccess == detectResult.isPartialBlankSuccess && this.isFullBlank == detectResult.isFullBlank && this.isPartialBlank == detectResult.isPartialBlank && Intrinsics.areEqual(this.model, detectResult.model) && Intrinsics.areEqual(this.bboxs, detectResult.bboxs) && Intrinsics.areEqual(this.classLabels, detectResult.classLabels) && Intrinsics.areEqual(this.scores, detectResult.scores) && Intrinsics.areEqual(this.imageUri, detectResult.imageUri) && Intrinsics.areEqual(this.tr, detectResult.tr) && Intrinsics.areEqual(this.errMsg, detectResult.errMsg) && this.detectDuration == detectResult.detectDuration && this.partialBlankDetectDuration == detectResult.partialBlankDetectDuration && this.screenshotDuration == detectResult.screenshotDuration && this.uploadDuration == detectResult.uploadDuration && this.totalDuration == detectResult.totalDuration && this.isCloseApp == detectResult.isCloseApp && this.snapshotFunType == detectResult.snapshotFunType && Intrinsics.areEqual(this.bitmap, detectResult.bitmap);
        }

        public int hashCode() {
            int iHashCode = (((((((((this.isFullBlankSuccess ? 1231 : 1237) * 31) + (this.isPartialBlankSuccess ? 1231 : 1237)) * 31) + (this.isFullBlank ? 1231 : 1237)) * 31) + (this.isPartialBlank ? 1231 : 1237)) * 31) + this.model.hashCode()) * 31;
            ArrayList<String> arrayList = this.bboxs;
            int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
            ArrayList<String> arrayList2 = this.classLabels;
            int iHashCode3 = (iHashCode2 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
            ArrayList<Float> arrayList3 = this.scores;
            int iHashCode4 = (iHashCode3 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
            String str = this.imageUri;
            int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            Throwable th = this.tr;
            int iHashCode6 = (((iHashCode5 + (th == null ? 0 : th.hashCode())) * 31) + this.errMsg.hashCode()) * 31;
            long j = this.detectDuration;
            int i = (iHashCode6 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.partialBlankDetectDuration;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.screenshotDuration;
            int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.uploadDuration;
            int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.totalDuration;
            int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + (this.isCloseApp ? 1231 : 1237)) * 31) + this.snapshotFunType) * 31;
            Bitmap bitmap = this.bitmap;
            return i5 + (bitmap != null ? bitmap.hashCode() : 0);
        }

        public String toString() {
            return "DetectResult(isFullBlankSuccess=" + this.isFullBlankSuccess + ", isPartialBlankSuccess=" + this.isPartialBlankSuccess + ", isFullBlank=" + this.isFullBlank + ", isPartialBlank=" + this.isPartialBlank + ", model=" + this.model + ", bboxs=" + this.bboxs + ", classLabels=" + this.classLabels + ", scores=" + this.scores + ", imageUri=" + this.imageUri + ", tr=" + this.tr + ", errMsg=" + this.errMsg + ", detectDuration=" + this.detectDuration + ", partialBlankDetectDuration=" + this.partialBlankDetectDuration + ", screenshotDuration=" + this.screenshotDuration + ", uploadDuration=" + this.uploadDuration + ", totalDuration=" + this.totalDuration + ", isCloseApp=" + this.isCloseApp + ", snapshotFunType=" + this.snapshotFunType + ", bitmap=" + this.bitmap + ')';
        }

        public final ArrayList<String> getBboxs() {
            return this.bboxs;
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final ArrayList<String> getClassLabels() {
            return this.classLabels;
        }

        public final long getDetectDuration() {
            return this.detectDuration;
        }

        public final String getErrMsg() {
            return this.errMsg;
        }

        public final String getImageUri() {
            return this.imageUri;
        }

        public final String getModel() {
            return this.model;
        }

        public final long getPartialBlankDetectDuration() {
            return this.partialBlankDetectDuration;
        }

        public final ArrayList<Float> getScores() {
            return this.scores;
        }

        public final long getScreenshotDuration() {
            return this.screenshotDuration;
        }

        public final int getSnapshotFunType() {
            return this.snapshotFunType;
        }

        public final long getTotalDuration() {
            return this.totalDuration;
        }

        public final Throwable getTr() {
            return this.tr;
        }

        public final long getUploadDuration() {
            return this.uploadDuration;
        }

        public final boolean isCloseApp() {
            return this.isCloseApp;
        }

        public final boolean isFullBlank() {
            return this.isFullBlank;
        }

        public final boolean isFullBlankSuccess() {
            return this.isFullBlankSuccess;
        }

        public final boolean isPartialBlank() {
            return this.isPartialBlank;
        }

        public final boolean isPartialBlankSuccess() {
            return this.isPartialBlankSuccess;
        }

        public DetectResult() {
            this(false, false, false, false, "", null, null, null, null, null, "", -1L, -1L, -1L, -1L, -1L, false, -1, null);
        }

        public final void setBboxs(ArrayList<String> arrayList) {
            this.bboxs = arrayList;
        }

        public final void setBitmap(Bitmap bitmap) {
            this.bitmap = bitmap;
        }

        public final void setClassLabels(ArrayList<String> arrayList) {
            this.classLabels = arrayList;
        }

        public final void setCloseApp(boolean z) {
            this.isCloseApp = z;
        }

        public final void setDetectDuration(long j) {
            this.detectDuration = j;
        }

        public final void setFullBlank(boolean z) {
            this.isFullBlank = z;
        }

        public final void setFullBlankSuccess(boolean z) {
            this.isFullBlankSuccess = z;
        }

        public final void setImageUri(String str) {
            this.imageUri = str;
        }

        public final void setPartialBlank(boolean z) {
            this.isPartialBlank = z;
        }

        public final void setPartialBlankDetectDuration(long j) {
            this.partialBlankDetectDuration = j;
        }

        public final void setPartialBlankSuccess(boolean z) {
            this.isPartialBlankSuccess = z;
        }

        public final void setScores(ArrayList<Float> arrayList) {
            this.scores = arrayList;
        }

        public final void setScreenshotDuration(long j) {
            this.screenshotDuration = j;
        }

        public final void setSnapshotFunType(int i) {
            this.snapshotFunType = i;
        }

        public final void setTotalDuration(long j) {
            this.totalDuration = j;
        }

        public final void setTr(Throwable th) {
            this.tr = th;
        }

        public final void setUploadDuration(long j) {
            this.uploadDuration = j;
        }

        public final void setErrMsg(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.errMsg = str;
        }

        public final void setModel(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.model = str;
        }

        public DetectResult(boolean z, boolean z2, boolean z3, boolean z4, String model, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<Float> arrayList3, String str, Throwable th, String errMsg, long j, long j2, long j3, long j4, long j5, boolean z5, int i, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            this.isFullBlankSuccess = z;
            this.isPartialBlankSuccess = z2;
            this.isFullBlank = z3;
            this.isPartialBlank = z4;
            this.model = model;
            this.bboxs = arrayList;
            this.classLabels = arrayList2;
            this.scores = arrayList3;
            this.imageUri = str;
            this.tr = th;
            this.errMsg = errMsg;
            this.detectDuration = j;
            this.partialBlankDetectDuration = j2;
            this.screenshotDuration = j3;
            this.uploadDuration = j4;
            this.totalDuration = j5;
            this.isCloseApp = z5;
            this.snapshotFunType = i;
            this.bitmap = bitmap;
        }
    }

    public static final class DetectionMode {
        public List<String> appIdBlockLists;
        public boolean enable;
        public List<String> imageUploadMpIds;
        public final String name;
        public boolean uploadImage;

        public final List<String> getAppIdBlockLists() {
            return this.appIdBlockLists;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final List<String> getImageUploadMpIds() {
            return this.imageUploadMpIds;
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getUploadImage() {
            return this.uploadImage;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Mode(");
            sb.append(this.name);
            sb.append(", enable=");
            sb.append(this.enable);
            sb.append(", uploadImage=");
            sb.append(this.uploadImage);
            sb.append(", appIdBlockLIst=");
            sb.append(this.appIdBlockLists);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setAppIdBlockLists(List<String> list) {
            this.appIdBlockLists = list;
        }

        public final void setEnable(boolean z) {
            this.enable = z;
        }

        public final void setImageUploadMpIds(List<String> list) {
            this.imageUploadMpIds = list;
        }

        public final void setUploadImage(boolean z) {
            this.uploadImage = z;
        }

        public DetectionMode(String name, boolean z, boolean z2, List<String> list, List<String> list2) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.enable = z;
            this.uploadImage = z2;
            this.appIdBlockLists = list;
            this.imageUploadMpIds = list2;
        }
    }

    public static final class DetectorConfig {
        public final DetectionMode detectClose;
        public final DetectionMode detectDisappear;
        public boolean interactiveBlankDetectionEnabled;
        public boolean interactiveBlankUploadEnabled;
        public boolean interactiveDetectionEnabled;
        public int interactivePageStayDuration;
        public boolean interactivePartialBlankDetectionEnabled;
        public boolean interactivePartialUploadEnabled;
        public boolean lynxPageEnabled;
        public final DetectionMode modeFullBlank;
        public final DetectionMode modePartialBlank;
        public boolean pixelCopyRunUiThread;
        public boolean snapshotOpt;

        public final DetectionMode getDetectClose() {
            return this.detectClose;
        }

        public final DetectionMode getDetectDisappear() {
            return this.detectDisappear;
        }

        public final boolean getInteractiveBlankDetectionEnabled() {
            return this.interactiveBlankDetectionEnabled;
        }

        public final boolean getInteractiveBlankUploadEnabled() {
            return this.interactiveBlankUploadEnabled;
        }

        public final boolean getInteractiveDetectionEnabled() {
            return this.interactiveDetectionEnabled;
        }

        public final int getInteractivePageStayDuration() {
            return this.interactivePageStayDuration;
        }

        public final boolean getInteractivePartialBlankDetectionEnabled() {
            return this.interactivePartialBlankDetectionEnabled;
        }

        public final boolean getInteractivePartialUploadEnabled() {
            return this.interactivePartialUploadEnabled;
        }

        public final boolean getLynxPageEnabled() {
            return this.lynxPageEnabled;
        }

        public final DetectionMode getModeFullBlank() {
            return this.modeFullBlank;
        }

        public final DetectionMode getModePartialBlank() {
            return this.modePartialBlank;
        }

        public final boolean getPixelCopyRunUiThread() {
            return this.pixelCopyRunUiThread;
        }

        public final boolean getSnapshotOpt() {
            return this.snapshotOpt;
        }

        public DetectorConfig() {
            this(new DetectionMode("full_blank", true, false, null, null), new DetectionMode("partial_blank", false, true, null, null), new DetectionMode("close", true, false, null, null), new DetectionMode("disappear", false, false, null, null), false, false, false, false, false, false, false, 5, false);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DetectorSettings: [");
            sb.append(this.modeFullBlank);
            sb.append(", ");
            sb.append(this.modePartialBlank);
            sb.append("] interactiveDetectionEnabled: ");
            sb.append(this.interactiveDetectionEnabled);
            sb.append(", interactiveBlankUploadEnabled: ");
            sb.append(this.interactiveBlankUploadEnabled);
            sb.append(", interactivePartialUploadEnabled: ");
            sb.append(this.interactivePartialUploadEnabled);
            sb.append(", interactiveBlankDetectionEnabled ");
            sb.append(this.interactiveBlankDetectionEnabled);
            sb.append(",interactivePartialBlankDetectionEnabled ");
            sb.append(this.interactivePartialBlankDetectionEnabled);
            sb.append(" interactivePageStayDuration: ");
            sb.append(this.interactivePageStayDuration);
            sb.append(' ');
            return StringBuilderCache.release(sb);
        }

        public final void setInteractiveBlankDetectionEnabled(boolean z) {
            this.interactiveBlankDetectionEnabled = z;
        }

        public final void setInteractiveBlankUploadEnabled(boolean z) {
            this.interactiveBlankUploadEnabled = z;
        }

        public final void setInteractiveDetectionEnabled(boolean z) {
            this.interactiveDetectionEnabled = z;
        }

        public final void setInteractivePageStayDuration(int i) {
            this.interactivePageStayDuration = i;
        }

        public final void setInteractivePartialBlankDetectionEnabled(boolean z) {
            this.interactivePartialBlankDetectionEnabled = z;
        }

        public final void setInteractivePartialUploadEnabled(boolean z) {
            this.interactivePartialUploadEnabled = z;
        }

        public final void setLynxPageEnabled(boolean z) {
            this.lynxPageEnabled = z;
        }

        public final void setPixelCopyRunUiThread(boolean z) {
            this.pixelCopyRunUiThread = z;
        }

        public final void setSnapshotOpt(boolean z) {
            this.snapshotOpt = z;
        }

        public final void update(JSONObject jSONObject) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            if (jSONObject != null) {
                boolean z14 = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bdp_blank_config: ");
                sb.append(jSONObject);
                BdpLogger.i("BlankUtil", StringBuilderCache.release(sb));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("detect_mode");
                if (jSONObjectOptJSONObject != null) {
                    DetectionMode detectionMode = this.modeFullBlank;
                    if (jSONObjectOptJSONObject.optInt("full_blank", 1) == 1) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    detectionMode.setEnable(z12);
                    this.modeFullBlank.setAppIdBlockLists(MiniAppSettingsHelper.optListString(jSONObjectOptJSONObject, "full_blank_app_block_list"));
                    DetectionMode detectionMode2 = this.modePartialBlank;
                    if (jSONObjectOptJSONObject.optInt("partial_blank", 0) == 1) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    detectionMode2.setEnable(z13);
                    this.modePartialBlank.setAppIdBlockLists(MiniAppSettingsHelper.optListString(jSONObjectOptJSONObject, "partial_blank_app_block_list"));
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("image_upload");
                if (jSONObjectOptJSONObject2 != null) {
                    DetectionMode detectionMode3 = this.modeFullBlank;
                    if (jSONObjectOptJSONObject2.optInt("full_blank", 0) == 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    detectionMode3.setUploadImage(z10);
                    DetectionMode detectionMode4 = this.modePartialBlank;
                    if (jSONObjectOptJSONObject2.optInt("partial_blank", 1) == 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    detectionMode4.setUploadImage(z11);
                    this.modeFullBlank.setImageUploadMpIds(MiniAppSettingsHelper.optListString(jSONObjectOptJSONObject2, "image_upload_mpids"));
                    this.modePartialBlank.setImageUploadMpIds(MiniAppSettingsHelper.optListString(jSONObjectOptJSONObject2, "partial_blank_image_upload_mpids"));
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("detect_time");
                if (jSONObjectOptJSONObject3 != null) {
                    DetectionMode detectionMode5 = this.detectClose;
                    if (jSONObjectOptJSONObject3.optInt("close", 1) == 1) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    detectionMode5.setEnable(z8);
                    DetectionMode detectionMode6 = this.detectDisappear;
                    if (jSONObjectOptJSONObject3.optInt("disappear", 0) == 1) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    detectionMode6.setEnable(z9);
                }
                if (jSONObject.optInt("pixel_copy_run_ui_thread") == 1) {
                    z = true;
                } else {
                    z = false;
                }
                this.pixelCopyRunUiThread = z;
                if (jSONObject.optInt("snapshot_opt") == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.snapshotOpt = z2;
                JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("interaction_tool_config");
                if (jSONObjectOptJSONObject4 != null) {
                    if (jSONObjectOptJSONObject4.optInt("snapshot_enabled", 0) == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.interactiveDetectionEnabled = z3;
                    if (jSONObjectOptJSONObject4.optInt("blank_detection_enabled", 0) == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.interactiveBlankDetectionEnabled = z4;
                    if (jSONObjectOptJSONObject4.optInt("partial_blank_detection_enabled", 0) == 1) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    this.interactivePartialBlankDetectionEnabled = z5;
                    if (jSONObjectOptJSONObject4.optInt("blank_screenshot_upload_enabled", 0) == 1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    this.interactiveBlankUploadEnabled = z6;
                    if (jSONObjectOptJSONObject4.optInt("partial_blank_screenshot_upload_enabled", 0) == 1) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    this.interactivePartialUploadEnabled = z7;
                    this.interactivePageStayDuration = jSONObjectOptJSONObject4.optInt("page_stay_duration", 5);
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("lynx_page_config");
                if (jSONObjectOptJSONObject5 != null) {
                    if (jSONObjectOptJSONObject5.optInt("enable", 0) != 1) {
                        z14 = false;
                    }
                    this.lynxPageEnabled = z14;
                }
            }
        }

        public final boolean needUploadImage(DetectResult detectResult, String str) {
            List<String> imageUploadMpIds;
            List<String> imageUploadMpIds2;
            Intrinsics.checkNotNullParameter(detectResult, "detectResult");
            if (detectResult.isFullBlank() && (this.modeFullBlank.getUploadImage() || ((imageUploadMpIds2 = this.modeFullBlank.getImageUploadMpIds()) != null && CollectionsKt___CollectionsKt.contains(imageUploadMpIds2, str)))) {
                return true;
            }
            if (!detectResult.isPartialBlank() || (!this.modePartialBlank.getUploadImage() && ((imageUploadMpIds = this.modePartialBlank.getImageUploadMpIds()) == null || !CollectionsKt___CollectionsKt.contains(imageUploadMpIds, str)))) {
                return false;
            }
            return true;
        }

        public DetectorConfig(DetectionMode modeFullBlank, DetectionMode modePartialBlank, DetectionMode detectClose, DetectionMode detectDisappear, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i, boolean z8) {
            Intrinsics.checkNotNullParameter(modeFullBlank, "modeFullBlank");
            Intrinsics.checkNotNullParameter(modePartialBlank, "modePartialBlank");
            Intrinsics.checkNotNullParameter(detectClose, "detectClose");
            Intrinsics.checkNotNullParameter(detectDisappear, "detectDisappear");
            this.modeFullBlank = modeFullBlank;
            this.modePartialBlank = modePartialBlank;
            this.detectClose = detectClose;
            this.detectDisappear = detectDisappear;
            this.pixelCopyRunUiThread = z;
            this.snapshotOpt = z2;
            this.interactiveDetectionEnabled = z3;
            this.interactiveBlankDetectionEnabled = z4;
            this.interactivePartialBlankDetectionEnabled = z5;
            this.interactiveBlankUploadEnabled = z6;
            this.interactivePartialUploadEnabled = z7;
            this.interactivePageStayDuration = i;
            this.lynxPageEnabled = z8;
        }
    }

    public static final class StopEvent extends Event {
        public final DetectResult detectResult;

        public final DetectResult getDetectResult() {
            return this.detectResult;
        }

        public StopEvent(DetectResult detectResult) {
            Intrinsics.checkNotNullParameter(detectResult, "detectResult");
            this.detectResult = detectResult;
        }
    }

    public final boolean getUseOldModel() {
        return ((Boolean) useOldModel$delegate.getValue()).booleanValue();
    }

    public final Chain<DetectResult> checkBlank(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("checkBlank");
        chainCreate.runOnCPU();
        return chainCreate.map(new ALambdaS948S0100000_11(bitmap, 627));
    }

    public final boolean isSolidColor(Bitmap bitmap) {
        if (bitmap == null || bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            return false;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, 0, 0);
        for (int i = 0; i < height; i++) {
            for (int i2 = 0; i2 < width; i2++) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, i2, i) != iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel) {
                    return false;
                }
            }
        }
        return true;
    }

    public final String decrypt(TTCode tTCode, String str) {
        String strAESDecrypt;
        if (str == null || (strAESDecrypt = SafetyUtil.AESDecrypt(tTCode.i, tTCode.v, str)) == null) {
            return "";
        }
        return strAESDecrypt;
    }

    public final boolean detectEnable(DetectionMode detectionMode, String str) {
        List<String> appIdBlockLists;
        if (!detectionMode.getEnable() || ((appIdBlockLists = detectionMode.getAppIdBlockLists()) != null && CollectionsKt___CollectionsKt.contains(appIdBlockLists, str))) {
            return false;
        }
        return true;
    }

    public final float getScale(float f, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (f <= 0.0f) {
            return 1.0f;
        }
        float screenWidth = f / DensityUtil.getScreenWidth(context);
        if (screenWidth >= 1.0f) {
            return 1.0f;
        }
        return screenWidth;
    }

    public final Bitmap combineCheckResult(DetectResult detectResult, MultiResult.Multi3<DetectResult, DetectResult, Bitmap> multi3) throws StopEvent {
        detectResult.setFullBlank(multi3.getP1().isFullBlank());
        detectResult.setDetectDuration(multi3.getP1().getDetectDuration());
        detectResult.setFullBlankSuccess(multi3.getP1().isFullBlankSuccess());
        detectResult.setPartialBlank(multi3.getP2().isPartialBlank());
        detectResult.setModel(multi3.getP2().getModel());
        detectResult.setBboxs(multi3.getP2().getBboxs());
        detectResult.setClassLabels(multi3.getP2().getClassLabels());
        detectResult.setScores(multi3.getP2().getScores());
        detectResult.setPartialBlankDetectDuration(multi3.getP2().getPartialBlankDetectDuration());
        detectResult.setPartialBlankSuccess(multi3.getP2().isPartialBlankSuccess());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(detectResult.getErrMsg());
        sb.append(multi3.getP1().getErrMsg());
        sb.append(multi3.getP2().getErrMsg());
        detectResult.setErrMsg(StringBuilderCache.release(sb));
        if (!detectResult.isFullBlankSuccess() && !detectResult.isPartialBlankSuccess()) {
            BdpLogger.i("BlankUtil", "白屏或半白屏检测存在失败，取消后续任务");
            throw new StopEvent(detectResult);
        }
        if (!detectResult.isFullBlank() && !detectResult.isPartialBlank()) {
            BdpLogger.i("BlankUtil", "无白屏或白屏问题，取消后续任务");
            throw new StopEvent(detectResult);
        }
        return multi3.getP3();
    }

    public final Chain<DetectResult> uploadImageByImageX(String str, Bitmap bitmap, DetectResult detectResult) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("uploadImageByImageX");
        chainCreate.runOnIO();
        return chainCreate.join(new ALambdaS180S1200000_11(detectResult, bitmap, str, 50));
    }

    public final Chain<DetectResult> checkPartialBlank(Bitmap bitmap, BdpAppContext bdpAppContext, DetectorConfig detectorConfig, int[] iArr) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        return chainCreate.map(new ALambdaS172S0400000_11(bitmap, detectorConfig, iArr, bdpAppContext, 40));
    }

    public final Chain<DetectResult> uploadScreenshot(TTCode ttCode, File snapshotFile, DetectResult detectResult, boolean z) {
        Intrinsics.checkNotNullParameter(ttCode, "ttCode");
        Intrinsics.checkNotNullParameter(snapshotFile, "snapshotFile");
        Intrinsics.checkNotNullParameter(detectResult, "detectResult");
        AbsImageXRequester absImageXRequester = imageXRequester;
        String str = ttCode.code;
        Intrinsics.checkNotNullExpressionValue(str, "ttCode.code");
        return absImageXRequester.LIZ(new C473900IbR(str)).map(new ALambdaS50S0310000_11(detectResult, ttCode, snapshotFile, z, 8));
    }

    public final Chain<DetectResult> detectCanvasBlankException(String appId, Bitmap snapshot, DetectorConfig detectorConfig, DetectResult detectResult) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(detectorConfig, "detectorConfig");
        Intrinsics.checkNotNullParameter(detectResult, "detectResult");
        Chain chainSimple = Chain.Companion.simple(snapshot);
        chainSimple.postOnIO();
        MultiOptional multiOptionalAsMulti = chainSimple.asMulti();
        multiOptionalAsMulti.autoPost();
        return multiOptionalAsMulti.appendJoin(new ALambdaS948S0100000_11(detectorConfig, 630)).appendJoin(new ALambdaS948S0100000_11(detectorConfig, 631)).appendJoin(AFLambdaS424S0000000_11.get$arr$(223)).combine(new ALambdaS948S0100000_11(detectResult, 632)).join(new ALambdaS180S1200000_11(detectorConfig, appId, detectResult, 49));
    }

    @JvmStatic
    public static final Chain<DetectResult> detectBlankView(BdpAppContext appContext, Bitmap snapshot, DetectorConfig detectorConfig, DetectResult detectResult, int[] iArr) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(detectorConfig, "detectorConfig");
        Intrinsics.checkNotNullParameter(detectResult, "detectResult");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("detectBlankView");
        Chain<N> chainJoin = chainCreate.join(new ALambdaS948S0100000_11(snapshot, 628));
        chainJoin.postOnIO();
        MultiOptional multiOptionalAsMulti = chainJoin.asMulti();
        multiOptionalAsMulti.autoPost();
        return multiOptionalAsMulti.appendJoin(new ALambdaS172S0400000_11(detectorConfig, appContext, iArr, detectResult, 41)).appendJoin(new ALambdaS331S0300000_11(detectorConfig, appContext, iArr, 169)).appendJoin(AFLambdaS424S0000000_11.get$arr$(222)).combine(new ALambdaS948S0100000_11(detectResult, 629)).join(new ALambdaS331S0300000_11(detectorConfig, detectResult, appContext, 170));
    }
}
