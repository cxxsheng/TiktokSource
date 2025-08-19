package kotlin.jvm.internal;

import X.AbstractC1478190oSc;
import X.AbstractC1587520rIx;
import X.C0ACE;
import X.C1430760nE7;
import X.C1452540nnF;
import X.C1452550nnG;
import X.C1460720o0R;
import X.C1463530o4y;
import X.C1465310o7q;
import X.C1465830o8g;
import X.C1470240oFn;
import X.C1470530oGG;
import X.C1478200oSd;
import X.C1478230oSg;
import X.C1483850obk;
import X.C1484160ocF;
import X.C1484690od6;
import X.C1484700od7;
import X.C14NT;
import X.C20675715oe;
import X.C828000WTj;
import X.InterfaceC1464940o7F;
import X.InterfaceC1588860rL7;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.os.SystemClock;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.broadcast.bgbroadcast.game.Command;
import com.bytedance.android.live.broadcast.utils.ShareUtil;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel;
import com.bytedance.android.live.broadcastgame.AudienceMagicBoxBehavior;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils;
import com.bytedance.android.live.broadcastgame.opengame.control.OpenPlatformControlService;
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import com.bytedance.android.live.broadcastgame.opengame.service.SimplePanelStateDispatchService;
import com.bytedance.android.live.broadcastgame.opengame.sonicgame.SonicGamePlugin;
import com.bytedance.android.live.broadcastgame.openplatform.miniapp.card.IntroduceCardWidget;
import com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogListAdapter;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerSearchTabView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.room.share.LiveShareService;
import com.bytedance.android.live.room.share.jsbridge.ShareLiveMethod;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.wrds.interact.InteractControlSyncData;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.stream.IStreamMessageListener;
import com.ss.ugc.live.sdk.msg.stream.MessageStreamManager;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public class ALambdaS304S0300000_30 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS304S0300000_30(C1452550nnG c1452550nnG, Command command, C1452540nnF c1452540nnF, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1452550nnG;
        this.l1 = command;
        this.l2 = c1452540nnF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS304S0300000_30(C1463530o4y c1463530o4y, InterfaceC1464940o7F interfaceC1464940o7F, DataCenter dataCenter, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1463530o4y;
        this.l2 = interfaceC1464940o7F;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS304S0300000_30(C1465830o8g c1465830o8g, C1465830o8g c1465830o8g2, AudienceMagicBoxBehavior audienceMagicBoxBehavior, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = c1465830o8g;
        this.l2 = c1465830o8g2;
        this.l1 = audienceMagicBoxBehavior;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS304S0300000_30(LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type, LiveEffectScene liveEffectScene, StickerSearchTabView stickerSearchTabView, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveEffectContextFactoryDelegate$Type;
        this.l0 = liveEffectScene;
        this.l2 = stickerSearchTabView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS304S0300000_30(ObservableEmitter observableEmitter, ObservableEmitter<Unit> observableEmitter2, C1470530oGG c1470530oGG, C1470240oFn c1470240oFn) {
        super(0);
        this.$t = c1470240oFn;
        this.l1 = observableEmitter;
        this.l2 = observableEmitter2;
        this.l0 = c1470530oGG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS304S0300000_30(Function1 function1, Function1<? super String, Unit> function12, C1465830o8g c1465830o8g, AudienceMagicBoxBehavior audienceMagicBoxBehavior) {
        super(0);
        this.$t = audienceMagicBoxBehavior;
        this.l1 = function1;
        this.l0 = function12;
        this.l2 = c1465830o8g;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS304S0300000_30 aLambdaS304S0300000_30) {
        ((LiveShareService) aLambdaS304S0300000_30.l2).showShareDialog((C1484160ocF) aLambdaS304S0300000_30.l0, (C14NT) aLambdaS304S0300000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS304S0300000_30 aLambdaS304S0300000_30) {
        ((ShareLiveMethod) aLambdaS304S0300000_30.l2).LJIIJJI((LiveWebShareParams) aLambdaS304S0300000_30.l0, (C20675715oe) aLambdaS304S0300000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS304S0300000_30 aLambdaS304S0300000_30) {
        ((SonicGamePlugin) aLambdaS304S0300000_30.l2).LJIILLIIL(null, new ALambdaS503S0200000_30((PanelType) aLambdaS304S0300000_30.l1, (PanelType) aLambdaS304S0300000_30.l0, (Function1<? super PanelType, Unit>) 72));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS304S0300000_30 aLambdaS304S0300000_30) {
        ((XplayFloatWindowView.ViewHolder) aLambdaS304S0300000_30.l2).LIZIZ((IPublicScreenService) aLambdaS304S0300000_30.l0, (InterfaceC1588860rL7) aLambdaS304S0300000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS304S0300000_30 aLambdaS304S0300000_30) {
        ((MessageStreamManager) aLambdaS304S0300000_30.l2).removeMessageListener(((MessageType) aLambdaS304S0300000_30.l0).getIntType(), (IStreamMessageListener) aLambdaS304S0300000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS304S0300000_30 aLambdaS304S0300000_30) {
        C1452550nnG c1452550nnG = (C1452550nnG) aLambdaS304S0300000_30.l0;
        c1452550nnG.LIZIZ = (Command) aLambdaS304S0300000_30.l1;
        C1452540nnF c1452540nnF = (C1452540nnF) aLambdaS304S0300000_30.l2;
        c1452540nnF.getClass();
        if (!Intrinsics.areEqual(c1452540nnF.LJII, c1452550nnG)) {
            C1452550nnG c1452550nnG2 = c1452540nnF.LJII;
            c1452550nnG2.LIZIZ(c1452550nnG2, c1452550nnG);
            c1452540nnF.LJII = c1452550nnG;
            c1452550nnG.LIZ(c1452550nnG2, c1452550nnG);
        }
        C1452540nnF c1452540nnF2 = (C1452540nnF) aLambdaS304S0300000_30.l2;
        Command command = c1452540nnF2.LJII.LIZIZ;
        if (command != null) {
            c1452540nnF2.LJIIJ(command);
            ((C1452540nnF) aLambdaS304S0300000_30.l2).LJII.LIZIZ = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS304S0300000_30 aLambdaS304S0300000_30) {
        AnnounceChooseViewModel announceChooseViewModel = (AnnounceChooseViewModel) aLambdaS304S0300000_30.l2;
        String strLIZ = ((C1484700od7) ((C1430760nE7) aLambdaS304S0300000_30.l1).data).LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        C1484690od6 c1484690od6 = (C1484690od6) aLambdaS304S0300000_30.l0;
        announceChooseViewModel.getClass();
        ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
        if (iLiveShareService != null) {
            iLiveShareService.share(ShareUtil.LIZIZ(strLIZ, c1484690od6, announceChooseViewModel.i), AnnounceChooseViewModel.L, LiveShareType.SHARE_DIALOG, new C1483850obk() { // from class: X.0BY2
                @Override // X.C1483850obk, X.C14NT
                public final void LIZ(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.C1483850obk, X.InterfaceC1440310nTW
                public final void LIZIZ(String platform, String shareType, Map<String, ? extends List<String>> map) {
                    Intrinsics.checkNotNullParameter(platform, "platform");
                    Intrinsics.checkNotNullParameter(shareType, "shareType");
                }

                @Override // X.C1483850obk
                public final void LIZLLL(String channel) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                }

                @Override // X.C1483850obk, X.C14NT
                public final void onSuccess(String platform, String shareType) {
                    Intrinsics.checkNotNullParameter(platform, "platform");
                    Intrinsics.checkNotNullParameter(shareType, "shareType");
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS304S0300000_30 aLambdaS304S0300000_30) {
        return new LiveStickerDialogListAdapter((LiveEffectContextFactoryDelegate$Type) aLambdaS304S0300000_30.l1, (LiveEffectScene) aLambdaS304S0300000_30.l0, LiveStickerDialog.Companion.SpecialTabType.SEARCH.getTabKey(), "", new WeakReference(((StickerSearchTabView) aLambdaS304S0300000_30.l2).getStickerRecyclerView()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS304S0300000_30 aLambdaS304S0300000_30) {
        DraweeController controller;
        Animatable animatable;
        if (((ObservableEmitter) aLambdaS304S0300000_30.l1).isDisposed()) {
            HSImageView hSImageView = ((C1470530oGG) aLambdaS304S0300000_30.l2).f;
            if (hSImageView != null && (controller = hSImageView.getController()) != null && (animatable = controller.getAnimatable()) != null) {
                animatable.stop();
            }
        } else {
            Function0<Unit> function0 = ((C1470240oFn) aLambdaS304S0300000_30.l0).LIZJ;
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS304S0300000_30 aLambdaS304S0300000_30) {
        ((ObservableEmitter) aLambdaS304S0300000_30.l1).onNext(Unit.INSTANCE);
        ((ObservableEmitter) aLambdaS304S0300000_30.l1).onComplete();
        HSImageView hSImageView = ((C1470530oGG) aLambdaS304S0300000_30.l2).f;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        Function0<Unit> function0 = ((C1470240oFn) aLambdaS304S0300000_30.l0).LIZLLL;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS304S0300000_30 aLambdaS304S0300000_30) {
        Function1 function1 = (Function1) aLambdaS304S0300000_30.l1;
        if (function1 != null) {
            function1.invoke("ENTRANCE_INVISIBLE");
        }
        ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).cacheEntranceVisibility(((C1465830o8g) aLambdaS304S0300000_30.l0).LIZ, 0);
        ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).consumeCacheOpenPlatformMessage(((C1465830o8g) aLambdaS304S0300000_30.l0).LIZ, ((AudienceMagicBoxBehavior) aLambdaS304S0300000_30.l2).b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS304S0300000_30 aLambdaS304S0300000_30) {
        ((C1463530o4y) aLambdaS304S0300000_30.l1).o = (InterfaceC1464940o7F) aLambdaS304S0300000_30.l2;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.updateSwitchSceneSource("accepted_tool_invited");
        }
        ((DataCenter) aLambdaS304S0300000_30.l0).lambda$put$1("cmd_interact_game_startup", (C1463530o4y) aLambdaS304S0300000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS304S0300000_30 aLambdaS304S0300000_30) {
        Context panelContext;
        SimplePanelStateDispatchService simplePanelStateDispatchService = (SimplePanelStateDispatchService) ((OpenPlatformControlService) aLambdaS304S0300000_30.l2).b.getService(SimplePanelStateDispatchService.class);
        Integer num = ((InteractControlSyncData.ClientOperation) aLambdaS304S0300000_30.l1).b;
        if ((num == null || num.intValue() != 2) && simplePanelStateDispatchService.LIZ().LIZ.LIZ) {
            panelContext = ((OpenPlatformControlService) aLambdaS304S0300000_30.l2).b.getPanelContext();
        } else {
            panelContext = ((OpenPlatformControlService) aLambdaS304S0300000_30.l2).b.getContext();
        }
        ((OpenPlatformControlService) aLambdaS304S0300000_30.l2).d.LIZJ((C0ACE) aLambdaS304S0300000_30.l0, panelContext);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS304S0300000_30 aLambdaS304S0300000_30) {
        C828000WTj c828000WTj = ((IntroduceCardWidget) aLambdaS304S0300000_30.l2).e;
        Intrinsics.checkNotNull(c828000WTj, "null cannot be cast to non-null type android.view.View");
        c828000WTj.setPivotX(0.0f);
        C828000WTj c828000WTj2 = ((IntroduceCardWidget) aLambdaS304S0300000_30.l2).e;
        Intrinsics.checkNotNull(c828000WTj2, "null cannot be cast to non-null type android.view.View");
        Intrinsics.checkNotNull(((IntroduceCardWidget) aLambdaS304S0300000_30.l2).e, "null cannot be cast to non-null type android.view.View");
        c828000WTj2.setPivotY(r0.getHeight());
        AnimatorSet animatorSet = (AnimatorSet) aLambdaS304S0300000_30.l0;
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS304S0300000_30.l1;
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.03YN
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> function0 = objectRef.element;
                if (function0 != null) {
                    function0.invoke();
                }
                objectRef.element = null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> function0 = objectRef.element;
                if (function0 != null) {
                    function0.invoke();
                }
                objectRef.element = null;
            }
        });
        ((AnimatorSet) aLambdaS304S0300000_30.l0).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS304S0300000_30 aLambdaS304S0300000_30) {
        long j;
        String ownerUserIdString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start show toolbar icon, startType: ");
        sb.append(((C1465830o8g) aLambdaS304S0300000_30.l0).LJJ);
        C1465310o7q.LJFF("MagicBoxBehavior", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(((C1465830o8g) aLambdaS304S0300000_30.l0).LJJ, Boolean.TRUE)) {
            Disposable disposable = ((AudienceMagicBoxBehavior) aLambdaS304S0300000_30.l2).h;
            if (disposable != null) {
                disposable.dispose();
            }
            Function1<? super C1465830o8g, Unit> function1 = ((AudienceMagicBoxBehavior) aLambdaS304S0300000_30.l2).i;
            if (function1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sonicPluginMessageReceiver");
                function1 = null;
            }
            function1.invoke((C1465830o8g) aLambdaS304S0300000_30.l0);
        } else {
            ((AudienceMagicBoxBehavior) aLambdaS304S0300000_30.l2).LJ();
        }
        C1465830o8g c1465830o8g = (C1465830o8g) aLambdaS304S0300000_30.l0;
        if (!c1465830o8g.LJIL) {
            ((AudienceMagicBoxBehavior) aLambdaS304S0300000_30.l2).b.lambda$put$1("revenue_interact", Boolean.valueOf(c1465830o8g.LJJIFFI));
            Function0 function0 = (Function0) aLambdaS304S0300000_30.l1;
            if (function0 != null) {
                function0.invoke();
            }
            long roomId = 0;
            if (((AudienceMagicBoxBehavior) aLambdaS304S0300000_30.l2).j > 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                AudienceMagicBoxBehavior audienceMagicBoxBehavior = (AudienceMagicBoxBehavior) aLambdaS304S0300000_30.l2;
                j = jElapsedRealtime - audienceMagicBoxBehavior.j;
                audienceMagicBoxBehavior.j = 0L;
            } else {
                j = 0;
            }
            OpenPlatformMonitorUtils.LIZ.LJIIJ(((AudienceMagicBoxBehavior) aLambdaS304S0300000_30.l2).LIZIZ((C1465830o8g) aLambdaS304S0300000_30.l0), ((AudienceMagicBoxBehavior) aLambdaS304S0300000_30.l2).LIZJ(), j);
            Long lValueOf = Long.valueOf(((C1465830o8g) aLambdaS304S0300000_30.l0).LJFF);
            C1465830o8g c1465830o8g2 = (C1465830o8g) aLambdaS304S0300000_30.l0;
            C1460720o0R.LJ(lValueOf, c1465830o8g2.LJIIIIZZ, c1465830o8g2.LJIILIIL);
            ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).cacheEntranceVisibility(((C1465830o8g) aLambdaS304S0300000_30.l0).LIZ, 1);
            ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).consumeCacheOpenPlatformMessage(((C1465830o8g) aLambdaS304S0300000_30.l0).LIZ, ((AudienceMagicBoxBehavior) aLambdaS304S0300000_30.l2).b);
            AudienceMagicBoxBehavior audienceMagicBoxBehavior2 = (AudienceMagicBoxBehavior) aLambdaS304S0300000_30.l2;
            Room room = audienceMagicBoxBehavior2.c;
            if (room != null) {
                roomId = room.getRoomId();
            }
            Room room2 = ((AudienceMagicBoxBehavior) aLambdaS304S0300000_30.l2).c;
            if (room2 == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
                ownerUserIdString = "";
            }
            C1465830o8g c1465830o8g3 = (C1465830o8g) aLambdaS304S0300000_30.l0;
            audienceMagicBoxBehavior2.g = C1478230oSg.LIZ(new C1478200oSd(ownerUserIdString, c1465830o8g3.LIZ, roomId, c1465830o8g3.LJFF, false, c1465830o8g3.LJIIIIZZ));
            AbstractC1478190oSc abstractC1478190oSc = ((AudienceMagicBoxBehavior) aLambdaS304S0300000_30.l2).g;
            if (abstractC1478190oSc != null && abstractC1478190oSc.LIZIZ.LIZJ()) {
                abstractC1478190oSc.LJ();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS304S0300000_30(IntroduceCardWidget introduceCardWidget, IntroduceCardWidget<T> introduceCardWidget2, AnimatorSet animatorSet, Ref.ObjectRef<Function0<Unit>> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l2 = introduceCardWidget;
        this.l0 = introduceCardWidget2;
        this.l1 = animatorSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS304S0300000_30(ShareLiveMethod shareLiveMethod, LiveWebShareParams liveWebShareParams, C20675715oe c20675715oe, int i) {
        super(0);
        this.$t = i;
        this.l2 = shareLiveMethod;
        this.l0 = liveWebShareParams;
        this.l1 = c20675715oe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS304S0300000_30(XplayFloatWindowView.ViewHolder viewHolder, XplayFloatWindowView.ViewHolder viewHolder2, IPublicScreenService iPublicScreenService, InterfaceC1588860rL7<AbstractC1587520rIx<?>> interfaceC1588860rL7) {
        super(0);
        this.$t = interfaceC1588860rL7;
        this.l2 = viewHolder;
        this.l0 = viewHolder2;
        this.l1 = iPublicScreenService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS304S0300000_30(LiveShareService liveShareService, C1484160ocF c1484160ocF, C14NT c14nt, int i) {
        super(0);
        this.$t = i;
        this.l2 = liveShareService;
        this.l0 = c1484160ocF;
        this.l1 = c14nt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS304S0300000_30(MessageStreamManager messageStreamManager, MessageType messageType, IStreamMessageListener iStreamMessageListener, int i) {
        super(0);
        this.$t = i;
        this.l2 = messageStreamManager;
        this.l0 = messageType;
        this.l1 = iStreamMessageListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS304S0300000_30(OpenPlatformControlService openPlatformControlService, InteractControlSyncData.ClientOperation clientOperation, C0ACE c0ace, int i) {
        super(0);
        this.$t = i;
        this.l2 = openPlatformControlService;
        this.l1 = clientOperation;
        this.l0 = c0ace;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS304S0300000_30(AnnounceChooseViewModel announceChooseViewModel, AnnounceChooseViewModel announceChooseViewModel2, C1430760nE7<C1484700od7, Extra> c1430760nE7, C1484690od6 c1484690od6) {
        super(0);
        this.$t = c1484690od6;
        this.l2 = announceChooseViewModel;
        this.l1 = announceChooseViewModel2;
        this.l0 = c1430760nE7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS304S0300000_30(SonicGamePlugin sonicGamePlugin, SonicGamePlugin sonicGamePlugin2, PanelType panelType, Function1<? super PanelType, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = sonicGamePlugin;
        this.l1 = sonicGamePlugin2;
        this.l0 = panelType;
    }
}
