package com.ss.android.ugc.aweme.platform.collect.imp.aweme;

import X.C1340740ksv;
import X.C1340850kt6;
import X.C1340930ktE;
import X.C1340940ktF;
import X.C1340970ktI;
import X.C1341050ktQ;
import X.C1341130ktY;
import X.InterfaceC1074120dwt;
import X.InterfaceC1340670kso;
import X.InterfaceC1340760ksx;
import X.InterfaceC1340780ksz;
import X.InterfaceC1341060ktR;
import X.InterfaceC1341230kti;
import X.InterfaceC1341300ktp;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.favorites.model.CollectsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.CollectController;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class AwemeCollectBuilder<V extends InterfaceC1340780ksz> implements InterfaceC1341060ktR<V> {
    public InterfaceC1340670kso<C1341050ktQ> LIZ;
    public InterfaceC1340760ksx<C1341050ktQ, V, CollectsResponse> LIZIZ;
    public InterfaceC1074120dwt<C1341050ktQ> LIZJ;
    public final C1340740ksv LIZLLL = C1340740ksv.LIZ;

    @Override // X.InterfaceC1341060ktR
    public final InterfaceC1340760ksx<C1341050ktQ, V, CollectsResponse> LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1341060ktR
    public final InterfaceC1340670kso<C1341050ktQ> LJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1341060ktR
    public final void LIZLLL() {
        this.LIZIZ = new C1340930ktE(AFLambdaS386S0000000_28.get$arr$(119));
    }

    @Override // X.InterfaceC1341060ktR
    public final void LIZJ(C1340850kt6 c1340850kt6) {
        this.LIZ = c1340850kt6;
    }

    @Override // X.InterfaceC1341060ktR
    public final void LJI(InterfaceC1340760ksx<C1341050ktQ, V, CollectsResponse> interfaceC1340760ksx) {
        this.LIZIZ = interfaceC1340760ksx;
    }

    @Override // X.InterfaceC1341060ktR
    public final void LJFF(Function3<? super EventMapBuilder, ? super Boolean, ? super Aweme, Unit> function3) {
        this.LIZJ = new AwemeCollectMob(function3);
    }

    @Override // X.InterfaceC1341060ktR
    public final void LIZ(Function1<? super C1340940ktF, Unit> paramsBuilder) {
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        this.LIZIZ = new C1340930ktE(paramsBuilder);
    }

    public final CollectClient<C1341050ktQ, C1341130ktY, V, CollectsResponse> LJII(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        AwemeCollectRequester awemeCollectRequester = new AwemeCollectRequester();
        InterfaceC1340670kso c1340970ktI = this.LIZ;
        if (c1340970ktI == null) {
            c1340970ktI = new C1340970ktI();
        }
        AwemeCollectEventManager awemeCollectEventManager = AwemeCollectEventManager.LIZLLL;
        AwemeCollectStatusManager awemeCollectStatusManager = new AwemeCollectStatusManager();
        InterfaceC1340760ksx interfaceC1340760ksx = this.LIZIZ;
        if (interfaceC1340760ksx == null) {
            interfaceC1340760ksx = this.LIZLLL;
        }
        InterfaceC1074120dwt awemeCollectMob = this.LIZJ;
        if (awemeCollectMob == null) {
            awemeCollectMob = new AwemeCollectMob(null);
        }
        return new CollectClient<>(awemeCollectRequester, c1340970ktI, awemeCollectEventManager, interfaceC1340760ksx, awemeCollectStatusManager, awemeCollectMob, new InterfaceC1341230kti<C1341050ktQ, CollectsResponse>() { // from class: X.0ktT
            @Override // X.InterfaceC1341230kti
            public final void LJFF(String tag2, InterfaceC1340790kt0 interfaceC1340790kt0) {
                C1341050ktQ collectData = (C1341050ktQ) interfaceC1340790kt0;
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logCollectAllow tag: ");
                sb.append(tag2);
                sb.append(' ');
                sb.append(collectData.id());
                ALog.i("AwemeCollectLogger", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1341230kti
            public final void LIZ(String tag2, InterfaceC1340790kt0 interfaceC1340790kt0, int i) {
                C1341050ktQ collectData = (C1341050ktQ) interfaceC1340790kt0;
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logCollectDisAllow tag: ");
                sb.append(tag2);
                sb.append(' ');
                sb.append(collectData.id());
                sb.append(" errorCode ");
                sb.append(i);
                ALog.i("AwemeCollectLogger", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1341230kti
            public final void LIZIZ(String tag2, InterfaceC1340790kt0 interfaceC1340790kt0, String from) {
                C1341050ktQ collectData = (C1341050ktQ) interfaceC1340790kt0;
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                Intrinsics.checkNotNullParameter(from, "from");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logCollectClick tag: ");
                sb.append(tag2);
                sb.append(" from ");
                sb.append(from);
                sb.append(' ');
                sb.append(collectData.id());
                ALog.i("AwemeCollectLogger", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1341230kti
            public final void LIZJ(Class downgradeType, String tag2, String msg) {
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(downgradeType, "downgradeType");
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDowngrade tag: ");
                sb.append(tag2);
                sb.append(" downgradeType class ");
                sb.append(downgradeType.getName());
                sb.append(' ');
                sb.append(msg);
                ALog.i("AwemeCollectLogger", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1341230kti
            public final void LJII(InterfaceC1340790kt0 interfaceC1340790kt0, String tag2, boolean z) {
                C1341050ktQ collectData = (C1341050ktQ) interfaceC1340790kt0;
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logCollectRequestStart tag: ");
                sb.append(tag2);
                sb.append(' ');
                sb.append(collectData.id());
                sb.append(" toCollect ");
                sb.append(z);
                ALog.i("AwemeCollectLogger", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1341230kti
            public final void LIZLLL(String tag2, InterfaceC1340790kt0 interfaceC1340790kt0, boolean z, CollectsResponse response) {
                C1341050ktQ collectData = (C1341050ktQ) interfaceC1340790kt0;
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                Intrinsics.checkNotNullParameter(response, "response");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logCollectRequestSuccess tag: ");
                sb.append(tag2);
                sb.append(' ');
                sb.append(collectData.id());
                sb.append(" toCollect ");
                sb.append(z);
                ALog.i("AwemeCollectLogger", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1341230kti
            public final void LJ(String tag2, InterfaceC1340790kt0 interfaceC1340790kt0, boolean z, Exception ex) {
                C1341050ktQ collectData = (C1341050ktQ) interfaceC1340790kt0;
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                Intrinsics.checkNotNullParameter(ex, "ex");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logCollectRequestError tag: ");
                sb.append(tag2);
                sb.append(' ');
                sb.append(collectData.id());
                sb.append(" toCollect ");
                sb.append(z);
                ALog.e("AwemeCollectLogger", StringBuilderCache.release(sb), ex);
            }

            @Override // X.InterfaceC1341230kti
            public final void LJI(String tag2, InterfaceC1340790kt0 interfaceC1340790kt0, boolean z, ICollectEventManager.CollectEventReason reason, String from) {
                C1341050ktQ collectData = (C1341050ktQ) interfaceC1340790kt0;
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(from, "from");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logCollectStatusChange tag: ");
                sb.append(tag2);
                sb.append(' ');
                sb.append(collectData.id());
                sb.append(" collect ");
                sb.append(z);
                sb.append(" reason ");
                sb.append(reason);
                sb.append(" from ");
                sb.append(from);
                ALog.i("AwemeCollectLogger", StringBuilderCache.release(sb));
            }
        }, new InterfaceC1341300ktp<C1341050ktQ, CollectsResponse>() { // from class: X.0kth
            public static void LIZJ(CollectClient collectClient, boolean z, Map map) {
                String str;
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "0"), TuplesKt.to("enter_from", collectClient.LJI()), TuplesKt.to("call_from", collectClient.LJIIIIZZ));
                mapMutableMapOf.putAll(map);
                JSONObject jSONObject = new JSONObject(MapsKt__MapsKt.toMap(mapMutableMapOf));
                if (z) {
                    str = "collect_video";
                } else {
                    str = "uncollect_video";
                }
                MonitorUtils.monitorEvent(str, jSONObject, null, null);
            }

            @Override // X.InterfaceC1341300ktp
            public final void LIZIZ(CollectClient client, InterfaceC1340790kt0 data, boolean z, String tag2, Object response) {
                Intrinsics.checkNotNullParameter(client, "client");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(response, "response");
                LIZJ(client, z, MapsKt__MapsKt.emptyMap());
            }

            @Override // X.InterfaceC1341300ktp
            public final void LIZ(CollectClient client, InterfaceC1340790kt0 data, boolean z, String tag2, Exception ex) {
                int errorCode;
                int i;
                Intrinsics.checkNotNullParameter(client, "client");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(tag2, "tag");
                Intrinsics.checkNotNullParameter(ex, "ex");
                if (ex instanceof NetworkNotAvailabeException) {
                    errorCode = -1;
                    i = 0;
                } else if (ex instanceof CronetIOException) {
                    CronetIOException cronetIOException = (CronetIOException) ex;
                    int statusCode = cronetIOException.getStatusCode();
                    if (400 <= statusCode && statusCode < 600) {
                        errorCode = cronetIOException.getStatusCode();
                        i = 1;
                    } else {
                        errorCode = -2;
                        i = 2;
                    }
                } else if (ex instanceof ApiServerException) {
                    errorCode = ((ApiException) ex).getErrorCode();
                    if (400 <= errorCode && errorCode < 600) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                } else {
                    errorCode = 0;
                    i = 0;
                }
                LIZJ(client, z, MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", String.valueOf(errorCode)), TuplesKt.to(PushMessageHelper.ERROR_TYPE, String.valueOf(i))));
            }
        }, tag, new CollectController());
    }
}
