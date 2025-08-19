package com.ss.android.ugc.aweme.goldbooster.taskpage;

import X.InterfaceC1142920fjr;
import X.InterfaceC1145570fo8;
import X.InterfaceC1145580fo9;
import X.InterfaceC1151290fxM;
import X.InterfaceC1525430pgo;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.geckox.GeckoClient;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface IPolarisAdapterDepend {
    void checkGameCommand(Activity activity, InterfaceC1145580fo9 interfaceC1145580fo9);

    InterfaceC1151290fxM createLuckyCatAppDownloadManager(InterfaceC1525430pgo interfaceC1525430pgo);

    boolean enableClipboard();

    boolean enableOtherPermission();

    JSONObject getAccountSettings();

    Fragment getLuckyCatFragment(String str, String str2, String str3);

    Map<String, String> getLuckyCatStoreData();

    Class getMainActivityClass();

    GeckoClient getNormalGeckoClient();

    int getWebViewTextZoom();

    boolean handleLiveSchema(String str);

    boolean hideHostLuckyBag();

    boolean isLoadSuccessFromJsbEvent();

    boolean isLuckyCatPageFinished();

    boolean isMainActivity(Activity activity);

    boolean isPlaying();

    boolean isTeenModeON();

    void onEventShareVideo(Map<String, String> map, Aweme aweme);

    void onLuckyCatFirstOpen();

    void onLuckyCatPageVisibleChange(boolean z);

    boolean openLynxSchema(Context context, String str, JSONObject jSONObject);

    boolean openMiniApp(Context context, String str);

    void playLuckyBagAnimation();

    void refreshLuckyCatFragment();

    void setShowMoneyInfo(boolean z);

    boolean shouldShowPrivacyPolicyDialog();

    boolean shouldShowTeenModeGuideDialog();

    boolean showPlusEntrance();

    void starQrScanLuckyCat(Activity activity);

    boolean startAdsAppActivity(Context context, String str);

    void startExcitingVideoAd(Context context, String str, String str2, int i, JSONObject jSONObject, InterfaceC1145570fo8 interfaceC1145570fo8);

    void startScan(Activity activity, InterfaceC1142920fjr interfaceC1142920fjr);

    void tryRefreshLuckyCatFragment();
}
