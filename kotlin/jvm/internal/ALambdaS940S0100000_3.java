package kotlin.jvm.internal;

import X.AbstractC1902907Qq;
import X.C078V;
import X.C078W;
import X.C1572105yu;
import X.C1617690s5c;
import X.C1621630sBy;
import X.C1660406Vj;
import X.C1687906cU;
import X.C1827406yz;
import X.C1905707Rs;
import X.C1963107fm;
import X.C1EWE;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289910BHu;
import X.DialogInterfaceOnDismissListenerC1013090cMS;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.api.screenrotation.entrance.IRotateEntrance;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.backtrack.LiveBacktrackHandleBallController;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.BaseElement;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarShakeMatchBehavior;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.VSSeekBarMarkRepelStack;
import com.bytedance.android.livesdk.interactivity.api.anchorsetting.AnchorPublicScreenSettingDialog;
import com.bytedance.android.livesdk.microom.enhance.MicRoomAnchorFollowEnhance;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.api.WidgetService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.bridge.DspShowDuxAlertDialogMethod;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferReceiveNotifyPanel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.ObservableEmitter;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ALambdaS940S0100000_3 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS940S0100000_3(C1660406Vj c1660406Vj, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1660406Vj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS940S0100000_3(C1963107fm c1963107fm, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1963107fm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS940S0100000_3(C1617690s5c c1617690s5c, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1617690s5c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS940S0100000_3(DialogInterface.OnClickListener onClickListener, int i) {
        super(2);
        this.$t = i;
        this.l0 = onClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS940S0100000_3(Bundle bundle, int i) {
        super(2);
        this.$t = i;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS940S0100000_3(View view, int i) {
        super(2);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS940S0100000_3(LiveBacktrackHandleBallController liveBacktrackHandleBallController, int i) {
        super(2);
        this.$t = i;
        this.l0 = liveBacktrackHandleBallController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS940S0100000_3(ToolbarShakeMatchBehavior toolbarShakeMatchBehavior, int i) {
        super(2);
        this.$t = i;
        this.l0 = toolbarShakeMatchBehavior;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS940S0100000_3(AnchorPublicScreenSettingDialog anchorPublicScreenSettingDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = anchorPublicScreenSettingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS940S0100000_3(MicRoomAnchorFollowEnhance micRoomAnchorFollowEnhance, int i) {
        super(2);
        this.$t = i;
        this.l0 = micRoomAnchorFollowEnhance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS940S0100000_3(ObservableEmitter observableEmitter, ObservableEmitter<Unit> observableEmitter2) {
        super(2);
        this.$t = observableEmitter2;
        this.l0 = observableEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS940S0100000_3(Function1 function1, Function1<? super Boolean, Unit> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS940S0100000_3(DspShowDuxAlertDialogMethod dspShowDuxAlertDialogMethod, int i) {
        super(2);
        this.$t = i;
        this.l0 = dspShowDuxAlertDialogMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS940S0100000_3(BaseElement baseElement, BaseElement<ElementModel> baseElement2) {
        super(2);
        this.$t = baseElement2;
        this.l0 = baseElement;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS940S0100000_3(Function0 function0, Function0<Unit> function02) {
        super(2);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS940S0100000_3(C078V c078v, int i) {
        super(2);
        this.$t = i;
        this.l0 = c078v;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS940S0100000_3(GradientDrawable gradientDrawable, int i) {
        super(2);
        this.$t = i;
        this.l0 = gradientDrawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS940S0100000_3(PlayerProgressBarWidget playerProgressBarWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = playerProgressBarWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS940S0100000_3(TransferReceiveNotifyPanel transferReceiveNotifyPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = transferReceiveNotifyPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS940S0100000_3(AbsLiveWidgetLoadTaskScheduler absLiveWidgetLoadTaskScheduler, int i) {
        super(2);
        this.$t = i;
        this.l0 = absLiveWidgetLoadTaskScheduler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        final RoomContext rCtx = (RoomContext) obj;
        final DataCenter dataCenter = (DataCenter) obj2;
        Intrinsics.checkNotNullParameter(rCtx, "rCtx");
        final Bundle bundle = (Bundle) aLambdaS940S0100000_3.l0;
        return new AbstractC1902907Qq(rCtx, dataCenter, bundle) { // from class: X.07Qn
            public final DataCenter d;
            public final Bundle e;
            public final String f;

            @Override // X.InterfaceC1903107Qs
            public final boolean LIZIZ(IRotateEntrance entrance) {
                Intrinsics.checkNotNullParameter(entrance, "entrance");
                return true;
            }

            @Override // X.InterfaceC1903107Qs
            public final String getTag() {
                return this.f;
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x0094  */
            @Override // X.AbstractC1902907Qq, X.InterfaceC1903107Qs
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZJ(com.bytedance.android.live.room.api.screenrotation.entrance.IRotateEntrance r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "entrance"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.d
                    r2 = 0
                    if (r0 == 0) goto Lb1
                    com.bytedance.android.livesdkapi.depend.model.live.Room r4 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.room(r0)
                    if (r4 == 0) goto Lb1
                    int r0 = com.bytedance.android.livesdk.utils.OrientationUtils.screenRotateType()
                    if (r0 != 0) goto L17
                    return r2
                L17:
                    android.os.Bundle r1 = r5.e
                    r3 = 1
                    if (r1 == 0) goto L56
                    java.lang.String r0 = "live.intent.extra.EXTRA_NO_FULL_VIDEO_BTN"
                    boolean r0 = r1.getBoolean(r0, r2)
                    if (r0 != 0) goto L56
                    boolean r0 = r4.isStar()
                    if (r0 != 0) goto L2e
                    boolean r0 = r4.isThirdParty
                    if (r0 != 0) goto L3c
                L2e:
                    boolean r0 = r4.isScreenshot
                    if (r0 != 0) goto L3c
                    com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo r0 = r4.sceneTypeInfo
                    if (r0 == 0) goto Laf
                    boolean r0 = r0.isLandscapeVertical()
                    if (r0 != r3) goto Laf
                L3c:
                    r1 = 1
                L3d:
                    java.lang.Class<com.bytedance.android.live.media.api.IMediaReplayService> r0 = com.bytedance.android.live.media.api.IMediaReplayService.class
                    com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                    if (r0 == 0) goto L99
                    java.lang.Class<com.bytedance.android.live.media.api.IMediaReplayService> r0 = com.bytedance.android.live.media.api.IMediaReplayService.class
                    com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.bytedance.android.live.media.api.IMediaReplayService r0 = (com.bytedance.android.live.media.api.IMediaReplayService) r0
                    boolean r0 = r0.isShowGenerating()
                    if (r0 == 0) goto L99
                L56:
                    r1 = 0
                L57:
                    boolean r0 = r4.isVrRoom()
                    if (r1 == 0) goto L92
                    if (r0 != 0) goto L94
                    boolean r0 = X.C06FR.LIZ(r4)
                    if (r0 == 0) goto L66
                    r2 = 1
                L66:
                    boolean r0 = r4.isMergeVSRoom()
                    if (r0 != 0) goto L6d
                    r3 = r2
                L6d:
                    com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder r2 = new com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder
                    r2.<init>()
                    java.lang.String r0 = r5.f
                    r2.LIZLLL(r0)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "support sensor rotate:"
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.LIZJ(r0)
                    X.07Qz r0 = r2.LIZIZ()
                    X.C07R0.LIZ(r0)
                    return r3
                L92:
                    if (r0 == 0) goto L66
                L94:
                    boolean r2 = com.bytedance.android.livesdk.chatroom.utils.VrUtils.LJJI()
                    goto L66
                L99:
                    if (r1 == 0) goto L57
                    com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r4.getRoomAuthStatus()
                    if (r0 == 0) goto Lad
                    com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r4.getRoomAuthStatus()
                    boolean r0 = r0.isEnableSwitchLandscape()
                    if (r0 != 0) goto Lad
                    r1 = 0
                    goto L57
                Lad:
                    r1 = 1
                    goto L57
                Laf:
                    r1 = 0
                    goto L3d
                Lb1:
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1902607Qn.LIZJ(com.bytedance.android.live.room.api.screenrotation.entrance.IRotateEntrance):boolean");
            }

            {
                Intrinsics.checkNotNullParameter(rCtx, "rCtx");
                Intrinsics.checkNotNullParameter(bundle, "playFragArgs");
                this.d = dataCenter;
                this.e = bundle;
                this.f = "SensorJudge";
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        ((C1963107fm) aLambdaS940S0100000_3.l0).LJIIL.setAlpha((int) (((((Number) obj2).floatValue() * 0.19999999f) + 0.5f) * 255));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        ((C1963107fm) aLambdaS940S0100000_3.l0).LJIIL.setAlpha((int) (((((Number) obj2).floatValue() * 0.19999999f) + 0.5f) * 255));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        ((C1963107fm) aLambdaS940S0100000_3.l0).LJIIL.setAlpha((int) (((((Number) obj2).floatValue() * 0.19999999f) + 0.5f) * 255));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        C078V c078v;
        String name = (String) obj;
        C078W behavior = (C078W) obj2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        ToolbarButton toolbarButtonFromName = ToolbarButton.fromName(name);
        if (toolbarButtonFromName != null && (c078v = (C078V) aLambdaS940S0100000_3.l0) != null) {
            c078v.LIZJ(behavior, toolbarButtonFromName);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        Function0 function0 = (Function0) aLambdaS940S0100000_3.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        TransferReceiveNotifyPanel transferReceiveNotifyPanel = (TransferReceiveNotifyPanel) aLambdaS940S0100000_3.l0;
        transferReceiveNotifyPanel.LJIILL(transferReceiveNotifyPanel.LJJIJLIJ, transferReceiveNotifyPanel.LJJIL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        Function0 function0 = (Function0) aLambdaS940S0100000_3.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        Function0 function0 = (Function0) aLambdaS940S0100000_3.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Function0) aLambdaS940S0100000_3.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aLambdaS940S0100000_3.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialog, iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aLambdaS940S0100000_3.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialog, iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aLambdaS940S0100000_3.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialog, iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        Drawable drawable = (Drawable) obj2;
        if (drawable != null) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS940S0100000_3.l0, R.id.sb__res_0x7f0a794b)).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        ((LiveBacktrackHandleBallController) aLambdaS940S0100000_3.l0).LJIIJ.setAlpha((int) (((((Number) obj2).floatValue() * 0.19999999f) + 0.5f) * 255));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        ((C1963107fm) aLambdaS940S0100000_3.l0).LJIIL.setAlpha((int) (((((Number) obj2).floatValue() * 0.19999999f) + 0.5f) * 255));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        View elementView = (View) obj;
        ViewGroup parent = (ViewGroup) obj2;
        Intrinsics.checkNotNullParameter(elementView, "elementView");
        Intrinsics.checkNotNullParameter(parent, "parent");
        ((BaseElement) aLambdaS940S0100000_3.l0).LIZ = elementView;
        parent.addView(elementView);
        ((BaseElement) aLambdaS940S0100000_3.l0).LJIIIIZZ(elementView);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        String strLJJIII;
        C1905707Rs item = (C1905707Rs) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(item, "item");
        if (zBooleanValue) {
            strLJJIII = "";
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118e76);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        }
        item.getClass();
        item.i = strLJJIII;
        ((AnchorPublicScreenSettingDialog) aLambdaS940S0100000_3.l0).refreshInteractivitySettings();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj2).floatValue();
        ((GradientDrawable) aLambdaS940S0100000_3.l0).setColors(new int[]{Color.argb((int) (8 * fFloatValue), 0, 0, 0), Color.argb((int) (38 * fFloatValue), 0, 0, 0)});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        IRoom room = (IRoom) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(room, "room");
        AbsLiveWidgetLoadTaskScheduler absLiveWidgetLoadTaskScheduler = (AbsLiveWidgetLoadTaskScheduler) aLambdaS940S0100000_3.l0;
        if (!absLiveWidgetLoadTaskScheduler.LJIIJJI) {
            absLiveWidgetLoadTaskScheduler.LJIIJJI = true;
            C1572105yu.LIZ("real start load immediately p1 task");
            ((AbsLiveWidgetLoadTaskScheduler) aLambdaS940S0100000_3.l0).LIZ.loadImmediatelyP1Widget(room);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        IRoom room = (IRoom) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(room, "room");
        AbsLiveWidgetLoadTaskScheduler absLiveWidgetLoadTaskScheduler = (AbsLiveWidgetLoadTaskScheduler) aLambdaS940S0100000_3.l0;
        if (!absLiveWidgetLoadTaskScheduler.LJIIZILJ) {
            absLiveWidgetLoadTaskScheduler.LJIIZILJ = true;
            C1572105yu.LIZ("real start load other task");
            WidgetService.getInstance().onWidgetLoadStart(3);
            ALogger.i("ComponentX_Batch_Condition", "loadOtherWidget");
            ((AbsLiveWidgetLoadTaskScheduler) aLambdaS940S0100000_3.l0).LIZ.loadOtherWidget(room);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        IRoom room = (IRoom) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(room, "room");
        AbsLiveWidgetLoadTaskScheduler absLiveWidgetLoadTaskScheduler = (AbsLiveWidgetLoadTaskScheduler) aLambdaS940S0100000_3.l0;
        if (!absLiveWidgetLoadTaskScheduler.LJIIIZ) {
            absLiveWidgetLoadTaskScheduler.LJIIIZ = true;
            C1572105yu.LIZ("real start load p0 task");
            WidgetService.getInstance().onWidgetLoadStart(0);
            ALogger.i("ComponentX_Batch_Condition", "loadP0Widget");
            ((AbsLiveWidgetLoadTaskScheduler) aLambdaS940S0100000_3.l0).LIZ.loadP0Widget(room, zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        IRoom room = (IRoom) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(room, "room");
        AbsLiveWidgetLoadTaskScheduler absLiveWidgetLoadTaskScheduler = (AbsLiveWidgetLoadTaskScheduler) aLambdaS940S0100000_3.l0;
        if (!absLiveWidgetLoadTaskScheduler.LJIILIIL) {
            absLiveWidgetLoadTaskScheduler.LJIILIIL = true;
            C1572105yu.LIZ("real start load p1 task");
            WidgetService.getInstance().onWidgetLoadStart(1);
            ALogger.i("ComponentX_Batch_Condition", "loadP1Widget");
            ((AbsLiveWidgetLoadTaskScheduler) aLambdaS940S0100000_3.l0).LIZ.loadP1Widget(room);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        IRoom room = (IRoom) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(room, "room");
        AbsLiveWidgetLoadTaskScheduler absLiveWidgetLoadTaskScheduler = (AbsLiveWidgetLoadTaskScheduler) aLambdaS940S0100000_3.l0;
        if (!absLiveWidgetLoadTaskScheduler.LJIILL) {
            absLiveWidgetLoadTaskScheduler.LJIILL = true;
            C1572105yu.LIZ("real start load p2 task");
            WidgetService.getInstance().onWidgetLoadStart(2);
            ALogger.i("ComponentX_Batch_Condition", "loadP2Widget");
            ((AbsLiveWidgetLoadTaskScheduler) aLambdaS940S0100000_3.l0).LIZ.loadP2Widget(room);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        String str = (String) obj2;
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual((Boolean) obj, bool)) {
            Function1 function1 = (Function1) aLambdaS940S0100000_3.l0;
            if (function1 != null) {
                function1.invoke(bool);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Message sent successfully. Message ID: ");
            sb.append(str);
            C1EWE.LIZIZ(4, "CloudMessage", StringBuilderCache.release(sb));
        } else {
            Function1 function12 = (Function1) aLambdaS940S0100000_3.l0;
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
            C1EWE.LIZIZ(4, "CloudMessage", "Failed to send message");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        DialogInterfaceOnDismissListenerC1013090cMS dialogInterfaceOnDismissListenerC1013090cMS = (DialogInterfaceOnDismissListenerC1013090cMS) ((DspShowDuxAlertDialogMethod) aLambdaS940S0100000_3.l0).d.getValue();
        dialogInterfaceOnDismissListenerC1013090cMS.getClass();
        dialogInterfaceOnDismissListenerC1013090cMS.a = "cancel";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        DialogInterfaceOnDismissListenerC1013090cMS dialogInterfaceOnDismissListenerC1013090cMS = (DialogInterfaceOnDismissListenerC1013090cMS) ((DspShowDuxAlertDialogMethod) aLambdaS940S0100000_3.l0).d.getValue();
        dialogInterfaceOnDismissListenerC1013090cMS.getClass();
        dialogInterfaceOnDismissListenerC1013090cMS.a = "confirm";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        DialogInterfaceOnDismissListenerC1013090cMS dialogInterfaceOnDismissListenerC1013090cMS = (DialogInterfaceOnDismissListenerC1013090cMS) ((DspShowDuxAlertDialogMethod) aLambdaS940S0100000_3.l0).d.getValue();
        dialogInterfaceOnDismissListenerC1013090cMS.getClass();
        dialogInterfaceOnDismissListenerC1013090cMS.a = "neutral";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        View view = (View) obj;
        final Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ugw);
        if (imageView != null) {
            final C1617690s5c c1617690s5c = (C1617690s5c) aLambdaS940S0100000_3.l0;
            MainThreadPostUtils.LJ(new Runnable() { // from class: X.06zp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1617690s5c.getClass();
                    float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(280.0f) / bitmap.getWidth();
                    Matrix matrix = new Matrix();
                    matrix.postScale(fLJIIIZ, fLJIIIZ);
                    Bitmap bitmap2 = bitmap;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), bitmap.getHeight(), matrix, true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        C1660406Vj c1660406Vj = (C1660406Vj) aLambdaS940S0100000_3.l0;
        float f = c1660406Vj.LIZ;
        float f2 = c1660406Vj.LIZJ;
        float f3 = 2;
        if ((f2 / f3) + f > fFloatValue) {
            float f4 = c1660406Vj.LIZIZ;
            if ((f2 / f3) + f4 > fFloatValue2) {
                if (f - fFloatValue > f4 - fFloatValue2) {
                    c1660406Vj.LIZIZ = fFloatValue2 - (f2 / f3);
                } else {
                    c1660406Vj.LIZ = fFloatValue - (f2 / f3);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        C1660406Vj c1660406Vj = (C1660406Vj) aLambdaS940S0100000_3.l0;
        float f = c1660406Vj.LIZ;
        float f2 = c1660406Vj.LIZJ;
        float f3 = 2;
        if (f + (f2 / f3) > fFloatValue && c1660406Vj.LIZIZ + (f2 / f3) > fFloatValue2) {
            c1660406Vj.LIZIZ = fFloatValue2 - (f2 / f3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        C1660406Vj c1660406Vj = (C1660406Vj) aLambdaS940S0100000_3.l0;
        float f = c1660406Vj.LIZ;
        float f2 = c1660406Vj.LIZJ;
        float f3 = 2;
        if ((f2 / f3) + f > fFloatValue) {
            float f4 = c1660406Vj.LIZIZ;
            if (f4 - (f2 / f3) < fFloatValue2) {
                if (f - fFloatValue > fFloatValue2 - f4) {
                    c1660406Vj.LIZIZ = fFloatValue2 + (f2 / f3);
                } else {
                    c1660406Vj.LIZ = fFloatValue - (f2 / f3);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        C1660406Vj c1660406Vj = (C1660406Vj) aLambdaS940S0100000_3.l0;
        float f = c1660406Vj.LIZ;
        float f2 = c1660406Vj.LIZJ;
        float f3 = 2;
        if (f + (f2 / f3) > fFloatValue && c1660406Vj.LIZIZ - (f2 / f3) < fFloatValue2) {
            c1660406Vj.LIZIZ = fFloatValue2 + (f2 / f3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        ((MicRoomAnchorFollowEnhance) aLambdaS940S0100000_3.l0).getClass();
        int iLIZ = MicRoomAnchorFollowEnhance.LIZ(iIntValue, -1);
        TextView textView = ((MicRoomAnchorFollowEnhance) aLambdaS940S0100000_3.l0).LJFF;
        if (textView != null) {
            textView.setTextColor(iLIZ);
        }
        C1687906cU.LIZ(((MicRoomAnchorFollowEnhance) aLambdaS940S0100000_3.l0).LJIIIIZZ, iLIZ);
        float f = (iIntValue * 1.0f) / 100;
        ImageView imageView = ((MicRoomAnchorFollowEnhance) aLambdaS940S0100000_3.l0).LJI;
        if (imageView != null) {
            imageView.setImageAlpha((int) (f * 255));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMessage ");
        sb.append((String) obj2);
        sb.append(" -> ");
        sb.append(bool);
        sb.append(' ');
        C1EWE.LIZIZ(4, "LiveCloudGamePay", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            ((ObservableEmitter) aLambdaS940S0100000_3.l0).onNext(Unit.INSTANCE);
            ((ObservableEmitter) aLambdaS940S0100000_3.l0).onComplete();
        } else {
            ((ObservableEmitter) aLambdaS940S0100000_3.l0).onError(new Throwable("send message fail"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        VSSeekBarMarkRepelStack it = (VSSeekBarMarkRepelStack) obj;
        String type = (String) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(type, "type");
        Pair<String, List<C1827406yz>> pairLIZJ = it.LIZJ();
        if (pairLIZJ != null) {
            PlayerProgressBarWidget playerProgressBarWidget = (PlayerProgressBarWidget) aLambdaS940S0100000_3.l0;
            playerProgressBarWidget.xh().setMMarkList(pairLIZJ.getSecond());
            playerProgressBarWidget.xh().setNeedDrawProgress(!Intrinsics.areEqual("VS_ONLY_TA", pairLIZJ.getFirst()));
            playerProgressBarWidget.xh().setNeedDrawMarkPassedStyle(true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onProcessMarkChange,markItem:");
            sb.append(pairLIZJ.getFirst());
            sb.append(", size = ");
            sb.append(pairLIZJ.getSecond().size());
            ALogger.i("VSProgressBarWidget", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(type, "notify_change_type_push_delete")) {
                playerProgressBarWidget.Kh();
            }
        } else {
            ((PlayerProgressBarWidget) aLambdaS940S0100000_3.l0).xh().setNeedDrawProgress(true);
            ((PlayerProgressBarWidget) aLambdaS940S0100000_3.l0).xh().setMMarkList(CollectionsKt__CollectionsKt.emptyList());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS940S0100000_3 aLambdaS940S0100000_3, Object obj, Object obj2) {
        String prompt;
        int i;
        String str;
        CustomApiServerException customApiServerException = (CustomApiServerException) obj2;
        if (((Boolean) obj).booleanValue()) {
            ToolbarShakeMatchBehavior toolbarShakeMatchBehavior = (ToolbarShakeMatchBehavior) aLambdaS940S0100000_3.l0;
            boolean z = !toolbarShakeMatchBehavior.e;
            toolbarShakeMatchBehavior.e = z;
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.ENABLE_SHAKE_FAST_MATCH;
            Boolean boolValueOf = Boolean.valueOf(z);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
            ImageView imageView = ((ToolbarShakeMatchBehavior) aLambdaS940S0100000_3.l0).d;
            if (imageView != null) {
                UtilityKotlinExtentionsKt.LJIJI(imageView);
            }
            ((ToolbarShakeMatchBehavior) aLambdaS940S0100000_3.l0).LIZ();
            if (((ToolbarShakeMatchBehavior) aLambdaS940S0100000_3.l0).e) {
                i = R.string.__res_0x7f11af31;
            } else {
                i = R.string.__res_0x7f11af30;
            }
            ToastUtil.centerToast(i);
            ToolbarShakeMatchBehavior toolbarShakeMatchBehavior2 = (ToolbarShakeMatchBehavior) aLambdaS940S0100000_3.l0;
            boolean z2 = toolbarShakeMatchBehavior2.e;
            toolbarShakeMatchBehavior2.getClass();
            HashMap map = new HashMap();
            if (z2) {
                str = "on";
            } else {
                str = "off";
            }
            map.put("switch_status", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_guest_connection_shake_settings", map, Room.class, C274780Aj3.class);
        } else {
            if (customApiServerException == null || (prompt = customApiServerException.getPrompt()) == null) {
                prompt = "";
            }
            ToastUtil.centerToast(prompt);
        }
        ((ToolbarShakeMatchBehavior) aLambdaS940S0100000_3.l0).a = false;
        return Unit.INSTANCE;
    }
}
