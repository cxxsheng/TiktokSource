package com.ss.android.ugc.aweme.services;

import X.C1339120kqJ;
import X.C1764800vut;
import X.C1764810vuu;
import X.C1766570vxk;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C693170R0u;
import X.C694470R5u;
import X.C699900RQr;
import X.C720370S7k;
import X.InterfaceC1783480wP1;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy;
import com.ss.android.ugc.aweme.property.BeautyModel;
import com.ss.android.ugc.aweme.property.PropertyStore;
import com.ss.android.ugc.aweme.property.VESDKABManager;
import com.ss.android.ugc.aweme.services.AVSettingsServiceImpl;
import com.ss.android.ugc.aweme.services.settings.IAVSettingsService;
import com.ss.android.ugc.aweme.setting.SettingsApiManager;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEVersionUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class AVSettingsServiceImpl implements IAVSettingsService {
    public static AVSettingsServiceImpl sInstance = new AVSettingsServiceImpl();

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean duetSupportChangeLayout() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean enableEditPageTitleEntry() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean enableFeedbackLog() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean enableImageTemplate() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean enableReact() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean enableTaskDegradationOpti() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean isEnableUseVEGetThumbs() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean isFrontMusicAutoLoop() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean isRearMusicAutoLoop() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean originTextShowInProfileDefaultValue() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean supportOriginTextShowInProfileFromHotspot() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean supportOriginTextShowInProfileFromSearch() {
        return true;
    }

    public static AVSettingsServiceImpl getInstance() {
        return sInstance;
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public String getEffectVersion() {
        return C1766570vxk.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public InterfaceC1783480wP1<Boolean> bubbleGuideShown() {
        return new InterfaceC1783480wP1<Boolean>() { // from class: com.ss.android.ugc.aweme.services.AVSettingsServiceImpl.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // X.InterfaceC1783480wP1
            public Boolean get() {
                return Boolean.valueOf(C2268221DjV.LIZ().LJIJJLI().getBubbleGuideShown(false));
            }

            @Override // X.InterfaceC1783480wP1
            public void set(Boolean bool) {
                C2268221DjV.LIZ().LJIJJLI().setBubbleGuideShown(bool.booleanValue());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public int getSettingItemBeautyModel() {
        return BeautyModel.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public String getVESDKVersion() {
        return VEVersionUtil.getVESDKVersion();
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean isEnableGetThumbsWithEffect() {
        return C720370S7k.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean needLoginBeforeRecord() {
        return CreativeLoginDSLKt.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean showMvThemeRecordMode() {
        return C693170R0u.LIZ();
    }

    private void asynMonitorAwemeSetting() {
        Task.callInBackground(new Callable() { // from class: X.0wP0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AVSettingsServiceImpl.lambda$asynMonitorAwemeSetting$0();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public String getCloudAlbumVersion() {
        return IExternalService.Companion.getOrDefault().memoriesService().getCloudAlbumVersion();
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public String getILASDKVersion() {
        C2268221DjV.LIZ().LJJLIIIIJ().getILASDKVersion();
        return "19.5.0.0\nmaterial-sdk: 19.5.0.0";
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean getPostDownloadSetting() {
        return SettingsManager.getInstance().getBooleanValue("post_download_setting", false);
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean getSettingItemPrivateAvailable() {
        return SettingsManager.getInstance().getBooleanValue("private_available", true);
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean isSupportH5CutSame() {
        return ABManager.getInstance().getBooleanValue(true, "enable_h5_cutsame", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean shouldShowFriendDialog() {
        return C2268221DjV.LIZ().LJIJJLI().getPublishPermissionDialogFriend(true);
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean shouldShowPrivateDialog() {
        return C2268221DjV.LIZ().LJIJJLI().getPublishPermissionDialogPrivate(true);
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean isLongVideoPermitted() {
        if (!SettingsManager.getInstance().getBooleanValue("long_video_permitted", false) || C694470R5u.LIZ() <= 15000) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public boolean enablePreUploadByUser() {
        boolean z = true;
        if (!C2317371Fga.LJJIII.LJIJJLI().getEnablePreUploadByUser(true) || !CreativeLoginDSLKt.LJFF()) {
            z = false;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get EnablePreUploadByUser:");
        sb.append(z);
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        return z;
    }

    public static Void lambda$asynMonitorAwemeSetting$0() {
        try {
            C699900RQr.LIZIZ(BeautyModel.LIZ(), "filter", "");
            C699900RQr.LIZIZ(SettingsManager.getInstance().getIntValue("use_hardcode", 0), "hard_code_shot", "");
            C699900RQr.LIZIZ(SettingsManager.getInstance().getIntValue("use_synthetic_hardcode", 0), "hard_code_release", "");
            C699900RQr.LIZIZ(C2268221DjV.LIZ().LJIJJLI().getWatermarkHardcode(false) ? 1 : 0, "hard_code_water_marker", "");
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.avs2", "lam117moawset26", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public void updateUserSettings(JsonObject jsonObject) {
        configUserPreUploadSetting(jsonObject);
    }

    public void updateServerSettings(IESSettingsProxy iESSettingsProxy) {
        C699900RQr c699900RQr = C699900RQr.LIZ;
        C699900RQr.LIZIZ = true;
        c699900RQr.LIZ();
        asynMonitorAwemeSetting();
    }

    private void configUserPreUploadSetting(JsonObject jsonObject) {
        int asInt = getAsInt(jsonObject, "enable_pre_upload", -1);
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnablePreUploadByUser userPreUploadSetting:");
        sb.append(asInt);
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        boolean z = false;
        if (asInt != -1) {
            if (asInt == 1) {
                z = true;
            }
            setEnablePreUploadByUser(z);
        } else {
            if (enablePreUploadByUser()) {
                return;
            }
            SettingsApiManager.setItem("enable_pre_upload", 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public void setEnablePreUploadByUser(boolean z) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Set EnablePreUploadByUser:");
        sb.append(z);
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        C2268221DjV.LIZ().LJIJJLI().setEnablePreUploadByUser(z);
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public void updateABTestModel(JsonObject jsonObject) {
        JsonObject asJsonObject = jsonObject.getAsJsonObject("data");
        if (asJsonObject == null) {
            return;
        }
        VESDKABManager vESDKABManager = C2317371Fga.LJJIIJZLJL;
        vESDKABManager.getClass();
        PropertyStore propertyStoreLJIIIZ = vESDKABManager.LJIIIZ();
        synchronized (propertyStoreLJIIIZ) {
            propertyStoreLJIIIZ.LIZIZ.clear();
            propertyStoreLJIIIZ.LIZ.edit().clear().apply();
        }
        Map<String, VEConfigCenter.ValuePkt> configs = VEConfigCenter.getInstance().getConfigs();
        Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
        for (Map.Entry<String, VEConfigCenter.ValuePkt> entry : configs.entrySet()) {
            if (entry.getValue() != null && !TextUtils.isEmpty(entry.getKey()) && asJsonObject.has(entry.getKey())) {
                String key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                VEConfigCenter.ValuePkt value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                C1764810vuu c1764810vuu = new C1764810vuu(key, value);
                Object objLJFF = VESDKABManager.LJFF(asJsonObject, c1764810vuu);
                PropertyStore propertyStoreLJIIIZ2 = vESDKABManager.LJIIIZ();
                PropertyStore.PropertyType propertyTypeType = c1764810vuu.type();
                if (propertyTypeType != null) {
                    int i = C1764800vut.LIZIZ[propertyTypeType.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i == 5) {
                                        Intrinsics.checkNotNull(objLJFF, "null cannot be cast to non-null type kotlin.String");
                                        propertyStoreLJIIIZ2.LJIIIZ(c1764810vuu, (String) objLJFF);
                                    }
                                } else {
                                    Intrinsics.checkNotNull(objLJFF, "null cannot be cast to non-null type kotlin.Float");
                                    propertyStoreLJIIIZ2.LJI(c1764810vuu, ((Float) objLJFF).floatValue());
                                }
                            } else {
                                Intrinsics.checkNotNull(objLJFF, "null cannot be cast to non-null type kotlin.Long");
                                propertyStoreLJIIIZ2.LJIIIIZZ(c1764810vuu, ((Long) objLJFF).longValue());
                            }
                        } else {
                            Intrinsics.checkNotNull(objLJFF, "null cannot be cast to non-null type kotlin.Int");
                            propertyStoreLJIIIZ2.LJII(c1764810vuu, ((Integer) objLJFF).intValue());
                        }
                    } else {
                        Intrinsics.checkNotNull(objLJFF, "null cannot be cast to non-null type kotlin.Boolean");
                        propertyStoreLJIIIZ2.LJFF(c1764810vuu, ((Boolean) objLJFF).booleanValue());
                    }
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        HashMap map = new HashMap();
        Map<String, VEConfigCenter.ValuePkt> configs2 = VEConfigCenter.getInstance().getConfigs();
        Intrinsics.checkNotNullExpressionValue(configs2, "getConfigs(...)");
        for (Map.Entry<String, VEConfigCenter.ValuePkt> entry2 : configs2.entrySet()) {
            if (entry2.getValue() != null && !TextUtils.isEmpty(entry2.getKey()) && asJsonObject.has(entry2.getKey())) {
                String key2 = entry2.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                VEConfigCenter.ValuePkt value2 = entry2.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "<get-value>(...)");
                Object objLJFF2 = VESDKABManager.LJFF(asJsonObject, new C1764810vuu(key2, value2));
                map.put(entry2.getKey(), objLJFF2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(entry2.getKey());
                sb.append(':');
                sb.append(objLJFF2);
                VESDKABManager.LJIIJ("SaveKevaVEAB", StringBuilderCache.release(sb));
            }
        }
        vESDKABManager.LJFF = map;
        String json = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, map);
        vESDKABManager.LIZLLL.storeString(vESDKABManager.LJ, json);
        Intrinsics.checkNotNull(json);
        VESDKABManager.LJIIJ("SaveKevaVEAB", json);
        Map<String, VEConfigCenter.ValuePkt> configs3 = VEConfigCenter.getInstance().getConfigs();
        Intrinsics.checkNotNullExpressionValue(configs3, "getConfigs(...)");
        VESDKABManager.LJIIJJI("updateAllVEABFromNetToSP", configs3);
        C699900RQr c699900RQr = C699900RQr.LIZ;
        C699900RQr.LIZJ = true;
        c699900RQr.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IAVSettingsService
    public void setDefaultFilterForCamera(int i, int i2) {
        if (i == 0) {
            C2268221DjV.LIZ().LJIJJLI().setBackCameraFilter(i2);
        } else {
            C2268221DjV.LIZ().LJIJJLI().setFrontCameraFilter(i2);
        }
    }

    private boolean getAsBoolean(JsonObject jsonObject, String str, boolean z) {
        try {
            JsonPrimitive asJsonPrimitive = jsonObject.getAsJsonPrimitive(str);
            if (asJsonPrimitive != null) {
                if (asJsonPrimitive.isNumber()) {
                    if (asJsonPrimitive.getAsNumber().intValue() != 1) {
                        return false;
                    }
                    return true;
                }
                return asJsonPrimitive.getAsBoolean();
            }
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.avs2", "gasboo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return z;
        }
    }

    private int getAsInt(JsonObject jsonObject, String str, int i) {
        try {
            JsonPrimitive asJsonPrimitive = jsonObject.getAsJsonPrimitive(str);
            if (asJsonPrimitive != null) {
                if (asJsonPrimitive.isBoolean()) {
                    if (!asJsonPrimitive.getAsBoolean()) {
                        return 0;
                    }
                    return 1;
                }
                return asJsonPrimitive.getAsInt();
            }
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.avs2", "gasint3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return i;
        }
    }
}
