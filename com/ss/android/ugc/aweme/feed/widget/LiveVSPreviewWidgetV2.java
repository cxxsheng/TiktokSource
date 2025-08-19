package com.ss.android.ugc.aweme.feed.widget;

import O.O;
import X.AbstractC916380ZqT;
import X.AbstractC925730a5Y;
import X.C0ZO6;
import X.C0ZVG;
import X.C1EWD;
import X.C413970G4y;
import X.C905040ZVr;
import X.C907960Zct;
import X.C908710Ze6;
import X.C909320Zf5;
import X.C909380ZfB;
import X.C909390ZfC;
import X.C916400ZqV;
import X.C916450Zqa;
import X.C916460Zqb;
import X.C916480Zqd;
import X.C920120ZwV;
import X.InterfaceC1616790s4A;
import X.InterfaceC920150ZwY;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.collection.RenamedLruCache;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.ShowMultiCameraMessage;
import com.bytedance.android.livesdkapi.depend.message.VsScheduleMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.live.vs.VSPVApi;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LiveVSPreviewWidgetV2;
import com.ss.android.ugc.aweme.live.vs.VSLogHelper;
import com.ss.android.ugc.aweme.live.vs.VSPreviewProgress;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.stream.IStreamMessage;
import com.ss.ugc.live.sdk.message.stream.IStreamMessageListener;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes16.dex */
public final class LiveVSPreviewWidgetV2 extends AbstractC925730a5Y {
    public AbstractC916380ZqT o;
    public C0ZVG p;
    public C909390ZfC q;
    public Aweme r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f10170t;
    public boolean x;
    public boolean y;
    public EpisodeHighLight z;
    public long u = System.currentTimeMillis();
    public int v = -1;
    public long w = -1;
    public final C916450Zqa A = new IStreamMessageListener() { // from class: X.0Zqa
        @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageListener
        public final void onConsumeMessage(IStreamMessage iStreamMessage) {
            AbstractC916380ZqT abstractC916380ZqT;
            if (iStreamMessage != null && (abstractC916380ZqT = this.a.o) != null) {
                abstractC916380ZqT.LJIIZILJ(iStreamMessage);
            }
        }
    };
    public final C909380ZfB B = new OnMessageListener() { // from class: X.0ZfB
        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
        public final void onMessage(IMessage iMessage) {
            String idStr;
            long id;
            VSLogHelper vSLogHelper;
            HashMap<String, String> map;
            Set<Map.Entry<String, String>> setEntrySet;
            User owner;
            User user;
            VSLogHelper vSLogHelper2;
            if (iMessage != null) {
                if (iMessage instanceof VsScheduleMessage) {
                    VsScheduleMessage vsScheduleMessage = (VsScheduleMessage) iMessage;
                    if (vsScheduleMessage.getAction() == 1) {
                        C909390ZfC c909390ZfC = this.a.q;
                        String str = "";
                        if (c909390ZfC != null && (vSLogHelper2 = c909390ZfC.c) != null) {
                            String strValueOf = String.valueOf(vsScheduleMessage.getContentId());
                            HashMap<String, String> map2 = vSLogHelper2.LIZ;
                            if (strValueOf == null) {
                                strValueOf = "";
                            }
                            map2.put("vs_content_id", strValueOf);
                        }
                        LiveVSPreviewWidgetV2 liveVSPreviewWidgetV2 = this.a;
                        long contentId = vsScheduleMessage.getContentId();
                        liveVSPreviewWidgetV2.getClass();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("vs_content_id", String.valueOf(contentId));
                        eventMapBuilderNewBuilder.appendParam("enter_from_merge", liveVSPreviewWidgetV2.Eh().j);
                        eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
                        eventMapBuilderNewBuilder.appendParam("action_type", "click");
                        Room roomUi = liveVSPreviewWidgetV2.ui();
                        if (roomUi == null || (owner = roomUi.getOwner()) == null || (user = AwemeUtilsKt.toUser(owner)) == null || (idStr = user.getIdStr()) == null) {
                            idStr = "0";
                        }
                        eventMapBuilderNewBuilder.appendParam("anchor_id", idStr);
                        Room roomUi2 = liveVSPreviewWidgetV2.ui();
                        if (roomUi2 != null) {
                            id = roomUi2.getId();
                        } else {
                            id = 0;
                        }
                        eventMapBuilderNewBuilder.appendParam("room_id", String.valueOf(id));
                        Aweme aweme = liveVSPreviewWidgetV2.r;
                        Intrinsics.checkNotNull(aweme);
                        eventMapBuilderNewBuilder.appendParam("request_id", aweme.getRequestId());
                        Aweme aweme2 = liveVSPreviewWidgetV2.r;
                        Intrinsics.checkNotNull(aweme2);
                        eventMapBuilderNewBuilder.appendParam("log_pb", aweme2.logPb);
                        Aweme aweme3 = liveVSPreviewWidgetV2.r;
                        Intrinsics.checkNotNull(aweme3);
                        String aid = aweme3.getAid();
                        if (aid != null) {
                            str = aid;
                        }
                        eventMapBuilderNewBuilder.appendParam("video_id", str);
                        C909390ZfC c909390ZfC2 = liveVSPreviewWidgetV2.q;
                        if (c909390ZfC2 != null && (vSLogHelper = c909390ZfC2.c) != null && (map = vSLogHelper.LIZJ) != null && (setEntrySet = map.entrySet()) != null) {
                            Iterator<T> it = setEntrySet.iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                            }
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_content_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.LiveVSPreviewWidgetV2", "com.ss.android.ugc.aweme.feed.widget.LiveVSPreviewWidgetV2", "logContentChanged", "(J)V", "0");
                    }
                }
                AbstractC916380ZqT abstractC916380ZqT = this.a.o;
                if (abstractC916380ZqT != null) {
                    abstractC916380ZqT.LJIIZILJ(iMessage);
                }
            }
        }
    };
    public final C908710Ze6 C = new OnMessageListener() { // from class: X.0Ze6
        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
        public final void onMessage(IMessage iMessage) {
            Room roomUi;
            EpisodeExtraInfo episodeExtraInfo;
            VSCameraInfo vSCameraInfo;
            if (iMessage != null && (iMessage instanceof ShowMultiCameraMessage) && C907960Zct.LIZLLL(this.a.ui()) && (roomUi = this.a.ui()) != null && (episodeExtraInfo = roomUi.episodeExtra) != null && (vSCameraInfo = episodeExtraInfo.priorityCameraInfo) != null) {
                long j = vSCameraInfo.cameraId;
                List<IVSCameraInfo> list = ((ShowMultiCameraMessage) iMessage).cameraInfos;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((IVSCameraInfo) next).getCameraId() == j) {
                            if (next != null) {
                                return;
                            }
                        }
                    }
                }
                LiveVSPreviewWidgetV2 liveVSPreviewWidgetV2 = this.a;
                EventBusWrapper.post(new C0LNJ(liveVSPreviewWidgetV2.Eh().j, -1, liveVSPreviewWidgetV2.r, "draw"));
            }
        }
    };

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LiveVsPreviewWidgetV2";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        return true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.root_view;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        AbstractC916380ZqT abstractC916380ZqT = this.o;
        if (abstractC916380ZqT != null) {
            abstractC916380ZqT.LJIILLIIL();
        }
    }

    public final long vi() {
        long j;
        Room roomUi = ui();
        if (roomUi != null) {
            j = roomUi.startTime;
        } else {
            j = 0;
        }
        return j * 1000;
    }

    public final Room ui() {
        IRoom liveRoom;
        Aweme aweme = this.r;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            return com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.toRoom(liveRoom);
        }
        return null;
    }

    public final boolean wi() {
        String str = Eh().j;
        if (!Intrinsics.areEqual(str, "homepage_follow") && !Intrinsics.areEqual(str, "homepage_follow_ecom") && !Intrinsics.areEqual(str, "homepage_ecom_follow")) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        String str;
        IRoom liveRoom;
        super.Yh();
        if (!TextUtils.isEmpty(Eh().j)) {
            FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
            String str2 = Eh().j;
            companion.getClass();
            FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(str2);
            if (fpsMonitorLIZ != null) {
                Aweme aweme = this.r;
                if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null && liveRoom.isMergeVSRoom()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                fpsMonitorLIZ.LIZ(str, "is_vs_preview");
            }
        }
        AbstractC916380ZqT abstractC916380ZqT = this.o;
        if (abstractC916380ZqT != null) {
            abstractC916380ZqT.LJIILJJIL();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        EpisodeHighLight episodeHighLight;
        long roomId;
        super.Zh();
        int i = this.v;
        if ((i == 1 || i == 2) && (episodeHighLight = this.z) != null) {
            Room roomUi = ui();
            if (roomUi != null) {
                roomId = roomUi.getRoomId();
            } else {
                roomId = 0;
            }
            long j = this.u;
            Keva repo = Keva.getRepo("ttlive_vs_live_preview_progress_for_highlight");
            Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
            String strValueOf = String.valueOf(roomId);
            String strValueOf2 = String.valueOf(episodeHighLight.location);
            String str = "";
            if (strValueOf2 == null) {
                strValueOf2 = "";
            }
            try {
                String json = GsonUtil.toJson(new VSPreviewProgress(j, strValueOf2));
                Intrinsics.checkNotNull(json);
                str = json;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.vs.vsp1", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            }
            repo.storeString(strValueOf, str);
        }
        AbstractC916380ZqT abstractC916380ZqT = this.o;
        if (abstractC916380ZqT != null) {
            abstractC916380ZqT.LJIILL();
        }
        this.x = false;
        this.y = false;
        C0ZVG c0zvg = this.p;
        if (c0zvg != null) {
            c0zvg.l = false;
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        EventBusWrapper.unregister(this);
        FrameLayout frameLayout = this.f10170t;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        FrameLayout frameLayout2 = this.f10170t;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        AbstractC916380ZqT abstractC916380ZqT = this.o;
        if (abstractC916380ZqT != null) {
            abstractC916380ZqT.LJIJI();
        }
        this.o = null;
        C909390ZfC c909390ZfC = this.q;
        if (c909390ZfC != null) {
            c909390ZfC.b = null;
            c909390ZfC.c = null;
        }
        int intType = MessageType.MATCH_AGAINST_SCORE_MESSAGE.getIntType();
        C916450Zqa listener = this.A;
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if (interfaceC920150ZwY != null) {
            interfaceC920150ZwY.LJ(intType, listener);
        }
        oi(MessageType.VS_SCHEDULE_MESSAGE.getIntType(), this.B);
        oi(MessageType.SHOW_VS_CAMERA_MESSAGE.getIntType(), this.C);
        yi(-1);
        this.w = -1L;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        super.Wh();
        this.p = (C0ZVG) Nh(C0ZVG.class);
        this.q = (C909390ZfC) Nh(C909390ZfC.class);
        ViewGroup viewGroup = this.containerView;
        FrameLayout frameLayout = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.j8a);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.i9d);
        }
        this.f10170t = frameLayout;
        C0ZVG c0zvg = this.p;
        if (c0zvg != null && (interfaceC1616790s4ABl1 = c0zvg.bl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 443), 165))) != null) {
            autoDispose(disposableSubscribe);
        }
        Disposable disposableSubscribe2 = Eh().il1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 444), 165));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        autoDispose(disposableSubscribe2);
    }

    public final void xi(String str) {
        C1EWD.LIZJ(4, "LiveVsPreviewWidgetV2", str);
    }

    public final void yi(int i) {
        this.v = i;
        C0ZVG c0zvg = this.p;
        if (c0zvg != null) {
            c0zvg.j = i;
        }
    }

    @Subscribe
    public final void onEvent(C909320Zf5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Room roomUi = ui();
        if (roomUi != null && event.LIZ == roomUi.getId() && this.v == 1) {
            yi(2);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) throws Throwable {
        IRoom liveRoom;
        Room room2;
        C909390ZfC c909390ZfC;
        Fragment fragment;
        ViewGroup.LayoutParams layoutParams;
        Integer numLJIIIIZZ;
        int iLJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        int i;
        C920120ZwV c920120ZwV;
        EventBusWrapper.register(this);
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.r = aweme;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null && (room2 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.toRoom(liveRoom)) != null) {
            if (room2.isMergeVSRoom() && this.o == null) {
                ViewGroup viewGroup = this.containerView;
                if (viewGroup == null || (fragment = Eh().z) == null || this.f10170t == null) {
                    return;
                }
                RenamedLruCache<Long, C916460Zqb> renamedLruCache = C413970G4y.LIZ;
                long id = room2.getId();
                RenamedLruCache<Long, C916460Zqb> renamedLruCache2 = C413970G4y.LIZ;
                renamedLruCache2.get(Long.valueOf(id));
                AbstractC916380ZqT abstractC916380ZqTLIZ = C916400ZqV.LIZ(room2);
                this.o = abstractC916380ZqTLIZ;
                boolean z = true;
                if (abstractC916380ZqTLIZ != null) {
                    Context context = viewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (wi()) {
                        i = 1;
                    } else if (Oh()) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                    abstractC916380ZqTLIZ.LIZ = context;
                    abstractC916380ZqTLIZ.LIZJ = i;
                    abstractC916380ZqTLIZ.LIZIZ = fragment;
                }
                if (this.o != null) {
                    AbstractC916380ZqT abstractC916380ZqT = this.o;
                    Intrinsics.checkNotNull(abstractC916380ZqT);
                    C1EWD.LIZJ(4, "", O.C("load manager success and type is ", abstractC916380ZqT.LJFF()));
                    FrameLayout frameLayout = this.f10170t;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(0);
                    }
                    C916460Zqb c916460Zqb = renamedLruCache2.get(Long.valueOf(room2.getId()));
                    if (c916460Zqb == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = c916460Zqb.LIZ) == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getParent() != null) {
                        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
                        AbstractC916380ZqT abstractC916380ZqT2 = this.o;
                        if (abstractC916380ZqT2 != null) {
                            iLJ = abstractC916380ZqT2.LJ();
                        } else {
                            iLJ = 0;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, iLJ, this.f10170t, false);
                    }
                    FrameLayout frameLayout2 = this.f10170t;
                    Intrinsics.checkNotNull(frameLayout2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
                    FrameLayout frameLayout3 = this.f10170t;
                    Intrinsics.checkNotNull(frameLayout3);
                    frameLayout3.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    AbstractC916380ZqT abstractC916380ZqT3 = this.o;
                    if (abstractC916380ZqT3 != null) {
                        FrameLayout frameLayout4 = this.f10170t;
                        Intrinsics.checkNotNull(frameLayout4);
                        abstractC916380ZqT3.LIZIZ(frameLayout4);
                    }
                    AbstractC916380ZqT abstractC916380ZqT4 = this.o;
                    if (abstractC916380ZqT4 != null) {
                        abstractC916380ZqT4.LJII = getUnRecyclableData();
                    }
                    if (Eh().ql1().getValue().booleanValue()) {
                        AbstractC916380ZqT abstractC916380ZqT5 = this.o;
                        if (abstractC916380ZqT5 != null) {
                            abstractC916380ZqT5.LIZ(this.r);
                        }
                    } else {
                        AbstractC916380ZqT abstractC916380ZqT6 = this.o;
                        if (abstractC916380ZqT6 != null) {
                            abstractC916380ZqT6.LJIIJJI();
                        }
                    }
                    C909390ZfC c909390ZfC2 = this.q;
                    if (c909390ZfC2 != null) {
                        c909390ZfC2.b = this.o;
                    }
                } else {
                    C1EWD.LIZJ(6, FunctoolsKt.LIZIZ(this), "load manager failed");
                }
                View view = this.s;
                if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                    AbstractC916380ZqT abstractC916380ZqT7 = this.o;
                    if (abstractC916380ZqT7 == null || (numLJIIIIZZ = abstractC916380ZqT7.LJIIIIZZ()) == null || numLJIIIIZZ.intValue() != 2) {
                        z = false;
                    }
                    layoutParams.height = C905040ZVr.LIZ(this.context, z);
                }
            }
            if (room2.isMergeVSRoom() && (c909390ZfC = this.q) != null) {
                VSPVApi vSPVApi = VSLogHelper.LIZLLL;
                Aweme aweme2 = this.r;
                Intrinsics.checkNotNull(aweme2);
                c909390ZfC.c = C916480Zqd.LIZ(aweme2, Eh().j, wi());
            }
        }
        int intType = MessageType.MATCH_AGAINST_SCORE_MESSAGE.getIntType();
        C916450Zqa listener = this.A;
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC920150ZwY interfaceC920150ZwY = Eh().Z;
        if (interfaceC920150ZwY != null) {
            interfaceC920150ZwY.LIZJ(intType, listener);
        }
        Ig(MessageType.VS_SCHEDULE_MESSAGE.getIntType(), this.B);
        if (C907960Zct.LIZLLL(ui())) {
            Ig(MessageType.SHOW_VS_CAMERA_MESSAGE.getIntType(), this.C);
        }
    }
}
