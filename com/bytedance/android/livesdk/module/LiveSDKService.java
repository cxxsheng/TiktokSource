package com.bytedance.android.livesdk.module;

import X.C0Q7I;
import X.C1407680mct;
import X.C1417080ms3;
import X.C1417100ms5;
import X.C1450030njC;
import X.C1480900oWz;
import X.C1713006gX;
import X.C442650HHg;
import X.InterfaceC1417500msj;
import X.InterfaceC1439630nSQ;
import X.InterfaceC1451860nm9;
import X.InterfaceC1451870nmA;
import X.InterfaceC1451880nmB;
import X.InterfaceC1454110npm;
import X.InterfaceC1480980oX7;
import X.InterfaceC442770HHs;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.room.IEntranceContext;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.livebuild.LottiePlayService;
import com.bytedance.android.livesdk.utils.RoomMessageParams;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;

/* loaded from: classes25.dex */
public class LiveSDKService implements ILiveSDKService {
    public InterfaceC1451860nm9 mLiveCommerceService;
    public InterfaceC1451880nmB mLottiePlayService;

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public InterfaceC1454110npm createLiveBroadcastEndFragment() {
        return new C1450030njC();
    }

    public LiveSDKService() {
        ServiceManager.registerService(ILiveSDKService.class, this);
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public InterfaceC442770HHs dnsOptimizer() {
        return LivePlayer.playerService().dnsOptimizer();
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService, com.bytedance.android.live.room.IMiddlewareLiveSDKService
    public InterfaceC1451880nmB getLottiePlayService() {
        if (this.mLottiePlayService == null) {
            this.mLottiePlayService = new LottiePlayService();
        }
        return this.mLottiePlayService;
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public InterfaceC1451860nm9 liveCommerceService() {
        if (this.mLiveCommerceService == null) {
            this.mLiveCommerceService = new InterfaceC1451860nm9() { // from class: X.0nm8
            };
        }
        return this.mLiveCommerceService;
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public InterfaceC1451870nmA getXTSDKService() {
        return (InterfaceC1451870nmA) C1713006gX.LIZLLL().LIZIZ().LIZ(InterfaceC1451870nmA.class);
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public InterfaceC1439630nSQ hostStickerViewService() {
        if (C442650HHg.LIZIZ()) {
            return null;
        }
        return (InterfaceC1439630nSQ) C1713006gX.LIZLLL().LIZIZ().LIZ(InterfaceC1439630nSQ.class);
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public IMessageManager getMessageManager(long j, boolean z, Context context) {
        RoomMessageParams.Builder builder = new RoomMessageParams.Builder();
        builder.setRoomId(j);
        builder.setAnchor(z);
        return C1407680mct.LIZ(context, builder.build());
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public void handleRealNameConflictWithoutDialog(Activity activity, int i, C1417100ms5 c1417100ms5, Bundle bundle) {
        C1417080ms3.LIZ(activity, i, c1417100ms5, bundle, null);
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public void handleRealNameConflict(Activity activity, int i, C1417100ms5 c1417100ms5, Bundle bundle) {
        C1417080ms3.LIZIZ(activity, i, c1417100ms5, bundle, "", null);
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public void handleRealNameConflictWithoutDialog(Activity activity, int i, C1417100ms5 c1417100ms5, Bundle bundle, InterfaceC1417500msj interfaceC1417500msj) {
        C1417080ms3.LIZ(activity, i, c1417100ms5, bundle, interfaceC1417500msj);
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService, com.bytedance.android.live.room.IMiddlewareLiveSDKService
    public void handleRealNameConflict(Activity activity, int i, C1417100ms5 c1417100ms5, Bundle bundle, String str, InterfaceC1417500msj interfaceC1417500msj) {
        C1417080ms3.LIZIZ(activity, i, c1417100ms5, bundle, str, interfaceC1417500msj);
    }

    @Override // com.bytedance.android.live.room.IMiddlewareLiveSDKService
    public C0Q7I createImagePicker(Activity activity, Fragment fragment, String str, int i, int i2, int i3, int i4, InterfaceC1480980oX7 interfaceC1480980oX7, IEntranceContext iEntranceContext) {
        return createImagePicker(activity, fragment, str, i, i2, i3, i4, interfaceC1480980oX7, iEntranceContext, "");
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService, com.bytedance.android.live.room.IMiddlewareLiveSDKService
    public C0Q7I createImagePicker(Activity activity, Fragment fragment, String str, int i, int i2, int i3, int i4, InterfaceC1480980oX7 interfaceC1480980oX7, IEntranceContext iEntranceContext, String str2) {
        return new C1480900oWz(activity, fragment, str, i, i2, i3, i4, interfaceC1480980oX7, iEntranceContext, str2);
    }
}
