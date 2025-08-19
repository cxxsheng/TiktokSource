package com.bytedance.android.xr.fusion.view;

import X.C1812740xAD;
import X.C1817880xIV;
import X.C1818100xIr;
import X.C1821510xOM;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1828450xZY;
import X.InterfaceC1818530xJY;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.group.room.UpdateAction;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.ParticipantType;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xr.xrsdk_api.model.XrExternalUserInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.zoom.XrPageZoomLargeExp;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrFusionTextureViewController {
    public final XrRoomInfo LIZ;
    public XrFusionTexturePresenter LIZJ;
    public InterfaceC1818530xJY LIZLLL;
    public final ConcurrentHashMap<String, C1828450xZY> LIZIZ = new ConcurrentHashMap<>();
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 169));

    static {
        new Object() { // from class: X.0xFL
        };
    }

    public final void LJI() {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release needClearCache: ");
        sb.append(true);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTextureViewController", StringBuilderCache.release(sb), 1);
        this.LIZIZ.clear();
        XrFusionTexturePresenter xrFusionTexturePresenter = this.LIZJ;
        if (xrFusionTexturePresenter != null) {
            xrFusionTexturePresenter.LJIJI();
        }
        this.LIZJ = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    public final void LIZLLL() {
        Integer numValueOf;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        ?? EmptyList;
        boolean zIsCameraOff;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initPreviewDiplayView participantsSize: ");
        XrRoomInfo xrRoomInfo = this.LIZ;
        if (xrRoomInfo != null) {
            numValueOf = Integer.valueOf(xrRoomInfo.LJIILJJIL());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", isSingleMode: ");
        XrRoomInfo xrRoomInfo2 = this.LIZ;
        if (xrRoomInfo2 != null) {
            boolValueOf = Boolean.valueOf(xrRoomInfo2.LJJIJIL());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", isOnCall: ");
        XrRoomInfo xrRoomInfo3 = this.LIZ;
        if (xrRoomInfo3 != null) {
            boolValueOf2 = Boolean.valueOf(xrRoomInfo3.LJJIIZI());
        } else {
            boolValueOf2 = null;
        }
        sb.append(boolValueOf2);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTextureViewController", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo4 = this.LIZ;
        if (xrRoomInfo4 == null) {
            return;
        }
        List<ServerRoomParticipant> listLJIILL = xrRoomInfo4.LJIILL();
        if (listLJIILL != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIILL, 10));
            int i = 0;
            for (Object obj : listLJIILL) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ServerRoomParticipant serverRoomParticipant = (ServerRoomParticipant) obj;
                if (serverRoomParticipant.getUserImUid() == XrUserManager.LIZJ()) {
                    if (!this.LIZ.LJIIIZ().LIZLLL()) {
                        zIsCameraOff = true;
                    } else {
                        zIsCameraOff = false;
                    }
                } else {
                    zIsCameraOff = serverRoomParticipant.isCameraOff();
                }
                EmptyList.add(LIZJ(serverRoomParticipant, String.valueOf(serverRoomParticipant.getUserImUid()), Boolean.valueOf(zIsCameraOff), Integer.valueOf(i)));
                i = i2;
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ?? r0 = this.LIZJ;
        if (r0 != 0) {
            r0.LJIILIIL(EmptyList);
        }
    }

    public XrFusionTextureViewController(XrRoomInfo xrRoomInfo) {
        this.LIZ = xrRoomInfo;
    }

    public final void LJIIIZ(boolean z) {
        ViewGroup viewGroupLJIIJJI;
        ViewGroup viewGroupLJIIJJI2;
        if (z) {
            XrFusionTexturePresenter xrFusionTexturePresenter = this.LIZJ;
            if (xrFusionTexturePresenter != null && (viewGroupLJIIJJI2 = xrFusionTexturePresenter.LJIIJJI()) != null) {
                C1822360xPj.LJI(viewGroupLJIIJJI2);
                return;
            }
            return;
        }
        XrFusionTexturePresenter xrFusionTexturePresenter2 = this.LIZJ;
        if (xrFusionTexturePresenter2 == null || (viewGroupLJIIJJI = xrFusionTexturePresenter2.LJIIJJI()) == null) {
            return;
        }
        C1822360xPj.LJFF(viewGroupLJIIJJI);
    }

    public final void LJII(C1828450xZY textureView, Boolean bool) {
        XrFusionTexturePresenter xrFusionTexturePresenter;
        Intrinsics.checkNotNullParameter(textureView, "textureView");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLiveCorePreview textureView: ");
        sb.append(textureView);
        sb.append(", isInitialCameraOff: ");
        sb.append(bool);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTextureViewController", StringBuilderCache.release(sb), 1);
        long jLIZJ = XrUserManager.LIZJ();
        this.LIZIZ.put(String.valueOf(jLIZJ), textureView);
        C1822360xPj.LIZ(textureView);
        XrFusionTexturePresenter xrFusionTexturePresenter2 = this.LIZJ;
        if (xrFusionTexturePresenter2 != null) {
            xrFusionTexturePresenter2.LJJIFFI(jLIZJ, CallerState.ACCEPTED, textureView, ModelUpdateReason.LOCAL_FRAME);
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && (xrFusionTexturePresenter = this.LIZJ) != null) {
            xrFusionTexturePresenter.LJIJ(jLIZJ, CameraState.CLOSE);
        }
    }

    public final void LIZ(InterfaceC1818530xJY interfaceC1818530xJY, XrSceneEnum scene) {
        boolean z;
        Context contextSecurity;
        ViewGroup viewGroupLJIIJJI;
        XrEvnModel xrEvnModel;
        Intrinsics.checkNotNullParameter(scene, "scene");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindContainerProxy=");
        sb.append(interfaceC1818530xJY);
        sb.append(", newScene = ");
        sb.append(scene);
        sb.append(", fusionTexturePresenter = ");
        boolean z2 = false;
        if (this.LIZJ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        xrRtcLogger.LJI("[xr_preview] XrFusionTextureViewController_avCallcost", StringBuilderCache.release(sb));
        this.LIZLLL = interfaceC1818530xJY;
        if (interfaceC1818530xJY != null) {
            XrRoomInfo xrRoomInfo = this.LIZ;
            if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && xrEvnModel.isKefuCallV2()) {
                z2 = true;
            }
            ViewGroup viewGroupLJIIJJI2 = null;
            if (z2) {
                XrFusionTexturePresenter xrFusionTexturePresenter = this.LIZJ;
                if (xrFusionTexturePresenter != null && (viewGroupLJIIJJI = xrFusionTexturePresenter.LJIIJJI()) != null) {
                    ViewExtensionsKt.LJIIIZ(viewGroupLJIIJJI);
                }
                this.LIZJ = null;
            }
            if (this.LIZJ == null) {
                if (!XrPageZoomLargeExp.LIZ() || (contextSecurity = XQContextImpl.LJIIIIZZ().LJ()) == null) {
                    contextSecurity = XQContext.INSTANCE.getContextSecurity();
                }
                XrFusionTexturePresenter xrFusionTexturePresenter2 = new XrFusionTexturePresenter(contextSecurity, this.LIZ, scene);
                this.LIZJ = xrFusionTexturePresenter2;
                xrFusionTexturePresenter2.LJJ((C1818100xIr) this.LJ.getValue());
                LIZLLL();
                XrFusionTexturePresenter xrFusionTexturePresenter3 = this.LIZJ;
                if (xrFusionTexturePresenter3 != null) {
                    viewGroupLJIIJJI2 = xrFusionTexturePresenter3.LJIIJJI();
                }
                interfaceC1818530xJY.LJIIJJI(viewGroupLJIIJJI2, scene);
                return;
            }
            LJIIIIZZ(this, scene, null, true, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.lang.String r6, boolean r7) {
        /*
            r5 = this;
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r5.LIZ
            r2 = 0
            if (r0 == 0) goto Lf
            if (r6 == 0) goto Lb
            java.lang.Long r2 = com.im.infra.utils.IMExtKt.safeToLong(r6)
        Lb:
            com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant r2 = r0.LJI(r2)
        Lf:
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L28
            boolean r0 = r2.isCameraOff()
            if (r0 != 0) goto L1d
            if (r7 == 0) goto L25
            if (r2 == 0) goto L28
        L1d:
            boolean r0 = r2.isCameraOff()
            if (r0 != r3) goto L28
            if (r7 == 0) goto L28
        L25:
            r2.updateCameraOff(r7)
        L28:
            long r0 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L65
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r5.LIZ
            if (r0 == 0) goto L4b
            X.0xHR r1 = r0.LJJIIZI
            if (r1 == 0) goto L4b
            if (r2 == 0) goto L63
            boolean r0 = r2.isCameraOff()
            if (r0 != r3) goto L63
        L46:
            java.lang.String r0 = "virtual_send_video_frame"
            r1.LIZLLL(r0, r3)
        L4b:
            com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter r3 = r5.LIZJ
            if (r3 == 0) goto L5c
            if (r6 == 0) goto L60
            long r1 = java.lang.Long.parseLong(r6)
        L55:
            if (r7 == 0) goto L5d
            com.bytedance.android.xr.xrsdk_api.model.CameraState r0 = com.bytedance.android.xr.xrsdk_api.model.CameraState.CLOSE
        L59:
            r3.LJIJ(r1, r0)
        L5c:
            return
        L5d:
            com.bytedance.android.xr.xrsdk_api.model.CameraState r0 = com.bytedance.android.xr.xrsdk_api.model.CameraState.OPEN
            goto L59
        L60:
            r1 = -1
            goto L55
        L63:
            r3 = 0
            goto L46
        L65:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r5.LIZ
            boolean r0 = X.C1814390xCs.LIZJ(r0)
            java.lang.String r2 = "virtual_video_first_frame"
            java.lang.String r1 = "video_first_frame_decoded"
            if (r0 == 0) goto L90
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r5.LIZ
            boolean r0 = X.C1814390xCs.LJ(r0)
            if (r0 == 0) goto L84
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r5.LIZ
            if (r0 == 0) goto L84
            X.0xHR r0 = r0.LJJIIZI
            if (r0 == 0) goto L84
            r0.LIZLLL(r2, r3)
        L84:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r5.LIZ
            if (r0 == 0) goto L4b
            X.0xHR r0 = r0.LJJIIZI
            if (r0 == 0) goto L4b
            r0.LIZLLL(r1, r3)
            goto L4b
        L90:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r5.LIZ
            boolean r0 = X.C1814390xCs.LJ(r0)
            if (r0 == 0) goto La3
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r5.LIZ
            if (r0 == 0) goto La3
            X.0xHR r0 = r0.LJJIIZI
            if (r0 == 0) goto La3
            r0.LIZLLL(r2, r4)
        La3:
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r5.LIZ
            if (r0 == 0) goto L4b
            X.0xHR r0 = r0.LJJIIZI
            if (r0 == 0) goto L4b
            r0.LIZLLL(r1, r4)
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.view.XrFusionTextureViewController.LJFF(java.lang.String, boolean):void");
    }

    public final CallerState LIZIZ(int i, String str, boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMemberState, imUid=");
        sb.append(str);
        sb.append(", status=");
        sb.append(i);
        sb.append(", textureViewMap=");
        sb.append(this.LIZIZ);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTextureViewController", StringBuilderCache.release(sb), 1);
        if (i != VoipStatus.ONTHECALL.getValue() && this.LIZIZ.get(str) == null && !Intrinsics.areEqual(String.valueOf(XrUserManager.LIZJ()), str) && !z) {
            if (i == VoipStatus.ACCEPTED.getValue()) {
                return CallerState.CONNECTING;
            }
            if (i == VoipStatus.REFUSED.getValue()) {
                return CallerState.REJECTED;
            }
            if (i > 100) {
                return CallerState.LEAVE;
            }
            if (i != VoipStatus.RINGING.getValue() && i != VoipStatus.CALLING.getValue()) {
                return CallerState.ACCEPTED;
            }
            return CallerState.WAIT_ACCEPT;
        }
        return CallerState.ACCEPTED;
    }

    public final C1821510xOM LIZJ(ServerRoomParticipant serverRoomParticipant, String str, Boolean bool, Integer num) {
        XrExternalUserInfo externalUserDisPlayInfo;
        int value;
        RecordState recordState;
        CameraState cameraState;
        C1817880xIV c1817880xIV;
        Integer participantType = serverRoomParticipant.getParticipantType();
        int value2 = ParticipantType.SYSTEM.getValue();
        String str2 = null;
        if (participantType != null && participantType.intValue() == value2) {
            externalUserDisPlayInfo = serverRoomParticipant.getExternalUserDisPlayInfo();
            if (externalUserDisPlayInfo != null) {
                XrRoomInfo xrRoomInfo = this.LIZ;
                if (xrRoomInfo != null && (c1817880xIV = xrRoomInfo.LJIIJ) != null) {
                    str2 = c1817880xIV.b;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(str2)) {
                    externalUserDisPlayInfo.setAvatar(str2);
                }
            }
        } else {
            externalUserDisPlayInfo = null;
        }
        long userImUid = serverRoomParticipant.getUserImUid();
        C1828450xZY c1828450xZY = this.LIZIZ.get(str);
        Integer userStatus = serverRoomParticipant.getUserStatus();
        if (userStatus != null) {
            value = userStatus.intValue();
        } else {
            value = VoipStatus.VOIP_STATUS_NOT_USED.getValue();
        }
        CallerState callerStateLIZIZ = LIZIZ(value, str, serverRoomParticipant.isHost());
        if (serverRoomParticipant.isRecording()) {
            recordState = RecordState.IS_RECORDING;
        } else {
            recordState = RecordState.UN_RECORD;
        }
        String userSecUid = serverRoomParticipant.getUserSecUid();
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            cameraState = CameraState.CLOSE;
        } else {
            cameraState = CameraState.OPEN;
        }
        if (num != null) {
            num.intValue();
        }
        return new C1821510xOM(userImUid, userSecUid, c1828450xZY, callerStateLIZIZ, recordState, cameraState, externalUserDisPlayInfo);
    }

    public final void LJ(UpdateAction updateAction, long j, int i, Integer num) {
        ServerRoomParticipant serverRoomParticipantLJI;
        XrFusionTexturePresenter xrFusionTexturePresenter;
        ServerRoomParticipant serverRoomParticipantLJI2;
        Intrinsics.checkNotNullParameter(updateAction, "updateAction");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onParticipantStatusChange, uid = ");
        sb.append(j);
        sb.append(", updateAction = ");
        sb.append(updateAction);
        sb.append(", status = ");
        sb.append(i);
        boolean z = true;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTextureViewController", StringBuilderCache.release(sb), 1);
        int i2 = C1812740xAD.LIZ[updateAction.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    String imUid = String.valueOf(j);
                    Intrinsics.checkNotNullParameter(imUid, "imUid");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onUserLeaved, imUid=");
                    sb2.append(imUid);
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTextureViewController", StringBuilderCache.release(sb2), 1);
                    if (imUid.length() != 0) {
                        this.LIZIZ.remove(imUid);
                        XrFusionTexturePresenter xrFusionTexturePresenter2 = this.LIZJ;
                        if (xrFusionTexturePresenter2 != null) {
                            xrFusionTexturePresenter2.LJIJJ(Long.parseLong(imUid));
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            XrRoomInfo xrRoomInfo = this.LIZ;
            if (xrRoomInfo == null || (serverRoomParticipantLJI2 = xrRoomInfo.LJI(Long.valueOf(j))) == null || !serverRoomParticipantLJI2.isHost()) {
                z = false;
            }
            XrFusionTexturePresenter xrFusionTexturePresenter3 = this.LIZJ;
            if (xrFusionTexturePresenter3 == null) {
                return;
            }
            xrFusionTexturePresenter3.LJJIFFI(j, LIZIZ(i, String.valueOf(j), z), this.LIZIZ.get(String.valueOf(j)), ModelUpdateReason.STATE_CHANGE);
            return;
        }
        XrRoomInfo xrRoomInfo2 = this.LIZ;
        if (xrRoomInfo2 == null || (serverRoomParticipantLJI = xrRoomInfo2.LJI(Long.valueOf(j))) == null || (xrFusionTexturePresenter = this.LIZJ) == null) {
            return;
        }
        xrFusionTexturePresenter.LIZ(num, LIZJ(serverRoomParticipantLJI, String.valueOf(j), Boolean.valueOf(serverRoomParticipantLJI.isCameraOff()), null));
    }

    public static void LJIIIIZZ(XrFusionTextureViewController xrFusionTextureViewController, XrSceneEnum scene, XrSceneEnum xrSceneEnum, boolean z, int i) {
        if ((i & 2) != 0) {
            xrSceneEnum = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        xrFusionTextureViewController.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchScene scene = ");
        sb.append(scene);
        sb.append(" supposeCurrentScene = ");
        sb.append(xrSceneEnum);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTextureViewController", StringBuilderCache.release(sb), 1);
        XrFusionTexturePresenter xrFusionTexturePresenter = xrFusionTextureViewController.LIZJ;
        if (xrFusionTexturePresenter != null) {
            xrFusionTexturePresenter.LJJI(scene, xrSceneEnum, z, new ALambdaS509S0200000_36(scene, xrFusionTextureViewController, 8));
        }
    }
}
