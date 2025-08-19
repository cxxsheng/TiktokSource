package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC925730a5Y;
import X.AnonymousClass1153;
import X.C0XNL;
import X.C1485210odw;
import X.C16EO;
import X.C269030AZm;
import X.C909390ZfC;
import X.C915890Zpg;
import X.C917290Zrw;
import X.C922050Zzc;
import X.C923510a1y;
import X.C925590a5K;
import X.InterfaceC1616790s4A;
import Y.AConsumerS109S0100000_22;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.LivePreviewInteractConfig;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiments.LiveFeedHWLayerOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.widget.interactwidget.PreviewInteractGroupWidget;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.live.vs.VSLogHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes16.dex */
public class LivePreviewNickNameWidget extends AbstractC925730a5Y {
    public DmtTextView o;
    public ImageView p;
    public ImageView q;
    public DmtTextView r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public Aweme f10164t;
    public Room u;
    public boolean v;
    public final IAdSupportService w = LiveAdSupportService.LJIJ();
    public final Function1<? super String, Unit> x = new ALambdaS906S0100000_22(this, 430);

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2227;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewNickNameWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        return true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.ujt;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
    }

    public Function1<String, Unit> wi() {
        return this.x;
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final String getPreviewClientComponentKey() {
        IPreviewClientComponentKey.INSTANCE.getClass();
        return IPreviewClientComponentKey.LIZLLL;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        super.Zh();
        Disposable disposable = this.s;
        if (disposable != null) {
            disposable.dispose();
        }
        ImageView imageView = this.q;
        if (imageView != null) {
            C915890Zpg.LIZLLL(imageView);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        DmtTextView dmtTextView = this.o;
        if (dmtTextView != null) {
            dmtTextView.setAlpha(1.0f);
        }
        DmtTextView dmtTextView2 = this.o;
        if (dmtTextView2 != null) {
            dmtTextView2.setTranslationY(0.0f);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        ViewGroup viewGroup;
        this.f10164t = null;
        this.u = null;
        this.v = false;
        ImageView imageView = this.q;
        if (imageView != null) {
            C915890Zpg.LIZLLL(imageView);
        }
        EventBusWrapper.unregister(this);
        if (LiveFeedHWLayerOpt.LIZLLL() && (viewGroup = this.containerView) != null) {
            viewGroup.setLayerType(0, null);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void gi() {
        super.gi();
        ImageView imageView = this.q;
        if (imageView != null && imageView.getVisibility() == 0) {
            Ai(true);
        }
        ImageView imageView2 = this.p;
        if (imageView2 != null && imageView2.getVisibility() == 0) {
            AnonymousClass1153.LIZJ("video_play_page", "video_feed");
        }
    }

    public final boolean vi() {
        Room room = this.u;
        if (((room != null && room.isMergeVSRoom()) || C923510a1y.LIZ().LIZIZ() || yi()) && AccountProxyService.userService().isLogin()) {
            return true;
        }
        return false;
    }

    public final boolean yi() {
        Room roomLIZ;
        AwemeRawAd awemeRawAdLIZIZ;
        boolean z = Eh().B;
        Aweme aweme = this.f10164t;
        if (aweme != null) {
            roomLIZ = AwemeUtilsKt.LIZ(aweme);
        } else {
            roomLIZ = null;
        }
        IPreviewClientComponentKey.INSTANCE.getClass();
        if (!C925590a5K.LIZ(roomLIZ, IPreviewClientComponentKey.LJIIJ, z, false) || ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.f10164t)) != null && awemeRawAdLIZIZ.isHardAd())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        DmtTextView dmtTextView;
        ImageView imageView;
        PublishSubject publishSubjectOnEvent;
        super.Wh();
        ViewGroup viewGroup = this.containerView;
        DmtTextView dmtTextView2 = null;
        if (viewGroup != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2lr_res_0x7f0ab9e6);
        } else {
            dmtTextView = null;
        }
        this.o = dmtTextView;
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.o5k);
        } else {
            imageView = null;
        }
        this.p = imageView;
        ViewGroup viewGroup3 = this.containerView;
        if (viewGroup3 != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id._3kx_res_0x7f0ac014);
        }
        this.r = dmtTextView2;
        Eh().r = new ALambdaS906S0100000_22(this, 428);
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AZk1 = Eh().Zk1();
        if (interfaceC1616790s4AZk1 != null && (publishSubjectOnEvent = interfaceC1616790s4AZk1.onEvent()) != null) {
            publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 429), 204));
        }
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        C922050Zzc unRecyclableData;
        super.Yh();
        if (C923510a1y.LIZ().LIZIZ() && (unRecyclableData = getUnRecyclableData()) != null && !unRecyclableData.LIZ) {
            Disposable disposable = this.s;
            if (disposable != null) {
                disposable.dispose();
            }
            this.s = Observable.timer(C923510a1y.LIZ().LIZ(), TimeUnit.SECONDS).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 431), 204));
            return;
        }
        ui();
    }

    public final void ui() {
        Integer numValueOf;
        User owner;
        FollowInfo followInfo;
        if (!vi()) {
            ImageView imageView = this.q;
            if (imageView != null) {
                C915890Zpg.LIZLLL(imageView);
                return;
            }
            return;
        }
        ImageView imageView2 = this.q;
        if (imageView2 != null) {
            C915890Zpg.LJFF(imageView2);
        }
        ImageView imageView3 = this.q;
        if (imageView3 != null) {
            imageView3.setClickable(true);
        }
        zi(true);
        Room room = this.u;
        if (room != null && (owner = room.getOwner()) != null && (followInfo = owner.getFollowInfo()) != null) {
            numValueOf = Integer.valueOf((int) followInfo.followStatus);
        } else {
            numValueOf = null;
        }
        Ci(numValueOf);
        ImageView imageView4 = this.q;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.feed.widget.LivePreviewNickNameWidget$bindFollow$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, LivePreviewNickNameWidget$bindFollow$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(LivePreviewNickNameWidget$bindFollow$1 livePreviewNickNameWidget$bindFollow$1, View view) {
                    User owner2;
                    String uid;
                    String str;
                    ILiveOuterService iLiveOuterServiceLLLLLLIL;
                    ILive live;
                    String secUid;
                    Observable<C1485210odw> observableSubscribeOn;
                    Observable<C1485210odw> observableObserveOn;
                    livePreviewNickNameWidget$bindFollow$1.a.zi(false);
                    livePreviewNickNameWidget$bindFollow$1.a.Ai(false);
                    LivePreviewNickNameWidget livePreviewNickNameWidget = livePreviewNickNameWidget$bindFollow$1.a;
                    Aweme aweme = livePreviewNickNameWidget.f10164t;
                    String simpleName = null;
                    if (aweme != null && !aweme.isDelete()) {
                        Room room2 = livePreviewNickNameWidget.u;
                        if (room2 != null) {
                            owner2 = room2.getOwner();
                        } else {
                            owner2 = null;
                        }
                        com.ss.android.ugc.aweme.profile.model.User userLIZJ = C269030AZm.LIZJ(owner2);
                        if (userLIZJ != null) {
                            uid = userLIZJ.getUid();
                        } else {
                            uid = null;
                        }
                        if (!TextUtils.equals(uid, AccountProxyService.userService().getCurUserId())) {
                            if (!NetworkStateManager.getInstance().LIZ()) {
                                DmtToast.makeNegativeToast(livePreviewNickNameWidget.context, R.string.network_unavailable).show();
                            } else {
                                if (livePreviewNickNameWidget.yi()) {
                                    str = "preview_feed_v2";
                                } else {
                                    str = "preview_feed";
                                }
                                livePreviewNickNameWidget.v = true;
                                Room room3 = livePreviewNickNameWidget.u;
                                if (room3 != null && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null) {
                                    String ownerUserIdString = room3.getOwnerUserIdString();
                                    long roomId = room3.getRoomId();
                                    User owner3 = room3.getOwner();
                                    if (owner3 != null) {
                                        secUid = owner3.getSecUid();
                                    } else {
                                        secUid = null;
                                    }
                                    Observable<C1485210odw> followService = live.getFollowService(ownerUserIdString, roomId, secUid, str, MapsKt__MapsKt.hashMapOf(TuplesKt.to("report_from_pre", "13"), TuplesKt.to("report_from_label", "16"), TuplesKt.to("report_from_action", "1601")));
                                    if (followService != null && (observableSubscribeOn = followService.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                                        observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(livePreviewNickNameWidget, 426), 204), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(livePreviewNickNameWidget, 427), 204));
                                    }
                                }
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(livePreviewNickNameWidget$bindFollow$1.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.LivePreviewNickNameWidget$bindFollow$1", "com_ss_android_ugc_aweme_feed_widget_LivePreviewNickNameWidget$bindFollow$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        ImageView imageView5 = this.q;
        if (imageView5 != null) {
            ViewCompat.setAccessibilityDelegate(imageView5, new AccessibilityDelegateCompat() { // from class: X.07We
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                    info.setContentDescription("关注");
                }
            });
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Sh(int i) {
        super.Sh(i);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Uh(int i) {
        super.Uh(i);
    }

    public final void Ci(Integer num) {
        ImageView imageView;
        LottieAnimationView lottieAnimationView;
        if (num != null && (num.intValue() == 0 || num.intValue() == 3)) {
            ImageView imageView2 = this.q;
            if ((imageView2 instanceof LottieAnimationView) && (lottieAnimationView = (LottieAnimationView) imageView2) != null) {
                lottieAnimationView.setProgress(0.0f);
            }
            ImageView imageView3 = this.q;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            ImageView imageView4 = this.q;
            if (imageView4 != null) {
                imageView4.setClickable(true);
                return;
            }
            return;
        }
        if (this.v || (imageView = this.q) == null) {
            return;
        }
        imageView.setVisibility(8);
    }

    public final void Ai(boolean z) {
        if (yi()) {
            ImageView imageView = this.q;
            if (imageView != null && imageView.getVisibility() == 8) {
                return;
            }
            if (z && PreviewInteractGroupWidget.p.getEnable()) {
                C917290Zrw.LIZ(false, this.f10164t, Eh(), "livesdk_preview_stream_follow_icon_show", null);
            }
            if (z) {
                Function2<String, HashMap<String, String>, Unit> previewMobAction = Eh().getPreviewMobAction();
                if (previewMobAction == null) {
                    return;
                }
                previewMobAction.invoke("livesdk_preview_guide_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("module_name", "follow_btn")));
                return;
            }
            Function2<String, HashMap<String, String>, Unit> previewMobAction2 = Eh().getPreviewMobAction();
            if (previewMobAction2 == null) {
                return;
            }
            previewMobAction2.invoke("livesdk_preview_guide_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("module_name", "follow_btn")));
        }
    }

    @Subscribe
    public final void onFollowEvent(FollowStatus followStatus) {
        ImageView imageView;
        User owner;
        FollowInfo followInfo;
        com.ss.android.ugc.aweme.profile.model.User author;
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        if (!TextUtils.equals(C16EO.LIZJ(this.f10164t), followStatus.getUserId())) {
            return;
        }
        Aweme aweme = this.f10164t;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            author.setFollowStatus(followStatus.getFollowStatus());
        }
        Room room = this.u;
        if (room != null && (owner = room.getOwner()) != null && (followInfo = owner.getFollowInfo()) != null) {
            followInfo.followStatus = followStatus.getFollowStatus();
        }
        if (vi()) {
            Ci(Integer.valueOf(followStatus.getFollowStatus()));
            if (followStatus.getFollowStatus() != 0 && followStatus.getFollowStatus() != 3 && (imageView = this.q) != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    imageView.setAccessibilityPaneTitle("关注成功");
                } else {
                    imageView.announceForAccessibility("关注成功");
                }
            }
        }
    }

    public final void zi(boolean z) {
        String requestId;
        String aid;
        String liveReaSon;
        VSLogHelper vSLogHelper;
        HashMap<String, String> map;
        Set<Map.Entry<String, String>> setEntrySet;
        Room roomLIZ;
        Room room = this.u;
        if (room != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("anchor_id", room.getOwnerUserIdString());
            eventMapBuilderNewBuilder.appendParam("room_id", room.getId());
            eventMapBuilderNewBuilder.appendParam("enter_from", Eh().j);
            LivePreviewInteractConfig livePreviewInteractConfig = PreviewInteractGroupWidget.p;
            if (PreviewInteractGroupWidget.p.getEnable()) {
                eventMapBuilderNewBuilder.appendParam("action_stream_type", "preview_stream");
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", Eh().j);
            String str = "live_cell";
            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            Aweme aweme = this.f10164t;
            String ownerUserIdString = null;
            if (aweme != null) {
                requestId = aweme.getRequestId();
            } else {
                requestId = null;
            }
            eventMapBuilderNewBuilder.appendParam("request_id", requestId);
            Aweme aweme2 = this.f10164t;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("log_pb", C16EO.LJIJ(aid));
            Aweme aweme3 = this.f10164t;
            if (aweme3 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme3)) != null) {
                eventMapBuilderNewBuilder.appendParam("visibility_range", roomLIZ.visibilityRange);
            }
            Room room2 = this.u;
            if (room2 != null && room2.isMergeVSRoom()) {
                eventMapBuilderNewBuilder.appendParam("scene_id", "1001");
                Aweme aweme4 = this.f10164t;
                if (aweme4 == null || (liveReaSon = aweme4.getLiveReaSon()) == null) {
                    liveReaSon = "";
                }
                eventMapBuilderNewBuilder.appendParam("live_reason", liveReaSon);
                C909390ZfC c909390ZfC = (C909390ZfC) Nh(C909390ZfC.class);
                if (c909390ZfC != null && (vSLogHelper = c909390ZfC.c) != null && (map = vSLogHelper.LIZJ) != null && (setEntrySet = map.entrySet()) != null) {
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            if (z) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_cell_follow_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.LivePreviewNickNameWidget", "com.ss.android.ugc.aweme.feed.widget.LivePreviewNickNameWidget", "mobCommonFollow", "(Z)V", "0");
                return;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_cell_follow_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.LivePreviewNickNameWidget", "com.ss.android.ugc.aweme.feed.widget.LivePreviewNickNameWidget", "mobCommonFollow", "(Z)V", "0");
            if (yi()) {
                str = "live";
            }
            eventMapBuilderNewBuilder.appendParam("event_page", str);
            Room room3 = this.u;
            if (room3 != null) {
                ownerUserIdString = room3.getOwnerUserIdString();
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", ownerUserIdString);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_follow", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.LivePreviewNickNameWidget", "com.ss.android.ugc.aweme.feed.widget.LivePreviewNickNameWidget", "mobCommonFollow", "(Z)V", "0");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x01b9  */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Qh(com.bytedance.android.livesdkapi.depend.model.live.Room r13) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewNickNameWidget.Qh(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void xi(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewNickNameWidget.xi(java.lang.String):void");
    }
}
