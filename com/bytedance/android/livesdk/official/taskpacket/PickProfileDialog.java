package com.bytedance.android.livesdk.official.taskpacket;

import X.C0C7G;
import X.C0XNL;
import X.C1485210odw;
import X.C1486070ofK;
import X.C1929207aJ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1448280ngN;
import X.InterfaceC1485280oe3;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.setting.CoreSettingUtil;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.FollowLog;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdk.official.taskpacket.PickProfileDialog;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.user.FollowWithVerifyParams;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;

/* loaded from: classes34.dex */
public class PickProfileDialog extends BaseLiveDialog implements View.OnClickListener {
    public boolean isPickTop;
    public Activity mActivity;
    public User mAnchor;
    public TextView mFollowView;
    public boolean mIsFollowing;
    public boolean mIsViewValid;
    public Room mRoom;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_official_taskpacket_PickProfileDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsViewValid = true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.mIsViewValid = false;
        super.onDetachedFromWindow();
    }

    private void onClickFollow() {
        Object obj;
        Object obj2;
        if (!((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "live_detail");
            bundle.putString("action_type", "follow");
            bundle.putString("source", "live");
            bundle.putString("v1_source", "follow");
            InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
            Context context = getContext();
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(CoreSettingUtil.getLoginPromptForFollow());
            builder.setImageUrl(CoreSettingUtil.getLoginImageForFollow());
            builder.setEnterFrom("live_detail");
            builder.setActionType("follow");
            builder.setSource("live");
            builder.setFromType(-1);
            ((UserCenter) interfaceC1485280oe3LJIIIIZZ).login(context, builder.build()).subscribe(new LiveEmptyObserver());
            return;
        }
        if (this.mIsFollowing) {
            return;
        }
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ2 = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
        FollowWithVerifyParams.Builder builder2 = new FollowWithVerifyParams.Builder();
        builder2.setUserId(this.mAnchor.getIdStr());
        FollowWithVerifyParams.Builder builder3 = builder2;
        builder3.setRequestId(this.mRoom.getRequestId());
        builder3.setEnterLiveSource("live_detail");
        builder3.setFromLabel("live_follow_popup");
        builder3.setRoomId(this.mRoom.getId());
        builder3.setRoomLabels(this.mRoom.getLabels());
        FollowWithVerifyParams.Builder builder4 = builder3;
        builder4.setActivity(this.mActivity);
        FollowWithVerifyParams.Builder builder5 = builder4;
        builder5.setPage("live_detail");
        FollowWithVerifyParams.Builder builder6 = builder5;
        builder6.setScene("follow");
        ((UserCenter) interfaceC1485280oe3LJIIIIZZ2).followWithRobotVerify(builder6.build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C1485210odw>() { // from class: X.06cC
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                PickProfileDialog pickProfileDialog = this.a;
                if (!pickProfileDialog.mIsViewValid) {
                    return;
                }
                pickProfileDialog.mIsFollowing = false;
                ExceptionUtils.handleException(pickProfileDialog.getContext(), th);
            }

            @Override // io.reactivex.Observer
            public final void onNext(C1485210odw c1485210odw) {
                PickProfileDialog pickProfileDialog = this.a;
                if (pickProfileDialog.mIsViewValid) {
                    pickProfileDialog.mIsFollowing = false;
                    pickProfileDialog.mFollowView.setText(R.string.__res_0x7f119a11);
                    this.a.dismiss();
                }
            }
        });
        this.mIsFollowing = true;
        long jIntValue = InterfaceC1448280ngN.LIZIZ.getValue().intValue();
        HashMap map = new HashMap();
        map.put("follow_notice_duration", String.valueOf(jIntValue));
        map.put("growth_deepevent", String.valueOf(1));
        map.put("live_type", C0C7G.LIZ(this.mRoom.getStreamType()));
        map.putAll(C0C7G.LIZIZ(this.mRoom));
        boolean zIsPlayingGame = ((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).isPlayingGame();
        String str = ProfileManager.VERSION;
        if (!zIsPlayingGame) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_gaming", obj);
        if (!LivePluginProperties.LIVE_IS_CLEAR_SCREEN_OPTIMIZE.LIZ().booleanValue()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_screen_clear", obj2);
        C1929207aJ c1929207aJKl1 = C1929207aJ.kl1();
        if (c1929207aJKl1 != null && c1929207aJKl1.jl1().getValue() != null) {
            map.put("game_id", String.valueOf(c1929207aJKl1.jl1().getValue().LJIILL()));
            map.put("game_name", String.valueOf(c1929207aJKl1.jl1().getValue().LJIILLIIL()));
        }
        map.put("connection_type", ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkConnectionType());
        map.put("anchor_cnt", ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getLinkAnchorCount());
        if (RoomContext.vo1() == null) {
            map.put("if_clear_mode", "0");
        } else {
            if (!RoomContext.vo1().LJI().getValue().booleanValue()) {
                str = "0";
            }
            map.put("if_clear_mode", str);
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_interact";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLog("livesdk_follow", map, new FollowLog("live_follow_popup", this.mAnchor.getIdString()), c274780Aj3, Room.class, RecommendSourceLog.class, LiveAdLog.inst(), LiveEndPageLog.class);
    }

    public void com_bytedance_android_livesdk_official_taskpacket_PickProfileDialog__onClick$___twin___(View view) {
        if (view.getId() == R.id.jbj) {
            onClickFollow();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3a53);
        ImageView imageView = (ImageView) findViewById(R.id.avatar);
        TextView textView = (TextView) findViewById(R.id.ob2);
        TextView textView2 = (TextView) findViewById(R.id.jbj);
        this.mFollowView = textView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        LiveImageUtils.LJIJJLI(imageView, this.mAnchor.getAvatarThumb(), R.drawable.__res_0x7f086d28);
        textView.setText(this.mAnchor.getNickName());
        View viewFindViewById = findViewById(R.id.gcm);
        if (this.isPickTop) {
            i = 0;
        } else {
            i = 8;
        }
        UIUtils.setViewVisibility(viewFindViewById, i);
    }

    public static void com_bytedance_android_livesdk_official_taskpacket_PickProfileDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(PickProfileDialog pickProfileDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_official_taskpacket_PickProfileDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(pickProfileDialog, view);
        } else {
            OperateMonitor.onClick(view, pickProfileDialog.getClass().getName());
            com_bytedance_android_livesdk_official_taskpacket_PickProfileDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(pickProfileDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_official_taskpacket_PickProfileDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(PickProfileDialog pickProfileDialog, View view) {
        String simpleName;
        pickProfileDialog.com_bytedance_android_livesdk_official_taskpacket_PickProfileDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(pickProfileDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.off4.tas31.PickProfileDialog", "com_bytedance_android_livesdk_official_taskpacket_PickProfileDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public PickProfileDialog(Activity activity, Room room, boolean z) {
        super(activity, true);
        this.mActivity = activity;
        this.mRoom = room;
        this.mAnchor = room.getOwner();
        this.isPickTop = z;
    }
}
