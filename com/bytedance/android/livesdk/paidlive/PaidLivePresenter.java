package com.bytedance.android.livesdk.paidlive;

import X.C07NN;
import X.C07NZ;
import X.C07PC;
import X.C07U5;
import X.C07U7;
import X.C07UH;
import X.C07UN;
import X.C07UO;
import X.C07UU;
import X.C07V1;
import X.C07V6;
import X.C07VA;
import X.C1911907Uc;
import X.C1912807Ul;
import X.C2359291HGy;
import X.C926220a6L;
import X.C929640aBr;
import X.C930870aDq;
import X.InterfaceC1162204Zt;
import X.InterfaceC1429805bx;
import X.InterfaceC1893907Ne;
import X.InterfaceC1910407Tn;
import Y.ADListenerS292S0000000_3;
import Y.AObjectS143S0100000_3;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.message.IPaidLiveDataMessage;
import com.bytedance.android.live.base.model.message.IPaidLiveTypeModifyMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdk.paidlive.PaidLivePresenter;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.PaidLiveTypeModifyData;
import com.bytedance.android.livesdkapi.depend.message.WebcastPaidLiveTypeModifyMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.AsyncAuthData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback;
import com.bytedance.android.livesdkapi.paidlive.PreviewPlayClientGetter;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveRefreshStreamListener;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes34.dex */
public final class PaidLivePresenter implements IPaidLivePresenter, InterfaceC1429805bx {
    public boolean A;
    public final String B;
    public long C;
    public IPaidScope a;
    public Room b;
    public ViewGroup c;
    public C07VA d;
    public HashMap<String, String> e;
    public PaidLiveCallback f;
    public PreviewPlayClientGetter g;
    public ILivePlayerClient h;
    public Integer i;
    public C07V1 k;
    public boolean n;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6888t;
    public PaidSceneViewEntry j = PaidSceneViewEntry.UNKNOWN;
    public boolean l = true;

    /* renamed from: m, reason: collision with root package name */
    public final C07UO f6887m = new C07UO(new ALambdaS834S0100000_3(this, 362), new ALambdaS834S0100000_3(this, 363));
    public final List<LifecycleObserver> o = new ArrayList();
    public boolean p = true;
    public final ConcurrentHashMap<PaidSceneViewEntry, Boolean> q = new ConcurrentHashMap<>();
    public final Lazy u = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(323));
    public final AObjectS143S0100000_3 v = new AObjectS143S0100000_3(this, BuildConfig.VERSION_CODE);
    public final C07UN w = new IPaidLiveMessageListener() { // from class: X.07UN
        @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener
        public final void onPaidLiveDataMessage(IPaidLiveDataMessage iPaidLiveDataMessage) {
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
        public final void onMessage(IMessage iMessage) {
            IPaidLiveMessageListener.DefaultImpls.LIZ(this, iMessage);
        }

        @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener
        public final void onPaidLiveTypeModifyMessage(IPaidLiveTypeModifyMessage iPaidLiveTypeModifyMessage) {
            PaidLiveTypeModifyData paidLiveTypeModifyData;
            Long lValueOf;
            Long lValueOf2;
            Integer numValueOf;
            Room room;
            Integer num;
            Map<String, C2556109tE> linkedHashMap;
            PaidLiveData paidLiveData;
            PaidLiveData paidLiveData2;
            Room room2;
            PaidLiveData paidLiveData3;
            Map<String, C2556109tE> privilegeInfo;
            WebcastPaidLiveTypeModifyMessage webcastPaidLiveTypeModifyMessage;
            Integer numValueOf2 = null;
            if ((iPaidLiveTypeModifyMessage instanceof WebcastPaidLiveTypeModifyMessage) && (webcastPaidLiveTypeModifyMessage = (WebcastPaidLiveTypeModifyMessage) iPaidLiveTypeModifyMessage) != null) {
                paidLiveTypeModifyData = webcastPaidLiveTypeModifyMessage.paidLiveModifyData;
            } else {
                paidLiveTypeModifyData = null;
            }
            PaidLivePresenter paidLivePresenter = this.a;
            if (paidLiveTypeModifyData != null) {
                lValueOf = Long.valueOf(paidLiveTypeModifyData.a);
            } else {
                lValueOf = null;
            }
            Room room3 = paidLivePresenter.b;
            if (room3 != null) {
                lValueOf2 = Long.valueOf(room3.getId());
            } else {
                lValueOf2 = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(lValueOf, lValueOf2);
            String str = paidLivePresenter.B;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPaidLiveTypeModifyMessage, start handle change, isActiveMsg = ");
            sb.append(zAreEqual);
            ALogger.d(str, StringBuilderCache.release(sb));
            if (!zAreEqual) {
                return;
            }
            if (paidLiveTypeModifyData != null) {
                numValueOf = Integer.valueOf(paidLiveTypeModifyData.c);
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() != 1 && numValueOf.intValue() != 2) {
                    if (numValueOf.intValue() == 3 && (room2 = paidLivePresenter.b) != null && (paidLiveData3 = room2.paidLiveData) != null && (privilegeInfo = paidLiveData3.getPrivilegeInfo()) != null) {
                        C2556109tE c2556109tE = paidLiveTypeModifyData.b;
                        if (c2556109tE != null) {
                            numValueOf2 = Integer.valueOf(c2556109tE.c);
                        }
                        privilegeInfo.remove(String.valueOf(numValueOf2));
                    }
                } else {
                    Room room4 = paidLivePresenter.b;
                    if (room4 == null || (paidLiveData2 = room4.paidLiveData) == null || (linkedHashMap = paidLiveData2.getPrivilegeInfo()) == null) {
                        linkedHashMap = new LinkedHashMap<>();
                    }
                    C2556109tE c2556109tE2 = paidLiveTypeModifyData.b;
                    if (c2556109tE2 != null) {
                        numValueOf2 = Integer.valueOf(c2556109tE2.c);
                    }
                    linkedHashMap.put(String.valueOf(numValueOf2), paidLiveTypeModifyData.b);
                    Room room5 = paidLivePresenter.b;
                    if (room5 != null && (paidLiveData = room5.paidLiveData) != null) {
                        paidLiveData.setPrivilegeInfo(linkedHashMap);
                    }
                }
            }
            if (paidLivePresenter.a == null && (room = paidLivePresenter.b) != null && room.isPaidSubscribeRoom()) {
                if (paidLivePresenter.r || (num = paidLivePresenter.i) == null || num.intValue() != 2) {
                    paidLivePresenter.LJIIZILJ(paidLivePresenter.b, paidLivePresenter.c, paidLivePresenter.h, paidLivePresenter.e, paidLivePresenter.f, paidLivePresenter.i, paidLivePresenter.k);
                }
            }
        }
    };
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 361));
    public final C07UH y = new IPaidLiveRefreshStreamListener() { // from class: X.07UH
        @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveRefreshStreamListener
        public final void LIZ(int i, String str) {
            String string;
            String strName;
            long id;
            String strName2;
            InterfaceC1910407Tn interfaceC1910407Tn;
            PaidSceneEnum sceneEnum;
            PaidSceneViewEntry paidSceneViewEntry;
            IPaidScope iPaidScope;
            InterfaceC1162204Zt<C07UR> interfaceC1162204ZtIl1;
            C07UR value;
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
            if (i == 1 && (iPaidScope = this.LIZ.a) != null) {
                C07PA c07paLIZIZ = C07NN.LIZIZ(iPaidScope);
                PaidSceneEnum paidSceneEnum = PaidSceneEnum.PAID_ROOM;
                C07U5 c07u5Rg = c07paLIZIZ.rg(paidSceneEnum);
                if (c07u5Rg != null && (interfaceC1162204ZtFl1 = c07u5Rg.fl1()) != null) {
                    interfaceC1162204ZtFl1.setValue(Boolean.TRUE);
                }
                C07U5 c07u5Rg2 = C07NN.LIZIZ(iPaidScope).rg(paidSceneEnum);
                if (c07u5Rg2 != null && (interfaceC1162204ZtIl1 = c07u5Rg2.il1()) != null && (value = interfaceC1162204ZtIl1.getValue()) != null) {
                    C07UR.LIZJ(value, new C1914007Ux());
                }
            }
            C929640aBr c929640aBr = C929640aBr.LIZIZ;
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, "preview");
            Room room = this.LIZ.b;
            if (room == null || (string = Long.valueOf(room.getId()).toString()) == null) {
                string = "";
            }
            pairArr[1] = TuplesKt.to("room_id", string);
            if (str == null) {
                str = "";
            }
            pairArr[2] = TuplesKt.to("error_msg", str);
            pairArr[3] = TuplesKt.to("request_scene", String.valueOf(i));
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            IPaidScope iPaidScope2 = this.LIZ.a;
            if (iPaidScope2 != null && (paidSceneViewEntry = iPaidScope2.getPaidSceneViewEntry()) != null) {
                strName = paidSceneViewEntry.name();
            } else {
                strName = null;
            }
            Room room2 = this.LIZ.b;
            if (room2 != null) {
                id = room2.getId();
            } else {
                id = 0;
            }
            Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(C07NN.LIZ(id, null).Bg());
            if (entryLIZIZ != null && (interfaceC1910407Tn = (InterfaceC1910407Tn) entryLIZIZ.getValue()) != null && (sceneEnum = interfaceC1910407Tn.getSceneEnum()) != null) {
                strName2 = sceneEnum.name();
            } else {
                strName2 = null;
            }
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_STREAM_FAIL, null, mapMutableMapOf, strName, strName2, 2, null);
        }

        @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveRefreshStreamListener
        public final void requestStream4BuyTicket(IRoom iRoom, List<? extends VSCameraInfo> list) {
            Room room;
            Long keepAliveTime;
            String string;
            long jLongValue;
            String strName;
            InterfaceC1910407Tn interfaceC1910407Tn;
            PaidSceneEnum sceneEnum;
            PaidSceneViewEntry paidSceneViewEntry;
            PaidLiveData paidLiveData;
            Long keepAliveTime2;
            String compoundStreamData;
            PaidLiveData paidLiveData2;
            InterfaceC1162204Zt<C07UR> interfaceC1162204ZtIl1;
            C07UR value;
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
            if (!(iRoom instanceof Room)) {
                return;
            }
            IPaidScope iPaidScope = this.LIZ.a;
            if (iPaidScope != null) {
                C07PA c07paLIZIZ = C07NN.LIZIZ(iPaidScope);
                PaidSceneEnum paidSceneEnum = PaidSceneEnum.PAID_ROOM;
                C07U5 c07u5Rg = c07paLIZIZ.rg(paidSceneEnum);
                if (c07u5Rg != null && (interfaceC1162204ZtFl1 = c07u5Rg.fl1()) != null) {
                    interfaceC1162204ZtFl1.setValue(Boolean.FALSE);
                }
                C07U5 c07u5Rg2 = C07NN.LIZIZ(iPaidScope).rg(paidSceneEnum);
                if (c07u5Rg2 != null && (interfaceC1162204ZtIl1 = c07u5Rg2.il1()) != null && (value = interfaceC1162204ZtIl1.getValue()) != null) {
                    C07UR.LIZJ(value, new C1913707Uu());
                }
            }
            Room room2 = (Room) iRoom;
            if (room2.getStreamUrl() != null) {
                long id = 0;
                if (room2.getId() != 0 && (room = this.LIZ.b) != null && room2.getId() == room.getId()) {
                    this.LIZ.LJIJI(room2);
                    String str = this.LIZ.B;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("requestStream4BuyTicket, keepalivetime ");
                    Room room3 = this.LIZ.b;
                    String strName2 = null;
                    if (room3 != null && (paidLiveData2 = room3.paidLiveData) != null) {
                        keepAliveTime = paidLiveData2.getKeepAliveTime();
                    } else {
                        keepAliveTime = null;
                    }
                    sb.append(keepAliveTime);
                    ALogger.i(str, StringBuilderCache.release(sb));
                    PaidLivePresenter paidLivePresenter = this.LIZ;
                    PaidLiveCallback paidLiveCallback = paidLivePresenter.f;
                    if (paidLiveCallback != null) {
                        paidLiveCallback.refreshStreamUrl(paidLivePresenter.b);
                    }
                    C929640aBr c929640aBr = C929640aBr.LIZIZ;
                    Pair[] pairArr = new Pair[5];
                    pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, "preview");
                    Room room4 = this.LIZ.b;
                    String str2 = "";
                    if (room4 == null || (string = Long.valueOf(room4.getId()).toString()) == null) {
                        string = "";
                    }
                    pairArr[1] = TuplesKt.to("room_id", string);
                    pairArr[2] = TuplesKt.to("request_scene", ProfileManager.VERSION);
                    Room room5 = this.LIZ.b;
                    if (room5 != null && (compoundStreamData = room5.getCompoundStreamData()) != null) {
                        str2 = compoundStreamData;
                    }
                    pairArr[3] = TuplesKt.to("stream_data", str2);
                    Room room6 = this.LIZ.b;
                    if (room6 != null && (paidLiveData = room6.paidLiveData) != null && (keepAliveTime2 = paidLiveData.getKeepAliveTime()) != null) {
                        jLongValue = keepAliveTime2.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    pairArr[4] = TuplesKt.to("keepalivetime", String.valueOf(jLongValue));
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    IPaidScope iPaidScope2 = this.LIZ.a;
                    if (iPaidScope2 != null && (paidSceneViewEntry = iPaidScope2.getPaidSceneViewEntry()) != null) {
                        strName = paidSceneViewEntry.name();
                    } else {
                        strName = null;
                    }
                    Room room7 = this.LIZ.b;
                    if (room7 != null) {
                        id = room7.getId();
                    }
                    Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(C07NN.LIZ(id, null).Bg());
                    if (entryLIZIZ != null && (interfaceC1910407Tn = (InterfaceC1910407Tn) entryLIZIZ.getValue()) != null && (sceneEnum = interfaceC1910407Tn.getSceneEnum()) != null) {
                        strName2 = sceneEnum.name();
                    }
                    IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_STREAM_SUCCESS, null, mapMutableMapOf, strName, strName2, 2, null);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:93:0x01e7  */
        @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveRefreshStreamListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void requestStream4TempWatch(com.bytedance.android.livesdkapi.depend.model.live.IRoom r22, java.util.List<? extends com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo> r23) {
            /*
                Method dump skipped, instructions count: 550
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C07UH.requestStream4TempWatch(com.bytedance.android.livesdkapi.depend.model.live.IRoom, java.util.List):void");
        }
    };
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 360));

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return LJIILLIIL();
    }

    public final C07UU LJIILL() {
        return (C07UU) this.u.getValue();
    }

    public final C1911907Uc LJIILLIIL() {
        return (C1911907Uc) this.z.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    public final void logTempMaskShow() {
        IPaidScope iPaidScope = this.a;
        if (iPaidScope != null) {
            C07NN.LIZIZ(iPaidScope).logTempMaskShow();
        }
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    public final boolean checkTempWatchEndMaskShow() {
        InterfaceC1162204Zt<PaidSceneState> interfaceC1162204ZtNg;
        PaidSceneState value;
        IPaidScope iPaidScope = this.a;
        if (iPaidScope == null || (interfaceC1162204ZtNg = C07NN.LIZIZ(iPaidScope).ng(PaidSceneEnum.ALL)) == null || (value = interfaceC1162204ZtNg.getValue()) == null) {
            return false;
        }
        return value.isTempWatchEnd();
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    public final int getPaidLiveType() {
        PaidLiveData paidLiveData;
        Room room = this.b;
        if (room != null && room.isPaidSubscribeRoom()) {
            return 101;
        }
        Room room2 = this.b;
        if (room2 == null || (paidLiveData = room2.paidLiveData) == null) {
            return 0;
        }
        return paidLiveData.getPaidType();
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    public final int LJI() {
        if (!LJIIIZ()) {
            return checkTempWatchEndMaskShow() ? 1 : 0;
        }
        if (LJIIJJI() && !LJIILIIL()) {
            return 2;
        }
        if (!this.A && !LJIILIIL()) {
            return 4;
        }
        return 3;
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    public final boolean LJIIIZ() {
        PaidLiveData paidLiveData;
        PaidSceneState value;
        IPaidScope iPaidScope = this.a;
        boolean z = false;
        if (iPaidScope != null) {
            InterfaceC1162204Zt<PaidSceneState> interfaceC1162204ZtNg = C07NN.LIZIZ(iPaidScope).ng(PaidSceneEnum.ALL);
            if (interfaceC1162204ZtNg == null || (value = interfaceC1162204ZtNg.getValue()) == null) {
                return false;
            }
            return value.hasBuyTicket();
        }
        Room room = this.b;
        if (room != null && (paidLiveData = room.paidLiveData) != null && paidLiveData.viewRight == 0) {
            z = true;
        }
        return !z;
    }

    public final boolean LJIIJJI() {
        PaidLiveData paidLiveData;
        Integer numMo326getDelivery;
        PaidSceneState value;
        IPaidScope iPaidScope = this.a;
        boolean z = false;
        if (iPaidScope != null) {
            InterfaceC1162204Zt<PaidSceneState> interfaceC1162204ZtNg = C07NN.LIZIZ(iPaidScope).ng(PaidSceneEnum.ALL);
            if (interfaceC1162204ZtNg == null || (value = interfaceC1162204ZtNg.getValue()) == null) {
                return false;
            }
            return value.hasFullRight();
        }
        Room room = this.b;
        if (room != null && (paidLiveData = room.paidLiveData) != null && (numMo326getDelivery = paidLiveData.mo326getDelivery()) != null && numMo326getDelivery.intValue() == 0) {
            z = true;
        }
        return !z;
    }

    public final boolean LJIILIIL() {
        C07U5 c07u5Rg;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        IPaidScope iPaidScope = this.a;
        if (iPaidScope == null || (c07u5Rg = C07NN.LIZIZ(iPaidScope).rg(PaidSceneEnum.PAID_ROOM)) == null || (interfaceC1162204ZtFl1 = c07u5Rg.fl1()) == null || !interfaceC1162204ZtFl1.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    public final void LJIILJJIL() {
        Iterator it = ((ArrayList) this.o).iterator();
        while (it.hasNext()) {
            LJIILLIIL().removeObserver((LifecycleObserver) it.next());
        }
        ((ArrayList) this.o).clear();
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    public final long currentWatchDuration() {
        C07U5 c07u5Rg;
        InterfaceC1162204Zt<Triple<Long, Long, Long>> interfaceC1162204ZtHl1;
        Triple<Long, Long, Long> value;
        IPaidScope iPaidScope = this.a;
        if (iPaidScope == null || (c07u5Rg = C07NN.LIZIZ(iPaidScope).rg(PaidSceneEnum.ALL)) == null || (interfaceC1162204ZtHl1 = c07u5Rg.hl1()) == null || (value = interfaceC1162204ZtHl1.getValue()) == null) {
            return 0L;
        }
        return value.getFirst().longValue();
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    public final void LIZIZ() {
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        long id;
        if (this.j != PaidSceneViewEntry.FEED_PREVIEW) {
            Room room = this.b;
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            C07PC.LJIIIIZZ(id, hashCode(), this.j);
            IPaidScope iPaidScope = this.a;
            if (iPaidScope != null) {
                C07PC.LJIIIZ(iPaidScope, this.j);
            }
            this.a = null;
        }
        this.r = false;
        ILivePlayerClient iLivePlayerClient = this.h;
        if (iLivePlayerClient != null && (eventHub = iLivePlayerClient.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
            firstFrame.removeObserver(this.v);
        }
        this.n = false;
        String str = this.B;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopPreview: paid scope entry ");
        sb.append(this.j.name());
        ALogger.d(str, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    public final void release() {
        long id;
        if (LJIILLIIL().getCurrentState() != Lifecycle.State.INITIALIZED) {
            LJIILLIIL().setCurrentState(Lifecycle.State.DESTROYED);
        }
        LJIILJJIL();
        LIZIZ();
        Room room = this.b;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        C07PC.LJIIIIZZ(id, hashCode(), this.j);
        IPaidScope iPaidScope = this.a;
        if (iPaidScope != null) {
            C07PC.LJIIIZ(iPaidScope, this.j);
        }
        this.a = null;
        C07V1 c07v1 = this.k;
        if (c07v1 != null) {
            c07v1.LIZIZ(this.w);
        }
        this.k = null;
        LJIILL().release();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.07UN] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.07UH] */
    public PaidLivePresenter() {
        LJIILLIIL().setCurrentState(Lifecycle.State.CREATED);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidLivePresenter[");
        sb.append(hashCode());
        sb.append(']');
        this.B = StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    public final void LIZ() {
        long id;
        LJIILLIIL().setCurrentState(Lifecycle.State.DESTROYED);
        LJIILJJIL();
        LIZIZ();
        Room room = this.b;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        C07PC.LJIIIIZZ(id, hashCode(), this.j);
        IPaidScope iPaidScope = this.a;
        if (iPaidScope != null) {
            C07PC.LJIIIZ(iPaidScope, this.j);
        }
        this.a = null;
        C07V1 c07v1 = this.k;
        if (c07v1 != null) {
            c07v1.LIZIZ(this.w);
        }
        this.l = false;
        String str = this.B;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLiveFinish:hasRight ");
        sb.append(LJIIIZ());
        sb.append(", hasDelivery ");
        sb.append(LJIIJJI());
        sb.append(", needNotice ");
        sb.append(this.A);
        sb.append("tempWatchEnd ");
        sb.append(checkTempWatchEndMaskShow());
        sb.append("liveAlive ");
        sb.append(this.l);
        ALogger.d(str, StringBuilderCache.release(sb));
        LJIILL().release();
    }

    public final void LJIIL() {
        PaidLiveData paidLiveData;
        Long lNeedRefreshStream;
        boolean z;
        Long lValueOf;
        AsyncAuthData asyncAuthData;
        String str;
        Object obj;
        Long keepAliveTime;
        Long asyncAuthAB;
        String string;
        String string2;
        Map map;
        PaidLiveData paidLiveData2;
        Long lMo328getMaxViewDuration;
        String string3;
        PaidLiveData paidLiveData3;
        ITicketData ticketSession;
        PaidLiveData paidLiveData4;
        PaidLiveData paidLiveData5;
        PaidLiveData paidLiveData6;
        PaidLiveData paidLiveData7;
        Room room = this.b;
        if (room != null && (paidLiveData = room.paidLiveData) != null && (lNeedRefreshStream = paidLiveData.needRefreshStream()) != null && lNeedRefreshStream.longValue() == 1) {
            IPaidScope iPaidScope = this.a;
            if (iPaidScope != null && C07NN.LIZIZ(iPaidScope).jg(PaidSceneEnum.PAID_ROOM) == 1) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = new StringBuilder("PaidLivePresenter, checkPaidStreamStatus: roomId=");
            Room room2 = this.b;
            Long lNeedRefreshStream2 = null;
            if (room2 != null) {
                lValueOf = Long.valueOf(room2.getId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append(", hasTicket=");
            sb.append(LJIIIZ());
            sb.append(", isTempStream=");
            sb.append(z);
            sb.append(", asyncAuthData=");
            Room room3 = this.b;
            if (room3 != null && (paidLiveData7 = room3.paidLiveData) != null) {
                asyncAuthData = paidLiveData7.getAsyncAuthData();
            } else {
                asyncAuthData = null;
            }
            sb.append(asyncAuthData);
            ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", sb.toString());
            if ((LJIIIZ() && z) || (!LJIIIZ() && !z)) {
                Pair[] pairArr = new Pair[8];
                if (z) {
                    str = "try";
                } else {
                    str = "regular";
                }
                pairArr[0] = TuplesKt.to("stream_type", str);
                String str2 = "0";
                if (!LJIIIZ()) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                pairArr[1] = TuplesKt.to("has_right", obj);
                Room room4 = this.b;
                if (room4 != null && (paidLiveData6 = room4.paidLiveData) != null) {
                    keepAliveTime = paidLiveData6.getKeepAliveTime();
                } else {
                    keepAliveTime = null;
                }
                pairArr[2] = TuplesKt.to("keep_alive_time", String.valueOf(keepAliveTime));
                Room room5 = this.b;
                if (room5 != null && (paidLiveData5 = room5.paidLiveData) != null) {
                    asyncAuthAB = paidLiveData5.getAsyncAuthAB();
                } else {
                    asyncAuthAB = null;
                }
                pairArr[3] = TuplesKt.to("async_ab_type", String.valueOf(asyncAuthAB));
                Room room6 = this.b;
                if (room6 != null && (paidLiveData4 = room6.paidLiveData) != null) {
                    lNeedRefreshStream2 = paidLiveData4.needRefreshStream();
                }
                pairArr[4] = TuplesKt.to("need_refresh_stream", String.valueOf(lNeedRefreshStream2));
                Room room7 = this.b;
                if (room7 == null || (string = Long.valueOf(room7.getId()).toString()) == null) {
                    string = "";
                }
                pairArr[5] = TuplesKt.to("room_id", string);
                Room room8 = this.b;
                if (room8 == null || (paidLiveData3 = room8.paidLiveData) == null || (ticketSession = paidLiveData3.getTicketSession()) == null || (string2 = Long.valueOf(ticketSession.getTicketId()).toString()) == null) {
                    string2 = "0";
                }
                pairArr[6] = TuplesKt.to("ticket_id", string2);
                Room room9 = this.b;
                if (room9 != null && (paidLiveData2 = room9.paidLiveData) != null && (lMo328getMaxViewDuration = paidLiveData2.mo328getMaxViewDuration()) != null && (string3 = lMo328getMaxViewDuration.toString()) != null) {
                    str2 = string3;
                }
                pairArr[7] = TuplesKt.to("try_duration", str2);
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                HashMap<String, String> map2 = this.e;
                if (map2 != null) {
                    mapHashMapOf.putAll(map2);
                }
                Room room10 = this.b;
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                HashMap map3 = new HashMap();
                if (room10 != null && room10.isMergeVSRoom()) {
                    LiveVSLog.p.getClass();
                    map3.putAll(C930870aDq.LIZIZ(room10).LIZ());
                }
                if (mapHashMapOf != null && (map = MapsKt__MapsKt.toMap(mapHashMapOf)) != null) {
                    map3.putAll(map);
                }
                map3.put("is_preview", ProfileManager.VERSION);
                iLiveLoggerLIZLLL.sendLog("livesdk_paidlive_stream_type_error", map3, new Object[0]);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    public final void LJ(boolean z) {
        this.p = z;
        IPaidScope iPaidScope = this.a;
        if (iPaidScope != null) {
            C07NN.LIZIZ(iPaidScope).og(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    public final long logTempWatchEndDuration(boolean z) {
        IPaidScope iPaidScope = this.a;
        if (iPaidScope == null) {
            return 0L;
        }
        return C07NN.LIZIZ(iPaidScope).Fg(0L, z);
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    public final void setPreviewPlayerGetter(PreviewPlayClientGetter getter) {
        Intrinsics.checkNotNullParameter(getter, "getter");
        this.g = getter;
        IPaidScope iPaidScope = this.a;
        if (iPaidScope != null) {
            ScopeManager.LIZ.getClass();
            C07U7 c07u7 = (C07U7) ScopeManager.LJFF(iPaidScope, C07U7.class);
            if (c07u7 != null) {
                c07u7.c = this.g;
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    public final void LJIIIIZZ(C926220a6L holder) {
        InterfaceC1910407Tn interfaceC1910407TnPg;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.d = holder;
        IPaidScope iPaidScope = this.a;
        InterfaceC1893907Ne interfaceC1893907Ne = (InterfaceC1893907Ne) this.x.getValue();
        if (iPaidScope != null && interfaceC1893907Ne != null && (interfaceC1910407TnPg = C07NN.LIZIZ(iPaidScope).Pg(PaidSceneEnum.PAID_ROOM)) != null) {
            interfaceC1910407TnPg.u20(C07V6.class, interfaceC1893907Ne);
        }
    }

    public final void LJIJI(Room room) {
        Room room2;
        PaidLiveData paidLiveData;
        AsyncAuthData asyncAuthData;
        Long lValueOf;
        Room room3;
        StreamUrl streamUrl = room.getStreamUrl();
        if (streamUrl != null && (room3 = this.b) != null) {
            room3.setStreamUrl(streamUrl);
        }
        PaidLiveData paidLiveData2 = room.paidLiveData;
        if (paidLiveData2 != null && (room2 = this.b) != null && (paidLiveData = room2.paidLiveData) != null && (asyncAuthData = paidLiveData.getAsyncAuthData()) != null) {
            AsyncAuthData asyncAuthData2 = paidLiveData2.getAsyncAuthData();
            if (asyncAuthData2 != null) {
                lValueOf = Long.valueOf(asyncAuthData2.keepAliveTime);
            } else {
                lValueOf = null;
            }
            Intrinsics.checkNotNull(lValueOf);
            asyncAuthData.keepAliveTime = lValueOf.longValue();
        }
    }

    public final void LJIJ(PaidSceneState paidSceneState) {
        boolean z;
        Long lValueOf;
        Long lNeedRefreshStream;
        Long lValueOf2;
        long id;
        PaidLiveData paidLiveData;
        if (paidSceneState != null) {
            if (paidSceneState.hasBuyTicket()) {
                z = true;
            } else {
                z = false;
            }
            if (z && !this.s) {
                Room room = this.b;
                if (room != null && (paidLiveData = room.paidLiveData) != null) {
                    lNeedRefreshStream = paidLiveData.needRefreshStream();
                } else {
                    lNeedRefreshStream = null;
                }
                String str = this.B;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryRefreshStream: hasFullRight ");
                sb.append(LJIIIZ());
                sb.append(", needRefreshStream ");
                sb.append(lNeedRefreshStream);
                ALogger.i(str, StringBuilderCache.release(sb));
                if ((lNeedRefreshStream != null && lNeedRefreshStream.longValue() == 1) || C1912807Ul.LIZ.getValue().booleanValue()) {
                    C07UU c07uuLJIILL = LJIILL();
                    Room room2 = this.b;
                    if (room2 != null) {
                        id = room2.getId();
                    } else {
                        id = 0;
                    }
                    c07uuLJIILL.LJII(1, 0L, id, null);
                }
                String str2 = this.B;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onPaidStateChange, stop refresh stream timer because has buy ticket, ");
                Room room3 = this.b;
                if (room3 != null) {
                    lValueOf2 = Long.valueOf(room3.getId());
                } else {
                    lValueOf2 = null;
                }
                sb2.append(lValueOf2);
                ALogger.i(str2, StringBuilderCache.release(sb2));
                LJIILL().LJIIIZ(null);
                this.s = true;
            }
            if (paidSceneState != null) {
                if (paidSceneState.isTempWatchEnd()) {
                    if (!this.f6888t) {
                        String str3 = this.B;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onPaidStateChange, stop refresh stream timer because temp watch end, ");
                        Room room4 = this.b;
                        if (room4 != null) {
                            lValueOf = Long.valueOf(room4.getId());
                        } else {
                            lValueOf = null;
                        }
                        sb3.append(lValueOf);
                        ALogger.i(str3, StringBuilderCache.release(sb3));
                        LJIILL().LJIIIZ(null);
                        this.f6888t = true;
                        return;
                    }
                    if (paidSceneState == null) {
                        return;
                    }
                }
                if (!paidSceneState.isTempWatching()) {
                    return;
                }
                this.f6888t = false;
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    public final void LJII(Map params) {
        String strName;
        long id;
        String strName2;
        String ticketPanelJumpUrlV2;
        Context context;
        Long lValueOf;
        String ticketCategoryLogStr;
        Long lMo328getMaxViewDuration;
        Long lValueOf2;
        Long lValueOf3;
        String title;
        Map<String, String> map;
        Map map2;
        ITicketData ticketSession;
        ITicketData ticketSession2;
        ITicketData ticketSession3;
        ITicketData ticketSession4;
        PaidLiveData paidLiveData;
        ITicketData ticketSession5;
        InterfaceC1910407Tn interfaceC1910407Tn;
        PaidSceneEnum sceneEnum;
        PaidSceneViewEntry paidSceneViewEntry;
        Intrinsics.checkNotNullParameter(params, "params");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.C;
        String str = this.B;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check click buy ticket button time ");
        sb.append(jCurrentTimeMillis);
        sb.append(", ");
        sb.append(this.C);
        sb.append(", ");
        sb.append(jCurrentTimeMillis - this.C);
        ALogger.i(str, StringBuilderCache.release(sb));
        if (j < C07NZ.LIZ.getValue().longValue()) {
            return;
        }
        this.C = jCurrentTimeMillis;
        C929640aBr c929640aBr = C929640aBr.LIZIZ;
        IPaidScope iPaidScope = this.a;
        if (iPaidScope != null && (paidSceneViewEntry = iPaidScope.getPaidSceneViewEntry()) != null) {
            strName = paidSceneViewEntry.name();
        } else {
            strName = null;
        }
        Room room = this.b;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(C07NN.LIZ(id, null).Bg());
        if (entryLIZIZ != null && (interfaceC1910407Tn = (InterfaceC1910407Tn) entryLIZIZ.getValue()) != null && (sceneEnum = interfaceC1910407Tn.getSceneEnum()) != null) {
            strName2 = sceneEnum.name();
        } else {
            strName2 = null;
        }
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_TICKET_BUTTON_CLICK, null, null, strName, strName2, 6, null);
        Room room2 = this.b;
        if (room2 != null && (paidLiveData = room2.paidLiveData) != null && (ticketSession5 = paidLiveData.getTicketSession()) != null) {
            ticketPanelJumpUrlV2 = ticketSession5.getTicketPanelJumpUrlV2();
        } else {
            ticketPanelJumpUrlV2 = null;
        }
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        LJIIJ(context, ticketPanelJumpUrlV2, Boolean.FALSE, params, true);
        HashMap<String, String> map3 = this.e;
        if (map3 != null) {
            map3.putAll(params);
        }
        HashMap<String, String> map4 = this.e;
        if (map4 != null) {
            map4.put("click_interval", String.valueOf(j));
        }
        Room room3 = this.b;
        HashMap<String, String> map5 = this.e;
        if (room3 != null) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            HashMap map6 = new HashMap();
            map6.put("is_paidlive", ProfileManager.VERSION);
            map6.put("action_type", "click");
            map6.put("from_content_type", "live");
            map6.put("from_content_id", String.valueOf(room3.getId()));
            map6.put("from_author_id", room3.getOwnerUserIdString());
            PaidLiveData paidLiveData2 = room3.paidLiveData;
            if (paidLiveData2 != null && (ticketSession4 = paidLiveData2.getTicketSession()) != null) {
                lValueOf = Long.valueOf(ticketSession4.getTicketId());
            } else {
                lValueOf = null;
            }
            map6.put("ticket_id", String.valueOf(lValueOf));
            TicketData ticketInfo = room3.getTicketInfo();
            if (ticketInfo == null || (ticketCategoryLogStr = ticketInfo.getTicketCategoryLogStr()) == null) {
                ticketCategoryLogStr = "";
            }
            map6.put("ticket_type", ticketCategoryLogStr);
            PaidLiveData paidLiveData3 = room3.paidLiveData;
            if (paidLiveData3 != null) {
                lMo328getMaxViewDuration = paidLiveData3.mo328getMaxViewDuration();
            } else {
                lMo328getMaxViewDuration = null;
            }
            map6.put("try_duration", String.valueOf(lMo328getMaxViewDuration));
            map6.put("paidcontent_type", "liveshow_ticket");
            PaidLiveData paidLiveData4 = room3.paidLiveData;
            if (paidLiveData4 != null && (ticketSession3 = paidLiveData4.getTicketSession()) != null) {
                lValueOf2 = Long.valueOf(ticketSession3.getTicketId());
            } else {
                lValueOf2 = null;
            }
            map6.put("paidcontent_id", String.valueOf(lValueOf2));
            Intrinsics.checkNotNull(room3);
            String ownerUserIdString = room3.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            map6.put("paidcontent_author_id", ownerUserIdString);
            PaidLiveData paidLiveData5 = room3.paidLiveData;
            if (paidLiveData5 != null && (ticketSession2 = paidLiveData5.getTicketSession()) != null) {
                lValueOf3 = Long.valueOf(ticketSession2.getTicketId());
            } else {
                lValueOf3 = null;
            }
            map6.put("spu_id", String.valueOf(lValueOf3));
            PaidLiveData paidLiveData6 = room3.paidLiveData;
            if (paidLiveData6 != null && (ticketSession = paidLiveData6.getTicketSession()) != null) {
                title = ticketSession.getTitle();
            } else {
                title = null;
            }
            map6.put("spu_name", String.valueOf(title));
            map6.put("anchor_id", room3.getOwnerUserIdString());
            map6.put("room_id", String.valueOf(room3.getId()));
            map6.put("buyticket_module_form", "paidlive_window_tryend_card");
            if (room3.isMergeVSRoom()) {
                LiveVSLog.p.getClass();
                map6.putAll(C930870aDq.LIZIZ(room3).LIZ());
            }
            if (map5 != null && (map2 = MapsKt__MapsKt.toMap(map5)) != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    if (((CharSequence) entry.getValue()).length() > 0) {
                        map6.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            C07U5 c07u5Rg = C07NN.LIZ(room3.getId(), null).rg(PaidSceneEnum.PAID_ROOM);
            if (c07u5Rg != null && (map = c07u5Rg.f1259t) != null) {
                map6.putAll(map);
            }
            iLiveLoggerLIZLLL.sendLog("livesdk_paidlive_buyticket_module_click", map6, new Object[0]);
        }
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    public final void LIZLLL(PaidSceneViewEntry scene, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.q.put(scene, Boolean.valueOf(z));
        IPaidScope iPaidScope = this.a;
        if (iPaidScope != null) {
            C07NN.LIZIZ(iPaidScope).LIZLLL(scene, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00ed  */
    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r14, java.lang.Boolean r15) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.paidlive.PaidLivePresenter.LJFF(com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, java.lang.Boolean):void");
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    public final void LJIIJ(Context context, String str, Boolean bool, Map<String, String> map, boolean z) {
        boolean zBooleanValue;
        Map<String, String> linkedHashMap;
        String str2;
        String string;
        String ownerUserIdString;
        String str3;
        String queryParameter;
        String string2;
        String strName;
        long id;
        InterfaceC1910407Tn interfaceC1910407Tn;
        PaidSceneEnum sceneEnum;
        PaidSceneViewEntry paidSceneViewEntry;
        Uri.Builder builderBuildUpon;
        Uri.Builder builderAppendQueryParameter;
        Uri.Builder builderBuildUpon2;
        Uri.Builder builderAppendQueryParameter2;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Room room = this.b;
        boolean z2 = true;
        if (room != null && room.isMergeVSRoom()) {
            C930870aDq c930870aDq = LiveVSLog.p;
            Room room2 = this.b;
            Intrinsics.checkNotNull(room2);
            c930870aDq.getClass();
            linkedHashMap = C930870aDq.LIZIZ(room2).LIZ();
        } else {
            linkedHashMap = new LinkedHashMap<>();
        }
        Pair[] pairArr = new Pair[8];
        HashMap<String, String> map2 = this.e;
        String str4 = "";
        if (map2 == null || (str2 = map2.get("enter_from_merge")) == null) {
            str2 = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", str2);
        Room room3 = this.b;
        if (room3 == null || (string = Long.valueOf(room3.getId()).toString()) == null) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("from_content_id", string);
        Room room4 = this.b;
        if (room4 == null || (ownerUserIdString = room4.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        pairArr[2] = TuplesKt.to("from_author_id", ownerUserIdString);
        pairArr[3] = TuplesKt.to("is_creator_anchor", ProfileManager.VERSION);
        pairArr[4] = TuplesKt.to("action_type", "click");
        if (zBooleanValue) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        pairArr[5] = TuplesKt.to("auto_grab", str3);
        Integer num = this.i;
        if (num != null) {
            if (num.intValue() == 4) {
                str4 = "chat";
            } else if (num.intValue() == 3 || num.intValue() == 0 || num.intValue() == 1 || num.intValue() == 2 || num.intValue() == 5 || num.intValue() == 7) {
                str4 = "live";
            }
        }
        pairArr[6] = TuplesKt.to("from_content_type", str4);
        pairArr[7] = TuplesKt.to("click_buyticket_time", String.valueOf(System.currentTimeMillis()));
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(linkedHashMap);
        HashMap<String, String> map3 = this.e;
        if (map3 != null) {
            for (Map.Entry<String, String> entry : map3.entrySet()) {
                if (entry.getValue().length() > 0) {
                    mapMutableMapOf.put(entry.getKey(), entry.getValue());
                }
            }
        }
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        IPaidScope iPaidScope = this.a;
        String strName2 = null;
        if (iPaidScope != null) {
            mapMutableMapOf.remove("auto_grab");
            C07NN.LIZIZ(iPaidScope).yg(PaidSceneEnum.PAID_ROOM, mapMutableMapOf, false, null);
            return;
        }
        if (context == null || str == null) {
            return;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "webcast_redirect", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "annie_redirect", false, 2, (Object) null)) {
            z2 = false;
        }
        if (z && !z2) {
            Uri uri = Uri.parse(str);
            if (uri == null || (queryParameter = uri.getQueryParameter("url")) == null) {
                return;
            }
        } else {
            queryParameter = str;
        }
        Uri uriBuild = Uri.parse(queryParameter);
        for (String str5 : mapMutableMapOf.keySet()) {
            if (uriBuild != null && (builderBuildUpon2 = uriBuild.buildUpon()) != null && (builderAppendQueryParameter2 = builderBuildUpon2.appendQueryParameter(str5, mapMutableMapOf.get(str5))) != null) {
                uriBuild = builderAppendQueryParameter2.build();
            } else {
                uriBuild = null;
            }
        }
        if (z) {
            Uri uri2 = Uri.parse(str);
            uriBuild = new Uri.Builder().scheme(uri2.getScheme()).authority(uri2.getAuthority()).path(uri2.getPath()).appendQueryParameter("url", uriBuild.toString()).build();
            for (String str6 : uri2.getQueryParameterNames()) {
                if (!str6.equals("url")) {
                    if (uriBuild != null && (builderBuildUpon = uriBuild.buildUpon()) != null && (builderAppendQueryParameter = builderBuildUpon.appendQueryParameter(str6, uri2.getQueryParameter(str6))) != null) {
                        uriBuild = builderAppendQueryParameter.build();
                    } else {
                        uriBuild = null;
                    }
                }
            }
        } else if (!z2) {
            uriBuild = new Uri.Builder().scheme("sslocal").authority("webcast_webview").appendQueryParameter("panel_type", "half").appendQueryParameter("type", "popup").appendQueryParameter("web_bg_color", "%23FAFAFB").appendQueryParameter("gravity", "bottom").appendQueryParameter("height_percent", "100").appendQueryParameter("close_icon_position", GeckoXAdapter.INVALID_BUCKET_ID).appendQueryParameter("up_full_screen", ProfileManager.VERSION).appendQueryParameter("up_offset_height", "237").appendQueryParameter("url", uriBuild.toString()).build();
        }
        if (uriBuild != null) {
            string2 = uriBuild.toString();
        } else {
            string2 = null;
        }
        String str7 = this.B;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openTicketPanel, jump url is ");
        sb.append(string2);
        ALogger.d(str7, StringBuilderCache.release(sb));
        if (string2 != null) {
            C929640aBr c929640aBr = C929640aBr.LIZIZ;
            IPaidScope iPaidScope2 = this.a;
            if (iPaidScope2 != null && (paidSceneViewEntry = iPaidScope2.getPaidSceneViewEntry()) != null) {
                strName = paidSceneViewEntry.name();
            } else {
                strName = null;
            }
            Room room5 = this.b;
            if (room5 != null) {
                id = room5.getId();
            } else {
                id = 0;
            }
            Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(C07NN.LIZ(id, null).Bg());
            if (entryLIZIZ != null && (interfaceC1910407Tn = (InterfaceC1910407Tn) entryLIZIZ.getValue()) != null && (sceneEnum = interfaceC1910407Tn.getSceneEnum()) != null) {
                strName2 = sceneEnum.name();
            }
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_DO_OPEN_TICKET_PANEL, null, null, strName, strName2, 6, null);
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null) {
                liveService.handleSchemaWithCallback(context, Uri.parse(string2), new ADListenerS292S0000000_3(zBooleanValue, 1));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x0347  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(com.bytedance.android.livesdkapi.depend.model.live.Room r15, android.view.ViewGroup r16, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r17, java.util.HashMap<java.lang.String, java.lang.String> r18, com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback r19, java.lang.Integer r20, final X.C07V1 r21) {
        /*
            Method dump skipped, instructions count: 1112
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.paidlive.PaidLivePresenter.LJIIZILJ(com.bytedance.android.livesdkapi.depend.model.live.Room, android.view.ViewGroup, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, java.util.HashMap, com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback, java.lang.Integer, X.07V1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02a3  */
    @Override // com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindData(com.bytedance.android.livesdkapi.depend.model.live.IRoom r22, android.view.ViewGroup r23, boolean r24, java.util.HashMap<java.lang.String, java.lang.String> r25, com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback r26, java.lang.Integer r27, android.os.Bundle r28, X.C07V1 r29, java.lang.Boolean r30) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.paidlive.PaidLivePresenter.bindData(com.bytedance.android.livesdkapi.depend.model.live.IRoom, android.view.ViewGroup, boolean, java.util.HashMap, com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback, java.lang.Integer, android.os.Bundle, X.07V1, java.lang.Boolean):void");
    }
}
