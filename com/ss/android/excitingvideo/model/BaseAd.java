package com.ss.android.excitingvideo.model;

import X.AbstractC21485718w0;
import X.C02I3;
import X.C20303514Pu;
import X.C21465818sn;
import X.C21472618tt;
import X.C21485518vy;
import X.C21486918wC;
import X.C444430HOc;
import Y.ARunnableS380S0100000_44;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.utils.BDARExecutors;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.excitingvideo.model.AdMeta;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.ImageInfo;
import com.ss.android.excitingvideo.model.NativeSiteConfig;
import com.ss.android.excitingvideo.model.SdkAbTestParams;
import com.ss.android.excitingvideo.model.ShareInfo;
import com.ss.android.excitingvideo.model.WeChatMiniAppInfo;
import com.ss.android.excitingvideo.model.data.onestop.ComponentType;
import com.ss.android.excitingvideo.model.data.onestop.OneStopAdData;
import com.ss.android.excitingvideo.monitor.MonitorParams;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class BaseAd {
    public C21465818sn adExtraDataModel;
    public long adId;
    public int adLandingPageStyle;
    public ExcitingAdParamsModel adParamsModel;
    public C21485518vy adParser;
    public String appData;
    public AppDownloadInfo appDownloadInfo;
    public String appName;
    public AppPkgInfo appPkgInfo;
    public int autoOpen;
    public String avatarUrl;
    public String buttonText;
    public String cardData;
    public int disableExit;
    public String dislike;
    public int displayTime;
    public int downloadMode;
    public String downloadUrl;
    public long duration;
    public String filterWords;
    public int formCardType;
    public int formHeight;
    public String formUrl;
    public int formWidth;
    public long id;
    public ImageInfo imageInfo;
    public int imageMode;
    public int interceptFlag;
    public String label;
    public long lastTime;
    public String logExtra;
    public C20303514Pu logExtraModel;
    public String mAdChannel;
    public int mAdCount;
    public JSONObject mAdData;
    public int mAdIndex;
    public volatile JSONObject mAdJsonObject;
    public AdMeta mAdMeta;
    public ExcitingDownloadAdEventModel mDownloadEvent;
    public C21486918wC mInspireAdInfo;
    public int mInspireType;
    public String mLayoutType;
    public int mPlayOverAction;
    public SdkAbTestParams mSdkAbTestParams;
    public String mSdkExtra;
    public int mSelectDisplayType;
    public ShareInfo mShareInfo;
    public volatile JSONObject mSlimmedAdJsonObject;
    public boolean mStageRewardAd;
    public boolean mStageScoreAmountNotNull;
    public String microAppUrl;
    public int muteType;
    public String nativeSiteAdInfo;
    public NativeSiteConfig nativeSiteConfig;
    public String nativeSiteConfigInfo;
    public String openId;
    public String openUrl;
    public String packageName;
    public String phoneNumber;
    public String requestId;
    public int showClose;
    public int showCloseSeconds;
    public int showDislike;
    public int showMask;
    public String siteId;
    public List<ImageInfo> sliderImageInfoList;
    public String source;
    public String title;
    public String type;
    public boolean useGoodsDetail;
    public WeChatMiniAppInfo weChatMiniAppInfo;
    public String webTitle;
    public String webUrl;
    public int webUrlType;
    public final Object mSlimmedAdJsonObjectLock = new Object();
    public boolean mDispatchReward = true;
    public final List<String> trackUrl = new ArrayList();
    public final List<String> clickTrackUrl = new ArrayList();
    public MonitorParams mMonitorParams = new MonitorParams();
    public boolean mIsDynamicAd = false;
    public boolean useLynxDataOnly = false;
    public boolean isLocalClueAd = false;
    public int localAssetType = 0;
    public List<C02I3> openUrls = null;
    public boolean isFallbackAd = false;

    public boolean dispatchReward() {
        return this.mDispatchReward;
    }

    public long gerDuration() {
        return this.duration;
    }

    public String getAdChannel() {
        return this.mAdChannel;
    }

    public int getAdCount() {
        return this.mAdCount;
    }

    public JSONObject getAdData() {
        return this.mAdData;
    }

    public C21465818sn getAdExtraDataModel() {
        return this.adExtraDataModel;
    }

    public long getAdId() {
        return this.adId;
    }

    public int getAdIndex() {
        return this.mAdIndex;
    }

    public int getAdLandingPageStyle() {
        return this.adLandingPageStyle;
    }

    public AdMeta getAdMeta() {
        return this.mAdMeta;
    }

    public ExcitingAdParamsModel getAdParamsModel() {
        return this.adParamsModel;
    }

    public String getAppData() {
        return this.appData;
    }

    public AppDownloadInfo getAppDownloadInfo() {
        return this.appDownloadInfo;
    }

    public String getAppName() {
        return this.appName;
    }

    public AppPkgInfo getAppPkgInfo() {
        return this.appPkgInfo;
    }

    public int getAutoOpen() {
        return this.autoOpen;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public String getCardData() {
        return this.cardData;
    }

    public List<String> getClickTrackUrl() {
        return this.clickTrackUrl;
    }

    public String getDislike() {
        return this.dislike;
    }

    public int getDisplayTime() {
        return this.displayTime;
    }

    public int getDisplayType() {
        return this.imageMode;
    }

    public ExcitingDownloadAdEventModel getDownloadEvent() {
        return this.mDownloadEvent;
    }

    public int getDownloadMode() {
        return this.downloadMode;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getFilterWords() {
        return this.filterWords;
    }

    public int getFormHeight() {
        return this.formHeight;
    }

    public String getFormUrl() {
        return this.formUrl;
    }

    public int getFormWidth() {
        return this.formWidth;
    }

    public long getId() {
        return this.id;
    }

    public ImageInfo getImageInfo() {
        return this.imageInfo;
    }

    public int getImageMode() {
        return this.imageMode;
    }

    public C21486918wC getInspireAdInfo() {
        return this.mInspireAdInfo;
    }

    public int getInterceptFlag() {
        return this.interceptFlag;
    }

    public boolean getIsFallbackAd() {
        return this.isFallbackAd;
    }

    public String getLabel() {
        return this.label;
    }

    public long getLastTime() {
        return this.lastTime;
    }

    public String getLayoutType() {
        return this.mLayoutType;
    }

    public int getLocalAssetType() {
        return this.localAssetType;
    }

    public String getLogExtra() {
        return this.logExtra;
    }

    public String getMicroAppUrl() {
        return this.microAppUrl;
    }

    public MonitorParams getMonitorParams() {
        return this.mMonitorParams;
    }

    public String getNativeSiteAdInfo() {
        return this.nativeSiteAdInfo;
    }

    public NativeSiteConfig getNativeSiteConfig() {
        return this.nativeSiteConfig;
    }

    public String getNativeSiteConfigInfo() {
        return this.nativeSiteConfigInfo;
    }

    public String getOpenId() {
        return this.openId;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public List<C02I3> getOpenUrls() {
        return this.openUrls;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public int getPlayOverAction() {
        return this.mPlayOverAction;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public SdkAbTestParams getSdkAbTestParams() {
        return this.mSdkAbTestParams;
    }

    public String getSdkStyleExtra() {
        return this.mSdkExtra;
    }

    public ShareInfo getShareInfo() {
        return this.mShareInfo;
    }

    public int getShowCloseSeconds() {
        return this.showCloseSeconds;
    }

    public String getSiteId() {
        return this.siteId;
    }

    public List<ImageInfo> getSliderImageInfoList() {
        return this.sliderImageInfoList;
    }

    public String getSource() {
        return this.source;
    }

    public String getTitle() {
        return this.title;
    }

    public List<String> getTrackUrl() {
        return this.trackUrl;
    }

    public String getType() {
        return this.type;
    }

    public WeChatMiniAppInfo getWeChatMiniAppInfo() {
        return this.weChatMiniAppInfo;
    }

    public String getWebTitle() {
        return this.webTitle;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public boolean isDynamicAd() {
        return this.mIsDynamicAd;
    }

    public boolean isLocalClueAd() {
        return this.isLocalClueAd;
    }

    public boolean isUseGoodsDetail() {
        return this.useGoodsDetail;
    }

    public boolean isUseLynxDataOnly() {
        return this.useLynxDataOnly;
    }

    public boolean isH5Game() {
        if (this.webUrlType == 1) {
            return true;
        }
        return false;
    }

    public boolean isMute() {
        if (this.muteType == 1) {
            return true;
        }
        return false;
    }

    public boolean isNewForm() {
        if (this.formCardType == 1) {
            return true;
        }
        return false;
    }

    public boolean isShowClose() {
        if (this.showClose == 1) {
            return true;
        }
        return false;
    }

    public boolean isShowDislike() {
        if (this.showDislike == 1) {
            return true;
        }
        return false;
    }

    public boolean isShowMask() {
        if (this.showMask == 1) {
            return true;
        }
        return false;
    }

    public boolean enableRewardAgain() {
        C21486918wC c21486918wC = this.mInspireAdInfo;
        if (c21486918wC != null && c21486918wC.LJ() == 1) {
            return true;
        }
        return false;
    }

    public String getAdFrom() {
        MonitorParams monitorParams = this.mMonitorParams;
        if (monitorParams != null) {
            return monitorParams.getAdFrom();
        }
        return null;
    }

    public JSONObject getAdJsonObject() {
        this.mSlimmedAdJsonObject = getSlimmedAdJsonObject();
        if (this.mSlimmedAdJsonObject != null) {
            return this.mSlimmedAdJsonObject;
        }
        return this.mAdJsonObject;
    }

    public String getCoinAwardTaskKey() {
        C20303514Pu c20303514Pu = this.logExtraModel;
        if (c20303514Pu != null) {
            return c20303514Pu.LIZ();
        }
        return null;
    }

    public int getRit() {
        C20303514Pu c20303514Pu = this.logExtraModel;
        if (c20303514Pu != null) {
            return c20303514Pu.LIZJ();
        }
        return 0;
    }

    public long getSortedEcpm() {
        C20303514Pu c20303514Pu = this.logExtraModel;
        if (c20303514Pu != null) {
            return c20303514Pu.LIZIZ();
        }
        return 0L;
    }

    public boolean isAction() {
        return "action".equals(this.type);
    }

    public boolean isCounsel() {
        return "counsel".equals(this.type);
    }

    public boolean isCustomizeMask() {
        if (this.showMask == 2) {
            return true;
        }
        return false;
    }

    public boolean isDisableShowAlertDialog() {
        SdkAbTestParams sdkAbTestParams = this.mSdkAbTestParams;
        if (sdkAbTestParams != null && sdkAbTestParams.LJJIIJZLJL()) {
            return true;
        }
        return false;
    }

    public boolean isDownload() {
        return "app".equals(this.type);
    }

    public boolean isForm() {
        return "form".equals(this.type);
    }

    public boolean isImageValid() {
        ImageInfo imageInfo = this.imageInfo;
        if (imageInfo != null && !imageInfo.isValid(this.id)) {
            return false;
        }
        return true;
    }

    public boolean isNovelLynxAd() {
        return "dynamic".equals(getLayoutType());
    }

    public boolean isNovelNaAd() {
        return "native".equals(getLayoutType());
    }

    public boolean isNovelNewNaAd() {
        return "native_new".equals(getLayoutType());
    }

    public boolean isVideoLandingPageStyle() {
        if (this.mInspireType == 3) {
            return true;
        }
        return false;
    }

    public boolean isWeb() {
        return "web".equals(this.type);
    }

    public boolean isIdValid() {
        if (this.id < 0) {
            RewardLogUtils.error("广告id错误");
            return false;
        }
        return true;
    }

    public boolean isValid() {
        if (isIdValid() && isWebValid() && isAppValid() && isImageValid()) {
            return true;
        }
        return false;
    }

    public BaseAd() {
    }

    public boolean isWebValid() {
        if ("web".equals(this.type) && TextUtils.isEmpty(this.openUrl) && TextUtils.isEmpty(this.webUrl) && TextUtils.isEmpty(this.openId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.id);
            sb.append("BaseAd.isWebValid: openUrl && webUrl && openUid are all empty");
            RewardLogUtils.error(StringBuilderCache.release(sb));
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject getSlimmedAdJsonObject() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (getSdkAbTestParams() != null && getSdkAbTestParams().LJIJI() && this.mSlimmedAdJsonObject == null) {
            synchronized (this.mSlimmedAdJsonObjectLock) {
                if (this.mSlimmedAdJsonObject == null) {
                    RewardLogUtils.debug("generating mSlimmedAdJsonObject");
                    try {
                        Pattern pattern = C444430HOc.LIZ;
                        JSONObject jSONObject = this.mAdJsonObject;
                        JSONObject jSONObject2 = null;
                        if (jSONObject != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        }
                        String strLIZ = C444430HOc.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        if (strLIZ != null) {
                            jSONObject2 = new JSONObject(strLIZ);
                        }
                        this.mSlimmedAdJsonObject = jSONObject2;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.exc.mo.BaseAd", "getSlimmedAdJsonObject", "java/lang/Exception", ProfileManager.VERSION);
                        RewardLogUtils.aLogError("generate mSlimmedAdJsonObject failed", e);
                    }
                }
            }
        }
        return this.mSlimmedAdJsonObject;
    }

    public boolean isAppValid() {
        if (getSdkAbTestParams() != null && getSdkAbTestParams().LJ() && "app".equals(this.type)) {
            if (TextUtils.isEmpty(this.downloadUrl)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.id);
                sb.append(" download url is empty");
                RewardLogUtils.error(StringBuilderCache.release(sb));
                return false;
            }
            if (TextUtils.isEmpty(this.packageName)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.id);
                sb2.append(" packageName is empty");
                RewardLogUtils.error(StringBuilderCache.release(sb2));
                return false;
            }
            return true;
        }
        return true;
    }

    public void setAdChannel(String str) {
        this.mAdChannel = str;
    }

    public void setAdCount(int i) {
        this.mAdCount = i;
    }

    public void setAdExtraDataModel(C21465818sn c21465818sn) {
        this.adExtraDataModel = c21465818sn;
    }

    public void setAdIndex(int i) {
        this.mAdIndex = i;
    }

    public void setAdMeta(AdMeta adMeta) {
        this.mAdMeta = adMeta;
    }

    public void setAdParamsModel(ExcitingAdParamsModel excitingAdParamsModel) {
        this.adParamsModel = excitingAdParamsModel;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setDispatchReward(boolean z) {
        this.mDispatchReward = z;
    }

    public BaseAd setDownloadEvent(ExcitingDownloadAdEventModel excitingDownloadAdEventModel) {
        this.mDownloadEvent = excitingDownloadAdEventModel;
        return this;
    }

    public void setDownloadMode(int i) {
        this.downloadMode = i;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setInspireAdInfo(C21486918wC c21486918wC) {
        this.mInspireAdInfo = c21486918wC;
    }

    public void setLogExtra(String str) {
        this.logExtra = str;
    }

    public BaseAd setMonitorParams(MonitorParams monitorParams) {
        this.mMonitorParams = monitorParams;
        return this;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setUseLynxDataOnly(boolean z) {
        this.useLynxDataOnly = z;
    }

    public BaseAd(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.mAdJsonObject = jSONObject;
        C21485518vy c21485518vy = new C21485518vy(new C21472618tt(this.mAdJsonObject));
        this.adParser = c21485518vy;
        c21485518vy.LIZ(new AbstractC21485718w0<BaseAd>(this) { // from class: X.18w4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "ad");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC21485718w0
            public final void LIZ(C21485818w1 model) {
                AdMeta adMetaLIZIZ;
                C21486618w9 c21486618w9LIZ;
                Intrinsics.checkNotNullParameter(model, "model");
                BaseAd baseAd = (BaseAd) this.LIZ;
                baseAd.mIsDynamicAd = true;
                baseAd.mAdData = model.LIZIZ;
                C21487318wG c21487318wGLIZ = model.LIZ();
                ImageInfo imageInfo = null;
                if (c21487318wGLIZ != null) {
                    adMetaLIZIZ = c21487318wGLIZ.LIZIZ();
                } else {
                    adMetaLIZIZ = null;
                }
                baseAd.mAdMeta = adMetaLIZIZ;
                C21487318wG c21487318wGLIZ2 = model.LIZ();
                if (c21487318wGLIZ2 != null && (c21486618w9LIZ = c21487318wGLIZ2.LIZ()) != null) {
                    ((BaseAd) this.LIZ).id = c21486618w9LIZ.LJIIJ();
                    ((BaseAd) this.LIZ).adId = c21486618w9LIZ.LJJIJIL();
                    ((BaseAd) this.LIZ).source = c21486618w9LIZ.LJJII();
                    ((BaseAd) this.LIZ).logExtra = c21486618w9LIZ.LJIIZILJ();
                    ((BaseAd) this.LIZ).logExtraModel = c21486618w9LIZ.LJIILLIIL();
                    ((BaseAd) this.LIZ).title = c21486618w9LIZ.LJJIII();
                    ((BaseAd) this.LIZ).label = c21486618w9LIZ.LJJIZ();
                    ((BaseAd) this.LIZ).mSdkAbTestParams = c21486618w9LIZ.LJJI();
                    ((BaseAd) this.LIZ).buttonText = c21486618w9LIZ.LJJIJLIJ();
                    ((BaseAd) this.LIZ).appPkgInfo = c21486618w9LIZ.LIZLLL();
                    ((BaseAd) this.LIZ).appDownloadInfo = c21486618w9LIZ.LIZIZ();
                    ((BaseAd) this.LIZ).avatarUrl = c21486618w9LIZ.LJFF();
                    List<String> list = ((BaseAd) this.LIZ).trackUrl;
                    List<String> listLJJIIJ = c21486618w9LIZ.LJJIIJ();
                    if (listLJJIIJ == null) {
                        listLJJIIJ = CollectionsKt__CollectionsKt.emptyList();
                    }
                    list.addAll(listLJJIIJ);
                    List<String> list2 = ((BaseAd) this.LIZ).clickTrackUrl;
                    List<String> listLJI = c21486618w9LIZ.LJI();
                    if (listLJI == null) {
                        listLJI = CollectionsKt__CollectionsKt.emptyList();
                    }
                    list2.addAll(listLJI);
                    ((BaseAd) this.LIZ).mInspireAdInfo = c21486618w9LIZ.LJJIL();
                    ((BaseAd) this.LIZ).webUrlType = c21486618w9LIZ.LJJIJIIJIL();
                    ((BaseAd) this.LIZ).type = c21486618w9LIZ.LJJIIJZLJL();
                    ((BaseAd) this.LIZ).openUrl = c21486618w9LIZ.LJIJI();
                    ((BaseAd) this.LIZ).webUrl = c21486618w9LIZ.LJJIJIIJI();
                    ((BaseAd) this.LIZ).webTitle = c21486618w9LIZ.LJJIJ();
                    ((BaseAd) this.LIZ).microAppUrl = c21486618w9LIZ.LJIJ();
                    ((BaseAd) this.LIZ).appPkgInfo = c21486618w9LIZ.LIZLLL();
                    ((BaseAd) this.LIZ).appDownloadInfo = c21486618w9LIZ.LIZIZ();
                    ((BaseAd) this.LIZ).packageName = c21486618w9LIZ.LJIJJ();
                    ((BaseAd) this.LIZ).appName = c21486618w9LIZ.LIZJ();
                    ((BaseAd) this.LIZ).downloadUrl = c21486618w9LIZ.LJIIIZ();
                    ((BaseAd) this.LIZ).downloadMode = c21486618w9LIZ.LJIIIIZZ();
                    ((BaseAd) this.LIZ).autoOpen = c21486618w9LIZ.LJ();
                    BaseAd baseAd2 = (BaseAd) this.LIZ;
                    List<ImageInfo> listLJIIJJI = c21486618w9LIZ.LJIIJJI();
                    if (listLJIIJJI != null) {
                        imageInfo = listLJIIJJI.get(0);
                    }
                    baseAd2.imageInfo = imageInfo;
                    ((BaseAd) this.LIZ).imageMode = c21486618w9LIZ.LJIIL();
                    ((BaseAd) this.LIZ).mShareInfo = c21486618w9LIZ.LJJIFFI();
                    ((BaseAd) this.LIZ).interceptFlag = c21486618w9LIZ.LJIILIIL();
                    ((BaseAd) this.LIZ).adLandingPageStyle = c21486618w9LIZ.LIZ();
                    ((BaseAd) this.LIZ).displayTime = c21486618w9LIZ.LJII();
                    ((BaseAd) this.LIZ).mPlayOverAction = c21486618w9LIZ.LJIJJLI();
                    ((BaseAd) this.LIZ).nativeSiteAdInfo = c21486618w9LIZ.LJJJ();
                    ((BaseAd) this.LIZ).nativeSiteConfig = c21486618w9LIZ.LJJJI();
                    ((BaseAd) this.LIZ).nativeSiteConfigInfo = c21486618w9LIZ.LJJJIL();
                    ((BaseAd) this.LIZ).appData = c21486618w9LIZ.LJJIJL();
                    ((BaseAd) this.LIZ).siteId = c21486618w9LIZ.LJJJJ();
                    ((BaseAd) this.LIZ).weChatMiniAppInfo = c21486618w9LIZ.LJJJJI();
                    ((BaseAd) this.LIZ).useGoodsDetail = c21486618w9LIZ.LJJIIZ();
                    C21486918wC c21486918wCLJJIL = c21486618w9LIZ.LJJIL();
                    if (c21486918wCLJJIL != null) {
                        ((BaseAd) this.LIZ).showClose = c21486918wCLJJIL.LJII();
                        ((BaseAd) this.LIZ).showCloseSeconds = c21486918wCLJJIL.LJIIIIZZ();
                        ((BaseAd) this.LIZ).muteType = c21486918wCLJJIL.LIZJ();
                        ((BaseAd) this.LIZ).showMask = c21486918wCLJJIL.LJIIIZ();
                        ((BaseAd) this.LIZ).mInspireType = c21486918wCLJJIL.LIZIZ();
                        ((BaseAd) this.LIZ).mSelectDisplayType = c21486918wCLJJIL.LJI();
                        ((BaseAd) this.LIZ).mStageRewardAd = c21486918wCLJJIL.LJIIJ();
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC21485718w0
            public final void LIZJ(C21486718wA model) {
                String strLIZ;
                Intrinsics.checkNotNullParameter(model, "model");
                BaseAd baseAd = (BaseAd) this.LIZ;
                baseAd.mIsDynamicAd = false;
                baseAd.id = model.LJIIJ();
                ((BaseAd) this.LIZ).source = model.LJJII();
                ((BaseAd) this.LIZ).logExtra = model.LJIIZILJ();
                ((BaseAd) this.LIZ).logExtraModel = model.LJIILLIIL();
                ((BaseAd) this.LIZ).title = model.LJJIII();
                ((BaseAd) this.LIZ).showDislike = model.LJJJJZ();
                ((BaseAd) this.LIZ).mSdkAbTestParams = model.LJJI();
                ((BaseAd) this.LIZ).mSdkExtra = model.LJJJJL();
                ((BaseAd) this.LIZ).mPlayOverAction = model.LJIJJLI();
                BaseAd baseAd2 = (BaseAd) this.LIZ;
                C369301Ou c369301OuLJJJJI = model.LJJJJI();
                ImageInfo imageInfo = null;
                if (c369301OuLJJJJI != null) {
                    strLIZ = c369301OuLJJJJI.LIZ();
                } else {
                    strLIZ = null;
                }
                baseAd2.label = strLIZ;
                ((BaseAd) this.LIZ).showClose = model.LJJJJLI();
                ((BaseAd) this.LIZ).showCloseSeconds = model.LJJJJLL();
                ((BaseAd) this.LIZ).buttonText = model.LJJIJIL();
                ((BaseAd) this.LIZ).avatarUrl = model.LJFF();
                List<String> list = ((BaseAd) this.LIZ).trackUrl;
                List<String> listLJJIIJ = model.LJJIIJ();
                if (listLJJIIJ == null) {
                    listLJJIIJ = CollectionsKt__CollectionsKt.emptyList();
                }
                list.addAll(listLJJIIJ);
                List<String> list2 = ((BaseAd) this.LIZ).clickTrackUrl;
                List<String> listLJI = model.LJI();
                if (listLJI == null) {
                    listLJI = CollectionsKt__CollectionsKt.emptyList();
                }
                list2.addAll(listLJI);
                ((BaseAd) this.LIZ).type = model.LJJIIJZLJL();
                ((BaseAd) this.LIZ).openUrl = model.LJIJI();
                ((BaseAd) this.LIZ).webUrl = model.LJJIJIIJI();
                ((BaseAd) this.LIZ).webTitle = model.LJJIJ();
                ((BaseAd) this.LIZ).appPkgInfo = model.LIZLLL();
                ((BaseAd) this.LIZ).appDownloadInfo = model.LIZIZ();
                ((BaseAd) this.LIZ).packageName = model.LJIJJ();
                ((BaseAd) this.LIZ).appName = model.LIZJ();
                ((BaseAd) this.LIZ).downloadUrl = model.LJIIIZ();
                ((BaseAd) this.LIZ).downloadMode = model.LJIIIIZZ();
                ((BaseAd) this.LIZ).autoOpen = model.LJ();
                BaseAd baseAd3 = (BaseAd) this.LIZ;
                List<ImageInfo> listLJIIJJI = model.LJIIJJI();
                if (listLJIIJJI != null) {
                    imageInfo = listLJIIJJI.get(0);
                }
                baseAd3.imageInfo = imageInfo;
                ((BaseAd) this.LIZ).sliderImageInfoList = model.LJJJLIIL();
                ((BaseAd) this.LIZ).mShareInfo = model.LJJIFFI();
                ((BaseAd) this.LIZ).interceptFlag = model.LJIILIIL();
                ((BaseAd) this.LIZ).adLandingPageStyle = model.LIZ();
                ((BaseAd) this.LIZ).showMask = model.LJJJJZI();
                ((BaseAd) this.LIZ).muteType = model.LJJJJIZL();
                ((BaseAd) this.LIZ).imageMode = model.LJIIL();
                ((BaseAd) this.LIZ).phoneNumber = model.LJJJJJ();
                ((BaseAd) this.LIZ).displayTime = model.LJII();
                ((BaseAd) this.LIZ).duration = model.LJJIL();
                ((BaseAd) this.LIZ).formUrl = model.LJJJIL();
                ((BaseAd) this.LIZ).formWidth = model.LJJJJ();
                ((BaseAd) this.LIZ).formHeight = model.LJJJI();
                ((BaseAd) this.LIZ).formCardType = model.LJJJ();
                ((BaseAd) this.LIZ).cardData = model.LJJIJL();
                ((BaseAd) this.LIZ).webUrlType = model.LJJIJIIJIL();
                ((BaseAd) this.LIZ).microAppUrl = model.LJIJ();
                ((BaseAd) this.LIZ).dislike = model.LJJIJLIJ();
                ((BaseAd) this.LIZ).filterWords = model.LJJIZ();
                ((BaseAd) this.LIZ).useGoodsDetail = model.LJJIIZ();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC21485718w0
            public final void LIZIZ(C21485918w2 model) {
                Object obj;
                Object obj2;
                Object obj3;
                String appData;
                int mLinkMode;
                int mDownloadMode;
                String label;
                ImageInfo imageInfo;
                ShareInfo shareInfoLJII;
                SdkAbTestParams sdkAbTestParamsLJI;
                List<ImageInfo> listLIZ;
                int iLIZ;
                StyleTemplate styleTemplateLJFF;
                Map<String, ComponentData> componentDataMap;
                ComponentData componentData;
                Object objCreateFailure;
                StyleTemplate styleTemplateLJFF2;
                Map<String, ComponentData> componentDataMap2;
                ComponentData componentData2;
                Object objCreateFailure2;
                StyleTemplate styleTemplateLJFF3;
                Map<String, ComponentData> componentDataMap3;
                ComponentData componentData3;
                Object objCreateFailure3;
                long jLongValue;
                Intrinsics.checkNotNullParameter(model, "model");
                BaseAd baseAd = (BaseAd) this.LIZ;
                baseAd.mIsDynamicAd = true;
                baseAd.mAdData = model.LIZLLL;
                baseAd.mAdMeta = model.LIZIZ();
                OneStopAdData oneStopAdDataLIZ = model.LIZ();
                if (oneStopAdDataLIZ != null) {
                    BaseAd baseAd2 = (BaseAd) this.LIZ;
                    Long creativeId = oneStopAdDataLIZ.getCreativeId();
                    long jLongValue2 = 0;
                    if (creativeId != null) {
                        jLongValue = creativeId.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    baseAd2.id = jLongValue;
                    BaseAd baseAd3 = (BaseAd) this.LIZ;
                    Long adId = oneStopAdDataLIZ.getAdId();
                    if (adId != null) {
                        jLongValue2 = adId.longValue();
                    }
                    baseAd3.adId = jLongValue2;
                    ((BaseAd) this.LIZ).type = oneStopAdDataLIZ.getType();
                    ((BaseAd) this.LIZ).source = oneStopAdDataLIZ.getSource();
                    ((BaseAd) this.LIZ).interceptFlag = oneStopAdDataLIZ.getInterceptFlag();
                    ((BaseAd) this.LIZ).title = oneStopAdDataLIZ.getTitle();
                    ((BaseAd) this.LIZ).openUrl = oneStopAdDataLIZ.getOpenUrl();
                    ((BaseAd) this.LIZ).webUrl = oneStopAdDataLIZ.getWebUrl();
                    ((BaseAd) this.LIZ).webTitle = oneStopAdDataLIZ.getWebTitle();
                    ((BaseAd) this.LIZ).microAppUrl = oneStopAdDataLIZ.getMicroAppUrl();
                    ((BaseAd) this.LIZ).buttonText = oneStopAdDataLIZ.getButtonText();
                    ((BaseAd) this.LIZ).avatarUrl = oneStopAdDataLIZ.getAvatarUrl();
                    ((BaseAd) this.LIZ).packageName = oneStopAdDataLIZ.getPackageName();
                    ((BaseAd) this.LIZ).downloadUrl = oneStopAdDataLIZ.getDownloadUrl();
                    ((BaseAd) this.LIZ).appName = oneStopAdDataLIZ.getAppName();
                    List<String> list = ((BaseAd) this.LIZ).trackUrl;
                    Intrinsics.checkNotNullExpressionValue(list, "ad.trackUrl");
                    C19811512Wo.LIZ(oneStopAdDataLIZ.getTrackUrlList(), list);
                    List<String> list2 = ((BaseAd) this.LIZ).clickTrackUrl;
                    Intrinsics.checkNotNullExpressionValue(list2, "ad.clickTrackUrl");
                    C19811512Wo.LIZ(oneStopAdDataLIZ.getClickTrackUrlList(), list2);
                    ((BaseAd) this.LIZ).siteId = oneStopAdDataLIZ.getSiteId();
                    ((BaseAd) this.LIZ).nativeSiteAdInfo = oneStopAdDataLIZ.getNativeSiteAdInfo();
                    ((BaseAd) this.LIZ).nativeSiteConfigInfo = oneStopAdDataLIZ.getNativeSiteConfig();
                    BaseAd baseAd4 = (BaseAd) this.LIZ;
                    GsonUtil gsonUtil = GsonUtil.INSTANCE;
                    baseAd4.nativeSiteConfig = (NativeSiteConfig) GsonUtilKt.LIZ(gsonUtil.getGson(), oneStopAdDataLIZ.getNativeSiteConfig(), NativeSiteConfig.class);
                    ((BaseAd) this.LIZ).weChatMiniAppInfo = (WeChatMiniAppInfo) GsonUtilKt.LIZ(gsonUtil.getGson(), oneStopAdDataLIZ.getWcMiniAppInfo(), WeChatMiniAppInfo.class);
                    ((BaseAd) this.LIZ).useGoodsDetail = oneStopAdDataLIZ.getUseGoodsDetail();
                    ((BaseAd) this.LIZ).imageMode = oneStopAdDataLIZ.getImageMode();
                    ((BaseAd) this.LIZ).openId = oneStopAdDataLIZ.getOpenId();
                    ((BaseAd) this.LIZ).isLocalClueAd = oneStopAdDataLIZ.isLocalClueAd();
                    ((BaseAd) this.LIZ).localAssetType = oneStopAdDataLIZ.getLocalAssetType();
                    ((BaseAd) this.LIZ).openUrls = C101S.LIZ(oneStopAdDataLIZ.getOpenUrls());
                    ((BaseAd) this.LIZ).isFallbackAd = oneStopAdDataLIZ.isFallbackAd();
                }
                ((BaseAd) this.LIZ).logExtra = model.LJ();
                ((BaseAd) this.LIZ).logExtraModel = model.LIZLLL();
                ComponentType componentType = (ComponentType) C21487218wF.class.getAnnotation(ComponentType.class);
                String sdkAbtestParams = null;
                if (componentType != null && (styleTemplateLJFF3 = model.LJFF()) != null && (componentDataMap3 = styleTemplateLJFF3.getComponentDataMap()) != null && (componentData3 = componentDataMap3.get(componentType.type())) != null) {
                    if (componentData3.getDataModel() != null) {
                        Object dataModel = componentData3.getDataModel();
                        if (!(dataModel instanceof C21487218wF)) {
                            dataModel = null;
                        }
                        obj = (C21487218wF) dataModel;
                    } else {
                        try {
                            objCreateFailure3 = (InterfaceC891803Tt) new Gson().fromJson(componentData3.getData(), new TypeToken<C21487218wF>() { // from class: X.18wH
                            }.getType());
                            Result.m1866constructorimpl(objCreateFailure3);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.exc.mo.BaseAdParser", "parserOneStopAd", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure3 = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure3);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure3);
                        if (thM1869exceptionOrNullimpl != null) {
                            RewardLogUtils.error("OneStopAdModel getDecodedDataModel for " + C21487218wF.class + " error.", thM1869exceptionOrNullimpl);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure3)) {
                            objCreateFailure3 = null;
                        }
                        obj = (InterfaceC891803Tt) objCreateFailure3;
                        componentData3.setDataModel(obj);
                    }
                } else {
                    obj = null;
                }
                C21487218wF c21487218wF = (C21487218wF) obj;
                ComponentType componentType2 = (ComponentType) C21486818wB.class.getAnnotation(ComponentType.class);
                if (componentType2 != null && (styleTemplateLJFF2 = model.LJFF()) != null && (componentDataMap2 = styleTemplateLJFF2.getComponentDataMap()) != null && (componentData2 = componentDataMap2.get(componentType2.type())) != null) {
                    if (componentData2.getDataModel() != null) {
                        Object dataModel2 = componentData2.getDataModel();
                        if (!(dataModel2 instanceof C21486818wB)) {
                            dataModel2 = null;
                        }
                        obj2 = (C21486818wB) dataModel2;
                    } else {
                        try {
                            objCreateFailure2 = (InterfaceC891803Tt) new Gson().fromJson(componentData2.getData(), new TypeToken<C21486818wB>() { // from class: X.18wI
                            }.getType());
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.exc.mo.BaseAdParser", "parserOneStopAd", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                        if (thM1869exceptionOrNullimpl2 != null) {
                            RewardLogUtils.error("OneStopAdModel getDecodedDataModel for " + C21486818wB.class + " error.", thM1869exceptionOrNullimpl2);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure2)) {
                            objCreateFailure2 = null;
                        }
                        obj2 = (InterfaceC891803Tt) objCreateFailure2;
                        componentData2.setDataModel(obj2);
                    }
                } else {
                    obj2 = null;
                }
                C21486818wB c21486818wB = (C21486818wB) obj2;
                ComponentType componentType3 = (ComponentType) C21486518w8.class.getAnnotation(ComponentType.class);
                if (componentType3 != null && (styleTemplateLJFF = model.LJFF()) != null && (componentDataMap = styleTemplateLJFF.getComponentDataMap()) != null && (componentData = componentDataMap.get(componentType3.type())) != null) {
                    if (componentData.getDataModel() != null) {
                        Object dataModel3 = componentData.getDataModel();
                        if (!(dataModel3 instanceof C21486518w8)) {
                            dataModel3 = null;
                        }
                        obj3 = (C21486518w8) dataModel3;
                    } else {
                        try {
                            objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<C21486518w8>() { // from class: X.18wJ
                            }.getType());
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.exc.mo.BaseAdParser", "parserOneStopAd", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th3);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl3 = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl3 != null) {
                            RewardLogUtils.error("OneStopAdModel getDecodedDataModel for " + C21486518w8.class + " error.", thM1869exceptionOrNullimpl3);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        obj3 = (InterfaceC891803Tt) objCreateFailure;
                        componentData.setDataModel(obj3);
                    }
                } else {
                    obj3 = null;
                }
                C21486518w8 c21486518w8 = (C21486518w8) obj3;
                if (c21486818wB != null) {
                    ((BaseAd) this.LIZ).appData = c21486818wB.LIZIZ();
                    BaseAd baseAd5 = (BaseAd) this.LIZ;
                    C19587611dX c19587611dXLIZ = c21486818wB.LIZ();
                    if (c19587611dXLIZ != null) {
                        iLIZ = c19587611dXLIZ.LIZ();
                    } else {
                        iLIZ = 0;
                    }
                    baseAd5.autoOpen = iLIZ;
                    ((BaseAd) this.LIZ).appDownloadInfo = c21486818wB.LIZJ();
                    ((BaseAd) this.LIZ).appPkgInfo = c21486818wB.LIZLLL();
                    ((BaseAd) this.LIZ).downloadMode = c21486818wB.LJ();
                } else {
                    BaseAd baseAd6 = (BaseAd) this.LIZ;
                    OneStopAdData oneStopAdDataLIZ2 = model.LIZ();
                    if (oneStopAdDataLIZ2 != null) {
                        appData = oneStopAdDataLIZ2.getAppData();
                    } else {
                        appData = null;
                    }
                    baseAd6.appData = appData;
                    BaseAd baseAd7 = (BaseAd) this.LIZ;
                    OneStopAdData oneStopAdDataLIZ3 = model.LIZ();
                    if (oneStopAdDataLIZ3 != null) {
                        mLinkMode = oneStopAdDataLIZ3.getMLinkMode();
                    } else {
                        mLinkMode = 0;
                    }
                    baseAd7.autoOpen = mLinkMode;
                    BaseAd baseAd8 = (BaseAd) this.LIZ;
                    OneStopAdData oneStopAdDataLIZ4 = model.LIZ();
                    if (oneStopAdDataLIZ4 != null) {
                        mDownloadMode = oneStopAdDataLIZ4.getMDownloadMode();
                    } else {
                        mDownloadMode = 0;
                    }
                    baseAd8.downloadMode = mDownloadMode;
                }
                BaseAd baseAd9 = (BaseAd) this.LIZ;
                if (c21487218wF == null || (label = c21487218wF.LIZ()) == null) {
                    OneStopAdData oneStopAdDataLIZ5 = model.LIZ();
                    if (oneStopAdDataLIZ5 != null) {
                        label = oneStopAdDataLIZ5.getLabel();
                    } else {
                        label = null;
                    }
                }
                baseAd9.label = label;
                BaseAd baseAd10 = (BaseAd) this.LIZ;
                if (c21486518w8 != null && (listLIZ = c21486518w8.LIZ()) != null) {
                    imageInfo = listLIZ.get(0);
                } else {
                    imageInfo = null;
                }
                baseAd10.imageInfo = imageInfo;
                BaseAd baseAd11 = (BaseAd) this.LIZ;
                if (c21486518w8 != null) {
                    shareInfoLJII = c21486518w8.LJII();
                } else {
                    shareInfoLJII = null;
                }
                baseAd11.mShareInfo = shareInfoLJII;
                BaseAd baseAd12 = (BaseAd) this.LIZ;
                if (c21486518w8 == null || (sdkAbTestParamsLJI = c21486518w8.LJI()) == null) {
                    Gson gson = GsonUtil.INSTANCE.getGson();
                    OneStopAdData oneStopAdDataLIZ6 = model.LIZ();
                    if (oneStopAdDataLIZ6 != null) {
                        sdkAbtestParams = oneStopAdDataLIZ6.getSdkAbtestParams();
                    }
                    sdkAbTestParamsLJI = (SdkAbTestParams) GsonUtilKt.LIZ(gson, sdkAbtestParams, SdkAbTestParams.class);
                }
                baseAd12.mSdkAbTestParams = sdkAbTestParamsLJI;
            }
        });
        this.lastTime = System.currentTimeMillis();
        BDARExecutors.INSTANCE.background().execute(new ARunnableS380S0100000_44(this, 23));
    }
}
