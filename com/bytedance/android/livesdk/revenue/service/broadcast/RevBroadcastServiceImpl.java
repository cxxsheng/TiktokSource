package com.bytedance.android.livesdk.revenue.service.broadcast;

import X.C07VH;
import X.C0C7D;
import X.C0Q7B;
import X.C0Q7G;
import X.C0Q7I;
import X.C1115270f1G;
import X.C1435400nLb;
import X.C1455240nrb;
import X.C1455250nrc;
import X.C1455420nrt;
import X.C1466230o9K;
import X.C1479200oUF;
import X.C1566205xx;
import X.C1929207aJ;
import X.C1929307aK;
import X.C658270Pl8;
import X.C941030aUE;
import X.InterfaceC1095000eUZ;
import X.InterfaceC1148610ft2;
import X.InterfaceC1430650nDw;
import X.InterfaceC1455260nrd;
import X.InterfaceC1455400nrr;
import X.InterfaceC1480980oX7;
import Y.AFunctionS463S0100000_30;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.IMiddlewareLiveSDKService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.config.setting.NewBroadcastSharedConfig;
import com.bytedance.android.livesdk.revenue.broadcast.xplay.RevXplayScene;
import com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.android.scope.ScopeManager;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RevBroadcastServiceImpl implements C07VH, IRevBroadcastService {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final IBroadcastService LIZ() {
        return (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
    }

    @Override // com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService
    public final boolean isPlayingGame() {
        InteractGameContext.o.getClass();
        return InteractGameContext.Companion.LIZLLL();
    }

    @Override // com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService
    public final void vZ() {
        RxBus.LIZJ().LIZ(new LiveEvent(70));
    }

    @Override // com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService
    public final C1466230o9K getAudienceGameContext() {
        C1929207aJ.w.getClass();
        C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
        if (c1929207aJLIZ != null) {
            return new C1466230o9K(c1929207aJLIZ);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService
    public final C1115270f1G getEffectManager() {
        List<String> list = LiveEffectContext.LJII;
        return new C1115270f1G(C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZLLL());
    }

    @Override // com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService
    public final boolean r71() {
        return ((InterfaceC1455260nrd) C658270Pl8.LIZ(InterfaceC1455260nrd.class)).getXplayGlobalService().LIZ(RevXplayScene.Video);
    }

    @Override // com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService
    public final C1455250nrc sa0() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IInteractService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        C0Q7B themeManager = ((IInteractService) iServiceLJIIJ).getThemeManager(true);
        if (themeManager != null) {
            return new C1455250nrc((C0Q7G) themeManager);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService
    public final Observable<Integer> Kw() {
        Observable<Integer> map = RxBus.LIZJ().LIZIZ(LiveEvent.class).map(new AFunctionS463S0100000_30((Function1) AFLambdaS355S0000000_3.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), 49));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService
    public final void H91(IRevBroadcastService.BroadcastBizKey name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C1479200oUF c1479200oUF = C1479200oUF.LIZ;
        if (C1455240nrb.LIZ[name.ordinal()] == 1) {
            c1479200oUF.LIZ("rank_entrance_create_card");
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService
    public final void Qt0(IRevBroadcastService.BroadcastBizKey name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C1479200oUF c1479200oUF = C1479200oUF.LIZ;
        if (C1455240nrb.LIZ[name.ordinal()] == 1) {
            c1479200oUF.startRecord("rank_entrance_create_card");
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService
    public final boolean J41(List<String> requirement) {
        Intrinsics.checkNotNullParameter(requirement, "requirement");
        if (NewBroadcastSharedConfig.LIZ()) {
            BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            InterfaceC1095000eUZ interfaceC1095000eUZ = (InterfaceC1095000eUZ) ScopeManager.LJFF(companion, InterfaceC1095000eUZ.class);
            if (interfaceC1095000eUZ != null) {
                return interfaceC1095000eUZ.isRequirementsDownloaded(requirement);
            }
            return false;
        }
        return LIZ().isRequirementsDownloaded(requirement);
    }

    @Override // com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService
    public final void downloadRequirements(List<String> requirement) {
        Intrinsics.checkNotNullParameter(requirement, "requirement");
        if (NewBroadcastSharedConfig.LIZ()) {
            BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            InterfaceC1095000eUZ interfaceC1095000eUZ = (InterfaceC1095000eUZ) ScopeManager.LJFF(companion, InterfaceC1095000eUZ.class);
            if (interfaceC1095000eUZ != null) {
                interfaceC1095000eUZ.downloadRequirements(requirement);
                return;
            }
            return;
        }
        LIZ().downloadRequirements(requirement);
    }

    @Override // com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService
    public final void markPopupShown(int i) {
        if (NewBroadcastSharedConfig.LIZ()) {
            BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            C0C7D c0c7d = (C0C7D) ScopeManager.LJFF(companion, InterfaceC1430650nDw.class);
            if (c0c7d != null) {
                c0c7d.markPopupShown(17);
                return;
            }
            return;
        }
        LIZ().markPopupShown(17);
    }

    @Override // com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService
    public final boolean shouldShowGuidePromptBubble(int i) {
        if (NewBroadcastSharedConfig.LIZ()) {
            BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            InterfaceC1430650nDw interfaceC1430650nDw = (InterfaceC1430650nDw) ScopeManager.LJFF(companion, InterfaceC1430650nDw.class);
            if (interfaceC1430650nDw != null) {
                return interfaceC1430650nDw.shouldShowGuidePromptBubble(17);
            }
            return false;
        }
        return LIZ().shouldShowGuidePromptBubble(17);
    }

    @Override // com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService
    public final Observable<C941030aUE<Object>> reportRoomEvent(int i, long j, int i2, String str) {
        Observable<C941030aUE<Object>> observableReportRoomEvent = LIZ().reportRoomEvent(4, j, 5, str);
        Intrinsics.checkNotNullExpressionValue(observableReportRoomEvent, "reportRoomEvent(...)");
        return observableReportRoomEvent;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0nrt] */
    @Override // com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService
    public final C1455420nrt Ln0(Fragment fragment, int i, int i2, int i3, int i4, final InterfaceC1455400nrr listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        final C0Q7I c0q7iCreateImagePicker = ((IMiddlewareLiveSDKService) ServiceManager.LJIIJ(IMiddlewareLiveSDKService.class)).createImagePicker(null, fragment, "pick_for_custom_vip_emoji_template", i, i2, i3, i4, new InterfaceC1480980oX7(listener) { // from class: X.0nrq
            public final InterfaceC1455400nrr a;

            @Override // X.InterfaceC1480980oX7
            public final void onCanceled() {
                this.a.onCanceled();
            }

            @Override // X.InterfaceC1480980oX7
            public final void onError(String str) {
                this.a.onError(str);
            }

            {
                Intrinsics.checkNotNullParameter(listener, "delegate");
                this.a = listener;
            }

            @Override // X.InterfaceC1480980oX7
            public final void onCustomEmojiPicked(String filePath, int i5) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                this.a.onCustomEmojiPicked(filePath, i5);
            }

            @Override // X.InterfaceC1480980oX7
            public final void onVipEmojiTemplatePicked(Drawable drawable, String fileName) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                this.a.onVipEmojiTemplatePicked(drawable, fileName);
            }

            @Override // X.InterfaceC1480980oX7
            public final void onCustomPanelPicked(String portrait, String background, String message) {
                Intrinsics.checkNotNullParameter(portrait, "portrait");
                Intrinsics.checkNotNullParameter(background, "background");
                Intrinsics.checkNotNullParameter(message, "message");
                this.a.onCustomPanelPicked(portrait, background, message);
            }

            @Override // X.InterfaceC1480980oX7
            public final void onPicked(String filePath, String originDate, IThemeShowArea iThemeShowArea, C0QAJ c0qaj, int i5) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                Intrinsics.checkNotNullParameter(originDate, "originDate");
                this.a.onPicked(filePath, originDate, i5);
            }
        }, null, null);
        Intrinsics.checkNotNull(c0q7iCreateImagePicker);
        return new InterfaceC1148610ft2(c0q7iCreateImagePicker) { // from class: X.0nrt
            public final C0Q7I LIZ;

            {
                Intrinsics.checkNotNullParameter(c0q7iCreateImagePicker, "instance");
                this.LIZ = c0q7iCreateImagePicker;
            }

            @Override // X.InterfaceC1148610ft2
            public final void LIZ(String str, boolean z) {
                C1480900oWz c1480900oWz = (C1480900oWz) this.LIZ;
                c1480900oWz.getClass();
                c1480900oWz.LJFF = String.valueOf(System.currentTimeMillis());
                c1480900oWz.LJIJ = str;
                if (z) {
                    C1480860oWv.LJIIJ(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40012, c1480900oWz.LIZLLL, c1480900oWz.LIZJ(), C1480900oWz.LJJII, null);
                    return;
                }
                C1480860oWv.LJIIL(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40011, C1480900oWz.LJJII, new String[0]);
            }

            @Override // X.InterfaceC1148610ft2
            public final boolean onActivityResult(int i5, int i6, Intent intent) {
                return ((C1480900oWz) this.LIZ).LJIILIIL(i5, i6, intent);
            }
        };
    }
}
