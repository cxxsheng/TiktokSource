package com.bytedance.android.xr.interaction.chain;

import X.C1822350xPi;
import X.C1822560xQ3;
import X.C1822780xQP;
import X.C1822870xQY;
import X.C1822890xQa;
import X.C1822910xQc;
import X.C1822940xQf;
import X.C1822970xQi;
import X.C1822990xQk;
import X.C1823060xQr;
import X.C1823090xQu;
import X.C1823170xR2;
import X.InterfaceC1822700xQH;
import X.InterfaceC1822790xQQ;
import X.InterfaceC1823070xQs;
import X.InterfaceC1823150xR0;
import X.RunnableC1822850xQW;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.interaction.XROpService;
import com.bytedance.android.xr.interaction.XRStickerOpServiceWrapper;
import com.bytedance.android.xr.interaction.chain.processor.StickerRequestProcessor;
import com.bytedance.android.xr.interaction.constants.XROpPullReason;
import com.bytedance.android.xr.interaction.model.DataMessgae;
import com.bytedance.android.xr.interaction.model.Operation;
import com.bytedance.android.xr.interaction.model.Reply;
import com.bytedance.android.xr.interaction.model.XRStickerActionFrom;
import com.bytedance.android.xr.interaction.model.XRStickerActionType;
import com.bytedance.android.xr.interaction.model.XRStickerBusinessMethod;
import com.bytedance.android.xr.interaction.model.XRStickerOpType;
import com.bytedance.android.xr.interaction.model.XRStickerReplyResult;
import com.bytedance.android.xr.interaction.model.XRStickerState;
import com.bytedance.android.xr.interaction.utils.FrequencyController;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrSuccessSetting;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class StickerDispatcher implements InterfaceC1822700xQH {
    public final C1822350xPi LIZ;
    public final C1822990xQk LIZIZ;
    public final Map<XRStickerOpType, InterfaceC1822790xQQ> LIZJ;
    public final Map<String, InterfaceC1823150xR0> LIZLLL;

    static {
        new Object() { // from class: X.0xKm
        };
    }

    @Override // X.InterfaceC1822700xQH
    public final void LJFF() {
        if (this.LIZIZ.LIZ != null) {
            C1823090xQu.LIZ.getClass();
            ((LinkedHashMap) C1823090xQu.LIZLLL).clear();
            ((LinkedHashMap) C1823090xQu.LJFF).clear();
            C1823090xQu.LJI = null;
            ((LinkedHashMap) C1823090xQu.LJII).clear();
            FrequencyController frequencyController = XROpService.LIZIZ;
            RunnableC1822850xQW runnableC1822850xQW = frequencyController.LIZLLL;
            if (runnableC1822850xQW != null) {
                QmiHandler.removeCallbacks2(XQContext.INSTANCE.getMainHandler(), runnableC1822850xQW);
            }
            frequencyController.LIZLLL = null;
        }
    }

    @Override // X.InterfaceC1822700xQH
    public final void LIZJ(Reply replyNotify) {
        Intrinsics.checkNotNullParameter(replyNotify, "replyNotify");
        InterfaceC1822790xQQ interfaceC1822790xQQ = (InterfaceC1822790xQQ) ((LinkedHashMap) this.LIZJ).get(XRStickerOpType.TYPE_REQUEST);
        if (interfaceC1822790xQQ != null) {
            interfaceC1822790xQQ.LIZ(replyNotify);
        }
    }

    @Override // X.InterfaceC1822700xQH
    public final void LJ(C1823060xQr c1823060xQr) {
        InterfaceC1822790xQQ interfaceC1822790xQQ = (InterfaceC1822790xQQ) ((LinkedHashMap) this.LIZJ).get(XRStickerOpType.TYPE_SELECT);
        if (interfaceC1822790xQQ != null) {
            interfaceC1822790xQQ.LIZJ(c1823060xQr);
        }
    }

    @Override // X.InterfaceC1822700xQH
    public final boolean LIZ(XROpPullReason xROpPullReason) {
        XrRoomInfo xrRoomInfo;
        XrEvnModel xrEvnModel;
        if (XrSuccessSetting.LIZIZ()) {
            return false;
        }
        if ((XQContextImpl.LJIIIIZZ().isAppForeground() || (xROpPullReason != null && xROpPullReason == XROpPullReason.FOREGROUND)) && ((xrRoomInfo = this.LIZ.LIZ) == null || (xrEvnModel = xrRoomInfo.LJI) == null || !xrEvnModel.isFloatWindow())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1822700xQH
    public final void LIZLLL(C1822940xQf operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        Object obj = ((LinkedHashMap) this.LIZJ).get(LJII(operator.e));
        if (obj != null && Intrinsics.areEqual(obj, operator)) {
            this.LIZJ.remove(LJII(operator.e));
        }
    }

    public static XRStickerOpType LJII(C1823170xR2 c1823170xR2) {
        if (c1823170xR2 instanceof C1822970xQi) {
            if (c1823170xR2.LIZJ == XRStickerBusinessMethod.SELF.getValue()) {
                return XRStickerOpType.TYPE_SELECT;
            }
            int i = c1823170xR2.LIZJ;
            XRStickerBusinessMethod xRStickerBusinessMethod = XRStickerBusinessMethod.OTHER;
            if (i == xRStickerBusinessMethod.getValue() && ((C1822970xQi) c1823170xR2).LJIIIZ == XRStickerActionFrom.OTHER.getValue()) {
                return XRStickerOpType.TYPE_UPDATE;
            }
            if (c1823170xR2.LIZJ == xRStickerBusinessMethod.getValue() && ((C1822970xQi) c1823170xR2).LJIIIZ == XRStickerActionFrom.SELF.getValue()) {
                return XRStickerOpType.TYPE_REQUEST;
            }
            return XRStickerOpType.TYPE_UNKNOWN;
        }
        return XRStickerOpType.TYPE_UNKNOWN;
    }

    @Override // X.InterfaceC1822700xQH
    public final void LJI(Operation operationNotify) {
        int value;
        Intrinsics.checkNotNullParameter(operationNotify, "operationNotify");
        DataMessgae dataMessgae = (DataMessgae) GsonProtectorUtils.fromJson(new Gson(), operationNotify.getData(), DataMessgae.class);
        String resourceId = dataMessgae.getResourceId();
        String effectId = dataMessgae.getEffectId();
        String panel = dataMessgae.getPanel();
        int businessMethod = operationNotify.getBusinessMethod();
        XRStickerBusinessMethod xRStickerBusinessMethod = XRStickerBusinessMethod.SELF;
        if (businessMethod == xRStickerBusinessMethod.getValue()) {
            value = XRStickerBusinessMethod.OTHER.getValue();
        } else {
            value = xRStickerBusinessMethod.getValue();
        }
        int value2 = XRStickerActionFrom.OTHER.getValue();
        long fromUserId = operationNotify.getFromUserId();
        int type = dataMessgae.getType();
        long fromSequenceId = operationNotify.getFromSequenceId();
        LIZIZ(new C1822970xQi(0, value, value2, fromUserId, type, Long.valueOf(fromSequenceId), dataMessgae.getOriginSequenceId(), resourceId, effectId, panel, null, 8215));
    }

    @Override // X.InterfaceC1822700xQH
    public final void LIZIZ(C1822970xQi operation) {
        Long otherImUid;
        ServerRoom serverRoom;
        Intrinsics.checkNotNullParameter(operation, "operation");
        XRStickerOpType xRStickerOpTypeLJII = LJII(operation);
        InterfaceC1822790xQQ interfaceC1822790xQQ = (InterfaceC1822790xQQ) ((LinkedHashMap) this.LIZJ).get(xRStickerOpTypeLJII);
        if (interfaceC1822790xQQ != null && !interfaceC1822790xQQ.LIZIZ()) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shutUpCurrentOperator type: ");
            sb.append(xRStickerOpTypeLJII.getValue());
            sb.append(" and lastChain is not released");
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerDispatcher", StringBuilderCache.release(sb), 1);
            interfaceC1822790xQQ.release();
        }
        C1822990xQk c1822990xQk = this.LIZIZ;
        XrRoomInfo xrRoomInfo = this.LIZ.LIZ;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            otherImUid = serverRoom.getOtherImUid(XrUserManager.LIZJ());
        } else {
            otherImUid = null;
        }
        c1822990xQk.LJII = otherImUid;
        C1822350xPi c1822350xPi = this.LIZ;
        C1822990xQk c1822990xQk2 = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        int i = C1822780xQP.LIZ[LJII(operation).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    arrayList.add(new InterfaceC1823070xQs() { // from class: X.0xQe
                        public boolean LIZ;

                        @Override // X.InterfaceC1823070xQs
                        public final void LIZIZ(InterfaceC1822790xQQ operator) {
                            Intrinsics.checkNotNullParameter(operator, "operator");
                        }

                        @Override // X.InterfaceC1823070xQs
                        public final void LJ() {
                            this.LIZ = true;
                        }

                        @Override // X.InterfaceC1823070xQs
                        public final boolean LIZ() {
                            return this.LIZ;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
                        /* JADX WARN: Removed duplicated region for block: B:15:0x0072  */
                        @Override // X.InterfaceC1823070xQs
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LJFF(final X.InterfaceC1822790xQQ r13) {
                            /*
                                Method dump skipped, instructions count: 270
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1822930xQe.LJFF(X.0xQQ):void");
                        }

                        @Override // X.InterfaceC1823070xQs
                        public final void LIZJ(InterfaceC1822790xQQ interfaceC1822790xQQ2, Reply reply) {
                            C1823160xR1.LIZ(interfaceC1822790xQQ2, reply);
                        }

                        @Override // X.InterfaceC1823070xQs
                        public final void LIZLLL(InterfaceC1822790xQQ operator, C1823060xQr c1823060xQr) {
                            Intrinsics.checkNotNullParameter(operator, "operator");
                        }
                    });
                    arrayList.add(new InterfaceC1823070xQs() { // from class: X.0xQZ
                        public boolean LIZ;

                        @Override // X.InterfaceC1823070xQs
                        public final void LJ() {
                            this.LIZ = true;
                        }

                        @Override // X.InterfaceC1823070xQs
                        public final boolean LIZ() {
                            return this.LIZ;
                        }

                        @Override // X.InterfaceC1823070xQs
                        public final void LIZIZ(InterfaceC1822790xQQ operator) {
                            Intrinsics.checkNotNullParameter(operator, "operator");
                        }

                        /* JADX WARN: Removed duplicated region for block: B:67:0x0161  */
                        @Override // X.InterfaceC1823070xQs
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LJFF(X.InterfaceC1822790xQQ r14) {
                            /*
                                Method dump skipped, instructions count: 360
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1822880xQZ.LJFF(X.0xQQ):void");
                        }

                        @Override // X.InterfaceC1823070xQs
                        public final void LIZJ(InterfaceC1822790xQQ interfaceC1822790xQQ2, Reply reply) {
                            C1823160xR1.LIZ(interfaceC1822790xQQ2, reply);
                        }

                        @Override // X.InterfaceC1823070xQs
                        public final void LIZLLL(InterfaceC1822790xQQ operator, C1823060xQr c1823060xQr) {
                            Intrinsics.checkNotNullParameter(operator, "operator");
                        }

                        public final void LJI(InterfaceC1822790xQQ interfaceC1822790xQQ2, String str, XRStickerState xRStickerState) {
                            C1823080xQt c1823080xQt;
                            Map<String, C1823080xQt> map;
                            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                                C1822990xQk c1822990xQkLIZLLL = interfaceC1822790xQQ2.LIZLLL();
                                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("updateStickerViewDelegate sticker: ");
                                sb2.append(str);
                                sb2.append(", state: ");
                                sb2.append(xRStickerState);
                                Map<String, InterfaceC1823150xR0> mapInvoke = null;
                                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_sticker] StickerUpdateProcessor", StringBuilderCache.release(sb2), 1);
                                if (c1822990xQkLIZLLL.LIZ != null && C1823090xQu.LIZ != null && (map = C1823090xQu.LIZJ) != null) {
                                    c1823080xQt = (C1823080xQt) ((LinkedHashMap) map).get(str);
                                } else {
                                    c1823080xQt = null;
                                }
                                Function0<? extends Map<String, InterfaceC1823150xR0>> function0 = c1822990xQkLIZLLL.LJFF;
                                if (function0 != null) {
                                    mapInvoke = function0.invoke();
                                }
                                if (c1823080xQt != null && mapInvoke != null) {
                                    Iterator<Map.Entry<String, InterfaceC1823150xR0>> it = mapInvoke.entrySet().iterator();
                                    while (it.hasNext()) {
                                        it.next().getValue().Ee(c1823080xQt.LIZLLL, c1823080xQt.LIZJ, xRStickerState);
                                    }
                                }
                            }
                        }
                    });
                }
            } else {
                arrayList.add(new InterfaceC1823070xQs() { // from class: X.0xQg
                    public boolean LIZ;

                    @Override // X.InterfaceC1823070xQs
                    public final void LJ() {
                        this.LIZ = true;
                    }

                    @Override // X.InterfaceC1823070xQs
                    public final boolean LIZ() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC1823070xQs
                    public final void LIZIZ(InterfaceC1822790xQQ operator) {
                        Intrinsics.checkNotNullParameter(operator, "operator");
                    }

                    @Override // X.InterfaceC1823070xQs
                    public final void LJFF(InterfaceC1822790xQQ operator) {
                        Intrinsics.checkNotNullParameter(operator, "operator");
                        C1822350xPi c1822350xPiLJ = operator.LJ();
                        C1823170xR2 operation2 = operator.getOperation();
                        Intrinsics.checkNotNull(operation2, "null cannot be cast to non-null type com.bytedance.android.xr.interaction.model.XRStickerOperation");
                        C1822970xQi c1822970xQi = (C1822970xQi) operation2;
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("deal sticker: ");
                        sb2.append(c1822970xQi.LJIILL);
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_sticker] StickerPreCheckProcessor", StringBuilderCache.release(sb2), 1);
                        XrRoomInfo xrRoomInfo2 = c1822350xPiLJ.LIZ;
                        if (!XQContextImpl.LJIIIIZZ().isNetworkAvailable()) {
                            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb7a, ToastType.TYPE_INSTANT, null, 9);
                            return;
                        }
                        if (xrRoomInfo2 != null) {
                            ServerRoomParticipant serverRoomParticipantLJFF = xrRoomInfo2.LJFF();
                            if (serverRoomParticipantLJFF != null && !serverRoomParticipantLJFF.isCameraOff()) {
                                operator.proceed();
                                return;
                            }
                            if (c1822970xQi.LJIIJJI == XRStickerActionType.CANCEL.getValue()) {
                                operator.proceed();
                                return;
                            } else if (Intrinsics.areEqual(c1822970xQi.LJIILL, GeckoXAdapter.INVALID_BUCKET_ID)) {
                                operator.proceed();
                                return;
                            } else {
                                XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb80, ToastType.TYPE_INSTANT, null, 9);
                                return;
                            }
                        }
                        XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb7f, ToastType.TYPE_INSTANT, null, 9);
                    }

                    @Override // X.InterfaceC1823070xQs
                    public final void LIZJ(InterfaceC1822790xQQ interfaceC1822790xQQ2, Reply reply) {
                        C1823160xR1.LIZ(interfaceC1822790xQQ2, reply);
                    }

                    @Override // X.InterfaceC1823070xQs
                    public final void LIZLLL(InterfaceC1822790xQQ operator, C1823060xQr c1823060xQr) {
                        Intrinsics.checkNotNullParameter(operator, "operator");
                    }
                });
                arrayList.add(new StickerRequestProcessor());
                arrayList.add(new C1822870xQY());
            }
        } else {
            if (operation.LJIIIZ == XRStickerActionFrom.OTHER.getValue()) {
                arrayList.add(new C1822910xQc());
            }
            arrayList.add(new C1822890xQa());
            arrayList.add(new InterfaceC1823070xQs() { // from class: X.0xQb
                public boolean LIZ;

                @Override // X.InterfaceC1823070xQs
                public final void LJ() {
                    this.LIZ = true;
                }

                @Override // X.InterfaceC1823070xQs
                public final boolean LIZ() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC1823070xQs
                public final void LIZIZ(InterfaceC1822790xQQ operator) {
                    Intrinsics.checkNotNullParameter(operator, "operator");
                }

                @Override // X.InterfaceC1823070xQs
                public final void LJFF(InterfaceC1822790xQQ operator) throws JSONException, NumberFormatException {
                    ServerRoom serverRoom2;
                    String roomId;
                    ServerRoom serverRoom3;
                    XRStickerOpServiceWrapper xRStickerOpServiceWrapper;
                    String str;
                    C0G77 configure;
                    Intrinsics.checkNotNullParameter(operator, "operator");
                    C1822990xQk c1822990xQkLIZLLL = operator.LIZLLL();
                    C1822350xPi c1822350xPiLJ = operator.LJ();
                    C1823170xR2 operation2 = operator.getOperation();
                    Intrinsics.checkNotNull(operation2, "null cannot be cast to non-null type com.bytedance.android.xr.interaction.model.XRStickerOperation");
                    C1822970xQi c1822970xQi = (C1822970xQi) operation2;
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("deal sticker: ");
                    sb2.append(c1822970xQi.LJIILL);
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_sticker] StickerReportProcessor", StringBuilderCache.release(sb2), 1);
                    XrRoomInfo xrRoomInfo2 = c1822350xPiLJ.LIZ;
                    if (xrRoomInfo2 != null && (serverRoom2 = xrRoomInfo2.LIZJ) != null && (roomId = serverRoom2.getRoomId()) != null) {
                        long j = Long.parseLong(roomId);
                        if (c1822990xQkLIZLLL.LIZ != null && XRStickerOpServiceWrapper.LIZ != null) {
                            long j2 = c1822970xQi.LIZIZ;
                            String str2 = c1822970xQi.LJIILL;
                            String str3 = c1822970xQi.LJIILJJIL;
                            if (str3 == null) {
                                str3 = "";
                            }
                            InterfaceC700130RRo interfaceC700130RRo = c1822990xQkLIZLLL.LIZLLL;
                            if (interfaceC700130RRo == null || (configure = interfaceC700130RRo.getConfigure()) == null || (str = configure.LIZ) == null) {
                                str = "default";
                            }
                            XRStickerOpServiceWrapper.LIZIZ(j2, j, str2, str3, str, CollectionsKt__CollectionsKt.emptyList(), c1822970xQi.LJIIJJI, c1822970xQi.LJIIL);
                        }
                        if (c1822970xQi.LJIIIZ == XRStickerActionFrom.OTHER.getValue()) {
                            Long l = c1822970xQi.LJIIL;
                            if (l != null) {
                                long jLongValue = l.longValue();
                                if (c1822990xQkLIZLLL.LIZ != null && (xRStickerOpServiceWrapper = XRStickerOpServiceWrapper.LIZ) != null) {
                                    XRStickerOpServiceWrapper.LIZ(xRStickerOpServiceWrapper, c1822970xQi.LIZIZ, j, c1822970xQi.LJIIJ, jLongValue, XRStickerReplyResult.APPLY.getValue(), null, c1822970xQi.LJIILLIIL, 96);
                                }
                            }
                        } else {
                            XrRoomInfo xrRoomInfo3 = c1822350xPiLJ.LIZ;
                            if (xrRoomInfo3 != null) {
                                serverRoom3 = xrRoomInfo3.LIZJ;
                            } else {
                                serverRoom3 = null;
                            }
                            C1822630xQA.LIZIZ(c1822970xQi, serverRoom3, Boolean.valueOf(c1822970xQi.LJIIZILJ.LIZIZ), true, null);
                        }
                        operator.proceed();
                    }
                }

                @Override // X.InterfaceC1823070xQs
                public final void LIZJ(InterfaceC1822790xQQ interfaceC1822790xQQ2, Reply reply) {
                    C1823160xR1.LIZ(interfaceC1822790xQQ2, reply);
                }

                @Override // X.InterfaceC1823070xQs
                public final void LIZLLL(InterfaceC1822790xQQ operator, C1823060xQr c1823060xQr) {
                    Intrinsics.checkNotNullParameter(operator, "operator");
                }
            });
        }
        C1822940xQf c1822940xQf = new C1822940xQf(this, arrayList, c1822350xPi, c1822990xQk2, operation);
        this.LIZJ.put(LJII(operation), c1822940xQf);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("operator: [");
        sb2.append(c1822940xQf.hashCode());
        sb2.append("] startProceed");
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_sticker] StickerDispatcher", StringBuilderCache.release(sb2), 1);
        c1822940xQf.proceed();
    }

    public StickerDispatcher(C1822350xPi required, C1822990xQk optional) {
        Intrinsics.checkNotNullParameter(required, "required");
        Intrinsics.checkNotNullParameter(optional, "optional");
        this.LIZ = required;
        this.LIZIZ = optional;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        optional.LJFF = new ALambdaS867S0100000_36(this, 207);
    }
}
