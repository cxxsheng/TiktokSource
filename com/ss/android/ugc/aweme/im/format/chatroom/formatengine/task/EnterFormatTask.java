package com.ss.android.ugc.aweme.im.format.chatroom.formatengine.task;

import X.AbstractC1707970uRE;
import X.C12MO;
import X.C1621630sBy;
import X.C1707750uQs;
import X.C1707990uRG;
import X.C1708040uRL;
import X.C1711350uWg;
import X.C1711360uWh;
import X.C1723450uqC;
import X.C1751770vZs;
import X.C800110VKc;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1708010uRI;
import Y.AConsumerS121S0100000_34;
import android.content.Context;
import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.utils.FormatRoomApi;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS59S0100100_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EnterFormatTask extends AbstractC1707970uRE {
    public final InterfaceC1708010uRI LIZIZ;
    public final C1708040uRL LIZJ;
    public final C1711350uWg LIZLLL;
    public boolean LJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.0FyP] */
    @Override // X.AbstractC1707970uRE
    public final void LIZ(Map<String, ? extends Object> map) {
        C1708040uRL c1708040uRL;
        Map map2;
        IHostAction iHostAction;
        boolean z;
        String str;
        boolean z2;
        String value;
        Observable<C12MO<FormatRoom>> observableObserveOn;
        Disposable disposableSubscribe;
        InterfaceC1702306eo<String> interfaceC1702306eoGl1;
        String value2;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        InterfaceC1162704Zy<C1707750uQs> interfaceC1162704ZyNl1;
        C1707750uQs value3;
        AudioManager audioManager;
        InterfaceC1162304Zu interfaceC1162304Zu;
        if (!this.LJ && (c1708040uRL = this.LIZJ) != null) {
            long j = c1708040uRL.LIZIZ;
            long j2 = c1708040uRL.LIZJ;
            String imConvId = c1708040uRL.LIZLLL;
            C1711350uWg c1711350uWg = this.LIZLLL;
            if (c1711350uWg == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c1711350uWg.z.LIZ(c1711350uWg, C1711350uWg.F[24])) == null || (map2 = (Map) interfaceC1162304Zu.getValue()) == null) {
                map2 = new HashMap();
            }
            this.LJ = true;
            C1711360uWh.LIZ.getClass();
            Context contextLJI = C1621630sBy.LJI();
            Object systemService = null;
            if (contextLJI != null) {
                systemService = contextLJI.getSystemService("audio");
            }
            if (((systemService instanceof AudioManager) && (audioManager = (AudioManager) systemService) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3) <= 0) || ((iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class)) != null && iHostAction.getMuteStatus())) {
                z = true;
            } else {
                z = false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(imConvId);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C1711350uWg c1711350uWg2 = this.LIZLLL;
            String str2 = "";
            if (c1711350uWg2 == null || (interfaceC1162704ZyNl1 = c1711350uWg2.nl1()) == null || (value3 = interfaceC1162704ZyNl1.getValue()) == null || (str = value3.LIZ) == null) {
                str = "";
            }
            linkedHashMap.put("query", str);
            if (conversationLJII != null && conversationLJII.getUnreadCount() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            linkedHashMap.put("unread", C800110VKc.LIZIZ(z2));
            linkedHashMap.putAll(map2);
            FormatRoomApi formatRoomApi = C1751770vZs.LIZ;
            C1711350uWg c1711350uWg3 = this.LIZLLL;
            if (c1711350uWg3 == null || (interfaceC1702306eoFl1 = c1711350uWg3.fl1()) == null || (value = interfaceC1702306eoFl1.getValue()) == null) {
                value = "";
            }
            C1711350uWg c1711350uWg4 = this.LIZLLL;
            if (c1711350uWg4 != null && (interfaceC1702306eoGl1 = c1711350uWg4.gl1()) != null && (value2 = interfaceC1702306eoGl1.getValue()) != null) {
                str2 = value2;
            }
            Intrinsics.checkNotNullParameter(imConvId, "imConvId");
            Observable<C12MO<FormatRoom>> observableSubscribeOn = C1751770vZs.LIZ.enterFormat(new Object(j, z, value, str2, j2, imConvId, linkedHashMap) { // from class: X.0FyP

                @SerializedName("format_id")
                public final long LIZ;

                @SerializedName("is_global_silent")
                public final boolean LIZIZ;

                @SerializedName("enter_from")
                public final String LIZJ;

                @SerializedName("enter_method")
                public final String LIZLLL;

                @SerializedName("biz_room_id")
                public final long LJ;

                @SerializedName("im_conv_id")
                public final String LJFF;

                @SerializedName(MiPushMessage.KEY_EXTRA)
                public final Map<String, String> LJI;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C411700FyP)) {
                        return false;
                    }
                    C411700FyP c411700FyP = (C411700FyP) obj;
                    return this.LIZ == c411700FyP.LIZ && this.LIZIZ == c411700FyP.LIZIZ && Intrinsics.areEqual(this.LIZJ, c411700FyP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c411700FyP.LIZLLL) && this.LJ == c411700FyP.LJ && Intrinsics.areEqual(this.LJFF, c411700FyP.LJFF) && Intrinsics.areEqual(this.LJI, c411700FyP.LJI);
                }

                public final int hashCode() {
                    long j3 = this.LIZ;
                    int iHashCode = ((((((((int) (j3 ^ (j3 >>> 32))) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
                    long j4 = this.LJ;
                    int iHashCode2 = (((iHashCode + ((int) ((j4 >>> 32) ^ j4))) * 31) + this.LJFF.hashCode()) * 31;
                    Map<String, String> map3 = this.LJI;
                    return iHashCode2 + (map3 == null ? 0 : map3.hashCode());
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("EnterFormatRequest(formatId=");
                    sb.append(this.LIZ);
                    sb.append(", isGlobalSilent=");
                    sb.append(this.LIZIZ);
                    sb.append(", enterFrom=");
                    sb.append(this.LIZJ);
                    sb.append(", enterMethod=");
                    sb.append(this.LIZLLL);
                    sb.append(", bizRoomId=");
                    sb.append(this.LJ);
                    sb.append(", imConvId=");
                    sb.append(this.LJFF);
                    sb.append(", extra=");
                    sb.append(this.LJI);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                {
                    Intrinsics.checkNotNullParameter(value, "enterFrom");
                    Intrinsics.checkNotNullParameter(str2, "enterMethod");
                    Intrinsics.checkNotNullParameter(imConvId, "imConvId");
                    this.LIZ = j;
                    this.LIZIZ = z;
                    this.LIZJ = value;
                    this.LIZLLL = str2;
                    this.LJ = j2;
                    this.LJFF = imConvId;
                    this.LJI = linkedHashMap;
                }
            }).subscribeOn(Schedulers.io());
            if (observableSubscribeOn != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS121S0100000_34(new ALambdaS59S0100100_34(this, jCurrentTimeMillis, 6), 75), new AConsumerS121S0100000_34(new ALambdaS59S0100100_34(this, jCurrentTimeMillis, 7), 75))) != null) {
                DisposableKt.bind(disposableSubscribe, (CompositeDisposable) this.LIZJ.LJFF.getValue());
            }
        }
    }

    public EnterFormatTask(C1707990uRG formatLifecycleDispatcher, C1708040uRL c1708040uRL, C1711350uWg c1711350uWg) {
        Intrinsics.checkNotNullParameter(formatLifecycleDispatcher, "formatLifecycleDispatcher");
        this.LIZIZ = formatLifecycleDispatcher;
        this.LIZJ = c1708040uRL;
        this.LIZLLL = c1711350uWg;
    }
}
