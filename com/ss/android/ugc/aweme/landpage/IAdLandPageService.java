package com.ss.android.ugc.aweme.landpage;

import X.AbstractC1506330pC0;
import X.C146D;
import X.C1532530psG;
import X.C1550150qKg;
import X.C1550160qKh;
import X.C1552100qNp;
import X.C1552700qOn;
import X.C1555760qTj;
import X.C1556020qU9;
import X.C197Q;
import X.C19QO;
import X.InterfaceC1547780qGr;
import X.InterfaceC1547790qGs;
import X.InterfaceC1549710qJy;
import X.InterfaceC1550590qLO;
import X.InterfaceC1554110qR4;
import X.InterfaceC1555240qSt;
import X.InterfaceC1556470qUs;
import X.InterfaceC1556820qVR;
import X.InterfaceC1566460qkz;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsBottomBarContentProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.ad.IOpenUrlHintConfig;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IAdLandPageService {
    public static final C1550160qKh Companion = C1550160qKh.LIZ;

    /* renamed from: com.ss.android.ugc.aweme.landpage.IAdLandPageService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static IAdLandPageService get() {
            IAdLandPageService.Companion.getClass();
            return C1550160qKh.LIZ();
        }
    }

    void adGlobalConfigRegisterAd();

    void adGlobalConfigRegisterDouPlus();

    boolean adLightPageHandleJs(C1552100qNp c1552100qNp);

    void addBottomDeeplinkBar(ViewGroup viewGroup, Aweme aweme);

    void addLandPageBottomDeepLinkBar(ViewGroup viewGroup, Aweme aweme);

    boolean canShowOnFeed(AwemeRawAd awemeRawAd, String str);

    boolean canShowOnProfile(AwemeRawAd awemeRawAd);

    InterfaceC1547790qGs createAdProgressBarView(Context context);

    InterfaceC1556820qVR createCommonBizWebView(Context context);

    C19QO createMicroAppLynxContainerFragment(Aweme aweme);

    InterfaceC1550590qLO createQponPopUpView(InterfaceC1547780qGr interfaceC1547780qGr, Context context, Bundle bundle);

    boolean dismissAdLightWebPage(Activity activity, Integer num);

    boolean dismissAnchorLightWebPage(Activity activity);

    BaseAdFeedComponent getAdLightWebPageComponent(C146D c146d);

    InterfaceC1554110qR4 getAdLynxLandPageUtils();

    C197Q getAdPopupPageWidget();

    BaseAdFeedComponent getAnchorLightWebPageComponent(C146D c146d);

    List<AbstractC1506330pC0> getBridgeMethod(ContextProviderFactory contextProviderFactory);

    IBulletBusiness getBulletBusiness();

    InterfaceC1549710qJy getBulletContainerFragmentHelper();

    Map<String, Object> getCrossBridgeMethod();

    C1532530psG getDouplusRootContainerService();

    InterfaceC1555240qSt getDownloadBusiness(IBulletBusiness iBulletBusiness);

    int getLiveDouPlusLayoutId();

    InterfaceC1566460qkz getPlayableRifleFragment(C1552700qOn c1552700qOn);

    BaseAdFeedComponent getPopUpWebPageComponent(C146D c146d);

    AbsBottomBarContentProvider getRifleBottomBarContainer();

    IOpenUrlHintConfig getRifleOpenUrlHintConfig(Activity activity, String str, String str2, Bundle bundle);

    BulletWebViewClient getWebViewClientDelegate();

    InterfaceC1556470qUs initAdLightWebPageView(Activity activity, C1556020qU9 c1556020qU9);

    boolean isAdLightWebPageShowing(Activity activity, Integer num);

    boolean isAnchorLightWebPageShowing(Activity activity);

    void mobJumpMarketCreativeIdError(String str);

    boolean openLynxSchema(Context context, String str);

    boolean playVideoWhenPopupShow(Aweme aweme);

    void putStoreFollowRelation(String str, int i);

    void registerAdLightWebPageMethod(DMTJsBridge dMTJsBridge, IESJsBridge iESJsBridge);

    List<IBridgeMethod> registerAdLynxBridge(ContextProviderFactory contextProviderFactory);

    List<IBridgeMethod> registerAdRifleBridge(ContextProviderFactory contextProviderFactory);

    List<IBridgeMethod> registerPlayableBridge(ContextProviderFactory contextProviderFactory);

    void releaseAdLightWebPage(Activity activity, Integer num);

    void saveCurFeedBackAdInfo(String str, JSONObject jSONObject);

    void sendLandPageBottomBarShowLog(Aweme aweme);

    boolean shouldLoadAnchorLightWebPageComponent(C146D c146d);

    boolean showAdLightWebPageView(Activity activity, String str, Integer num);

    boolean showAdPopUpWeb(C1555760qTj c1555760qTj);

    boolean showLandPageAutoJumpBottomBar(Activity activity, String str, String str2, C1550150qKg c1550150qKg);

    void showLandPageDialogFragment(Context context, Aweme aweme, String str, String str2, String str3);

    boolean showPopUpWhenMaskShow(Context context, Aweme aweme);

    void uploadPlayableThirdAppInfoFromLocalCache();
}
