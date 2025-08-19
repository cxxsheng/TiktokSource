package kotlin.jvm.internal;

import X.C04YG;
import X.C06AF;
import X.C06I8;
import X.C06KC;
import X.C06KF;
import X.C078C;
import X.C07AA;
import X.C07AJ;
import X.C07HW;
import X.C07IJ;
import X.C07MJ;
import X.C1301004wH;
import X.C1359905Du;
import X.C1408020mdR;
import X.C1430760nE7;
import X.C1442200nWZ;
import X.C1567305y8;
import X.C1571005yj;
import X.C15877063k;
import X.C15878063l;
import X.C1612306Cw;
import X.C1618306Fe;
import X.C1621630sBy;
import X.C1649206Rb;
import X.C1649306Rc;
import X.C1704406f9;
import X.C1803806vB;
import X.C1803906vC;
import X.C18389072a;
import X.C1881607Il;
import X.C1881707Im;
import X.C1883907Ji;
import X.C2359291HGy;
import X.C907650ZcO;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC639450Ovs;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.longpresspanel.ItemIdentity;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.dialog.PreviewLiveToolbarMoreDialog;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.widget.livepreview.PreviewLiveRightBottomWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.linkpanel.viewholder.LinkPanelGuestViewHolder;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.user.UserContext;
import com.bytedance.android.live.user.UserServiceWidget;
import com.bytedance.android.live.user.api.event.UpdateUserReason;
import com.bytedance.android.live.user.monitor.DataType;
import com.bytedance.android.live.user.monitor.EndType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayBackgroundWidget;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter;
import com.bytedance.android.livesdk.chatroom.replay.widget.ReplayReplayListWidget;
import com.bytedance.android.livesdk.chatroom.roommanage.admin.LiveRoomAdminManageListPresenter;
import com.bytedance.android.livesdk.chatroom.ui.framework.LoadState;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.SeiCompositeWidget;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.util.BlackFrameDetectionUtil$isBitmapMostlyBlack$1;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarVSMsgBoardBehavior;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.widget.unionlive.anchor.AnchorUnionLiveDataContext;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.GaussAvatarHelper;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.android.livesdk.vscore_impl.behavior.MultiCameraLinkedRoomBehavior;
import com.bytedance.android.livesdk.widgetdescriptor.template.container.Portrait1_10Container;
import com.bytedance.android.livesdkapi.ILiveLongPressPanelService;
import com.bytedance.android.livesdkapi.depend.model.live.GuestAnchor;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.android.livesdkapi.depend.model.live.UnionLiveInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes34.dex */
public class ALambdaS226S0300000_3 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS226S0300000_3(C1881607Il c1881607Il, C1881707Im c1881707Im, C07HW c07hw, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1881607Il;
        this.l2 = c1881707Im;
        this.l0 = c07hw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS226S0300000_3(C907650ZcO c907650ZcO, InterfaceC639450Ovs interfaceC639450Ovs, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = c907650ZcO;
        this.l1 = interfaceC639450Ovs;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS226S0300000_3(PreviewLiveRightBottomWidget previewLiveRightBottomWidget, PreviewLiveRightBottomWidget previewLiveRightBottomWidget2, List<C1442200nWZ> list, List<C1442200nWZ> list2) {
        super(1);
        this.$t = list2;
        this.l2 = previewLiveRightBottomWidget;
        this.l1 = previewLiveRightBottomWidget2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS226S0300000_3(LinkPanelGuestViewHolder linkPanelGuestViewHolder, ILinkPlayerInfoBridge iLinkPlayerInfoBridge, IBaseUser iBaseUser, int i) {
        super(1);
        this.$t = i;
        this.l2 = linkPanelGuestViewHolder;
        this.l1 = iLinkPlayerInfoBridge;
        this.l0 = iBaseUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS226S0300000_3(ReplayBackgroundWidget replayBackgroundWidget, HSImageView hSImageView, IImageModel iImageModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = replayBackgroundWidget;
        this.l1 = hSImageView;
        this.l0 = iImageModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS226S0300000_3(LiveRoomAdminManageListPresenter liveRoomAdminManageListPresenter, LiveRoomAdminManageListPresenter liveRoomAdminManageListPresenter2, C1881607Il c1881607Il, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = liveRoomAdminManageListPresenter;
        this.l1 = liveRoomAdminManageListPresenter2;
        this.l0 = c1881607Il;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS226S0300000_3(BottomToolbarViewModel bottomToolbarViewModel, BottomToolbarViewModel bottomToolbarViewModel2, Room room, Function2<? super String, ? super LiveToolbarData, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l2 = bottomToolbarViewModel;
        this.l1 = bottomToolbarViewModel2;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS226S0300000_3(AnchorUnionLiveDataContext anchorUnionLiveDataContext, UnionLiveInfo unionLiveInfo, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = anchorUnionLiveDataContext;
        this.l1 = unionLiveInfo;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS226S0300000_3(MultiTabType multiTabType, MultiTabType multiTabType2, C06KC c06kc, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = multiTabType;
        this.l2 = multiTabType2;
        this.l0 = c06kc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS226S0300000_3(Function1 function1, Function1<? super Long, Unit> function12, Ref.LongRef longRef, ActionsManager actionsManager) {
        super(1);
        this.$t = actionsManager;
        this.l0 = function1;
        this.l1 = function12;
        this.l2 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS226S0300000_3(Ref.BooleanRef booleanRef, LoadState loadState, SeiCompositeWidget seiCompositeWidget, int i) {
        super(1);
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = loadState;
        this.l2 = seiCompositeWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS226S0300000_3(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, LoadState loadState, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = booleanRef;
        this.l2 = booleanRef2;
        this.l0 = loadState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS226S0300000_3(Ref.IntRef intRef, Ref.LongRef longRef, Ref.IntRef intRef2, int i) {
        super(1);
        this.$t = i;
        this.l0 = intRef;
        this.l1 = longRef;
        this.l2 = intRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS226S0300000_3(Ref.LongRef longRef, Ref.LongRef longRef2, Function1<? super Long, Unit> function1, ActionsManager actionsManager) {
        super(1);
        this.$t = actionsManager;
        this.l1 = longRef;
        this.l0 = longRef2;
        this.l2 = function1;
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
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ReplayBackgroundWidget replayBackgroundWidget = (ReplayBackgroundWidget) aLambdaS226S0300000_3.l2;
        HSImageView hSImageView = (HSImageView) aLambdaS226S0300000_3.l1;
        Intrinsics.checkNotNull(hSImageView);
        Intrinsics.checkNotNull(bitmap);
        replayBackgroundWidget.Kg(hSImageView, bitmap, (IImageModel) aLambdaS226S0300000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        ((Boolean) obj).booleanValue();
        ((ReplayReplayListWidget) aLambdaS226S0300000_3.l2).th(((C18389072a) aLambdaS226S0300000_3.l1).LIZ, (Map) aLambdaS226S0300000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        C07IJ c07ij = ((LiveRoomAdminManageListPresenter) aLambdaS226S0300000_3.l2).LJIIIZ;
        c07ij.a--;
        C1881607Il c1881607Il = (C1881607Il) aLambdaS226S0300000_3.l1;
        c1881607Il.LJII = false;
        C1881607Il.LIZIZ(c1881607Il.LJI, false);
        ((LiveRoomAdminManageListPresenter) aLambdaS226S0300000_3.l2).LJI();
        ((LiveRoomAdminManageListPresenter) aLambdaS226S0300000_3.l2).LJII = false;
        Function0 function0 = (Function0) aLambdaS226S0300000_3.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        LoadState loadState = (LoadState) obj;
        if (!((Ref.BooleanRef) aLambdaS226S0300000_3.l1).element && loadState.getValue() >= ((LoadState) aLambdaS226S0300000_3.l2).getValue()) {
            ((Ref.BooleanRef) aLambdaS226S0300000_3.l1).element = true;
            ((Function0) aLambdaS226S0300000_3.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        LoadState it = (LoadState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((Ref.BooleanRef) aLambdaS226S0300000_3.l0).element && it.getValue() >= ((LoadState) aLambdaS226S0300000_3.l1).getValue()) {
            ((Ref.BooleanRef) aLambdaS226S0300000_3.l0).element = true;
            ((SeiCompositeWidget) aLambdaS226S0300000_3.l2).Ig();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        String ownerUserIdString;
        ALogger.e("ActionsManager", ((Throwable) obj).getMessage());
        ((Function1) aLambdaS226S0300000_3.l0).invoke(Long.valueOf(((Ref.LongRef) aLambdaS226S0300000_3.l1).element));
        Long lValueOf = Long.valueOf(((Ref.LongRef) aLambdaS226S0300000_3.l1).element);
        Room room = ((ActionsManager) aLambdaS226S0300000_3.l2).LIZIZ;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        C1408020mdR.LIZJ(lValueOf, false, ownerUserIdString, "long_press");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 6 && RoomKt.LIZ(C1883907Ji.LJ((DataCenter) aLambdaS226S0300000_3.l0))) {
            ((MultiCameraLinkedRoomBehavior) aLambdaS226S0300000_3.l2).onClick((View) aLambdaS226S0300000_3.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        long tabId = ((MultiTabType) aLambdaS226S0300000_3.l1).getTabId();
        String title = ((MultiTabType) aLambdaS226S0300000_3.l1).getTitle();
        View contentView = ((C06KC) aLambdaS226S0300000_3.l2).contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        ((C06KF) obj).LJIIJJI(tabId, title, contentView, (Function1) aLambdaS226S0300000_3.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && !bitmap.isRecycled()) {
            if (((C907650ZcO) aLambdaS226S0300000_3.l2).LIZ()) {
                Matrix matrix = new Matrix();
                matrix.setScale(1.0f, -1.0f);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                ((InterfaceC639450Ovs) aLambdaS226S0300000_3.l1).n(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            } else {
                ((InterfaceC639450Ovs) aLambdaS226S0300000_3.l1).n(GaussAvatarHelper.INSTANCE.getGaussAvatarBitmap(bitmap, 5, (UIUtils.getScreenWidth((Context) aLambdaS226S0300000_3.l0) * 1.0f) / UIUtils.getScreenHeight((Context) aLambdaS226S0300000_3.l0)));
            }
        } else {
            ALogger.e("VoluntaryPause", "push bitmap error!");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && !bitmap.isRecycled()) {
            if (((C907650ZcO) aLambdaS226S0300000_3.l2).LIZ()) {
                Matrix matrix = new Matrix();
                matrix.setScale(1.0f, -1.0f);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                ((InterfaceC639450Ovs) aLambdaS226S0300000_3.l1).n(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            } else {
                ((InterfaceC639450Ovs) aLambdaS226S0300000_3.l1).n(GaussAvatarHelper.INSTANCE.getGaussAvatarBitmap(bitmap, 5, (UIUtils.getScreenWidth((Context) aLambdaS226S0300000_3.l0) * 1.0f) / UIUtils.getScreenHeight((Context) aLambdaS226S0300000_3.l0)));
            }
        } else {
            ALogger.e("LiveStreamHelper", "push bitmap error!");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1881607Il c1881607Il = (C1881607Il) aLambdaS226S0300000_3.l1;
        if (!c1881607Il.LJII) {
            ((C1881707Im) aLambdaS226S0300000_3.l2).h2(c1881607Il);
        } else {
            ((C07HW) aLambdaS226S0300000_3.l0).al1().setValue((C1881607Il) aLambdaS226S0300000_3.l1);
            InterfaceC1162204Zt<List<LiveRoomPermission>> interfaceC1162204ZtBl1 = ((C07HW) aLambdaS226S0300000_3.l0).bl1();
            LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
            interfaceC1162204ZtBl1.setValue(LiveRoomPermission.Companion.LIZIZ(-1, ((C1881607Il) aLambdaS226S0300000_3.l1).LJI));
            ((C1881707Im) aLambdaS226S0300000_3.l2).a.LIZJ.switchToPermissionView();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        DataCenter dataCenter = (DataCenter) aLambdaS226S0300000_3.l0;
        Boolean bool = Boolean.FALSE;
        if ((!((Boolean) dataCenter.get("showPanelBefore", (String) bool)).booleanValue() && ((Boolean) ((DataCenter) aLambdaS226S0300000_3.l0).get("show_msg_board", (String) bool)).booleanValue()) || !TextUtils.isEmpty((CharSequence) ((DataCenter) aLambdaS226S0300000_3.l0).get("comment_id"))) {
            ((ToolbarVSMsgBoardBehavior) aLambdaS226S0300000_3.l2).LIZJ((View) aLambdaS226S0300000_3.l1, "passive");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        long pushStatus;
        String ownerUserIdString;
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS226S0300000_3.l1;
        FollowInfo followInfo = ((User) ((C1430760nE7) obj).data).getFollowInfo();
        if (followInfo != null) {
            pushStatus = followInfo.getPushStatus();
        } else {
            pushStatus = 0;
        }
        longRef.element = pushStatus;
        ((Function1) aLambdaS226S0300000_3.l0).invoke(Long.valueOf(((Ref.LongRef) aLambdaS226S0300000_3.l1).element));
        Long lValueOf = Long.valueOf(((Ref.LongRef) aLambdaS226S0300000_3.l1).element);
        Room room = ((ActionsManager) aLambdaS226S0300000_3.l2).LIZIZ;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        C1408020mdR.LIZJ(lValueOf, false, ownerUserIdString, "long_press");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        String string;
        String strIsEcomCart;
        String anchorId;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Room room = (Room) aLambdaS226S0300000_3.l2;
        ItemIdentity itemIdentity = ((C07MJ) aLambdaS226S0300000_3.l1).LIZ;
        ALambdaS528S0200000_3 aLambdaS528S0200000_3 = new ALambdaS528S0200000_3((OptionAction) aLambdaS226S0300000_3.l0, it, 28);
        ILiveLongPressPanelService iLiveLongPressPanelService = (ILiveLongPressPanelService) ServiceManager.LJIIJ(ILiveLongPressPanelService.class);
        C1803906vC c1803906vCEntranceBuilder = itemIdentity.entranceBuilder();
        String str = "";
        if (room == null || (string = Long.valueOf(room.getRoomId()).toString()) == null) {
            string = "";
        }
        c1803906vCEntranceBuilder.LIZ("room_id_live", string);
        if (room != null && (anchorId = room.getAnchorId()) != null) {
            str = anchorId;
        }
        c1803906vCEntranceBuilder.LIZ("anchor_id_live", str);
        if (room == null || (strIsEcomCart = room.isEcomCart()) == null) {
            strIsEcomCart = "0";
        }
        c1803906vCEntranceBuilder.LIZ("is_ecom_live", strIsEcomCart);
        if (!iLiveLongPressPanelService.needLogin(new C1803806vB(c1803906vCEntranceBuilder))) {
            aLambdaS528S0200000_3.invoke();
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        if (((LinkPanelGuestViewHolder) aLambdaS226S0300000_3.l2).a == 0 && ((ILinkPlayerInfoBridge) aLambdaS226S0300000_3.l1).isAnonymous()) {
            ALogger.i("ttlive_audio_talk_guest_view_holder", "click on the anonymous user avatar for apply , do not pull up the profile card");
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a6));
        } else {
            RxBus rxBusLIZJ = RxBus.LIZJ();
            UserProfileEvent userProfileEvent = new UserProfileEvent((IBaseUser) aLambdaS226S0300000_3.l0);
            userProfileEvent.setClickUserPosition("pk_linked_audience");
            userProfileEvent.setReportSource("audience_audio");
            userProfileEvent.setReportType("data_card_linked_audience");
            rxBusLIZJ.LIZ(userProfileEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        long followerCount;
        C1430760nE7 resp = (C1430760nE7) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        long followerCount2 = 0;
        if (((Ref.IntRef) aLambdaS226S0300000_3.l0).element == 0) {
            Ref.LongRef longRef = (Ref.LongRef) aLambdaS226S0300000_3.l1;
            IFollowInfo followInfo = ((IBaseUser) resp.data).getFollowInfo();
            if (followInfo != null) {
                followerCount = followInfo.getFollowerCount();
            } else {
                followerCount = 0;
            }
            longRef.element = followerCount;
        }
        IFollowInfo followInfo2 = ((IBaseUser) resp.data).getFollowInfo();
        if (followInfo2 != null) {
            followerCount2 = followInfo2.getFollowerCount();
        }
        long j = ((Ref.LongRef) aLambdaS226S0300000_3.l1).element;
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS226S0300000_3.l2;
        int i = intRef.element;
        long j2 = followerCount2 - j;
        if (j2 > i) {
            i = (int) j2;
        }
        intRef.element = i;
        ((Ref.IntRef) aLambdaS226S0300000_3.l0).element++;
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        String message;
        CustomApiServerException customApiServerException;
        Throwable th = (Throwable) obj;
        C07AJ c07aj = (C07AJ) aLambdaS226S0300000_3.l0;
        if (c07aj != null) {
            c07aj.LIZIZ(DataType.RequestSuccess, Boolean.FALSE);
            DataType dataType = DataType.RequestErrorMsg;
            String xTtLogId = null;
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            c07aj.LIZIZ(dataType, message);
            DataType dataType2 = DataType.LogId;
            if ((th instanceof CustomApiServerException) && (customApiServerException = (CustomApiServerException) th) != null) {
                xTtLogId = customApiServerException.getXTtLogId();
            }
            c07aj.LIZIZ(dataType2, xTtLogId);
        }
        UserContext userContextJg = ((UserServiceWidget) aLambdaS226S0300000_3.l2).Jg();
        if (userContextJg != null) {
            UpdateUserReason updateReason = (UpdateUserReason) aLambdaS226S0300000_3.l1;
            Intrinsics.checkNotNullParameter(updateReason, "updateReason");
            userContextJg.g.onNext(new C07AA(updateReason, th));
        }
        C07AJ c07aj2 = (C07AJ) aLambdaS226S0300000_3.l0;
        if (c07aj2 != null) {
            c07aj2.LIZ(EndType.RequestError);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        InterfaceC1162704Zy<Episode> episode;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Drawable drawable = (Drawable) obj;
        View view = (View) aLambdaS226S0300000_3.l1;
        Integer numValueOf = null;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundDrawable(drawable);
        }
        if (((ToolbarButton) aLambdaS226S0300000_3.l0) == ToolbarButton.VS_PORTRAIT_OPERATION && ((ReplayABSToolBarPresenter) aLambdaS226S0300000_3.l2).LJFF()) {
            ((ReplayABSToolBarPresenter) aLambdaS226S0300000_3.l2).getClass();
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter = ((ReplayABSToolBarPresenter) aLambdaS226S0300000_3.l2).b;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ != null && (episode = replayDataContextLIZIZ.getEpisode()) != null) {
                episode.getValue();
            }
        }
        NextLiveData<Integer> nextLiveData = ((ReplayABSToolBarPresenter) aLambdaS226S0300000_3.l2).h;
        if (nextLiveData.getValue() != null) {
            numValueOf = Integer.valueOf(r0.intValue() - 1);
        }
        nextLiveData.setValue(numValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        boolean z;
        Bitmap bitmap = (Bitmap) obj;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean zBooleanValue = ((Boolean) BuildersKt__BuildersKt.runBlocking$default(null, new BlackFrameDetectionUtil$isBitmapMostlyBlack$1(bitmap, C1571005yj.LIZ.getValue().LIZLLL(), null), 1, null)).booleanValue();
        if (bitmap != null) {
            bitmap.recycle();
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS226S0300000_3.l0;
        int i = intRef.element;
        Room room = (Room) aLambdaS226S0300000_3.l2;
        int i2 = (i << 1) | (zBooleanValue ? 1 : 0);
        C15878063l.LIZIZ.put(Long.valueOf(room.getId()), Integer.valueOf(i2));
        intRef.element = i2;
        HashMap map = (HashMap) aLambdaS226S0300000_3.l1;
        if (bitmap == null) {
            z = true;
        } else {
            z = false;
        }
        map.put("null_bitmap", String.valueOf(z));
        ((HashMap) aLambdaS226S0300000_3.l1).put("scan_time", String.valueOf(jUptimeMillis2));
        ((HashMap) aLambdaS226S0300000_3.l1).put("is_black_frame", String.valueOf(zBooleanValue));
        ((HashMap) aLambdaS226S0300000_3.l1).put("black_frame_flag", String.valueOf(((Ref.IntRef) aLambdaS226S0300000_3.l0).element));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_broadcast_livecore_black_frame", (HashMap) aLambdaS226S0300000_3.l1, Room.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_live_broadcast_livecore_black_frame: time=");
        sb.append(jUptimeMillis2);
        sb.append("  ");
        sb.append((HashMap) aLambdaS226S0300000_3.l1);
        ALogger.e("BlackFrameDetectionUtil", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        Room room;
        InterfaceC1162204Zt<Room> room2;
        Room value;
        InterfaceC1162204Zt<Room> room3;
        Room value2;
        InterfaceC1162204Zt<Room> room4;
        Room value3;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE != null && (room = (Room) c941030aUE.data) != null) {
            BottomToolbarViewModel bottomToolbarViewModel = (BottomToolbarViewModel) aLambdaS226S0300000_3.l2;
            Room room5 = (Room) aLambdaS226S0300000_3.l1;
            Function2 function2 = (Function2) aLambdaS226S0300000_3.l0;
            bottomToolbarViewModel.getClass();
            C04YG c04yg = RoomContext.R9;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, bottomToolbarViewModel.b, 0L, 2);
            if (roomContextLIZLLL != null && (room4 = roomContextLIZLLL.getRoom()) != null && (value3 = room4.getValue()) != null) {
                value3.roomCart = room.roomCart;
            }
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, bottomToolbarViewModel.b, 0L, 2);
            if (roomContextLIZLLL2 != null && (room3 = roomContextLIZLLL2.getRoom()) != null && (value2 = room3.getValue()) != null) {
                value2.hasCommerceGoods = room.hasCommerceGoods;
            }
            LiveToolbarData liveToolbarData = room.toolbarData;
            if (liveToolbarData != null) {
                room5.toolbarData = liveToolbarData;
                RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, bottomToolbarViewModel.b, 0L, 2);
                if (roomContextLIZLLL3 != null && (room2 = roomContextLIZLLL3.getRoom()) != null && (value = room2.getValue()) != null) {
                    value.toolbarData = liveToolbarData;
                }
            }
            bottomToolbarViewModel.b.lambda$put$1("cmd_new_toolbar_double_check", "commerce");
            function2.invoke("Double check Success", room.toolbarData);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        List<GuestAnchor> list;
        C941030aUE c941030aUE = (C941030aUE) obj;
        ((AnchorUnionLiveDataContext) aLambdaS226S0300000_3.l2).Am0().setValue(Boolean.valueOf(((C1649306Rc) c941030aUE.data).LIZ()));
        ((AnchorUnionLiveDataContext) aLambdaS226S0300000_3.l2).al1().LIZLLL(((C1649306Rc) c941030aUE.data).LIZJ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reqAnchorUnionLiveAccess success when click hasAccess = ");
        sb.append(((C1649306Rc) c941030aUE.data).LIZIZ());
        sb.append(" authorized = ");
        sb.append(((C1649306Rc) c941030aUE.data).LIZ());
        C1649206Rb.LIZ(StringBuilderCache.release(sb));
        String str = null;
        if (((AnchorUnionLiveDataContext) aLambdaS226S0300000_3.l2).Am0().getValue().booleanValue()) {
            UnionLiveInfo unionLiveInfo = (UnionLiveInfo) aLambdaS226S0300000_3.l1;
            if (unionLiveInfo != null && (list = unionLiveInfo.guestAnchors) != null && (!list.isEmpty())) {
                AnchorUnionLiveDataContext anchorUnionLiveDataContext = (AnchorUnionLiveDataContext) aLambdaS226S0300000_3.l2;
                Context context = (Context) aLambdaS226S0300000_3.l0;
                Map<Integer, String> value = anchorUnionLiveDataContext.al1().getValue();
                if (value != null) {
                    str = value.get(3);
                }
                anchorUnionLiveDataContext.bl1(context, str);
            } else {
                AnchorUnionLiveDataContext anchorUnionLiveDataContext2 = (AnchorUnionLiveDataContext) aLambdaS226S0300000_3.l2;
                Context context2 = (Context) aLambdaS226S0300000_3.l0;
                Map<Integer, String> value2 = anchorUnionLiveDataContext2.al1().getValue();
                if (value2 != null) {
                    str = value2.get(2);
                }
                anchorUnionLiveDataContext2.bl1(context2, str);
            }
        } else {
            AnchorUnionLiveDataContext anchorUnionLiveDataContext3 = (AnchorUnionLiveDataContext) aLambdaS226S0300000_3.l2;
            Context context3 = (Context) aLambdaS226S0300000_3.l0;
            Map<Integer, String> value3 = anchorUnionLiveDataContext3.al1().getValue();
            if (value3 != null) {
                str = value3.get(1);
            }
            anchorUnionLiveDataContext3.bl1(context3, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        String str;
        String str2;
        String str3;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        LiveMode value;
        C1301004wH clickedItem = (C1301004wH) obj;
        Intrinsics.checkNotNullParameter(clickedItem, "clickedItem");
        String str4 = clickedItem.LIZIZ;
        if (Intrinsics.areEqual(str4, C1621630sBy.LJJIII(R.string.__res_0x7f11aca2))) {
            Context context = ((PreviewLiveRightBottomWidget) aLambdaS226S0300000_3.l2).context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PreviewLiveToolbarMoreDialog(context, null, null, C1621630sBy.LJJIII(R.string.__res_0x7f11aca2), Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f0621c5)), (List) aLambdaS226S0300000_3.l1, true, 5));
            str = "interaction";
        } else if (Intrinsics.areEqual(str4, C1621630sBy.LJJIII(R.string.__res_0x7f11ac9b))) {
            Context context2 = ((PreviewLiveRightBottomWidget) aLambdaS226S0300000_3.l2).context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PreviewLiveToolbarMoreDialog(context2, null, null, C1621630sBy.LJJIII(R.string.__res_0x7f11ac9c), null, (List) aLambdaS226S0300000_3.l0, true, 4));
            str = "decorate";
        } else if (Intrinsics.areEqual(str4, C1621630sBy.LJJIII(R.string.__res_0x7f11aca8))) {
            ToastUtil.centerToast(R.string.__res_0x7f11ab56);
            str = "more";
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11ab56);
            str = "other";
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("icon_type", str);
        StartLiveViewModel startLiveViewModelZh = ((PreviewLiveRightBottomWidget) aLambdaS226S0300000_3.l2).zh();
        if (startLiveViewModelZh != null && (interfaceC1162204ZtVl1 = startLiveViewModelZh.vl1()) != null && (value = interfaceC1162204ZtVl1.getValue()) != null) {
            str2 = value.sceneName;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, UGCMonitor.TYPE_VIDEO)) {
            str3 = "video_live";
        } else if (Intrinsics.areEqual(str2, "audio")) {
            str3 = "voice_live";
        } else {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("live_type", str3);
        C1359905Du.LIZ("livesdk_takepage_preview_toolbar_click", MapsKt__MapsKt.hashMapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        ITemplateContext templateContext;
        ITemplateContext templateContext2;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        ElementConstraint constraint = (ElementConstraint) obj;
        Intrinsics.checkNotNullParameter(constraint, "$this$constraint");
        constraint.LJIIJ(new ALambdaS887S0100000_3((C1567305y8) aLambdaS226S0300000_3.l0, 999));
        Portrait1_10Container portrait1_10Container = (Portrait1_10Container) aLambdaS226S0300000_3.l2;
        C1567305y8 c1567305y8 = (C1567305y8) aLambdaS226S0300000_3.l0;
        portrait1_10Container.getClass();
        RoomContext roomContextLIZIZ = c1567305y8.LIZIZ();
        if ((roomContextLIZIZ != null && (interfaceC1162704ZyIl1 = roomContextLIZIZ.Il1()) != null && (value = interfaceC1162704ZyIl1.getValue()) != null && value.bc()) || !C1618306Fe.LJIIJ(c1567305y8) || C06AF.LIZ(c1567305y8) || (templateContext = c1567305y8.getTemplateContext()) == null || !templateContext.needHideOldElement(c1567305y8.getElementList().getPortraitMediaView()) || (templateContext2 = c1567305y8.getTemplateContext()) == null || !templateContext2.needHideOldElement(c1567305y8.getElementList().getPortraitRoomTopNavigator())) {
            constraint.LJIIIZ(ElementType.LIZLLL, AFLambdaS355S0000000_3.get$arr$(642));
        } else {
            constraint.LJIIIIZZ(((C1567305y8) aLambdaS226S0300000_3.l0).getElementList().getCloseRoom(), new ALambdaS887S0100000_3((C1567305y8) aLambdaS226S0300000_3.l0, 1000));
        }
        if (C06I8.LIZ(((C1567305y8) aLambdaS226S0300000_3.l0).getDataCenter()) && !C1618306Fe.LJIIIZ((C1567305y8) aLambdaS226S0300000_3.l0)) {
            constraint.LJII(C1612306Cw.LIZJ, AFLambdaS355S0000000_3.get$arr$(643));
        }
        constraint.LJIIL(ElementType.LIZLLL, new ALambdaS887S0100000_3((Ref.FloatRef) aLambdaS226S0300000_3.l1, 1001));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS226S0300000_3 aLambdaS226S0300000_3, Object obj) {
        boolean z;
        Bitmap bitmap = (Bitmap) obj;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean zBooleanValue = ((Boolean) BuildersKt__BuildersKt.runBlocking$default(null, new com.bytedance.android.livesdk.chatroom.broadcast.utils.BlackFrameDetectionUtil$isBitmapMostlyBlack$1(bitmap, C1571005yj.LIZ.getValue().LIZLLL(), null), 1, null)).booleanValue();
        if (bitmap != null) {
            bitmap.recycle();
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS226S0300000_3.l0;
        int i = intRef.element;
        Room room = (Room) aLambdaS226S0300000_3.l2;
        int i2 = (i << 1) | (zBooleanValue ? 1 : 0);
        C15877063k.LIZIZ.put(Long.valueOf(room.getId()), Integer.valueOf(i2));
        intRef.element = i2;
        HashMap map = (HashMap) aLambdaS226S0300000_3.l1;
        if (bitmap == null) {
            z = true;
        } else {
            z = false;
        }
        map.put("null_bitmap", String.valueOf(z));
        ((HashMap) aLambdaS226S0300000_3.l1).put("scan_time", String.valueOf(jUptimeMillis2));
        ((HashMap) aLambdaS226S0300000_3.l1).put("is_black_frame", String.valueOf(zBooleanValue));
        ((HashMap) aLambdaS226S0300000_3.l1).put("black_frame_flag", String.valueOf(((Ref.IntRef) aLambdaS226S0300000_3.l0).element));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_broadcast_livecore_black_frame", (HashMap) aLambdaS226S0300000_3.l1, Room.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_live_broadcast_livecore_black_frame: time=");
        sb.append(jUptimeMillis2);
        sb.append("  ");
        sb.append((HashMap) aLambdaS226S0300000_3.l1);
        ALogger.e("BlackFrameDetectionUtil", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS226S0300000_3(DataCenter dataCenter, MultiCameraLinkedRoomBehavior multiCameraLinkedRoomBehavior, View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = dataCenter;
        this.l2 = multiCameraLinkedRoomBehavior;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS226S0300000_3(C07AJ c07aj, UserServiceWidget userServiceWidget, UpdateUserReason updateUserReason, int i) {
        super(1);
        this.$t = i;
        this.l0 = c07aj;
        this.l2 = userServiceWidget;
        this.l1 = updateUserReason;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS226S0300000_3(DataCenter dataCenter, ToolbarVSMsgBoardBehavior toolbarVSMsgBoardBehavior, View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = dataCenter;
        this.l2 = toolbarVSMsgBoardBehavior;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS226S0300000_3(Ref.IntRef intRef, Ref.IntRef intRef2, Room room, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l0 = intRef;
        this.l2 = intRef2;
        this.l1 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS226S0300000_3(ReplayReplayListWidget replayReplayListWidget, ReplayReplayListWidget replayReplayListWidget2, Map<String, String> map, C18389072a c18389072a) {
        super(1);
        this.$t = c18389072a;
        this.l2 = replayReplayListWidget;
        this.l0 = replayReplayListWidget2;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS226S0300000_3(Portrait1_10Container portrait1_10Container, C1567305y8 c1567305y8, Ref.FloatRef floatRef, int i) {
        super(1);
        this.$t = i;
        this.l2 = portrait1_10Container;
        this.l0 = c1567305y8;
        this.l1 = floatRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS226S0300000_3(C07MJ c07mj, OptionAction optionAction, Room room, int i) {
        super(1);
        this.$t = i;
        this.l1 = c07mj;
        this.l0 = optionAction;
        this.l2 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS226S0300000_3(View view, ToolbarButton toolbarButton, ReplayABSToolBarPresenter replayABSToolBarPresenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l0 = toolbarButton;
        this.l2 = replayABSToolBarPresenter;
    }
}
