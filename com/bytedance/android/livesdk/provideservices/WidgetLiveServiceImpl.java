package com.bytedance.android.livesdk.provideservices;

import X.C187O;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.IBarrageService;
import com.bytedance.android.livesdk.interactivity.api.IDiggService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityPlatformService;
import com.bytedance.android.livesdkapi.service.IWidgetLiveService;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class WidgetLiveServiceImpl implements IWidgetLiveService {
    @Override // com.bytedance.android.livesdkapi.service.IWidgetLiveService
    public Class<? extends AbsMergeWidget> getPreviewMsgWinBottomRightWidget() {
        return ((IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class)).getPreviewMsgWinBottomRightWidget();
    }

    @Override // com.bytedance.android.livesdkapi.service.IWidgetLiveService
    public void clearWidgetCache() {
        if (new SSettingKey<Boolean>() { // from class: X.06Z3
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            C187O.LIZJ().LIZIZ();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IWidgetLiveService
    public AbsMergeWidget getBarrageWidget() {
        IBarrageService iBarrageService = (IBarrageService) ServiceManager.getService(IBarrageService.class);
        if (iBarrageService != null) {
            return iBarrageService.providePortraitSimpleBarrageWidget();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.IWidgetLiveService
    public Class<? extends AbsMergeWidget> getBarrageWidgetClass() {
        IBarrageService iBarrageService = (IBarrageService) ServiceManager.getService(IBarrageService.class);
        if (iBarrageService != null) {
            return iBarrageService.providePortraitSimpleBarrageWidgetClass();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.IWidgetLiveService
    public Class<? extends AbsMergeWidget> getCardPlaceWidget() {
        Class<? extends AbsMergeWidget> cardPlaceWidgetClass = ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCardPlaceWidgetClass();
        Intrinsics.checkNotNullExpressionValue(cardPlaceWidgetClass, "getCardPlaceWidgetClass(...)");
        return cardPlaceWidgetClass;
    }

    @Override // com.bytedance.android.livesdkapi.service.IWidgetLiveService
    public AbsMergeWidget getCardPlaceWidgetInstance() {
        AbsMergeWidget cardPlaceWidgetInstance = ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCardPlaceWidgetInstance();
        Intrinsics.checkNotNullExpressionValue(cardPlaceWidgetInstance, "getCardPlaceWidgetInstance(...)");
        return cardPlaceWidgetInstance;
    }

    @Override // com.bytedance.android.livesdkapi.service.IWidgetLiveService
    public Class<? extends AbsMergeWidget> getDiggWidget() {
        IDiggService iDiggService = (IDiggService) ServiceManager.getService(IDiggService.class);
        if (iDiggService != null) {
            return iDiggService.getDiggWidgetClass();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.IWidgetLiveService
    public Class<? extends AbsMergeWidget> getIInteractivityResourceServiceWidget() {
        IInteractivityPlatformService iInteractivityPlatformService = (IInteractivityPlatformService) ServiceManager.getService(IInteractivityPlatformService.class);
        if (iInteractivityPlatformService != null) {
            return iInteractivityPlatformService.getIInteractivityResourceServiceWidget();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.IWidgetLiveService
    public Class<? extends AbsMergeWidget> getToolBarWidget() {
        Class toolbarWidgetClass = ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).getToolbarWidgetClass();
        Intrinsics.checkNotNull(toolbarWidgetClass, "null cannot be cast to non-null type java.lang.Class<out com.bytedance.livesdk.preview.merge.AbsMergeWidget>");
        return toolbarWidgetClass;
    }
}
