package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication;

import X.C07UR;
import X.C07UX;
import X.C07UZ;
import X.C07V1;
import X.C1912507Ui;
import X.C1912607Uj;
import X.C1912707Uk;
import X.C1916707Vy;
import X.C2513509mM;
import X.C929640aBr;
import X.InterfaceC1916807Vz;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.base.model.message.IPaidLiveDataMessage;
import com.bytedance.android.live.base.model.message.IPaidLiveTypeModifyMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.ability.PaidAuthApi;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.message.PaidBusinessData;
import com.bytedance.android.livesdkapi.depend.message.WebcastPaidLiveDataMessage;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.xiaomi.push.BuildConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS13S1101000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class PaidRoomAuthenticationAbility implements C07UX, IPaidLiveMessageListener {
    public final IPaidSceneScope a;
    public final String b;
    public C07UZ c;
    public InterfaceC1916807Vz d;
    public int e;
    public final Lazy f;
    public Disposable g;

    @Override // X.C07VH
    public final void onStart() {
    }

    public String LIZ() {
        return this.b;
    }

    @Override // X.C07VH
    public final void onStop() {
        release();
    }

    @Override // X.C07UX
    public final void Pv() {
        this.c.getClass();
        LIZJ(3, this.c.LIZIZ);
    }

    @Override // X.C07UX
    public final void hs() {
        LIZJ(7, this.c.LIZIZ);
    }

    @Override // X.C07UX
    public void mo() {
        C07UZ c07uz = this.c;
        LIZJ(c07uz.LIZLLL, c07uz.LIZIZ);
    }

    @Override // X.C07UX
    public final void release() {
        LIZIZ(BuildConfig.BUILD_TYPE);
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = 0;
    }

    @Override // X.C07UX
    public final void uO0() {
        C07UZ c07uz = this.c;
        LIZJ(c07uz.LJ, c07uz.LIZIZ);
    }

    @Override // X.C07UX
    public final void Sp0() {
        LIZLLL();
        this.c.getClass();
        LIZJ(1, this.c.LIZIZ);
    }

    public void LIZLLL() {
        int iHashCode;
        this.c.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init paidLiveMessageManager[");
        C07V1 c07v1 = this.c.LJFF;
        if (c07v1 != null) {
            iHashCode = c07v1.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(']');
        LIZIZ(StringBuilderCache.release(sb));
        C07V1 c07v12 = this.c.LJFF;
        if (c07v12 != null) {
            c07v12.LIZ(this);
            LIZIZ("add MessageListener");
        } else {
            LIZIZ("null paidMessageManager!!!! register failed");
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IPaidLiveMessageListener.DefaultImpls.LIZ(this, iMessage);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener
    public void onPaidLiveTypeModifyMessage(IPaidLiveTypeModifyMessage iPaidLiveTypeModifyMessage) {
        IPaidLiveMessageListener.DefaultImpls.onPaidLiveTypeModifyMessage(this, iPaidLiveTypeModifyMessage);
    }

    public final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String strLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(msg);
        ALogger.d(strLIZ, StringBuilderCache.release(sb));
    }

    public PaidRoomAuthenticationAbility(IPaidSceneScope attachScene) {
        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
        this.a = attachScene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidRoomAuthenticationAbility[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(attachScene.getSceneEnum());
        sb.append("][");
        sb.append(attachScene.getPaidSceneViewEntry());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.c = new C07UZ();
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(377));
    }

    public void onPaidLiveDataMessage(IPaidLiveDataMessage iPaidLiveDataMessage) {
        WebcastPaidLiveDataMessage webcastPaidLiveDataMessage;
        PaidBusinessData paidBusinessData;
        if ((iPaidLiveDataMessage instanceof WebcastPaidLiveDataMessage) && (webcastPaidLiveDataMessage = (WebcastPaidLiveDataMessage) iPaidLiveDataMessage) != null && (paidBusinessData = webcastPaidLiveDataMessage.paidLiveData) != null) {
            boolean zAreEqual = Intrinsics.areEqual(String.valueOf(paidBusinessData.g), this.c.LIZIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPaidLiveDataMessage, start handle change, isActiveMsg = ");
            sb.append(zAreEqual);
            sb.append(", idType = ");
            sb.append(paidBusinessData.f);
            sb.append(", id = ");
            sb.append(paidBusinessData.e);
            sb.append(", ticketId = ");
            sb.append(paidBusinessData.g);
            sb.append(", currentPingId = ");
            sb.append(this.c.LIZIZ);
            sb.append(',');
            LIZIZ(StringBuilderCache.release(sb));
            if (!zAreEqual && this.a.getSceneEnum() != PaidSceneEnum.PAID_CAMERA) {
                return;
            }
            PaidLivePingV2Response paidLivePingV2Response = new PaidLivePingV2Response();
            paidLivePingV2Response.LIZ(String.valueOf(paidBusinessData.g));
            paidLivePingV2Response.c = paidBusinessData.a;
            paidLivePingV2Response.d = paidBusinessData.b;
            paidLivePingV2Response.e = paidBusinessData.c;
            paidLivePingV2Response.f = paidBusinessData.d;
            C2513509mM c2513509mM = new C2513509mM();
            c2513509mM.a = false;
            paidLivePingV2Response.g = c2513509mM;
            paidLivePingV2Response.h = -1L;
            if (!zAreEqual && this.a.getSceneEnum() == PaidSceneEnum.PAID_CAMERA) {
                C07UR c07ur = this.c.LIZ;
                if (c07ur != null) {
                    C07UR.LIZJ(c07ur, new C1912707Uk(String.valueOf(paidBusinessData.g), paidLivePingV2Response));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onPaidLiveDataMessage, PAID_CAMERA other purchase, idType = ");
                sb2.append(paidBusinessData.f);
                sb2.append(", id = ");
                sb2.append(paidBusinessData.e);
                sb2.append(", ticketId = ");
                sb2.append(paidBusinessData.g);
                sb2.append(", currentPingId = ");
                sb2.append(this.c.LIZIZ);
                sb2.append(',');
                LIZIZ(StringBuilderCache.release(sb2));
                return;
            }
            LJFF(paidLivePingV2Response);
        }
    }

    public final void LJFF(PaidLivePingV2Response paidLivePingV2Response) {
        Boolean boolValueOf;
        boolean z;
        C07UR c07ur;
        Object obj;
        if (paidLivePingV2Response != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleCurStateChange response -> ret_type : ");
            sb.append(paidLivePingV2Response.c);
            sb.append(" , delivery : ");
            sb.append(paidLivePingV2Response.f);
            sb.append(" , duration : ");
            sb.append(paidLivePingV2Response.e);
            sb.append(" , needDeliveryNotice : ");
            C2513509mM c2513509mM = paidLivePingV2Response.g;
            if (c2513509mM != null) {
                boolValueOf = Boolean.valueOf(c2513509mM.a);
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            LIZIZ(StringBuilderCache.release(sb));
            boolean zHasBuyTicket = this.a.getSceneContext().al1().getValue().hasBuyTicket();
            if (paidLivePingV2Response.c == 2) {
                z = true;
            } else {
                z = false;
            }
            if (zHasBuyTicket != z) {
                C929640aBr c929640aBr = C929640aBr.LIZIZ;
                Pair[] pairArr = new Pair[2];
                String str = "true";
                if (this.a.getSceneContext().al1().getValue().hasBuyTicket()) {
                    obj = "true";
                } else {
                    obj = "false";
                }
                pairArr[0] = TuplesKt.to("has_buy_ticket", obj);
                if (!this.a.getSceneContext().al1().getValue().hasFullRight()) {
                    str = "false";
                }
                pairArr[1] = TuplesKt.to("has_delivery", str);
                IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_RET_TYPE_UPDATE, MapsKt__MapsKt.mutableMapOf(pairArr), null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 4, null);
            }
            int i = paidLivePingV2Response.c;
            if (i != 1) {
                if (i == 2) {
                    int i2 = paidLivePingV2Response.f;
                    if (i2 == 1) {
                        C07UR c07ur2 = this.c.LIZ;
                        if (c07ur2 != null) {
                            C07UR.LIZJ(c07ur2, new C1912507Ui(paidLivePingV2Response.a, paidLivePingV2Response));
                            return;
                        }
                        return;
                    }
                    if (i2 != 0 || (c07ur = this.c.LIZ) == null) {
                        return;
                    }
                    C07UR.LIZJ(c07ur, new C1912607Uj(paidLivePingV2Response.a, paidLivePingV2Response));
                    return;
                }
                return;
            }
            C07UR c07ur3 = this.c.LIZ;
            if (c07ur3 == null) {
                return;
            }
            C07UR.LIZJ(c07ur3, new C1916707Vy((int) paidLivePingV2Response.h, paidLivePingV2Response.e, paidLivePingV2Response.a));
        }
    }

    @Override // X.C07UX
    public final void BN0(C07UZ info, InterfaceC1916807Vz interfaceC1916807Vz) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.c = info;
        this.d = interfaceC1916807Vz;
        LIZLLL();
    }

    public void LIZJ(int i, String pingId) {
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
        if (pingId.length() != 0 && !Intrinsics.areEqual(pingId, "0")) {
            if (this.a.getPaidSceneViewEntry().isPreview() && i == 7 && this.e == 6) {
                LIZIZ("skip authentication ping, last ping is delivery");
                this.e = i;
                return;
            }
            Disposable disposable = this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            this.g = ((PaidAuthApi) this.f.getValue()).paidLivePing(pingId, ProfileManager.VERSION, i, System.currentTimeMillis() / 1000, 0, 0L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS13S1101000_3(this, i, pingId, 2), 592), new AConsumerS91S0100000_3((Function1) new ALambdaS13S1101000_3(this, pingId, i, 3), 592));
            this.e = i;
            return;
        }
        LIZIZ("skip ping empty id");
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_CALL_PING_API_ZERO, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ping_type", String.valueOf(i)), TuplesKt.to("paid_live_type", String.valueOf(this.a.getSceneEnum().getPaidLiveTypeInt()))), null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 4, null);
    }
}
