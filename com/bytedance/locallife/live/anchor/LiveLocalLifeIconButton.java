package com.bytedance.locallife.live.anchor;

import X.C1511300pK1;
import X.C1GFQ;
import X.C2238771Cd6;
import X.C2322351Foc;
import X.C2340341GcX;
import X.C2340771GdE;
import X.C2340811GdI;
import X.C2341111Gdm;
import X.InterfaceC1511230pJu;
import X.InterfaceC2340831GdK;
import X.InterfaceC2341091Gdk;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.room.handler.enterroom.EnterKey;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessSession;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.anchor.LiveLocalLifeIconButton;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LiveLocalLifeIconButton implements IExternalButton, ILivePreviewBusinessInject {
    public final Context a;
    public final String b;
    public final String c;
    public boolean d;
    public List<String> e;
    public ToolbarMatchInterface f;
    public Function0<Unit> g;
    public Function1<? super String, Unit> h;
    public boolean i;
    public ILivePreviewBusinessBridge j;
    public C2340771GdE k;
    public final C2340341GcX l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8001m;
    public final Lazy n;

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IBaseExternalButton
    public final View getButtonViewInMore() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IBaseExternalButton
    public final String getTargetButtonName() {
        return "GROUP_PURCHASE";
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final void onLoad() {
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final void onShow() {
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final void onViewDetached() {
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final void onViewWillDetach() {
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final View getView() {
        return ((C2341111Gdm) this.n.getValue()).LJ;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final void onUnload() {
        this.d = false;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.k = false;
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
    public final void onHide() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, ProfileManager.VERSION);
        linkedHashMap.put("life_icon_opt", ProfileManager.VERSION);
        C2340811GdI.LIZIZ(this.c, "live_life_icon_dismiss", linkedHashMap);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
    public final void onShow(ToolbarMatchInterface toolbarMatchInterface) {
        IExternalButton.DefaultImpls.onShow(this, toolbarMatchInterface);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
    public final void onBehaviorUpdate(String extraData) {
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        C2322351Foc.LIZ("life_icon_update", null);
        LIZJ("push", extraData, false);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1GdE, com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback, java.lang.Object] */
    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject
    public final ILiveEnterRoomCallback onBindBridge(ILivePreviewBusinessBridge bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        C2322351Foc.LIZ("life_icon_bind_preview", null);
        this.j = bridge;
        ?? r0 = new ILiveEnterRoomCallback() { // from class: X.1GdE
            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
            public final void onBeforeEnterRoom(ILivePreviewBusinessSession iLivePreviewBusinessSession) {
                ILiveEnterRoomCallback.DefaultImpls.onBeforeEnterRoom(this, iLivePreviewBusinessSession);
            }

            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
            public final ILiveEnterRoomParams getEnterParams(ILivePreviewBusinessSession session) throws JSONException {
                Intrinsics.checkNotNullParameter(session, "session");
                C2322351Foc.LIZ("life_icon_preview_enter", null);
                ILiveEnterRoomParams iLiveEnterRoomParamsSimple = ILiveEnterRoomParams.Companion.simple(EnterKey.PreviewLifeIcon.INSTANCE, "local_service");
                LiveLocalLifeIconButton liveLocalLifeIconButton = this.LIZ;
                Bundle businessBundle = iLiveEnterRoomParamsSimple.getBusinessBundle();
                JSONObject jSONObject = new JSONObject();
                LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(liveLocalLifeIconButton.c);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("from", "icon");
                jSONObject2.put("action", "open_shelf");
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("room_id", liveLocalLifeRoomInfoLIZLLL.getRoomId());
                jSONObject4.put("anchor_id", liveLocalLifeRoomInfoLIZLLL.getAnchorId());
                jSONObject4.put("icon_type", "house");
                jSONObject4.put("is_portrait", liveLocalLifeRoomInfoLIZLLL.isPortrait());
                jSONObject4.put("is_landscape_room", !liveLocalLifeRoomInfoLIZLLL.isPortrait());
                jSONObject4.put("enter_from_merge", liveLocalLifeRoomInfoLIZLLL.getEnterFromMerge());
                jSONObject4.put("action_type", liveLocalLifeRoomInfoLIZLLL.getActionType());
                jSONObject4.put("request_id", liveLocalLifeRoomInfoLIZLLL.getRequestId());
                jSONObject4.put("is_other_channel", liveLocalLifeRoomInfoLIZLLL.isOtherChannel());
                jSONObject4.put("enter_method", liveLocalLifeRoomInfoLIZLLL.getEnterMethod());
                jSONObject4.put("log_extra", liveLocalLifeRoomInfoLIZLLL.getLogExtra());
                jSONObject4.put("video_id", liveLocalLifeRoomInfoLIZLLL.getVideoId());
                jSONObject4.put("auto_open_shelf", false);
                jSONObject3.put(MiPushMessage.KEY_EXTRA, jSONObject4);
                jSONObject2.put("open_shelf_params", jSONObject3);
                jSONObject.put("preview_params", jSONObject2);
                businessBundle.putString("locallife_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return iLiveEnterRoomParamsSimple;
            }
        };
        this.k = r0;
        Intrinsics.checkNotNull(r0);
        return r0;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
    public final boolean onTriggerAnimation(long j) {
        InterfaceC2341091Gdk interfaceC2341091Gdk;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ != null && (interfaceC2341091Gdk = liveLocalLifeViewModelLIZ.y) != null) {
            interfaceC2341091Gdk.start();
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0165 A[Catch: Exception -> 0x029e, TryCatch #0 {Exception -> 0x029e, blocks: (B:60:0x0104, B:62:0x010a, B:64:0x010e, B:66:0x0114, B:68:0x011e, B:69:0x0123, B:71:0x0144, B:73:0x014a, B:75:0x0154, B:77:0x015a, B:79:0x0165, B:81:0x0171, B:83:0x017d, B:86:0x0184, B:88:0x0192, B:91:0x0199, B:93:0x01ac, B:94:0x01b0, B:96:0x01b6, B:97:0x01ba, B:99:0x01c0, B:100:0x01c4, B:102:0x01d1, B:106:0x01dc, B:108:0x01ee, B:109:0x01fb, B:111:0x0201, B:113:0x0207, B:115:0x0219, B:117:0x024f, B:119:0x025b, B:121:0x0264, B:123:0x026a, B:125:0x0274, B:127:0x027a), top: B:131:0x0104 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.anchor.LiveLocalLifeIconButton.LJII(java.lang.String, boolean):void");
    }

    public LiveLocalLifeIconButton(Context context, String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.a = context;
        this.b = roomId;
        this.c = uniqueKey;
        this.l = new C2340341GcX(context, uniqueKey);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 189));
    }

    public final void LIZJ(final String str, String str2, final boolean z) {
        long jLongValue;
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        InterfaceC1511230pJu interfaceC1511230pJu = (InterfaceC1511230pJu) LifeServiceManager.LIZ(InterfaceC1511230pJu.class);
        Long lLIZIZ = C2238771Cd6.LIZIZ(this.b, null, 7);
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        interfaceC1511230pJu.LIZLLL(str, jLongValue, null, new InterfaceC2340831GdK() { // from class: X.1Gd6
            @Override // X.InterfaceC2340831GdK
            public final void LIZ(C1618620s77 c1618620s77) {
                List<String> listLIZIZ;
                C1484910odS c1484910odSLIZ = c1618620s77.LIZ();
                if (c1484910odSLIZ != null) {
                    listLIZIZ = c1484910odSLIZ.LIZIZ();
                } else {
                    listLIZIZ = null;
                }
                if (listLIZIZ != null && !listLIZIZ.isEmpty() && C2321321Fmx.LJI(Long.parseLong(this.b), this.c)) {
                    C2322351Foc.LIZ("life_icon_request_show", null);
                    this.LJII(String.valueOf(c1618620s77), Intrinsics.areEqual(str, "push"));
                } else {
                    C2322351Foc.LIZ("life_icon_show_error", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("reasion", "dynamicIconUrl is null")));
                    this.LIZLLL(2, 5, "dynamicIconUrl is null");
                }
            }

            @Override // X.InterfaceC2340831GdK
            public final void onFailed(Throwable th) {
                boolean zBooleanValue;
                String str3;
                Boolean bool;
                String message = null;
                if (th != null) {
                    message = th.getMessage();
                }
                if (Intrinsics.areEqual(message, "empty data")) {
                    if (z) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
                        ILiveService liveService = TTLiveService.getLiveService();
                        if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("live_new_common_slot", Boolean.FALSE)) != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        if (zBooleanValue) {
                            str3 = ProfileManager.VERSION;
                        } else {
                            str3 = "0";
                        }
                        linkedHashMap.put("toolbar_server_ctrl", str3);
                        linkedHashMap.put("life_icon_opt", ProfileManager.VERSION);
                        C2340811GdI.LIZIZ(this.c, "live_life_performance_icon_first_abnormal_show", linkedHashMap);
                    }
                    C2322351Foc.LIZ("life_icon_show_error", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("reasion", message)));
                    this.LIZLLL(2, 4, "req failed");
                }
            }
        }, this.c, str2);
    }

    public final void LIZLLL(int i, int i2, String str) {
        if (i == 1) {
            ToolbarMatchInterface toolbarMatchInterface = this.f;
            if (toolbarMatchInterface != null) {
                toolbarMatchInterface.LIZJ(false);
            }
        } else {
            ToolbarMatchInterface toolbarMatchInterface2 = this.f;
            if (toolbarMatchInterface2 != null) {
                toolbarMatchInterface2.LIZJ(true);
            }
        }
        Disposable disposable = C1GFQ.d;
        if (disposable != null) {
            disposable.dispose();
        }
        Function1<? super String, Unit> function1 = this.h;
        if (function1 != null) {
            function1.invoke(str);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("error_code", String.valueOf(i2));
        linkedHashMap.put("life_icon_opt", ProfileManager.VERSION);
        C2340811GdI.LIZIZ(this.c, "live_life_icon_show_error", linkedHashMap);
    }
}
