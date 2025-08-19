package kotlin.jvm.internal;

import X.AbstractC272200Aet;
import X.C04ZZ;
import X.C0B2E;
import X.C0B5N;
import X.C0BP1;
import X.C0BVO;
import X.C0BVP;
import X.C1125504Lq;
import X.C1260804pn;
import X.C1621630sBy;
import X.C1651920syp;
import X.C183P;
import X.C271670Ae2;
import X.C272640Afb;
import X.C272650Afc;
import X.C275840Akl;
import X.C280530AsK;
import X.C289910BHu;
import X.C291760BOx;
import X.C295300Bb3;
import X.C307790BvC;
import X.C313040C8t;
import X.C313050C8u;
import X.C313060C8v;
import X.C313070C8w;
import X.C313080C8x;
import X.InterfaceC1117404In;
import X.InterfaceC277140Amr;
import X.InterfaceC278950Apm;
import Y.AConsumerS94S0100000_6;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastMultiCameraService;
import com.bytedance.android.live.broadcast.panel.ConnectSubDeviceDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseFeedMonitor;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkResultDialogFragment;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkResultDialogFragmentV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IPairUser;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.widgt.videolink.MultiLinkVideoBaseGuestLinkWidget;
import com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceBaseGuestLinkWidget;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.dialog.SelfDisciplineTargetDialog;
import com.bytedance.android.live.liveinteract.widget.widget.VideoFriendPairDialog;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.model.AudienceLeaveSourceEnum;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.tabliveguide.FeedInnerCardApi;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabGuideManager;
import com.bytedance.android.livesdk.dislike.LongPressGuideHelper;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.padutils.PadOrientationHelperKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.guide.LongPressGuideScene;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerSysKickOutContent;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.DownloadPicOrVideoUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS229S0300000_6 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S0300000_6(C1260804pn c1260804pn, ViewGroup viewGroup, LongPressGuideScene longPressGuideScene, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1260804pn;
        this.l0 = viewGroup;
        this.l1 = longPressGuideScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS229S0300000_6(C272640Afb c272640Afb, C272640Afb c272640Afb2, C272650Afc c272650Afc, List<? extends Room> list) {
        super(1);
        this.$t = list;
        this.l0 = c272640Afb;
        this.l2 = c272640Afb2;
        this.l1 = c272650Afc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS229S0300000_6(C0BVP c0bvp, C0BVP c0bvp2, Ref.ObjectRef<String> objectRef, ConnectSubDeviceDialog connectSubDeviceDialog) {
        super(1);
        this.$t = connectSubDeviceDialog;
        this.l0 = c0bvp;
        this.l1 = c0bvp2;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S0300000_6(TextView textView, SelfDisciplineTargetDialog selfDisciplineTargetDialog, SelfDisciplineTargetDialog.TargetListAdapter targetListAdapter, int i) {
        super(1);
        this.$t = i;
        this.l0 = textView;
        this.l1 = selfDisciplineTargetDialog;
        this.l2 = targetListAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S0300000_6(Fragment fragment, InterfaceC1117404In interfaceC1117404In, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = fragment;
        this.l2 = interfaceC1117404In;
        this.l0 = bundle;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS229S0300000_6(androidx.lifecycle.MediatorLiveData r3, androidx.lifecycle.MediatorLiveData<java.lang.Boolean> r4, androidx.lifecycle.LiveData<java.lang.Boolean> r5, androidx.lifecycle.LiveData<java.lang.Boolean> r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 20 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l2 = r3
            r1.l1 = r4
            r1.l0 = r5
            r0 = 1
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l2 = r3
            r1.l0 = r4
            r1.l1 = r5
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS229S0300000_6.<init>(androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData, androidx.lifecycle.LiveData, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S0300000_6(VideoFriendPairDialog videoFriendPairDialog, IPairUser iPairUser, IRoom iRoom, int i) {
        super(1);
        this.$t = i;
        this.l2 = videoFriendPairDialog;
        this.l0 = iPairUser;
        this.l1 = iRoom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS229S0300000_6(DrawRoomListProvider drawRoomListProvider, DrawRoomListProvider drawRoomListProvider2, InterfaceC278950Apm<Integer> interfaceC278950Apm, InterfaceC277140Amr interfaceC277140Amr) {
        super(1);
        this.$t = interfaceC277140Amr;
        this.l2 = drawRoomListProvider;
        this.l0 = drawRoomListProvider2;
        this.l1 = interfaceC278950Apm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S0300000_6(DownloadPicOrVideoUtil downloadPicOrVideoUtil, Context context, Message message, int i) {
        super(1);
        this.$t = i;
        this.l2 = downloadPicOrVideoUtil;
        this.l0 = context;
        this.l1 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S0300000_6(Integer num, Integer num2, Integer num3, int i) {
        super(1);
        this.$t = i;
        this.l2 = num;
        this.l0 = num2;
        this.l1 = num3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS229S0300000_6(Function1 function1, Function1<? super Long, Unit> function12, ILiveService iLiveService, Room room) {
        super(1);
        this.$t = room;
        this.l0 = function1;
        this.l1 = function12;
        this.l2 = iLiveService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS229S0300000_6(Function1 function1, Function1<? super String, Unit> function12, Function1<? super View, Unit> function13, C1260804pn c1260804pn) {
        super(1);
        this.$t = c1260804pn;
        this.l0 = function1;
        this.l1 = function12;
        this.l2 = function13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S0300000_6(Ref.IntRef intRef, C1651920syp c1651920syp, ObjectAnimator objectAnimator, int i) {
        super(1);
        this.$t = i;
        this.l0 = intRef;
        this.l2 = c1651920syp;
        this.l1 = objectAnimator;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        ((LiveEndTitleWidget) aLambdaS229S0300000_6.l2).Kh((Boolean) aLambdaS229S0300000_6.l1, (Long) aLambdaS229S0300000_6.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS229S0300000_6.l0).invoke("click");
        Function1 function1 = (Function1) aLambdaS229S0300000_6.l1;
        if (function1 != null) {
            function1.invoke((C1260804pn) aLambdaS229S0300000_6.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        DownloadPicOrVideoUtil downloadPicOrVideoUtil = (DownloadPicOrVideoUtil) aLambdaS229S0300000_6.l2;
        Context context = (Context) aLambdaS229S0300000_6.l0;
        Intrinsics.checkNotNull(context);
        downloadPicOrVideoUtil.LIZIZ(context, (UrlModel) obj, (Message) aLambdaS229S0300000_6.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS229S0300000_6.l0;
        int i = intRef.element + 1;
        intRef.element = i;
        if (i > 2) {
            Disposable disposable = ((C1651920syp) aLambdaS229S0300000_6.l2).LJIIZILJ;
            if (disposable != null) {
                disposable.dispose();
            }
        } else {
            ((ObjectAnimator) aLambdaS229S0300000_6.l1).start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        int iIntValue;
        int iLJIIJ;
        int iIntValue2;
        C307790BvC it = (C307790BvC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Integer num = (Integer) aLambdaS229S0300000_6.l2;
        Integer num2 = (Integer) aLambdaS229S0300000_6.l0;
        Integer num3 = (Integer) aLambdaS229S0300000_6.l1;
        if (num != null) {
            it.getClass();
            iIntValue = num.intValue();
        } else {
            iIntValue = R.drawable.__res_0x7f0863ac;
        }
        it.LIZ = iIntValue;
        if (num2 != null) {
            iLJIIJ = num2.intValue();
        } else {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(20);
        }
        it.LIZIZ = iLJIIJ;
        if (num3 != null) {
            iIntValue2 = num3.intValue();
        } else {
            iIntValue2 = -2;
        }
        it.LIZJ = iIntValue2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        String ownerUserIdString;
        Long l = (Long) obj;
        Function1 function1 = (Function1) aLambdaS229S0300000_6.l0;
        Intrinsics.checkNotNull(l);
        function1.invoke(l);
        ILiveService iLiveService = (ILiveService) aLambdaS229S0300000_6.l1;
        if (iLiveService != null) {
            long jLongValue = l.longValue();
            Room room = (Room) aLambdaS229S0300000_6.l2;
            if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
                ownerUserIdString = "0";
            }
            iLiveService.logNotificationShow(jLongValue, ownerUserIdString, "long_press");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((MediatorLiveData) aLambdaS229S0300000_6.l2).removeSource((LiveData) aLambdaS229S0300000_6.l0);
            T value = ((MediatorLiveData) aLambdaS229S0300000_6.l2).getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool) && Intrinsics.areEqual(((LiveData) aLambdaS229S0300000_6.l1).getValue(), bool)) {
                ((MediatorLiveData) aLambdaS229S0300000_6.l2).setValue(bool);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((MediatorLiveData) aLambdaS229S0300000_6.l2).removeSource((LiveData) aLambdaS229S0300000_6.l1);
            T value = ((MediatorLiveData) aLambdaS229S0300000_6.l2).getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool) && Intrinsics.areEqual(((LiveData) aLambdaS229S0300000_6.l0).getValue(), bool)) {
                ((MediatorLiveData) aLambdaS229S0300000_6.l2).setValue(bool);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((TextView) aLambdaS229S0300000_6.l0).setSelected(!r1.isSelected());
        ((SelfDisciplineTargetDialog) aLambdaS229S0300000_6.l1).selectedTarget = ((TextView) aLambdaS229S0300000_6.l0).getText().toString();
        ((SelfDisciplineTargetDialog.TargetListAdapter) aLambdaS229S0300000_6.l2).notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        String strLJIIJJI;
        IBroadcastMultiCameraService iBroadcastMultiCameraService;
        if (((Boolean) obj).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 19982);
            String strLIZIZ = ((C0BVP) aLambdaS229S0300000_6.l0).LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "副设备";
            }
            sb.append(strLIZIZ);
            sb.append("的连接已断开");
            PadOrientationHelperKt.centerToast(StringBuilderCache.release(sb));
            T t2 = ((Ref.ObjectRef) aLambdaS229S0300000_6.l1).element;
            C0BVO c0bvo = ((ConnectSubDeviceDialog) aLambdaS229S0300000_6.l2).rtcManager;
            if (c0bvo != null) {
                strLJIIJJI = c0bvo.LJIIJJI();
            } else {
                strLJIIJJI = null;
            }
            if (Intrinsics.areEqual(t2, strLJIIJJI) && (iBroadcastMultiCameraService = (IBroadcastMultiCameraService) ServiceManager.getService(IBroadcastMultiCameraService.class)) != null) {
                iBroadcastMultiCameraService.switchToLocalCameraView(((ConnectSubDeviceDialog) aLambdaS229S0300000_6.l2).getDataCenter());
            }
        }
        ((ConnectSubDeviceDialog) aLambdaS229S0300000_6.l2).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        Context context = ((MultiLinkVideoBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        LinkResultDialogFragment.Companion.getClass();
        String str = LinkResultDialogFragment.TAG;
        if (supportFragmentManager.findFragmentByTag(str) == null) {
            MultiLinkVideoBaseGuestLinkWidget multiLinkVideoBaseGuestLinkWidget = (MultiLinkVideoBaseGuestLinkWidget) aLambdaS229S0300000_6.l2;
            C291760BOx c291760BOx = LinkResultDialogFragmentV2.Companion;
            ILinkerKickOutContent mKickOut = ((ILinkerMessageBridge) aLambdaS229S0300000_6.l1).getMKickOut();
            Intrinsics.checkNotNull(mKickOut);
            AudienceLeaveSourceEnum audienceLeaveSourceEnum = AudienceLeaveSourceEnum.AudienceLeave_Kick_Out;
            C313060C8v c313060C8v = (C313060C8v) aLambdaS229S0300000_6.l0;
            c291760BOx.getClass();
            multiLinkVideoBaseGuestLinkWidget.Vj(C291760BOx.LIZIZ(mKickOut, audienceLeaveSourceEnum, c313060C8v));
            LinkResultDialogFragmentV2 linkResultDialogFragmentV2Vi = ((MultiLinkVideoBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).Vi();
            if (linkResultDialogFragmentV2Vi != null) {
                Context context2 = ((MultiLinkVideoBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).context;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager2 = ((FragmentActivity) context2).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                linkResultDialogFragmentV2Vi.showNow(supportFragmentManager2, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((C1260804pn) aLambdaS229S0300000_6.l2, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) aLambdaS229S0300000_6.l0, (C1260804pn) aLambdaS229S0300000_6.l2);
        if (LongPressGuideHelper.LIZ == ((LongPressGuideScene) aLambdaS229S0300000_6.l1)) {
            LongPressGuideHelper.LIZ = null;
            LongPressGuideHelper.LIZIZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismiss, msg=");
        sb.append(msg);
        sb.append(". scene=");
        sb.append((LongPressGuideScene) aLambdaS229S0300000_6.l1);
        ALogger.i("LongPressGuideHelper", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        Context context = ((MultiLinkVideoBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        LinkResultDialogFragment.Companion.getClass();
        String str = LinkResultDialogFragment.TAG;
        if (supportFragmentManager.findFragmentByTag(str) == null) {
            MultiLinkVideoBaseGuestLinkWidget multiLinkVideoBaseGuestLinkWidget = (MultiLinkVideoBaseGuestLinkWidget) aLambdaS229S0300000_6.l2;
            C291760BOx c291760BOx = LinkResultDialogFragmentV2.Companion;
            LinkerSysKickOutContent mLinkerSysKickOutContent = ((ILinkerMessageBridge) aLambdaS229S0300000_6.l1).getMLinkerSysKickOutContent();
            AudienceLeaveSourceEnum audienceLeaveSourceEnum = AudienceLeaveSourceEnum.AudienceLeave_Sys_Kick_Out;
            C313070C8w c313070C8w = (C313070C8w) aLambdaS229S0300000_6.l0;
            c291760BOx.getClass();
            multiLinkVideoBaseGuestLinkWidget.Vj(C291760BOx.LIZJ(mLinkerSysKickOutContent, audienceLeaveSourceEnum, c313070C8w));
            LinkResultDialogFragmentV2 linkResultDialogFragmentV2Vi = ((MultiLinkVideoBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).Vi();
            if (linkResultDialogFragmentV2Vi != null) {
                Context context2 = ((MultiLinkVideoBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).context;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager2 = ((FragmentActivity) context2).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                linkResultDialogFragmentV2Vi.showNow(supportFragmentManager2, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        Context context = ((MultiLinkVideoBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        LinkResultDialogFragment.Companion.getClass();
        String str = LinkResultDialogFragment.TAG;
        if (supportFragmentManager.findFragmentByTag(str) == null) {
            MultiLinkVideoBaseGuestLinkWidget multiLinkVideoBaseGuestLinkWidget = (MultiLinkVideoBaseGuestLinkWidget) aLambdaS229S0300000_6.l2;
            C291760BOx c291760BOx = LinkResultDialogFragmentV2.Companion;
            ILeaveChannelResponse iLeaveChannelResponse = (ILeaveChannelResponse) aLambdaS229S0300000_6.l1;
            AudienceLeaveSourceEnum audienceLeaveSourceEnum = AudienceLeaveSourceEnum.AudienceLeave_Leave;
            C313080C8x c313080C8x = (C313080C8x) aLambdaS229S0300000_6.l0;
            c291760BOx.getClass();
            multiLinkVideoBaseGuestLinkWidget.Vj(C291760BOx.LIZ(iLeaveChannelResponse, audienceLeaveSourceEnum, c313080C8x));
            LinkResultDialogFragmentV2 linkResultDialogFragmentV2Vi = ((MultiLinkVideoBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).Vi();
            if (linkResultDialogFragmentV2Vi != null) {
                Context context2 = ((MultiLinkVideoBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).context;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager2 = ((FragmentActivity) context2).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                linkResultDialogFragmentV2Vi.showNow(supportFragmentManager2, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        Context context = ((MultiLinkVoiceBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        LinkResultDialogFragment.Companion.getClass();
        String str = LinkResultDialogFragment.TAG;
        if (supportFragmentManager.findFragmentByTag(str) == null) {
            MultiLinkVoiceBaseGuestLinkWidget multiLinkVoiceBaseGuestLinkWidget = (MultiLinkVoiceBaseGuestLinkWidget) aLambdaS229S0300000_6.l2;
            C291760BOx c291760BOx = LinkResultDialogFragmentV2.Companion;
            ILinkerKickOutContent mKickOut = ((ILinkerMessageBridge) aLambdaS229S0300000_6.l1).getMKickOut();
            Intrinsics.checkNotNull(mKickOut);
            AudienceLeaveSourceEnum audienceLeaveSourceEnum = AudienceLeaveSourceEnum.AudienceLeave_Kick_Out;
            C313040C8t c313040C8t = (C313040C8t) aLambdaS229S0300000_6.l0;
            c291760BOx.getClass();
            multiLinkVoiceBaseGuestLinkWidget.Ij(C291760BOx.LIZIZ(mKickOut, audienceLeaveSourceEnum, c313040C8t));
            LinkResultDialogFragmentV2 linkResultDialogFragmentV2Qi = ((MultiLinkVoiceBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).Qi();
            if (linkResultDialogFragmentV2Qi != null) {
                Context context2 = ((MultiLinkVoiceBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).context;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager2 = ((FragmentActivity) context2).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                linkResultDialogFragmentV2Qi.showNow(supportFragmentManager2, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        Context context = ((MultiLinkVoiceBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        LinkResultDialogFragment.Companion.getClass();
        String str = LinkResultDialogFragment.TAG;
        if (supportFragmentManager.findFragmentByTag(str) == null) {
            MultiLinkVoiceBaseGuestLinkWidget multiLinkVoiceBaseGuestLinkWidget = (MultiLinkVoiceBaseGuestLinkWidget) aLambdaS229S0300000_6.l2;
            C291760BOx c291760BOx = LinkResultDialogFragmentV2.Companion;
            LinkerSysKickOutContent mLinkerSysKickOutContent = ((ILinkerMessageBridge) aLambdaS229S0300000_6.l1).getMLinkerSysKickOutContent();
            AudienceLeaveSourceEnum audienceLeaveSourceEnum = AudienceLeaveSourceEnum.AudienceLeave_Sys_Kick_Out;
            C313050C8u c313050C8u = (C313050C8u) aLambdaS229S0300000_6.l0;
            c291760BOx.getClass();
            multiLinkVoiceBaseGuestLinkWidget.Ij(C291760BOx.LIZJ(mLinkerSysKickOutContent, audienceLeaveSourceEnum, c313050C8u));
            LinkResultDialogFragmentV2 linkResultDialogFragmentV2Qi = ((MultiLinkVoiceBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).Qi();
            if (linkResultDialogFragmentV2Qi != null) {
                Context context2 = ((MultiLinkVoiceBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).context;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager2 = ((FragmentActivity) context2).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                linkResultDialogFragmentV2Qi.showNow(supportFragmentManager2, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        Context context = ((MultiLinkVoiceBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        LinkResultDialogFragment.Companion.getClass();
        String str = LinkResultDialogFragment.TAG;
        if (supportFragmentManager.findFragmentByTag(str) == null) {
            MultiLinkVoiceBaseGuestLinkWidget multiLinkVoiceBaseGuestLinkWidget = (MultiLinkVoiceBaseGuestLinkWidget) aLambdaS229S0300000_6.l2;
            C291760BOx c291760BOx = LinkResultDialogFragmentV2.Companion;
            ILeaveChannelResponse iLeaveChannelResponse = (ILeaveChannelResponse) aLambdaS229S0300000_6.l1;
            AudienceLeaveSourceEnum audienceLeaveSourceEnum = AudienceLeaveSourceEnum.AudienceLeave_Leave;
            C0BP1 c0bp1 = (C0BP1) aLambdaS229S0300000_6.l0;
            c291760BOx.getClass();
            multiLinkVoiceBaseGuestLinkWidget.Ij(C291760BOx.LIZ(iLeaveChannelResponse, audienceLeaveSourceEnum, c0bp1));
            LinkResultDialogFragmentV2 linkResultDialogFragmentV2Qi = ((MultiLinkVoiceBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).Qi();
            if (linkResultDialogFragmentV2Qi != null) {
                Context context2 = ((MultiLinkVoiceBaseGuestLinkWidget) aLambdaS229S0300000_6.l2).context;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager2 = ((FragmentActivity) context2).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                linkResultDialogFragmentV2Qi.showNow(supportFragmentManager2, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        if (((C295300Bb3) aLambdaS229S0300000_6.l2).a == 0 && ((LinkPlayerInfo) aLambdaS229S0300000_6.l1).isAnonymous) {
            ALogger.i("ttlive_pk_guest_view_holder", "click on the anonymous user avatar for apply , do not pull up the profile card");
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a6));
        } else {
            RxBus rxBusLIZJ = RxBus.LIZJ();
            UserProfileEvent userProfileEvent = new UserProfileEvent((User) aLambdaS229S0300000_6.l0);
            userProfileEvent.setClickUserPosition("pk_linked_audience");
            userProfileEvent.setReportSource("audience_audio");
            userProfileEvent.setReportType("data_card_linked_audience");
            rxBusLIZJ.LIZ(userProfileEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        int nextItem;
        C275840Akl c275840Akl;
        List<Long> list;
        AbstractC272200Aet abstractC272200Aet;
        LiveVerticalViewPager liveVerticalViewPager;
        Room room = (Room) obj;
        Intrinsics.checkNotNullParameter(room, "room");
        C272640Afb c272640Afb = (C272640Afb) aLambdaS229S0300000_6.l0;
        if (c272640Afb.LJIIIIZZ == 0) {
            c272640Afb.LJIIIIZZ = System.currentTimeMillis() - ((C272640Afb) aLambdaS229S0300000_6.l0).LJI;
        }
        C271670Ae2 c271670Ae2LJ = ((C272650Afc) aLambdaS229S0300000_6.l2).LJ();
        if (c271670Ae2LJ != null && (liveVerticalViewPager = c271670Ae2LJ.LJ) != null) {
            nextItem = liveVerticalViewPager.getNextItem();
        } else {
            nextItem = -1;
        }
        if (room.getId() != ((Room) ((List) aLambdaS229S0300000_6.l1).get(nextItem)).getId()) {
            C271670Ae2 c271670Ae2LJ2 = ((C272650Afc) aLambdaS229S0300000_6.l2).LJ();
            if (c271670Ae2LJ2 != null && (abstractC272200Aet = c271670Ae2LJ2.LIZJ) != null) {
                abstractC272200Aet.LJJIZ(room.getId());
            }
            ((C272640Afb) aLambdaS229S0300000_6.l0).LJFF++;
            C271670Ae2 c271670Ae2LJ3 = ((C272650Afc) aLambdaS229S0300000_6.l2).LJ();
            if (c271670Ae2LJ3 != null && (c275840Akl = c271670Ae2LJ3.LIZLLL) != null && (list = c275840Akl.q) != null) {
                ((ArrayList) list).add(Long.valueOf(room.getId()));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        int iOptInt;
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject != null && (iOptInt = jSONObject.optInt("insert_position", -1)) > 0) {
            LiveInnerTabGuideManager liveInnerTabGuideManager = (LiveInnerTabGuideManager) C183P.LIZIZ((Fragment) aLambdaS229S0300000_6.l1, null).LIZ(LiveInnerTabGuideManager.class);
            ActivityResultCaller activityResultCaller = (Fragment) aLambdaS229S0300000_6.l1;
            if (activityResultCaller instanceof C04ZZ) {
                liveInnerTabGuideManager.b = (InterfaceC1117404In) aLambdaS229S0300000_6.l2;
            } else {
                Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment.LiveRoomListener");
                liveInnerTabGuideManager.b = (InterfaceC1117404In) activityResultCaller;
            }
            C183P.LIZLLL("LiveInnerTabGuideManager", liveInnerTabGuideManager);
            LiveInnerTabGuideManager.fl1();
            int iOptInt2 = 6;
            if (jSONObject != null) {
                iOptInt2 = jSONObject.optInt("auto_slide_timer", 6);
            }
            Bundle bundle = (Bundle) aLambdaS229S0300000_6.l0;
            if (bundle != null) {
                Fragment fragment = (Fragment) aLambdaS229S0300000_6.l1;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                liveInnerTabGuideManager.c = iOptInt;
                liveInnerTabGuideManager.d = iOptInt2;
                String string = bundle.getString("enter_from_merge");
                String str = "";
                if (string == null) {
                    string = "";
                }
                liveInnerTabGuideManager.h = string;
                String string2 = bundle.getString("enter_method");
                if (string2 != null) {
                    str = string2;
                }
                liveInnerTabGuideManager.i = str;
                FeedInnerCardApi feedInnerCardApi = (FeedInnerCardApi) LiveClient.get().getService(FeedInnerCardApi.class);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(liveInnerTabGuideManager.h);
                sb.append('-');
                sb.append(liveInnerTabGuideManager.i);
                RxUtilKt.LIZIZ(feedInnerCardApi.getFeedInnerCardResponse("homepage_tablive_often_watch_top", StringBuilderCache.release(sb), 1, 1, "inner_card").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(liveInnerTabGuideManager, fragment, 60), 315)), liveInnerTabGuideManager.o);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        String idString;
        String idString2;
        IBaseUser user;
        String idString3;
        IBaseUser user2;
        PluginProperty<Long> pluginProperty = LiveInfraPluginProperties.VIDEO_FRIEND_OPEN_PAIR_TIME;
        Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, lValueOf);
        ((VideoFriendPairDialog) aLambdaS229S0300000_6.l2).updateCoolingStatus();
        C0B5N callBack = ((VideoFriendPairDialog) aLambdaS229S0300000_6.l2).getCallBack();
        if (callBack != null) {
            callBack.LIZ((IPairUser) aLambdaS229S0300000_6.l0);
        }
        HashMap map = new HashMap();
        IBaseUser owner = ((IRoom) aLambdaS229S0300000_6.l1).getOwner();
        String str = "";
        if (owner == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        map.put("anchor_id", idString);
        map.put("room_id", String.valueOf(((IRoom) aLambdaS229S0300000_6.l1).getId()));
        map.put("live_type", "video_live");
        map.put("function_type", "party");
        ILinkPlayerInfoBridge guest = ((IPairUser) aLambdaS229S0300000_6.l0).getGuest();
        if (guest == null || (user2 = guest.getUser()) == null || (idString2 = user2.getIdString()) == null) {
            idString2 = "";
        }
        map.put("first_user_id", idString2);
        ILinkPlayerInfoBridge investor = ((IPairUser) aLambdaS229S0300000_6.l0).getInvestor();
        if (investor != null && (user = investor.getUser()) != null && (idString3 = user.getIdString()) != null) {
            str = idString3;
        }
        map.put("second_user_id", str);
        TalkRoomLogUtils.LJLZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_date_pairing_success_icon_click", map, new Object[0]);
        ((VideoFriendPairDialog) aLambdaS229S0300000_6.l2).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS229S0300000_6 aLambdaS229S0300000_6, Object obj) {
        Room room;
        Pair pair = (Pair) obj;
        ((DrawRoomListProvider) aLambdaS229S0300000_6.l2).LJJJJL().LJIJJLI(BaseFeedMonitor.RequestType.SERVICE_REQUEST_TYPE_REFRESH);
        if (pair == null) {
            InterfaceC278950Apm interfaceC278950Apm = (InterfaceC278950Apm) aLambdaS229S0300000_6.l0;
            if (interfaceC278950Apm != null) {
                interfaceC278950Apm.onSuccess(0);
            }
        } else {
            Object obj2 = pair.first;
            if (obj2 != null && !((List) obj2).isEmpty()) {
                InterfaceC277140Amr interfaceC277140Amr = (InterfaceC277140Amr) aLambdaS229S0300000_6.l1;
                if (interfaceC277140Amr != null && !interfaceC277140Amr.LIZ()) {
                    ((DrawRoomListProvider) aLambdaS229S0300000_6.l2).q.clear();
                    DrawRoomListProvider drawRoomListProvider = (DrawRoomListProvider) aLambdaS229S0300000_6.l2;
                    Object first = pair.first;
                    Intrinsics.checkNotNullExpressionValue(first, "first");
                    List list = (List) first;
                    Object second = pair.second;
                    Intrinsics.checkNotNullExpressionValue(second, "second");
                    FeedExtra feedExtra = (FeedExtra) second;
                    drawRoomListProvider.getClass();
                    if (C1125504Lq.LIZ.getValue().booleanValue() && !list.isEmpty()) {
                        HashSet<Long> hashSet = new HashSet<>();
                        int i = 0;
                        for (Object obj3 : list) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C0B2E c0b2e = ((FeedItem) obj3).item;
                            if ((c0b2e instanceof Room) && (room = (Room) c0b2e) != null) {
                                hashSet.add(Long.valueOf(room.getId()));
                            }
                            i = i2;
                        }
                        String str = feedExtra.c;
                        if (str != null && str.length() != 0 && str != null) {
                            HashMap<String, HashSet<Long>> map = drawRoomListProvider.o;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append('_');
                            sb.append(drawRoomListProvider.F);
                            map.put(StringBuilderCache.release(sb), hashSet);
                            HashMap<String, HashSet<Long>> map2 = drawRoomListProvider.q;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str);
                            sb2.append('_');
                            sb2.append(drawRoomListProvider.F);
                            map2.put(StringBuilderCache.release(sb2), hashSet);
                            drawRoomListProvider.F++;
                        }
                    }
                } else {
                    ((DrawRoomListProvider) aLambdaS229S0300000_6.l2).LJJLIIJ((FeedExtra) pair.second);
                    ((DrawRoomListProvider) aLambdaS229S0300000_6.l2).j.clear();
                    ((DrawRoomListProvider) aLambdaS229S0300000_6.l2).i.clear();
                    ((DrawRoomListProvider) aLambdaS229S0300000_6.l2).q.clear();
                    DrawRoomListProvider drawRoomListProvider2 = (DrawRoomListProvider) aLambdaS229S0300000_6.l2;
                    Object first2 = pair.first;
                    Intrinsics.checkNotNullExpressionValue(first2, "first");
                    Object second2 = pair.second;
                    Intrinsics.checkNotNullExpressionValue(second2, "second");
                    DrawRoomListProvider.LJJLIIIJJIZ(drawRoomListProvider2, (List) first2, (FeedExtra) second2, false, 0, true, false, 40);
                    if (((DrawRoomListProvider) aLambdaS229S0300000_6.l2).i.size() > 0) {
                        Room room2 = ((DrawRoomListProvider) aLambdaS229S0300000_6.l2).i.get(0);
                        Intrinsics.checkNotNullExpressionValue(room2, "get(...)");
                        Room room3 = room2;
                        User owner = room3.getOwner();
                        if (C280530AsK.LIZ(room3.getId()) && owner != null && C280530AsK.LIZIZ(owner.getIdStr())) {
                            ((DrawRoomListProvider) aLambdaS229S0300000_6.l2).f6813t = room3.getId();
                            DrawRoomListProvider drawRoomListProvider3 = (DrawRoomListProvider) aLambdaS229S0300000_6.l2;
                            String idStr = owner.getIdStr();
                            Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
                            drawRoomListProvider3.w = idStr;
                        }
                    }
                    ((DrawRoomListProvider) aLambdaS229S0300000_6.l2).LJJI();
                    InterfaceC278950Apm interfaceC278950Apm2 = (InterfaceC278950Apm) aLambdaS229S0300000_6.l0;
                    if (interfaceC278950Apm2 != null) {
                        interfaceC278950Apm2.onSuccess(Integer.valueOf(((DrawRoomListProvider) aLambdaS229S0300000_6.l2).size()));
                    }
                }
            } else {
                InterfaceC278950Apm interfaceC278950Apm3 = (InterfaceC278950Apm) aLambdaS229S0300000_6.l0;
                if (interfaceC278950Apm3 != null) {
                    interfaceC278950Apm3.onSuccess(0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S0300000_6(MultiLinkVideoBaseGuestLinkWidget multiLinkVideoBaseGuestLinkWidget, ILeaveChannelResponse iLeaveChannelResponse, C313080C8x c313080C8x, int i) {
        super(1);
        this.$t = i;
        this.l2 = multiLinkVideoBaseGuestLinkWidget;
        this.l1 = iLeaveChannelResponse;
        this.l0 = c313080C8x;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S0300000_6(MultiLinkVideoBaseGuestLinkWidget multiLinkVideoBaseGuestLinkWidget, ILinkerMessageBridge iLinkerMessageBridge, C313070C8w c313070C8w, int i) {
        super(1);
        this.$t = i;
        this.l2 = multiLinkVideoBaseGuestLinkWidget;
        this.l1 = iLinkerMessageBridge;
        this.l0 = c313070C8w;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S0300000_6(MultiLinkVoiceBaseGuestLinkWidget multiLinkVoiceBaseGuestLinkWidget, ILeaveChannelResponse iLeaveChannelResponse, C0BP1 c0bp1, int i) {
        super(1);
        this.$t = i;
        this.l2 = multiLinkVoiceBaseGuestLinkWidget;
        this.l1 = iLeaveChannelResponse;
        this.l0 = c0bp1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S0300000_6(MultiLinkVoiceBaseGuestLinkWidget multiLinkVoiceBaseGuestLinkWidget, ILinkerMessageBridge iLinkerMessageBridge, C313040C8t c313040C8t, int i) {
        super(1);
        this.$t = i;
        this.l2 = multiLinkVoiceBaseGuestLinkWidget;
        this.l1 = iLinkerMessageBridge;
        this.l0 = c313040C8t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S0300000_6(C295300Bb3 c295300Bb3, LinkPlayerInfo linkPlayerInfo, User user, int i) {
        super(1);
        this.$t = i;
        this.l2 = c295300Bb3;
        this.l1 = linkPlayerInfo;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S0300000_6(MultiLinkVoiceBaseGuestLinkWidget multiLinkVoiceBaseGuestLinkWidget, ILinkerMessageBridge iLinkerMessageBridge, C313050C8u c313050C8u, int i) {
        super(1);
        this.$t = i;
        this.l2 = multiLinkVoiceBaseGuestLinkWidget;
        this.l1 = iLinkerMessageBridge;
        this.l0 = c313050C8u;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S0300000_6(LiveEndTitleWidget liveEndTitleWidget, Boolean bool, Long l, int i) {
        super(1);
        this.$t = i;
        this.l2 = liveEndTitleWidget;
        this.l1 = bool;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS229S0300000_6(MultiLinkVideoBaseGuestLinkWidget multiLinkVideoBaseGuestLinkWidget, ILinkerMessageBridge iLinkerMessageBridge, C313060C8v c313060C8v, int i) {
        super(1);
        this.$t = i;
        this.l2 = multiLinkVideoBaseGuestLinkWidget;
        this.l1 = iLinkerMessageBridge;
        this.l0 = c313060C8v;
    }
}
