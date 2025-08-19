package kotlin.jvm.internal;

import X.C04YG;
import X.C06N6;
import X.C06ZD;
import X.C07HM;
import X.C07X9;
import X.C09V6;
import X.C0BVR;
import X.C1359905Du;
import X.C15800060l;
import X.C1678306aw;
import X.C1756906nc;
import X.C1905807Rt;
import X.C1918707Ws;
import X.C1950207dh;
import X.C2359291HGy;
import X.C2432709Yk;
import X.C274780Aj3;
import X.C276310AlW;
import X.InterfaceC1162204Zt;
import X.InterfaceC1894107Ng;
import android.animation.Animator;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.viewmodel.AnchorStatusViewModel;
import com.bytedance.android.live.broadcast.widget.livepreview.PreviewLiveRightBottomWidget;
import com.bytedance.android.live.componentsmarket.impl.components.title.TitleTetris;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.ReplayCommentStatisticLog;
import com.bytedance.android.livesdk.chatroom.replay.paid.PaidReplayPresenter;
import com.bytedance.android.livesdk.chatroom.replay.paid.privilegeClarity.ReplayPrivilegeClarityManager;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader.TempAreaDynamicLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarVSMsgBoardBehavior;
import com.bytedance.android.livesdk.chatroom.vs.gesture.VSGestureViewManagerHelper$createSaasGestureManager$1;
import com.bytedance.android.livesdk.common.IMarqueeView;
import com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeLandscapeDialog;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.widget.CountdownTaskWidget;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public class ALambdaS129S1100000_3 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1100000_3(ReplayPrivilegeClarityManager replayPrivilegeClarityManager, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = replayPrivilegeClarityManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1100000_3(DataCenter dataCenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = dataCenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1100000_3(String str, C15800060l c15800060l, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c15800060l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1100000_3(String str, C2432709Yk c2432709Yk, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c2432709Yk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1100000_3(String str, ToolbarVSMsgBoardBehavior toolbarVSMsgBoardBehavior, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = toolbarVSMsgBoardBehavior;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1100000_3(String str, CountdownTaskWidget countdownTaskWidget, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = countdownTaskWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1100000_3(String str, DataCenter dataCenter, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S1100000_3(String str, String str2, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.s0 = str;
        this.l1 = str2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        ((PaidReplayPresenter) aLambdaS129S1100000_3.l1).LJI(aLambdaS129S1100000_3.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        ((PlayerCompositeWidget) aLambdaS129S1100000_3.l1).th(aLambdaS129S1100000_3.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(super/*X.1H19*/.resetPlayerView(aLambdaS129S1100000_3.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        C06ZD it = (C06ZD) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ(aLambdaS129S1100000_3.s0, (Map) aLambdaS129S1100000_3.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        C1678306aw it = (C1678306aw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ(aLambdaS129S1100000_3.s0, ReplayCommentStatisticLog.LIZ((DataCenter) aLambdaS129S1100000_3.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        C1678306aw it = (C1678306aw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ(aLambdaS129S1100000_3.s0, ReplayCommentStatisticLog.LIZ((DataCenter) aLambdaS129S1100000_3.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        C07X9.LIZ("面板上的建议区倒计时结束");
        ((AnchorStatusViewModel) aLambdaS129S1100000_3.l1).dl1().setValue(C1918707Ws.LIZ());
        C07X9.LIZ("异动消息也要清除");
        C09V6 c09v6 = new C09V6();
        String str = aLambdaS129S1100000_3.s0;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c09v6.b = str;
        c09v6.c = "";
        ((AnchorStatusViewModel) aLambdaS129S1100000_3.l1).Zk1().LIZ(c09v6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        List list = (List) obj;
        if (list != null) {
            ((TempAreaDynamicLoader) aLambdaS129S1100000_3.l1).n.addAll(list);
            ((TempAreaDynamicLoader) aLambdaS129S1100000_3.l1).j.invoke("collect list fetch success");
        }
        String str = aLambdaS129S1100000_3.s0;
        if (str != null && str.length() > 0) {
            ((TempAreaDynamicLoader) aLambdaS129S1100000_3.l1).b.lambda$put$1("cmd_toolbar_click_update_red_dot", "");
        }
        ((TempAreaDynamicLoader) aLambdaS129S1100000_3.l1).r = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        String str;
        C06ZD it = (C06ZD) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str2 = aLambdaS129S1100000_3.s0;
        Pair[] pairArr = new Pair[1];
        if (((ToolbarVSMsgBoardBehavior) aLambdaS129S1100000_3.l1).a) {
            str = "more";
        } else {
            str = "bottom";
        }
        pairArr[0] = TuplesKt.to("request_page", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Map<String, String> map = (Map) ((ToolbarVSMsgBoardBehavior) aLambdaS129S1100000_3.l1).h.getValue();
        if (map != null) {
            mapMutableMapOf.putAll(map);
        } else {
            map = null;
        }
        it.LIZIZ(str2, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update switch status success. ");
        sb.append(aLambdaS129S1100000_3.s0);
        C1950207dh.LIZJ(StringBuilderCache.release(sb));
        C1905807Rt.LJFF((C2432709Yk) aLambdaS129S1100000_3.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        ToastUtil.centerToast("已提交, 审核通过将展示公告");
        Map<Long, String> mapLIZ = LivePluginProperties.LIVE_START_LIVE_NOTICE_CONTENT_UPLOAD.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
        Room room = ((RoomNoticeLandscapeDialog) aLambdaS129S1100000_3.l1).getRoom();
        Intrinsics.checkNotNull(room);
        mapLIZ.put(Long.valueOf(room.getId()), aLambdaS129S1100000_3.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        ((Boolean) obj).booleanValue();
        ((ReplayPrivilegeClarityManager) aLambdaS129S1100000_3.l1).LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("ticket_entrance", aLambdaS129S1100000_3.s0), TuplesKt.to("buyticket_module_form", aLambdaS129S1100000_3.s0)), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        String str;
        String str2;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        LiveMode value;
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(((PreviewLiveRightBottomWidget) aLambdaS129S1100000_3.l1).context, aLambdaS129S1100000_3.s0);
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("icon_type", "red_envelope");
        StartLiveViewModel startLiveViewModelZh = ((PreviewLiveRightBottomWidget) aLambdaS129S1100000_3.l1).zh();
        if (startLiveViewModelZh != null && (interfaceC1162204ZtVl1 = startLiveViewModelZh.vl1()) != null && (value = interfaceC1162204ZtVl1.getValue()) != null) {
            str = value.sceneName;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
            str2 = "video_live";
        } else if (Intrinsics.areEqual(str, "audio")) {
            str2 = "voice_live";
        } else {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("live_type", str2);
        C1359905Du.LIZ("livesdk_takepage_preview_interaction_panel_icon_click", MapsKt__MapsKt.hashMapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        List<C276310AlW> listLIZIZ;
        C0BVR response = (C0BVR) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        for (C06N6 c06n6 : response.LIZ()) {
            if (c06n6 != null && c06n6.LIZ() == 195 && (listLIZIZ = c06n6.LIZIZ()) != null) {
                for (C276310AlW c276310AlW : listLIZIZ) {
                    if (TextUtils.equals(String.valueOf(c276310AlW.LIZLLL()), aLambdaS129S1100000_3.s0) && c276310AlW.LIZJ() == 0) {
                        ((C15800060l) aLambdaS129S1100000_3.l1).Lg();
                        ALogger.d("CheckUserLiveStatus", "Close check_user_live_status failed");
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        boolean z;
        String str;
        ALogger.i("CountdownTaskWidget", aLambdaS129S1100000_3.s0);
        if (((CountdownTaskWidget) aLambdaS129S1100000_3.l1).h) {
            ToastUtil.centerToast(aLambdaS129S1100000_3.s0);
            CountdownTaskWidget countdownTaskWidget = (CountdownTaskWidget) aLambdaS129S1100000_3.l1;
            if (C1756906nc.LIZLLL(countdownTaskWidget.dataCenter) != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
                if (interfaceC1894107NgLJFF != null) {
                    interfaceC1894107NgLJFF.LIZIZ(countdownTaskWidget.dataCenter, "livesdk_sjb_venue_live_task_finish_toast_show", null, new Object[0]);
                }
            } else {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, countdownTaskWidget.dataCenter, 0L, 2);
                if (roomContextLIZLLL != null && roomContextLIZLLL.LLFZ()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                C2359291HGy.LIZLLL().sendLog("livesdk_sjb_venue_live_task_finish_toast_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_vs", str)), Room.class, C274780Aj3.class);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        String str;
        String str2;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        LiveMode value;
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(((PreviewLiveRightBottomWidget) aLambdaS129S1100000_3.l1).context, aLambdaS129S1100000_3.s0);
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("icon_type", "gift_menu");
        StartLiveViewModel startLiveViewModelZh = ((PreviewLiveRightBottomWidget) aLambdaS129S1100000_3.l1).zh();
        if (startLiveViewModelZh != null && (interfaceC1162204ZtVl1 = startLiveViewModelZh.vl1()) != null && (value = interfaceC1162204ZtVl1.getValue()) != null) {
            str = value.sceneName;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
            str2 = "video_live";
        } else if (Intrinsics.areEqual(str, "audio")) {
            str2 = "voice_live";
        } else {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("live_type", str2);
        C1359905Du.LIZ("livesdk_takepage_preview_interaction_panel_icon_click", MapsKt__MapsKt.hashMapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        View view;
        View view2;
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMarqueeView iMarqueeView = ((TitleTetris) aLambdaS129S1100000_3.l1).z;
        if (iMarqueeView != null) {
            iMarqueeView.setTextWithEllipsisImmediately(aLambdaS129S1100000_3.s0);
        }
        Object obj2 = ((TitleTetris) aLambdaS129S1100000_3.l1).z;
        if ((obj2 instanceof FrameLayout) && (view2 = (View) obj2) != null) {
            view2.setAlpha(1.0f);
        }
        Object obj3 = ((TitleTetris) aLambdaS129S1100000_3.l1).z;
        if ((obj3 instanceof FrameLayout) && (view = (View) obj3) != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        if (((TitleTetris) aLambdaS129S1100000_3.l1).isScreenPortrait()) {
            TitleTetris titleTetris = (TitleTetris) aLambdaS129S1100000_3.l1;
            IMarqueeView iMarqueeView2 = titleTetris.z;
            if (iMarqueeView2 != null) {
                iMarqueeView2.startMarqueeIfNeed(new ALambdaS887S0100000_3(titleTetris, 65));
            }
            final TitleTetris titleTetris2 = (TitleTetris) aLambdaS129S1100000_3.l1;
            IMarqueeView iMarqueeView3 = titleTetris2.z;
            if (iMarqueeView3 != null) {
                final String str = aLambdaS129S1100000_3.s0;
                iMarqueeView3.startMarqueeIfNeed(new IMarqueeView.MarqueeCallback() { // from class: X.06cs
                    @Override // com.bytedance.android.livesdk.common.IMarqueeView.MarqueeCallback
                    public final void onEnd() {
                        IMarqueeView iMarqueeView4 = titleTetris2.z;
                        if (iMarqueeView4 != null) {
                            iMarqueeView4.setTextWithEllipsisImmediately(str);
                        }
                    }

                    @Override // com.bytedance.android.livesdk.common.IMarqueeView.MarqueeCallback
                    public final void onStart() {
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLn1;
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, ((MiddlewareBaseLayerContext) titleTetris2.LJJIJIIJI()).getDataCenter(), 0L, 2);
                        if (roomContextLIZLLL != null && (interfaceC1162204ZtLn1 = roomContextLIZLLL.Ln1()) != null) {
                            interfaceC1162204ZtLn1.setValue(Boolean.TRUE);
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS129S1100000_3 aLambdaS129S1100000_3, Object obj) {
        Room room;
        C07HM reportNoPrefix = (C07HM) obj;
        Intrinsics.checkNotNullParameter(reportNoPrefix, "$this$reportNoPrefix");
        DataCenter dataCenter = (DataCenter) aLambdaS129S1100000_3.l1;
        String ownerUserIdString = null;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        }
        reportNoPrefix.LIZ(ownerUserIdString, "author_id");
        String str = aLambdaS129S1100000_3.s0;
        if (str != null && str.length() == 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("from_device_id");
                if (strOptString != null) {
                    reportNoPrefix.LIZ(strOptString, "from_device_id");
                }
                String strOptString2 = jSONObject.optString("from_user_id");
                if (strOptString2 != null) {
                    reportNoPrefix.LIZ(strOptString2, "from_user_id");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.cas1.ut.LivePadPcLogger$reportPadCastByScanning$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "reportPadCastByScanning， 解析json出错");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x029b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$11(kotlin.jvm.internal.ALambdaS129S1100000_3 r38, java.lang.Object r39) {
        /*
            Method dump skipped, instructions count: 727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS129S1100000_3.invoke$11(kotlin.jvm.internal.ALambdaS129S1100000_3, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1100000_3(PaidReplayPresenter paidReplayPresenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = paidReplayPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1100000_3(TitleTetris titleTetris, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = titleTetris;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1100000_3(VSGestureViewManagerHelper$createSaasGestureManager$1 vSGestureViewManagerHelper$createSaasGestureManager$1, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = vSGestureViewManagerHelper$createSaasGestureManager$1;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1100000_3(AnchorStatusViewModel anchorStatusViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = anchorStatusViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1100000_3(PreviewLiveRightBottomWidget previewLiveRightBottomWidget, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = previewLiveRightBottomWidget;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1100000_3(TempAreaDynamicLoader tempAreaDynamicLoader, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = tempAreaDynamicLoader;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1100000_3(RoomNoticeLandscapeDialog roomNoticeLandscapeDialog, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = roomNoticeLandscapeDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S1100000_3(PlayerCompositeWidget playerCompositeWidget, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = playerCompositeWidget;
        this.s0 = str;
    }
}
