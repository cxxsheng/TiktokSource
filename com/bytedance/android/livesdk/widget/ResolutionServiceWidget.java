package com.bytedance.android.livesdk.widget;

import X.C04YG;
import X.C1756906nc;
import X.InterfaceC1144304Sw;
import X.InterfaceC1162204Zt;
import X.InterfaceC1876707Go;
import Y.AConsumerS90S0100000_2;
import Y.AObjectS142S0100000_2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.SwitchResolutionResult;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ResolutionServiceWidget extends LiveRecyclableWidget {
    public final RoomSession a;
    public Disposable b;
    public String c;
    public StreamUrl d;
    public Disposable e;
    public InterfaceC1144304Sw<ILivePlayerWidget> f;
    public final AObjectS142S0100000_2 g = new AObjectS142S0100000_2(this, 56);
    public final AObjectS142S0100000_2 h = new AObjectS142S0100000_2(this, 57);

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String Ig() {
        /*
            r5 = this;
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r5.d
            r4 = 0
            if (r0 == 0) goto L36
            java.util.List r0 = r0.getQualityList()
            if (r0 == 0) goto L36
            java.util.Iterator r3 = r0.iterator()
        Lf:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L45
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r0
            if (r0 == 0) goto L43
            java.lang.String r1 = r0.sdkKey
        L20:
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = com.bytedance.android.live.platformplayer.LivePlatformPlayerManager.getCurrentClient()
            if (r0 == 0) goto L41
            java.lang.String r0 = r0.getCurrentResolution()
        L2a:
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto Lf
        L30:
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r2 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r2
            if (r2 == 0) goto L36
            java.lang.String r4 = r2.name
        L36:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L47
            java.lang.String r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJFF(r4)
            return r0
        L41:
            r0 = r4
            goto L2a
        L43:
            r1 = r4
            goto L20
        L45:
            r2 = r4
            goto L30
        L47:
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r5.d
            if (r0 == 0) goto L66
            boolean r1 = r0.isMultiPullDataValid()
            r0 = 1
            if (r1 != r0) goto L66
        L52:
            java.lang.String r1 = ""
            if (r0 == 0) goto L68
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r5.d
            if (r0 == 0) goto L61
            java.lang.String r0 = r0.getMultiStreamDefaultQualityName()
            if (r0 == 0) goto L61
            r1 = r0
        L61:
            java.lang.String r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJFF(r1)
            return r0
        L66:
            r0 = 0
            goto L52
        L68:
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r5.d
            if (r0 == 0) goto L73
            java.lang.String r0 = r0.getDefaultQuality()
            if (r0 == 0) goto L73
            r1 = r0
        L73:
            java.lang.String r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJFF(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.ResolutionServiceWidget.Ig():java.lang.String");
    }

    public final void Jg() {
        IRoomEventHub eventHub;
        ILivePlayerClient currentClient;
        LifecycleOwner lifecycleOwner;
        ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient2 != null && (eventHub = currentClient2.getEventHub()) != null && (currentClient = LivePlatformPlayerManager.getCurrentClient()) != null && (lifecycleOwner = currentClient.getLifecycleOwner()) != null) {
            MutableLiveData<SwitchResolutionResult> switchResolutionResult = eventHub.getSwitchResolutionResult();
            if (switchResolutionResult != null) {
                switchResolutionResult.observe(lifecycleOwner, new AObjectS142S0100000_2(this, 58));
            }
            eventHub.getPlayResume().observe(lifecycleOwner, new AObjectS142S0100000_2(this, 59));
            MutableLiveData<String> resolutionDegrade = eventHub.getResolutionDegrade();
            if (resolutionDegrade != null) {
                resolutionDegrade.observe(lifecycleOwner, new AObjectS142S0100000_2(this, 60));
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        IRoomEventHub eventHub;
        ILivePlayerClient currentClient;
        LifecycleOwner lifecycleOwner;
        LiveZygoteEventHub liveZygoteEventHub;
        NextLiveData<Boolean> nextLiveData;
        LiveZygoteEventHub liveZygoteEventHub2;
        NextLiveData<Boolean> nextLiveData2;
        RoomSession roomSession = this.a;
        if (roomSession != null && (liveZygoteEventHub2 = roomSession.LJ) != null && (nextLiveData2 = liveZygoteEventHub2.LJJIII) != null) {
            nextLiveData2.removeObserver(this.g);
        }
        RoomSession roomSession2 = this.a;
        if (roomSession2 != null && (liveZygoteEventHub = roomSession2.LJ) != null && (nextLiveData = liveZygoteEventHub.LJJIJIL) != null) {
            nextLiveData.removeObserver(this.h);
        }
        ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient2 != null && (eventHub = currentClient2.getEventHub()) != null && (currentClient = LivePlatformPlayerManager.getCurrentClient()) != null && (lifecycleOwner = currentClient.getLifecycleOwner()) != null) {
            eventHub.getPlayerMediaError().removeObservers(lifecycleOwner);
            eventHub.getPlayResume().removeObservers(lifecycleOwner);
            MutableLiveData<SwitchResolutionResult> switchResolutionResult = eventHub.getSwitchResolutionResult();
            if (switchResolutionResult != null) {
                switchResolutionResult.removeObservers(lifecycleOwner);
            }
            eventHub.getPlayComplete().removeObservers(lifecycleOwner);
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.b;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.b = null;
    }

    public ResolutionServiceWidget(RoomSession roomSession) {
        this.a = roomSession;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        boolean z;
        StreamUrl streamUrl;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        LiveZygoteEventHub liveZygoteEventHub;
        NextLiveData<Boolean> nextLiveData;
        LiveZygoteEventHub liveZygoteEventHub2;
        NextLiveData<Boolean> nextLiveData2;
        IBaseStreamUrl iBaseStreamUrlLJJI;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        Room room = DataCenterExtensionsKt.room(dataCenter);
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
        if (interfaceC1876707GoLJIIJJI != null && interfaceC1876707GoLJIIJJI.LIZ(this.dataCenter)) {
            z = true;
        } else {
            z = false;
        }
        Disposable disposableSubscribe = null;
        if (z) {
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
            if (interfaceC1876707GoLJIIJJI2 != null) {
                iBaseStreamUrlLJJI = interfaceC1876707GoLJIIJJI2.LJJI(this.dataCenter);
            } else {
                iBaseStreamUrlLJJI = null;
            }
            if (iBaseStreamUrlLJJI instanceof StreamUrl) {
                streamUrl = (StreamUrl) iBaseStreamUrlLJJI;
            } else {
                streamUrl = null;
            }
        } else {
            streamUrl = room.getStreamUrl();
        }
        this.d = streamUrl;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null) {
            this.e = roomContextLIZLLL.getCameraId().onValueChanged().subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS475S0200000_2(this, room, 13), 76));
        }
        this.c = Ig();
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && currentClient.getLifecycleOwner() != null) {
            RoomSession roomSession = this.a;
            if (roomSession != null && (liveZygoteEventHub2 = roomSession.LJ) != null && (nextLiveData2 = liveZygoteEventHub2.LJJIII) != null) {
                nextLiveData2.observeForever(this.g, true);
            }
            RoomSession roomSession2 = this.a;
            if (roomSession2 != null && (liveZygoteEventHub = roomSession2.LJ) != null && (nextLiveData = liveZygoteEventHub.LJJIJIL) != null) {
                nextLiveData.observeForever(this.h, true);
            }
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
            if (roomContextLIZLLL2 != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) roomContextLIZLLL2.u6.LIZ(roomContextLIZLLL2, MiddlewareRoomContext.z8[196])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null) {
                disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 153), 76));
            }
            this.b = disposableSubscribe;
        }
    }
}
