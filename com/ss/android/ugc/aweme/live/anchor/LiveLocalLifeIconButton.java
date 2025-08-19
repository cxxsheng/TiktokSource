package com.ss.android.ugc.aweme.live.anchor;

import X.C1GFV;
import X.C2238781Cd7;
import X.C2322381Fof;
import X.C2340371Gca;
import X.C2340781GdF;
import X.C2340821GdJ;
import X.C857530Xdk;
import X.InterfaceC2340831GdK;
import X.InterfaceC2341101Gdl;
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
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.live.anchor.LiveLocalLifeIconButton;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import com.ss.android.ugc.aweme.poi.service.IPoiLiveService;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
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
    public C2340781GdF k;
    public final C2340371Gca l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11019m;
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
        return ((LiveLocalLifeAnchorViewWebpDelegate) this.n.getValue()).LJ;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final void onUnload() {
        this.d = false;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.k = false;
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
    public final void onHide() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, ProfileManager.VERSION);
        linkedHashMap.put("life_icon_opt", ProfileManager.VERSION);
        C2340821GdJ.LIZIZ(this.c, "live_life_icon_dismiss", linkedHashMap);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
    public final void onShow(ToolbarMatchInterface toolbarMatchInterface) {
        IExternalButton.DefaultImpls.onShow(this, toolbarMatchInterface);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
    public final void onBehaviorUpdate(String extraData) {
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        C2322381Fof.LIZ("life_icon_update", null);
        LIZJ("push", extraData, false);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1GdF, com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback, java.lang.Object] */
    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject
    public final ILiveEnterRoomCallback onBindBridge(ILivePreviewBusinessBridge bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        C2322381Fof.LIZ("life_icon_bind_preview", null);
        this.j = bridge;
        ?? r0 = new ILiveEnterRoomCallback() { // from class: X.1GdF
            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
            public final void onBeforeEnterRoom(ILivePreviewBusinessSession iLivePreviewBusinessSession) {
                ILiveEnterRoomCallback.DefaultImpls.onBeforeEnterRoom(this, iLivePreviewBusinessSession);
            }

            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
            public final ILiveEnterRoomParams getEnterParams(ILivePreviewBusinessSession session) throws JSONException {
                Intrinsics.checkNotNullParameter(session, "session");
                C2322381Fof.LIZ("life_icon_preview_enter", null);
                ILiveEnterRoomParams iLiveEnterRoomParamsSimple = ILiveEnterRoomParams.Companion.simple(EnterKey.PreviewLifeIcon.INSTANCE, "local_service");
                LiveLocalLifeIconButton liveLocalLifeIconButton = this.LIZ;
                Bundle businessBundle = iLiveEnterRoomParamsSimple.getBusinessBundle();
                JSONObject jSONObject = new JSONObject();
                LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(liveLocalLifeIconButton.c);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("from", "icon");
                jSONObject2.put("action", "open_shelf");
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("room_id", liveLocalLifeRoomInfoLJFF.getRoomId());
                jSONObject4.put("anchor_id", liveLocalLifeRoomInfoLJFF.getAnchorId());
                jSONObject4.put("icon_type", "house");
                jSONObject4.put("is_portrait", liveLocalLifeRoomInfoLJFF.isPortrait());
                jSONObject4.put("is_landscape_room", !liveLocalLifeRoomInfoLJFF.isPortrait());
                jSONObject4.put("enter_from_merge", liveLocalLifeRoomInfoLJFF.getEnterFromMerge());
                jSONObject4.put("action_type", liveLocalLifeRoomInfoLJFF.getActionType());
                jSONObject4.put("request_id", liveLocalLifeRoomInfoLJFF.getRequestId());
                jSONObject4.put("is_other_channel", liveLocalLifeRoomInfoLJFF.isOtherChannel());
                jSONObject4.put("enter_method", liveLocalLifeRoomInfoLJFF.getEnterMethod());
                jSONObject4.put("log_extra", liveLocalLifeRoomInfoLJFF.getLogExtra());
                jSONObject4.put("video_id", liveLocalLifeRoomInfoLJFF.getVideoId());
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
        InterfaceC2341101Gdl interfaceC2341101Gdl;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.c);
        if (liveLocalLifeViewModelLIZ != null && (interfaceC2341101Gdl = liveLocalLifeViewModelLIZ.y) != null) {
            interfaceC2341101Gdl.start();
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0180 A[Catch: Exception -> 0x02ba, TryCatch #0 {Exception -> 0x02ba, blocks: (B:60:0x0114, B:62:0x011a, B:64:0x011e, B:66:0x0124, B:68:0x012e, B:69:0x0133, B:71:0x015f, B:73:0x0165, B:75:0x016f, B:77:0x0175, B:79:0x0180, B:81:0x018c, B:83:0x0198, B:86:0x019f, B:88:0x01ae, B:91:0x01b5, B:93:0x01c9, B:94:0x01cd, B:96:0x01d3, B:97:0x01d7, B:99:0x01dd, B:100:0x01e1, B:102:0x01ed, B:106:0x01f8, B:108:0x020a, B:109:0x0217, B:111:0x021d, B:113:0x0223, B:115:0x0235, B:117:0x026b, B:119:0x0277, B:121:0x0280, B:123:0x0286, B:125:0x0290, B:127:0x0296), top: B:131:0x0114 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(java.lang.String r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 715
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.anchor.LiveLocalLifeIconButton.LJII(java.lang.String, boolean):void");
    }

    public LiveLocalLifeIconButton(Context context, String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.a = context;
        this.b = roomId;
        this.c = uniqueKey;
        this.l = new C2340371Gca(context, uniqueKey);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 277));
    }

    public final void LIZJ(final String str, String str2, final boolean z) {
        long jLongValue;
        IPoiLiveService iPoiLiveServiceLJIL = PoiLiveServiceDelegate.LJIL();
        Long lLIZIZ = C2238781Cd7.LIZIZ(this.b, null, 7);
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        iPoiLiveServiceLJIL.LIZLLL(str, jLongValue, null, new InterfaceC2340831GdK() { // from class: X.1Gd7
            @Override // X.InterfaceC2340831GdK
            public final void LIZ(C1618620s77 c1618620s77) {
                List<String> listLIZIZ;
                C1484910odS c1484910odSLIZ = c1618620s77.LIZ();
                if (c1484910odSLIZ != null) {
                    listLIZIZ = c1484910odSLIZ.LIZIZ();
                } else {
                    listLIZIZ = null;
                }
                if (listLIZIZ != null && !listLIZIZ.isEmpty() && C1FZO.LJI(Long.parseLong(this.b), this.c)) {
                    C2322381Fof.LIZ("life_icon_request_show", null);
                    this.LJII(c1618620s77.toString(), Intrinsics.areEqual(str, "push"));
                } else {
                    C2322381Fof.LIZ("life_icon_show_error", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("reasion", "dynamicIconUrl is null")));
                    this.LIZLLL(2, 5, "dynamicIconUrl is null");
                }
            }

            @Override // X.InterfaceC2340831GdK
            public final void onFailed(Throwable th) {
                String message;
                boolean zBooleanValue;
                String str3;
                Boolean bool;
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                if (Intrinsics.areEqual(message, "empty data")) {
                    if (z) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        LiveLocalLifeUtil liveLocalLifeUtil = LiveLocalLifeUtil.LIZ;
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
                        C2340821GdJ.LIZIZ(this.c, "live_life_performance_icon_first_abnormal_show", linkedHashMap);
                    }
                    C2322381Fof.LIZ("life_icon_show_error", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("reasion", message)));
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
        Function1<? super String, Unit> function1 = this.h;
        if (function1 != null) {
            function1.invoke(str);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("error_code", String.valueOf(i2));
        linkedHashMap.put("life_icon_opt", ProfileManager.VERSION);
        C2340821GdJ.LIZIZ(this.c, "live_life_icon_show_error", linkedHashMap);
        Disposable disposable = C1GFV.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }
}
