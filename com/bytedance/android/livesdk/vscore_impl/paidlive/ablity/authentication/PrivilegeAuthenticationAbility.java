package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication;

import X.C929640aBr;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.livesdk.vscore_api.paidlive.ability.PaidAuthApi;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS109S0101000_3;
import kotlin.jvm.internal.ALambdaS13S1101000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PrivilegeAuthenticationAbility extends PaidRoomAuthenticationAbility {
    public final String h;

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility
    public final String LIZ() {
        return this.h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivilegeAuthenticationAbility(IPaidSceneScope attachScene) {
        super(attachScene);
        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivilegeAuthenticationAbility[");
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
            if (r0 == 0) goto Lc6
            com.bytedance.android.livesdkapi.depend.message.WebcastPaidLiveDataMessage r9 = (com.bytedance.android.livesdkapi.depend.message.WebcastPaidLiveDataMessage) r9
            if (r9 == 0) goto Lc6
            com.bytedance.android.livesdkapi.depend.message.PaidBusinessData r3 = r9.paidLiveData
            if (r3 == 0) goto Lc6
            java.util.Map<java.lang.Long, java.lang.Integer> r7 = r3.j
            r4 = 0
            if (r7 == 0) goto L46
            X.07UZ r0 = r8.c     // Catch: java.lang.Exception -> L1a
            java.lang.String r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L1a
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L1a
            goto L28
        L1a:
            r6 = move-exception
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.vsc.pai.abl.aut14.pri27"
            java.lang.String r0 = "gpin1id2lon"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r5, r2)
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
            int r0 = r3.f
            r5.append(r0)
            java.lang.String r0 = ", id = "
            r5.append(r0)
            long r0 = r3.e
            r5.append(r0)
            java.lang.String r0 = ", ticketId = "
            r5.append(r0)
            long r0 = r3.g
            r5.append(r0)
            java.lang.String r0 = ", currentPingId = "
            r5.append(r0)
            X.07UZ r0 = r8.c
            java.lang.String r0 = r0.LIZIZ
            r5.append(r0)
            java.lang.String r0 = ", purchasePaidLiveType = "
            r5.append(r0)
            int r0 = r3.k
            r5.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            r8.LIZIZ(r0)
            if (r2 != 0) goto L91
            return
        L91:
            com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response r2 = new com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response
            r2.<init>()
            long r0 = r3.g
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2.LIZ(r0)
            int r0 = r3.a
            r2.c = r0
            long r0 = r3.c
            r2.e = r0
            int r0 = r3.d
            r2.f = r0
            X.09mM r0 = new X.09mM
            r0.<init>()
            r0.a = r4
            r2.g = r0
            r0 = -1
            r2.h = r0
            int r0 = r3.k
            r2.i = r0
            X.07Vz r0 = r8.d
            if (r0 == 0) goto Lc3
            r0.LIZ(r2)
        Lc3:
            r8.LJFF(r2)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PrivilegeAuthenticationAbility.onPaidLiveDataMessage(com.bytedance.android.live.base.model.message.IPaidLiveDataMessage):void");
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
        if (pingId.length() != 0 && !Intrinsics.areEqual(pingId, "0")) {
            Disposable disposable = this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            this.g = ((PaidAuthApi) this.f.getValue()).paidLivePing(pingId, ProfileManager.VERSION, i, System.currentTimeMillis() / 1000, this.a.getSceneEnum().getPaidLiveTypeInt(), Long.parseLong(pingId)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS13S1101000_3(this, i, pingId, 4), 593), new AConsumerS91S0100000_3((Function1) new ALambdaS109S0101000_3(this, i, 4), 593));
            return;
        }
        LIZIZ("skip ping empty id");
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_CALL_PING_API_ZERO, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ping_type", String.valueOf(i)), TuplesKt.to("paid_live_type", String.valueOf(this.a.getSceneEnum().getPaidLiveTypeInt()))), null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 4, null);
    }
}
