package com.ss.android.ugc.aweme.commercialize;

import X.AnonymousClass1939;
import X.C146D;
import X.C1546420qEf;
import X.C195K;
import X.C195Y;
import X.InterfaceC1555210qSq;
import X.InterfaceC21422818lr;
import X.InterfaceC215219194k;
import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IAdCardService {
    void callCardStatus(JsMsg jsMsg, JSONObject jSONObject, int i, Context context);

    InterfaceC1555210qSq createAdCardMethod(WeakReference<Context> weakReference);

    IBridgeMethod createGetLiveRoomInfoMethod(ContextProviderFactory contextProviderFactory);

    Pair<String, IJavaMethod> createOpenAdRouterMethod(DMTJsBridge dMTJsBridge, IESJsBridge iESJsBridge, C1546420qEf c1546420qEf);

    IBridgeMethod createRequestPermissionMethod(ContextProviderFactory contextProviderFactory);

    Set<InterfaceC21422818lr> createShowStrategy(C146D c146d);

    C195Y generateHalfWebPageAction(Integer num, Context context, Aweme aweme, C195K c195k, String str);

    Aweme getCardAweme();

    CardStruct getCardCouponDialogInfo();

    Map<String, String> getCardDataMap();

    CardStruct getCardInfo();

    CardStruct getCardMaskInfo();

    CardStruct getCloudGameCardInfo();

    AnonymousClass1939 getDepend();

    List<IBridgeMethod> getInjectBridgeForRifle(ContextProviderFactory contextProviderFactory);

    List<IBridgeMethod> getNeedInjectJsBridge(ContextProviderFactory contextProviderFactory);

    BaseAdFeedComponent getV1CardComponent(C146D c146d);

    boolean isUseNoBackgroundCloseBtn(CardStruct cardStruct);

    void onLiveViewHolderSelected();

    InterfaceC215219194k provideAdHalfWebPageControllerBuilder();

    void registerAdCommonJsMethod(WeakReference<Context> weakReference, DMTJsBridge dMTJsBridge);

    void registerCommercePageMethod(WeakReference<Context> weakReference, DMTJsBridge dMTJsBridge);

    void registerGetShakeSettingsStatusMethod(DMTJsBridge dMTJsBridge);

    void registerIsRewardedMethod(DMTJsBridge dMTJsBridge);

    void registerLiveAdBusinessMethod(WeakReference<Context> weakReference, DMTJsBridge dMTJsBridge);

    void registerSetShakeComplianceParametersMethod(DMTJsBridge dMTJsBridge);

    void route(Context context, String str, JSONObject jSONObject, JSONObject jSONObject2);

    void setCardAweme(Aweme aweme);

    void setCardInfo(CardStruct cardStruct);

    void setCardMaskInfo(CardStruct cardStruct);

    void setCardType(int i);

    void setCloudGameCardInfo(CardStruct cardStruct);

    boolean useFadeInAnimImageCard(CardStruct cardStruct);
}
