package kotlin.jvm.internal;

import X.C04YG;
import X.C1422740n1B;
import X.C1431860nFt;
import X.C1435430nLe;
import X.C1440720nUB;
import X.C1440740nUD;
import X.C1443600nYp;
import X.C1456450ntY;
import X.C635680Opn;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.broadcast.api.model.StartLiveVisibilityUserList;
import com.bytedance.android.live.broadcast.api.model.VisibilityHistoryUser;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGameMsgFloatWindow;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGamePromoteView;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.api.StartLiveVisibilityApi;
import com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerDialog;
import com.bytedance.android.live.broadcast.preview.mock.LiveVisibilityRangeMockHelper;
import com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog;
import com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog;
import com.bytedance.android.live.broadcast.utils.PaidLiveBroadcastUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.composer.LiveComposerRepelHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public class ALambdaS131S0101000_30 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0101000_30(LiveComposerRepelHelper liveComposerRepelHelper, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = liveComposerRepelHelper;
        this.i1 = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        LiveGamePromoteView liveGamePromoteView = (LiveGamePromoteView) aLambdaS131S0101000_30.l0;
        liveGamePromoteView.u = false;
        liveGamePromoteView.LJ(aLambdaS131S0101000_30.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        LiveGamePromoteView liveGamePromoteView = (LiveGamePromoteView) aLambdaS131S0101000_30.l0;
        liveGamePromoteView.u = false;
        liveGamePromoteView.LJ(aLambdaS131S0101000_30.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        LiveGamePromoteView liveGamePromoteView = (LiveGamePromoteView) aLambdaS131S0101000_30.l0;
        liveGamePromoteView.u = false;
        liveGamePromoteView.LJ(aLambdaS131S0101000_30.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        LiveGamePromoteView liveGamePromoteView = (LiveGamePromoteView) aLambdaS131S0101000_30.l0;
        liveGamePromoteView.u = false;
        liveGamePromoteView.LJ(aLambdaS131S0101000_30.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        LiveGamePromoteView liveGamePromoteView = (LiveGamePromoteView) aLambdaS131S0101000_30.l0;
        liveGamePromoteView.u = false;
        liveGamePromoteView.LJ(aLambdaS131S0101000_30.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        RxBus.LIZJ().LIZ(new C1456450ntY(false, null, aLambdaS131S0101000_30.i1));
        if (Intrinsics.areEqual(((LiveGameMsgFloatWindow) aLambdaS131S0101000_30.l0).l, "snappedState")) {
            ((LiveGameMsgFloatWindow) aLambdaS131S0101000_30.l0).LJIJJ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        long roomId;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        ((LiveGamePromoteView) aLambdaS131S0101000_30.l0).LJ(aLambdaS131S0101000_30.i1);
        LiveGamePromoteView liveGamePromoteView = (LiveGamePromoteView) aLambdaS131S0101000_30.l0;
        liveGamePromoteView.u = false;
        C04YG c04yg = RoomContext.R9;
        Room room = liveGamePromoteView.a;
        if (room != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, roomId, 1);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtZk1 = roomContextLIZLLL.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.TRUE);
        }
        ((LiveGamePromoteView) aLambdaS131S0101000_30.l0).setItemPromoting(aLambdaS131S0101000_30.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        Disposable disposable = ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).showLimitFragmentDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        if (PaidLiveBroadcastUtils.LIZIZ()) {
            PreviewVisibilityContainerDialog previewVisibilityContainerDialog = (PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0;
            previewVisibilityContainerDialog.paidLiveVisibilityRange = aLambdaS131S0101000_30.i1;
            previewVisibilityContainerDialog.setPaidLiveStatus();
        } else {
            ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).invokePaidLiveCallback(aLambdaS131S0101000_30.i1);
            ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        InterfaceC1162204Zt<Integer> selectedStartLiveVisibility = ((AbsLiveVisibilityDialog) aLambdaS131S0101000_30.l0).getSelectedStartLiveVisibility();
        if (selectedStartLiveVisibility != null) {
            selectedStartLiveVisibility.setValue(Integer.valueOf(aLambdaS131S0101000_30.i1));
        }
        Disposable disposable = ((AbsLiveVisibilityDialog) aLambdaS131S0101000_30.l0).showLimitFragmentDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        ((AbsLiveVisibilityDialog) aLambdaS131S0101000_30.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        InterfaceC1162204Zt<Integer> selectedStartLiveVisibility = ((AbsLiveVisibilityDialog) aLambdaS131S0101000_30.l0).getSelectedStartLiveVisibility();
        if (selectedStartLiveVisibility != null) {
            selectedStartLiveVisibility.setValue(Integer.valueOf(aLambdaS131S0101000_30.i1));
        }
        Disposable disposable = ((AbsLiveVisibilityDialog) aLambdaS131S0101000_30.l0).showLimitFragmentDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        ((AbsLiveVisibilityDialog) aLambdaS131S0101000_30.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        InterfaceC1162204Zt<Integer> selectedStartLiveVisibility = ((AbsStreamAllowlistDialog) aLambdaS131S0101000_30.l0).getSelectedStartLiveVisibility();
        if (selectedStartLiveVisibility != null) {
            selectedStartLiveVisibility.setValue(Integer.valueOf(aLambdaS131S0101000_30.i1));
        }
        Disposable disposable = ((AbsStreamAllowlistDialog) aLambdaS131S0101000_30.l0).showLimitFragmentDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        ((AbsStreamAllowlistDialog) aLambdaS131S0101000_30.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        InterfaceC1162204Zt<Integer> selectedStartLiveVisibility = ((AbsStreamAllowlistDialog) aLambdaS131S0101000_30.l0).getSelectedStartLiveVisibility();
        if (selectedStartLiveVisibility != null) {
            selectedStartLiveVisibility.setValue(Integer.valueOf(aLambdaS131S0101000_30.i1));
        }
        Disposable disposable = ((AbsStreamAllowlistDialog) aLambdaS131S0101000_30.l0).showLimitFragmentDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        ((AbsStreamAllowlistDialog) aLambdaS131S0101000_30.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (((List) aLambdaS131S0101000_30.l0).size() <= aLambdaS131S0101000_30.i1) {
            return new LinearLayout.LayoutParams(iIntValue / ((List) aLambdaS131S0101000_30.l0).size(), -1);
        }
        return new LinearLayout.LayoutParams((int) (iIntValue / (aLambdaS131S0101000_30.i1 - 0.5f)), -1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        Disposable disposable = ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).showLimitFragmentDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        if (PaidLiveBroadcastUtils.LIZIZ()) {
            PreviewVisibilityContainerDialog previewVisibilityContainerDialog = (PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0;
            previewVisibilityContainerDialog.paidLiveVisibilityRange = aLambdaS131S0101000_30.i1;
            previewVisibilityContainerDialog.setPaidLiveStatus();
        } else {
            ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).invokePaidLiveCallback(aLambdaS131S0101000_30.i1);
            ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        LiveComposerRepelHelper liveComposerRepelHelper = (LiveComposerRepelHelper) aLambdaS131S0101000_30.l0;
        ((HashMap) liveComposerRepelHelper.LIZJ).put(C1431860nFt.LJIIIIZZ, Integer.valueOf(liveComposerRepelHelper.LJI));
        ((LiveComposerRepelHelper) aLambdaS131S0101000_30.l0).LJI = 0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SMALL_ITEM_BEAUTY stats: ");
        sb.append(aLambdaS131S0101000_30.i1);
        ALogger.e("LiveComposerRepelHelper", StringBuilderCache.release(sb));
        C1435430nLe.LIZJ(((LiveComposerRepelHelper) aLambdaS131S0101000_30.l0).LIZ).refresh(false, "LiveComposerRepelHelper_postChangeBeauty");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl1;
        StartLiveViewModel startLiveViewModel;
        InterfaceC1162204Zt<C1440740nUD> interfaceC1162204ZtDl1;
        C1440740nUD value;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl12;
        if (aLambdaS131S0101000_30.i1 != 999) {
            ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).cancelPaidLiveStatus();
            if (C635680Opn.LIZ().booleanValue() && 3 == aLambdaS131S0101000_30.i1 && (startLiveViewModel = ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).startLiveViewModel) != null && (interfaceC1162204ZtDl1 = startLiveViewModel.dl1()) != null && (value = interfaceC1162204ZtDl1.getValue()) != null && value.LIZ == 1) {
                StartLiveViewModel startLiveViewModel2 = ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).startLiveViewModel;
                if (startLiveViewModel2 != null && (interfaceC1162204ZtRl12 = startLiveViewModel2.Rl1()) != null) {
                    interfaceC1162204ZtRl12.setValue(15);
                }
            } else {
                StartLiveViewModel startLiveViewModel3 = ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).startLiveViewModel;
                if (startLiveViewModel3 != null && (interfaceC1162204ZtRl1 = startLiveViewModel3.Rl1()) != null) {
                    interfaceC1162204ZtRl1.setValue(Integer.valueOf(aLambdaS131S0101000_30.i1));
                }
            }
        }
        Disposable disposable = ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).showLimitFragmentDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl1;
        StartLiveViewModel startLiveViewModel;
        InterfaceC1162204Zt<C1440740nUD> interfaceC1162204ZtDl1;
        C1440740nUD value;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl12;
        if (aLambdaS131S0101000_30.i1 != 999) {
            ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).cancelPaidLiveStatus();
            if (C635680Opn.LIZ().booleanValue() && 3 == aLambdaS131S0101000_30.i1 && (startLiveViewModel = ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).startLiveViewModel) != null && (interfaceC1162204ZtDl1 = startLiveViewModel.dl1()) != null && (value = interfaceC1162204ZtDl1.getValue()) != null && value.LIZ == 1) {
                StartLiveViewModel startLiveViewModel2 = ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).startLiveViewModel;
                if (startLiveViewModel2 != null && (interfaceC1162204ZtRl12 = startLiveViewModel2.Rl1()) != null) {
                    interfaceC1162204ZtRl12.setValue(15);
                }
            } else {
                StartLiveViewModel startLiveViewModel3 = ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).startLiveViewModel;
                if (startLiveViewModel3 != null && (interfaceC1162204ZtRl1 = startLiveViewModel3.Rl1()) != null) {
                    interfaceC1162204ZtRl1.setValue(Integer.valueOf(aLambdaS131S0101000_30.i1));
                }
            }
        }
        Disposable disposable = ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).showLimitFragmentDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        ((PreviewVisibilityContainerDialog) aLambdaS131S0101000_30.l0).dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS131S0101000_30 aLambdaS131S0101000_30, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE.statusCode == 0) {
            List<VisibilityHistoryUser> list = ((StartLiveVisibilityUserList) c941030aUE.data).a;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (VisibilityHistoryUser visibilityHistoryUser : list) {
                arrayList.add(Boolean.valueOf(((ArrayList) LiveVisibilityRangeMockHelper.LIZ).add(Long.valueOf(visibilityHistoryUser.a))));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("获取可见性范围列表成功，类型为");
            C1440720nUB c1440720nUB = StartLiveVisibilityApi.LIZ;
            int i = aLambdaS131S0101000_30.i1;
            c1440720nUB.getClass();
            sb.append(C1440720nUB.LIZ(i));
            sb.append("，数据有");
            sb.append(((ArrayList) LiveVisibilityRangeMockHelper.LIZ).size());
            sb.append((char) 20010);
            C1422740n1B.LIZJ(StringBuilderCache.release(sb));
            ((Function0) aLambdaS131S0101000_30.l0).invoke();
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("获取列表异常，错误信息: ");
            sb2.append(c941030aUE.error.message);
            C1422740n1B.LIZJ(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0101000_30(int i, PreviewVisibilityContainerDialog previewVisibilityContainerDialog, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = previewVisibilityContainerDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0101000_30(int i, LiveGameMsgFloatWindow liveGameMsgFloatWindow, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = liveGameMsgFloatWindow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS131S0101000_30(int i, int i2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.i1 = i;
        this.l0 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0101000_30(AbsStreamAllowlistDialog absStreamAllowlistDialog, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = absStreamAllowlistDialog;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0101000_30(PreviewVisibilityContainerDialog previewVisibilityContainerDialog, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = previewVisibilityContainerDialog;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0101000_30(AbsLiveVisibilityDialog absLiveVisibilityDialog, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = absLiveVisibilityDialog;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS131S0101000_30(List list, List<C1443600nYp> list2, int i) {
        super(1);
        this.$t = i;
        this.l0 = list;
        this.i1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0101000_30(LiveGamePromoteView liveGamePromoteView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = liveGamePromoteView;
        this.i1 = i;
    }
}
