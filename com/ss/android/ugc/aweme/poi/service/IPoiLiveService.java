package com.ss.android.ugc.aweme.poi.service;

import X.C2336711GSc;
import X.C2343671Ghu;
import X.InterfaceC1618650s7A;
import X.InterfaceC1618660s7B;
import X.InterfaceC2340831GdK;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public interface IPoiLiveService {
    Map<String, Object> LIZ(String str, HashMap<String, Object> map);

    void LIZIZ(HashMap map, String str, Function1 function1);

    C2343671Ghu LIZJ();

    void LIZLLL(String str, long j, String str2, InterfaceC2340831GdK interfaceC2340831GdK, String str3, String str4);

    List<Class<? extends IDLXBridgeMethod>> LJ();

    Map<String, String> LJFF();

    void LJI();

    void LJII();

    void LJIIIIZZ(String str);

    boolean LJIIIZ();

    List<Object> LJIIJ();

    void LJIIJJI(C2336711GSc c2336711GSc);

    void LJIIL(String str, String str2, HashMap map);

    InterfaceC1618650s7A LJIILIIL(Context context, Bundle bundle, String str, ILivePreviewBusinessBridge iLivePreviewBusinessBridge);

    List<String> LJIILJJIL();

    List<IBackendHandler> LJIILL();

    Map<String, Object> LJIILLIIL();

    void LJIIZILJ(Bundle bundle, String str, String str2);

    List<Object> LJIJ();

    Class<? extends IDLXBridgeMethod> LJIJI();

    void LJIJJ(int i);

    void LJIJJLI(Fragment fragment, Map map, String str, boolean z);

    void callInjectMessage();

    String createBtmSourceToken(Activity activity, String str, Map<String, ? extends Object> map);

    String createBtmSourceToken(View view, String str, Map<String, ? extends Object> map);

    void doExtremeShelfPreload(String str, FragmentActivity fragmentActivity, long j, String str2, String str3, String str4, String str5, String str6);

    JSONObject fetchSessionInfo(String str);

    JsonObject getBcmChain(View view, int i, boolean z);

    List<Object> getFullCouponInfo();

    InterfaceC1618660s7B getLiveGoodsDetailDialogFragment(String str, boolean z, String str2);

    DialogFragment getLiveGoodsShelvesDialogFragment(String str, Bundle bundle);

    boolean getLiveLifeIconButtonOptEnable();

    JsonObject getPageBtmInfo(View view);

    boolean handleEnterAction(String str, Context context, String str2);

    void initRoomController();

    boolean isLifeCart();

    boolean isLiveLifeMemoryLeakExperimentHit();

    void jumpByPreviewCardInfo(String str, String str2, String str3, String str4, Map<String, String> map, String str5, String str6);

    void log(String str, Map<String, String> map);

    void openLiveLifeGrouponPage(Map<String, ? extends Object> map);

    void openMiniApp(String str, Context context, String str2, String str3, String str4, String str5);

    JsonObject postMsg(String str, JsonObject jsonObject, JsonObject jsonObject2, Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> function3);

    boolean registerBtmPage(View view, String str, String str2, Map<String, ? extends Object> map);

    int registerLiveLifeMsgCenter(String str, JsonObject jsonObject, Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> function3);

    void sendLog(String str, String str2, Map<String, String> map);

    void sendPoiLog(String str, Map<String, String> map, String str2, Boolean bool, Boolean bool2, Integer num);

    void setBcmParams(View view, Map<String, ? extends Object> map);

    void setEnterModuleName(String str, String str2, String str3);

    void setLifeCartShown(String str);

    void setLiveActivity(FragmentActivity fragmentActivity, String str, boolean z);

    boolean startIconAnimation(String str, long j);

    int unRegisterLiveLifeMsgCenter(String str, JsonObject jsonObject, Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> function3);

    boolean updateSessionInfo(String str, HashMap<String, String> map);
}
