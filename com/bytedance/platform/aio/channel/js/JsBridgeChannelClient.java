package com.bytedance.platform.aio.channel.js;

import X.AbstractC21135017gX;
import X.AbstractC21137117gs;
import X.C21095817aD;
import X.C21134117gO;
import X.C21134217gP;
import X.C21134317gQ;
import X.C21134417gR;
import X.C21134517gS;
import X.C21134617gT;
import X.C21134817gV;
import X.C21136117gi;
import X.C21136217gj;
import X.C21136317gk;
import X.C21136417gl;
import X.C21136517gm;
import X.C21136617gn;
import X.C21223317um;
import X.C790290Usa;
import X.C958660awf;
import X.InterfaceC21133717gK;
import X.InterfaceC21135417gb;
import X.InterfaceC21135617gd;
import X.InterfaceC21136017gh;
import X.InterfaceC790310Usc;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.aio.Severity;
import com.bytedance.platform.aio.channel.AbstractChannelClient;
import com.bytedance.platform.aio.channel.js.model.BytesContentType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.WritableArray;
import com.lynx.react.bridge.WritableMap;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class JsBridgeChannelClient extends AbstractChannelClient<Object, Object> {
    public final InterfaceC21135617gd LJI;
    public final C21134817gV LJII;
    public final C21134817gV LJIIIIZZ;
    public final Set<String> LJIIIZ;
    public final Set<String> LJIIJ;

    @Override // com.bytedance.platform.aio.channel.AbstractChannelClient
    public final void LIZ(String channelId) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        this.LJIIJ.remove(channelId);
    }

    public final void LJFF(String interfaceId) {
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        this.LJIIIZ.add(interfaceId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.17gV] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.17gV] */
    public JsBridgeChannelClient(InterfaceC21135617gd jsBridge) {
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        this.LJI = jsBridge;
        final JsBridgeChannelClient$jsbMethod$1 jsBridgeChannelClient$jsbMethod$1 = new JsBridgeChannelClient$jsbMethod$1(this);
        ?? r3 = new InterfaceC21135417gb<C21136417gl, Unit>(jsBridgeChannelClient$jsbMethod$1) { // from class: X.17gV
            public final Function1<C21136417gl, Unit> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(jsBridgeChannelClient$jsbMethod$1, "onMessage");
                this.LIZ = jsBridgeChannelClient$jsbMethod$1;
            }

            @Override // X.InterfaceC21135417gb
            public final Single<Unit> invoke(C21136417gl param) {
                Intrinsics.checkNotNullParameter(param, "param");
                try {
                    this.LIZ.invoke(param);
                    Single<Unit> singleJust = Single.just(Unit.INSTANCE);
                    Intrinsics.checkNotNullExpressionValue(singleJust, "just(t)");
                    return singleJust;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.pla.aio.cha1.js.jsb27", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    Single<Unit> singleError = Single.error(e);
                    Intrinsics.checkNotNullExpressionValue(singleError, "error(throwable)");
                    return singleError;
                }
            }
        };
        this.LJII = r3;
        final JsBridgeChannelClient$jsbV2Method$1 jsBridgeChannelClient$jsbV2Method$1 = new JsBridgeChannelClient$jsbV2Method$1(this);
        ?? r2 = new InterfaceC21135417gb<C21136417gl, Unit>(jsBridgeChannelClient$jsbV2Method$1) { // from class: X.17gV
            public final Function1<C21136417gl, Unit> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(jsBridgeChannelClient$jsbV2Method$1, "onMessage");
                this.LIZ = jsBridgeChannelClient$jsbV2Method$1;
            }

            @Override // X.InterfaceC21135417gb
            public final Single<Unit> invoke(C21136417gl param) {
                Intrinsics.checkNotNullParameter(param, "param");
                try {
                    this.LIZ.invoke(param);
                    Single<Unit> singleJust = Single.just(Unit.INSTANCE);
                    Intrinsics.checkNotNullExpressionValue(singleJust, "just(t)");
                    return singleJust;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.pla.aio.cha1.js.jsb27", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    Single<Unit> singleError = Single.error(e);
                    Intrinsics.checkNotNullExpressionValue(singleError, "error(throwable)");
                    return singleError;
                }
            }
        };
        this.LJIIIIZZ = r2;
        this.LJIIIZ = new LinkedHashSet();
        this.LJIIJ = new LinkedHashSet();
        C21223317um.LIZLLL("JsBridgeChannelClient", "init JsBridgeChannelClient: eventName: rpcChannelMessage, rpcChannelMessageV2");
        jsBridge.LIZ("rpcChannelMessage", r3);
        jsBridge.LIZ("rpcChannelMessageV2", r2);
    }

    @Override // com.bytedance.platform.aio.channel.AbstractChannelClient
    public final void LIZJ(List<? extends AbstractC21135017gX<? extends Object>> operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (AbstractC21135017gX<? extends Object> abstractC21135017gX : operations) {
            if (this.LJIIJ.contains(abstractC21135017gX.LIZ())) {
                arrayList.add(C21134117gO.LIZ(abstractC21135017gX));
            } else {
                arrayList2.add(C21134117gO.LIZ(abstractC21135017gX));
            }
        }
        if (arrayList.size() > 0) {
            InterfaceC21135617gd interfaceC21135617gd = this.LJI;
            C21136417gl c21136417gl = new C21136417gl();
            c21136417gl.LJFF(arrayList);
            Intrinsics.checkNotNullParameter(interfaceC21135617gd, "<this>");
            interfaceC21135617gd.LIZIZ(c21136417gl);
        }
        if (arrayList2.size() > 0) {
            InterfaceC21135617gd interfaceC21135617gd2 = this.LJI;
            C21136417gl c21136417gl2 = new C21136417gl();
            c21136417gl2.LJFF(arrayList2);
            Intrinsics.checkNotNullParameter(interfaceC21135617gd2, "<this>");
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            Iterator<T> it = c21136417gl2.LJ().iterator();
            while (it.hasNext()) {
                Object objLJ = ((AbstractC21137117gs) it.next()).LJ();
                if (objLJ instanceof byte[]) {
                    javaOnlyArray.pushByteArray((byte[]) objLJ);
                } else if (objLJ instanceof JavaOnlyArray) {
                    javaOnlyArray.pushArray((WritableArray) objLJ);
                } else if (objLJ instanceof JavaOnlyMap) {
                    javaOnlyArray.pushMap((WritableMap) objLJ);
                }
            }
            javaOnlyMap.put("aio_operations", javaOnlyArray);
            JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
            javaOnlyMap2.put("data", javaOnlyMap);
            interfaceC21135617gd2.LIZLLL(javaOnlyMap2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI(C21136417gl c21136417gl, boolean z) {
        AbstractC21135017gX c21134417gR;
        boolean z2;
        BytesContentType bytesContentType;
        JsonObject jsonObject;
        BytesContentType bytesContentType2;
        BytesContentType bytesContentType3;
        List<AbstractC21137117gs> listLJ = c21136417gl.LJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
        Iterator<T> it = listLJ.iterator();
        while (true) {
            boolean z3 = true;
            if (!it.hasNext()) {
                break;
            }
            AbstractC21137117gs abstractC21137117gs = (AbstractC21137117gs) it.next();
            Intrinsics.checkNotNullParameter(abstractC21137117gs, "<this>");
            if (abstractC21137117gs instanceof C21136117gi) {
                C21136117gi c21136117gi = (C21136117gi) abstractC21137117gs;
                String strLJI = c21136117gi.LJI();
                String strLJII = c21136117gi.LJII();
                String strLJIIIIZZ = c21136117gi.LJIIIIZZ();
                int iLJIIIZ = c21136117gi.LJIIIZ();
                if (iLJIIIZ == 0 || iLJIIIZ != 1) {
                    bytesContentType3 = BytesContentType.JSON;
                } else {
                    bytesContentType3 = BytesContentType.PROTOBUF;
                }
                c21134417gR = new C21134317gQ(strLJI, strLJII, strLJIIIIZZ, bytesContentType3);
            } else if (abstractC21137117gs instanceof C21136217gj) {
                C21136217gj c21136217gj = (C21136217gj) abstractC21137117gs;
                if (c21136217gj.LJIIIZ() == null) {
                    String strLJI2 = c21136217gj.LJI();
                    Object objLJIIIIZZ = c21136217gj.LJIIIIZZ();
                    if (objLJIIIIZZ == null || (jsonObject = C21095817aD.LJ(objLJIIIIZZ)) == null) {
                        jsonObject = new JsonObject();
                    }
                    int iLJII = c21136217gj.LJII();
                    if (iLJII == 0 || iLJII != 1) {
                        bytesContentType2 = BytesContentType.JSON;
                    } else {
                        bytesContentType2 = BytesContentType.PROTOBUF;
                    }
                    c21134417gR = new C21134217gP(strLJI2, jsonObject, bytesContentType2);
                } else {
                    String strLJI3 = c21136217gj.LJI();
                    C21136317gk c21136317gkLJIIIZ = c21136217gj.LJIIIZ();
                    Intrinsics.checkNotNull(c21136317gkLJIIIZ);
                    Intrinsics.checkNotNullParameter(c21136317gkLJIIIZ, "<this>");
                    C958660awf c958660awf = new C958660awf(c21136317gkLJIIIZ.LJ(), c21136317gkLJIIIZ.LJI(), c21136317gkLJIIIZ.LJFF());
                    int iLJII2 = c21136217gj.LJII();
                    if (iLJII2 == 0 || iLJII2 != 1) {
                        bytesContentType = BytesContentType.JSON;
                    } else {
                        bytesContentType = BytesContentType.PROTOBUF;
                    }
                    c21134417gR = new C21134417gR(strLJI3, c958660awf, bytesContentType);
                }
            } else if (abstractC21137117gs instanceof C21136517gm) {
                C21136517gm c21136517gm = (C21136517gm) abstractC21137117gs;
                String strLJI4 = c21136517gm.LJI();
                if ((c21136517gm.LJII() & 2) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((c21136517gm.LJII() & 1) == 0) {
                    z3 = false;
                }
                c21134417gR = new C21134517gS(strLJI4, z2, z3);
            } else if (abstractC21137117gs instanceof C21136617gn) {
                c21134417gR = new C21134617gT(((C21136617gn) abstractC21137117gs).LJI());
            } else {
                c21134417gR = new C21134417gR("", new C958660awf("", "", MapsKt__MapsKt.emptyMap()), BytesContentType.JSON);
            }
            arrayList.add(c21134417gR);
        }
        List<AbstractC21135017gX> operations = CollectionsKt___CollectionsKt.toList(arrayList);
        Intrinsics.checkNotNullParameter(operations, "operations");
        for (AbstractC21135017gX abstractC21135017gX : operations) {
            if (abstractC21135017gX instanceof C21134317gQ) {
                C21134317gQ op = (C21134317gQ) abstractC21135017gX;
                Intrinsics.checkNotNullParameter(op, "op");
                if (op.LIZ.length() != 0 && !this.LIZJ.containsKey(op.LIZ)) {
                    AbstractChannelClient<Object, Object>.a aVarLIZIZ = LIZIZ(op.LIZ);
                    this.LIZJ.put(op.LIZ, aVarLIZIZ);
                    String str = this.LIZIZ;
                    InterfaceC790310Usc.LIZ.getClass();
                    InterfaceC790310Usc interfaceC790310Usc = C790290Usa.LIZIZ;
                    Severity severity = Severity.DEBUG;
                    if (interfaceC790310Usc.LIZIZ(severity, str)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("remote connected, channel = ");
                        sb.append(aVarLIZIZ);
                        interfaceC790310Usc.LIZ(severity, str, StringBuilderCache.release(sb));
                    }
                    LIZLLL(op.LIZIZ, op.LIZJ, op.LIZ, z);
                    this.LJ.LIZ(op.LIZIZ, op.LIZJ, aVarLIZIZ, op.LIZLLL);
                }
            } else if (abstractC21135017gX instanceof C21134217gP) {
                C21134217gP op2 = (C21134217gP) abstractC21135017gX;
                Intrinsics.checkNotNullParameter(op2, "op");
                AbstractChannelClient.a aVar = (AbstractChannelClient.a) ((LinkedHashMap) this.LIZJ).get(op2.LIZ);
                if (aVar != null) {
                    T t2 = op2.LIZIZ;
                    if (!aVar.LJ) {
                        InterfaceC21133717gK<R> interfaceC21133717gK = aVar.LJI;
                        if (interfaceC21133717gK == 0) {
                            String str2 = aVar.LIZLLL;
                            InterfaceC790310Usc.LIZ.getClass();
                            InterfaceC790310Usc interfaceC790310Usc2 = C790290Usa.LIZIZ;
                            Severity severity2 = Severity.ERROR;
                            if (interfaceC790310Usc2.LIZIZ(severity2, str2)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("reader missed data, channel = ");
                                sb2.append(aVar);
                                interfaceC790310Usc2.LIZ(severity2, str2, StringBuilderCache.release(sb2));
                            }
                            aVar.LJII = true;
                            aVar.LJ("internal_error", "reader is not set", null, BytesContentType.JSON);
                            aVar.close();
                        } else {
                            interfaceC21133717gK.LIZIZ(t2);
                        }
                    }
                }
            } else if (abstractC21135017gX instanceof C21134417gR) {
                C21134417gR op3 = (C21134417gR) abstractC21135017gX;
                Intrinsics.checkNotNullParameter(op3, "op");
                AbstractChannelClient.a aVar2 = (AbstractChannelClient.a) ((LinkedHashMap) this.LIZJ).get(op3.LIZ);
                if (aVar2 != null) {
                    C958660awf c958660awf2 = op3.LIZIZ;
                    String category = c958660awf2.LIZ;
                    String message = c958660awf2.LIZIZ;
                    Map<String, String> extra = c958660awf2.LIZJ;
                    Intrinsics.checkNotNullParameter(category, "category");
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    if (!aVar2.LJ) {
                        InterfaceC21133717gK<R> interfaceC21133717gK2 = aVar2.LJI;
                        if (interfaceC21133717gK2 == 0) {
                            String str3 = aVar2.LIZLLL;
                            InterfaceC790310Usc.LIZ.getClass();
                            InterfaceC790310Usc interfaceC790310Usc3 = C790290Usa.LIZIZ;
                            Severity severity3 = Severity.ERROR;
                            if (interfaceC790310Usc3.LIZIZ(severity3, str3)) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("reader missed an error, channel = ");
                                sb3.append(aVar2);
                                interfaceC790310Usc3.LIZ(severity3, str3, StringBuilderCache.release(sb3));
                            }
                            aVar2.LJII = true;
                            aVar2.LJ("internal_error", "reader is not set", null, BytesContentType.JSON);
                            aVar2.close();
                        } else {
                            interfaceC21133717gK2.LIZ(category, message, extra);
                        }
                    }
                }
            } else if (abstractC21135017gX instanceof C21134517gS) {
                C21134517gS c21134517gS = (C21134517gS) abstractC21135017gX;
                AbstractChannelClient.a aVar3 = (AbstractChannelClient.a) ((LinkedHashMap) this.LIZJ).get(c21134517gS.LIZ);
                if (aVar3 != null) {
                    if (c21134517gS.LIZIZ) {
                        String str4 = this.LIZIZ;
                        InterfaceC790310Usc.LIZ.getClass();
                        InterfaceC790310Usc interfaceC790310Usc4 = C790290Usa.LIZIZ;
                        Severity severity4 = Severity.DEBUG;
                        if (interfaceC790310Usc4.LIZIZ(severity4, str4)) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("remote read closed, channel = ");
                            sb4.append(aVar3);
                            interfaceC790310Usc4.LIZ(severity4, str4, StringBuilderCache.release(sb4));
                        }
                        aVar3.LJII(false);
                    }
                    if (c21134517gS.LIZJ) {
                        String str5 = this.LIZIZ;
                        InterfaceC790310Usc.LIZ.getClass();
                        InterfaceC790310Usc interfaceC790310Usc5 = C790290Usa.LIZIZ;
                        Severity severity5 = Severity.DEBUG;
                        if (interfaceC790310Usc5.LIZIZ(severity5, str5)) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("remote write closed, channel = ");
                            sb5.append(aVar3);
                            interfaceC790310Usc5.LIZ(severity5, str5, StringBuilderCache.release(sb5));
                        }
                        aVar3.LJI(false);
                    }
                }
            } else if (abstractC21135017gX instanceof C21134617gT) {
                C21134617gT c21134617gT = (C21134617gT) abstractC21135017gX;
                LJFF(c21134617gT.LIZ);
                InterfaceC21136017gh interfaceC21136017gh = this.LJFF;
                if (interfaceC21136017gh != null) {
                    interfaceC21136017gh.onRegister(c21134617gT.LIZ);
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void LJ(String interfaceId, String methodId, String channelId) {
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        Intrinsics.checkNotNullParameter(methodId, "methodId");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        if (this.LJIIIZ.contains(interfaceId)) {
            this.LJIIJ.add(channelId);
        }
    }

    public final void LIZLLL(String interfaceId, String methodId, String channelId, boolean z) {
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        Intrinsics.checkNotNullParameter(methodId, "methodId");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        if (!z) {
            this.LJIIJ.add(channelId);
        }
    }
}
