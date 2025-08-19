package kotlin.jvm.internal;

import X.AbstractC1587520rIx;
import X.C06QV;
import X.C07RS;
import X.C1148504Um;
import X.C12M5;
import X.C1428350nAE;
import X.C1430760nE7;
import X.C1441540nVV;
import X.C1442240nWd;
import X.C1443900nZJ;
import X.C1458230nwQ;
import X.C1463590o54;
import X.C1465310o7q;
import X.C1465830o8g;
import X.C1468340oCj;
import X.C1470080oFX;
import X.C1473370oKq;
import X.C1476950oQc;
import X.C1487910oiI;
import X.C1488010oiS;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C2359291HGy;
import X.C268420AXd;
import X.C279740Ar3;
import X.C289910BHu;
import X.C302980BnR;
import X.C828130WTw;
import X.C849740XEz;
import X.C920310Zwo;
import X.C941030aUE;
import X.C944660aa5;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.Spannable;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.LivePrivilegeSettingApi;
import com.bytedance.android.live.broadcast.api.model.PermissionResult;
import com.bytedance.android.live.broadcast.api.model.PreCreateInfoResponse;
import com.bytedance.android.live.broadcast.api.model.ScreenChatSettingGetResponse;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.msgwindow.GameMsgRecyclerView;
import com.bytedance.android.live.broadcast.model.PreInitState;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.setting.PublishFullRecordToProfileSettingItem;
import com.bytedance.android.live.broadcast.viewmodel.PreInitFragmentContext;
import com.bytedance.android.live.broadcastgame.AudienceInteractPlayBehavior;
import com.bytedance.android.live.broadcastgame.opengame.network.AudienceGameNetApi;
import com.bytedance.android.live.broadcastgame.opengame.network.EntranceVisibleResponseV2;
import com.bytedance.android.live.broadcastgame.openplatform.miniapp.card.IntroduceCardWidget;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.LiveTextView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.LiveAnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappcommon.api.response.GetShelfInfoResponse;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.announcement.AnnouncementViewModel;
import com.bytedance.android.livesdk.chatroom.ui.setting.ECReplaySettingItem;
import com.bytedance.android.livesdk.chatroom.viewmodule.AudienceStickerWrapperWidget;
import com.bytedance.android.livesdk.chatroom.widget.DecorationView;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.roomintro.v2.RoomIntroDataSource;
import com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog;
import com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialogV2;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.message.model.AudienceEntranceInfo;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public class ALambdaS99S0110000_30 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0110000_30(C1487910oiI c1487910oiI, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1487910oiI;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0110000_30(PublishFullRecordToProfileSettingItem publishFullRecordToProfileSettingItem, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = publishFullRecordToProfileSettingItem;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS99S0110000_30(IntroduceCardWidget introduceCardWidget, IntroduceCardWidget<C828130WTw> introduceCardWidget2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = introduceCardWidget;
        this.z1 = introduceCardWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0110000_30(ECReplaySettingItem eCReplaySettingItem, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCReplaySettingItem;
        this.z1 = z;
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
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        ((C1443900nZJ) aLambdaS99S0110000_30.l0).LJIIIIZZ(0, aLambdaS99S0110000_30.z1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        ((AnnouncementViewModel) aLambdaS99S0110000_30.l0).gl1((AnnouncementInfo) ((C1430760nE7) obj).data, aLambdaS99S0110000_30.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        C1476950oQc addTask = (C1476950oQc) obj;
        Intrinsics.checkNotNullParameter(addTask, "$this$addTask");
        ((IntroduceCardWidget) aLambdaS99S0110000_30.l0).LIZJ(new ALambdaS142S0110000_30(aLambdaS99S0110000_30.z1, addTask, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        String strLIZIZ;
        Throwable th = (Throwable) obj;
        if (th == null || (strLIZIZ = C1428350nAE.LIZIZ(th)) == null) {
            strLIZIZ = "网络异常，请稍后再试";
        }
        ToastUtil.centerToast(strLIZIZ);
        C849740XEz c849740XEzListAdapter = ((C1443900nZJ) aLambdaS99S0110000_30.l0).s.listAdapter();
        int iLIZ = 1;
        if (c849740XEzListAdapter != null) {
            C1443900nZJ c1443900nZJ = (C1443900nZJ) aLambdaS99S0110000_30.l0;
            boolean z = !aLambdaS99S0110000_30.z1;
            C07RS.LIZIZ(c849740XEzListAdapter, c1443900nZJ, z);
            c1443900nZJ.r.l = z;
        }
        C1443900nZJ c1443900nZJ2 = (C1443900nZJ) aLambdaS99S0110000_30.l0;
        if (th != null) {
            iLIZ = C1428350nAE.LIZ(th);
        }
        c1443900nZJ2.LJIIIIZZ(iLIZ, aLambdaS99S0110000_30.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        C1463590o54 setting = (C1463590o54) obj;
        Intrinsics.checkNotNullParameter(setting, "setting");
        boolean z = setting.b;
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PLAY_AUTO_PUBLISH;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.setPublicSwitch(z);
        if (z) {
            if (z != ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.getReplaySwitch()) {
                ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).LJI(aLambdaS99S0110000_30.z1);
            }
            PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_GEN_PLAY_OPEN;
            Boolean boolValueOf2 = Boolean.valueOf(setting.a);
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, boolValueOf2);
            ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.setReplayCheckedWithoutBroadcast(setting.a);
        } else {
            PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_PLAY_AUTO_SYNC_TO_XT;
            Boolean bool = Boolean.FALSE;
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, bool);
        }
        ECReplaySettingItem eCReplaySettingItem = (ECReplaySettingItem) aLambdaS99S0110000_30.l0;
        boolean z2 = aLambdaS99S0110000_30.z1;
        eCReplaySettingItem.getClass();
        ECReplaySettingItem.LJ(z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        C1463590o54 setting = (C1463590o54) obj;
        Intrinsics.checkNotNullParameter(setting, "setting");
        boolean z = setting.e;
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_REPLAY_PRODUCT_EXPOSIT_SWITCH_ENABLE;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.setSupportSwitch(z);
        if (z) {
            if (z != ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.getReplaySwitch()) {
                ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).LJI(aLambdaS99S0110000_30.z1);
            }
            PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_GEN_PLAY_OPEN;
            Boolean boolValueOf2 = Boolean.valueOf(setting.a);
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, boolValueOf2);
            ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.setReplayCheckedWithoutBroadcast(setting.a);
        }
        ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).LJFF(aLambdaS99S0110000_30.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        ImageView imageView;
        if (aLambdaS99S0110000_30.z1) {
            ((AudienceStickerWrapperWidget) aLambdaS99S0110000_30.l0).zh(false);
        } else {
            ((AudienceStickerWrapperWidget) aLambdaS99S0110000_30.l0).xh(false);
        }
        AudienceStickerWrapperWidget audienceStickerWrapperWidget = (AudienceStickerWrapperWidget) aLambdaS99S0110000_30.l0;
        boolean z = aLambdaS99S0110000_30.z1;
        Iterator it = ((ArrayList) audienceStickerWrapperWidget.e).iterator();
        DecorationView decorationView = null;
        while (it.hasNext()) {
            DecorationView decorationView2 = (DecorationView) it.next();
            if (decorationView2.getRoomDecoration().isTextSticker() == z) {
                decorationView = decorationView2;
            }
        }
        if (decorationView != null && (imageView = decorationView.n) != null) {
            UtilityKotlinExtentionsKt.LJIJI(imageView);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        Integer numLJIIIZ = ((C268420AXd) c941030aUE.data).LJIIIZ();
        if (numLJIIIZ != null && numLJIIIZ.intValue() == 0) {
            if (aLambdaS99S0110000_30.z1) {
                ((RoomIntroDialog) aLambdaS99S0110000_30.l0).logUpdate();
                UIToastUtil.showTextToast$default(UIToastUtil.LIZ, (Context) ((RoomIntroDialog) aLambdaS99S0110000_30.l0).getActivity(), R.string.__res_0x7f11a489, 0, true, false, 16, (Object) null);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update room_intro succeed with switch ");
            sb.append(aLambdaS99S0110000_30.z1);
            ALogger.i("com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog", StringBuilderCache.release(sb));
        } else {
            UIToastUtil uIToastUtil = UIToastUtil.LIZ;
            FragmentActivity activity = ((RoomIntroDialog) aLambdaS99S0110000_30.l0).getActivity();
            String strLIZJ = ((C268420AXd) c941030aUE.data).LIZJ();
            if (strLIZJ == null) {
                strLIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11b1c7);
            }
            Intrinsics.checkNotNull(strLIZJ);
            UIToastUtil.showTextToast$default(uIToastUtil, (Context) activity, strLIZJ, 0, true, false, 16, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        Integer numLJIIIZ;
        C941030aUE c941030aUE = (C941030aUE) obj;
        C268420AXd c268420AXd = (C268420AXd) c941030aUE.data;
        if (c268420AXd != null && (numLJIIIZ = c268420AXd.LJIIIZ()) != null && numLJIIIZ.intValue() != 0) {
            UIToastUtil uIToastUtil = UIToastUtil.LIZ;
            ActivityUtil.LIZ.getClass();
            Activity activityLIZLLL = ActivityUtil.LIZLLL();
            String strLIZJ = ((C268420AXd) c941030aUE.data).LIZJ();
            if (strLIZJ == null) {
                strLIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11b1c7);
            }
            Intrinsics.checkNotNull(strLIZJ);
            UIToastUtil.showTextToast$default(uIToastUtil, (Context) activityLIZLLL, strLIZJ, 0, true, false, 16, (Object) null);
        } else {
            if (aLambdaS99S0110000_30.z1) {
                ((RoomIntroDialog) aLambdaS99S0110000_30.l0).logUpdate();
                UIToastUtil uIToastUtil2 = UIToastUtil.LIZ;
                ActivityUtil.LIZ.getClass();
                UIToastUtil.showTextToast$default(uIToastUtil2, (Context) ActivityUtil.LIZLLL(), R.string.__res_0x7f11a489, 0, true, false, 16, (Object) null);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update room_intro succeed with switch ");
            sb.append(aLambdaS99S0110000_30.z1);
            ALogger.i("com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        boolean z;
        InterfaceC1162704Zy<PreCreateInfoResponse> interfaceC1162704ZyJl1;
        PreCreateInfoResponse value;
        C12M5 c12m5 = (C12M5) obj;
        ((PreInitFragmentContext) aLambdaS99S0110000_30.l0).kl1().setValue(PreInitState.COMPLETE);
        InterfaceC1162304Zu interfaceC1162304ZuJl1 = ((PreInitFragmentContext) aLambdaS99S0110000_30.l0).jl1();
        if (interfaceC1162304ZuJl1 != null) {
            DATA data = c12m5.LIZJ;
            Intrinsics.checkNotNullExpressionValue(data, "data");
            interfaceC1162304ZuJl1.setValue(data);
        }
        if (aLambdaS99S0110000_30.z1) {
            PreviewWidgetContext previewWidgetContext = ((PreInitFragmentContext) aLambdaS99S0110000_30.l0).g;
            if (previewWidgetContext != null && (interfaceC1162704ZyJl1 = previewWidgetContext.jl1()) != null) {
                InterfaceC1162204Zt<PreCreateInfoResponse> interfaceC1162204ZtJl1 = ((PreInitFragmentContext) aLambdaS99S0110000_30.l0).jl1();
                if (interfaceC1162204ZtJl1 != null) {
                    value = interfaceC1162204ZtJl1.getValue();
                } else {
                    value = null;
                }
                interfaceC1162704ZyJl1.setValue(value);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("force set preRoomCreateInfo:");
            if (((PreInitFragmentContext) aLambdaS99S0110000_30.l0).g == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            ALogger.d("PreInitFragmentContext", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        boolean z;
        InterfaceC1162704Zy<PreCreateInfoResponse> interfaceC1162704ZyJl1;
        PreCreateInfoResponse value;
        C941030aUE c941030aUE = (C941030aUE) obj;
        ((PreInitFragmentContext) aLambdaS99S0110000_30.l0).kl1().setValue(PreInitState.COMPLETE);
        InterfaceC1162304Zu interfaceC1162304ZuJl1 = ((PreInitFragmentContext) aLambdaS99S0110000_30.l0).jl1();
        if (interfaceC1162304ZuJl1 != null) {
            T data = c941030aUE.data;
            Intrinsics.checkNotNullExpressionValue(data, "data");
            interfaceC1162304ZuJl1.setValue(data);
        }
        if (aLambdaS99S0110000_30.z1) {
            PreviewWidgetContext previewWidgetContext = ((PreInitFragmentContext) aLambdaS99S0110000_30.l0).g;
            if (previewWidgetContext != null && (interfaceC1162704ZyJl1 = previewWidgetContext.jl1()) != null) {
                InterfaceC1162204Zt<PreCreateInfoResponse> interfaceC1162204ZtJl1 = ((PreInitFragmentContext) aLambdaS99S0110000_30.l0).jl1();
                if (interfaceC1162204ZtJl1 != null) {
                    value = interfaceC1162204ZtJl1.getValue();
                } else {
                    value = null;
                }
                interfaceC1162704ZyJl1.setValue(value);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("force set preRoomCreateInfo:");
            if (((PreInitFragmentContext) aLambdaS99S0110000_30.l0).g == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            ALogger.d("PreInitFragmentContext", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        GetShelfInfoResponse response = (GetShelfInfoResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ShelfInfo shelfInfo = response.a;
        if (shelfInfo != null) {
            if (shelfInfo.d == 0) {
                C1473370oKq.LIZIZ(PerformanceScene.SHELF_REQUEST).LJIILJJIL();
            } else if (shelfInfo.e != 3) {
                if (!aLambdaS99S0110000_30.z1) {
                    C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.SHELF_REQUEST);
                    c1470080oFXLIZIZ.LIZIZ();
                    synchronized (c1470080oFXLIZIZ) {
                        c1470080oFXLIZIZ.LIZJ.putInt("anchor_request_source", 2);
                    }
                }
                AnchorShelfContextService.onModifyShelfSuccess$default((LiveAnchorShelfContextService) aLambdaS99S0110000_30.l0, shelfInfo, null, false, 6, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        ((C1487910oiI) aLambdaS99S0110000_30.l0).e.clear();
        ((C1487910oiI) aLambdaS99S0110000_30.l0).e.addAll((List) obj);
        C1458230nwQ c1458230nwQ = ((C1487910oiI) aLambdaS99S0110000_30.l0).f;
        if (c1458230nwQ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listAdapter");
            c1458230nwQ = null;
        }
        c1458230nwQ.notifyDataSetChanged();
        C1487910oiI c1487910oiI = (C1487910oiI) aLambdaS99S0110000_30.l0;
        boolean z = aLambdaS99S0110000_30.z1;
        LiveTextView liveTextView = c1487910oiI.d;
        AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) CollectionsKt___CollectionsKt.lastOrNull((List) c1487910oiI.e);
        if (abstractC1587520rIx != null) {
            liveTextView.setGravity(19);
            liveTextView.setTextColor(-1);
            liveTextView.getLayoutParams().height = -2;
            liveTextView.setPadding(UtilityKotlinExtentionsKt.LJIIJ(10), UtilityKotlinExtentionsKt.LJIIJ(8), UtilityKotlinExtentionsKt.LJIIJ(10), UtilityKotlinExtentionsKt.LJIIJ(8));
            Spannable spannableLJIILJJIL = abstractC1587520rIx.LJIILJJIL();
            Intrinsics.checkNotNullExpressionValue(spannableLJIILJJIL, "getGameSpannable(...)");
            T t2 = abstractC1587520rIx.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(t2, "getMessage(...)");
            GameMsgRecyclerView.Companion.LIZ(liveTextView, spannableLJIILJJIL, t2);
        } else {
            if (z) {
                liveTextView.setText(R.string.__res_0x7f1197f6);
            } else {
                liveTextView.setText(R.string.__res_0x7f1197f5);
            }
            liveTextView.setGravity(17);
            liveTextView.getLayoutParams().height = UtilityKotlinExtentionsKt.LJIIJ(24);
            liveTextView.setPadding(0, 0, 0, 0);
            liveTextView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061f66));
        }
        final C1487910oiI c1487910oiI2 = (C1487910oiI) aLambdaS99S0110000_30.l0;
        final GameMsgRecyclerView gameMsgRecyclerView = c1487910oiI2.c;
        TimonTransmit.android_view_View_post(gameMsgRecyclerView, new Runnable() { // from class: X.0oiK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1458230nwQ c1458230nwQ2 = null;
                if (gameMsgRecyclerView.canScrollVertically(1)) {
                    GameMsgRecyclerView gameMsgRecyclerView2 = gameMsgRecyclerView;
                    C1458230nwQ c1458230nwQ3 = c1487910oiI2.f;
                    if (c1458230nwQ3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("listAdapter");
                    } else {
                        c1458230nwQ2 = c1458230nwQ3;
                    }
                    gameMsgRecyclerView2.smoothScrollToPosition(c1458230nwQ2.getItemCount() - 1);
                    return;
                }
                GameMsgRecyclerView gameMsgRecyclerView3 = gameMsgRecyclerView;
                C1458230nwQ c1458230nwQ4 = c1487910oiI2.f;
                if (c1458230nwQ4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listAdapter");
                } else {
                    c1458230nwQ2 = c1458230nwQ4;
                }
                gameMsgRecyclerView3.scrollToPosition(c1458230nwQ2.getItemCount() - 1);
            }
        });
        C1487910oiI c1487910oiI3 = (C1487910oiI) aLambdaS99S0110000_30.l0;
        C1487910oiI.h2(c1487910oiI3, false, 0, c1487910oiI3.e.size(), 6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1463590o54 setting = (C1463590o54) obj;
        Intrinsics.checkNotNullParameter(setting, "setting");
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PLAY_AUTO_PUBLISH;
        Boolean boolValueOf = Boolean.valueOf(setting.b);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        if (setting.b) {
            PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_GEN_PLAY_OPEN;
            Boolean boolValueOf2 = Boolean.valueOf(setting.a);
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, boolValueOf2);
            PreviewDataContext.c.getClass();
            StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
            if (startLiveViewModel != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) startLiveViewModel.q4.LIZ(startLiveViewModel, StartLiveViewModel.B4[90])) != null) {
                interfaceC1162304Zu.setValue(Boolean.valueOf(setting.a));
            }
        } else {
            PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_PLAY_AUTO_SYNC_TO_XT;
            Boolean bool = Boolean.FALSE;
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, bool);
        }
        if (C1441540nVV.LIZ().booleanValue()) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            HashMap map = new HashMap();
            map.put("action_type", C279740Ar3.LIZIZ(aLambdaS99S0110000_30.z1));
            map.put("event_page", "live_take_page");
            map.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            iLiveLoggerLIZLLL.sendLog("livesdk_live_replay_is_auto_publish", map, new Object[0]);
        }
        ((PublishFullRecordToProfileSettingItem) aLambdaS99S0110000_30.l0).r.refreshSettingItems();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        AnnouncementInfo value;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        AnnouncementInfo value2 = ((AnnouncementViewModel) aLambdaS99S0110000_30.l0).f6226m.getValue();
        if (value2 != null) {
            value2.switchStatus = Boolean.valueOf(aLambdaS99S0110000_30.z1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("server check announce switch status : ");
        sb.append(((AnnouncementApi.ResponseWithMsg) c1430760nE7.data).getMessage());
        ALogger.d("announcement", StringBuilderCache.release(sb));
        ((AnnouncementViewModel) aLambdaS99S0110000_30.l0).s.postValue(new C1488010oiS(((AnnouncementApi.ResponseWithMsg) c1430760nE7.data).getMessage()));
        NextLiveData<Boolean> nextLiveData = ((AnnouncementViewModel) aLambdaS99S0110000_30.l0).f6227t;
        Boolean bool = Boolean.TRUE;
        nextLiveData.postValue(bool);
        if (Intrinsics.areEqual(((AnnouncementViewModel) aLambdaS99S0110000_30.l0).e, "live_more") && !aLambdaS99S0110000_30.z1 && (value = ((AnnouncementViewModel) aLambdaS99S0110000_30.l0).f6226m.getValue()) != null && Intrinsics.areEqual(value.isHighlightOn, bool)) {
            ToastUtil.centerToast(R.string.__res_0x7f118e1e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        C1463590o54 it = (C1463590o54) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GEN_PLAY_OPEN;
        Boolean boolValueOf = Boolean.valueOf(it.a);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.setReplaySwitch(it.a);
        if (!it.a) {
            if (((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.getSupportSwitch() != it.e) {
                ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).LJFF(aLambdaS99S0110000_30.z1);
            }
            if (((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.getPublicSwitch() != it.b) {
                ECReplaySettingItem eCReplaySettingItem = (ECReplaySettingItem) aLambdaS99S0110000_30.l0;
                boolean z = aLambdaS99S0110000_30.z1;
                eCReplaySettingItem.getClass();
                ECReplaySettingItem.LJ(z);
            }
            ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.setPublishCheckedWithoutBroadcast(it.b);
            ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.setSupportCheckedWithoutBroadcast(it.e);
            PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_PLAY_AUTO_PUBLISH;
            Boolean boolValueOf2 = Boolean.valueOf(it.b);
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, boolValueOf2);
            PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_PLAY_AUTO_SYNC_TO_XT;
            Boolean boolValueOf3 = Boolean.valueOf(it.c);
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, boolValueOf3);
            PluginProperty<Boolean> pluginProperty4 = LivePluginProperties.LIVE_COMMERCE_REPLAY_SWITCH_ENABLE;
            Boolean boolValueOf4 = Boolean.valueOf(it.d);
            pluginProperty4.getClass();
            C289910BHu.LJ(pluginProperty4, boolValueOf4);
            PluginProperty<Boolean> pluginProperty5 = LivePluginProperties.LIVE_REPLAY_PRODUCT_EXPOSIT_SWITCH_ENABLE;
            Boolean boolValueOf5 = Boolean.valueOf(it.e);
            pluginProperty5.getClass();
            C289910BHu.LJ(pluginProperty5, boolValueOf5);
        }
        PluginProperty<Boolean> pluginProperty6 = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_IS_OPEN;
        Boolean boolValueOf6 = Boolean.valueOf(it.f);
        pluginProperty6.getClass();
        C289910BHu.LJ(pluginProperty6, boolValueOf6);
        ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.setRealTimePlaybackSwitch(it.f);
        ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).LJI(aLambdaS99S0110000_30.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        C1463590o54 it = (C1463590o54) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.setReplaySwitch(aLambdaS99S0110000_30.z1);
        if (((ECReplaySettingItem) aLambdaS99S0110000_30.l0).r != null && aLambdaS99S0110000_30.z1) {
            ToastUtil.centerToast(R.string.__res_0x7f11a388);
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GEN_PLAY_OPEN;
        Boolean boolValueOf = Boolean.valueOf(it.a);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.setReplaySwitch(it.a);
        if (!it.a) {
            if (((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.getSupportSwitch() != it.e) {
                ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).LJFF(aLambdaS99S0110000_30.z1);
            }
            if (((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.getPublicSwitch() != it.b) {
                ECReplaySettingItem eCReplaySettingItem = (ECReplaySettingItem) aLambdaS99S0110000_30.l0;
                boolean z = aLambdaS99S0110000_30.z1;
                eCReplaySettingItem.getClass();
                ECReplaySettingItem.LJ(z);
            }
            ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.setPublishCheckedWithoutBroadcast(it.b);
            ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.setSupportCheckedWithoutBroadcast(it.e);
            PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_PLAY_AUTO_PUBLISH;
            Boolean boolValueOf2 = Boolean.valueOf(it.b);
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, boolValueOf2);
            PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_PLAY_AUTO_SYNC_TO_XT;
            Boolean boolValueOf3 = Boolean.valueOf(it.c);
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, boolValueOf3);
            PluginProperty<Boolean> pluginProperty4 = LivePluginProperties.LIVE_COMMERCE_REPLAY_SWITCH_ENABLE;
            Boolean boolValueOf4 = Boolean.valueOf(it.d);
            pluginProperty4.getClass();
            C289910BHu.LJ(pluginProperty4, boolValueOf4);
            PluginProperty<Boolean> pluginProperty5 = LivePluginProperties.LIVE_REPLAY_PRODUCT_EXPOSIT_SWITCH_ENABLE;
            Boolean boolValueOf5 = Boolean.valueOf(it.e);
            pluginProperty5.getClass();
            C289910BHu.LJ(pluginProperty5, boolValueOf5);
        }
        PluginProperty<Boolean> pluginProperty6 = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_IS_OPEN;
        Boolean boolValueOf6 = Boolean.valueOf(it.f);
        pluginProperty6.getClass();
        C289910BHu.LJ(pluginProperty6, boolValueOf6);
        ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).f6366t.setRealTimePlaybackSwitch(it.f);
        ((ECReplaySettingItem) aLambdaS99S0110000_30.l0).LJI(aLambdaS99S0110000_30.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        long roomId;
        AudienceEntranceInfo it = (AudienceEntranceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = it.q;
        if (i == 1) {
            C1465830o8g c1465830o8gLIZ = C1468340oCj.LIZ(it, aLambdaS99S0110000_30.z1 ? 1 : 0);
            if (c1465830o8gLIZ != null) {
                Observable observableJust = Observable.just(c1465830o8gLIZ);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
                return observableJust;
            }
        } else if (i == 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("name: ");
            sb.append(it.e);
            sb.append(", visible type: ");
            sb.append(it.q);
            Observable observableError = Observable.error(new Exception(StringBuilderCache.release(sb)));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(throwable)");
            return observableError;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request entrance visible v2, entranceExtra: ");
        sb2.append(it.o);
        sb2.append(", extra: ");
        sb2.append(it.s);
        C1465310o7q.LJFF("MagicBoxBehaviorV2", StringBuilderCache.release(sb2));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        AudienceGameNetApi audienceGameNetApi = (AudienceGameNetApi) LiveClient.get().getService(AudienceGameNetApi.class);
        Room room = ((AudienceInteractPlayBehavior) aLambdaS99S0110000_30.l0).c;
        if (room != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        String str = it.f6878t;
        if (str == null) {
            str = "";
        }
        Observable<C12M5<EntranceVisibleResponseV2>> entranceVisibleV2 = audienceGameNetApi.getEntranceVisibleV2(roomId, str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return entranceVisibleV2.compose(new C945080aal()).map(new AFunctionS463S0100000_30((Function1) new ALambdaS7S0110100_30(aLambdaS99S0110000_30.z1, (AudienceInteractPlayBehavior) aLambdaS99S0110000_30.l0, jElapsedRealtime, 0), 8)).doOnError(new AConsumerS117S0100000_30((Function1) new ALambdaS56S0100100_30((AudienceInteractPlayBehavior) aLambdaS99S0110000_30.l0, jElapsedRealtime, 13), 227));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        PropertyOwner propertyOwner;
        C1442240nWd c1442240nWd;
        C1442240nWd c1442240nWd2;
        Function1<C1442240nWd, Unit> function1;
        C920310Zwo c920310Zwo;
        Function1<Boolean, Unit> function12;
        C941030aUE c941030aUE = (C941030aUE) obj;
        Integer numLJIIIZ = ((C268420AXd) c941030aUE.data).LJIIIZ();
        if (numLJIIIZ != null && numLJIIIZ.intValue() == 0) {
            if (aLambdaS99S0110000_30.z1) {
                UIToastUtil.showTextToast$default(UIToastUtil.LIZ, (Context) ((RoomIntroDialogV2) aLambdaS99S0110000_30.l0).getActivity(), R.string.__res_0x7f11a489, 0, true, false, 16, (Object) null);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update room_intro succeed with switch ");
            sb.append(aLambdaS99S0110000_30.z1);
            ALogger.i("RoomIntroDialogV2", StringBuilderCache.release(sb));
        } else {
            UIToastUtil uIToastUtil = UIToastUtil.LIZ;
            FragmentActivity activity = ((RoomIntroDialogV2) aLambdaS99S0110000_30.l0).getActivity();
            String strLIZJ = ((C268420AXd) c941030aUE.data).LIZJ();
            if (strLIZJ == null) {
                strLIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11b1c7);
            }
            Intrinsics.checkNotNull(strLIZJ);
            UIToastUtil.showTextToast$default(uIToastUtil, (Context) activity, strLIZJ, 0, true, false, 16, (Object) null);
        }
        if (((RoomIntroDialogV2) aLambdaS99S0110000_30.l0).isRespSuccess(((C268420AXd) c941030aUE.data).LJIIIZ())) {
            RoomIntroDataSource roomIntroDataSource = ((RoomIntroDialogV2) aLambdaS99S0110000_30.l0).dataSource;
            if (roomIntroDataSource != null) {
                boolean z = aLambdaS99S0110000_30.z1;
                if (C06QV.LIZ.getValue().getAnchorRoomIntroLocalLifePoiEnable() && (c920310Zwo = roomIntroDataSource.LIZ) != null && (function12 = c920310Zwo.LJFF) != null) {
                    function12.invoke(Boolean.valueOf(z));
                }
            }
            if (aLambdaS99S0110000_30.z1) {
                RoomIntroDataSource roomIntroDataSource2 = ((RoomIntroDialogV2) aLambdaS99S0110000_30.l0).dataSource;
                if (roomIntroDataSource2 != null && C06QV.LIZ.getValue().getAnchorRoomIntroLocalLifePoiEnable() && (propertyOwner = roomIntroDataSource2.LJIL) != null && (c1442240nWd = (C1442240nWd) propertyOwner.c) != null) {
                    C920310Zwo c920310Zwo2 = roomIntroDataSource2.LIZ;
                    if (c920310Zwo2 != null) {
                        c1442240nWd2 = c920310Zwo2.LIZLLL;
                    } else {
                        c1442240nWd2 = null;
                    }
                    if (c1442240nWd2 == null || c1442240nWd.LIZ != c1442240nWd2.LIZ || !Intrinsics.areEqual(c1442240nWd.LIZJ, c1442240nWd2.LIZJ)) {
                        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_PREVIEW_LOCATION_SHOW_STATE;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, 1);
                        c1442240nWd.LIZLLL = true;
                        C920310Zwo c920310Zwo3 = roomIntroDataSource2.LIZ;
                        if (c920310Zwo3 != null && (function1 = c920310Zwo3.LJ) != null) {
                            function1.invoke(c1442240nWd);
                        }
                    }
                }
                ((RoomIntroDialogV2) aLambdaS99S0110000_30.l0).dismiss();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS99S0110000_30 aLambdaS99S0110000_30, Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int giftSettingSwitch;
        boolean z7;
        InterfaceC1162204Zt<PermissionResult> interfaceC1162204ZtOl1;
        C941030aUE c941030aUE = (C941030aUE) obj;
        PreInitFragmentContext preInitFragmentContext = (PreInitFragmentContext) aLambdaS99S0110000_30.l0;
        T data = c941030aUE.data;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        PermissionResult permissionResult = (PermissionResult) data;
        preInitFragmentContext.getClass();
        boolean z8 = true;
        if (permissionResult.getRecord() == 1) {
            z = true;
        } else {
            z = false;
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_RECORD_SHOW;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        if (z) {
            PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_RECORD_OPEN_USE_DEFAULT;
            if (pluginProperty2.LIZ().booleanValue()) {
                C289910BHu.LJ(pluginProperty2, Boolean.FALSE);
                PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_RECORD_OPEN;
                Boolean bool = Boolean.TRUE;
                pluginProperty3.getClass();
                C289910BHu.LJ(pluginProperty3, bool);
            }
        } else {
            PluginProperty<Boolean> pluginProperty4 = LivePluginProperties.LIVE_RECORD_OPEN;
            Boolean bool2 = Boolean.FALSE;
            pluginProperty4.getClass();
            C289910BHu.LJ(pluginProperty4, bool2);
        }
        if (permissionResult.getPlayBack() != 1 && permissionResult.getHighlight() != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        PluginProperty<Boolean> pluginProperty5 = LivePluginProperties.LIVE_GEN_PLAY_SHOW;
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        pluginProperty5.getClass();
        C289910BHu.LJ(pluginProperty5, boolValueOf2);
        PluginProperty<Boolean> pluginProperty6 = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_SHOW;
        Boolean boolValueOf3 = Boolean.valueOf(z2);
        pluginProperty6.getClass();
        C289910BHu.LJ(pluginProperty6, boolValueOf3);
        PluginProperty<Boolean> pluginProperty7 = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_OR_HIGH_LIGHT;
        if (permissionResult.getPlayBack() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        Boolean boolValueOf4 = Boolean.valueOf(z3);
        pluginProperty7.getClass();
        C289910BHu.LJ(pluginProperty7, boolValueOf4);
        PluginProperty<Boolean> pluginProperty8 = LivePluginProperties.LIVE_REPLAY_PRODUCT_EXPOSIT_SHOW_SWITCH;
        Boolean boolValueOf5 = Boolean.valueOf(z2);
        pluginProperty8.getClass();
        C289910BHu.LJ(pluginProperty8, boolValueOf5);
        if (permissionResult.getPlayBack() == 1 && permissionResult.realTimePlayback) {
            z4 = true;
        } else {
            z4 = false;
        }
        PluginProperty<Boolean> pluginProperty9 = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_SHOW;
        Boolean boolValueOf6 = Boolean.valueOf(z4);
        pluginProperty9.getClass();
        C289910BHu.LJ(pluginProperty9, boolValueOf6);
        PluginProperty<Boolean> pluginProperty10 = LivePluginProperties.LIVE_COMMERCE_REPLAY_SHOW_SWITCH;
        Boolean boolValueOf7 = Boolean.valueOf(permissionResult.commerceReplay);
        pluginProperty10.getClass();
        C289910BHu.LJ(pluginProperty10, boolValueOf7);
        PluginProperty<Boolean> pluginProperty11 = LivePluginProperties.LIVE_COMMERCE_ASK_EXPLAIN_SWITCH;
        Boolean boolValueOf8 = Boolean.valueOf(permissionResult.commerceRequestExplain);
        pluginProperty11.getClass();
        C289910BHu.LJ(pluginProperty11, boolValueOf8);
        if (permissionResult.getPlayBack() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        PluginProperty<Boolean> pluginProperty12 = LivePluginProperties.LIVE_PUBLISH_SHOW;
        Boolean boolValueOf9 = Boolean.valueOf(z5);
        pluginProperty12.getClass();
        C289910BHu.LJ(pluginProperty12, boolValueOf9);
        if (permissionResult.groupChat == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        PluginProperty<Boolean> pluginProperty13 = LivePluginProperties.LIVE_FANS_GROUP;
        Boolean boolValueOf10 = Boolean.valueOf(z6);
        pluginProperty13.getClass();
        C289910BHu.LJ(pluginProperty13, boolValueOf10);
        if (z6) {
            PluginProperty<Boolean> pluginProperty14 = LivePluginProperties.LIVE_FANS_GROUP_DEFAULT;
            if (pluginProperty14.LIZ().booleanValue()) {
                C289910BHu.LJ(pluginProperty14, Boolean.FALSE);
                C289910BHu.LJ(pluginProperty13, Boolean.TRUE);
            }
        } else {
            C289910BHu.LJ(pluginProperty13, Boolean.FALSE);
        }
        PluginProperty<Integer> pluginProperty15 = LivePluginProperties.LIVE_SETTING_GIFT_OPEN;
        C1148504Um c1148504Um = new SSettingKey<Integer>() { // from class: X.04Um
        };
        Integer value = c1148504Um.getValue();
        if (value != null && value.intValue() == 0 && permissionResult.getGiftSettingSwitch() == 1) {
            giftSettingSwitch = 3;
        } else {
            giftSettingSwitch = permissionResult.getGiftSettingSwitch();
        }
        Integer numValueOf = Integer.valueOf(giftSettingSwitch);
        pluginProperty15.getClass();
        C289910BHu.LJ(pluginProperty15, numValueOf);
        PluginProperty<Boolean> pluginProperty16 = LivePluginProperties.LIVE_SETTING_GIFT_OPEN_USE_DEFAULT;
        pluginProperty16.LIZ();
        Integer value2 = c1148504Um.getValue();
        if (value2 != null && value2.intValue() == 2) {
            C289910BHu.LJ(pluginProperty16, Boolean.TRUE);
        }
        PluginProperty<Boolean> pluginProperty17 = LivePluginProperties.LIVE_SETTING_VIP_OPEN;
        if (permissionResult.canBuyVIP == 1) {
            z7 = true;
        } else {
            z7 = false;
        }
        Boolean boolValueOf11 = Boolean.valueOf(z7);
        pluginProperty17.getClass();
        C289910BHu.LJ(pluginProperty17, boolValueOf11);
        PluginProperty<Boolean> pluginProperty18 = LivePluginProperties.LIVE_SETTING_FANS_CLUB_OPEN;
        Boolean bool3 = Boolean.TRUE;
        pluginProperty18.getClass();
        C289910BHu.LJ(pluginProperty18, bool3);
        PluginProperty<Boolean> pluginProperty19 = LivePluginProperties.LIVE_SETTING_REDPACKET_OPEN;
        pluginProperty19.getClass();
        C289910BHu.LJ(pluginProperty19, bool3);
        ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().isEnableShowCommerceSale();
        Observable<C941030aUE<ScreenChatSettingGetResponse>> privilegeBarrageSetting = ((LivePrivilegeSettingApi) LiveClient.get().getService(LivePrivilegeSettingApi.class)).getPrivilegeBarrageSetting();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        privilegeBarrageSetting.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS354S0000000_2.get$arr$(14), 165), new AConsumerS117S0100000_30((Function1) AFLambdaS380S0000000_22.get$arr$(29), 165));
        InterfaceC1162304Zu interfaceC1162304ZuMl1 = ((PreInitFragmentContext) aLambdaS99S0110000_30.l0).ml1();
        T data2 = c941030aUE.data;
        Intrinsics.checkNotNullExpressionValue(data2, "data");
        interfaceC1162304ZuMl1.setValue(data2);
        ((PreInitFragmentContext) aLambdaS99S0110000_30.l0).nl1().setValue(PreInitState.COMPLETE);
        String str = c941030aUE.logId;
        String string = ((PermissionResult) c941030aUE.data).toString();
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_PREVIEW_USER_PERMISSION, null, null, "preview");
        c944660aa5LIZJ.LJIILIIL(0);
        c944660aa5LIZJ.LJIIIIZZ(str, "log_id");
        c944660aa5LIZJ.LJIIIIZZ(string, "permission_info");
        c944660aa5LIZJ.LIZ().LIZ();
        C944660aa5 c944660aa5LIZJ2 = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_PREVIEW_USER_PERMISSION, null, null, "preview");
        c944660aa5LIZJ2.LJIILIIL(0);
        c944660aa5LIZJ2.LJIIIIZZ(c941030aUE.logId, "log_id");
        c944660aa5LIZJ2.LIZ().LIZ();
        if (aLambdaS99S0110000_30.z1) {
            PreviewWidgetContext previewWidgetContext = ((PreInitFragmentContext) aLambdaS99S0110000_30.l0).g;
            if (previewWidgetContext != null && (interfaceC1162204ZtOl1 = previewWidgetContext.ol1()) != null) {
                interfaceC1162204ZtOl1.setValue(((PreInitFragmentContext) aLambdaS99S0110000_30.l0).ml1().getValue());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("force set userPermission:");
            if (((PreInitFragmentContext) aLambdaS99S0110000_30.l0).g != null) {
                z8 = false;
            }
            sb.append(z8);
            ALogger.d("PreInitFragmentContext", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0110000_30(boolean z, RoomIntroDialog roomIntroDialog, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = roomIntroDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0110000_30(boolean z, AudienceInteractPlayBehavior audienceInteractPlayBehavior, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = audienceInteractPlayBehavior;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0110000_30(boolean z, AudienceStickerWrapperWidget audienceStickerWrapperWidget, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = audienceStickerWrapperWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0110000_30(boolean z, RoomIntroDialogV2 roomIntroDialogV2, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = roomIntroDialogV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0110000_30(boolean z, LiveAnchorShelfContextService liveAnchorShelfContextService, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = liveAnchorShelfContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0110000_30(AnnouncementViewModel announcementViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = announcementViewModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0110000_30(C1443900nZJ c1443900nZJ, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1443900nZJ;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0110000_30(PreInitFragmentContext preInitFragmentContext, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = preInitFragmentContext;
        this.z1 = z;
    }
}
