package com.bytedance.kmp.live.room.media;

import X.AbstractC970910bGQ;
import X.C0GAZ;
import X.C0P9Y;
import X.C1695306dg;
import X.C1781106rW;
import X.C384760Ew3;
import X.C385960Exz;
import X.C386750EzG;
import X.C388510F5a;
import X.C388910F6o;
import X.C808090VgC;
import X.C969060bDR;
import X.C970880bGN;
import X.C970900bGP;
import X.C970950bGU;
import X.C971040bGd;
import X.C971050bGe;
import X.C971060bGf;
import X.C971070bGg;
import X.InterfaceC1780606rR;
import X.InterfaceC390510FCs;
import X.InterfaceC969610bEK;
import X.InterfaceC970860bGL;
import X.InterfaceC970870bGM;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.bytedance.kmp.live.base.RoomBaseContext;
import com.bytedance.kmp.live.klivedataflow.KLiveDataFlow;
import com.bytedance.kmp.live.klivedataflow.KLiveDataLifeCycleValue;
import com.bytedance.kmp.live.profile.UserProfileEvent;
import com.bytedance.kmp.live.room.message.KmpMessageListenerDelegate;
import com.bytedance.kmp.live.room.message.data.RoomStatsMessage;
import com.bytedance.kmp.live.room.message.data.RoomVerifyMessage;
import com.bytedance.kmp.live.service.ILiveFollowServiceApi;
import com.bytedance.kmp.live.service.ILiveLogServiceApi;
import com.bytedance.kmp.live.service.LiveKmpFollowService;
import com.bytedance.kmp.live.service.model.KmpFollowPair;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes17.dex */
public final class MediaTopAreaViewModel extends C388510F5a implements C0GAZ {
    public final long b;
    public final String c;
    public final InterfaceC970860bGL d;
    public final CompositeDisposable e;
    public final C969060bDR f;
    public final ParcelableSnapshotMutableState g;
    public final ParcelableSnapshotMutableState h;
    public final ParcelableSnapshotMutableState i;
    public boolean j;
    public final ParcelableSnapshotMutableState k;
    public final ParcelableSnapshotMutableState l;

    /* renamed from: m, reason: collision with root package name */
    public final ParcelableSnapshotMutableState f7890m;
    public final ParcelableSnapshotMutableState n;
    public final ParcelableSnapshotMutableState o;
    public final ParcelableSnapshotMutableState p;
    public final ParcelableSnapshotMutableState q;
    public final ParcelableSnapshotMutableState r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f7891t;

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean al1() {
        return ((Boolean) this.n.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean bl1() {
        return ((Boolean) this.f7890m.getValue()).booleanValue();
    }

    public final void el1() {
        this.n.setValue(Boolean.valueOf(!al1()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isScreenPortrait() {
        return ((Boolean) this.r.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0FBY] */
    public final void Zk1() {
        Map<String, String> linkedHashMap;
        KLiveDataFlow<KmpFollowPair> kLiveDataFlow = LiveKmpFollowService.LIZ;
        long j = this.b;
        String userId = this.c;
        ?? r5 = new C1781106rW() { // from class: X.0FBY
            @Override // X.C1781106rW
            public final void LIZ(String targetUid, String errorMessage) {
                Intrinsics.checkNotNullParameter(targetUid, "targetUid");
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                if (errorMessage.length() > 0) {
                    C2219741BnV.LIZJ(new C784560UjL(errorMessage, 30));
                }
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.LIZ.o;
                Boolean bool = Boolean.FALSE;
                parcelableSnapshotMutableState.setValue(bool);
                this.LIZ.f7890m.setValue(bool);
            }
        };
        Intrinsics.checkNotNullParameter(userId, "userId");
        ILiveFollowServiceApi iLiveFollowServiceApi = (ILiveFollowServiceApi) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ILiveFollowServiceApi.class));
        if (iLiveFollowServiceApi != 0) {
            iLiveFollowServiceApi.LJJIII(String.valueOf(j), userId, r5);
        }
        String userId2 = this.c;
        Intrinsics.checkNotNullParameter(userId2, "userId");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C971040bGd(0));
        arrayList.add(new C971070bGg(userId2));
        arrayList.add(new C971060bGf());
        arrayList.add(new C971050bGe() { // from class: X.0bGc
        });
        arrayList.add(new C971050bGe() { // from class: X.0bGb
        });
        ILiveLogServiceApi iLiveLogServiceApi = (ILiveLogServiceApi) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ILiveLogServiceApi.class));
        if (iLiveLogServiceApi == null || (linkedHashMap = iLiveLogServiceApi.LJJIJIIJI(arrayList)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        C384760Ew3.LIZIZ.onEvent("livesdk_follow", linkedHashMap);
    }

    @Override // X.C388510F5a, androidx.lifecycle.ViewModel
    public final void onCleared() {
        InterfaceC1780606rR interfaceC1780606rR;
        C970880bGN c970880bGN;
        List<KmpMessageListenerDelegate> listRemove;
        super.onCleared();
        this.e.clear();
        C969060bDR c969060bDR = this.f;
        c969060bDR.getClass();
        c969060bDR.LIZ.LIZLLL(KLiveDataLifeCycleValue.Destroy);
        C970950bGU c970950bGU = RoomBaseContext.g;
        String strValueOf = String.valueOf(this.b);
        c970950bGU.getClass();
        RoomBaseContext roomBaseContextLIZ = C970950bGU.LIZ(strValueOf);
        if (roomBaseContextLIZ != null && (interfaceC1780606rR = (InterfaceC1780606rR) roomBaseContextLIZ.f.LIZ(roomBaseContextLIZ, RoomBaseContext.h[3])) != null && (c970880bGN = (C970880bGN) interfaceC1780606rR.getValue()) != null && (listRemove = c970880bGN.LIZJ.remove(this)) != null) {
            for (KmpMessageListenerDelegate kmpMessageListenerDelegate : listRemove) {
                kmpMessageListenerDelegate.getClass();
                kmpMessageListenerDelegate.LIZLLL.remove(this);
                if (kmpMessageListenerDelegate.LIZLLL.isEmpty()) {
                    c970880bGN.LIZIZ.remove(kmpMessageListenerDelegate.LIZ);
                    InterfaceC970870bGM interfaceC970870bGM = c970880bGN.LIZ;
                    if (interfaceC970870bGM != null) {
                        interfaceC970870bGM.LIZ(kmpMessageListenerDelegate.LIZ, kmpMessageListenerDelegate.LJ);
                    }
                }
            }
        }
    }

    public final void cl1() {
        UserProfileEvent userProfileEvent = new UserProfileEvent(this.c);
        userProfileEvent.LIZ = String.valueOf(this.b);
        userProfileEvent.LIZJ = "live_open_top_left_anchor";
        C970900bGP followScene = new AbstractC970910bGQ() { // from class: X.0bGP
        };
        Intrinsics.checkNotNullParameter(followScene, "followScene");
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("report_from_pre", "16"), TuplesKt.to("report_from_label", "16131"), TuplesKt.to("report_from_action", "1613101"));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapHashMapOf.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        userProfileEvent.LIZLLL = linkedHashMap;
        String roomId = String.valueOf(this.b);
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Map<String, PublishSubject<Object>> map = C0P9Y.LIZ;
        roomId.toString();
        PublishSubject publishSubjectLIZ = C0P9Y.LIZ(roomId);
        if (publishSubjectLIZ != null) {
            publishSubjectLIZ.onNext(userProfileEvent);
        }
    }

    public final void dl1(String str, boolean z) {
        this.k.setValue(Boolean.valueOf(z));
        if (str != null) {
            this.l.setValue(str);
            InterfaceC970860bGL interfaceC970860bGL = this.d;
            if (interfaceC970860bGL != null) {
                interfaceC970860bGL.LIZ(str, !z);
            }
        }
    }

    @Override // X.C0GAZ
    public final void c71(Object message, String method) {
        String str;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(message, "message");
        if (Intrinsics.areEqual(method, "WebcastRoomVerifyMessage")) {
            RoomVerifyMessage roomVerifyMessage = (RoomVerifyMessage) message;
            int i = roomVerifyMessage.LIZIZ;
            if (i != 21) {
                if (i == 23 && (str = roomVerifyMessage.LIZJ) != null && str.length() > 0) {
                    this.i.setValue(str);
                    InterfaceC970860bGL interfaceC970860bGL = this.d;
                    if (interfaceC970860bGL != null) {
                        interfaceC970860bGL.LIZJ(str);
                        return;
                    }
                    return;
                }
                return;
            }
            String str2 = roomVerifyMessage.LIZJ;
            if (str2 == null || str2.length() <= 0) {
                return;
            }
            this.h.setValue(str2);
            InterfaceC970860bGL interfaceC970860bGL2 = this.d;
            if (interfaceC970860bGL2 == null) {
                return;
            }
            interfaceC970860bGL2.LIZIZ(str2);
            return;
        }
        if (!Intrinsics.areEqual(method, "WebcastRoomStatsMessage")) {
            return;
        }
        RoomStatsMessage roomStatsMessage = (RoomStatsMessage) message;
        long j = roomStatsMessage.LJ;
        long j2 = this.f7891t;
        if (j > j2) {
            this.f7891t = j;
            dl1(roomStatsMessage.LIZIZ, !roomStatsMessage.LJI);
        } else {
            if (j != j2) {
                return;
            }
            if (roomStatsMessage.LJFF) {
                long j3 = roomStatsMessage.LIZLLL;
                if (j3 < this.s) {
                    return;
                }
                this.s = j3;
                dl1(roomStatsMessage.LIZIZ, !roomStatsMessage.LJI);
                return;
            }
            dl1(roomStatsMessage.LIZIZ, !roomStatsMessage.LJI);
        }
    }

    public MediaTopAreaViewModel(C1695306dg params, long j, String anchorId, InterfaceC970860bGL interfaceC970860bGL) {
        int iIntValue;
        boolean zBooleanValue;
        InterfaceC969610bEK<Boolean> interfaceC969610bEKZk1;
        KLiveDataFlow<Boolean> kLiveDataFlowLIZLLL;
        Boolean boolLIZ;
        InterfaceC969610bEK<Integer> interfaceC969610bEKAl1;
        KLiveDataFlow<Integer> kLiveDataFlowLIZLLL2;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        this.b = j;
        this.c = anchorId;
        this.d = interfaceC970860bGL;
        this.e = new CompositeDisposable();
        C969060bDR c969060bDR = new C969060bDR();
        this.f = c969060bDR;
        C970950bGU c970950bGU = RoomBaseContext.g;
        String strValueOf = String.valueOf(j);
        c970950bGU.getClass();
        RoomBaseContext roomBaseContextLIZ = C970950bGU.LIZ(strValueOf);
        if (roomBaseContextLIZ != null && (interfaceC969610bEKAl1 = roomBaseContextLIZ.al1()) != null && (kLiveDataFlowLIZLLL2 = interfaceC969610bEKAl1.LIZLLL()) != null && (numLIZ = kLiveDataFlowLIZLLL2.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        C388910F6o.LJIILIIL();
        this.g = C388910F6o.LJ(numValueOf, C385960Exz.LIZ);
        String str = params.LJ;
        str = str == null ? "" : str;
        C388910F6o.LJIILIIL();
        this.h = C388910F6o.LJ(str, C385960Exz.LIZ);
        String str2 = params.LJFF;
        str2 = str2 == null ? "" : str2;
        C388910F6o.LJIILIIL();
        this.i = C388910F6o.LJ(str2, C385960Exz.LIZ);
        Boolean boolValueOf = Boolean.valueOf(params.LJII);
        C388910F6o.LJIILIIL();
        this.k = C388910F6o.LJ(boolValueOf, C385960Exz.LIZ);
        String str3 = params.LJI;
        String str4 = str3 != null ? str3 : "";
        C388910F6o.LJIILIIL();
        this.l = C388910F6o.LJ(str4, C385960Exz.LIZ);
        Boolean boolValueOf2 = Boolean.valueOf(params.LJIIJJI);
        C388910F6o.LJIILIIL();
        this.f7890m = C388910F6o.LJ(boolValueOf2, C385960Exz.LIZ);
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.n = C388910F6o.LJ(bool, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.o = C388910F6o.LJ(bool, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.p = C388910F6o.LJ(bool, C385960Exz.LIZ);
        C386750EzG c386750EzG = new C386750EzG(90);
        C388910F6o.LJIILIIL();
        this.q = C388910F6o.LJ(c386750EzG, C385960Exz.LIZ);
        RoomBaseContext roomBaseContextLIZ2 = C970950bGU.LIZ(String.valueOf(j));
        if (roomBaseContextLIZ2 != null && (interfaceC969610bEKZk1 = roomBaseContextLIZ2.Zk1()) != null && (kLiveDataFlowLIZLLL = interfaceC969610bEKZk1.LIZLLL()) != null && (boolLIZ = kLiveDataFlowLIZLLL.LIZ()) != null) {
            zBooleanValue = boolLIZ.booleanValue();
        } else {
            zBooleanValue = true;
        }
        Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue);
        C388910F6o.LJIILIIL();
        this.r = C388910F6o.LJ(boolValueOf3, C385960Exz.LIZ);
        KLiveDataFlow<KmpFollowPair> kLiveDataFlow = LiveKmpFollowService.LIZ;
        LiveKmpFollowService.LIZIZ(anchorId, c969060bDR, new ALambdaS907S0100000_23(this, 21));
        RoomBaseContext roomBaseContextLIZ3 = C970950bGU.LIZ(String.valueOf(j));
        if (roomBaseContextLIZ3 != null) {
            ((InterfaceC390510FCs) roomBaseContextLIZ3.f.LIZ(roomBaseContextLIZ3, RoomBaseContext.h[3])).LIZ(new ALambdaS907S0100000_23(this, 22));
            roomBaseContextLIZ3.Yk1().LIZ(new ALambdaS887S0100000_3(this, 1020));
            InterfaceC969610bEK<Boolean> interfaceC969610bEKZk12 = roomBaseContextLIZ3.Zk1();
            ALambdaS496S0200000_23 aLambdaS496S0200000_23 = new ALambdaS496S0200000_23(this, roomBaseContextLIZ3, 3);
            Boolean bool2 = Boolean.TRUE;
            interfaceC969610bEKZk12.LIZ(bool2, aLambdaS496S0200000_23);
            roomBaseContextLIZ3.al1().LIZ(bool2, new ALambdaS496S0200000_23(this, roomBaseContextLIZ3, 4));
        }
    }
}
