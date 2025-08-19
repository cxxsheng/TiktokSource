package com.ss.android.ugc.aweme.poi;

import X.C010I;
import X.C010V;
import X.C01KH;
import X.C0JXZ;
import X.C1008860cFd;
import X.C1510510pIk;
import X.C16IY;
import X.C16IZ;
import X.C2322351Foc;
import X.C2322381Fof;
import X.C2336611GRs;
import X.C2336621GRt;
import X.C2336711GSc;
import X.C2340441Gch;
import X.C2340451Gci;
import X.C2343671Ghu;
import X.C2419309Tg;
import X.C2419809Tl;
import X.C5818028n;
import X.C5823028s;
import X.InterfaceC1511230pJu;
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
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.poi.service.IPoiLiveService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class PoiLiveServiceDelegate implements IPoiLiveService {
    public static volatile PoiLiveServiceDelegate LIZIZ;
    public final boolean LIZ = C01KH.LIZ();

    public static PoiLiveServiceDelegate LJJ() {
        if (LIZIZ == null) {
            synchronized (PoiLiveServiceDelegate.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PoiLiveServiceDelegate();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LJII() {
        boolean z = this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final C2343671Ghu LIZJ() {
        return PoiLiveServiceImpl.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final List<Class<? extends IDLXBridgeMethod>> LJ() {
        return PoiLiveServiceImpl.LIZ.LJ();
    }

    public static InterfaceC1511230pJu LJJI() {
        C16IZ.LIZ().LJIILIIL();
        return C16IY.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final Class<? extends IDLXBridgeMethod> LJIJI() {
        if (this.LIZ) {
            LJJI();
            return C2336611GRs.class;
        }
        return C2336621GRt.class;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void callInjectMessage() {
        if (this.LIZ) {
            LJJI();
            C2419809Tl.LIZ();
        } else {
            C2419309Tg.LIZ();
        }
    }

    public static IPoiLiveService LJIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiLiveService.class, false);
        if (serviceFromMap != null) {
            return (IPoiLiveService) serviceFromMap;
        }
        return LJJ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final Map<String, String> LJFF() {
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJJ();
        }
        return PoiLiveServiceImpl.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final boolean LJIIIZ() {
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJJIIJZLJL();
        }
        return PoiLiveServiceImpl.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final List<Object> LJIIJ() {
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJIIL();
        }
        return PoiLiveServiceImpl.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final List<String> LJIILJJIL() {
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJIJI();
        }
        return PoiLiveServiceImpl.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final List<IBackendHandler> LJIILL() {
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJIILL();
        }
        return PoiLiveServiceImpl.LIZ.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final Map<String, Object> LJIILLIIL() {
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJIJJLI();
        }
        return PoiLiveServiceImpl.LIZ.LJIILLIIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final List<Object> LJIJ() {
        if (this.LIZ) {
            return CollectionsKt__CollectionsKt.mutableListOf(new C0JXZ() { // from class: com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate$getUnitManager$1
                @Override // X.C0JXZ
                public final boolean LIZ(String unitKey, Map<String, ? extends Object> map) {
                    Intrinsics.checkNotNullParameter(unitKey, "unitKey");
                    this.LIZ.getClass();
                    PoiLiveServiceDelegate.LJJI();
                    C16IY.LIZ.postMsg(unitKey, C1510510pIk.LJ(map, null), C1510510pIk.LJ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("except_transmit_to_event_center", Boolean.TRUE)), null), (PoiLiveServiceDelegate$getUnitManager$1$execute$1) new Function3<String, Map<String, ? extends Object>, Map<String, ? extends Object>, Unit>() { // from class: com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate$getUnitManager$1$execute$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3) {
                            Intrinsics.checkNotNullParameter(str, "<unused var>");
                            return Unit.INSTANCE;
                        }
                    });
                    return false;
                }
            });
        }
        return PoiLiveServiceImpl.LIZ.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final List<Object> getFullCouponInfo() {
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJIILIIL();
        }
        return PoiLiveServiceImpl.LIZ.getFullCouponInfo();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final boolean getLiveLifeIconButtonOptEnable() {
        if (this.LIZ) {
            LJJI();
            return C5823028s.LIZ();
        }
        return C010V.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void initRoomController() {
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJJII();
        } else {
            PoiLiveServiceImpl.LIZ.initRoomController();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final boolean isLifeCart() {
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJJIII();
        }
        return PoiLiveServiceImpl.LIZ.isLifeCart();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final boolean isLiveLifeMemoryLeakExperimentHit() {
        if (this.LIZ) {
            LJJI();
            return C5818028n.LIZ();
        }
        return C010I.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LJIIIIZZ(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJII(uniqueKey);
        } else {
            PoiLiveServiceImpl.LIZ.LJIIIIZZ(uniqueKey);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LJIIJJI(C2336711GSc iEventTrigger) {
        Intrinsics.checkNotNullParameter(iEventTrigger, "iEventTrigger");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJJIJIL(new ALambdaS935S0100000_51(iEventTrigger, 243));
        } else {
            PoiLiveServiceImpl.LIZ.LJIIJJI(iEventTrigger);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LJIJJ(int i) {
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJJI(i);
        } else {
            PoiLiveServiceImpl.LIZ.LJIJJ(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final JSONObject fetchSessionInfo(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (this.LIZ) {
            LJJI();
            return C2340451Gci.LIZJ(sessionId);
        }
        return C2340441Gch.LIZJ(sessionId);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final JsonObject getPageBtmInfo(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJIJJ(view);
        }
        return PoiLiveServiceImpl.LIZ.getPageBtmInfo(view);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void openLiveLifeGrouponPage(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJJIIZ(params);
        } else {
            PoiLiveServiceImpl.LIZ.openLiveLifeGrouponPage(params);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void setLifeCartShown(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJJJ(uniqueKey);
        } else {
            PoiLiveServiceImpl.LIZ.setLifeCartShown(uniqueKey);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final Map<String, Object> LIZ(String str, HashMap<String, Object> map) {
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LIZ(str, map);
        }
        return PoiLiveServiceImpl.LIZ.LIZ(str, map);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final DialogFragment getLiveGoodsShelvesDialogFragment(String uniqueKey, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJIILLIIL(uniqueKey, bundle);
        }
        return PoiLiveServiceImpl.LIZ.getLiveGoodsShelvesDialogFragment(uniqueKey, bundle);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void log(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (this.LIZ) {
            LJJI();
            C2322351Foc.LIZ(eventName, map);
        } else {
            C2322381Fof.LIZ(eventName, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void setBcmParams(View view, Map<String, ? extends Object> bcm) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bcm, "bcm");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJJIL(view, bcm);
        } else {
            PoiLiveServiceImpl.LIZ.setBcmParams(view, bcm);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final boolean startIconAnimation(String uniqueKey, long j) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJJJJI(uniqueKey);
            return true;
        }
        PoiLiveServiceImpl.LIZ.startIconAnimation(uniqueKey, j);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final boolean updateSessionInfo(String sessionId, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJJJJIZL(sessionId, map);
        }
        return PoiLiveServiceImpl.LIZ.updateSessionInfo(sessionId, map);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LIZIZ(HashMap map, String str, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LIZIZ(map, str, callback);
        } else {
            PoiLiveServiceImpl.LIZ.LIZIZ(map, str, callback);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LJIIL(String str, String str2, HashMap logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJJIJ(str, str2, logMap);
        } else {
            PoiLiveServiceImpl.LIZ.LJIIL(str, str2, logMap);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LJIIZILJ(Bundle bundle, String str, String str2) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJJIJIIJI(bundle, str, str2);
        } else {
            PoiLiveServiceImpl.LIZ.LJIIZILJ(bundle, str, str2);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final String createBtmSourceToken(View view, String sourceBtm, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJIIIZ(view, sourceBtm, map);
        }
        return PoiLiveServiceImpl.LIZ.createBtmSourceToken(view, sourceBtm, map);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final JsonObject getBcmChain(View view, int i, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJIIJJI(view, i, z);
        }
        return PoiLiveServiceImpl.LIZ.getBcmChain(view, i, z);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final InterfaceC1618660s7B getLiveGoodsDetailDialogFragment(String url, boolean z, String uniqueKey) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.getLiveGoodsDetailDialogFragment(url, z, uniqueKey);
        }
        return PoiLiveServiceImpl.LIZ.getLiveGoodsDetailDialogFragment(url, z, uniqueKey);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final boolean handleEnterAction(String uniqueKey, Context context, String str) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJJIFFI(uniqueKey, context, str);
        }
        return PoiLiveServiceImpl.LIZ.handleEnterAction(uniqueKey, context, str);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final int registerLiveLifeMsgCenter(String str, JsonObject jsonObject, Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> jsEventDelegate) {
        Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.registerLiveLifeMsgCenter(str, jsonObject, jsEventDelegate);
        }
        return PoiLiveServiceImpl.LIZ.registerLiveLifeMsgCenter(str, jsonObject, jsEventDelegate);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void sendLog(String uniqueKey, String event, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJJIJL(uniqueKey, event, map);
        } else {
            PoiLiveServiceImpl.LIZ.sendLog(uniqueKey, event, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void setLiveActivity(FragmentActivity activity, String uniqueKey, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJJJI(activity, uniqueKey, z);
        } else {
            PoiLiveServiceImpl.LIZ.setLiveActivity(activity, uniqueKey, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final int unRegisterLiveLifeMsgCenter(String str, JsonObject jsonObject, Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> jsEventDelegate) {
        Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.unRegisterLiveLifeMsgCenter(str, jsonObject, jsEventDelegate);
        }
        return PoiLiveServiceImpl.LIZ.unRegisterLiveLifeMsgCenter(str, jsonObject, jsEventDelegate);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final String createBtmSourceToken(Activity activity, String sourceBtm, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJIIIIZZ(activity, sourceBtm, map);
        }
        return PoiLiveServiceImpl.LIZ.createBtmSourceToken(activity, sourceBtm, map);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void setEnterModuleName(String uniqueKey, String moduleName, String actionParams) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJJIZ(uniqueKey, moduleName, actionParams);
        } else {
            PoiLiveServiceImpl.LIZ.setEnterModuleName(uniqueKey, moduleName, actionParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final InterfaceC1618650s7A LJIILIIL(Context context, Bundle bundle, String uniqueKey, ILivePreviewBusinessBridge iLivePreviewBusinessBridge) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJIILJJIL(context, bundle, uniqueKey, iLivePreviewBusinessBridge);
        }
        return PoiLiveServiceImpl.LIZ.LJIILIIL(context, bundle, uniqueKey, iLivePreviewBusinessBridge);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LJIJJLI(Fragment fragment, Map map, String str, boolean z) {
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJI(fragment, map, str, z);
        } else {
            if (fragment == null) {
                return;
            }
            C1008860cFd.LJ(fragment, "c3253.d7772", map, str, z, 16);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final JsonObject postMsg(String str, JsonObject jsonObject, JsonObject jsonObject2, Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> jsEventDelegate) {
        Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.postMsg(str, jsonObject, jsonObject2, jsEventDelegate);
        }
        return PoiLiveServiceImpl.LIZ.postMsg(str, jsonObject, jsonObject2, jsEventDelegate);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final boolean registerBtmPage(View view, String btm, String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        if (this.LIZ) {
            LJJI();
            return C16IY.LIZ.LJJIJIIJIL(view, btm, str, map);
        }
        return PoiLiveServiceImpl.LIZ.registerBtmPage(view, btm, str, map);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void LIZLLL(String str, long j, String str2, InterfaceC2340831GdK interfaceC2340831GdK, String uniqueKey, String extraData) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LIZLLL(str, j, str2, interfaceC2340831GdK, uniqueKey, extraData);
        } else {
            PoiLiveServiceImpl.LIZ.LIZLLL(str, j, str2, interfaceC2340831GdK, uniqueKey, extraData);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void openMiniApp(String uniqueKey, Context context, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJJIIZI(uniqueKey, context, str, str3, str4);
        } else {
            PoiLiveServiceImpl.LIZ.openMiniApp(uniqueKey, context, str, str2, str3, str4);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void sendPoiLog(String eventName, Map<String, String> params, String str, Boolean bool, Boolean bool2, Integer num) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJJIJLIJ(eventName, params);
        } else {
            PoiLiveServiceImpl.LIZ.sendPoiLog(eventName, params, str, bool, bool2, num);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void jumpByPreviewCardInfo(String uniqueKey, String str, String str2, String eventFrom, Map<String, String> map, String clickFrom, String str3) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJJIIJ(uniqueKey, str, str2, eventFrom, map, clickFrom, str3);
        } else {
            PoiLiveServiceImpl.LIZ.jumpByPreviewCardInfo(uniqueKey, str, str2, eventFrom, map, clickFrom, str3);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveService
    public final void doExtremeShelfPreload(String uniqueKey, FragmentActivity activity, long j, String anchorId, String enterFromMerge, String enterMethod, String actionType, String enterLocalLifeParams) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(enterLocalLifeParams, "enterLocalLifeParams");
        if (this.LIZ) {
            LJJI();
            C16IY.LIZ.LJIIJ(uniqueKey, activity, j, anchorId, enterFromMerge, enterMethod, actionType, enterLocalLifeParams);
        } else {
            PoiLiveServiceImpl.LIZ.doExtremeShelfPreload(uniqueKey, activity, j, anchorId, enterFromMerge, enterMethod, actionType, enterLocalLifeParams);
        }
    }
}
