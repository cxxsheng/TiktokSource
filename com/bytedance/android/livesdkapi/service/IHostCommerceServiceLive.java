package com.bytedance.android.livesdkapi.service;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdkapi.buynow.IECBuyNowService;
import com.bytedance.android.livesdkapi.drawer.ILiveDrawerCommonFragment;
import com.bytedance.android.livesdkapi.drawer.ILiveDrawerParentAction;
import com.bytedance.android.livesdkapi.linkmic.IECLiveLinkmicService;
import com.bytedance.android.livesdkapi.livereplay.IECLiveReplayService;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.ILivePlayFragmentCreatedEnv;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLogAbility;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface IHostCommerceServiceLive extends IMiddlewareHostCommerceServiceLive {

    /* renamed from: com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive$-CC, reason: invalid class name */
    /* loaded from: classes52.dex */
    public final /* synthetic */ class CC {
        public static ILiveDrawerCommonFragment $default$getLiveDrawerCommonFragment(IHostCommerceServiceLive iHostCommerceServiceLive, ILiveDrawerParentAction iLiveDrawerParentAction) {
            return null;
        }

        public static JSONObject $default$getLiveShoppingData(IHostCommerceServiceLive iHostCommerceServiceLive, int i) {
            return null;
        }

        public static void $default$hookECOMLiveParams(IHostCommerceServiceLive iHostCommerceServiceLive, String str, Bundle bundle) {
        }

        public static boolean $default$initPlayFragmentEnv(IHostCommerceServiceLive iHostCommerceServiceLive, ILivePlayFragmentCreatedEnv iLivePlayFragmentCreatedEnv) {
            return false;
        }
    }

    void callInjection();

    void chooseCategory(String str, String str2);

    boolean enableFullLiveCommerce();

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareHostCommerceServiceLive
    /* synthetic */ IECBuyNowService getBuyNowService();

    IECLiveLinkmicService getECLiveLinkmicService();

    IECLiveReplayService getECLiveReplayService();

    AbsLiveBizWindowLayoutAbility getLiveBizWindowLayoutAbility();

    AbsLiveBizWindowLogAbility getLiveBizWindowLogAbility();

    AbsLiveBizWindowWidgetAbility getLiveBizWindowWidgetAbility();

    ILiveDrawerCommonFragment getLiveDrawerCommonFragment(ILiveDrawerParentAction iLiveDrawerParentAction);

    JSONObject getLiveShoppingData(int i);

    void handleWebcastInRoomSchema(Map<String, Object> map);

    void hookECOMLiveParams(String str, Bundle bundle);

    boolean initPlayFragmentEnv(ILivePlayFragmentCreatedEnv iLivePlayFragmentCreatedEnv);

    void injectMessage();

    boolean isProductDetailPageExpanded();

    void notifyPromotionNum(int i);

    boolean onBackPressed();

    void sendMessage(JSONObject jSONObject, Function1<JSONObject, Unit> function1);

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareHostCommerceServiceLive
    void setAddress(String str, int i, String str2);

    void setEnterRoomInfo(Context context, String str, Bundle bundle);

    Fragment showLivePromotionListFragment(Context context, JSONObject jSONObject);

    void switchFlashConfig(boolean z);

    void tryShowLiveFlashFragment(Context context, Bundle bundle, Function1<DialogFragment, Unit> function1);

    void updatePromotionList();
}
