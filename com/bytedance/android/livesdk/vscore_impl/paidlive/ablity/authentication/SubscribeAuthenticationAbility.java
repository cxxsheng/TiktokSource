package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication;

import X.C07OB;
import X.C07UR;
import X.C07VM;
import X.C1915807Vp;
import X.C2556109tE;
import X.C929640aBr;
import X.InterfaceC1162204Zt;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.base.model.message.IPaidLiveTypeModifyMessage;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_api.paidlive.ability.PaidAuthApi;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.message.PaidLiveTypeModifyData;
import com.bytedance.android.livesdkapi.depend.message.WebcastPaidLiveTypeModifyMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS109S0101000_3;
import kotlin.jvm.internal.ALambdaS13S1101000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class SubscribeAuthenticationAbility extends PaidRoomAuthenticationAbility {
    public final String h;

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility
    public final String LIZ() {
        return this.h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeAuthenticationAbility(IPaidSceneScope attachScene) {
        super(attachScene);
        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribeAuthenticationAbility[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(attachScene.getSceneEnum());
        sb.append("][");
        sb.append(attachScene.getPaidSceneViewEntry());
        sb.append(']');
        this.h = StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility, com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPaidLiveDataMessage(com.bytedance.android.live.base.model.message.IPaidLiveDataMessage r9) throws java.lang.NumberFormatException {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.bytedance.android.livesdkapi.depend.message.WebcastPaidLiveDataMessage
            if (r0 == 0) goto Lb6
            com.bytedance.android.livesdkapi.depend.message.WebcastPaidLiveDataMessage r9 = (com.bytedance.android.livesdkapi.depend.message.WebcastPaidLiveDataMessage) r9
            if (r9 == 0) goto Lb6
            com.bytedance.android.livesdkapi.depend.message.PaidBusinessData r4 = r9.paidLiveData
            if (r4 == 0) goto Lb6
            java.util.Map<java.lang.Long, java.lang.Integer> r7 = r4.j
            r3 = 0
            if (r7 == 0) goto L46
            X.07UZ r0 = r8.c     // Catch: java.lang.Exception -> L1a
            java.lang.String r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L1a
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L1a
            goto L28
        L1a:
            r6 = move-exception
            java.lang.String r5 = "c.b.a.li.vsc.pai.abl.aut14.sub10"
            java.lang.String r2 = "gpin1id2lon"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r2, r1, r0)
            r0 = 0
        L28:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r2 = r7.get(r0)
            java.lang.Integer r2 = (java.lang.Integer) r2
            com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope r0 = r8.a
            com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum r0 = r0.getSceneEnum()
            int r1 = r0.getPaidLiveTypeInt()
            if (r2 == 0) goto L46
            int r0 = r2.intValue()
            if (r0 != r1) goto L46
            r2 = 1
            goto L47
        L46:
            r2 = 0
        L47:
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onPaidLiveDataMessage, start handle change, isActiveMsg = "
            r5.append(r0)
            r5.append(r2)
            java.lang.String r0 = ", idType = "
            r5.append(r0)
            int r0 = r4.f
            r5.append(r0)
            java.lang.String r0 = ", id = "
            r5.append(r0)
            long r0 = r4.e
            r5.append(r0)
            java.lang.String r0 = ", ticketId = "
            r5.append(r0)
            long r0 = r4.g
            r5.append(r0)
            java.lang.String r0 = ", currentPingId = "
            r5.append(r0)
            X.07UZ r0 = r8.c
            java.lang.String r0 = r0.LIZIZ
            r5.append(r0)
            r0 = 44
            r5.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            r8.LIZIZ(r0)
            if (r2 != 0) goto L8c
            return
        L8c:
            com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response r2 = new com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response
            r2.<init>()
            long r0 = r4.g
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2.LIZ(r0)
            int r0 = r4.a
            r2.c = r0
            long r0 = r4.c
            r2.e = r0
            int r0 = r4.d
            r2.f = r0
            X.09mM r0 = new X.09mM
            r0.<init>()
            r0.a = r3
            r2.g = r0
            r0 = -1
            r2.h = r0
            r8.LJFF(r2)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.SubscribeAuthenticationAbility.onPaidLiveDataMessage(com.bytedance.android.live.base.model.message.IPaidLiveDataMessage):void");
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility, com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener
    public final void onPaidLiveTypeModifyMessage(IPaidLiveTypeModifyMessage iPaidLiveTypeModifyMessage) {
        PaidLiveTypeModifyData paidLiveTypeModifyData;
        Room value;
        Room room;
        Long lValueOf;
        Integer numValueOf;
        Map<String, C2556109tE> linkedHashMap;
        PaidLiveData paidLiveData;
        PaidLiveData paidLiveData2;
        PaidLiveData paidLiveData3;
        PaidLiveData paidLiveData4;
        Map<String, C2556109tE> privilegeInfo;
        PaidLiveData paidLiveData5;
        Map<String, C2556109tE> privilegeInfo2;
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        WebcastPaidLiveTypeModifyMessage webcastPaidLiveTypeModifyMessage;
        Long lValueOf2 = null;
        if ((iPaidLiveTypeModifyMessage instanceof WebcastPaidLiveTypeModifyMessage) && (webcastPaidLiveTypeModifyMessage = (WebcastPaidLiveTypeModifyMessage) iPaidLiveTypeModifyMessage) != null) {
            paidLiveTypeModifyData = webcastPaidLiveTypeModifyMessage.paidLiveModifyData;
        } else {
            paidLiveTypeModifyData = null;
        }
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null) {
            value = interfaceC1162204ZtLIZIZ.getValue();
        } else {
            value = null;
        }
        try {
            DataCenter dataCenter = this.a.getPaidScopeDataProvider().getDataCenter();
            if (dataCenter != null) {
                room = DataCenterExtensionsKt.room(dataCenter);
            } else {
                room = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.aut14.sub10", "opai1livtymod3me", "java/lang/Exception", ProfileManager.VERSION);
            room = new Room();
        }
        if (paidLiveTypeModifyData != null) {
            lValueOf = Long.valueOf(paidLiveTypeModifyData.a);
        } else {
            lValueOf = null;
        }
        if (value != null) {
            lValueOf2 = Long.valueOf(value.getId());
        }
        boolean zAreEqual = Intrinsics.areEqual(lValueOf, lValueOf2);
        LIZIZ("onPaidLiveTypeModifyMessage, start handle change, isActiveMsg = " + zAreEqual);
        if (!zAreEqual) {
            return;
        }
        if (this.a.getPaidSceneViewEntry().isInRoom() && !this.a.getSceneContext().dl1().getValue().booleanValue()) {
            LIZIZ("onPaidLiveTypeModifyMessage, InRoom before enter msg, skip handle");
            return;
        }
        if (paidLiveTypeModifyData != null && (numValueOf = Integer.valueOf(paidLiveTypeModifyData.c)) != null) {
            if (numValueOf.intValue() != 1 && numValueOf.intValue() != 2) {
                if (numValueOf.intValue() == 3) {
                    if (value != null && (paidLiveData5 = value.paidLiveData) != null && (privilegeInfo2 = paidLiveData5.getPrivilegeInfo()) != null) {
                        privilegeInfo2.remove(String.valueOf(this.a.getSceneEnum().getPaidLiveTypeInt()));
                    }
                    if (room != null && (paidLiveData4 = room.paidLiveData) != null && (privilegeInfo = paidLiveData4.getPrivilegeInfo()) != null) {
                        privilegeInfo.remove(String.valueOf(this.a.getSceneEnum().getPaidLiveTypeInt()));
                    }
                    C07UR.LIZJ(this.a.getSceneContext().il1().getValue(), new C07VM() { // from class: X.07VO
                    });
                    return;
                }
                return;
            }
            if (value == null || (paidLiveData3 = value.paidLiveData) == null || (linkedHashMap = paidLiveData3.getPrivilegeInfo()) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            if (this.a.getPaidSceneViewEntry().isInRoom() && linkedHashMap.containsKey(String.valueOf(this.a.getSceneEnum().getPaidLiveTypeInt()))) {
                LIZIZ("onPaidLiveTypeModifyMessage, has value when operatorType ADD, skip handle");
                return;
            }
            linkedHashMap.put(String.valueOf(this.a.getSceneEnum().getPaidLiveTypeInt()), paidLiveTypeModifyData.b);
            if (value != null && (paidLiveData2 = value.paidLiveData) != null) {
                paidLiveData2.setPrivilegeInfo(linkedHashMap);
            }
            if (room != null && (paidLiveData = room.paidLiveData) != null) {
                paidLiveData.setPrivilegeInfo(linkedHashMap);
            }
            RxBus.LIZJ().LIZ(new LiveEvent(66, room));
            C07UR.LIZJ(this.a.getSceneContext().il1().getValue(), new C07VM() { // from class: X.07VO
            });
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility
    public final void LIZJ(int i, String pingId) {
        Intrinsics.checkNotNullParameter(pingId, "pingId");
        if (i == 6) {
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_CALL_DELIVERY_API, null, null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 6, null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request ping pingId : ");
        sb.append(pingId);
        sb.append(" , type : ");
        sb.append(i);
        LIZIZ(StringBuilderCache.release(sb));
        if (pingId.length() == 0 || (Intrinsics.areEqual(pingId, "0") && this.c.LIZJ == 0)) {
            LIZIZ("skip ping empty id");
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_CALL_PING_API_ZERO, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ping_type", String.valueOf(i)), TuplesKt.to("paid_live_type", String.valueOf(this.a.getSceneEnum().getPaidLiveTypeInt()))), null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 4, null);
        } else {
            Disposable disposable = this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            this.g = ((PaidAuthApi) this.f.getValue()).paidLivePing(pingId, "3", i, System.currentTimeMillis() / 1000, this.a.getSceneEnum().getPaidLiveTypeInt(), this.c.LIZJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS13S1101000_3(this, i, pingId, 5), 594), new AConsumerS91S0100000_3((Function1) new ALambdaS109S0101000_3(this, i, 5), 594));
        }
    }
}
