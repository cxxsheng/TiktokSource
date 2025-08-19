package com.bytedance.android.livesdk.vscore_impl;

import X.C04YG;
import X.C07NX;
import X.C1704906fE;
import X.C18470075d;
import X.InterfaceC1162204Zt;
import X.InterfaceC919910ZwA;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSStyleMonitorImpl implements InterfaceC919910ZwA {
    public final DataCenter LIZ;
    public Disposable LIZIZ;
    public final HashSet<Long> LIZJ = new HashSet<>();
    public final C07NX LIZLLL = new C07NX();
    public final AObjectS143S0100000_3 LJ = new AObjectS143S0100000_3(this, 123);

    @Override // X.InterfaceC919910ZwA
    public final void LL() {
        C07NX c07nx = this.LIZLLL;
        c07nx.LIZJ = false;
        c07nx.LIZIZ = false;
    }

    public final RoomContext LIZJ() {
        return C04YG.LIZLLL(RoomContext.R9, this.LIZ, 0L, 2);
    }

    @Override // X.InterfaceC919910ZwA
    public final void LJZL() {
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        C07NX c07nx = this.LIZLLL;
        c07nx.LIZ = false;
        c07nx.LIZIZ = false;
        c07nx.LIZJ = false;
        this.LIZJ.clear();
        DataCenter dataCenter = this.LIZ;
        if (dataCenter != null) {
            dataCenter.removeObserver(this.LJ);
        }
    }

    public final int LIZIZ() {
        Room room;
        if (C1704906fE.LJI().LIZ(this.LIZ)) {
            VSCameraInfo vSCameraInfoLJIILLIIL = C1704906fE.LJI().LJIILLIIL(this.LIZ);
            if (vSCameraInfoLJIILLIIL == null) {
                return 0;
            }
            return C18470075d.LIZ(vSCameraInfoLJIILLIIL);
        }
        DataCenter dataCenter = this.LIZ;
        if (dataCenter == null || (room = DataCenterExtensionsKt.room(dataCenter)) == null) {
            return 0;
        }
        return C18470075d.LIZIZ(room);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.VSStyleMonitorImpl.LIZ():void");
    }

    @Override // X.InterfaceC919910ZwA
    public final void onFirstFrame(boolean z) {
        this.LIZLLL.LIZIZ = z;
        LIZ();
    }

    public VSStyleMonitorImpl(DataCenter dataCenter) {
        this.LIZ = dataCenter;
    }

    @Override // X.InterfaceC919910ZwA
    public final void LJL(IRoom room) {
        InterfaceC1162204Zt<Long> cameraId;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Long> cameraId2;
        Observable<Long> observableOnValueChanged;
        Intrinsics.checkNotNullParameter(room, "room");
        boolean z = true;
        if (!RoomKt.LIZ(room)) {
            this.LIZLLL.LIZ = true;
        } else {
            C07NX c07nx = this.LIZLLL;
            RoomContext roomContextLIZJ = LIZJ();
            if (roomContextLIZJ == null || (cameraId = roomContextLIZJ.getCameraId()) == null || cameraId.getValue().longValue() <= 0) {
                z = false;
            }
            c07nx.LIZ = z;
        }
        RoomContext roomContextLIZJ2 = LIZJ();
        if (roomContextLIZJ2 != null && (cameraId2 = roomContextLIZJ2.getCameraId()) != null && (observableOnValueChanged = cameraId2.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 857), 556));
        } else {
            disposableSubscribe = null;
        }
        this.LIZIZ = disposableSubscribe;
        DataCenter dataCenter = this.LIZ;
        if (dataCenter != null) {
            dataCenter.observe("cmd_widget_loaded", this.LJ);
        }
        DataCenter dataCenter2 = this.LIZ;
        if (dataCenter2 != null) {
            dataCenter2.observe("cmd_camera_switch_widget_loaded", this.LJ);
        }
    }
}
