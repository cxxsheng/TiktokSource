package com.bytedance.bdp.appbase.base.launchcache.meta;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.launchcache.meta.BizCustomXconfig;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.bdpbase.core.BdpConstant;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MetaInfo {
    public static final Companion Companion = new Companion();
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public BizCustomXconfig LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public String LJIIIZ;
    public PluginDomains LJIIJ;
    public JSONObject LJIIJJI;
    public JSONObject LJIIL;
    public Set<String> LJIILIIL;
    public Set<String> LJIILJJIL;
    public Set<String> LJIILL;
    public final JSONObject allData;
    public final JSONObject appConfig;
    public final String appDesc;
    public final String appExtraJson;
    public final String appId;
    public final String appName;
    public final int bizSwitchBitmap;
    public final String buildTagMinJssdkVersion;
    public final boolean canUseTemplate;
    public final JSONArray category;
    public String curUniqueId;
    public final long currentTimeStamp;
    public final boolean dependIndustrySdk;
    public final boolean enableLiveCast;
    public final int fromType;
    public final GameExtra gameExtra;
    public final boolean hasCustomNavigationBarPermission;
    public final String icon;
    public final boolean isAdSite;
    public final String[] isAnalysisAccessCode;
    public final boolean isAppValid;
    public final boolean isBox;
    public final boolean isCanDownloadAppIfNotInstall;
    public final boolean isCanLaunchApp;
    public final boolean isGame;
    public final boolean isGameCenter;
    public final boolean isHideFeedbackIcon;
    public final boolean isHideLeftContainer;
    public final boolean isLandScape;
    public final boolean isMixEngine;
    public final int isOpenLocation;
    public boolean isScGame;
    public final boolean isShortVideoIndustry;
    public final boolean isSpecial;
    public final boolean isTrial;
    public final boolean isTrialAvailable;
    public final boolean isVideoIndustryHighRisk;
    public final boolean isWhite;
    public long latestUpdateTimeStamp;
    public final String loadingBg;
    public final boolean localBuild;
    public final String mExtJson;
    public final String minJssdk;
    public final JSONObject mixJson;
    public final int mixType;
    public final PrivacyInfo privacyInfo;
    public final String privacyPolicyUrl;
    public final long registerTimeStamp;
    public final String summary;
    public final int switchBitmap;
    public final String thirdPartyAppId;
    public final String ttId;
    public int type;
    public final String version;
    public final long versionCode;

    @JvmStatic
    public static final MetaInfo create(JSONObject jSONObject, String str, String str2, int i) {
        return Companion.create(jSONObject, str, str2, i);
    }

    public final BizCustomXconfig bizCustomXconfig() {
        BizCustomXconfig bizCustomXconfig = this.LIZLLL;
        if (bizCustomXconfig != null) {
            Intrinsics.checkNotNull(bizCustomXconfig);
            return bizCustomXconfig;
        }
        return LIZJ();
    }

    public final String domains() {
        String str = this.LJIIIZ;
        if (str != null) {
            return str;
        }
        String strLIZIZ = LIZIZ("domains");
        this.LJIIIZ = strLIZIZ;
        return strLIZIZ;
    }

    public final JSONArray getAdArray() {
        return getOriginData().optJSONArray("ad");
    }

    public final int getAdTag() {
        return getOriginData().optInt("ad_tag");
    }

    public final int getAuthPass() {
        return joEncryptExtra().optInt("auth_pass");
    }

    public final JSONObject getDynamicResourcesAllocation() {
        return (JSONObject) this.LJII.getValue();
    }

    public final String getEncryIV() {
        return (String) this.LIZJ.getValue();
    }

    public final String getEncryKey() {
        return (String) this.LIZIZ.getValue();
    }

    public final int getInnertype() {
        return joEncryptExtra().optInt("is_inner");
    }

    public final JSONObject getOriginData() {
        return (JSONObject) this.LIZ.getValue();
    }

    public final String getRitRelationArray() {
        return getOriginData().optString("rit_relation");
    }

    public final boolean isUsedIndustrySdkApi() {
        return ((Boolean) this.LJIIIIZZ.getValue()).booleanValue();
    }

    public final JSONObject joEncryptExtra() {
        JSONObject jSONObject = this.LJIIJJI;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObjectLIZ = LIZ(MiPushMessage.KEY_EXTRA);
        this.LJIIJJI = jSONObjectLIZ;
        return jSONObjectLIZ;
    }

    public final int shareLevel() {
        return getOriginData().optInt("share_level");
    }

    public final int state() {
        return getOriginData().optInt("state");
    }

    public String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(getOriginData());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "originData.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final String trailBlock() {
        String str = this.LJI;
        if (str != null) {
            return str;
        }
        String strLIZIZ = LIZIZ("trial_block");
        this.LJI = strLIZIZ;
        return strLIZIZ;
    }

    public final TrustExtra trustExtra() {
        return bizCustomXconfig().getTrustExtra();
    }

    public final String ttBlackCode() {
        String str = this.LJFF;
        if (str != null) {
            return str;
        }
        String strLIZIZ = LIZIZ("ttblackcode");
        this.LJFF = strLIZIZ;
        return strLIZIZ;
    }

    public final String ttSafeCode() {
        String str = this.LJ;
        if (str != null) {
            return str;
        }
        String strLIZIZ = LIZIZ("ttcode");
        this.LJ = strLIZIZ;
        return strLIZIZ;
    }

    public final int versionState() {
        return getOriginData().optInt("version_state");
    }

    public final Set<String> apiBlackList() {
        Set<String> set = this.LJIILL;
        if (set != null) {
            return set;
        }
        JsonUtils.Companion companion = JsonUtils.Companion;
        Set<String> setJsonArrayToSet = companion.jsonArrayToSet(companion.parseJsonArray(ttBlackCode()));
        this.LJIILL = setJsonArrayToSet;
        return setJsonArrayToSet;
    }

    public final Set<String> apiWhiteList() {
        Set<String> set = this.LJIILJJIL;
        if (set != null) {
            return set;
        }
        JsonUtils.Companion companion = JsonUtils.Companion;
        Set<String> setJsonArrayToSet = companion.jsonArrayToSet(companion.parseJsonArray(ttSafeCode()));
        this.LJIILJJIL = setJsonArrayToSet;
        return setJsonArrayToSet;
    }

    public final Set<String> hostMethodWhiteList() {
        Set<String> set = this.LJIILIIL;
        if (set != null) {
            return set;
        }
        Set<String> setJsonArrayToSet = JsonUtils.Companion.jsonArrayToSet(joEncryptExtra().optJSONArray("host_method_whitelist"));
        this.LJIILIIL = setJsonArrayToSet;
        return setJsonArrayToSet;
    }

    public final PluginDomains pluginDomains() {
        if (this.LJIIJ == null) {
            this.LJIIJ = new PluginDomains(LIZ("plugin_domains"));
        }
        PluginDomains pluginDomains = this.LJIIJ;
        Intrinsics.checkNotNull(pluginDomains);
        return pluginDomains;
    }

    public final void preParse() {
        System.currentTimeMillis();
        joEncryptExtra();
        domains();
        pluginDomains();
        trustExtra();
        ttBlackCode();
        trailBlock();
        hostMethodWhiteList();
        apiWhiteList();
        apiBlackList();
    }

    public final JSONObject domainsJo() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = this.LJIIL;
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        try {
            jSONObject = new JSONObject(domains());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.lau2.met3.MetaInfo", "domainsJo", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        this.LJIIL = jSONObject;
        return jSONObject;
    }

    public final void setAsyncUpdateMeta() {
        this.LJIILIIL = null;
        hostMethodWhiteList();
        this.LJIILJJIL = null;
        apiWhiteList();
        this.LJIILL = null;
        apiBlackList();
        this.LJIIJJI = null;
        joEncryptExtra();
        this.LJIIJ = null;
        pluginDomains();
        this.LJIIIZ = null;
        domains();
        this.LJFF = null;
        ttBlackCode();
        this.LJ = null;
        ttSafeCode();
        LIZJ();
    }

    public final BizCustomXconfig LIZJ() {
        BizCustomXconfig bizCustomXconfig;
        JSONObject jSONObject;
        BizCustomXconfig.Companion companion = BizCustomXconfig.Companion;
        String strOptString = getOriginData().optString("biz_custom_xconfig");
        companion.getClass();
        try {
            if (strOptString != null && strOptString.length() != 0) {
                jSONObject = new JSONObject(strOptString);
            } else {
                jSONObject = new JSONObject();
            }
            bizCustomXconfig = new BizCustomXconfig(jSONObject);
            TrustExtra trustExtraCreate = TrustExtra.Companion.create(bizCustomXconfig.LIZ.optString("trust", null));
            bizCustomXconfig.LIZIZ = trustExtraCreate;
            Intrinsics.checkNotNull(trustExtraCreate);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.lau2.met3.biz4", "c", "java/lang/Exception", ProfileManager.VERSION);
            bizCustomXconfig = new BizCustomXconfig(new JSONObject());
        }
        this.LIZLLL = bizCustomXconfig;
        Intrinsics.checkNotNull(bizCustomXconfig);
        return bizCustomXconfig;
    }

    public final JSONObject LIZ(String str) {
        String strOptString = getOriginData().optString(str);
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                String strAESDecrypt = SafetyUtil.AESDecrypt(getEncryKey(), getEncryIV(), strOptString);
                if (strAESDecrypt != null) {
                    return new JSONObject(strAESDecrypt);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.lau2.met3.MetaInfo", "decryptToJSONObject", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return new JSONObject();
    }

    public final String LIZIZ(String str) {
        String strOptString = getOriginData().optString(str);
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                String strAESDecrypt = SafetyUtil.AESDecrypt(getEncryKey(), getEncryIV(), strOptString);
                if (strAESDecrypt == null) {
                    return "";
                }
                return strAESDecrypt;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.lau2.met3.MetaInfo", "decryptToString", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return "";
    }

    public final JSONObject mergeGameMixEngineData(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("mix_type", -1);
        if (iOptInt > 0 && iOptInt != 3 && iOptInt != 4) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mix_json");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObject.put("preview_plugin", jSONObjectOptJSONObject.optJSONObject("preview_plugin"));
            jSONObject.put("ma_plugin_list", jSONObjectOptJSONObject.optJSONArray("ma_plugin_list"));
            jSONObject.put("backup_biz_md5", jSONObjectOptJSONObject.optString("backup_biz_md5"));
            jSONObject.put("backup_biz_path", jSONObjectOptJSONObject.optJSONArray("backup_biz_path"));
            jSONObject.put("backup_packages", jSONObjectOptJSONObject.optJSONObject("backup_packages"));
            jSONObject.put("packages", jSONObjectOptJSONObject.optJSONObject("packages"));
            jSONObject.put("backup_plugins", jSONObjectOptJSONObject.optJSONArray("backup_plugins"));
            jSONObject.put("biz_md5", jSONObjectOptJSONObject.optString("biz_md5"));
            jSONObject.put("biz_path", jSONObjectOptJSONObject.optJSONArray("biz_path"));
            jSONObject.put("plugins", jSONObjectOptJSONObject.optJSONArray("plugins"));
            jSONObject.put("biz_wp_path", jSONObjectOptJSONObject.optJSONArray("biz_wp_path"));
            jSONObject.put("biz_wp_md5", jSONObjectOptJSONObject.optString("biz_wp_md5"));
            jSONObject.put("backup_biz_wp_path", jSONObjectOptJSONObject.optJSONArray("backup_biz_wp_path"));
            jSONObject.put("backup_biz_wp_md5", jSONObjectOptJSONObject.optString("backup_biz_wp_md5"));
            return jSONObject;
        }
        return jSONObject;
    }

    public static void LIZLLL(Object obj, ErrorCode.META meta) throws ErrorCodeEvent {
        if (obj != null) {
            if ((obj instanceof String) && ((CharSequence) obj).length() == 0) {
                throw new ErrorCodeEvent(meta, "expect not empty", null, null);
            }
            return;
        }
        throw new ErrorCodeEvent(meta, "expect not null", null, null);
    }

    public MetaInfo(JSONObject allData, int i) throws ErrorCodeEvent {
        boolean z;
        int iOptInt;
        JSONObject jSONObject;
        String[] strArr;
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
        boolean z14;
        boolean z15;
        boolean z16;
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(allData, "allData");
        this.allData = allData;
        this.fromType = i;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 234));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 232));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 231));
        String strOptString = getOriginData().optString("appid");
        LIZLLL(strOptString, ErrorCode.META.INVALID_APP_ID);
        Intrinsics.checkNotNullExpressionValue(strOptString, "requireNotEmpty(originDa…Code.META.INVALID_APP_ID)");
        this.appId = strOptString;
        String strOptString2 = getOriginData().optString("version");
        LIZLLL(strOptString2, ErrorCode.META.INVALID_VERSION);
        Intrinsics.checkNotNullExpressionValue(strOptString2, "requireNotEmpty(originDa…ode.META.INVALID_VERSION)");
        this.version = strOptString2;
        int iOptInt2 = getOriginData().optInt("mix_type", -1);
        this.mixType = iOptInt2;
        JSONObject jSONObjectOptJSONObject = getOriginData().optJSONObject("mix_json");
        this.mixJson = jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
        String strOptString3 = getOriginData().optString("thirdparty_appid");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "originData.optString(THIRD_PARTY_APP_ID)");
        this.thirdPartyAppId = strOptString3;
        String strOptString4 = getOriginData().optString("name");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "originData.optString(APP_NAME)");
        this.appName = strOptString4;
        String strOptString5 = getOriginData().optString("icon");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "originData.optString(ICON)");
        this.icon = strOptString5;
        String strOptString6 = getOriginData().optString("summary");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "originData.optString(SUMMARY)");
        this.summary = strOptString6;
        String strOptString7 = getOriginData().optString("ttid");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "originData.optString(TT_ID)");
        this.ttId = strOptString7;
        this.isOpenLocation = getOriginData().optInt("open_location");
        boolean z17 = false;
        if (getOriginData().optInt("orientation", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.isLandScape = z;
        if (iOptInt2 > 0 && iOptInt2 != 3 && iOptInt2 != 4) {
            iOptInt = 2;
        } else {
            iOptInt = getOriginData().optInt("type");
        }
        this.type = iOptInt;
        String strOptString8 = getOriginData().optString("min_jssdk");
        Intrinsics.checkNotNullExpressionValue(strOptString8, "originData.optString(MIN_JSSDK)");
        this.minJssdk = strOptString8;
        String strOptString9 = getOriginData().optString("buildtag_min_basebundle");
        Intrinsics.checkNotNullExpressionValue(strOptString9, "originData.optString(BUILD_TAG_MIN_BASE_BUNDLE)");
        this.buildTagMinJssdkVersion = strOptString9;
        String strOptString10 = getOriginData().optString("loading_bg");
        Intrinsics.checkNotNullExpressionValue(strOptString10, "originData.optString(LOADING_BG)");
        this.loadingBg = strOptString10;
        this.versionCode = getOriginData().optLong("version_code");
        this.switchBitmap = getOriginData().optInt("switch_bitmap");
        this.bizSwitchBitmap = getOriginData().optInt("biz_switch_bitmap");
        String strOptString11 = getOriginData().optString("ext_json");
        Intrinsics.checkNotNullExpressionValue(strOptString11, "originData.optString(EXT_JSON)");
        this.mExtJson = strOptString11;
        String strOptString12 = getOriginData().optString("privacy_policy");
        Intrinsics.checkNotNullExpressionValue(strOptString12, "originData.optString(PRIVACY_POLICY_URL)");
        this.privacyPolicyUrl = strOptString12;
        String strOptString13 = getOriginData().optString("app_ext_json");
        Intrinsics.checkNotNullExpressionValue(strOptString13, "originData.optString(APP_EXT_JSON)");
        this.appExtraJson = strOptString13;
        String strOptString14 = getOriginData().optString("game_extra");
        if (strOptString14 != null && strOptString14.length() != 0) {
            jSONObject = new JSONObject(strOptString14);
        } else {
            jSONObject = new JSONObject();
        }
        this.gameExtra = new GameExtra(jSONObject);
        this.isTrial = getOriginData().optBoolean("is_trial");
        this.isTrialAvailable = getOriginData().optBoolean("is_trial_available");
        this.appConfig = getOriginData().optJSONObject("app_config");
        this.category = getOriginData().optJSONArray("category");
        this.isShortVideoIndustry = getOriginData().optBoolean("is_video_industry");
        this.isVideoIndustryHighRisk = getOriginData().optBoolean("is_video_industry_high_risk");
        String strOptString15 = getOriginData().optString("is_analysis_access_code", "");
        if (strOptString15 != null && strOptString15.length() != 0) {
            try {
                jSONArray = new JSONArray(SafetyUtil.AESDecrypt(getEncryKey(), getEncryIV(), strOptString15));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.lau2.met3.MetaInfo", "<i", "java/lang/Exception", ProfileManager.VERSION);
                jSONArray = new JSONArray();
            }
            int length = jSONArray.length();
            strArr = new String[length];
            for (int i2 = 0; i2 < length; i2++) {
                String strOptString16 = jSONArray.optString(i2);
                if (strOptString16 == null) {
                    strOptString16 = "";
                }
                strArr[i2] = strOptString16;
            }
        } else {
            strArr = new String[0];
        }
        this.isAnalysisAccessCode = strArr;
        this.localBuild = getOriginData().optBoolean("style_bitmap", false);
        int i3 = this.mixType;
        if (i3 > 0 && i3 != 3 && i3 != 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isMixEngine = z2;
        long jOptLong = getOriginData().optLong("current_timestamp");
        this.currentTimeStamp = jOptLong;
        this.registerTimeStamp = getOriginData().optLong("register_timestamp");
        this.latestUpdateTimeStamp = jOptLong;
        this.privacyInfo = new PrivacyInfo(getOriginData().optJSONObject("privacy_info"));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 230));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 233));
        if (state() == 1 && versionState() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isAppValid = z3;
        int i4 = this.switchBitmap;
        if ((i4 & 1) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.isSpecial = z4;
        if ((i4 & 2) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.isBox = z5;
        if ((i4 & 4) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.isWhite = z6;
        if ((i4 & 8) != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.isCanLaunchApp = z7;
        if ((i4 & 16) != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.isAdSite = z8;
        if ((i4 & 32) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.isGameCenter = z9;
        if ((i4 & 64) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.isCanDownloadAppIfNotInstall = z10;
        if ((i4 & 128) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.canUseTemplate = z11;
        if ((i4 & 512) != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.isHideLeftContainer = z12;
        if ((i4 & 1024) != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.isHideFeedbackIcon = z13;
        if ((i4 & 2048) != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        this.hasCustomNavigationBarPermission = z14;
        int i5 = this.bizSwitchBitmap;
        if ((i5 & 2) != 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        this.dependIndustrySdk = z15;
        if ((i5 & 4) != 0) {
            z16 = true;
        } else {
            z16 = false;
        }
        this.enableLiveCast = z16;
        this.isGame = BdpConstant.TechType.isGame(this.type);
        int i6 = this.mixType;
        if (i6 <= 0 ? this.type == 7 : !(i6 != 3 && i6 != 4)) {
            z17 = true;
        }
        this.isScGame = z17;
        String strOptString17 = getOriginData().optString("summary");
        Intrinsics.checkNotNullExpressionValue(strOptString17, "originData.optString(APP_SUMMARY)");
        this.appDesc = strOptString17;
        this.curUniqueId = "";
    }

    public static final class Companion {
        @JvmStatic
        public final MetaInfo create(JSONObject data, String encryKey, String encryIV, int i) throws JSONException {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(encryKey, "encryKey");
            Intrinsics.checkNotNullParameter(encryIV, "encryIV");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("encryKey", encryKey);
            jSONObject.put("encryIV", encryIV);
            jSONObject.put("value", data);
            return new MetaInfo(jSONObject, i);
        }
    }
}
