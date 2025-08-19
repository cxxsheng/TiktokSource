package com.bytedance.android.xr.fusion;

import X.AbstractC1814050xCK;
import X.AbstractC1814990xDq;
import X.AbstractC1816050xFY;
import X.C0OA2;
import X.C1811620x8P;
import X.C1812010x92;
import X.C1812100x9B;
import X.C1812380x9d;
import X.C1812410x9g;
import X.C1814060xCL;
import X.C1814070xCM;
import X.C1814420xCv;
import X.C1814770xDU;
import X.C1814820xDZ;
import X.C1814980xDp;
import X.C1815710xF0;
import X.C1816900xGv;
import X.C1817500xHt;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1824620xTN;
import X.InterfaceC1811290x7s;
import X.InterfaceC1811550x8I;
import X.InterfaceC1812000x91;
import X.InterfaceC1813140xAr;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.awemepaas_adapt.DefaultIMXrtcFlavorService;
import com.bytedance.android.xr.awemepaas_adapt.IIMXrtcFlavorService;
import com.bytedance.android.xr.business.audio.AudioOutputSelectPanel;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.XrModifyVolumeDialog;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.fusion.presenter.AVCallPresenter;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class AvCallViewDelegate$getComponentListener$1 extends C1812100x9B {
    public final /* synthetic */ AvCallViewDelegate LIZ;

    @Override // X.C1812100x9B
    public final void LJJIIJZLJL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final void LJJIIZI() {
        XrRoomInfo xrRoomInfo = this.LIZ.e;
        if (xrRoomInfo != null) {
            xrRoomInfo.LJIIIZ().LJIIJ(1, "", !xrRoomInfo.LJIIIZ().LJ());
        }
    }

    public AvCallViewDelegate$getComponentListener$1(AvCallViewDelegate avCallViewDelegate) {
        this.LIZ = avCallViewDelegate;
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJIIJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.LJJLIIIJILLIZJL(view, true);
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJJIIZI();
    }

    @Override // X.C1812100x9B
    public final void LJJIIZ(InterfaceC1811290x7s handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ.k4 = handler;
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJJIIZI();
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.LIZ.LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.LJIIL();
        }
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJIIIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.LJJLIIIJJI("more_button", Boolean.FALSE, true);
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.LIZ.LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.LJIIL();
        }
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJIILJJIL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.LJJLIIIJJI("bottom_box", Boolean.TRUE, true);
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.LIZ.LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.LJIIL();
        }
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJJI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.LJJLI();
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.LIZ.LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.LJIIL();
        }
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LIZIZ(View view) {
        AbstractC1814990xDq abstractC1814990xDq;
        AbstractC1814990xDq abstractC1814990xDq2;
        Intrinsics.checkNotNullParameter(view, "view");
        XrRoomInfo xrRoomInfo = this.LIZ.e;
        if (xrRoomInfo != null && (abstractC1814990xDq = xrRoomInfo.LJJIIZ) != null && abstractC1814990xDq.LJIIIZ()) {
            C1814420xCv c1814420xCv = new C1814420xCv(false, Boolean.FALSE, Integer.valueOf(VoipStatus.CANCELLED.getValue()), "211", "cancel_at_wait_to_close");
            XrRoomInfo xrRoomInfo2 = this.LIZ.e;
            if (xrRoomInfo2 != null && (abstractC1814990xDq2 = xrRoomInfo2.LJJIIZ) != null) {
                abstractC1814990xDq2.LIZIZ(c1814420xCv);
                return;
            }
            return;
        }
        this.LIZ.LJJLIIIIJ();
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJ(View view) {
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        String roomId;
        ServerRoom serverRoom;
        Intrinsics.checkNotNullParameter(view, "view");
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJIILLIIL()) {
            XrToast xrToast = XrToast.a;
            XrRoomInfo xrRoomInfo = this.LIZ.e;
            if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
                roomId = serverRoom.getRoomId();
            } else {
                roomId = null;
            }
            XrToast.LIZLLL(xrToast, roomId, R.string.__res_0x7f11ba7a, ToastType.TYPE_NORMAL, null, 8);
            return;
        }
        XrRoomInfo xrRoomInfo2 = this.LIZ.e;
        if (xrRoomInfo2 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo2.LJIJJLI()) != null) {
            xrGameSceneManagerLJIJJLI.LJIJJ(AFLambdaS394S0000000_36.get$arr$(17), true);
        }
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJIIIIZZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1812010x92 c1812010x92 = this.LIZ.E;
        if (c1812010x92 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentController");
            c1812010x92 = null;
        }
        InterfaceC1812000x91 interfaceC1812000x91LIZIZ = c1812010x92.LIZIZ();
        if (interfaceC1812000x91LIZIZ != null) {
            AvCallViewDelegate avCallViewDelegate = this.LIZ;
            AvCallPanelContainer avCallPanelContainer = avCallViewDelegate.A;
            if (avCallPanelContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                avCallPanelContainer = null;
            }
            if (Intrinsics.areEqual(interfaceC1812000x91LIZIZ, avCallPanelContainer.LJIJ())) {
                AvCallPanelContainer avCallPanelContainer2 = avCallViewDelegate.A;
                if (avCallPanelContainer2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                    avCallPanelContainer2 = null;
                }
                if ((avCallPanelContainer2 instanceof AvCallPanelContainer) && avCallPanelContainer2 != null) {
                    boolean z = avCallPanelContainer2.LJJZZI;
                    if (z) {
                        boolean z2 = !z;
                        avCallPanelContainer2.LJJZZI = z2;
                        avCallPanelContainer2.LJJIJIIJI(z2);
                        return;
                    }
                    AvCallViewDelegate.LJJLIIIJL(avCallViewDelegate, view, false, null, 30);
                    return;
                }
                return;
            }
            AvCallViewDelegate.LJJLIIIJL(avCallViewDelegate, view, false, null, 30);
        }
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJIIL(View view) throws JSONException {
        String roomId;
        ServerRoom serverRoom;
        Intrinsics.checkNotNullParameter(view, "view");
        String str = C1817500xHt.LIZ;
        XrRoomInfo xrRoomInfo = this.LIZ.e;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        JSONObject jSONObject = new JSONObject();
        if (roomId != null) {
            try {
                jSONObject.put("room_id", roomId);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplclret1e", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        C1817500xHt.LJJIIZI("livesdk_click_co_play_return", jSONObject);
        XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(this.LIZ, 95);
        xrFeedShareSceneManager.getClass();
        XrFeedShareSceneManager.LIZIZ(aLambdaS867S0100000_36);
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJIILL(View view) {
        String strLJIIZILJ;
        ServerRoom serverRoom;
        Long hostUid;
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        XrRoomInfo xrRoomInfo = this.LIZ.e;
        String str = "0";
        if (xrRoomInfo == null || (strLJIIZILJ = xrRoomInfo.LJIIZILJ()) == null) {
            strLJIIZILJ = "0";
        }
        XrRoomInfo xrRoomInfo2 = this.LIZ.e;
        if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null && (hostUid = serverRoom.getHostUid()) != null && (string = hostUid.toString()) != null) {
            str = string;
        }
        XrAvCallActivity xrAvCallActivity = this.LIZ.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_redirect?entry=together_see_report&url_query=object_id%3D");
        sb.append(strLJIIZILJ);
        sb.append("%26owner_id%3D");
        sb.append(str);
        sb.append("%26enter_from%3D");
        sb.append("together_see_room");
        SmartRouter.buildRoute(xrAvCallActivity, StringBuilderCache.release(sb)).open();
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.LIZ.LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.LJIIL();
        }
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJIILLIIL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1812010x92 c1812010x92 = this.LIZ.E;
        if (c1812010x92 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentController");
            c1812010x92 = null;
        }
        InterfaceC1812000x91 interfaceC1812000x91LIZIZ = c1812010x92.LIZIZ();
        if (interfaceC1812000x91LIZIZ != null) {
            AvCallViewDelegate avCallViewDelegate = this.LIZ;
            AvCallPanelContainer avCallPanelContainer = avCallViewDelegate.A;
            if (avCallPanelContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                avCallPanelContainer = null;
            }
            if (Intrinsics.areEqual(interfaceC1812000x91LIZIZ, avCallPanelContainer.LJIJ())) {
                AvCallPanelContainer avCallPanelContainer2 = avCallViewDelegate.A;
                if (avCallPanelContainer2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
                    avCallPanelContainer2 = null;
                }
                if ((avCallPanelContainer2 instanceof AvCallPanelContainer) && avCallPanelContainer2 != null) {
                    boolean z = !avCallPanelContainer2.LJJZZI;
                    avCallPanelContainer2.LJJZZI = z;
                    avCallPanelContainer2.LJJIJIIJI(z);
                }
            }
        }
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJIIZILJ(View view) {
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrGameSceneManager xrGameSceneManagerLJIJJLI2;
        Intrinsics.checkNotNullParameter(view, "view");
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJIILLIIL()) {
            AvCallViewDelegate avCallViewDelegate = this.LIZ;
            avCallViewDelegate.LJJIIZ();
            if (avCallViewDelegate.e != null) {
                avCallViewDelegate.LJJIJLIJ().getClass();
                AbstractC1816050xFY.LJIILIIL();
                avCallViewDelegate.a.finish();
                return;
            }
            return;
        }
        XrRoomInfo xrRoomInfo = this.LIZ.e;
        if (xrRoomInfo == null || (xrGameSceneManagerLJIJJLI = xrRoomInfo.LJIJJLI()) == null || !xrGameSceneManagerLJIJJLI.LJIIJ()) {
            return;
        }
        XrRoomInfo xrRoomInfo2 = this.LIZ.e;
        if (xrRoomInfo2 != null && (xrGameSceneManagerLJIJJLI2 = xrRoomInfo2.LJIJJLI()) != null) {
            xrGameSceneManagerLJIJJLI2.LIZJ(111, false, false, AFLambdaS394S0000000_36.get$arr$(14));
        }
        this.LIZ.LJJIJLIJ().getClass();
        AbstractC1816050xFY.LJIILIIL();
        this.LIZ.a.finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(android.view.View r9) throws org.json.JSONException {
        /*
            r8 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.bytedance.android.xr.fusion.AvCallViewDelegate r5 = r8.LIZ
            r5.getClass()
            java.lang.String r0 = X.C1817500xHt.LIZ
            boolean r0 = r5.LJJJLIIL()
            java.lang.String r3 = "0"
            java.lang.String r6 = "1"
            if (r0 == 0) goto L45
            r7 = r6
        L17:
            boolean r0 = r5.LJJJJZI()
            if (r0 == 0) goto L1e
            r3 = r6
        L1e:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r5.e
            if (r0 == 0) goto L42
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
            if (r0 == 0) goto L42
            java.lang.Integer r2 = r0.getCallType()
            com.bytedance.android.xr.xrsdk_api.model.CallType r0 = com.bytedance.android.xr.xrsdk_api.model.CallType.Call_TYPE_1V1
            int r1 = r0.getValue()
            if (r2 == 0) goto L42
            int r0 = r2.intValue()
            if (r0 != r1) goto L42
            java.lang.String r2 = "personal"
        L3a:
            java.lang.String r1 = "calling_page"
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            goto L47
        L42:
            java.lang.String r2 = "group"
            goto L3a
        L45:
            r7 = r3
            goto L17
        L47:
            java.lang.String r0 = "enter_from"
            r4.put(r0, r1)     // Catch: org.json.JSONException -> L5c
            java.lang.String r0 = "is_answer"
            r4.put(r0, r7)     // Catch: org.json.JSONException -> L5c
            java.lang.String r0 = "is_host"
            r4.put(r0, r3)     // Catch: org.json.JSONException -> L5c
            java.lang.String r0 = "chat_type"
            r4.put(r0, r2)     // Catch: org.json.JSONException -> L5c
            goto L66
        L5c:
            r3 = move-exception
            java.lang.String r2 = "c.b.a.x.bu.ev.xr"
            java.lang.String r1 = "lvicalclbeabute"
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r1, r0, r6)
        L66:
            java.lang.String r0 = "video_call_click_beauty_button"
            X.C1817500xHt.LJJIIZI(r0, r4)
            X.0Jdm r2 = X.C500830Jdm.LIZ
            kotlin.jvm.internal.ALambdaS860S0100000_29 r1 = new kotlin.jvm.internal.ALambdaS860S0100000_29
            r0 = 47
            r1.<init>(r5, r0)
            X.C500830Jdm.LIZIZ(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallViewDelegate$getComponentListener$1.LJIJ(android.view.View):void");
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJIJI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        AvCallPanelContainer avCallPanelContainer = this.LIZ.A;
        if (avCallPanelContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
            avCallPanelContainer = null;
        }
        if ((avCallPanelContainer instanceof AvCallPanelContainer) && avCallPanelContainer != null) {
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "AvCallPanelContainer", "tryShowCustomerIMPage", 1);
            avCallPanelContainer.LJJIIZ();
            Context context = avCallPanelContainer.LIZ;
            if (context instanceof Activity) {
                ((Activity) context).getWindow().setSoftInputMode(0);
            }
            if (avCallPanelContainer.LJJZZI) {
                avCallPanelContainer.LJJZZI = false;
                avCallPanelContainer.LJJIJIIJI(false);
            }
            FrameLayout frameLayout = avCallPanelContainer.LJJLIIIJLLLLLLLZ;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            FrameLayout frameLayout2 = avCallPanelContainer.LJJLIIIJLLLLLLLZ;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS40S0100000_2(avCallPanelContainer, 1000));
            }
            InterfaceC1813140xAr mainProxy = XQContext.INSTANCE.getMainProxy();
            if (mainProxy != null) {
                mainProxy.LJ(new ALambdaS920S0100000_36(avCallPanelContainer, 12));
            }
        }
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJIJJLI(View view) {
        String strLJIIZILJ;
        XrEvnModel xrEvnModel;
        Intrinsics.checkNotNullParameter(view, "view");
        XrRoomInfo xrRoomInfo = this.LIZ.e;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null) {
            String value = XrMobEnterMethod.CHAT_CALL_DETAIL_ANSWER_BTN.getValue();
            String value2 = XrMobEnterFrom.CHAT_CALL_DETAIL.getValue();
            XrMobParams mobParams = xrEvnModel.getMobParams();
            if (mobParams != null) {
                mobParams.setPreviousPageEnterMethod(mobParams.getEnterMethod());
                mobParams.setEnterMethod(value);
                mobParams.setEnterFrom(value2);
            } else {
                xrEvnModel.setMobParams(new XrMobParams(value2, value, null, null));
            }
        }
        XrRoomInfo xrRoomInfo2 = this.LIZ.e;
        if (xrRoomInfo2 == null || (strLJIIZILJ = xrRoomInfo2.LJIIZILJ()) == null) {
            strLJIIZILJ = "";
        }
        C1824620xTN.LIZ(strLJIIZILJ, new ALambdaS310S0300000_36(this.LIZ, this, view, 7), AFLambdaS334S0000000_36.get$arr$(192));
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LIZJ(View view) throws JSONException {
        Long sharing_user;
        String roomId;
        String enterFromForFeed;
        String str;
        String str2;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        ServerRoom serverRoom;
        ItemSharingParam itemSharingParam;
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.LIZ.LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.LJIIIZ();
        }
        C0OA2 c0oa2 = ((C1811620x8P) this.LIZ.f7381O.getValue()).LIZ;
        if (c0oa2 != null) {
            c0oa2.LIZLLL();
        }
        String str3 = C1817500xHt.LIZ;
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
        String enterFromForFeed2 = null;
        if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null) {
            sharing_user = itemSharingParam.getSharing_user();
        } else {
            sharing_user = null;
        }
        String strValueOf = String.valueOf(sharing_user);
        XrRoomInfo xrRoomInfo = this.LIZ.e;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        XrRoomInfo xrRoomInfo2 = this.LIZ.e;
        if (xrRoomInfo2 != null && (xrEvnModel2 = xrRoomInfo2.LJI) != null) {
            enterFromForFeed = xrEvnModel2.getEnterFromForFeed();
        } else {
            enterFromForFeed = null;
        }
        String str4 = "call";
        if (enterFromForFeed != null) {
            XrRoomInfo xrRoomInfo3 = this.LIZ.e;
            if (xrRoomInfo3 != null && (xrEvnModel = xrRoomInfo3.LJI) != null) {
                enterFromForFeed2 = xrEvnModel.getEnterFromForFeed();
            }
        } else {
            enterFromForFeed2 = this.LIZ.e != null ? "call" : "chat_room";
        }
        String str5 = "anchor";
        if (XrFeedShareSceneManager.LJIL()) {
            str = "anchor";
        } else {
            str = "guest";
        }
        if (!XrFeedShareSceneManager.LJIL()) {
            str5 = "guest";
        }
        if (XrFeedShareSceneManager.LJJI()) {
            str2 = "co_play_watch";
        } else {
            str2 = "co_play_game";
        }
        if (this.LIZ.e == null) {
            str4 = "chat_room";
        }
        C1817500xHt.LJIIJ(strValueOf, roomId, enterFromForFeed2, str, str5, str4, str2);
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LIZLLL(View view) {
        IIMXrtcFlavorService iIMXrtcFlavorServiceLIZJ;
        boolean z;
        Long sharing_user;
        String roomId;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        ServerRoom serverRoom;
        ItemSharingParam itemSharingParam;
        String roomId2;
        XrGameSceneManager xrGameSceneManagerLJIJJLI2;
        ServerRoom serverRoom2;
        XrGameSceneManager xrGameSceneManagerLJIJJLI3;
        Intrinsics.checkNotNullParameter(view, "view");
        AvCallViewDelegate avCallViewDelegate = this.LIZ;
        avCallViewDelegate.getClass();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMXrtcFlavorService.class, false);
        if (serviceFromMap != null) {
            iIMXrtcFlavorServiceLIZJ = (IIMXrtcFlavorService) serviceFromMap;
        } else {
            iIMXrtcFlavorServiceLIZJ = DefaultIMXrtcFlavorService.LIZJ();
        }
        iIMXrtcFlavorServiceLIZJ.LIZ();
        XrRoomInfo xrRoomInfo = avCallViewDelegate.e;
        if (xrRoomInfo != null && (xrGameSceneManagerLJIJJLI3 = xrRoomInfo.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI3.LJIIJ()) {
            z = true;
        } else {
            z = false;
        }
        String strLJI = null;
        if (z) {
            String str6 = C1817500xHt.LIZ;
            XrRoomInfo xrRoomInfo2 = avCallViewDelegate.e;
            if (xrRoomInfo2 != null && (serverRoom2 = xrRoomInfo2.LIZJ) != null) {
                roomId2 = serverRoom2.getRoomId();
            } else {
                roomId2 = null;
            }
            XrRoomInfo xrRoomInfo3 = avCallViewDelegate.e;
            if (xrRoomInfo3 != null && (xrGameSceneManagerLJIJJLI2 = xrRoomInfo3.LJIJJLI()) != null) {
                strLJI = xrGameSceneManagerLJIJJLI2.LJI();
            }
            C1817500xHt.LJIIJJI(null, roomId2, null, null, strLJI, null, null, "co_play_game", null, 877);
            XrFeedShareSceneManager.a.getClass();
            XrFeedShareSceneManager.LJJJJ();
            return;
        }
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
        if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null) {
            sharing_user = itemSharingParam.getSharing_user();
        } else {
            sharing_user = null;
        }
        String str7 = C1817500xHt.LIZ;
        String strValueOf = String.valueOf(sharing_user);
        XrRoomInfo xrRoomInfo4 = avCallViewDelegate.e;
        if (xrRoomInfo4 != null && (serverRoom = xrRoomInfo4.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        long jLIZJ = XrUserManager.LIZJ();
        if (sharing_user != null && sharing_user.longValue() == jLIZJ) {
            str = "anchor";
        } else {
            str = "guest";
        }
        if (!XrFeedShareSceneManager.LJIL()) {
            str2 = "call";
        } else {
            str2 = null;
        }
        String str8 = "click";
        if (!XrFeedShareSceneManager.LJIL()) {
            str3 = "click";
        } else {
            str3 = null;
        }
        if (XrFeedShareSceneManager.LJIL()) {
            str8 = null;
        }
        XrRoomInfo xrRoomInfo5 = avCallViewDelegate.e;
        if (xrRoomInfo5 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo5.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJII()) {
            str4 = "co_play_game";
        } else {
            str4 = "co_play_watch";
        }
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = avCallViewDelegate.LJJJ();
        if (interfaceC1811550x8ILJJJ != null && interfaceC1811550x8ILJJJ.LIZJ()) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        C1817500xHt.LJIIJJI(strValueOf, roomId, str, "call", str2, str3, str8, str4, str5, 512);
        XrFeedShareSceneManager.LJJJJIZL();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(android.view.View r10) throws org.json.JSONException {
        /*
            r9 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.bytedance.android.xr.fusion.AvCallViewDelegate r4 = r9.LIZ
            r4.getClass()
            java.lang.String r0 = X.C1817500xHt.LIZ
            boolean r0 = r4.LJJJLIIL()
            java.lang.String r7 = "0"
            java.lang.String r6 = "1"
            if (r0 == 0) goto L47
            r8 = r6
        L17:
            boolean r0 = r4.LJJJJZI()
            if (r0 == 0) goto L1e
            r7 = r6
        L1e:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r4.e
            if (r0 == 0) goto L44
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
            if (r0 == 0) goto L44
            java.lang.Integer r2 = r0.getCallType()
            com.bytedance.android.xr.xrsdk_api.model.CallType r0 = com.bytedance.android.xr.xrsdk_api.model.CallType.Call_TYPE_1V1
            int r1 = r0.getValue()
            if (r2 == 0) goto L44
            int r0 = r2.intValue()
            if (r0 != r1) goto L44
            java.lang.String r3 = "personal"
        L3a:
            java.lang.String r1 = r4.c
            com.bytedance.android.xr.group.room.XrRoomInfo r2 = r4.e
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            goto L49
        L44:
            java.lang.String r3 = "group"
            goto L3a
        L47:
            r8 = r7
            goto L17
        L49:
            java.lang.String r0 = "is_answer"
            r5.put(r0, r8)     // Catch: org.json.JSONException -> L69
            java.lang.String r0 = "is_host"
            r5.put(r0, r7)     // Catch: org.json.JSONException -> L69
            java.lang.String r0 = "chat_type"
            r5.put(r0, r3)     // Catch: org.json.JSONException -> L69
            if (r1 == 0) goto L5f
            java.lang.String r0 = "room_id"
            r5.put(r0, r1)     // Catch: org.json.JSONException -> L69
        L5f:
            java.lang.String r1 = "media_type"
            java.lang.String r0 = X.C1816950xH0.LIZLLL(r2)     // Catch: org.json.JSONException -> L69
            r5.put(r1, r0)     // Catch: org.json.JSONException -> L69
            goto L73
        L69:
            r3 = move-exception
            java.lang.String r2 = "c.b.a.x.bu.ev.xr"
            java.lang.String r1 = "lvicalclefbute"
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r1, r0, r6)
        L73:
            java.lang.String r0 = "video_call_click_effect_button"
            X.C1817500xHt.LJJIIZI(r0, r5)
            X.0x9o r0 = r4.H
            if (r0 == 0) goto L9f
            r0.LJFF()
        L7f:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r4.e
            if (r0 == 0) goto L94
            java.lang.Boolean r1 = r0.LJIILIIL
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L94
            X.0x9o r0 = r4.H
            if (r0 == 0) goto L94
            r0.LJIIL()
        L94:
            com.bytedance.android.xr.group.room.XrRoomInfo r1 = r4.e
            if (r1 == 0) goto L9e
            int r0 = r1.LJIIZILJ
            int r0 = r0 + 1
            r1.LJIIZILJ = r0
        L9e:
            return
        L9f:
            X.0Jdm r2 = X.C500830Jdm.LIZ
            kotlin.jvm.internal.ALambdaS867S0100000_36 r1 = new kotlin.jvm.internal.ALambdaS867S0100000_36
            r0 = 97
            r1.<init>(r4, r0)
            X.C500830Jdm.LIZIZ(r2, r1)
            goto L7f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallViewDelegate$getComponentListener$1.LJI(android.view.View):void");
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJIIJJI(View view) throws JSONException {
        boolean z;
        String str;
        Object obj;
        AbstractC1814990xDq abstractC1814990xDq;
        ServerRoom serverRoom;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        AvCallViewDelegate avCallViewDelegate = this.LIZ;
        XrRoomInfo xrRoomInfo = avCallViewDelegate.e;
        boolean zIsFrontCamera = true;
        boolean z2 = false;
        if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null && !xrCollectDeviceManagerLJIIIZ.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        RoomRole roomRole = null;
        roomId = null;
        String roomId = null;
        if (z) {
            XrToast xrToast = XrToast.a;
            XrRoomInfo xrRoomInfo2 = avCallViewDelegate.e;
            if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null) {
                roomId = serverRoom.getRoomId();
            }
            XrToast.LIZLLL(xrToast, roomId, R.string.__res_0x7f11bbac, ToastType.TYPE_NORMAL, null, 8);
            return;
        }
        AVCallPresenter aVCallPresenterLJJIJLIJ = avCallViewDelegate.LJJIJLIJ();
        aVCallPresenterLJJIJLIJ.getClass();
        C1814770xDU c1814770xDU = C1814770xDU.f3758Y;
        C1814820xDZ c1814820xDZ = c1814770xDU.h;
        if (c1814820xDZ != null) {
            c1814820xDZ.LJ();
        }
        C1814820xDZ c1814820xDZ2 = c1814770xDU.h;
        if (c1814820xDZ2 != null && c1814820xDZ2.LIZ.isFrontCamera()) {
            str = "front";
        } else {
            str = "back";
        }
        String str2 = C1817500xHt.LIZ;
        XrRoomInfo xrRoomInfo3 = aVCallPresenterLJJIJLIJ.e;
        if (xrRoomInfo3 != null && (abstractC1814990xDq = xrRoomInfo3.LJJIIZ) != null && (abstractC1814990xDq.LJFF() || abstractC1814990xDq.LIZLLL())) {
            z2 = true;
        }
        String str3 = "0";
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        XrRoomInfo xrRoomInfo4 = aVCallPresenterLJJIJLIJ.e;
        if (xrRoomInfo4 != null) {
            roomRole = xrRoomInfo4.LIZ;
        }
        if (roomRole == RoomRole.CALLER) {
            str3 = ProfileManager.VERSION;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("camera_position", str);
            jSONObject.put("is_answer", obj);
            jSONObject.put("is_host", str3);
            jSONObject.put("chat_type", "personal");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lswcame", "org/json/JSONException", ProfileManager.VERSION);
        }
        C1817500xHt.LJJIIZI("video_call_switch_camera", jSONObject);
        C1812410x9g c1812410x9g = C1812410x9g.LIZ;
        String str4 = avCallViewDelegate.c;
        if (str4 == null) {
            str4 = "";
        }
        avCallViewDelegate.LJJIJLIJ().getClass();
        C1814820xDZ c1814820xDZ3 = C1814770xDU.f3758Y.h;
        if (c1814820xDZ3 != null) {
            zIsFrontCamera = c1814820xDZ3.LIZ.isFrontCamera();
        }
        C1812410x9g.LJFF(c1812410x9g, 1, view, false, null, str4, zIsFrontCamera, 76);
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJJIFFI(View view) {
        StateFlow<List<AbstractC1814050xCK>> availableDevices;
        List<AbstractC1814050xCK> value;
        Object next;
        Object next2;
        StateFlow<AbstractC1814050xCK> currentDevice;
        Intrinsics.checkNotNullParameter(view, "view");
        AvCallViewDelegate avCallViewDelegate = this.LIZ;
        avCallViewDelegate.getClass();
        C1812380x9d c1812380x9d = AudioOutputSelectPanel.Companion;
        XrAvCallActivity activity = avCallViewDelegate.a;
        ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(avCallViewDelegate, 16);
        c1812380x9d.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        XRLiveCoreController.a.getClass();
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        if (iXRLiveCore != null && (availableDevices = iXRLiveCore.getAvailableDevices()) != null && (value = availableDevices.getValue()) != null) {
            AbstractC1814050xCK value2 = null;
            if (value.size() == 2) {
                Iterator<T> it = value.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof C1814060xCL) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Iterator<T> it2 = value.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (next2 instanceof C1814070xCM) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                XRLiveCoreController.a.getClass();
                IXRLiveCore iXRLiveCore2 = XRLiveCoreController.d;
                if (iXRLiveCore2 != null && (currentDevice = iXRLiveCore2.getCurrentDevice()) != null) {
                    value2 = currentDevice.getValue();
                }
                if (next != null && next2 != null) {
                    if (!(value2 instanceof C1814060xCL)) {
                        if (value2 instanceof C1814070xCM) {
                            next2 = next;
                        }
                    }
                    aLambdaS920S0100000_36.invoke(next2);
                    return;
                }
            }
            AudioOutputSelectPanel audioOutputSelectPanel = new AudioOutputSelectPanel();
            audioOutputSelectPanel.onSelect = aLambdaS920S0100000_36;
            audioOutputSelectPanel.show(activity.getSupportFragmentManager(), "AudioOutputSelectPanel");
        }
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJJIII(View view) throws JSONException {
        String roomId;
        String str;
        ServerRoom serverRoom;
        ServerRoom serverRoom2;
        int iIntValue;
        ServerRoom serverRoom3;
        C1816900xGv roomMetaData;
        Integer numLIZLLL;
        Intrinsics.checkNotNullParameter(view, "view");
        AvCallViewDelegate avCallViewDelegate = this.LIZ;
        XrRoomInfo xrRoomInfo = avCallViewDelegate.e;
        if (xrRoomInfo != null && (serverRoom2 = xrRoomInfo.LIZJ) != null && serverRoom2.isParticipantsEnough()) {
            XrRoomInfo xrRoomInfo2 = avCallViewDelegate.e;
            if (xrRoomInfo2 != null && (serverRoom3 = xrRoomInfo2.LIZJ) != null && (roomMetaData = serverRoom3.getRoomMetaData()) != null && (numLIZLLL = roomMetaData.LIZLLL()) != null) {
                iIntValue = numLIZLLL.intValue();
            } else {
                iIntValue = 6;
            }
            String string = XQContext.INSTANCE.getContextSecurity().getString(R.string.__res_0x7f11ba90, String.valueOf(iIntValue));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            XrToast xrToast = XrToast.a;
            String str2 = avCallViewDelegate.c;
            ToastType toastType = ToastType.TYPE_INSTANT;
            xrToast.getClass();
            XrToast.LIZJ(str2, string, toastType, null);
            return;
        }
        String str3 = C1817500xHt.LIZ;
        XrRoomInfo xrRoomInfo3 = avCallViewDelegate.e;
        String str4 = null;
        if (xrRoomInfo3 != null && (serverRoom = xrRoomInfo3.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJIILLIIL()) {
            str = "watch";
        } else {
            str = "game";
        }
        JSONObject jSONObject = new JSONObject();
        if (roomId != null) {
            try {
                jSONObject.put("room_id", roomId);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "linv3avcle", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        jSONObject.put("play_type", str);
        C1817500xHt.LJJIIZI("co_play_invite_avatar_click", jSONObject);
        AVCallPresenter aVCallPresenterLJJIJLIJ = avCallViewDelegate.LJJIJLIJ();
        XrAvCallActivity xrAvCallActivity = avCallViewDelegate.a;
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = avCallViewDelegate.LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.LJIIZILJ();
            str4 = "";
        }
        aVCallPresenterLJJIJLIJ.LJIILLIIL(xrAvCallActivity, "", false, str4, Boolean.FALSE);
        C1822360xPj.LJFF(view);
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ2 = avCallViewDelegate.LJJJ();
        if (interfaceC1811550x8ILJJJ2 == null) {
            return;
        }
        interfaceC1811550x8ILJJJ2.LJ();
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJJIIJ(View view) throws JSONException {
        boolean z;
        String enterFromForFeed;
        String str;
        ServerRoom serverRoom;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        Intrinsics.checkNotNullParameter(view, "view");
        XrRoomInfo xrRoomInfo = this.LIZ.e;
        boolean zLJIL = true;
        if (xrRoomInfo != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJII()) {
            z = true;
        } else {
            z = false;
        }
        String roomId = null;
        if (z) {
            XrToast xrToast = XrToast.a;
            XrRoomInfo xrRoomInfo2 = this.LIZ.e;
            if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null) {
                roomId = serverRoom.getRoomId();
            }
            XrToast.LIZLLL(xrToast, roomId, R.string.__res_0x7f11ba79, ToastType.TYPE_NORMAL, null, 8);
            return;
        }
        AvCallViewDelegate avCallViewDelegate = this.LIZ;
        avCallViewDelegate.getClass();
        if (!XQContextImpl.LJIIIIZZ().isNetworkAvailable()) {
            XrToast.LIZLLL(XrToast.a, avCallViewDelegate.c, R.string.__res_0x7f11bb01, ToastType.TYPE_SHOW_GLOBAL, null, 8);
            return;
        }
        C1814980xDp c1814980xDp = C1814980xDp.LIZ;
        XrRoomInfo xrRoomInfo3 = avCallViewDelegate.e;
        c1814980xDp.getClass();
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJIL() || !XrFeedShareSceneManager.LJJI()) {
            String str2 = C1817500xHt.LIZ;
            if (xrRoomInfo3 == null) {
                enterFromForFeed = "chat_room";
            } else {
                if (xrRoomInfo3.LJI.getEnterFromForFeed() != null) {
                    enterFromForFeed = xrRoomInfo3.LJI.getEnterFromForFeed();
                } else {
                    enterFromForFeed = "call";
                }
                if (xrRoomInfo3.LJJIIZ()) {
                    str = ProfileManager.VERSION;
                }
                C1817500xHt.LJI(enterFromForFeed, null, str, 36);
            }
            str = "0";
            C1817500xHt.LJI(enterFromForFeed, null, str, 36);
        }
        if (XrFeedShareSceneManager.LJIILLIIL()) {
            zLJIL = XrFeedShareSceneManager.LJIL();
        }
        AvCallViewDelegate.LJJLJ(avCallViewDelegate, false, zLJIL, false, 5);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e8  */
    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(android.view.View r12) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallViewDelegate$getComponentListener$1.LJII(android.view.View):void");
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJIILIIL(View view) throws JSONException {
        Long sharing_user;
        String roomId;
        String str;
        Object obj;
        Object obj2;
        String str2;
        ServerRoom serverRoom;
        ItemSharingParam itemSharingParam;
        XrModifyVolumeDialog xrModifyVolumeDialog;
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.LIZ.LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.LJIIL();
        }
        C1811620x8P c1811620x8P = (C1811620x8P) this.LIZ.f7381O.getValue();
        AvCallViewDelegate avCallViewDelegate = this.LIZ;
        XrAvCallActivity currentActivity = avCallViewDelegate.a;
        final XrRoomInfo xrRoomInfo = avCallViewDelegate.e;
        XrFeedShareSceneManager.a.getClass();
        final boolean zLJIILLIIL = XrFeedShareSceneManager.LJIILLIIL();
        c1811620x8P.getClass();
        Intrinsics.checkNotNullParameter(currentActivity, "currentActivity");
        Object obj3 = null;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FeedShareVolumeUIService", "onVolumeClick and show volume panel", 1);
        WeakReference<XrModifyVolumeDialog> weakReference = new WeakReference<>(new XrModifyVolumeDialog(currentActivity, xrRoomInfo, zLJIILLIIL, view));
        c1811620x8P.LIZIZ = weakReference;
        XrModifyVolumeDialog xrModifyVolumeDialog2 = weakReference.get();
        if (xrModifyVolumeDialog2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(xrModifyVolumeDialog2);
        }
        XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
        if (xrFeedShareLocalInfo != null) {
            xrFeedShareLocalInfo.LJIILL = false;
        }
        WeakReference<XrModifyVolumeDialog> weakReference2 = c1811620x8P.LIZIZ;
        if (weakReference2 != null && (xrModifyVolumeDialog = weakReference2.get()) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(xrModifyVolumeDialog, new DialogInterface.OnDismissListener() { // from class: X.0x9a
                /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
                @Override // android.content.DialogInterface.OnDismissListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onDismiss(android.content.DialogInterface r15) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 224
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnDismissListenerC1812350x9a.onDismiss(android.content.DialogInterface):void");
                }
            });
        }
        C1815710xF0.LIZJ.LIZIZ().LIZ(Boolean.TRUE, "FEED_SHARE_PANEL_VIEW");
        XrFeedShareLocalInfo xrFeedShareLocalInfo2 = XrFeedShareSceneManager.g;
        if (xrFeedShareLocalInfo2 != null && (itemSharingParam = xrFeedShareLocalInfo2.LIZ) != null) {
            sharing_user = itemSharingParam.getSharing_user();
        } else {
            sharing_user = null;
        }
        String str3 = C1817500xHt.LIZ;
        String strValueOf = String.valueOf(sharing_user);
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        long jLIZJ = XrUserManager.LIZJ();
        if (sharing_user != null && sharing_user.longValue() == jLIZJ) {
            str = "anchor";
        } else {
            str = "guest";
        }
        if (!XrFeedShareSceneManager.LJIL()) {
            obj = "call";
        } else {
            obj = null;
        }
        if (!XrFeedShareSceneManager.LJIL()) {
            obj2 = "click";
        } else {
            obj2 = null;
        }
        if (!XrFeedShareSceneManager.LJIL()) {
            obj3 = "click";
        }
        if (zLJIILLIIL) {
            str2 = "co_play_watch";
        } else {
            str2 = "co_play_game";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("anchor_id", strValueOf);
            if (roomId != null) {
                jSONObject.put("room_id", roomId);
            }
            jSONObject.put("privacy_status", "call");
            jSONObject.put("user_type", str);
            if (obj2 != null) {
                jSONObject.put("enter_method", obj2);
            }
            if (obj3 != null) {
                jSONObject.put("action_type", obj3);
            }
            jSONObject.put("user_type", str);
            if (obj != null) {
                jSONObject.put("enter_from_merge", obj);
            }
            jSONObject.put("function_type", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplvoseticcle", "org/json/JSONException", ProfileManager.VERSION);
        }
        C1817500xHt.LJJIIZI("livesdk_co_play_volume_setting_icon_click", jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ff  */
    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallViewDelegate$getComponentListener$1.LIZ(android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0073  */
    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(android.view.View r12) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallViewDelegate$getComponentListener$1.LJJII(android.view.View):void");
    }

    @Override // X.C1812100x9B, X.InterfaceC1812020x93
    public final void LJIL(View view, String eventType) throws JSONException {
        String roomId;
        String str;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrEvnModel xrEvnModel;
        ServerRoom serverRoom;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        AvCallViewDelegate avCallViewDelegate = this.LIZ;
        XrFeedShareSceneManager.a.getClass();
        Integer numValueOf = null;
        AvCallViewDelegate.LJJLIIIJL(avCallViewDelegate, view, XrFeedShareSceneManager.LJIILLIIL(), null, 28);
        String str2 = C1817500xHt.LIZ;
        XrRoomInfo xrRoomInfo = this.LIZ.e;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        XrRoomInfo xrRoomInfo2 = this.LIZ.e;
        if (xrRoomInfo2 != null && (xrEvnModel = xrRoomInfo2.LJI) != null) {
            xrEvnModel.getClickFrom();
        }
        XrRoomInfo xrRoomInfo3 = this.LIZ.e;
        if (xrRoomInfo3 != null) {
            numValueOf = Integer.valueOf(xrRoomInfo3.LJIILJJIL());
        }
        String strValueOf = String.valueOf(numValueOf);
        XrRoomInfo xrRoomInfo4 = this.LIZ.e;
        if (xrRoomInfo4 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo4.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJII()) {
            str = "co_play_game";
        } else {
            str = "co_play_watch";
        }
        C1817500xHt.LJFF(roomId, strValueOf, eventType, str, 32);
    }
}
