package com.ss.android.ugc.aweme.live_ad;

import X.C19FI;
import X.C19G7;
import X.C19GF;
import X.C19GG;
import X.C19GI;
import X.C19GJ;
import X.C19GK;
import X.C19GM;
import X.C2419209Tf;
import X.C928880aAd;
import X.InterfaceC1449520niN;
import X.InterfaceC927250a80;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostLiveAdForSaas;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveFeedbackManager;
import com.bytedance.android.livehostapi.business.depend.livead.model.LiveFeedbackParams;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.live_ad.experiment.WindmillHandleBackendAB;
import com.ss.android.ugc.aweme.live_ad.model.WindmillBackendResp;
import com.ss.android.ugc.aweme.live_ad.room.LiveAdControllerProvider;
import com.ss.android.ugc.aweme.live_ad.room.controller.LiveAdRoomController;
import com.ss.android.ugc.aweme.live_ad.room.separate.SeparateAdControllerProvider;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class LiveAdHostService implements IHostLiveAd {
    @Override // com.bytedance.android.livehostapi.business.IHostLiveAdForSaas
    public final /* synthetic */ void action(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        IHostLiveAdForSaas.CC.$default$action(this, context, jSONObject, jSONObject2);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveAdForSaas
    public final /* synthetic */ void cancelDownload(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        IHostLiveAdForSaas.CC.$default$cancelDownload(this, context, jSONObject, jSONObject2);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveAd
    public String getHostDomain() {
        return "https://aweme.snssdk.com";
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveAdForSaas
    public final /* synthetic */ C19GI getLiveAdAnchorView(Context context, Bundle bundle) {
        IHostLiveAdForSaas.CC.$default$getLiveAdAnchorView(this, context, bundle);
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveAdForSaas
    public final /* synthetic */ void subscribe(Context context, JSONObject jSONObject, JSONObject jSONObject2, C19GJ c19gj) {
        IHostLiveAdForSaas.CC.$default$subscribe(this, context, jSONObject, jSONObject2, null);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveAdForSaas
    public final /* synthetic */ void unSubscribe(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        IHostLiveAdForSaas.CC.$default$unSubscribe(this, context, jSONObject, jSONObject2);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveAdForSaas
    public final /* synthetic */ void updateDownloadConfig(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        IHostLiveAdForSaas.CC.$default$updateDownloadConfig(this, context, jSONObject, jSONObject2);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveAd
    public void callInjectMessage() {
        C2419209Tf.LIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveAd
    public void callInjectAdController() {
        SeparateAdControllerProvider separateAdControllerProvider = SeparateAdControllerProvider.INSTANCE;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.injectRoomControllerProvider(separateAdControllerProvider);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveAd
    public void callInjectWindmillController() {
        LiveAdControllerProvider liveAdControllerProvider = LiveAdControllerProvider.INSTANCE;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.injectRoomControllerProvider(liveAdControllerProvider);
        }
        C2419209Tf.LIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveAd, X.InterfaceC921430Zyc
    public List<IBackendHandler> getRoomBackendHandlers() {
        return CollectionsKt__CollectionsJVMKt.listOf(new IBackendHandler() { // from class: X.19Fq
            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String LIZIZ() {
                return "data";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean LIZJ() {
                return IBackendHandler.CC.$default$isList(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean LJFF() {
                return IBackendHandler.CC.$default$getIntoMap(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final String getPath() {
                return "api_ad_v1_live_cmm";
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final /* synthetic */ boolean isPBWithoutBody() {
                return IBackendHandler.CC.$default$isPBWithoutBody(this);
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean returnOriginalResponse() {
                return true;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final Class<?> LIZLLL() {
                return WindmillBackendResp.class;
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final boolean enable() {
                Lazy lazy = WindmillHandleBackendAB.LIZ;
                return ((Boolean) WindmillHandleBackendAB.LIZ.getValue()).booleanValue();
            }

            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
            public final JSONObject LIZ(Bundle bundle) throws JSONException {
                String str;
                Map<String, String> reportParams;
                JSONObject jSONObject = new JSONObject();
                long j = 0;
                if (bundle != null && bundle.getLong("live_backend_roomid") > 0 && bundle != null) {
                    j = bundle.getLong("live_backend_roomid");
                }
                C19GO c19goLIZIZ = C19GG.LIZIZ(String.valueOf(j));
                String str2 = null;
                if (c19goLIZIZ != null) {
                    if (!c19goLIZIZ.LJIILIIL()) {
                        str2 = "";
                    } else {
                        IRoomState iRoomStateLJIIZILJ = c19goLIZIZ.LJIIZILJ();
                        if (iRoomStateLJIIZILJ != null && (reportParams = iRoomStateLJIIZILJ.getReportParams()) != null) {
                            str2 = reportParams.get("request_id");
                        }
                    }
                }
                String strLIZ = C19FO.LIZ.LIZ(j);
                if (ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(strLIZ)) {
                    str = "ad_enter";
                } else {
                    str = "enter";
                }
                jSONObject.put("open", true);
                jSONObject.put("from", str);
                jSONObject.put("room_id", j);
                jSONObject.put("action_extra", strLIZ);
                jSONObject.put("nature_req_id", str2);
                return jSONObject;
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveAd
    public void livePlayerReceivedBroadcastFinishMsg() {
        C19GM c19gm = C928880aAd.LIZ;
        Runnable runnable = c19gm.LIZLLL;
        if (runnable != null) {
            runnable.run();
            c19gm.LIZLLL = null;
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveAd
    public ILiveFeedbackManager createFeedbackManager(LiveFeedbackParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ILiveAdOuterService iLiveAdOuterServiceLJIIL = LiveAdOuterService.LJIIL();
        if (iLiveAdOuterServiceLJIIL != null) {
            return iLiveAdOuterServiceLJIIL.createFeedbackManager(params);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveAd
    public void putWebcastFeedRawAdStr(long j, String str) {
        InterfaceC927250a80 interfaceC927250a80LIZIZ = C928880aAd.LIZ.LIZIZ();
        if (interfaceC927250a80LIZIZ != null) {
            interfaceC927250a80LIZIZ.putFeedRawAdStr(j, str);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveAd
    public InterfaceC1449520niN getLiveAdLandingPageDialogFragment(Context context, Bundle bundle, FragmentManager fragmentManager) {
        LiveAdRoomController liveAdRoomControllerLIZ;
        C19GK c19gk;
        if (context == null || bundle == null || fragmentManager == null || (liveAdRoomControllerLIZ = C19GG.LIZ(null)) == null || (c19gk = liveAdRoomControllerLIZ.u) == null) {
            return null;
        }
        return c19gk.LJIJI(bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01b1  */
    @Override // com.bytedance.android.livehostapi.business.IHostLiveAd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.Pair<java.lang.Boolean, java.lang.String> handleOpenUrl(java.lang.String r18, boolean r19, android.content.Context r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live_ad.LiveAdHostService.handleOpenUrl(java.lang.String, boolean, android.content.Context):kotlin.Pair");
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveAd
    public Boolean openMiniApp(Context context, String str, boolean z, Map<String, String> map) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        C19FI c19fi = C928880aAd.LIZ.LIZ;
        String str17 = null;
        if (c19fi == null) {
            return null;
        }
        C19GF c19gf = new C19GF();
        if (map != null) {
            str2 = map.get("position");
        } else {
            str2 = null;
        }
        c19gf.LIZ = str2;
        String str18 = "";
        if (map == null || (str3 = map.get("enterFrom")) == null) {
            str3 = "";
        }
        c19gf.LIZIZ = str3;
        if (map != null && (str16 = map.get(Scene.SCENE_SERVICE)) != null) {
            str18 = str16;
        }
        c19gf.LIZJ = str18;
        if (map != null) {
            str4 = map.get("groupId");
        } else {
            str4 = null;
        }
        c19gf.LJFF = str4;
        if (map != null) {
            str5 = map.get("subScene");
        } else {
            str5 = null;
        }
        c19gf.LIZLLL = str5;
        if (map != null) {
            str6 = map.get("openFrom");
        } else {
            str6 = null;
        }
        c19gf.LJ = str6;
        if (map != null) {
            str7 = map.get("live_room_id");
        } else {
            str7 = null;
        }
        c19gf.LJIIIIZZ = str7;
        if (map != null) {
            str8 = map.get("live_url");
        } else {
            str8 = null;
        }
        c19gf.LJIIIZ = str8;
        if (map != null) {
            str9 = map.get("launch_from");
        } else {
            str9 = null;
        }
        c19gf.LJI = str9;
        if (map != null) {
            str10 = map.get("location");
        } else {
            str10 = null;
        }
        c19gf.LJII = str10;
        if (map != null) {
            str11 = map.get("live_user_avatar");
        } else {
            str11 = null;
        }
        c19gf.LJIIJ = str11;
        if (map != null) {
            str12 = map.get("live_user_name");
        } else {
            str12 = null;
        }
        c19gf.LJIIJJI = str12;
        if (map != null) {
            str13 = map.get("request_id");
        } else {
            str13 = null;
        }
        c19gf.LJIIL = str13;
        if (map != null) {
            str14 = map.get("enter_from_merge");
        } else {
            str14 = null;
        }
        c19gf.LJIILIIL = str14;
        if (map != null) {
            str15 = map.get("enter_method");
        } else {
            str15 = null;
        }
        c19gf.LJIILJJIL = str15;
        if (map != null) {
            str17 = map.get("action_type");
        }
        c19gf.LJIILL = str17;
        C19G7 c19g7 = new C19G7();
        c19g7.LIZLLL = c19gf.LIZLLL;
        c19g7.LIZ = c19gf.LIZ;
        c19g7.LIZIZ = c19gf.LIZIZ;
        c19g7.LIZJ = c19gf.LIZJ;
        c19g7.LJI = c19gf.LJ;
        c19g7.LJII = c19gf.LJFF;
        c19g7.LJIIIIZZ = c19gf.LJIIIIZZ;
        c19g7.LJIIIZ = c19gf.LJIIIZ;
        c19g7.LJIIJ = c19gf.LJIIJ;
        c19g7.LJIIJJI = c19gf.LJIIJJI;
        c19g7.LJ = c19gf.LJI;
        c19g7.LJFF = c19gf.LJII;
        c19g7.LJIIL = c19gf.LJIIL;
        c19g7.LJIILIIL = c19gf.LJIILIIL;
        c19g7.LJIILJJIL = c19gf.LJIILJJIL;
        c19g7.LJIILL = c19gf.LJIILL;
        return c19fi.openMiniApp(context, str, z, c19g7);
    }
}
