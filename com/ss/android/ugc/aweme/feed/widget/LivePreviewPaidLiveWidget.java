package com.ss.android.ugc.aweme.feed.widget;

import O.O;
import X.AbstractC925730a5Y;
import X.C07PF;
import X.C07VA;
import X.C07VP;
import X.C0ZO6;
import X.C0ZSD;
import X.C0ZVG;
import X.C172100ea;
import X.C1916507Vw;
import X.C1EWD;
import X.C2556109tE;
import X.C372501Qa;
import X.C908190ZdG;
import X.C915770ZpU;
import X.C915880Zpf;
import X.C915890Zpg;
import X.C920120ZwV;
import X.C926220a6L;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import Y.AConsumerS109S0100000_22;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.ISubscribe;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback;
import com.bytedance.android.livesdkapi.paidlive.PreviewPlayClientGetter;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiments.LivePluginInstallOpt;
import com.ss.android.ugc.aweme.feed.experiments.PreviewRecordHandleByComponentSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewPaidLiveWidget;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePreviewPaidLiveWidget extends AbstractC925730a5Y implements PreviewPlayClientGetter {
    public IPaidLivePresenter o;
    public ViewGroup p;
    public C0ZVG q;
    public C908190ZdG r;
    public Aweme s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f10165t;
    public C926220a6L u;
    public boolean v;
    public boolean w;
    public View x;
    public final CompositeDisposable y = new CompositeDisposable();
    public final C915770ZpU z = new PaidLiveCallback() { // from class: X.0ZpU
        @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
        public final void refreshStreamUrl(IRoom iRoom) {
            C908190ZdG c908190ZdG;
            InterfaceC1162304Zu interfaceC1162304Zu;
            if ((iRoom instanceof Room) && (c908190ZdG = this.a.r) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c908190ZdG.h.LIZ(c908190ZdG, C908190ZdG.l[6])) != null) {
                interfaceC1162304Zu.setValue(iRoom);
            }
        }

        @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
        public final void LLJJ(final Bundle bundle) {
            this.a.wi("enter_room", false);
            EnterRoomManager enterRoomManager = this.a.Eh().q;
            enterRoomManager.getClass();
            EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
            executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0ZpV
                @Override // X.InterfaceC921980ZzV
                public final String tag() {
                    return "LivePreviewPaidLiveWidget";
                }

                @Override // X.InterfaceC921980ZzV
                public final void LIZ(Bundle params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Bundle bundle2 = bundle;
                    if (bundle2 != null) {
                        params.putAll(bundle2);
                    }
                }
            });
            executeManager.LIZ(null);
        }

        @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
        public final void LIZ(int i, Long l, String str, boolean z) {
            InterfaceC1616790s4A<Boolean> interfaceC1616790s4AAl1;
            C908190ZdG c908190ZdG;
            InterfaceC1616790s4A interfaceC1616790s4A;
            InterfaceC1616790s4A interfaceC1616790s4A2;
            InterfaceC1162304Zu interfaceC1162304Zu;
            InterfaceC1162304Zu interfaceC1162304Zu2;
            boolean z2;
            InterfaceC1616790s4A<Boolean> interfaceC1616790s4AAl12;
            InterfaceC1616790s4A interfaceC1616790s4A3;
            InterfaceC1162304Zu interfaceC1162304Zu3;
            Integer numValueOf;
            C908190ZdG c908190ZdG2 = this.a.r;
            if (c908190ZdG2 != null && (interfaceC1162304Zu3 = (InterfaceC1162304Zu) c908190ZdG2.g.LIZ(c908190ZdG2, C908190ZdG.l[5])) != null) {
                IPaidLivePresenter iPaidLivePresenter = this.a.o;
                if (iPaidLivePresenter != null) {
                    numValueOf = Integer.valueOf(iPaidLivePresenter.getPaidLiveType());
                } else {
                    numValueOf = null;
                }
                interfaceC1162304Zu3.setValue(numValueOf);
            }
            C908190ZdG c908190ZdG3 = this.a.r;
            if (c908190ZdG3 != null && (interfaceC1616790s4A3 = (InterfaceC1616790s4A) c908190ZdG3.d.LIZ(c908190ZdG3, C908190ZdG.l[2])) != null) {
                interfaceC1616790s4A3.LIZ(Integer.valueOf(i));
            }
            IPaidLivePresenter iPaidLivePresenter2 = this.a.o;
            if (iPaidLivePresenter2 != null && iPaidLivePresenter2.checkTempWatchEndMaskShow()) {
                C908190ZdG c908190ZdG4 = this.a.r;
                if (c908190ZdG4 != null && (interfaceC1616790s4AAl12 = c908190ZdG4.al1()) != null) {
                    interfaceC1616790s4AAl12.LIZ(Boolean.TRUE);
                }
            } else {
                ViewGroup viewGroup = this.a.p;
                if (viewGroup != null) {
                    viewGroup.setBackground(null);
                }
                C908190ZdG c908190ZdG5 = this.a.r;
                if (c908190ZdG5 != null && (interfaceC1616790s4AAl1 = c908190ZdG5.al1()) != null) {
                    interfaceC1616790s4AAl1.LIZ(Boolean.FALSE);
                }
            }
            C908190ZdG c908190ZdG6 = this.a.r;
            if (c908190ZdG6 != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c908190ZdG6.f.LIZ(c908190ZdG6, C908190ZdG.l[4])) != null) {
                IPaidLivePresenter iPaidLivePresenter3 = this.a.o;
                if (iPaidLivePresenter3 != null && iPaidLivePresenter3.LJIIIZ()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                interfaceC1162304Zu2.setValue(Boolean.valueOf(z2));
            }
            if (l != null) {
                LivePreviewPaidLiveWidget livePreviewPaidLiveWidget = this.a;
                long jLongValue = l.longValue();
                C908190ZdG c908190ZdG7 = livePreviewPaidLiveWidget.r;
                if (c908190ZdG7 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c908190ZdG7.b.LIZ(c908190ZdG7, C908190ZdG.l[0])) != null) {
                    interfaceC1162304Zu.setValue(Long.valueOf(jLongValue));
                }
            }
            if (i == 1) {
                C908190ZdG c908190ZdG8 = this.a.r;
                if (c908190ZdG8 != null && (interfaceC1616790s4A2 = (InterfaceC1616790s4A) c908190ZdG8.c.LIZ(c908190ZdG8, C908190ZdG.l[1])) != null) {
                    interfaceC1616790s4A2.LIZ("试看结束");
                    return;
                }
                return;
            }
            if (str == null || (c908190ZdG = this.a.r) == null || (interfaceC1616790s4A = (InterfaceC1616790s4A) c908190ZdG.c.LIZ(c908190ZdG, C908190ZdG.l[1])) == null) {
                return;
            }
            interfaceC1616790s4A.LIZ(str);
        }
    };
    public final C915880Zpf A = new C915880Zpf(this);
    public final C1916507Vw B = new C1916507Vw(this);

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o51;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        yi();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        wi("exit", false);
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.PreviewPlayClientGetter
    public final ILivePlayerClient previewPlayerClient() {
        C0ZVG c0zvg = this.q;
        if (c0zvg != null) {
            return c0zvg.c;
        }
        return null;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePreviewPaidLiveWidget[");
        sb.append(hashCode());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        this.s = null;
        yi();
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            C915890Zpg.LIZLLL(viewGroup);
        }
        this.u = null;
        Disposable disposable = this.f10165t;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            viewGroup.setBackground(null);
        }
        yi();
        this.v = false;
        this.y.clear();
    }

    public final void yi() {
        if (C172100ea.LIZ && this.o == null) {
            this.A.LIZIZ(this.B);
            return;
        }
        IPaidLivePresenter iPaidLivePresenter = this.o;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.release();
        }
        this.o = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        Aweme aweme;
        Room roomLIZ;
        Activity activity;
        this.w = false;
        super.Zh();
        IPaidLivePresenter iPaidLivePresenter = this.o;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.LIZIZ();
        }
        if (!((Boolean) PreviewRecordHandleByComponentSetting.LIZ.getValue()).booleanValue() && (aweme = this.s) != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
            Set<Long> set = C07VP.LIZ;
            long roomId = roomLIZ.getRoomId();
            PaidLiveData paidLiveData = roomLIZ.paidLiveData;
            Context context = this.context;
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            C07VP.LIZ(roomId, paidLiveData, false, activity);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        Aweme aweme;
        Room roomLIZ;
        Activity activity;
        IPaidLivePresenter iPaidLivePresenter;
        this.w = true;
        super.Yh();
        C0ZVG c0zvg = this.q;
        if (c0zvg != null && c0zvg.c != null) {
            zi("onStartPreview");
        }
        IPaidLivePresenter iPaidLivePresenter2 = this.o;
        if (iPaidLivePresenter2 != null && iPaidLivePresenter2.checkTempWatchEndMaskShow() && (iPaidLivePresenter = this.o) != null) {
            iPaidLivePresenter.logTempMaskShow();
        }
        if (!((Boolean) PreviewRecordHandleByComponentSetting.LIZ.getValue()).booleanValue() && (aweme = this.s) != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
            Set<Long> set = C07VP.LIZ;
            long roomId = roomLIZ.getRoomId();
            PaidLiveData paidLiveData = roomLIZ.paidLiveData;
            Context context = this.context;
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            C07VP.LIZ(roomId, paidLiveData, true, activity);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4ACl1;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe2;
        super.Wh();
        this.v = false;
        this.q = (C0ZVG) Nh(C0ZVG.class);
        C908190ZdG c908190ZdG = (C908190ZdG) Nh(C908190ZdG.class);
        this.r = c908190ZdG;
        if (c908190ZdG != null) {
            c908190ZdG.i = new ALambdaS853S0100000_22(this, 704);
        }
        C908190ZdG c908190ZdG2 = this.r;
        if (c908190ZdG2 != null) {
            c908190ZdG2.j = new ALambdaS853S0100000_22(this, 705);
        }
        Nh(C0ZSD.class);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.j8a);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C0ZVG c0zvg = this.q;
        if (c0zvg != null && (interfaceC1616790s4ACl1 = c0zvg.cl1()) != null && (publishSubjectOnEvent2 = interfaceC1616790s4ACl1.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent2.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 433), 208))) != null) {
            autoDispose(disposableSubscribe2);
        }
        C0ZVG c0zvg2 = this.q;
        if (c0zvg2 != null && (interfaceC1616790s4ABl1 = c0zvg2.bl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 434), 208))) != null) {
            autoDispose(disposableSubscribe);
        }
    }

    public final HashMap<String, String> ui() throws JSONException {
        boolean z;
        String str;
        String string;
        Aweme aweme = this.s;
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.s);
            if (awemeRawAdLIZIZ == null) {
                return new HashMap<>();
            }
            if (CommonAdDataBaseUtils.LJJJJL(this.s) && !CommonAdDataBaseUtils.LJJJJLI(this.s)) {
                z = true;
            } else {
                z = false;
            }
            Pair[] pairArr = new Pair[4];
            if (z) {
                str = "dou_plus";
            } else {
                str = "effective_ad";
            }
            pairArr[0] = TuplesKt.to("is_other_channel", str);
            Long creativeId = awemeRawAdLIZIZ.getCreativeId();
            String str2 = "";
            if (creativeId == null || (string = creativeId.toString()) == null) {
                string = "";
            }
            pairArr[1] = TuplesKt.to("creative_id", string);
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            if (logExtra == null) {
                logExtra = "";
            }
            pairArr[2] = TuplesKt.to("log_extra", logExtra);
            String strLJIL = CommonAdDataBaseUtils.LJIL(this.s);
            if (strLJIL != null) {
                str2 = strLJIL;
            }
            pairArr[3] = TuplesKt.to("IESLiveEffectAdTrackExtraServiceKey", str2);
            return MapsKt__MapsKt.hashMapOf(pairArr);
        }
        return new HashMap<>();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        super.Th(i);
        wi("switch_page", false);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Vh(int i) {
        IPaidLivePresenter iPaidLivePresenter;
        super.Vh(i);
        IPaidLivePresenter iPaidLivePresenter2 = this.o;
        if (iPaidLivePresenter2 != null && iPaidLivePresenter2.checkTempWatchEndMaskShow() && (iPaidLivePresenter = this.o) != null) {
            iPaidLivePresenter.logTempMaskShow();
        }
    }

    public final String xi(boolean z) {
        if (LiveAdSupportService.LJIJ().LIZ(this.s)) {
            return CommonAdDataBaseUtils.LJJIII(this.s, Eh().j);
        }
        return Eh().j;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.s = aweme;
        zi("onBind");
        if (LivePluginInstallOpt.LIZ()) {
            VHPreviewContext vHPreviewContextEh2 = Eh();
            this.f10165t = ((InterfaceC1162204Zt) vHPreviewContextEh2.S.LIZ(vHPreviewContextEh2, VHPreviewContext.H1[4])).onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 432), 208));
        }
    }

    public static boolean vi(IRoom iRoom) {
        IBaseUser owner;
        ISubscribe subscribe;
        boolean z;
        boolean z2;
        IBaseUser owner2;
        ISubscribe subscribe2;
        IEpisodeExtraInfo episodeExtra;
        Map<String, C2556109tE> privilegeInfo;
        IVSCameraInfo priorityCameraInfo;
        if (iRoom == null) {
            return false;
        }
        if (C07PF.LIZ.getValue().booleanValue()) {
            IEpisodeExtraInfo episodeExtra2 = iRoom.getEpisodeExtra();
            if (episodeExtra2 != null && (priorityCameraInfo = episodeExtra2.getPriorityCameraInfo()) != null && priorityCameraInfo.isPaidCamera()) {
                z = true;
            } else {
                z = false;
            }
            IEpisodeExtraInfo episodeExtra3 = iRoom.getEpisodeExtra();
            if (episodeExtra3 != null && episodeExtra3.getPriorityCameraInfo() != null && (episodeExtra = iRoom.getEpisodeExtra()) != null && (privilegeInfo = episodeExtra.getPrivilegeInfo()) != null && privilegeInfo.get("6") != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && !z2 && !iRoom.isPaidRoom() && !iRoom.isPaidSubscribeRoom() && ((owner2 = iRoom.getOwner()) == null || (subscribe2 = owner2.getSubscribe()) == null || subscribe2.getOpen() != 1)) {
                return false;
            }
            return true;
        }
        if (!iRoom.isPaidRoom() && !iRoom.isPaidSubscribeRoom() && ((owner = iRoom.getOwner()) == null || (subscribe = owner.getSubscribe()) == null || subscribe.getOpen() != 1)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v16, types: [X.0a6L] */
    /* JADX WARN: Type inference failed for: r2v8, types: [X.0a6L] */
    public final void zi(String str) {
        C0ZVG c0zvg;
        ILivePlayerClient iLivePlayerClient;
        IPaidLivePresenter iPaidLivePresenter;
        IPaidLivePresenter iPaidLivePresenterCreatePaidLivePresenter;
        IPaidLivePresenter iPaidLivePresenter2;
        Room roomLIZ;
        ViewGroup viewGroup;
        String requestId;
        Room roomLIZ2;
        StreamUrl streamUrl;
        C0ZVG c0zvg2;
        ILivePlayerClient iLivePlayerClient2;
        IPaidLivePresenter iPaidLivePresenter3;
        Aweme aweme;
        IPaidLivePresenter iPaidLivePresenterCreatePaidLivePresenter2;
        IPaidLivePresenter iPaidLivePresenter4;
        Room roomLIZ3;
        String requestId2;
        Room roomLIZ4;
        StreamUrl streamUrl2;
        Aweme aweme2;
        Room roomLIZ5;
        Room roomLIZ6;
        PaidLiveData paidLiveData;
        Long lNeedRefreshStream;
        ViewGroup viewGroup2;
        String mergeTag = getMergeTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryInitPaidLivePresenter: ");
        sb.append(str);
        C1EWD.LIZJ(4, mergeTag, StringBuilderCache.release(sb));
        String str2 = "";
        String str3 = "0";
        if (C172100ea.LIZ) {
            if (this.p == null) {
                ViewGroup viewGroup3 = this.containerView;
                if (viewGroup3 != null) {
                    viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.sz6);
                } else {
                    viewGroup2 = null;
                }
                this.p = viewGroup2;
            }
            if (this.o == null && (aweme = this.s) != null) {
                if (vi(AwemeUtilsKt.LIZ(aweme)) || ((aweme2 = this.s) != null && (roomLIZ6 = AwemeUtilsKt.LIZ(aweme2)) != null && (paidLiveData = roomLIZ6.paidLiveData) != null && (lNeedRefreshStream = paidLiveData.needRefreshStream()) != null && lNeedRefreshStream.longValue() == 1)) {
                    HashMap map = new HashMap();
                    Aweme aweme3 = this.s;
                    if (aweme3 != null) {
                        map.putAll(LiveLogParamUtilKt.LJFF(aweme3).toHashMap());
                    }
                    Pair[] pairArr = new Pair[8];
                    pairArr[0] = TuplesKt.to("enter_method", "live_cell");
                    pairArr[1] = TuplesKt.to("enter_from_merge", xi(true));
                    pairArr[2] = TuplesKt.to("ticket_entrance", "paidlive_window_tryend_card");
                    pairArr[3] = TuplesKt.to("buyticket_module_form", "paidlive_window_tryend_card");
                    pairArr[4] = TuplesKt.to("entrance_form", "paidlive_window_tryend_card");
                    pairArr[5] = TuplesKt.to("vs_screen_type", "portrait");
                    Aweme aweme4 = this.s;
                    if (aweme4 == null || (roomLIZ4 = AwemeUtilsKt.LIZ(aweme4)) == null || (streamUrl2 = roomLIZ4.getStreamUrl()) == null || streamUrl2.streamOrientation != 2) {
                        str3 = ProfileManager.VERSION;
                    }
                    pairArr[6] = TuplesKt.to("vs_is_portraid_content", str3);
                    Aweme aweme5 = this.s;
                    if (aweme5 != null && (requestId2 = aweme5.getRequestId()) != null) {
                        str2 = requestId2;
                    }
                    pairArr[7] = TuplesKt.to("request_id", str2);
                    map.putAll(MapsKt__MapsKt.hashMapOf(pairArr));
                    map.putAll(ui());
                    ILiveService service = Live.getService();
                    if (service != null) {
                        iPaidLivePresenterCreatePaidLivePresenter2 = service.createPaidLivePresenter();
                    } else {
                        iPaidLivePresenterCreatePaidLivePresenter2 = null;
                    }
                    this.o = iPaidLivePresenterCreatePaidLivePresenter2;
                    if (this.u == null) {
                        final Aweme aweme6 = this.s;
                        this.u = new C07VA(aweme6) { // from class: X.0a6L
                            public final Aweme LIZ;
                            public final IAdSupportService LIZIZ = LiveAdSupportService.LJIJ();

                            @Override // X.C07VA
                            public final void logTempMaskShow() throws JSONException {
                                LIZ("othershow");
                            }

                            @Override // X.C07VA
                            public final void E8() throws JSONException {
                                LIZ("click");
                                LIZ("ticket_click");
                            }

                            @Override // X.C07VA
                            public final boolean Zc() {
                                if (!this.LIZIZ.LIZ(this.LIZ)) {
                                    return false;
                                }
                                if (CommonAdDataBaseUtils.LJJJJL(this.LIZ) && !CommonAdDataBaseUtils.LJJJJLI(this.LIZ)) {
                                    return false;
                                }
                                return true;
                            }

                            {
                                this.LIZ = aweme6;
                            }

                            @Override // X.C07VA
                            public final void q4(final TextView textView) {
                                Aweme aweme7;
                                AwemeRawAd awemeRawAdLIZIZ;
                                final AwemeTextLabelModel ticketLabel;
                                if (!this.LIZIZ.LIZ(this.LIZ)) {
                                    return;
                                }
                                if ((!CommonAdDataBaseUtils.LJJJJL(this.LIZ) || CommonAdDataBaseUtils.LJJJJLI(this.LIZ)) && (aweme7 = this.LIZ) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme7)) != null && (ticketLabel = awemeRawAdLIZIZ.getTicketLabel()) != null && textView != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(textView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0a6M
                                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                        public final void onGlobalLayout() {
                                            int lineCount = textView.getLineCount();
                                            String string = textView.getText().toString();
                                            if (string.length() == 0 || lineCount > 0) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(textView.getViewTreeObserver(), this);
                                            }
                                            if (lineCount == 0) {
                                                return;
                                            }
                                            TextPaint paint = textView.getPaint();
                                            int maxLines = textView.getMaxLines();
                                            int length = string.length();
                                            int width = textView.getLayout().getWidth();
                                            C04BV c04bv = new C04BV(textView.getContext(), ticketLabel.getBgColor(), ticketLabel.getLabelName(), ticketLabel.getTextColor());
                                            c04bv.l = ticketLabel.isAdHollowText();
                                            int size = c04bv.getSize(paint, string, string.length() - 1, string.length(), paint.getFontMetricsInt());
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                                            getClass();
                                            SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) " [t]");
                                            getClass();
                                            spannableStringBuilderAppend.setSpan(c04bv, length, length + 4, 17);
                                            textView.setText(C2199508co.LIZ(spannableStringBuilderAppend, paint, width, maxLines, 1, size));
                                        }
                                    });
                                }
                            }

                            public final void LIZ(String str4) throws JSONException {
                                UrlModel clickTrackUrlList;
                                Long creativeId;
                                Room roomLIZ7;
                                Long lValueOf;
                                AwemeRawAd awemeRawAdLIZIZ;
                                IMainPaidLiveData iMainPaidLiveData;
                                TicketData ticketSession;
                                Aweme aweme7 = this.LIZ;
                                if (aweme7 != null && aweme7.isAd()) {
                                    Aweme aweme8 = this.LIZ;
                                    String logExtra = null;
                                    if (aweme8 != null && (roomLIZ7 = AwemeUtilsKt.LIZ(aweme8)) != null) {
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("anchor_id", roomLIZ7.getOwnerUserIdString());
                                        jSONObject.put("room_id", roomLIZ7.getId());
                                        PaidLiveData paidLiveData2 = roomLIZ7.paidLiveData;
                                        if (paidLiveData2 != null && (iMainPaidLiveData = (IMainPaidLiveData) paidLiveData2.castToOrNull(IMainPaidLiveData.class)) != null && (ticketSession = iMainPaidLiveData.getTicketSession()) != null) {
                                            lValueOf = Long.valueOf(ticketSession.ticketId);
                                        } else {
                                            lValueOf = null;
                                        }
                                        jSONObject.put("ticket_session_id", lValueOf);
                                        linkedHashMap.put("ad_extra_data", jSONObject);
                                        linkedHashMap.put("refer", "ticket_module");
                                        IAdSupportService iAdSupportService = this.LIZIZ;
                                        Aweme aweme9 = this.LIZ;
                                        if (aweme9 != null) {
                                            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme9);
                                        } else {
                                            awemeRawAdLIZIZ = null;
                                        }
                                        iAdSupportService.onAdEvent("draw_ad", str4, awemeRawAdLIZIZ, linkedHashMap);
                                    }
                                    if (Intrinsics.areEqual(str4, "click")) {
                                        C1570310qrC c1570310qrC = C1570310qrC.LIZIZ;
                                        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.LIZ);
                                        if (awemeRawAdLIZIZ2 != null) {
                                            clickTrackUrlList = awemeRawAdLIZIZ2.getClickTrackUrlList();
                                        } else {
                                            clickTrackUrlList = null;
                                        }
                                        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.LIZ);
                                        if (awemeRawAdLIZIZ3 != null) {
                                            creativeId = awemeRawAdLIZIZ3.getCreativeId();
                                        } else {
                                            creativeId = null;
                                        }
                                        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(this.LIZ);
                                        if (awemeRawAdLIZIZ4 != null) {
                                            logExtra = awemeRawAdLIZIZ4.getLogExtra();
                                        }
                                        c1570310qrC.LIZ("click", clickTrackUrlList, creativeId, logExtra);
                                    }
                                }
                            }
                        };
                    }
                    IPaidLivePresenter iPaidLivePresenter5 = this.o;
                    if (iPaidLivePresenter5 != null) {
                        Aweme aweme7 = this.s;
                        if (aweme7 != null) {
                            roomLIZ3 = AwemeUtilsKt.LIZ(aweme7);
                        } else {
                            roomLIZ3 = null;
                        }
                        IPaidLivePresenter.DefaultImpls.bindData$default(iPaidLivePresenter5, roomLIZ3, this.p, false, map, this.z, 2, null, this.A, Boolean.valueOf(this.w), 64, null);
                    }
                    IPaidLivePresenter iPaidLivePresenter6 = this.o;
                    if (iPaidLivePresenter6 != null) {
                        iPaidLivePresenter6.setPreviewPlayerGetter(this);
                    }
                    C926220a6L c926220a6L = this.u;
                    if (c926220a6L != null && (iPaidLivePresenter4 = this.o) != null) {
                        iPaidLivePresenter4.LJIIIIZZ(c926220a6L);
                    }
                } else {
                    C1916507Vw c1916507Vw = this.B;
                    Aweme aweme8 = this.s;
                    if (aweme8 != null) {
                        roomLIZ5 = AwemeUtilsKt.LIZ(aweme8);
                    } else {
                        roomLIZ5 = null;
                    }
                    c1916507Vw.a = roomLIZ5;
                    this.A.LIZ(this.B);
                }
            }
            if (this.v && this.s != null && (c0zvg2 = this.q) != null && (iLivePlayerClient2 = c0zvg2.c) != null && (iPaidLivePresenter3 = this.o) != null) {
                iPaidLivePresenter3.LJFF(iLivePlayerClient2, Boolean.valueOf(this.w));
                return;
            }
            return;
        }
        HashMap map2 = new HashMap();
        Aweme aweme9 = this.s;
        if (aweme9 != null) {
            map2.putAll(LiveLogParamUtilKt.LJFF(aweme9).toHashMap());
        }
        Pair[] pairArr2 = new Pair[8];
        pairArr2[0] = TuplesKt.to("enter_method", "live_cell");
        pairArr2[1] = TuplesKt.to("enter_from_merge", xi(true));
        pairArr2[2] = TuplesKt.to("ticket_entrance", "paidlive_window_tryend_card");
        pairArr2[3] = TuplesKt.to("buyticket_module_form", "paidlive_window_tryend_card");
        pairArr2[4] = TuplesKt.to("entrance_form", "paidlive_window_tryend_card");
        pairArr2[5] = TuplesKt.to("vs_screen_type", "portrait");
        Aweme aweme10 = this.s;
        if (aweme10 == null || (roomLIZ2 = AwemeUtilsKt.LIZ(aweme10)) == null || (streamUrl = roomLIZ2.getStreamUrl()) == null || streamUrl.streamOrientation != 2) {
            str3 = ProfileManager.VERSION;
        }
        pairArr2[6] = TuplesKt.to("vs_is_portraid_content", str3);
        Aweme aweme11 = this.s;
        if (aweme11 != null && (requestId = aweme11.getRequestId()) != null) {
            str2 = requestId;
        }
        pairArr2[7] = TuplesKt.to("request_id", str2);
        map2.putAll(MapsKt__MapsKt.hashMapOf(pairArr2));
        map2.putAll(ui());
        if (this.p == null) {
            ViewGroup viewGroup4 = this.containerView;
            if (viewGroup4 != null) {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.sz6);
            } else {
                viewGroup = null;
            }
            this.p = viewGroup;
        }
        if (this.o == null && this.s != null) {
            ILiveService service2 = Live.getService();
            if (service2 != null) {
                iPaidLivePresenterCreatePaidLivePresenter = service2.createPaidLivePresenter();
            } else {
                iPaidLivePresenterCreatePaidLivePresenter = null;
            }
            this.o = iPaidLivePresenterCreatePaidLivePresenter;
            if (this.u == null) {
                final Aweme aweme12 = this.s;
                this.u = new C07VA(aweme12) { // from class: X.0a6L
                    public final Aweme LIZ;
                    public final IAdSupportService LIZIZ = LiveAdSupportService.LJIJ();

                    @Override // X.C07VA
                    public final void logTempMaskShow() throws JSONException {
                        LIZ("othershow");
                    }

                    @Override // X.C07VA
                    public final void E8() throws JSONException {
                        LIZ("click");
                        LIZ("ticket_click");
                    }

                    @Override // X.C07VA
                    public final boolean Zc() {
                        if (!this.LIZIZ.LIZ(this.LIZ)) {
                            return false;
                        }
                        if (CommonAdDataBaseUtils.LJJJJL(this.LIZ) && !CommonAdDataBaseUtils.LJJJJLI(this.LIZ)) {
                            return false;
                        }
                        return true;
                    }

                    {
                        this.LIZ = aweme12;
                    }

                    @Override // X.C07VA
                    public final void q4(final TextView textView) {
                        Aweme aweme72;
                        AwemeRawAd awemeRawAdLIZIZ;
                        final AwemeTextLabelModel ticketLabel;
                        if (!this.LIZIZ.LIZ(this.LIZ)) {
                            return;
                        }
                        if ((!CommonAdDataBaseUtils.LJJJJL(this.LIZ) || CommonAdDataBaseUtils.LJJJJLI(this.LIZ)) && (aweme72 = this.LIZ) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme72)) != null && (ticketLabel = awemeRawAdLIZIZ.getTicketLabel()) != null && textView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(textView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0a6M
                                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                public final void onGlobalLayout() {
                                    int lineCount = textView.getLineCount();
                                    String string = textView.getText().toString();
                                    if (string.length() == 0 || lineCount > 0) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(textView.getViewTreeObserver(), this);
                                    }
                                    if (lineCount == 0) {
                                        return;
                                    }
                                    TextPaint paint = textView.getPaint();
                                    int maxLines = textView.getMaxLines();
                                    int length = string.length();
                                    int width = textView.getLayout().getWidth();
                                    C04BV c04bv = new C04BV(textView.getContext(), ticketLabel.getBgColor(), ticketLabel.getLabelName(), ticketLabel.getTextColor());
                                    c04bv.l = ticketLabel.isAdHollowText();
                                    int size = c04bv.getSize(paint, string, string.length() - 1, string.length(), paint.getFontMetricsInt());
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                                    getClass();
                                    SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) " [t]");
                                    getClass();
                                    spannableStringBuilderAppend.setSpan(c04bv, length, length + 4, 17);
                                    textView.setText(C2199508co.LIZ(spannableStringBuilderAppend, paint, width, maxLines, 1, size));
                                }
                            });
                        }
                    }

                    public final void LIZ(String str4) throws JSONException {
                        UrlModel clickTrackUrlList;
                        Long creativeId;
                        Room roomLIZ7;
                        Long lValueOf;
                        AwemeRawAd awemeRawAdLIZIZ;
                        IMainPaidLiveData iMainPaidLiveData;
                        TicketData ticketSession;
                        Aweme aweme72 = this.LIZ;
                        if (aweme72 != null && aweme72.isAd()) {
                            Aweme aweme82 = this.LIZ;
                            String logExtra = null;
                            if (aweme82 != null && (roomLIZ7 = AwemeUtilsKt.LIZ(aweme82)) != null) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("anchor_id", roomLIZ7.getOwnerUserIdString());
                                jSONObject.put("room_id", roomLIZ7.getId());
                                PaidLiveData paidLiveData2 = roomLIZ7.paidLiveData;
                                if (paidLiveData2 != null && (iMainPaidLiveData = (IMainPaidLiveData) paidLiveData2.castToOrNull(IMainPaidLiveData.class)) != null && (ticketSession = iMainPaidLiveData.getTicketSession()) != null) {
                                    lValueOf = Long.valueOf(ticketSession.ticketId);
                                } else {
                                    lValueOf = null;
                                }
                                jSONObject.put("ticket_session_id", lValueOf);
                                linkedHashMap.put("ad_extra_data", jSONObject);
                                linkedHashMap.put("refer", "ticket_module");
                                IAdSupportService iAdSupportService = this.LIZIZ;
                                Aweme aweme92 = this.LIZ;
                                if (aweme92 != null) {
                                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme92);
                                } else {
                                    awemeRawAdLIZIZ = null;
                                }
                                iAdSupportService.onAdEvent("draw_ad", str4, awemeRawAdLIZIZ, linkedHashMap);
                            }
                            if (Intrinsics.areEqual(str4, "click")) {
                                C1570310qrC c1570310qrC = C1570310qrC.LIZIZ;
                                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.LIZ);
                                if (awemeRawAdLIZIZ2 != null) {
                                    clickTrackUrlList = awemeRawAdLIZIZ2.getClickTrackUrlList();
                                } else {
                                    clickTrackUrlList = null;
                                }
                                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.LIZ);
                                if (awemeRawAdLIZIZ3 != null) {
                                    creativeId = awemeRawAdLIZIZ3.getCreativeId();
                                } else {
                                    creativeId = null;
                                }
                                AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(this.LIZ);
                                if (awemeRawAdLIZIZ4 != null) {
                                    logExtra = awemeRawAdLIZIZ4.getLogExtra();
                                }
                                c1570310qrC.LIZ("click", clickTrackUrlList, creativeId, logExtra);
                            }
                        }
                    }
                };
            }
            IPaidLivePresenter iPaidLivePresenter7 = this.o;
            if (iPaidLivePresenter7 != null) {
                Aweme aweme13 = this.s;
                if (aweme13 != null) {
                    roomLIZ = AwemeUtilsKt.LIZ(aweme13);
                } else {
                    roomLIZ = null;
                }
                IPaidLivePresenter.DefaultImpls.bindData$default(iPaidLivePresenter7, roomLIZ, this.p, false, map2, this.z, 2, null, this.A, Boolean.valueOf(this.w), 64, null);
            }
            IPaidLivePresenter iPaidLivePresenter8 = this.o;
            if (iPaidLivePresenter8 != null) {
                iPaidLivePresenter8.setPreviewPlayerGetter(this);
            }
            C926220a6L c926220a6L2 = this.u;
            if (c926220a6L2 != null && (iPaidLivePresenter2 = this.o) != null) {
                iPaidLivePresenter2.LJIIIIZZ(c926220a6L2);
            }
        }
        if (!this.v || this.s == null || (c0zvg = this.q) == null || (iLivePlayerClient = c0zvg.c) == null || (iPaidLivePresenter = this.o) == null) {
            return;
        }
        iPaidLivePresenter.LJFF(iLivePlayerClient, Boolean.valueOf(this.w));
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        if (!C372501Qa.LIZIZ.LJ() || Live.getLiveInitStatus().booleanValue() || ((room != null && room.isPaidRoom()) || vi(room))) {
            return true;
        }
        return false;
    }

    public final void wi(String str, boolean z) {
        String string;
        Pair<String, Long> pair;
        String first;
        Room roomLIZ;
        String idString;
        Long lValueOf;
        Long asyncAuthAB;
        Long lNeedRefreshStream;
        Integer numValueOf;
        String str2;
        Long lValueOf2;
        PaidLiveData paidLiveData;
        ITicketData ticketSession;
        Pair<String, Long> pair2;
        String first2;
        PaidLiveData paidLiveData2;
        PaidLiveData paidLiveData3;
        PaidLiveData paidLiveData4;
        User owner;
        Pair<String, Long> pair3;
        Pair<String, Long> pair4;
        String mergeTag = getMergeTag();
        C908190ZdG c908190ZdG = this.r;
        if (c908190ZdG != null && (pair4 = c908190ZdG.k) != null) {
            string = pair4.toString();
        } else {
            string = null;
        }
        C1EWD.LIZJ(4, mergeTag, O.C("checkSwitchStreamStatus: switch action=", string, ", hasFirstFrame=", Boolean.valueOf(z), ", reportReason=", str));
        C908190ZdG c908190ZdG2 = this.r;
        if (c908190ZdG2 != null && (pair = c908190ZdG2.k) != null && (first = pair.getFirst()) != null && first.length() != 0) {
            Aweme aweme = this.s;
            if (aweme != null) {
                roomLIZ = AwemeUtilsKt.LIZ(aweme);
            } else {
                roomLIZ = null;
            }
            C908190ZdG c908190ZdG3 = this.r;
            long jCurrentTimeMillis = 0;
            if (c908190ZdG3 != null && (pair3 = c908190ZdG3.k) != null) {
                long jLongValue = pair3.getSecond().longValue();
                if (jLongValue > 0 && z) {
                    jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                }
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", Eh().j);
            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            String str3 = "";
            if (roomLIZ == null || (owner = roomLIZ.getOwner()) == null || (idString = owner.getIdString()) == null) {
                idString = "";
            }
            eventMapBuilderNewBuilder.appendParam("anchor_id", idString);
            if (roomLIZ != null) {
                lValueOf = Long.valueOf(roomLIZ.getId());
            } else {
                lValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
            if (roomLIZ != null && (paidLiveData4 = roomLIZ.paidLiveData) != null) {
                asyncAuthAB = paidLiveData4.getAsyncAuthAB();
            } else {
                asyncAuthAB = null;
            }
            eventMapBuilderNewBuilder.appendParam("async_auth_ab", asyncAuthAB);
            if (roomLIZ != null && (paidLiveData3 = roomLIZ.paidLiveData) != null) {
                lNeedRefreshStream = paidLiveData3.needRefreshStream();
            } else {
                lNeedRefreshStream = null;
            }
            eventMapBuilderNewBuilder.appendParam("async_auth_operate", lNeedRefreshStream);
            if (roomLIZ != null && (paidLiveData2 = roomLIZ.paidLiveData) != null) {
                numValueOf = Integer.valueOf(paidLiveData2.viewRight);
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("view_right", numValueOf);
            eventMapBuilderNewBuilder.appendParam("is_preview", ProfileManager.VERSION);
            C908190ZdG c908190ZdG4 = this.r;
            if (c908190ZdG4 != null && (pair2 = c908190ZdG4.k) != null && (first2 = pair2.getFirst()) != null) {
                str3 = first2;
            }
            eventMapBuilderNewBuilder.appendParam("refresh_action", str3);
            eventMapBuilderNewBuilder.appendParam("report_reason", str);
            if (z) {
                str2 = "success";
            } else {
                str2 = "fail";
            }
            eventMapBuilderNewBuilder.appendParam("switch_status", str2);
            if (roomLIZ != null && (paidLiveData = roomLIZ.paidLiveData) != null && (ticketSession = paidLiveData.getTicketSession()) != null) {
                lValueOf2 = Long.valueOf(ticketSession.getTicketId());
            } else {
                lValueOf2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("ticket_id", lValueOf2);
            eventMapBuilderNewBuilder.appendParam("switch_duration", jCurrentTimeMillis);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_paidlive_switch_stream_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.LivePreviewPaidLiveWidget", "com.ss.android.ugc.aweme.feed.widget.LivePreviewPaidLiveWidget", "checkSwitchStreamStatus", "(ZLjava/lang/String;)V", "0");
            C908190ZdG c908190ZdG5 = this.r;
            if (c908190ZdG5 != null) {
                c908190ZdG5.k = null;
            }
        }
    }
}
