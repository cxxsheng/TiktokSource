package com.bytedance.ug.sdk.luckycat.impl.manager;

import X.C0WGM;
import X.C1144150flq;
import X.C1144160flr;
import X.C1144170fls;
import X.C1146860fqD;
import X.C1150310fvm;
import X.C1150410fvw;
import X.C1150890fwi;
import X.C1151120fx5;
import X.C1155470g46;
import X.C1155580g4H;
import X.C1156380g5Z;
import X.C1156390g5a;
import X.C1156550g5q;
import X.C1157870g7y;
import X.C1158600g99;
import X.C1158610g9A;
import X.C1158720g9L;
import X.C1158730g9M;
import X.C1158740g9N;
import X.C1159000g9n;
import X.C1159030g9q;
import X.C1159200gA7;
import X.C1159220gA9;
import X.C1159230gAA;
import X.C1159240gAB;
import X.C1159250gAC;
import X.C1159260gAD;
import X.C1159330gAK;
import X.C1159410gAS;
import X.C1159440gAV;
import X.C1159450gAW;
import X.C1159550gAg;
import X.C1159560gAh;
import X.C1159730gAy;
import X.C1159740gAz;
import X.C1159770gB2;
import X.C1159810gB6;
import X.C1159820gB7;
import X.C1159830gB8;
import X.C1159990gBO;
import X.C1160350gBy;
import X.C1160410gC4;
import X.C1160420gC5;
import X.C1160430gC6;
import X.C1160600gCN;
import X.C1160620gCP;
import X.C1491605lv;
import X.C14O9;
import X.C18HA;
import X.C19843412dh;
import X.C1IF5;
import X.C602202Gj;
import X.C817630Vva;
import X.C818870Vxa;
import X.InterfaceC1095680eVf;
import X.InterfaceC1109490erw;
import X.InterfaceC1144120fln;
import X.InterfaceC1144180flt;
import X.InterfaceC1144190flu;
import X.InterfaceC1144200flv;
import X.InterfaceC1144290fm4;
import X.InterfaceC1145480fnz;
import X.InterfaceC1151290fxM;
import X.InterfaceC1151340fxR;
import X.InterfaceC1151450fxc;
import X.InterfaceC1156120g59;
import X.InterfaceC1156830g6I;
import X.InterfaceC1156970g6W;
import X.InterfaceC1156980g6X;
import X.InterfaceC1157000g6Z;
import X.InterfaceC1157120g6l;
import X.InterfaceC1157920g83;
import X.InterfaceC1158620g9B;
import X.InterfaceC1158630g9C;
import X.InterfaceC1158640g9D;
import X.InterfaceC1158650g9E;
import X.InterfaceC1158690g9I;
import X.InterfaceC1158710g9K;
import X.InterfaceC1158750g9O;
import X.InterfaceC1158760g9P;
import X.InterfaceC1159280gAF;
import X.InterfaceC1159290gAG;
import X.InterfaceC1159350gAM;
import X.InterfaceC1159380gAP;
import X.InterfaceC1159390gAQ;
import X.InterfaceC1159400gAR;
import X.InterfaceC1159510gAc;
import X.InterfaceC1159520gAd;
import X.InterfaceC1159530gAe;
import X.InterfaceC1159600gAl;
import X.InterfaceC1159610gAm;
import X.InterfaceC1159620gAn;
import X.InterfaceC1159630gAo;
import X.InterfaceC1159670gAs;
import X.InterfaceC1159850gBA;
import X.InterfaceC1159860gBB;
import X.InterfaceC1159870gBC;
import X.InterfaceC1159890gBE;
import X.InterfaceC1159920gBH;
import X.InterfaceC1159930gBI;
import X.InterfaceC1159940gBJ;
import X.InterfaceC1160020gBR;
import X.InterfaceC1160030gBS;
import X.InterfaceC1160040gBT;
import X.InterfaceC1160050gBU;
import X.InterfaceC1160070gBW;
import X.InterfaceC1160120gBb;
import X.InterfaceC1160130gBc;
import X.InterfaceC1160140gBd;
import X.InterfaceC1160150gBe;
import X.InterfaceC1160160gBf;
import X.InterfaceC1160170gBg;
import X.InterfaceC1160180gBh;
import X.InterfaceC1160190gBi;
import X.InterfaceC1160200gBj;
import X.InterfaceC1160210gBk;
import X.InterfaceC1160220gBl;
import X.InterfaceC1160230gBm;
import X.InterfaceC1160240gBn;
import X.InterfaceC1160250gBo;
import X.InterfaceC1160260gBp;
import X.InterfaceC1160310gBu;
import X.InterfaceC1160900gCr;
import X.InterfaceC1525430pgo;
import X.InterfaceC1550930qLw;
import X.InterfaceC1566080qkN;
import X.InterfaceC21308518Ki;
import X.InterfaceC2251311CxK;
import X.InterfaceC2251321CxL;
import X.InterfaceC824670WGo;
import X.InterfaceC968180bC1;
import X.RunnableC1159760gB1;
import X.RunnableC436210Gwq;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.sdk.xbridge.cn.runtime.model.SettingKeyEntry;
import com.bytedance.sdk.xbridge.cn.runtime.model.SettingValueEntry;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.ug.sdk.luckycat.api.depend.Dependency;
import com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig;
import com.bytedance.ug.sdk.luckycat.debug.api.IDebugAPI;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;
import com.bytedance.ug.sdk.luckycat.impl.model.PluginState;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogTagHeaderConfig;
import com.bytedance.ug.sdk.luckydog.service.DeviceUtils;
import com.bytedance.ug.sdk.luckydog.service.ILuckyCatReportADLogResultCallback;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback;
import com.bytedance.ug.sdk.luckydog.service.ISaveBitmapCallBack;
import com.bytedance.ug.sdk.luckydog.service.model.LuckyCatXReportADLogParams;
import com.bytedance.ug.sdk.luckyhost.api.depend.ILuckyHostBridgeConfig;
import com.bytedance.ug.sdk.service.IUgService;
import com.bytedance.ug.sdk.service.UgServiceListener;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class LuckyCatConfigManager {
    public InterfaceC1159870gBC luckyMemoryCollectConfig;
    public InterfaceC1159610gAm mADConfig;
    public InterfaceC1158640g9D mAccountConfig;
    public InterfaceC1566080qkN mAdTrackConfig;
    public InterfaceC1156120g59 mAppConfig;
    public InterfaceC1159380gAP mAppDownloadConfig;
    public C1158610g9A mAppExtraConfig;
    public int mAppId;
    public Application mApplication;
    public InterfaceC1159630gAo mAuthConfig;
    public InterfaceC1159860gBB mBulletConfig;
    public InterfaceC21308518Ki mCalendarManager;
    public InterfaceC1160160gBf mChooseMediaConfig;
    public InterfaceC1160170gBg mClipboardConfig;
    public InterfaceC1151450fxc mContactsConfig;
    public Context mContext;
    public InterfaceC1159390gAQ mDebugConfig;
    public InterfaceC1160200gBj mDeviceConfig;
    public boolean mEnableLynxTab;
    public Map<Dependency, InterfaceC1159850gBA> mEnvWaitListeners;
    public InterfaceC1159290gAG mEventConfig;
    public InterfaceC1160220gBl mExtensionConfig;
    public InterfaceC1158710g9K mGeckoConfig;
    public boolean mHasReadLynxTabSwitch;
    public InterfaceC1160230gBm mI18nConfig;
    public InterfaceC1160190gBi mILuckyCatWebInjectDataConfig;
    public boolean mIsBoe;
    public volatile boolean mIsDebug;
    public boolean mIsPPE;
    public InterfaceC1160240gBn mJsBridgeConfig;
    public InterfaceC1151340fxR mListenConfig;
    public InterfaceC1159890gBE mLottieConfig;
    public InterfaceC1160030gBS mLuckyCatAdInitConfig;
    public InterfaceC1109490erw mLuckyCatAppendSchemaParamsConfig;
    public InterfaceC1095680eVf mLuckyCatLynxInjectDataConfig;
    public InterfaceC1160040gBT mLuckyCatSecConfig;
    public InterfaceC1160050gBU mLuckyCatSecLinkConfigure;
    public InterfaceC1160180gBh mLuckyCatShowActivityAdConfig;
    public InterfaceC1158690g9I mLynxConfig;
    public InterfaceC1160120gBb mNetworkConfig;
    public InterfaceC1160130gBc mPadAdapterConfig;
    public InterfaceC1160140gBd mPageVisibleConfig;
    public InterfaceC1158750g9O mPedometerConfig;
    public InterfaceC1159280gAF mPermissionConfig;
    public InterfaceC1159510gAc mPrefetchConfig;
    public InterfaceC1159520gAd mQrScanConfig;
    public InterfaceC1159620gAn mRedDotConfig;
    public InterfaceC1160150gBe mSchemaConfig;
    public InterfaceC968180bC1 mSettingConfig;
    public InterfaceC1158760g9P mShareConfig;
    public int mStatusBarHeight;
    public ILuckyCatUIConfig mUIConfig;
    public InterfaceC1159600gAl mUseHostXElement;
    public InterfaceC1158620g9B mWebLifeCycleConfig;
    public InterfaceC1160210gBk mXBridgeConfig;

    public void activate(String str, int i) {
    }

    public boolean enablePassPageVisibleParams() {
        return false;
    }

    public int getBottomTabHeight() {
        return 0;
    }

    public InterfaceC1160160gBf getChooseMediaConfig() {
        return null;
    }

    public Locale getLocale() {
        return null;
    }

    public InterfaceC1151340fxR getLuckyCatListenConfig() {
        return null;
    }

    public InterfaceC1160180gBh getLuckyCatShowActivityAdConfig() {
        return null;
    }

    public int getLuckyCatVersionCode() {
        return 890100;
    }

    public String getLuckyCatVersionName() {
        return "8.87.0-rc.5";
    }

    public int getTopTabHeight() {
        return 0;
    }

    public int getVersionCode() {
        return 1;
    }

    public String getVersionName() {
        return "1.0";
    }

    public Map<String, String> getWebInjectData(String str) {
        return null;
    }

    public boolean interceptProxySchema(C817630Vva c817630Vva) {
        return false;
    }

    public void syncTime(String str) {
    }

    public static LuckyCatConfigManager getInstance() {
        return C1159440gAV.LIZ;
    }

    public InterfaceC1566080qkN getAdTrackConfig() {
        return this.mAdTrackConfig;
    }

    public C1158610g9A getAppExtraConfig() {
        return this.mAppExtraConfig;
    }

    public Application getApplication() {
        return this.mApplication;
    }

    public InterfaceC21308518Ki getCalendarManager() {
        return this.mCalendarManager;
    }

    public InterfaceC1160030gBS getCheckAndInitConfig() {
        return this.mLuckyCatAdInitConfig;
    }

    public InterfaceC1151450fxc getContactsConfig() {
        return this.mContactsConfig;
    }

    public InterfaceC1159290gAG getEventConfig() {
        return this.mEventConfig;
    }

    public InterfaceC1160050gBU getSecLinkConfigure() {
        return this.mLuckyCatSecLinkConfigure;
    }

    public InterfaceC968180bC1 getSettingConfig() {
        return this.mSettingConfig;
    }

    public boolean isBoe() {
        return this.mIsBoe;
    }

    public boolean isDebug() {
        return this.mIsDebug;
    }

    public boolean isPPE() {
        return this.mIsPPE;
    }

    public LuckyCatConfigManager() {
    }

    public Context getAppContext() {
        Context context = this.mContext;
        if (context != null) {
            return context;
        }
        return this.mApplication;
    }

    public Float getPadRatio() {
        return Float.valueOf(0.47368422f);
    }

    public Map<String, Object> getPassPageVisibleParams() {
        return new HashMap();
    }

    public void initPedometer() {
        initPedometer(null);
    }

    public boolean isConfigPreFetch() {
        if (this.mPrefetchConfig != null) {
            return true;
        }
        return false;
    }

    public void startMemoryCollect() {
        InterfaceC1159870gBC interfaceC1159870gBC = this.luckyMemoryCollectConfig;
        if (interfaceC1159870gBC != null) {
            interfaceC1159870gBC.LIZ();
        }
    }

    public void stopMemoryCollect() {
        InterfaceC1159870gBC interfaceC1159870gBC = this.luckyMemoryCollectConfig;
        if (interfaceC1159870gBC != null) {
            interfaceC1159870gBC.LIZIZ();
        }
    }

    public AdWebViewDownloadManager createWebAppDownloadManager() {
        InterfaceC1159380gAP interfaceC1159380gAP = this.mAppDownloadConfig;
        if (interfaceC1159380gAP != null) {
            return interfaceC1159380gAP.LIZIZ();
        }
        return null;
    }

    public boolean enableHybridMonitor() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            return c1158610g9A.LJIJ;
        }
        return true;
    }

    public boolean enableJSBCheckSafeHost() {
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 != null) {
            ((C1158730g9M) interfaceC1156120g59).LIZ();
        }
        return false;
    }

    public boolean enableMultiAk() {
        InterfaceC1158710g9K interfaceC1158710g9K = this.mGeckoConfig;
        if (interfaceC1158710g9K != null) {
            interfaceC1158710g9K.LIZJ();
            return true;
        }
        return false;
    }

    public Map<String, String> getAk2FileDirMap() {
        InterfaceC1158710g9K interfaceC1158710g9K = this.mGeckoConfig;
        if (interfaceC1158710g9K != null) {
            return interfaceC1158710g9K.getAk2FileDirMap();
        }
        return null;
    }

    public C1156550g5q getAppInfo() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            return c1158610g9A.LJIJJLI;
        }
        return null;
    }

    public String getAvatarURL() {
        InterfaceC1158640g9D interfaceC1158640g9D = this.mAccountConfig;
        if (interfaceC1158640g9D != null) {
            return interfaceC1158640g9D.getAvatarURL();
        }
        return "";
    }

    public String getBoundPhone() {
        InterfaceC1158640g9D interfaceC1158640g9D = this.mAccountConfig;
        if (interfaceC1158640g9D != null) {
            return interfaceC1158640g9D.getBoundPhone();
        }
        return "";
    }

    public JSONObject getCurAppStatus() {
        InterfaceC1158650g9E interfaceC1158650g9E;
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 == null || (interfaceC1158650g9E = ((C1158730g9M) interfaceC1156120g59).LIZIZ) == null) {
            return null;
        }
        return interfaceC1158650g9E.LJ();
    }

    public String getGeckoPpeEnv() {
        InterfaceC1159390gAQ interfaceC1159390gAQ = this.mDebugConfig;
        if (interfaceC1159390gAQ != null) {
            interfaceC1159390gAQ.getGeckoPpeEnv();
        }
        return "";
    }

    public JSONArray getInvitationCodeRules() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            return c1158610g9A.LJIILLIIL;
        }
        return new JSONArray();
    }

    public String getLynxTabTaskUrl() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            return c1158610g9A.LIZ;
        }
        return null;
    }

    public float getMainDynamicDS() {
        InterfaceC1159350gAM interfaceC1159350gAM;
        InterfaceC1160200gBj interfaceC1160200gBj = this.mDeviceConfig;
        if (interfaceC1160200gBj == null || (interfaceC1159350gAM = ((C1159250gAC) interfaceC1160200gBj).LIZ) == null) {
            return 0.0f;
        }
        return interfaceC1159350gAM.LIZJ();
    }

    public float getMemoryDynamicDS() {
        InterfaceC1159350gAM interfaceC1159350gAM;
        InterfaceC1160200gBj interfaceC1160200gBj = this.mDeviceConfig;
        if (interfaceC1160200gBj == null || (interfaceC1159350gAM = ((C1159250gAC) interfaceC1160200gBj).LIZ) == null) {
            return 0.0f;
        }
        return interfaceC1159350gAM.LIZIZ();
    }

    public String getMonitorHost() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            return c1158610g9A.LJJIIJ;
        }
        return "";
    }

    public String getNickname() {
        InterfaceC1158640g9D interfaceC1158640g9D = this.mAccountConfig;
        if (interfaceC1158640g9D != null) {
            return interfaceC1158640g9D.getNickname();
        }
        return "";
    }

    public PluginState getPluginState() {
        InterfaceC1158690g9I interfaceC1158690g9I = this.mLynxConfig;
        if (interfaceC1158690g9I != null) {
            return interfaceC1158690g9I.LIZJ();
        }
        return null;
    }

    public String getPpeEnv() {
        InterfaceC1159390gAQ interfaceC1159390gAQ = this.mDebugConfig;
        if (interfaceC1159390gAQ != null) {
            interfaceC1159390gAQ.getPpeEnv();
        }
        return "";
    }

    public List<String> getPrefetchConfigs() {
        InterfaceC1158690g9I interfaceC1158690g9I = this.mLynxConfig;
        if (interfaceC1158690g9I == null) {
            return null;
        }
        return interfaceC1158690g9I.LJII();
    }

    public Map<String, String> getPrefix2AKMap() {
        InterfaceC1158710g9K interfaceC1158710g9K = this.mGeckoConfig;
        if (interfaceC1158710g9K != null) {
            return interfaceC1158710g9K.getPrefix2AKMap();
        }
        return null;
    }

    public int getRenderProcessGoneMode() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            return c1158610g9A.LJIJI;
        }
        return 0;
    }

    public int getSSLErrorHandleMode() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            return c1158610g9A.LJIIZILJ;
        }
        return 0;
    }

    public List<String> getSafeHostList() {
        InterfaceC1158630g9C interfaceC1158630g9C;
        InterfaceC1160120gBb interfaceC1160120gBb = this.mNetworkConfig;
        if (interfaceC1160120gBb == null || (interfaceC1158630g9C = ((C1159000g9n) interfaceC1160120gBb).LIZ) == null) {
            return null;
        }
        return interfaceC1158630g9C.getSafeHostList();
    }

    public String getSecUid() {
        InterfaceC1158640g9D interfaceC1158640g9D = this.mAccountConfig;
        if (interfaceC1158640g9D != null) {
            return interfaceC1158640g9D.getSecUid();
        }
        return "";
    }

    public String getShortId() {
        InterfaceC1158640g9D interfaceC1158640g9D = this.mAccountConfig;
        if (interfaceC1158640g9D != null) {
            return interfaceC1158640g9D.getShortId();
        }
        return "";
    }

    public int getStatusBarHeight() {
        int i = this.mStatusBarHeight;
        if (i > 0) {
            return i;
        }
        int iLIZ = C19843412dh.LIZ(this.mContext, false);
        this.mStatusBarHeight = iLIZ;
        return iLIZ;
    }

    public String getUniqueID() {
        InterfaceC1158640g9D interfaceC1158640g9D = this.mAccountConfig;
        if (interfaceC1158640g9D != null) {
            return interfaceC1158640g9D.getUniqueID();
        }
        return "";
    }

    public List<String> getUseHostXElements() {
        InterfaceC1159600gAl interfaceC1159600gAl = this.mUseHostXElement;
        if (interfaceC1159600gAl != null) {
            return interfaceC1159600gAl.LIZ();
        }
        return null;
    }

    public String getUserId() {
        InterfaceC1158640g9D interfaceC1158640g9D = this.mAccountConfig;
        if (interfaceC1158640g9D != null) {
            return interfaceC1158640g9D.getUserId();
        }
        return "";
    }

    public boolean isAutoDownloadAppInMarket() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            c1158610g9A.getClass();
        }
        return false;
    }

    public boolean isBaseMode() {
        InterfaceC1158650g9E interfaceC1158650g9E;
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 == null || (interfaceC1158650g9E = ((C1158730g9M) interfaceC1156120g59).LIZIZ) == null) {
            return false;
        }
        return interfaceC1158650g9E.isBasicMode();
    }

    public boolean isBulletInit() {
        InterfaceC1159860gBB interfaceC1159860gBB = this.mBulletConfig;
        if (interfaceC1159860gBB == null) {
            return false;
        }
        return interfaceC1159860gBB.isBulletInit();
    }

    public boolean isDisable() {
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 != null) {
            ((C1158730g9M) interfaceC1156120g59).LIZ();
        }
        return false;
    }

    public boolean isEnableInviteCodeRules() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            c1158610g9A.getClass();
            return false;
        }
        return false;
    }

    public boolean isEnableLoadingDialogDataByPopupGet() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            return c1158610g9A.LJJIJL;
        }
        return false;
    }

    public boolean isEnableTTLiteInviteCodeRecognitionDialog() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            c1158610g9A.getClass();
            return false;
        }
        return false;
    }

    public boolean isFoldDevice() {
        InterfaceC1159350gAM interfaceC1159350gAM;
        InterfaceC1160200gBj interfaceC1160200gBj = this.mDeviceConfig;
        if (interfaceC1160200gBj == null || (interfaceC1159350gAM = ((C1159250gAC) interfaceC1160200gBj).LIZ) == null) {
            return false;
        }
        return interfaceC1159350gAM.isFold();
    }

    public boolean isHideContainerLoadingView() {
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 != null) {
            ((C1158730g9M) interfaceC1156120g59).LIZ();
        }
        return false;
    }

    public boolean isLynxInited() {
        InterfaceC1158690g9I interfaceC1158690g9I = this.mLynxConfig;
        if (interfaceC1158690g9I != null) {
            return interfaceC1158690g9I.LJ();
        }
        return false;
    }

    public boolean isNeedShowLynxPluginErrorView() {
        InterfaceC1158690g9I interfaceC1158690g9I = this.mLynxConfig;
        if (interfaceC1158690g9I != null) {
            interfaceC1158690g9I.LIZ();
            return true;
        }
        return false;
    }

    public boolean isNightMode() {
        InterfaceC1158650g9E interfaceC1158650g9E;
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 == null || (interfaceC1158650g9E = ((C1158730g9M) interfaceC1156120g59).LIZIZ) == null) {
            return false;
        }
        return interfaceC1158650g9E.isNightMode();
    }

    public boolean isOverSea() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            return c1158610g9A.LJJIIJZLJL;
        }
        return false;
    }

    public boolean isPadDevice() {
        InterfaceC1159350gAM interfaceC1159350gAM;
        InterfaceC1160200gBj interfaceC1160200gBj = this.mDeviceConfig;
        if (interfaceC1160200gBj == null || (interfaceC1159350gAM = ((C1159250gAC) interfaceC1160200gBj).LIZ) == null) {
            return false;
        }
        return interfaceC1159350gAM.isPad();
    }

    public boolean isPageUrlAppendSlash() {
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 == null) {
            return false;
        }
        ((C1158730g9M) interfaceC1156120g59).LIZ();
        return false;
    }

    public boolean isTeenMode() {
        InterfaceC1158650g9E interfaceC1158650g9E;
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 == null || (interfaceC1158650g9E = ((C1158730g9M) interfaceC1156120g59).LIZIZ) == null) {
            return false;
        }
        return interfaceC1158650g9E.isTeenMode();
    }

    public void tryInitBullet() {
        InterfaceC1159860gBB interfaceC1159860gBB = this.mBulletConfig;
        if (interfaceC1159860gBB == null) {
            return;
        }
        interfaceC1159860gBB.tryInitBullet();
    }

    public void tryInitLynxAsync() {
        InterfaceC1158690g9I interfaceC1158690g9I = this.mLynxConfig;
        if (interfaceC1158690g9I instanceof InterfaceC1159940gBJ) {
            ((InterfaceC1159940gBJ) interfaceC1158690g9I).LIZLLL();
        }
    }

    public boolean enableDogSettingsManagerOptimize() {
        boolean z;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            z = c1158610g9A.LJJIJIIJI;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable dog settings manager optimize: ");
        sb.append(z);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb));
        return z;
    }

    public boolean enableLuckyCatLynxTab() {
        if (this.mHasReadLynxTabSwitch) {
            return this.mEnableLynxTab;
        }
        InterfaceC1158690g9I interfaceC1158690g9I = this.mLynxConfig;
        if (interfaceC1158690g9I != null) {
            interfaceC1158690g9I.LIZIZ();
            this.mEnableLynxTab = true;
        }
        this.mHasReadLynxTabSwitch = true;
        return this.mEnableLynxTab;
    }

    public boolean enableTabPageRelease() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A == null) {
            return true;
        }
        boolean z = c1158610g9A.LJJIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable tab page release : ");
        sb.append(z);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb));
        return z;
    }

    public JSONObject getCalendarReminderConfig() {
        JSONObject jSONObject;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            jSONObject = c1158610g9A.LJII;
        } else {
            jSONObject = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calendarReminderConfig:");
        sb.append(jSONObject);
        StringBuilderCache.release(sb);
        return jSONObject;
    }

    public String getCurrentTelcomCarrier() {
        InterfaceC1158650g9E interfaceC1158650g9E;
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 == null || (interfaceC1158650g9E = ((C1158730g9M) interfaceC1156120g59).LIZIZ) == null) {
            return "";
        }
        return interfaceC1158650g9E.getCurrentTelcomCarrier();
    }

    public String getDeviceId() {
        InterfaceC1158650g9E interfaceC1158650g9E;
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 == null || (interfaceC1158650g9E = ((C1158730g9M) interfaceC1156120g59).LIZIZ) == null) {
            return "";
        }
        return interfaceC1158650g9E.getDeviceId();
    }

    public String getDeviceUniqueId() {
        InterfaceC1159350gAM interfaceC1159350gAM;
        String strLIZ;
        InterfaceC1160200gBj interfaceC1160200gBj = this.mDeviceConfig;
        if (interfaceC1160200gBj == null || (interfaceC1159350gAM = ((C1159250gAC) interfaceC1160200gBj).LIZ) == null || (strLIZ = interfaceC1159350gAM.LIZ()) == null) {
            return "";
        }
        return strLIZ;
    }

    public String getHost() {
        InterfaceC1160120gBb interfaceC1160120gBb = this.mNetworkConfig;
        if (interfaceC1160120gBb == null) {
            return "";
        }
        InterfaceC1158630g9C interfaceC1158630g9C = ((C1159000g9n) interfaceC1160120gBb).LIZ;
        if (interfaceC1158630g9C != null) {
            interfaceC1158630g9C.getHost();
            return "https://aweme.snssdk.com";
        }
        return null;
    }

    public String getInitSettingUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getUrlPrefix());
        sb.append("widget/kvs");
        return StringBuilderCache.release(sb);
    }

    public String getInstallId() {
        InterfaceC1158650g9E interfaceC1158650g9E;
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 == null || (interfaceC1158650g9E = ((C1158730g9M) interfaceC1156120g59).LIZIZ) == null) {
            return "";
        }
        return interfaceC1158650g9E.getInstallId();
    }

    public String getInvitationCodeFromApk() {
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 != null && ((C1158730g9M) interfaceC1156120g59).LIZ() != null) {
            return null;
        }
        return "";
    }

    public String getLanguage() {
        InterfaceC1158650g9E interfaceC1158650g9E;
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 != null && (interfaceC1158650g9E = ((C1158730g9M) interfaceC1156120g59).LIZIZ) != null) {
            interfaceC1158650g9E.getLanguage();
            return "zh";
        }
        return "";
    }

    public String getPageUrlConfigUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getUrlPrefix());
        sb.append("gecko/get_gecko_conf");
        return StringBuilderCache.release(sb);
    }

    public String getPopUpUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getUrlPrefix());
        sb.append("popup/get");
        return StringBuilderCache.release(sb);
    }

    public String getProfitRemindPath() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getProfitRemindPath:");
        sb.append("popup/mentor_notify");
        StringBuilderCache.release(sb);
        return "popup/mentor_notify";
    }

    public String getProfitRemindUrl() {
        String profitRemindPath = getProfitRemindPath();
        if (TextUtils.isEmpty(profitRemindPath)) {
            profitRemindPath = "popup/mentor_notify";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getUrlPrefix());
        sb.append(profitRemindPath);
        return StringBuilderCache.release(sb);
    }

    public String getRedDotPath() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRedDotPath:");
        sb.append("widget/entry");
        StringBuilderCache.release(sb);
        return "widget/entry";
    }

    public String getRedDotUrl() {
        String redDotPath = getRedDotPath();
        if (TextUtils.isEmpty(redDotPath)) {
            redDotPath = "widget/entry";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getUrlPrefix());
        sb.append(redDotPath);
        return StringBuilderCache.release(sb);
    }

    public Class<?> getRedPacketActivity() {
        Class<?> redPacketActivity;
        ILuckyCatUIConfig iLuckyCatUIConfig = this.mUIConfig;
        if (iLuckyCatUIConfig != null && (redPacketActivity = iLuckyCatUIConfig.getRedPacketActivity()) != null) {
            return redPacketActivity;
        }
        ILuckyCatUIConfig iLuckyCatUIConfigLIZ = C1159030g9q.LIZ();
        if (iLuckyCatUIConfigLIZ != null) {
            return iLuckyCatUIConfigLIZ.getRedPacketActivity();
        }
        return null;
    }

    public String getRedPacketConfirmUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getUrlPrefix());
        sb.append("task/done/redpack");
        return StringBuilderCache.release(sb);
    }

    public JSONObject getRedPacketDetailErrorMsgs() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            c1158610g9A.getClass();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRedPacketDetailErrorMsgs:");
        sb.append((Object) null);
        StringBuilderCache.release(sb);
        return null;
    }

    public JSONArray getRedPacketDetailHasReceivedErrorCodes() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            c1158610g9A.getClass();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRedPacketDetailHasReceivedErrorCodes:");
        sb.append((Object) null);
        StringBuilderCache.release(sb);
        return null;
    }

    public String getRedPacketUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getUrlPrefix());
        sb.append("task/luck_draw");
        return StringBuilderCache.release(sb);
    }

    public String getTaskAwardUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getUrlPrefix());
        sb.append("task/done/");
        return StringBuilderCache.release(sb);
    }

    public String getTaskListUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getUrlPrefix());
        sb.append("task/list");
        return StringBuilderCache.release(sb);
    }

    public int getTimerTaskOnceTaskTime() {
        int i;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            i = c1158610g9A.LJIIIIZZ;
        } else {
            i = 20000;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("timerTaskOnceTaskTime:");
        sb.append(i);
        StringBuilderCache.release(sb);
        return i;
    }

    public long getTimerTaskSchedulePeriod() {
        long j;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            j = c1158610g9A.LJIIIZ;
        } else {
            j = 50;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("timerTaskSchedulePeriod:");
        sb.append(j);
        StringBuilderCache.release(sb);
        return j;
    }

    public int getTodayFakeSteps() {
        InterfaceC1159670gAs interfaceC1159670gAs;
        if (isEnablePedometer()) {
            C1158740g9N c1158740g9N = C1159560gAh.LIZ;
            if (!c1158740g9N.LJ || (interfaceC1159670gAs = c1158740g9N.LIZJ) == null) {
                return -1;
            }
            return interfaceC1159670gAs.LIZJ();
        }
        InterfaceC1158750g9O interfaceC1158750g9O = this.mPedometerConfig;
        if (interfaceC1158750g9O == null) {
            return -1;
        }
        return interfaceC1158750g9O.LIZJ();
    }

    public int getTodaySteps() {
        InterfaceC1159670gAs interfaceC1159670gAs;
        if (isEnablePedometer()) {
            C1158740g9N c1158740g9N = C1159560gAh.LIZ;
            if (!c1158740g9N.LJ || (interfaceC1159670gAs = c1158740g9N.LIZJ) == null) {
                return -1;
            }
            return interfaceC1159670gAs.LIZ();
        }
        InterfaceC1158750g9O interfaceC1158750g9O = this.mPedometerConfig;
        if (interfaceC1158750g9O == null) {
            return -1;
        }
        return interfaceC1158750g9O.LIZ();
    }

    public String getUserInfoUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getUrlPrefix());
        sb.append("user/info");
        return StringBuilderCache.release(sb);
    }

    public int getWebViewTabDetectBlankTime() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webviewTabDetectBlankTime:");
        sb.append(5);
        StringBuilderCache.release(sb);
        return 5;
    }

    public int getWebViewTextZoom() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webviewTextZoom:");
        sb.append(-1);
        StringBuilderCache.release(sb);
        return -1;
    }

    public int getWebViewTimeOut() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webviewTimeOut:");
        sb.append(10);
        StringBuilderCache.release(sb);
        return 10;
    }

    public boolean isBigRedPacketDependDid() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isBigRedPacketDependDid:");
        sb.append(true);
        StringBuilderCache.release(sb);
        return true;
    }

    public boolean isBigRedPacketDependIid() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            c1158610g9A.getClass();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isBigRedPacketDependIid:");
        sb.append(false);
        StringBuilderCache.release(sb);
        return false;
    }

    public boolean isEnableClipboardOutside() {
        boolean z;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            z = c1158610g9A.LJIILJJIL;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnableClipboardOutside:");
        sb.append(z);
        StringBuilderCache.release(sb);
        return z;
    }

    public boolean isEnableClipboardOutsideReadInviteCode() {
        boolean z;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            z = c1158610g9A.LJIILL;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnableClipboardOutsideReadInviteCode:");
        sb.append(z);
        StringBuilderCache.release(sb);
        return z;
    }

    public boolean isEnableClipboardRead() {
        boolean z;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            z = c1158610g9A.LJIILIIL;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnableClipboardRead:");
        sb.append(z);
        StringBuilderCache.release(sb);
        return z;
    }

    public boolean isEnableClipboardWrite() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnableClipboardWrite:");
        sb.append(true);
        StringBuilderCache.release(sb);
        return true;
    }

    public boolean isEnableJsBridgeCompileOptimize() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            c1158610g9A.getClass();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnableClipboardOutside:");
        sb.append(false);
        StringBuilderCache.release(sb);
        return false;
    }

    public boolean isEnableKvsInitSettings() {
        boolean z;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            z = c1158610g9A.LJJIIZI;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnableKvsInitSettings:");
        sb.append(z);
        StringBuilderCache.release(sb);
        return z;
    }

    public boolean isEnableShowWebViewLoading() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnableShowWebViewLoading:");
        sb.append(true);
        StringBuilderCache.release(sb);
        return true;
    }

    public boolean isForbidLoadXBridge() {
        boolean z;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            z = c1158610g9A.LJJIJ;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isForbidLoadXBridge:");
        sb.append(z);
        StringBuilderCache.release(sb);
        return z;
    }

    public boolean isForceDependBigRedPacketData() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isForceDependBigRedPacketData:");
        sb.append(true);
        StringBuilderCache.release(sb);
        return true;
    }

    public boolean isLogin() {
        InterfaceC1158640g9D interfaceC1158640g9D = this.mAccountConfig;
        if (interfaceC1158640g9D != null) {
            return interfaceC1158640g9D.isLogin();
        }
        C1160410gC4.LIZJ("LuckyCatConfigManager", "cannot get login status");
        return false;
    }

    public boolean isPedometerSDKInit() {
        if (isEnablePedometer()) {
            return true;
        }
        InterfaceC1158750g9O interfaceC1158750g9O = this.mPedometerConfig;
        if (interfaceC1158750g9O != null) {
            return interfaceC1158750g9O.isInit();
        }
        return false;
    }

    public boolean isShowRedPacket() {
        boolean z;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            z = c1158610g9A.LJIIJJI;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isShowRedPacket:");
        sb.append(z);
        StringBuilderCache.release(sb);
        return z;
    }

    public boolean isUpdateSettingWhenAccountRefresh() {
        C1158610g9A c1158610g9ALIZ;
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 != null && (c1158610g9ALIZ = ((C1158730g9M) interfaceC1156120g59).LIZ()) != null) {
            return c1158610g9ALIZ.LJIJJ;
        }
        return false;
    }

    public boolean isUseSwipeOverlay() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            c1158610g9A.getClass();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isUseSwipeOverlay:");
        sb.append(false);
        StringBuilderCache.release(sb);
        return false;
    }

    public void secReport() {
        if (this.mLuckyCatSecConfig != null) {
            C1160410gC4.LIZJ("LuckyCatConfigManager", "secReport");
            this.mLuckyCatSecConfig.LIZ();
        }
    }

    public int getAppId() {
        InterfaceC1158650g9E interfaceC1158650g9E;
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 != null && (interfaceC1158650g9E = ((C1158730g9M) interfaceC1156120g59).LIZIZ) != null && interfaceC1158650g9E.getAppId() > 0) {
            InterfaceC1158650g9E interfaceC1158650g9E2 = ((C1158730g9M) this.mAppConfig).LIZIZ;
            if (interfaceC1158650g9E2 == null) {
                return 0;
            }
            return interfaceC1158650g9E2.getAppId();
        }
        return this.mAppId;
    }

    public String getPageUrlPrefix() {
        String strRelease;
        String str;
        if (this.mNetworkConfig != null) {
            StringBuilder sb = StringBuilderCache.get();
            InterfaceC1158630g9C interfaceC1158630g9C = ((C1159000g9n) this.mNetworkConfig).LIZ;
            String str2 = null;
            if (interfaceC1158630g9C != null) {
                interfaceC1158630g9C.getHost();
                str = "https://aweme.snssdk.com";
            } else {
                str = null;
            }
            sb.append(str);
            sb.append("/");
            InterfaceC1158630g9C interfaceC1158630g9C2 = ((C1159000g9n) this.mNetworkConfig).LIZ;
            if (interfaceC1158630g9C2 != null) {
                interfaceC1158630g9C2.LIZLLL();
                str2 = "luckycat/aweme_fission";
            }
            sb.append(str2);
            sb.append("/");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        return C602202Gj.LJFF(strRelease);
    }

    public String getRedPacketDialogDefaultData() {
        String str;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            str = c1158610g9A.LJFF;
        } else {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRedPacketDialogDefaultData:");
        sb.append(str);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getRedPacketDialogDefaultData:");
        sb2.append(str);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb2));
        return str;
    }

    public String getUrlRequestVersion() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            c1158610g9A.getClass();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getUrlRequestVersion:");
        sb.append("v1");
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getUrlRequestVersion:");
        sb2.append("v1");
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb2));
        return "v1";
    }

    public boolean isEnableFission() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnableFission:");
        sb.append(false);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isEnableFission:");
        sb2.append(false);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb2));
        return false;
    }

    public boolean isEnablePedometer() {
        boolean z;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            z = c1158610g9A.LIZLLL;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnablePedometer:");
        sb.append(z);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isEnablePedometer:");
        sb2.append(z);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb2));
        return z;
    }

    public boolean isEnablePopUpDialog() {
        boolean z;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            z = c1158610g9A.LIZIZ;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnablePopUpDialog:");
        sb.append(z);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isEnablePopUpDialog:");
        sb2.append(z);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb2));
        return z;
    }

    public boolean isEnableProfitRemindDialog() {
        boolean z;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            z = c1158610g9A.LIZJ;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnableProfitRemindDialog:");
        sb.append(z);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isEnableProfitRemindDialog:");
        sb2.append(z);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb2));
        return z;
    }

    public boolean isEnableRedDot() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnableRedDot:");
        sb.append(false);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isEnableRedDot:");
        sb2.append(false);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb2));
        return false;
    }

    public boolean isEnableWebViewTimeOut() {
        boolean z;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            z = c1158610g9A.LJI;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnableWebViewTimeOut:");
        sb.append(z);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isEnableWebViewTimeOut:");
        sb2.append(z);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb2));
        return z;
    }

    public boolean isPedometerSupportXiaomi() {
        boolean z;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            z = c1158610g9A.LJIIL;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPedometerSupportXiaomi:");
        sb.append(z);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isPedometerSupportXiaomi:");
        sb2.append(z);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb2));
        return z;
    }

    public boolean isWebViewPreCreate() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            c1158610g9A.getClass();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isWebViewPreCreate:");
        sb.append(false);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isWebViewPreCreate:");
        sb2.append(false);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb2));
        return false;
    }

    public boolean sendEventBigRedPacketData() {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            c1158610g9A.getClass();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSendOldEventData:");
        sb.append(true);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isSendOldEventData:");
        sb2.append(true);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb2));
        return true;
    }

    public void stopStepMonitor() {
        if (isEnablePedometer()) {
            C1158740g9N c1158740g9N = C1159560gAh.LIZ;
            if (c1158740g9N.LJ) {
                if (c1158740g9N.LIZ != null) {
                    C1159810gB6.LIZ.LJ = null;
                }
                C1159550gAg.LIZ.onAppLogEvent("ug_sdk_pedometer_stop_monitor_event", new JSONObject());
                C1159200gA7.LIZ("PedometerManager", "stop_monitor_event");
                return;
            }
            return;
        }
        InterfaceC1158750g9O interfaceC1158750g9O = this.mPedometerConfig;
        if (interfaceC1158750g9O != null) {
            interfaceC1158750g9O.LJIIZILJ();
        }
    }

    public String getTaskTabUrl() throws JSONException {
        String str;
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            c1158610g9A.getClass();
            str = "";
        } else {
            str = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTaskTabUrl");
        sb.append(str);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getTaskTabUrl");
        sb2.append(str);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb2));
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strAddCommonParams = addCommonParams(new StringBuilder(C602202Gj.LJFF(str)).toString(), true);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("wrapTaskTabUrl");
        sb3.append(str);
        StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("wrapTaskTabUrl");
        sb4.append(str);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb4));
        return strAddCommonParams;
    }

    public String getUrlPrefix() {
        String strRelease;
        String str;
        if (this.mNetworkConfig != null) {
            StringBuilder sb = StringBuilderCache.get();
            InterfaceC1158630g9C interfaceC1158630g9C = ((C1159000g9n) this.mNetworkConfig).LIZ;
            String str2 = null;
            if (interfaceC1158630g9C != null) {
                interfaceC1158630g9C.getHost();
                str = "https://aweme.snssdk.com";
            } else {
                str = null;
            }
            sb.append(str);
            sb.append("/");
            InterfaceC1158630g9C interfaceC1158630g9C2 = ((C1159000g9n) this.mNetworkConfig).LIZ;
            if (interfaceC1158630g9C2 != null) {
                interfaceC1158630g9C2.getUrlPrefix();
                str2 = "luckycat/aweme";
            }
            sb.append(str2);
            sb.append("/");
            sb.append(getUrlRequestVersion());
            sb.append("/");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        return C602202Gj.LJFF(strRelease);
    }

    public boolean isSupportPedometer() {
        if (isEnablePedometer()) {
            C1158740g9N c1158740g9N = C1159560gAh.LIZ;
            if (!c1158740g9N.LJ) {
                C1160430gC6.LIZIZ("not_init", false);
                C1159200gA7.LIZ("PedometerManager", "is support: false, not init");
                return false;
            }
            InterfaceC1159670gAs interfaceC1159670gAs = c1158740g9N.LIZJ;
            if (interfaceC1159670gAs == null) {
                C1160430gC6.LIZIZ("real_pedometer_null", false);
                C1159200gA7.LIZ("PedometerManager", "is support: false, real_pedometer_null");
                return false;
            }
            boolean zIsSupport = interfaceC1159670gAs.isSupport();
            if (!zIsSupport) {
                return C1160350gBy.LIZ(c1158740g9N.LIZLLL).LIZ.getBoolean("key_sensor_is_support", false);
            }
            return zIsSupport;
        }
        InterfaceC1158750g9O interfaceC1158750g9O = this.mPedometerConfig;
        if (interfaceC1158750g9O == null) {
            return false;
        }
        return interfaceC1158750g9O.isSupport();
    }

    public void setBoe(boolean z) {
        this.mIsBoe = z;
    }

    public void setDebug(boolean z) {
        this.mIsDebug = z;
    }

    public void authWechat(InterfaceC1159920gBH interfaceC1159920gBH) {
        InterfaceC1159630gAo interfaceC1159630gAo = this.mAuthConfig;
        if (interfaceC1159630gAo != null) {
            interfaceC1159630gAo.LIZ();
        }
    }

    public void bindLarkSSO(InterfaceC2251311CxK interfaceC2251311CxK) {
        InterfaceC1158640g9D interfaceC1158640g9D = this.mAccountConfig;
        if (interfaceC1158640g9D != null) {
            interfaceC1158640g9D.LIZJ(interfaceC2251311CxK);
        }
    }

    public void downloadLuckyGeckoResource(String str) {
        InterfaceC1158710g9K interfaceC1158710g9K = this.mGeckoConfig;
        if (interfaceC1158710g9K != null) {
            interfaceC1158710g9K.LIZLLL(str);
        }
    }

    public void handleViewCreate(WebView webView) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.handleViewCreate(webView);
        }
    }

    public void initHybirdSdk(Application application) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.LJFF(application);
        }
    }

    public void initSecLink(Context context) {
        InterfaceC1160050gBU interfaceC1160050gBU = this.mLuckyCatSecLinkConfigure;
        if (interfaceC1160050gBU != null) {
            interfaceC1160050gBU.LIZ(context);
        }
    }

    public void onLynxViewCreated(Object obj) {
        InterfaceC1158690g9I interfaceC1158690g9I = this.mLynxConfig;
        if (interfaceC1158690g9I != null) {
            interfaceC1158690g9I.onLynxViewCreated(obj);
        }
    }

    public void onSettingUpdate(String str) {
        InterfaceC968180bC1 interfaceC968180bC1 = this.mSettingConfig;
        if (interfaceC968180bC1 != null) {
            interfaceC968180bC1.LIZ(str);
        }
    }

    public void setGeckoPpeEnv(String str) {
        InterfaceC1159390gAQ interfaceC1159390gAQ = this.mDebugConfig;
        if (interfaceC1159390gAQ != null) {
            interfaceC1159390gAQ.setGeckoPpeEnv(str);
        }
    }

    public void setLynxTabTaskUrl(String str) {
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A != null) {
            c1158610g9A.LIZ = str;
        }
    }

    public void setPpeEnv(String str) {
        InterfaceC1159390gAQ interfaceC1159390gAQ = this.mDebugConfig;
        if (interfaceC1159390gAQ != null) {
            interfaceC1159390gAQ.setPpeEnv(str);
        }
    }

    public InterfaceC1151290fxM createAppDownloadManager(InterfaceC1525430pgo interfaceC1525430pgo) {
        InterfaceC1159380gAP interfaceC1159380gAP = this.mAppDownloadConfig;
        if (interfaceC1159380gAP != null) {
            return interfaceC1159380gAP.LIZ(interfaceC1525430pgo);
        }
        return null;
    }

    public InterfaceC1156830g6I getErrorView(Context context) {
        InterfaceC1156830g6I errorView;
        ILuckyCatUIConfig iLuckyCatUIConfig = this.mUIConfig;
        if (iLuckyCatUIConfig == null || (errorView = iLuckyCatUIConfig.getErrorView(context)) == null) {
            return new C1491605lv(context);
        }
        return errorView;
    }

    public InterfaceC1157120g6l getLuckyCatLottieAnimationView(Context context) {
        InterfaceC1159890gBE interfaceC1159890gBE = this.mLottieConfig;
        if (interfaceC1159890gBE != null) {
            return interfaceC1159890gBE.LIZ(context);
        }
        return null;
    }

    public Map<String, Object> getLynxInjectData(String str) {
        InterfaceC1095680eVf interfaceC1095680eVf = this.mLuckyCatLynxInjectDataConfig;
        if (interfaceC1095680eVf != null) {
            return interfaceC1095680eVf.getInjectData(str);
        }
        return null;
    }

    public InterfaceC1156980g6X getPluginErrorView(Context context) {
        InterfaceC1158690g9I interfaceC1158690g9I = this.mLynxConfig;
        if (interfaceC1158690g9I != null && context != null) {
            interfaceC1158690g9I.LJFF(context);
        }
        return null;
    }

    public List<SettingValueEntry> getSettings(List<SettingKeyEntry> list) {
        InterfaceC968180bC1 interfaceC968180bC1 = this.mSettingConfig;
        if (interfaceC968180bC1 != null) {
            return interfaceC968180bC1.getSettings();
        }
        return null;
    }

    public void register(Application application) {
        this.mApplication = application;
        this.mContext = application.getApplicationContext();
    }

    public boolean showDialog(C1144170fls c1144170fls) {
        ILuckyCatUIConfig iLuckyCatUIConfig = this.mUIConfig;
        if (iLuckyCatUIConfig != null) {
            return iLuckyCatUIConfig.showDialog(c1144170fls);
        }
        return false;
    }

    public InterfaceC1157000g6Z createEnvListener(Dependency dependency) {
        InterfaceC1159850gBA interfaceC1159850gBA;
        Map<Dependency, InterfaceC1159850gBA> map = this.mEnvWaitListeners;
        if (map != null && (interfaceC1159850gBA = map.get(dependency)) != null) {
            interfaceC1159850gBA.create();
        }
        return null;
    }

    public InterfaceC1144180flt getBigRedPacket(Activity activity) {
        ILuckyCatUIConfig iLuckyCatUIConfig = this.mUIConfig;
        if (iLuckyCatUIConfig != null) {
            iLuckyCatUIConfig.getRedPacketDialog(activity);
        }
        ILuckyCatUIConfig iLuckyCatUIConfigLIZ = C1159030g9q.LIZ();
        if (iLuckyCatUIConfigLIZ != null) {
            iLuckyCatUIConfigLIZ.getRedPacketDialog(activity);
        }
        return null;
    }

    public C0WGM getInviteCodeDialog(Activity activity) {
        C0WGM inviteCodeDialog;
        ILuckyCatUIConfig iLuckyCatUIConfig = this.mUIConfig;
        if (iLuckyCatUIConfig != null && (inviteCodeDialog = iLuckyCatUIConfig.getInviteCodeDialog(activity)) != null) {
            return inviteCodeDialog;
        }
        ILuckyCatUIConfig iLuckyCatUIConfigLIZ = C1159030g9q.LIZ();
        if (iLuckyCatUIConfigLIZ != null) {
            return iLuckyCatUIConfigLIZ.getInviteCodeDialog(activity);
        }
        return null;
    }

    public InterfaceC1144190flu getInviteCodeRecognitionDialog(Activity activity) {
        ILuckyCatUIConfig iLuckyCatUIConfig = this.mUIConfig;
        if (iLuckyCatUIConfig != null) {
            iLuckyCatUIConfig.getInviteCodeRecognitionDialog(activity);
        }
        ILuckyCatUIConfig iLuckyCatUIConfigLIZ = C1159030g9q.LIZ();
        if (iLuckyCatUIConfigLIZ != null) {
            iLuckyCatUIConfigLIZ.getInviteCodeRecognitionDialog(activity);
        }
        return null;
    }

    public InterfaceC824670WGo getPopUpInfoDialog(Activity activity) {
        InterfaceC824670WGo popUpDialog;
        ILuckyCatUIConfig iLuckyCatUIConfig = this.mUIConfig;
        if (iLuckyCatUIConfig != null && (popUpDialog = iLuckyCatUIConfig.getPopUpDialog(activity)) != null) {
            return popUpDialog;
        }
        ILuckyCatUIConfig iLuckyCatUIConfigLIZ = C1159030g9q.LIZ();
        if (iLuckyCatUIConfigLIZ != null) {
            return iLuckyCatUIConfigLIZ.getPopUpDialog(activity);
        }
        return null;
    }

    public InterfaceC1144290fm4 getProfitRemindDialog(Activity activity) {
        InterfaceC1144290fm4 profitRemindDialog;
        ILuckyCatUIConfig iLuckyCatUIConfig = this.mUIConfig;
        if (iLuckyCatUIConfig != null && (profitRemindDialog = iLuckyCatUIConfig.getProfitRemindDialog(activity)) != null) {
            return profitRemindDialog;
        }
        ILuckyCatUIConfig iLuckyCatUIConfigLIZ = C1159030g9q.LIZ();
        if (iLuckyCatUIConfigLIZ != null) {
            return iLuckyCatUIConfigLIZ.getProfitRemindDialog(activity);
        }
        return null;
    }

    public Pair<String, String> getRequestTagHeader(boolean z) {
        ILuckyDogTagHeaderConfig iLuckyDogTagHeaderConfig;
        InterfaceC1160120gBb interfaceC1160120gBb = this.mNetworkConfig;
        if (interfaceC1160120gBb == null || (iLuckyDogTagHeaderConfig = ((C1159000g9n) interfaceC1160120gBb).LIZIZ) == null) {
            return null;
        }
        return iLuckyDogTagHeaderConfig.getRequestTagHeader(z);
    }

    public void preFetch(String str) {
        if (this.mPrefetchConfig != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("schema prefetch ");
            sb.append(str);
            C1159330gAK.LIZJ("prefetch_config", StringBuilderCache.release(sb));
            this.mPrefetchConfig.LIZIZ(str);
        }
    }

    private boolean checkEnableBulletContainerByAppExtraConfig(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isUseBulletContainerBySettings path : ");
        sb.append(str);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            C1160410gC4.LIZJ("LuckyCatConfigManager", "path is null, disable bullet container");
            return false;
        }
        C1158610g9A c1158610g9A = this.mAppExtraConfig;
        if (c1158610g9A == null) {
            C1160410gC4.LIZJ("LuckyCatConfigManager", "extra config is null, disable bullet container");
            return false;
        }
        c1158610g9A.getClass();
        C1160410gC4.LIZJ("LuckyCatConfigManager", "useBulletContainerPathList is null or size 0, disable bullet");
        return false;
    }

    private boolean checkEnableBulletContainerByPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Object objLJIIJ = C818870Vxa.LIZ.LJIIJ("container_config", "bullet_container_path");
        if (objLJIIJ instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) objLJIIJ;
            if (jSONArray != null && jSONArray.length() != 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (str.equals(jSONArray.optString(i))) {
                        return true;
                    }
                }
            }
            return false;
        }
        return checkEnableBulletContainerByAppExtraConfig(str);
    }

    private boolean isEnableBulletContainerFromSchema(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (Integer.parseInt(Uri.parse(str).getQueryParameter("use_bullet_container")) != 1) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.LuckyCatConfigManager", "isEnableBulletContainerFromSchema", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public String appendCustomUserAgent(String str) {
        if (this.mAppExtraConfig != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            this.mAppExtraConfig.getClass();
            sb.append("");
            str = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("appendCustomUserAgent:");
        sb2.append(str);
        StringBuilderCache.release(sb2);
        return str;
    }

    public Map<String, String> getAppendSchemaParams(String str) {
        if (this.mLuckyCatAppendSchemaParamsConfig != null) {
            LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
            luckyCatSettingsManger.getClass();
            Object objLJIIJ = luckyCatSettingsManger.LJIIJ("container_config", "enable_add_schema_params_by_host");
            if (!(objLJIIJ instanceof Boolean) || ((Boolean) objLJIIJ).booleanValue()) {
                return this.mLuckyCatAppendSchemaParamsConfig.getAppendSchemaParams();
            }
            return null;
        }
        return null;
    }

    public String getDidOrCacheDid(Context context) {
        String deviceId;
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 != null) {
            InterfaceC1158650g9E interfaceC1158650g9E = ((C1158730g9M) interfaceC1156120g59).LIZIZ;
            if (interfaceC1158650g9E != null) {
                deviceId = interfaceC1158650g9E.getDeviceId();
            } else {
                deviceId = "";
            }
        } else {
            deviceId = null;
        }
        if (TextUtils.isEmpty(deviceId)) {
            return C1150310fvm.LIZIZ(context, "luckycat_product_configs.prefs").LIZJ("cache_did", null);
        }
        return deviceId;
    }

    public List<Class<? extends XBridgeMethod>> getRegisteredXBridge(boolean z) {
        InterfaceC1160210gBk interfaceC1160210gBk = this.mXBridgeConfig;
        if (interfaceC1160210gBk != null) {
            C1159260gAD c1159260gAD = (C1159260gAD) interfaceC1160210gBk;
            ArrayList arrayList = new ArrayList();
            ILuckyHostBridgeConfig iLuckyHostBridgeConfig = c1159260gAD.LIZ;
            if (iLuckyHostBridgeConfig != null && iLuckyHostBridgeConfig.getXBridge() != null) {
                arrayList.addAll(c1159260gAD.LIZ.getXBridge());
            }
            if (LuckyDogSDK.getXBridge() != null) {
                arrayList.addAll(LuckyDogSDK.getXBridge());
            }
            return arrayList;
        }
        return null;
    }

    public void setAppId(String str) {
        if (this.mAppId <= 0 && !TextUtils.isEmpty(str)) {
            try {
                this.mAppId = Integer.parseInt(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.LuckyCatConfigManager", "setAppId", "java/lang/Throwable", ProfileManager.VERSION);
                th.getLocalizedMessage();
            }
        }
    }

    public boolean enableBulletContainer(String str) {
        Uri uri;
        C1158610g9A c1158610g9A;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (getInstance().getAppExtraConfig() != null) {
            getInstance().getAppExtraConfig().getClass();
        }
        if (getInstance().isDebug() && (c1158610g9A = this.mAppExtraConfig) != null) {
            c1158610g9A.getClass();
        }
        if (isEnableBulletContainerFromSchema(str)) {
            return true;
        }
        String strLJFF = C1155470g46.LJFF(str);
        if (TextUtils.isEmpty(strLJFF) || (uri = Uri.parse(strLJFF)) == null) {
            return false;
        }
        String path = uri.getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        boolean zCheckEnableBulletContainerByPath = checkEnableBulletContainerByPath(path);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("path : ");
        sb.append(path);
        sb.append(" enable bullet container : ");
        sb.append(zCheckEnableBulletContainerByPath);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb));
        return zCheckEnableBulletContainerByPath;
    }

    public boolean enableBulletContainerForTab(final String str) {
        if (TextUtils.isEmpty(str)) {
            C1160410gC4.LIZJ("LuckyCatConfigManager", "enable bullet, return default value");
            return true;
        }
        if (isEnableBulletContainerFromSchema(str)) {
            C1160410gC4.LIZJ("LuckyCatConfigManager", "enable bullet from schema");
            return true;
        }
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService == null) {
            C1160410gC4.LIZJ("LuckyCatConfigManager", "enable bullet container switch from cache");
            UgServiceMgr.addListener(ILuckyDogService.class, new UgServiceListener<ILuckyDogService>() { // from class: X.0g4f
                @Override // com.bytedance.ug.sdk.service.UgServiceListener
                public final void serviceChange(Class cls, IUgService iUgService) {
                    ILuckyDogService iLuckyDogService2 = (ILuckyDogService) iUgService;
                    if (iLuckyDogService2 != null) {
                        boolean zEnableBulletContainer = iLuckyDogService2.enableBulletContainer(str);
                        C1150310fvm.LIZ().LJII("bullet_container_settings_switch", zEnableBulletContainer);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("luckydog service callback success enableBullet = ");
                        sb.append(zEnableBulletContainer);
                        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb));
                    }
                }
            });
            boolean zLIZLLL = C1150310fvm.LIZ().LIZLLL("bullet_container_settings_switch", Boolean.TRUE);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("luckydog service is null get AB switch from cache enable: ");
            sb.append(zLIZLLL);
            C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb));
            return zLIZLLL;
        }
        boolean zEnableBulletContainer = iLuckyDogService.enableBulletContainer(str);
        C1150310fvm.LIZ().LJII("bullet_container_settings_switch", zEnableBulletContainer);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bullet container switch from settings: ");
        sb2.append(zEnableBulletContainer);
        C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb2));
        return zEnableBulletContainer;
    }

    public boolean enableUseXBridge3(String str) {
        JSONArray jSONArray;
        if (TextUtils.isEmpty(str)) {
            C1160410gC4.LIZJ("LuckyCatConfigManager", "path is null");
            return false;
        }
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "use_xbridge3");
        if ((objLJIIJ instanceof Boolean) && ((Boolean) objLJIIJ).booleanValue()) {
            luckyCatSettingsManger.getClass();
            Object objLJIIJ2 = luckyCatSettingsManger.LJIIJ("common", "use_xbridge3_path");
            if ((objLJIIJ2 instanceof JSONArray) && (jSONArray = (JSONArray) objLJIIJ2) != null && jSONArray.length() > 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (str.equals(jSONArray.optString(i))) {
                        return true;
                    }
                }
                return false;
            }
            C1160410gC4.LIZJ("LuckyCatConfigManager", "use xbridge3 path is empty");
            return false;
        }
        C1160410gC4.LIZJ("LuckyCatConfigManager", "enable use xbridge3.0 : settings disable");
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0g9H] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0gAu] */
    public void startStepMonitor(final InterfaceC1160070gBW interfaceC1160070gBW) {
        if (isEnablePedometer()) {
            final ?? r4 = new InterfaceC1160020gBR() { // from class: X.0gAu
                @Override // X.InterfaceC1160020gBR
                public final void LIZ(int i) {
                    InterfaceC1160070gBW interfaceC1160070gBW2 = interfaceC1160070gBW;
                    if (interfaceC1160070gBW2 != null) {
                        interfaceC1160070gBW2.LIZ(i);
                    }
                }
            };
            C1158740g9N c1158740g9N = C1159560gAh.LIZ;
            if (c1158740g9N.LJ) {
                final C1160620gCP c1160620gCP = c1158740g9N.LIZ;
                if (c1160620gCP != null) {
                    final ?? r2 = new InterfaceC1160020gBR() { // from class: X.0g9H
                        public final /* synthetic */ C1158740g9N LIZIZ = C1159560gAh.LIZ;

                        @Override // X.InterfaceC1160020gBR
                        public final void LIZ(int i) {
                            InterfaceC1159670gAs interfaceC1159670gAs = this.LIZIZ.LIZJ;
                            if (!(interfaceC1159670gAs instanceof C1160620gCP)) {
                                i = interfaceC1159670gAs.LIZ();
                            }
                            r4.LIZ(i);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("current :");
                            sb.append(i);
                            StringBuilderCache.release(sb);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("current :");
                            sb2.append(i);
                            C1159200gA7.LIZ("pedometer", StringBuilderCache.release(sb2));
                        }
                    };
                    C1159810gB6.LIZ.LJ = new C1159410gAS(c1160620gCP, r2);
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "SystemPedometer_startStepMonitor");
                    transmitHandler.post(new Runnable() { // from class: X.0gAH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1160020gBR interfaceC1160020gBR = r2;
                            if (interfaceC1160020gBR != null) {
                                interfaceC1160020gBR.LIZ(c1160620gCP.LIZ());
                            }
                        }
                    });
                }
                C1159550gAg.LIZ.onAppLogEvent("ug_sdk_pedometer_start_monitor_event", new JSONObject());
                C1159200gA7.LIZ("PedometerManager", "start_monitor_event");
                return;
            }
            return;
        }
        InterfaceC1158750g9O interfaceC1158750g9O = this.mPedometerConfig;
        if (interfaceC1158750g9O != null) {
            interfaceC1158750g9O.LJII(interfaceC1160070gBW);
        }
    }

    public boolean useBulletPrefetch(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        if (uri.getBooleanQueryParameter("disable_prefetch", false)) {
            C1160410gC4.LIZJ("LuckyCatConfigManager", "disable prefetch, disable bullet prefetch");
            return false;
        }
        Object objLJIIJJI = C818870Vxa.LIZ.LJIIJJI("prefetch_config");
        if ((objLJIIJJI instanceof JSONObject) && !((JSONObject) objLJIIJJI).optBoolean("global_enable_prefetch", true)) {
            C1160410gC4.LIZJ("LuckyCatConfigManager", "disable prefetch from settings");
            return false;
        }
        if (uri.getBooleanQueryParameter("use_bullet_prefetch", false)) {
            C1160410gC4.LIZJ("LuckyCatConfigManager", "use bullet prefetch from schema");
            return true;
        }
        String strLJFF = C1155470g46.LJFF(str);
        if (TextUtils.isEmpty(strLJFF)) {
            C1160410gC4.LIZJ("LuckyCatConfigManager", "disable bullet prefetch from url");
            return false;
        }
        if (TextUtils.isEmpty(Uri.parse(strLJFF).getPath())) {
            C1160410gC4.LIZJ("LuckyCatConfigManager", "path is null, disable bullet prefetch");
            return false;
        }
        if (this.mAppExtraConfig == null) {
            C1160410gC4.LIZJ("LuckyCatConfigManager", "extra config is null, disable bullet prefetch");
            return false;
        }
        C1160410gC4.LIZJ("LuckyCatConfigManager", "useBulletPrefetchPathList is null or size 0, disable bullet prefetch");
        return false;
    }

    public void initPedometer(InterfaceC1160900gCr interfaceC1160900gCr) {
        C1160420gC5 c1160420gC5;
        int iLIZ;
        if (isEnablePedometer()) {
            C1159450gAW c1159450gAW = new C1159450gAW();
            InterfaceC1160260gBp interfaceC1160260gBp = new InterfaceC1160260gBp() { // from class: X.0gBL
            };
            C1159220gA9 c1159220gA9 = c1159450gAW.LIZ;
            c1159220gA9.LIZ = interfaceC1160260gBp;
            c1159220gA9.LIZIZ = new InterfaceC1159530gAe() { // from class: X.0gA6
                @Override // X.InterfaceC1159530gAe
                public void onMonitorEvent(C1160270gBq c1160270gBq) {
                }

                @Override // X.InterfaceC1159530gAe
                public void onAppLogEvent(String str, JSONObject jSONObject) {
                    C1156380g5Z.onAppLogEvent(str, jSONObject);
                }

                @Override // X.InterfaceC1159530gAe
                public void onALogEvent(int i, String str, String str2) {
                    LuckyCatConfigManager.getInstance().onALogEvent(i, str, str2);
                }
            };
            c1159220gA9.LIZJ = new InterfaceC1160250gBo() { // from class: X.0gBK
            };
            getInstance().isDebug();
            C1159220gA9 c1159220gA92 = c1159450gAW.LIZ;
            c1159220gA92.getClass();
            Context context = this.mContext;
            C1158740g9N c1158740g9N = C1159560gAh.LIZ;
            if (!c1158740g9N.LJ) {
                c1158740g9N.LIZLLL = context.getApplicationContext();
                C1158720g9L c1158720g9L = C1159550gAg.LIZ;
                context.getApplicationContext();
                c1158720g9L.LIZ = c1159220gA92.LIZ;
                c1158720g9L.LIZIZ = c1159220gA92.LIZIZ;
                c1158720g9L.LIZJ = c1159220gA92.LIZJ;
                C1160620gCP c1160620gCP = C1159820gB7.LIZ;
                c1158740g9N.LIZ = c1160620gCP;
                C1159200gA7.LIZ("LuckyCatPedometerSystemPedometer", "init_start");
                c1160620gCP.LJIIIIZZ = context;
                c1160620gCP.LIZ = C1160350gBy.LIZ(context.getApplicationContext());
                C1159200gA7.LIZ("LuckyCatPedometerSystemPedometer", "init_start_modify_time");
                C1159740gAz c1159740gAz = C1159730gAy.LIZ;
                C1160600gCN c1160600gCN = new C1160600gCN(c1160620gCP, context);
                C1159200gA7.LIZ("LuckyCatPedometerSystemPedometer", "init_start_modify_time_call");
                if (c1158720g9L.LIZ != null) {
                    RunnableC436210Gwq.a.submit(new RunnableC1159760gB1(new C1159770gB2(c1160600gCN)));
                } else {
                    c1159740gAz.LIZJ = System.currentTimeMillis();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("current time:");
                    sb.append(String.valueOf(c1159740gAz.LIZJ));
                    StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("current time:");
                    sb2.append(String.valueOf(c1159740gAz.LIZJ));
                    C1159200gA7.LIZ("Pedometer: ", StringBuilderCache.release(sb2));
                    c1159740gAz.LIZIZ = SystemClock.elapsedRealtime();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("mResponseTimeStamp time:");
                    sb3.append(c1159740gAz.LIZIZ);
                    StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("mResponseTimeStamp time:");
                    sb4.append(c1159740gAz.LIZIZ);
                    C1159200gA7.LIZ("Pedometer: ", StringBuilderCache.release(sb4));
                    c1159740gAz.LIZ = true;
                    c1160600gCN.LIZ();
                }
                String lowerCase = Build.BRAND.toLowerCase();
                lowerCase.getClass();
                if (!lowerCase.equals("xiaomi")) {
                    c1160420gC5 = null;
                } else {
                    c1160420gC5 = C1159830gB8.LIZ;
                }
                c1158740g9N.LIZIZ = c1160420gC5;
                if (c1160420gC5 != null) {
                    c1160420gC5.LIZJ = context;
                    try {
                        Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(context.getClassLoader(), "miui.util.FeatureParser").getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
                        declaredMethod.setAccessible(true);
                        boolean zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{"support_steps_provider", Boolean.FALSE})).booleanValue();
                        c1160420gC5.LIZ = zBooleanValue;
                        if (zBooleanValue) {
                            c1160420gC5.LIZIZ = "success";
                        } else {
                            c1160420gC5.LIZIZ = "invoke_error";
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.pedometer.im.man.XiaomiPedometer", "in", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(", SDK#isDeviceSupported");
                        sb5.append(th.getMessage());
                        C1159200gA7.LIZ("XiaomiPedometer", StringBuilderCache.release(sb5));
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("error_xiaomi_");
                        sb6.append(th.getMessage());
                        c1160420gC5.LIZIZ = StringBuilderCache.release(sb6);
                    }
                }
                c1158740g9N.LIZJ = c1158740g9N.LIZ;
                if (c1158740g9N.LIZIZ != null && (c1158720g9L.LIZJ == null || getInstance().isPedometerSupportXiaomi())) {
                    C1160420gC5 c1160420gC52 = c1158740g9N.LIZIZ;
                    if ((c1160420gC52 instanceof C1160420gC5) && (iLIZ = c1160420gC52.LIZ()) >= 0 && iLIZ != 0 && iLIZ < 100000) {
                        c1158740g9N.LIZJ = c1158740g9N.LIZIZ;
                    }
                }
                c1158740g9N.LJ = true;
                c1158720g9L.onAppLogEvent("ug_sdk_pedometer_init", new JSONObject());
                C1159200gA7.LIZ("PedometerManager", "init");
                return;
            }
            return;
        }
        InterfaceC1158750g9O interfaceC1158750g9O = this.mPedometerConfig;
        if (interfaceC1158750g9O != null && !interfaceC1158750g9O.isInit()) {
            this.mPedometerConfig.LJIIL(interfaceC1160900gCr);
        }
    }

    public void authAlipay(String str, InterfaceC1159920gBH interfaceC1159920gBH) {
        InterfaceC1159630gAo interfaceC1159630gAo = this.mAuthConfig;
        if (interfaceC1159630gAo != null) {
            interfaceC1159630gAo.LIZIZ(str, interfaceC1159920gBH);
        }
    }

    public void cacheSavedAlbumImage(String str, String str2) {
        InterfaceC1158760g9P interfaceC1158760g9P = this.mShareConfig;
        if (interfaceC1158760g9P != null) {
            interfaceC1158760g9P.LIZLLL(str);
        }
    }

    public void destroy(WebView webView, String str) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.destroy(webView);
        }
    }

    public void foreReport(WebView webView, String str) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.forceReport(webView, str);
        }
    }

    public void goBack(WebView webView, String str) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.goBack(webView);
        }
    }

    public void handleFetchError(WebView webView, C1157870g7y c1157870g7y) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.LIZLLL(webView, c1157870g7y);
        }
    }

    public void initMonitor(WebView webView, String str) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.LIZ(webView, str);
        }
    }

    public void loadUrl(WebView webView, String str) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.LIZIZ(webView, str);
        }
    }

    public void onAttachedToWindow(WebView webView, String str) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.onAttachedToWindow(webView);
        }
    }

    public void onPageFinished(WebView webView, String str) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.onPageFinished(webView, str);
        }
    }

    public void onPageStarted(WebView webView, String str) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.onPageStarted(webView, str);
        }
    }

    public void onProgressChanged(WebView webView, int i) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.onProgressChanged(webView, i);
        }
    }

    public void popTuringVerifyView(String str, InterfaceC2251321CxL interfaceC2251321CxL) {
        InterfaceC1158640g9D interfaceC1158640g9D = this.mAccountConfig;
        if (interfaceC1158640g9D != null) {
            interfaceC1158640g9D.LIZLLL(str, interfaceC2251321CxL);
        }
    }

    public void reload(WebView webView, String str) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.reload(webView);
        }
    }

    public void sendMediaToVideoCloud(C18HA c18ha, C14O9 c14o9) {
        InterfaceC1158760g9P interfaceC1158760g9P = this.mShareConfig;
        if (interfaceC1158760g9P != null) {
            interfaceC1158760g9P.LIZ(c18ha, c14o9);
        }
    }

    public void tryInitLynx(PageLoadReason pageLoadReason, InterfaceC1156970g6W interfaceC1156970g6W) {
        InterfaceC1158690g9I interfaceC1158690g9I = this.mLynxConfig;
        if (interfaceC1158690g9I != null) {
            interfaceC1158690g9I.LJI(pageLoadReason, interfaceC1156970g6W);
        }
    }

    public void updateRedDot(String str, JSONObject jSONObject) {
        InterfaceC1159620gAn interfaceC1159620gAn = this.mRedDotConfig;
        if (interfaceC1159620gAn != null) {
            interfaceC1159620gAn.LIZIZ(str, jSONObject);
        }
    }

    public boolean cacheShareTokenContent(Context context, String str) {
        InterfaceC1158760g9P interfaceC1158760g9P = this.mShareConfig;
        if (interfaceC1158760g9P != null) {
            return interfaceC1158760g9P.LIZJ(str);
        }
        return false;
    }

    public boolean fetch(JSONObject jSONObject, InterfaceC1157920g83 interfaceC1157920g83) {
        InterfaceC1159510gAc interfaceC1159510gAc = this.mPrefetchConfig;
        if (interfaceC1159510gAc != null) {
            interfaceC1159510gAc.LIZJ(jSONObject, interfaceC1157920g83);
            return true;
        }
        return false;
    }

    public Pair<String, String> getRequestTagHeader(boolean z, boolean z2) {
        ILuckyDogTagHeaderConfig iLuckyDogTagHeaderConfig;
        InterfaceC1160120gBb interfaceC1160120gBb = this.mNetworkConfig;
        if (interfaceC1160120gBb == null || (iLuckyDogTagHeaderConfig = ((C1159000g9n) interfaceC1160120gBb).LIZIZ) == null) {
            return null;
        }
        return iLuckyDogTagHeaderConfig.getRequestTagHeader(z, z2);
    }

    public boolean openHostSchema(Context context, String str) {
        InterfaceC1158650g9E interfaceC1158650g9E;
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 == null || (interfaceC1158650g9E = ((C1158730g9M) interfaceC1156120g59).LIZIZ) == null) {
            return false;
        }
        return interfaceC1158650g9E.openSchema(context, str);
    }

    public boolean share(Activity activity, C1IF5 c1if5) {
        InterfaceC1158760g9P interfaceC1158760g9P = this.mShareConfig;
        if (interfaceC1158760g9P != null) {
            interfaceC1158760g9P.share();
        }
        return false;
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        InterfaceC1158710g9K interfaceC1158710g9K = this.mGeckoConfig;
        if (interfaceC1158710g9K != null) {
            return interfaceC1158710g9K.shouldInterceptRequest(webView, str);
        }
        return null;
    }

    public boolean showActionSheet(C1144160flr c1144160flr, InterfaceC1144200flv interfaceC1144200flv) {
        ILuckyCatUIConfig iLuckyCatUIConfig = this.mUIConfig;
        if (iLuckyCatUIConfig != null) {
            return iLuckyCatUIConfig.showActionSheet(c1144160flr, interfaceC1144200flv);
        }
        return false;
    }

    public String filterUrlOnUIThread(Context context, String str) {
        String strLIZJ;
        InterfaceC1160120gBb interfaceC1160120gBb = this.mNetworkConfig;
        if (interfaceC1160120gBb != null) {
            InterfaceC1158630g9C interfaceC1158630g9C = ((C1159000g9n) interfaceC1160120gBb).LIZ;
            if (interfaceC1158630g9C != null) {
                strLIZJ = interfaceC1158630g9C.LIZJ(context, str);
            } else {
                strLIZJ = str;
            }
            if (!TextUtils.isEmpty(strLIZJ)) {
                return strLIZJ;
            }
        }
        return str;
    }

    public boolean hasPermission(Context context, String str) {
        if ("android.permission.ACTIVITY_RECOGNITION".equals(str) && Build.VERSION.SDK_INT < 29) {
            return true;
        }
        InterfaceC1159280gAF interfaceC1159280gAF = this.mPermissionConfig;
        if (interfaceC1159280gAF != null) {
            return interfaceC1159280gAF.hasPermission(context, str);
        }
        return false;
    }

    public boolean hasPermissions(Context context, String[] strArr) {
        if (this.mPermissionConfig == null || strArr == null || strArr.length <= 0) {
            return false;
        }
        for (String str : strArr) {
            if (!hasPermission(context, str)) {
                return false;
            }
        }
        return true;
    }

    public void registerBridge(WebView webView, Lifecycle lifecycle) {
        InterfaceC1160240gBn interfaceC1160240gBn = this.mJsBridgeConfig;
        if (interfaceC1160240gBn != null) {
            ILuckyHostBridgeConfig iLuckyHostBridgeConfig = ((C1159230gAA) interfaceC1160240gBn).LIZ;
            if (iLuckyHostBridgeConfig != null) {
                iLuckyHostBridgeConfig.LIZ(webView);
            }
            LuckyDogSDK.registerBridgeV3(webView, lifecycle);
        }
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        InterfaceC1158710g9K interfaceC1158710g9K = this.mGeckoConfig;
        if (interfaceC1158710g9K != null) {
            interfaceC1158710g9K.LIZIZ();
        }
        return null;
    }

    public void showRewardToast(Context context, C1144150flq c1144150flq) {
        Context applicationContext = context.getApplicationContext();
        ILuckyCatUIConfig iLuckyCatUIConfig = this.mUIConfig;
        if (iLuckyCatUIConfig != null) {
            iLuckyCatUIConfig.showRewardToast(applicationContext, c1144150flq);
            return;
        }
        ILuckyCatUIConfig iLuckyCatUIConfigLIZ = C1159030g9q.LIZ();
        if (iLuckyCatUIConfigLIZ != null) {
            iLuckyCatUIConfigLIZ.showRewardToast(applicationContext, c1144150flq);
        }
    }

    public void showToast(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        ILuckyCatUIConfig iLuckyCatUIConfig = this.mUIConfig;
        if (iLuckyCatUIConfig != null) {
            iLuckyCatUIConfig.showToast(applicationContext, str);
            return;
        }
        ILuckyCatUIConfig iLuckyCatUIConfigLIZ = C1159030g9q.LIZ();
        if (iLuckyCatUIConfigLIZ != null) {
            iLuckyCatUIConfigLIZ.showToast(applicationContext, str);
        }
    }

    public String executeGet(int i, String str) {
        InterfaceC1160120gBb interfaceC1160120gBb = this.mNetworkConfig;
        String strExecuteGet = null;
        if (interfaceC1160120gBb != null) {
            String strLJFF = C602202Gj.LJFF(str);
            InterfaceC1158630g9C interfaceC1158630g9C = ((C1159000g9n) interfaceC1160120gBb).LIZ;
            if (interfaceC1158630g9C != null) {
                strExecuteGet = interfaceC1158630g9C.executeGet(i, strLJFF);
            }
            C1150410fvw.LIZ(str, strExecuteGet);
        }
        return strExecuteGet;
    }

    public String getClipBoardText(int i, String str) {
        InterfaceC1159400gAR interfaceC1159400gAR;
        List clipBoardText;
        InterfaceC1160170gBg interfaceC1160170gBg = this.mClipboardConfig;
        if (interfaceC1160170gBg == null || (interfaceC1159400gAR = ((C1159240gAB) interfaceC1160170gBg).LIZ) == null || (clipBoardText = interfaceC1159400gAR.getClipBoardText()) == null || clipBoardText.size() <= 0) {
            return "";
        }
        if (i >= clipBoardText.size()) {
            return (String) clipBoardText.get(0);
        }
        return (String) clipBoardText.get(i);
    }

    public void putCommonParams(Map<String, String> map, boolean z) {
        InterfaceC1160120gBb interfaceC1160120gBb = this.mNetworkConfig;
        if (interfaceC1160120gBb != null) {
            C1159000g9n c1159000g9n = (C1159000g9n) interfaceC1160120gBb;
            if (c1159000g9n.LIZ != null) {
                LuckyDogSDK.putCommonParams(map);
                c1159000g9n.LIZ.putCommonParams(map, z);
            }
        }
        map.put("status_bar_height", String.valueOf(getInstance().getStatusBarHeight()));
        map.put("luckycat_version_name", "8.87.0-rc.5");
        map.put("luckycat_version_code", String.valueOf(890100));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean openSchemaInternal(android.content.Context r18, java.lang.String r19) {
        /*
            r17 = this;
            r5 = 0
            r6 = r18
            if (r6 == 0) goto L94
            boolean r0 = android.text.TextUtils.isEmpty(r19)
            if (r0 != 0) goto L94
            boolean r0 = android.text.TextUtils.isEmpty(r19)
            r8 = 1
            r4 = 268435456(0x10000000, float:2.5243549E-29)
            java.lang.String r3 = "android.intent.action.VIEW"
            if (r0 != 0) goto L94
            android.content.Intent r7 = new android.content.Intent
            r7.<init>(r3)
            android.net.Uri r0 = android.net.Uri.parse(r19)
            r7.setData(r0)
            r7.addFlags(r4)
            android.content.pm.PackageManager r13 = r6.getPackageManager()
            r1 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r13)
            r2 = 65536(0x10000, float:9.18355E-41)
            if (r0 != 0) goto L8f
            r0 = 2
            java.lang.Object[] r14 = new java.lang.Object[r0]
            r14[r5] = r7
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r14[r8] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r13, r14)
            if (r0 != 0) goto L8f
            com.bytedance.helios.statichook.api.HeliosApiHook r9 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r9.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r1 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r1.<init>(r5, r0)
            r0 = -105027073(0xfffffffff9bd69ff, float:-1.2293675E35)
            r1.setHashTokenValue(r0)
            r1.psm = r5
            r10 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r11 = "android/content/pm/PackageManager"
            java.lang.String r12 = "queryIntentActivities"
            java.lang.String r15 = "java.util.List"
            r16 = r1
            com.bytedance.helios.statichook.api.Result r1 = r9.preInvoke(r10, r11, r12, r13, r14, r15, r16)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L74:
            if (r0 == 0) goto L94
            int r0 = r0.size()
            if (r0 <= 0) goto L94
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r3)
            android.net.Uri r0 = android.net.Uri.parse(r19)
            r1.setData(r0)
            r1.addFlags(r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r6, r1)
            return r8
        L8f:
            java.util.List r0 = r13.queryIntentActivities(r7, r2)
            goto L74
        L94:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager.openSchemaInternal(android.content.Context, java.lang.String):boolean");
    }

    public String addCommonParams(String str, boolean z) throws JSONException {
        String str2;
        InterfaceC1160120gBb interfaceC1160120gBb = this.mNetworkConfig;
        if (interfaceC1160120gBb != null) {
            C1159000g9n c1159000g9n = (C1159000g9n) interfaceC1160120gBb;
            if (c1159000g9n.LIZ != null) {
                str = c1159000g9n.LIZ.addCommonParams(LuckyDogSDK.addCommonParams(str), z);
            }
        }
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("aid");
            String strValueOf = String.valueOf(getAppId());
            if (!TextUtils.isEmpty(queryParameter) && !queryParameter.equals(strValueOf)) {
                str = C602202Gj.LJ(str, strValueOf);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.LuckyCatConfigManager", "acomp", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
        StringBuilder sb = new StringBuilder(str);
        if (sb.toString().indexOf(63) < 0) {
            sb.append("?");
        } else {
            sb.append("&");
        }
        Uri uri = Uri.parse(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("luckycat_version_name", "8.87.0-rc.5");
        linkedHashMap.put("luckycat_version_code", String.valueOf(890100));
        if (TextUtils.isEmpty(uri.getQueryParameter("lucky_is_32"))) {
            if (DeviceUtils.INSTANCE.is32Bit(getInstance().getAppContext())) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            linkedHashMap.put("lucky_is_32", str2);
        }
        if (TextUtils.isEmpty(uri.getQueryParameter("lucky_device_score"))) {
            linkedHashMap.put("lucky_device_score", String.valueOf(C1156390g5a.LIZ()));
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("lucky_device_score", C1156390g5a.LIZ());
                jSONObject.put("lucky_path", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.url6", "apcomp", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            C1156380g5Z.onAppLogEvent("lucky_request_device_score", jSONObject);
        }
        if (TextUtils.isEmpty(uri.getQueryParameter("lucky_device_type"))) {
            linkedHashMap.put("lucky_device_type", Build.MODEL);
        }
        linkedHashMap.put("status_bar_height", String.valueOf(getInstance().getStatusBarHeight()));
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        }
        sb.append(C602202Gj.LIZJ(arrayList));
        return sb.toString();
    }

    public void init(Application application, C1158600g99 c1158600g99) {
        this.mApplication = application;
        this.mContext = application.getApplicationContext();
        if (c1158600g99 != null) {
            this.mAccountConfig = c1158600g99.LIZIZ;
            this.mDeviceConfig = c1158600g99.LJIIL;
            this.mNetworkConfig = c1158600g99.LIZ;
            this.mAppConfig = c1158600g99.LIZJ;
            this.mShareConfig = c1158600g99.LIZLLL;
            this.mUIConfig = c1158600g99.LJII;
            this.mADConfig = c1158600g99.LJFF;
            this.mEventConfig = c1158600g99.LJ;
            this.mGeckoConfig = c1158600g99.LJIIIIZZ;
            this.mCalendarManager = c1158600g99.LJIIIZ;
            this.mJsBridgeConfig = c1158600g99.LJIIJ;
            this.mQrScanConfig = c1158600g99.LJIIJJI;
            this.mAuthConfig = c1158600g99.LJIILIIL;
            this.mPermissionConfig = c1158600g99.LJIILLIIL;
            this.mAppDownloadConfig = c1158600g99.LJIIZILJ;
            this.mRedDotConfig = c1158600g99.LJIILL;
            this.luckyMemoryCollectConfig = c1158600g99.LJJI;
            this.mSettingConfig = c1158600g99.LJIJ;
            this.mIsDebug = c1158600g99.LJJIJL;
            this.mWebLifeCycleConfig = c1158600g99.LJIJI;
            this.mPrefetchConfig = c1158600g99.LJIJJ;
            this.mClipboardConfig = c1158600g99.LJIJJLI;
            this.mXBridgeConfig = c1158600g99.LJIL;
            this.mPedometerConfig = c1158600g99.LJJIFFI;
            this.mLynxConfig = c1158600g99.LJJII;
            this.mLottieConfig = c1158600g99.LJJIIJ;
            this.mLuckyCatLynxInjectDataConfig = c1158600g99.LJJIIZI;
            this.mLuckyCatAppendSchemaParamsConfig = c1158600g99.LJJIJ;
            this.mBulletConfig = c1158600g99.LJJIIZ;
            this.mUseHostXElement = c1158600g99.LJJIII;
            this.mLuckyCatAdInitConfig = c1158600g99.LJI;
            this.mLuckyCatSecConfig = c1158600g99.LJIILJJIL;
            this.mLuckyCatSecLinkConfigure = c1158600g99.LJJ;
            this.mContactsConfig = c1158600g99.LJJIJIIJI;
            this.mAdTrackConfig = c1158600g99.LJJIJIIJIL;
            InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
            if (interfaceC1156120g59 != null) {
                this.mAppExtraConfig = ((C1158730g9M) interfaceC1156120g59).LIZ();
            }
            C1160410gC4.LIZJ("LuckyCatConfigManager", "init, isDebug=" + this.mIsDebug);
            if (this.mIsDebug) {
                this.mDebugConfig = c1158600g99.LJJIIJZLJL;
                C1151120fx5.LIZ = 3;
                Context appContext = getInstance().getAppContext();
                C1159330gAK.LIZIZ = true;
                IDebugAPI iDebugAPI = C1159990gBO.LIZ;
                if (iDebugAPI == null) {
                    try {
                        C1159990gBO.LIZ = (IDebugAPI) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckycat.keep.impl.DebugImpl").newInstance();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.deb.dep.DebugDepend", "getICheckDataImpl", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    iDebugAPI = C1159990gBO.LIZ;
                }
                C1159330gAK.LIZ = iDebugAPI;
                if (iDebugAPI != null) {
                    iDebugAPI.init(appContext);
                }
                if (c1158600g99.LIZIZ == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss AccountConfig");
                }
                if (c1158600g99.LIZ == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss NetworkConfig");
                }
                if (c1158600g99.LIZJ == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss AppConfig");
                }
                if (c1158600g99.LIZLLL == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss ShareConfig");
                }
                if (c1158600g99.LJII == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss UIConfig");
                }
                if (c1158600g99.LJFF == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss ADConfig");
                }
                if (c1158600g99.LJ == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss EventConfig");
                }
                if (c1158600g99.LJIIIIZZ == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss GeckoConfig");
                }
                if (c1158600g99.LJIIJ == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss JsBridgeConfig");
                }
                if (c1158600g99.LJIIJJI == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss QrScanConfig");
                }
                if (c1158600g99.LJIILIIL == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss AuthConfig");
                }
                if (c1158600g99.LJIILLIIL == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss PermissionConfig");
                }
                if (c1158600g99.LJIIZILJ == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss LuckyCatAppDownloadConfig");
                }
                if (c1158600g99.LJIILL == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss RedDotConfig");
                }
                if (c1158600g99.LJIJ == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss SettingConfig");
                }
                C1159330gAK.LIZ(100003, "configure", "miss ExtensionConfig");
                if (c1158600g99.LJIJI == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss WebLifeCycleConfig");
                }
                if (c1158600g99.LJIJJ == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss PrefetchConfig");
                }
                if (c1158600g99.LJIJJLI == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss ClipboardConfig");
                }
                if (c1158600g99.LJIL == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss XBridgeConfig");
                }
                C1159330gAK.LIZ(100003, "configure", "miss I18nConfig");
                C1159330gAK.LIZ(100003, "configure", "miss SchemaConfig");
                if (c1158600g99.LJJIFFI == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss PedometerConfig");
                }
                if (c1158600g99.LJJII == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss LynxConfig");
                }
                if (c1158600g99.LJJIIJ == null) {
                    C1159330gAK.LIZ(100003, "configure", "miss LuckyCatLottieConfig");
                }
                if (TextUtils.isEmpty(((C1158730g9M) c1158600g99.LIZJ).LIZ().LJIJJLI.LIZ)) {
                    C1159330gAK.LIZ(100003, "configure", "miss appName");
                }
            }
            this.mIsBoe = c1158600g99.LJJIJLIJ;
            this.mIsPPE = c1158600g99.LJJIL;
            this.mEnvWaitListeners = c1158600g99.LJJIJIL;
            try {
                Interceptor interceptor = (Interceptor) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckydog.api.network.LuckyDogActCommonInterceptor").newInstance();
                C1158610g9A c1158610g9A = this.mAppExtraConfig;
                if (c1158610g9A == null || !c1158610g9A.LJJIJIL) {
                    RetrofitUtils.addInterceptor(interceptor);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.man.LuckyCatConfigManager", "in", "java/lang/Exception", ProfileManager.VERSION);
                C1160410gC4.LIZIZ("LuckyCatConfigManager", "add intercept, error:" + e.getMessage());
            }
        }
    }

    public void cacheBitmapToAlbum(Bitmap bitmap, String str, ISaveBitmapCallBack iSaveBitmapCallBack) {
        InterfaceC1158760g9P interfaceC1158760g9P = this.mShareConfig;
        if (interfaceC1158760g9P != null) {
            interfaceC1158760g9P.LIZIZ(bitmap, str, iSaveBitmapCallBack);
        }
    }

    public void logout(Activity activity, Bundle bundle, InterfaceC1160310gBu interfaceC1160310gBu) {
        InterfaceC1158640g9D interfaceC1158640g9D = this.mAccountConfig;
        if (interfaceC1158640g9D != null) {
            interfaceC1158640g9D.LJ(activity);
        }
    }

    public void onALogEvent(int i, String str, String str2) {
        InterfaceC1159290gAG interfaceC1159290gAG = this.mEventConfig;
        if (interfaceC1159290gAG != null) {
            interfaceC1159290gAG.onALogEvent(i, str, str2);
        }
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }

    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }
    }

    public void onUpdateRedDotFailed(String str, int i, String str2) {
        InterfaceC1159620gAn interfaceC1159620gAn = this.mRedDotConfig;
        if (interfaceC1159620gAn != null) {
            interfaceC1159620gAn.LIZ();
        }
    }

    public void reportADLog(String str, LuckyCatXReportADLogParams luckyCatXReportADLogParams, ILuckyCatReportADLogResultCallback iLuckyCatReportADLogResultCallback) {
        InterfaceC1159290gAG interfaceC1159290gAG = this.mEventConfig;
        if (interfaceC1159290gAG != null) {
            interfaceC1159290gAG.reportADLog(str, luckyCatXReportADLogParams, iLuckyCatReportADLogResultCallback);
        }
    }

    public void reportWebViewEvent(WebView webView, String str, int i) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.LJ(webView, str, i);
        }
    }

    public void requestPermissions(Activity activity, String[] strArr, InterfaceC1550930qLw interfaceC1550930qLw) {
        InterfaceC1159280gAF interfaceC1159280gAF = this.mPermissionConfig;
        if (interfaceC1159280gAF != null) {
            interfaceC1159280gAF.LIZ(activity, strArr, interfaceC1550930qLw);
        }
    }

    public void starQrScan(Activity activity, JSONObject jSONObject, InterfaceC1159930gBI interfaceC1159930gBI) {
        InterfaceC1159520gAd interfaceC1159520gAd = this.mQrScanConfig;
        if (interfaceC1159520gAd != null) {
            interfaceC1159520gAd.LIZ(activity, jSONObject, interfaceC1159930gBI);
        }
    }

    public String executeGet(int i, String str, List<Header> list) {
        InterfaceC1160120gBb interfaceC1160120gBb = this.mNetworkConfig;
        String strLIZIZ = null;
        if (interfaceC1160120gBb != null) {
            String strLJFF = C602202Gj.LJFF(str);
            InterfaceC1158630g9C interfaceC1158630g9C = ((C1159000g9n) interfaceC1160120gBb).LIZ;
            if (interfaceC1158630g9C != null) {
                strLIZIZ = interfaceC1158630g9C.LIZIZ(i, strLJFF, list);
            }
            C1150410fvw.LIZ(str, strLIZIZ);
        }
        return strLIZIZ;
    }

    public void openHostSchema(Context context, String str, IOpenSchemaCallback iOpenSchemaCallback) {
        InterfaceC1158650g9E interfaceC1158650g9E;
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 != null && (interfaceC1158650g9E = ((C1158730g9M) interfaceC1156120g59).LIZIZ) != null) {
            interfaceC1158650g9E.openSchema(context, str, iOpenSchemaCallback);
        }
    }

    public String executePost(int i, String str, JSONObject jSONObject) {
        String strLJFF;
        InterfaceC1160120gBb interfaceC1160120gBb = this.mNetworkConfig;
        if (interfaceC1160120gBb != null) {
            String strLJFF2 = C602202Gj.LJFF(str);
            InterfaceC1158630g9C interfaceC1158630g9C = ((C1159000g9n) interfaceC1160120gBb).LIZ;
            if (interfaceC1158630g9C != null) {
                strLJFF = interfaceC1158630g9C.LJFF(i, strLJFF2, jSONObject);
            } else {
                strLJFF = null;
            }
            C1150410fvw.LIZ(str, strLJFF);
            return strLJFF;
        }
        return "";
    }

    public boolean openSchema(Context context, String str, String str2) {
        if (C1155470g46.LJIILIIL(str)) {
            C1155580g4H.LIZLLL(context, str, true, null, null, null, str2);
            return true;
        }
        InterfaceC1156120g59 interfaceC1156120g59 = this.mAppConfig;
        if (interfaceC1156120g59 == null) {
            return false;
        }
        InterfaceC1158650g9E interfaceC1158650g9E = ((C1158730g9M) interfaceC1156120g59).LIZIZ;
        if (interfaceC1158650g9E != null && interfaceC1158650g9E.openSchema(context, str)) {
            return true;
        }
        return openSchemaInternal(context, str);
    }

    public void onRequestPermissionsResult(Activity activity, String[] strArr, int[] iArr, boolean z) {
        InterfaceC1159280gAF interfaceC1159280gAF = this.mPermissionConfig;
        if (interfaceC1159280gAF != null) {
            interfaceC1159280gAF.onRequestPermissionsResult(activity, strArr, iArr);
        }
    }

    public void login(Activity activity, String str, String str2, InterfaceC1144120fln interfaceC1144120fln) {
        login(activity, str, str2, null, interfaceC1144120fln);
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.onReceivedError(webView, i, str, str2);
        }
    }

    public String executePost(int i, String str, JSONObject jSONObject, List<Header> list) {
        String strLJ;
        InterfaceC1160120gBb interfaceC1160120gBb = this.mNetworkConfig;
        if (interfaceC1160120gBb != null) {
            String strLJFF = C602202Gj.LJFF(str);
            InterfaceC1158630g9C interfaceC1158630g9C = ((C1159000g9n) interfaceC1160120gBb).LIZ;
            if (interfaceC1158630g9C != null) {
                strLJ = interfaceC1158630g9C.LJ(i, strLJFF, jSONObject, list);
            } else {
                strLJ = null;
            }
            C1150410fvw.LIZ(str, strLJ);
            return strLJ;
        }
        return "";
    }

    public void goToTaskTab(Activity activity, String str, String str2, String str3) {
        InterfaceC1156120g59 interfaceC1156120g59;
        InterfaceC1158650g9E interfaceC1158650g9E;
        if (activity != null && (interfaceC1156120g59 = this.mAppConfig) != null && (interfaceC1158650g9E = ((C1158730g9M) interfaceC1156120g59).LIZIZ) != null) {
            interfaceC1158650g9E.LIZLLL(activity, str2);
        }
    }

    public boolean setClipBoardText(CharSequence charSequence, CharSequence charSequence2, boolean z, String str) {
        InterfaceC1159400gAR interfaceC1159400gAR;
        InterfaceC1160170gBg interfaceC1160170gBg = this.mClipboardConfig;
        if (interfaceC1160170gBg == null || (interfaceC1159400gAR = ((C1159240gAB) interfaceC1160170gBg).LIZ) == null) {
            return false;
        }
        return interfaceC1159400gAR.LIZJ(charSequence2, z, false);
    }

    public void login(Activity activity, String str, final String str2, Bundle bundle, final InterfaceC1144120fln interfaceC1144120fln) {
        if (!TextUtils.isEmpty(str2) && str2.equals("big_red_packet")) {
            C1146860fqD.LIZ.LJ = false;
        }
        InterfaceC1158640g9D interfaceC1158640g9D = this.mAccountConfig;
        if (interfaceC1158640g9D != null) {
            interfaceC1158640g9D.LIZIZ(activity, str, str2, bundle, new InterfaceC1144120fln() { // from class: X.0fvf
                @Override // X.InterfaceC1144120fln
                public final void loginSuccess() {
                    InterfaceC1144120fln interfaceC1144120fln2 = interfaceC1144120fln;
                    if (interfaceC1144120fln2 != null) {
                        interfaceC1144120fln2.loginSuccess();
                    }
                    C1159330gAK.LIZIZ("login");
                }

                @Override // X.InterfaceC1144120fln
                public final void loginFailed(int i, String str3) {
                    InterfaceC1144120fln interfaceC1144120fln2 = interfaceC1144120fln;
                    if (interfaceC1144120fln2 != null) {
                        interfaceC1144120fln2.loginFailed(i, str3);
                    }
                    if (!TextUtils.isEmpty(str2) && str2.equals("big_red_packet")) {
                        C1146860fqD.LIZ.LJ = true;
                    }
                    C1159330gAK.LIZ(i, "login", str3);
                }
            });
        }
    }

    public void hybirdReport(WebView webView, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.LIZJ(webView, str, str2, jSONObject, jSONObject2, jSONObject3, i);
        }
    }

    public void hybirdReport(WebView webView, String str, String str2, String str3, String str4, String str5, String str6) {
        InterfaceC1158620g9B interfaceC1158620g9B = this.mWebLifeCycleConfig;
        if (interfaceC1158620g9B != null) {
            interfaceC1158620g9B.LJI(webView, str, str2, str3, str4, str5, str6);
        }
    }

    public void startExcitingVideoAd(Context context, String str, String str2, String str3, int i, JSONObject jSONObject, final InterfaceC1145480fnz interfaceC1145480fnz) {
        if (this.mADConfig != null) {
            C1150890fwi.LIZJ(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startExcitingVideoAd");
            sb.append(str3);
            C1160410gC4.LIZJ("LuckyCatConfigManager", StringBuilderCache.release(sb));
            this.mADConfig.LIZ(context, str, str2, str3, i, jSONObject, new InterfaceC1145480fnz() { // from class: X.0fvg
                @Override // X.InterfaceC1145480fnz
                public final void onSuccess() {
                    InterfaceC1145480fnz interfaceC1145480fnz2 = interfaceC1145480fnz;
                    if (interfaceC1145480fnz2 != null) {
                        interfaceC1145480fnz2.onSuccess();
                    }
                    C1150890fwi.LIZJ(1);
                    C1159330gAK.LIZIZ("exciting_video_ad");
                }

                @Override // X.InterfaceC1145480fnz
                public final void LIZ(int i2, int i3, String str4) {
                    InterfaceC1145480fnz interfaceC1145480fnz2 = interfaceC1145480fnz;
                    if (interfaceC1145480fnz2 != null) {
                        interfaceC1145480fnz2.LIZ(i2, i3, str4);
                    }
                    if (i2 == 90040) {
                        C1150890fwi.LIZJ(2);
                        C1159330gAK.LIZ(100001, "exciting_video_ad", "open failed, no data");
                    } else if (i2 == 90041) {
                        C1159330gAK.LIZ(100006, "exciting_video_ad", "open failed, page exception");
                        C1150890fwi.LIZJ(3);
                    } else {
                        if (i2 != 90042) {
                            return;
                        }
                        C1159330gAK.LIZ(100006, "exciting_video_ad", "open failed, Not watching complete");
                        C1150890fwi.LIZJ(4);
                    }
                }
            });
        }
    }
}
