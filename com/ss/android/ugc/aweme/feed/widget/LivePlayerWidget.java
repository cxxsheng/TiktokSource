package com.ss.android.ugc.aweme.feed.widget;

import X.C04LJ;
import X.C04MN;
import X.C0QFW;
import X.C0ZO6;
import X.C0ZOF;
import X.C0ZOY;
import X.C0ZPL;
import X.C0ZPM;
import X.C0ZPO;
import X.C0ZQZ;
import X.C0ZTJ;
import X.C0ZTO;
import X.C0ZU2;
import X.C0ZU3;
import X.C0ZU4;
import X.C0ZU7;
import X.C0ZU8;
import X.C0ZUA;
import X.C0ZUC;
import X.C0ZUD;
import X.C0ZUH;
import X.C0ZUK;
import X.C0ZUL;
import X.C0ZUN;
import X.C0ZUO;
import X.C0ZUP;
import X.C0ZUQ;
import X.C0ZUT;
import X.C0ZUU;
import X.C0ZUV;
import X.C0ZUW;
import X.C0ZUX;
import X.C0ZV0;
import X.C0ZV4;
import X.C0ZVF;
import X.C0ZVG;
import X.C0ZVO;
import X.C1127604Ml;
import X.C1127704Mm;
import X.C14HE;
import X.C170200eH;
import X.C173100ek;
import X.C173200el;
import X.C1EWF;
import X.C2037007rh;
import X.C275710AkY;
import X.C659660PnN;
import X.C902900ZNl;
import X.C903530ZPw;
import X.C904550ZTu;
import X.C904570ZTw;
import X.C904590ZTy;
import X.C904600ZTz;
import X.C904920ZVf;
import X.C907040ZbP;
import X.C908190ZdG;
import X.C912940Zkv;
import X.C915890Zpg;
import X.C916330ZqO;
import X.C920003bv;
import X.C920120ZwV;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC902890ZNk;
import X.InterfaceC903780ZQv;
import X.InterfaceC904640ZUd;
import X.InterfaceC904770ZUq;
import X.InterfaceC904790ZUs;
import X.InterfaceC904800ZUt;
import X.InterfaceC904850ZUy;
import X.InterfaceC904860ZUz;
import X.InterfaceC912590ZkM;
import X.RunnableC904560ZTv;
import X.ViewOnLayoutChangeListenerC902830ZNe;
import Y.AConsumerS109S0100000_22;
import Y.AObjectS160S0100000_22;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.platformplayer.layout.ExtraLayoutData;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.layout.LayoutContextCollect;
import com.bytedance.android.live.platformplayer.layout.LivePlayerEvent;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.live.player.api.IPlayerFeature;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.ILiveMiscService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IClip;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.model.PlayerPrePrepareConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.livesdk.preview.widgets.AbsPlayerWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewColdBootExp;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewPlayerOpt;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewPlayerSubscribeDirect;
import com.ss.android.ugc.aweme.feed.experiments.PreviewRenderStrategySetting;
import com.ss.android.ugc.aweme.feed.experiments.PreviewSlideDropFrameSetting;
import com.ss.android.ugc.aweme.feed.experiments.ResumePlayMixAudioFix;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.monitor.LivePreviewTraceData;
import com.ss.android.ugc.aweme.feed.resolution.PreviewAutoResolution;
import com.ss.android.ugc.aweme.feed.setting.LiveAudioOnlyABRTransmissionExp;
import com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget;
import com.ss.android.ugc.aweme.feed.wormhole.WormholePreview;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.UnifyStrategyOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager;
import com.ss.android.ugc.aweme.live.utils.LiveScreenUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class LivePlayerWidget extends AbsPlayerWidget {
    public final C0ZVO C1;
    public final C0ZUX H1;
    public C908190ZdG L0;
    public final C904550ZTu L1;
    public C0ZUO P0;
    public final Lazy P1;
    public final Lazy T1;
    public final Lazy V1;

    /* renamed from: Y, reason: collision with root package name */
    public ImageView f10145Y;
    public final ViewOnLayoutChangeListenerC902830ZNe b2;
    public final Lazy g2;
    public CompositeDisposable p2;
    public final AObjectS160S0100000_22 u2;
    public final C904570ZTw x1;
    public final C0ZUN y1;
    public String Z = GeckoXAdapter.INVALID_BUCKET_ID;
    public String H0 = "";
    public final PreviewAutoResolution V0 = new PreviewAutoResolution();
    public final Lazy b1 = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(841));
    public final Lazy g1 = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(842));
    public final Lazy p1 = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 689));
    public final Lazy u1 = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(843));
    public final WormholePreview v1 = new WormholePreview();

    public boolean Tj(float f, int i, int i2) {
        return i > i2;
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public void hj() {
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final String Hh() {
        return this.Z;
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final C0ZV4 Mi() {
        return this.H1;
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final InterfaceC904850ZUy Qi() {
        return this.L1;
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final C0ZV0 Ri() {
        return this.C1;
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final InterfaceC904800ZUt Si() {
        return this.y1;
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final InterfaceC904860ZUz Ti() {
        return this.x1;
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final InterfaceC904790ZUs Ui() {
        return this.v1;
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public boolean nj() {
        return C173100ek.LIZ;
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public boolean oj() {
        return C173200el.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:366:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0112  */
    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void ui(final java.lang.String r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget.ui(java.lang.String):void");
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final String Yi() {
        return super.Yi();
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        Aj(false);
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        super.ti();
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final boolean Fj() {
        return ((Boolean) ResumePlayMixAudioFix.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final InterfaceC904770ZUq Pi() {
        return (InterfaceC904770ZUq) this.u1.getValue();
    }

    public final C0ZTJ Qj() {
        return (C0ZTJ) this.p1.getValue();
    }

    public int Rj() {
        Lazy lazy = LiveScreenUtils.LIZ;
        return LiveScreenUtils.LIZIZ(this.context);
    }

    public int Sj() {
        Lazy lazy = LiveScreenUtils.LIZ;
        return LiveScreenUtils.LIZLLL(this.context);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Xh() {
        super.Xh();
        C0ZVO c0zvo = this.C1;
        if (c0zvo != null) {
            c0zvo.LIZIZ(this);
        }
    }

    public final Aweme getAweme() {
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        if (!(vHPreviewContextEh instanceof C920120ZwV) || (c920120ZwV = (C920120ZwV) vHPreviewContextEh) == null) {
            return null;
        }
        return c920120ZwV.x2;
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final int gj() {
        if (C0ZUU.LIZIZ()) {
            return 0;
        }
        return 2;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public boolean subscribeDirect() {
        Lazy lazy = LivePreviewPlayerSubscribeDirect.LIZ;
        return ((Boolean) LivePreviewPlayerSubscribeDirect.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final boolean wi() {
        return ((Boolean) LivePreviewColdBootExp.LIZ.getValue()).booleanValue();
    }

    public final String Pj() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsPlayerWidget");
        sb.append('@');
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public final void Vj() {
        ViewParent parent;
        ViewGroup viewGroup;
        ImageView imageView = this.f10145Y;
        if (imageView != null) {
            parent = imageView.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.f10145Y);
        }
        this.f10145Y = null;
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final void Dj() {
        MutableLiveData<C0ZU8> mutableLiveData;
        if (((Boolean) AbsPlayerWidget.Oi(Boolean.FALSE, "preview_smooth_leave_opt")).booleanValue()) {
            C916330ZqO c916330ZqO = (C916330ZqO) Nh(C916330ZqO.class);
            C0ZU8 value = null;
            if (c916330ZqO != null && (mutableLiveData = c916330ZqO.b) != null) {
                value = mutableLiveData.getValue();
            }
            if (!(value instanceof C0ZUA)) {
                if ((value instanceof C0ZUC) && value.LIZ != 1) {
                    return;
                }
            } else {
                return;
            }
        }
        super.Dj();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Rh() {
        super.Rh();
        WormholePreview wormholePreview = this.v1;
        if (wormholePreview != null) {
            wormholePreview.LJIJJLI(this.o, this, getAweme());
        }
        PlayerPrePrepareConfig playerPrePrepareConfig = (PlayerPrePrepareConfig) LivePlayer.playerService().getConfig(PlayerPrePrepareConfig.class);
        if (playerPrePrepareConfig.getEnablePreviewPrePrepare()) {
            if (playerPrePrepareConfig.getEnablePreviewPrePrepareOpt()) {
                Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0ZU6
                    @Override // android.os.MessageQueue.IdleHandler
                    public final boolean queueIdle() {
                        this.LIZ.yj();
                        return false;
                    }
                });
            } else {
                yj();
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final int aj() {
        C0ZTJ c0ztjQj;
        if (C0ZVF.LIZ.getValue().LIZ() || (c0ztjQj = Qj()) == null) {
            return -1;
        }
        return ((Number) c0ztjQj.LJFF("sharpen_state", -1, true, true)).intValue();
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public void unLoad() {
        IRenderView renderView;
        View selfView;
        super.unLoad();
        LivePlayerView livePlayerView = this.f7909t;
        if (livePlayerView != null && (renderView = livePlayerView.getRenderView()) != null && (selfView = renderView.getSelfView()) != null) {
            selfView.removeOnLayoutChangeListener(this.b2);
        }
        EventBusWrapper.unregister(this);
        CompositeDisposable compositeDisposable = this.p2;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final HashMap<String, String> Wi() {
        Room room = this.o;
        if (room != null) {
            LiveLogParam liveLogParamFromRoom = LiveLogParamUtilKt.fromRoom(LiveLogParam.LJIIIZ, room);
            String enterFromMerge = Eh().j;
            liveLogParamFromRoom.getClass();
            Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
            liveLogParamFromRoom.LIZ = enterFromMerge;
            liveLogParamFromRoom.LIZIZ = "live_cover";
            String actionType = Eh().k;
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            liveLogParamFromRoom.LJ = actionType;
            liveLogParamFromRoom.LIZJ("resolution_strategy", this.Z);
            liveLogParamFromRoom.LIZJ("strategy_info", this.H0);
            return liveLogParamFromRoom.toHashMap();
        }
        return new HashMap<>();
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public void Yh() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        LivePlayerView livePlayerView;
        LivePlayerView livePlayerView2;
        InterfaceC903780ZQv extraRenderView;
        super.Yh();
        C1EWF.LIZIZ(6, "wormhole", "onStartPreview");
        if (mj()) {
            return;
        }
        C0ZUX c0zux = this.H1;
        ILivePlayerClient iLivePlayerClient = this.u;
        c0zux.getClass();
        Collection<InterfaceC904640ZUd> collectionValues = C0ZUW.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ILivePlayerClient iLivePlayerClientLIZIZ = ((InterfaceC904640ZUd) it.next()).LIZIZ();
            if (!Intrinsics.areEqual(iLivePlayerClientLIZIZ, iLivePlayerClient)) {
                iLivePlayerClientLIZIZ.release();
            }
        }
        C0ZUW.LIZIZ.clear();
        ILivePlayerClient iLivePlayerClient2 = this.u;
        if (iLivePlayerClient2 != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClient2.extraRenderController()) != null && iLivePlayerExtraRenderControllerExtraRenderController.isEnable() && (((livePlayerView = this.f7909t) == null || (extraRenderView = livePlayerView.getExtraRenderView()) == null || !extraRenderView.LIZIZ()) && (livePlayerView2 = this.f7909t) != null)) {
            livePlayerView2.setVisibility(0);
        }
        Uj();
        Vj();
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final C0ZUV Zi() {
        String multiStreamDefaultQualitySdkKey;
        C0ZUV c0zuv;
        ILiveMiscService iLiveMiscServiceLIZJ;
        Room room = this.o;
        if (room == null || (multiStreamDefaultQualitySdkKey = room.getMultiStreamDefaultQualitySdkKey()) == null) {
            multiStreamDefaultQualitySdkKey = "origin";
        }
        C0ZTJ c0ztjQj = Qj();
        if (c0ztjQj == null || (c0zuv = c0ztjQj.LIZLLL(this.o, multiStreamDefaultQualitySdkKey)) == null) {
            c0zuv = new C0ZUV(multiStreamDefaultQualitySdkKey, "4", null, 12);
        }
        Room room2 = this.o;
        if (room2 != null && room2.isMergeVSRoom() && Intrinsics.areEqual(c0zuv.LIZIZ, ProfileManager.VERSION) && (iLiveMiscServiceLIZJ = C912940Zkv.LIZJ()) != null) {
            iLiveMiscServiceLIZJ.setLiveProperties("live_vs_use_default_resolution", Boolean.FALSE);
        }
        this.Z = c0zuv.LIZIZ;
        this.H0 = c0zuv.LIZJ;
        return c0zuv;
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final C904920ZVf bj() {
        int iIntValue;
        if (C0ZVF.LIZ.getValue().getSrMove()) {
            return null;
        }
        C0ZTJ c0ztjQj = Qj();
        int iIntValue2 = 0;
        if (c0ztjQj != null) {
            iIntValue = ((Number) c0ztjQj.LJFF("sr_scale_init_value", 0, true, true)).intValue();
        } else {
            iIntValue = 0;
        }
        C0ZTJ c0ztjQj2 = Qj();
        if (c0ztjQj2 != null) {
            iIntValue2 = ((Number) c0ztjQj2.LJFF("sr_scale_start_value", 0, true, true)).intValue();
        }
        if (iIntValue <= 0 && iIntValue2 <= 0) {
            return null;
        }
        C904920ZVf c904920ZVf = new C904920ZVf();
        c904920ZVf.LIZ = iIntValue;
        c904920ZVf.LIZIZ = iIntValue2;
        return c904920ZVf;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        ILivePlayerClient iLivePlayerClient;
        IRoomEventHub eventHub;
        MutableLiveData<String> seiUpdate;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        ILivePlayerExtraRenderController.EventHub eventHubLIZLLL;
        C907040ZbP c907040ZbPLIZJ;
        super.onDestroy();
        EventBusWrapper.unregister(this);
        Room room = this.o;
        if (room != null && room.getCompoundSceneType() == 2) {
            oi(MessageType.COMMENTARY_CHANGE_MESSAGE.getIntType(), (C0ZQZ) this.P1.getValue());
        }
        ILivePlayerClient iLivePlayerClient2 = this.u;
        if (iLivePlayerClient2 != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClient2.extraRenderController()) != null && (eventHubLIZLLL = iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL()) != null && (c907040ZbPLIZJ = eventHubLIZLLL.LIZJ()) != null) {
            c907040ZbPLIZJ.removeObserver((AObjectS160S0100000_22) this.T1.getValue());
        }
        if (!C0ZOF.LIZ.getValue().booleanValue() && (iLivePlayerClient = this.u) != null && (eventHub = iLivePlayerClient.getEventHub()) != null && (seiUpdate = eventHub.getSeiUpdate()) != null) {
            seiUpdate.removeObserver(this.u2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0ZUX] */
    /* JADX WARN: Type inference failed for: r0v37, types: [X.0ZNe] */
    /* JADX WARN: Type inference failed for: r0v43, types: [X.0ZTw] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0ZUN] */
    public LivePlayerWidget() {
        C904570ZTw c904570ZTw;
        if (((C0ZU4) PreviewSlideDropFrameSetting.LIZIZ.getValue()).LIZIZ()) {
            c904570ZTw = new InterfaceC904860ZUz() { // from class: X.0ZTw
                public boolean LIZ;

                public final void LIZLLL(ILivePlayerClient iLivePlayerClient) {
                    ILiveOuterService iLiveOuterServiceLLLLLLIL;
                    if (this.LIZ && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null) {
                        iLiveOuterServiceLLLLLLIL.getStrategyOuterService();
                        UnifyStrategyOuterService unifyStrategyOuterService = UnifyStrategyOuterService.LIZ;
                        if (unifyStrategyOuterService != null) {
                            iLivePlayerClient.setDropFrame(0, ((Number) unifyStrategyOuterService.LJFF("liveplayer_drop_frame_interval", -1, true, true)).intValue(), ((Number) unifyStrategyOuterService.LJFF("liveplayer_drop_frame_min_framerate", 0, true, true)).intValue());
                            this.LIZ = false;
                        }
                    }
                }

                @Override // X.InterfaceC904860ZUz
                public final void LIZ(Room room, ILivePlayerClient iLivePlayerClient) {
                    if (room != null && iLivePlayerClient != null) {
                        LIZLLL(iLivePlayerClient);
                    }
                }

                @Override // X.InterfaceC904860ZUz
                public final void LIZIZ(Room room, ILivePlayerClient iLivePlayerClient) {
                    if (room != null && iLivePlayerClient != null) {
                        LIZLLL(iLivePlayerClient);
                    }
                }

                @Override // X.InterfaceC904860ZUz
                public final void LIZJ(Room room, ILivePlayerClient iLivePlayerClient) {
                    if (room != null && iLivePlayerClient != null) {
                        Lazy lazy = PreviewSlideDropFrameSetting.LIZIZ;
                        if (((C0ZU4) lazy.getValue()).LIZIZ() && ((C0ZU4) lazy.getValue()).LIZJ() && room.isGameRoom() == 0) {
                            return;
                        }
                        iLivePlayerClient.setDropFrame(1, ((C0ZU4) lazy.getValue()).LIZ(), ((C0ZU4) lazy.getValue()).LIZLLL());
                        this.LIZ = true;
                    }
                }
            };
        } else {
            c904570ZTw = null;
        }
        this.x1 = c904570ZTw;
        this.y1 = ((C0ZUD) PreviewRenderStrategySetting.LIZIZ.getValue()).LIZ() ? new InterfaceC904800ZUt() { // from class: X.0ZUN
            public boolean LIZ;
            public boolean LIZIZ;

            @Override // X.InterfaceC904800ZUt
            public final void LIZ(Room room, ILivePlayerClient iLivePlayerClient) {
                if (room != null && iLivePlayerClient != null) {
                    this.LIZ = false;
                    if (this.LIZIZ) {
                        this.LIZIZ = false;
                        iLivePlayerClient.disableVideoRender(false);
                        if (((C2019107oo) LiveAudioOnlyABRTransmissionExp.LIZIZ.getValue()).LIZ()) {
                            iLivePlayerClient.updateVideoStreamTransmissionStateIfPossible(true);
                        }
                    }
                }
            }

            @Override // X.InterfaceC904800ZUt
            public final void LIZIZ(Room room, ILivePlayerClient iLivePlayerClient) {
                if (room != null && iLivePlayerClient != null) {
                    this.LIZ = false;
                    if (this.LIZIZ) {
                        this.LIZIZ = false;
                        iLivePlayerClient.disableVideoRender(false);
                        if (((C2019107oo) LiveAudioOnlyABRTransmissionExp.LIZIZ.getValue()).LIZ()) {
                            iLivePlayerClient.updateVideoStreamTransmissionStateIfPossible(true);
                        }
                    }
                }
            }

            @Override // X.InterfaceC904800ZUt
            public final void LIZJ(Room room, ILivePlayerClient iLivePlayerClient) {
                if (room != null && iLivePlayerClient != null) {
                    this.LIZ = true;
                    Lazy lazy = LiveAudioOnlyABRTransmissionExp.LIZIZ;
                    if (((C2019107oo) lazy.getValue()).LIZ() && ((C2019107oo) lazy.getValue()).LIZJ() == 1) {
                        iLivePlayerClient.updateVideoStreamTransmissionStateIfPossible(false);
                    }
                }
            }

            @Override // X.InterfaceC904800ZUt
            public final void LIZLLL(Room room, ILivePlayerClient iLivePlayerClient) {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFirstFrame: clientCode:");
                Long lValueOf = null;
                if (iLivePlayerClient != null) {
                    numValueOf = Integer.valueOf(iLivePlayerClient.hashCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(",roomId:");
                if (room != null) {
                    lValueOf = Long.valueOf(room.getRoomId());
                }
                sb.append(lValueOf);
                StringBuilderCache.release(sb);
                if (room != null && iLivePlayerClient != null && this.LIZ) {
                    this.LIZIZ = true;
                    Lazy lazy = LiveAudioOnlyABRTransmissionExp.LIZIZ;
                    if (((C2019107oo) lazy.getValue()).LIZ() && ((C2019107oo) lazy.getValue()).LIZJ() == 2) {
                        iLivePlayerClient.updateVideoStreamTransmissionStateIfPossible(false);
                    }
                    iLivePlayerClient.disableVideoRender(true);
                }
            }
        } : null;
        this.C1 = new C0ZVO();
        this.H1 = new C0ZV4() { // from class: X.0ZUX
            @Override // X.C0ZV4
            public final boolean LIZ(ILivePlayerClient iLivePlayerClient) {
                return C0ZUW.LIZ.LIZ(iLivePlayerClient);
            }

            @Override // X.C0ZV4
            public final boolean LIZIZ(ILivePlayerClient iLivePlayerClient) {
                return C0ZUW.LIZ.LIZIZ(iLivePlayerClient);
            }

            @Override // X.C0ZV4
            public final void log(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                C0ZUW.LIZ.log(msg);
            }
        };
        this.L1 = new C904550ZTu();
        this.P1 = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 687));
        this.T1 = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 690));
        this.V1 = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 688));
        this.b2 = new View.OnLayoutChangeListener() { // from class: X.0ZNe
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                AbstractC916380ZqT abstractC916380ZqT;
                Room room = this.a.o;
                if (room != null && room.isMergeVSRoom()) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i3 - i, i4 - i2);
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i;
                    LivePlayerWidget livePlayerWidget = this.a;
                    livePlayerWidget.getClass();
                    C909390ZfC c909390ZfC = (C909390ZfC) livePlayerWidget.Nh(C909390ZfC.class);
                    if (c909390ZfC != null && (abstractC916380ZqT = c909390ZfC.b) != null) {
                        abstractC916380ZqT.LJIJJ(marginLayoutParams);
                    }
                }
            }
        };
        this.g2 = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(227));
        this.u2 = new AObjectS160S0100000_22(this, 224);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Uj() {
        /*
            r6 = this;
            java.lang.Class<com.ss.android.ugc.aweme.proxy.service.ILiveSDKService> r1 = com.ss.android.ugc.aweme.proxy.service.ILiveSDKService.class
            r0 = 0
            X.0a5P r1 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.proxy.service.ILiveSDKService r1 = (com.ss.android.ugc.aweme.proxy.service.ILiveSDKService) r1
            java.lang.Class<com.bytedance.android.live.feature.api.IFeatureService> r0 = com.bytedance.android.live.feature.api.IFeatureService.class
            com.bytedance.android.live.base.IService r0 = r1.getService(r0)
            com.bytedance.android.live.feature.api.IFeatureService r0 = (com.bytedance.android.live.feature.api.IFeatureService) r0
            if (r0 == 0) goto L89
            X.0ZkM r3 = r0.getFeatureManager()
            if (r3 == 0) goto L89
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r6.o
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = com.bytedance.livesdk.preview.widgets.AbsPlayerWidget.dj(r0)
            r5 = 0
            if (r0 == 0) goto L8e
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData r0 = r0.getLiveCoreSDKData()
            if (r0 == 0) goto L8e
            java.util.List r0 = r0.getQualityList()
            if (r0 == 0) goto L8e
            java.util.Iterator r4 = r0.iterator()
        L32:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L8c
            java.lang.Object r2 = r4.next()
            r0 = r2
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r0
            java.lang.String r1 = r0.sdkKey
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r6.u
            if (r0 == 0) goto L8a
            java.lang.String r0 = r0.getCurrentResolution()
        L49:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L32
        L4f:
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r2 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality) r2
            if (r2 == 0) goto L8e
            int r0 = r2.level
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 != 0) goto L82
        L5b:
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r6.u
            if (r0 == 0) goto L63
            java.lang.String r5 = r0.getCurrentResolution()
        L63:
            java.lang.String r0 = "origin"
            boolean r0 = android.text.TextUtils.equals(r5, r0)
            if (r0 == 0) goto L82
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r6.o
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = com.bytedance.livesdk.preview.widgets.AbsPlayerWidget.dj(r0)
            if (r0 == 0) goto L82
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData r0 = r0.getLiveCoreSDKData()
            if (r0 == 0) goto L82
            java.util.List r0 = r0.getQualityList()
            if (r0 == 0) goto L82
            r0.size()
        L82:
            java.lang.String r1 = "last_resolution_level"
            com.bytedance.android.live.feature.api.FeatureType r0 = com.bytedance.android.live.feature.api.FeatureType.DYNAMIC
            r3.LJIILL(r1, r2, r0)
        L89:
            return
        L8a:
            r0 = r5
            goto L49
        L8c:
            r2 = r5
            goto L4f
        L8e:
            r2 = r5
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget.Uj():void");
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public void Wh() {
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe2;
        PublishSubject publishSubjectOnEvent3;
        Disposable disposableSubscribe3;
        PublishSubject publishSubjectOnEvent4;
        Disposable disposableSubscribe4;
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe5;
        CompositeDisposable compositeDisposable;
        super.Wh();
        C908190ZdG c908190ZdG = (C908190ZdG) Nh(C908190ZdG.class);
        this.L0 = c908190ZdG;
        if (c908190ZdG != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) c908190ZdG.h.LIZ(c908190ZdG, C908190ZdG.l[6])) != null && (observableOnValueChanged = interfaceC1162704Zy.onValueChanged()) != null && (disposableSubscribe5 = observableOnValueChanged.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 386), 151))) != null && (compositeDisposable = this.p2) != null) {
            compositeDisposable.add(disposableSubscribe5);
        }
        C0QFW c0qfw = (C0QFW) Nh(C0QFW.class);
        if (c0qfw != null) {
            InterfaceC1616790s4A interfaceC1616790s4A2 = (InterfaceC1616790s4A) c0qfw.c.LIZ(c0qfw, C0QFW.d[1]);
            if (interfaceC1616790s4A2 != null && (publishSubjectOnEvent4 = interfaceC1616790s4A2.onEvent()) != null && (disposableSubscribe4 = publishSubjectOnEvent4.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 387), 151))) != null) {
                autoDispose(disposableSubscribe4);
            }
            InterfaceC1616790s4A interfaceC1616790s4A3 = (InterfaceC1616790s4A) c0qfw.b.LIZ(c0qfw, C0QFW.d[0]);
            if (interfaceC1616790s4A3 != null && (publishSubjectOnEvent3 = interfaceC1616790s4A3.onEvent()) != null && (disposableSubscribe3 = publishSubjectOnEvent3.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 388), 151))) != null) {
                autoDispose(disposableSubscribe3);
            }
        }
        C0ZVG c0zvg = this.M;
        if (c0zvg != null && (interfaceC1616790s4ABl1 = c0zvg.bl1()) != null && (publishSubjectOnEvent2 = interfaceC1616790s4ABl1.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent2.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 390), 151))) != null) {
            autoDispose(disposableSubscribe2);
        }
        C0ZVG c0zvg2 = this.M;
        if (c0zvg2 != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c0zvg2.x.LIZ(c0zvg2, C0ZVG.y[2])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 391), 151))) != null) {
            autoDispose(disposableSubscribe);
        }
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public void Zh() {
        boolean z;
        C0ZVG c0zvg;
        ILivePlayerClient iLivePlayerClient;
        IRoomEventHub eventHub;
        MutableLiveData<Integer> smoothSwitchResolutionError;
        LivePlayerView livePlayerView;
        IRenderView renderView;
        LivePlayerView livePlayerView2;
        LivePlayerView livePlayerView3;
        InterfaceC903780ZQv extraRenderView;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        super.Zh();
        if (mj()) {
            return;
        }
        Uj();
        ILivePlayerClient iLivePlayerClient2 = this.u;
        if (iLivePlayerClient2 != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClient2.extraRenderController()) != null && iLivePlayerExtraRenderControllerExtraRenderController.isEnable()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (((livePlayerView2 = this.f7909t) == null || (extraRenderView = livePlayerView2.getExtraRenderView()) == null || !extraRenderView.LIZIZ()) && (livePlayerView3 = this.f7909t) != null)) {
            livePlayerView3.setVisibility(8);
        }
        if (((Boolean) AbsPlayerWidget.Oi(Boolean.FALSE, "live_clear_renderview")).booleanValue() && (livePlayerView = this.f7909t) != null && (renderView = livePlayerView.getRenderView()) != null) {
            renderView.setVisibility(8);
        }
        PreviewAutoResolution previewAutoResolution = this.V0;
        if (previewAutoResolution != null) {
            Runnable runnable = previewAutoResolution.LIZLLL;
            if (runnable != null) {
                QmiHandler.removeCallbacks2(previewAutoResolution.LIZIZ, runnable);
            }
            previewAutoResolution.LIZLLL = null;
            Runnable runnable2 = previewAutoResolution.LJ;
            if (runnable2 != null) {
                QmiHandler.removeCallbacks2(previewAutoResolution.LIZIZ, runnable2);
            }
            previewAutoResolution.LJ = null;
            Observer<Integer> observer = previewAutoResolution.LIZJ;
            if (observer != null && (c0zvg = previewAutoResolution.LIZ) != null && (iLivePlayerClient = c0zvg.c) != null && (eventHub = iLivePlayerClient.getEventHub()) != null && (smoothSwitchResolutionError = eventHub.getSmoothSwitchResolutionError()) != null) {
                smoothSwitchResolutionError.removeObserver(observer);
            }
            previewAutoResolution.LIZJ = null;
        }
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public void gi() {
        IStrategyService iStrategyService;
        C0ZVG c0zvg;
        ILivePlayerClient iLivePlayerClient;
        super.gi();
        boolean z = C170200eH.LIZ;
        String authorUid = null;
        boolean z2 = false;
        if (C170200eH.LIZ) {
            C0ZUO c0zuo = this.P0;
            if (c0zuo != null && (c0zvg = this.M) != null && (iLivePlayerClient = c0zvg.c) != null) {
                if (c0zuo.LIZ) {
                    C1EWF.LIZIZ(4, "LivePlayerWidget", "switch to cellular");
                    iLivePlayerClient.switchToCellularNetwork(0, "unknown");
                } else {
                    C1EWF.LIZIZ(4, "LivePlayerWidget", "switch to default");
                    iLivePlayerClient.switchToDefaultNetwork(0, "unknown");
                }
            }
            this.P0 = null;
        }
        if ((!this.q || this.o == null) && ((Boolean) LivePreviewPlayerOpt.LIZ.getValue()).booleanValue() && this.r == null) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            if (this.o != null) {
                z2 = true;
            }
            booleanRef.element = z2;
            C904590ZTy c904590ZTy = C904600ZTz.LIZ;
            this.r = Observable.timer(C904600ZTz.LIZ.LIZIZ(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, booleanRef, 89), 151));
        }
        if (C275710AkY.LIZ.getValue().LIZIZ() && (iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class)) != null) {
            Aweme aweme = getAweme();
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            }
            iStrategyService.updateAnchorId(authorUid);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0187  */
    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void jj() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget.jj():void");
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final String cj(Room room) {
        return super.cj(room);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0ZUP c0zup) {
        ILivePlayerClient iLivePlayerClient;
        C0ZVG c0zvg = this.M;
        if (c0zvg != null && (iLivePlayerClient = c0zvg.c) != null) {
            iLivePlayerClient.unmute("LivePlayerWidget.onEvent");
        }
    }

    public static C0ZPO Nj(IClip iClip) {
        return new C0ZPO(iClip.getX(), iClip.getY(), iClip.getW(), iClip.getH());
    }

    public final void Oj(ILivePlayerExtraRenderController iLivePlayerExtraRenderController) {
        Context context = this.context;
        if (context == null) {
            return;
        }
        ImageView imageView = new ImageView(context);
        imageView.setForeground(ContextCompat.getDrawable(context, R.color.__res_0x7f061206));
        iLivePlayerExtraRenderController.LJIIJ(imageView);
    }

    @Subscribe
    public final void onEvent(C0ZUL event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Room room = this.o;
        if (room != null && event.LIZ == room.getId()) {
            Dj();
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        ILiveService liveService = TTLiveService.getLiveService();
        boolean z = false;
        if (liveService != null && liveService.shouldUseNewLivePlayerLayout()) {
            if (newConfig.orientation == 2) {
                z = true;
            }
            C0ZVG c0zvg = this.M;
            if (c0zvg != null) {
                c0zvg.u = !z;
            }
            Mj(C915890Zpg.LIZIZ(newConfig.screenWidthDp), C915890Zpg.LIZIZ(newConfig.screenHeightDp), "onConfigurationChanged");
        }
    }

    @Subscribe
    public final void onEvent(C1127604Ml event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Room room = this.o;
        if (room != null && event.LIZ == room.getId()) {
            Dj();
        }
    }

    @Subscribe
    public final void onNetSwitch(C0ZUO event) {
        ILivePlayerClient iLivePlayerClient;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = C170200eH.LIZ;
        if (C170200eH.LIZ) {
            if (isVisible()) {
                C0ZVG c0zvg = this.M;
                if (c0zvg != null && (iLivePlayerClient = c0zvg.c) != null) {
                    if (event.LIZ) {
                        C1EWF.LIZIZ(4, "LivePlayerWidget", "switch to cellular");
                        iLivePlayerClient.switchToCellularNetwork(0, "unknown");
                        return;
                    } else {
                        C1EWF.LIZIZ(4, "LivePlayerWidget", "switch to default");
                        iLivePlayerClient.switchToDefaultNetwork(0, "unknown");
                        return;
                    }
                }
                return;
            }
            this.P0 = event;
        }
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final void vj(Map<String, String> map) {
        if (((Boolean) LivePreviewTraceData.LIZJ.getValue()).booleanValue()) {
            Map<? extends String, ? extends String> mapLIZIZ = LivePreviewTraceData.LIZIZ(getAweme());
            Map mapLIZ = LivePreviewTraceData.LIZ(getAweme());
            if (map != null) {
                map.putAll(mapLIZIZ);
                map.put("behavior", FormatExtensionKtKt.toJSONString(mapLIZ));
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void Sh(int i) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        InterfaceC1616790s4A<C04LJ> interfaceC1616790s4AZk1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        CompositeDisposable compositeDisposable;
        super.Sh(i);
        if (Eh().l && ((C04MN) this.f7908O.getValue()).LIZ) {
            CompositeDisposable compositeDisposable2 = this.p2;
            if (compositeDisposable2 != null) {
                compositeDisposable2.dispose();
            }
            this.p2 = new CompositeDisposable();
            C659660PnN c659660PnN = (C659660PnN) this.g2.getValue();
            if (c659660PnN != null && (interfaceC1616790s4AZk1 = c659660PnN.Zk1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AZk1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new Function1<C04LJ, Unit>() { // from class: com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget$tryRegisterSmoothLeavePreEvent$1
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
                /* JADX WARN: Removed duplicated region for block: B:43:0x00fa  */
                /* JADX WARN: Removed duplicated region for block: B:44:0x00ff  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C04LJ r15) {
                    /*
                        Method dump skipped, instructions count: 278
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget$tryRegisterSmoothLeavePreEvent$1.invoke(java.lang.Object):java.lang.Object");
                }
            }, 151))) != null && (compositeDisposable = this.p2) != null) {
                compositeDisposable.add(disposableSubscribe);
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final void lj(Room room) {
        LiveCoreSDKData.Extension extension;
        LiveCoreSDKData.Clip gameClip;
        IClip cameraClipCustom;
        C0ZPO c0zpo;
        boolean z;
        C0ZOY c0zoyGameExtraRenderController;
        Intrinsics.checkNotNullParameter(room, "room");
        if (room.getCompoundSceneType() != 1 || (extension = room.getExtension()) == null) {
            return;
        }
        String str = extension.multiViewData;
        if ((str != null && str.length() != 0) || (gameClip = extension.getGameClip()) == null || (cameraClipCustom = extension.getCameraClipCustom()) == null) {
            return;
        }
        C0ZPO c0zpoNj = Nj(gameClip);
        C0ZPO c0zpoNj2 = Nj(cameraClipCustom);
        ILiveCoreSDKData.ICameraHorizontalPosition cameraHorizontalPosition = extension.getCameraHorizontalPosition();
        if (cameraHorizontalPosition != null) {
            c0zpo = new C0ZPO(cameraHorizontalPosition.getX(), cameraHorizontalPosition.getY(), cameraHorizontalPosition.getW(), cameraHorizontalPosition.getH());
        } else {
            c0zpo = null;
        }
        int i = extension.cameraHorizontalType;
        if (extension.getCameraHidden() == 1) {
            z = true;
        } else {
            z = false;
        }
        C0ZPL c0zpl = new C0ZPL(new C0ZPM(c0zpoNj, c0zpoNj2, c0zpo, i, z), 126);
        ILivePlayerClient iLivePlayerClient = this.u;
        if (iLivePlayerClient != null && (c0zoyGameExtraRenderController = iLivePlayerClient.gameExtraRenderController()) != null) {
            c0zoyGameExtraRenderController.LJ(c0zpl);
        }
    }

    @Subscribe
    public final void onEvent(C0ZUH event) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        Long l = event.LIZ;
        Room room = this.o;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        if (Intrinsics.areEqual(l, lValueOf)) {
            IndependentTaskManager.LIZLLL("LivePlayerWidget", "OnIndependentStopPreview called");
            Zh();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00e8  */
    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Qh(com.bytedance.android.livesdkapi.depend.model.live.Room r10) throws java.lang.IllegalAccessException, org.json.JSONException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r9 = this;
            super.Qh(r10)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.register(r9)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            r5 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.String r0 = "predict_type"
            org.json.JSONObject r2 = r2.putOpt(r0, r1)
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r9.Eh()
            java.lang.String r1 = r0.j
            java.lang.String r0 = "enter_from_merge"
            org.json.JSONObject r3 = r2.putOpt(r0, r1)
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r1 = r9.Eh()
            boolean r0 = r1 instanceof X.C920120ZwV
            r2 = 0
            if (r0 == 0) goto Leb
            X.0ZwV r1 = (X.C920120ZwV) r1
            if (r1 == 0) goto Leb
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.x2
        L31:
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            X.C917840Zsp.LIZJ(r0, r3)
            X.0ZU0 r8 = X.C010X.LIZ()
            X.0ZU0 r0 = X.C010X.LIZ()
            boolean r0 = r0.LIZLLL()
            if (r0 == 0) goto Le8
            X.0ZTJ r4 = r9.Qj()
            r3 = 1
            if (r4 == 0) goto Le8
            java.lang.String r1 = "preview_pre_connect"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r4.LJFF(r1, r0, r3, r5)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r3) goto Le8
        L5d:
            boolean r0 = r8.LIZIZ()
            if (r0 != 0) goto L65
            if (r3 == 0) goto Lc1
        L65:
            java.lang.String r1 = r9.cj(r10)
            if (r1 == 0) goto Lc1
            com.bytedance.android.livesdkapi.player.preload.model.PlayerPreloadRequest$Builder r7 = new com.bytedance.android.livesdkapi.player.preload.model.PlayerPreloadRequest$Builder
            r7.<init>()
            r7.LIZIZ = r5
            long r5 = r8.LIZ()
            r3 = 0
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 <= 0) goto L7e
            r7.LIZ = r5
        L7e:
            r7.LIZJ = r1
            boolean r0 = r8.LIZJ()
            if (r0 == 0) goto Laf
            X.0ZVF r0 = X.C0ZVF.LIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.model.LiveUnifyBoxConfig r0 = (com.bytedance.android.livesdkapi.model.LiveUnifyBoxConfig) r0
            boolean r0 = r0.getResolutionMove()
            if (r0 == 0) goto Le3
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r9.o
            if (r0 == 0) goto L9e
            java.lang.String r2 = r0.getMultiStreamDefaultQualitySdkKey()
            if (r2 != 0) goto La0
        L9e:
            java.lang.String r2 = ""
        La0:
            X.0ZTJ r1 = r9.Qj()
            if (r1 == 0) goto Laf
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r9.o
            java.lang.String r0 = r1.LIZ(r0, r2)
            if (r0 == 0) goto Laf
            r2 = r0
        Laf:
            r7.resolution(r2)
            com.bytedance.android.livesdkapi.player.preload.model.PlayerPreloadRequest r1 = r7.LIZ()
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService r0 = com.bytedance.android.live.player.api.LivePlayer.playerService()
            X.0AwD r0 = r0.getPreloadService()
            r0.LIZ(r1)
        Lc1:
            X.0ZU5 r0 = X.C0ZU5.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Le2
            java.lang.Class<com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService> r0 = com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService r0 = (com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService) r0
            if (r0 == 0) goto Le2
            com.bytedance.android.live.platformplayer.effect.IPlayerEffectHelper r0 = r0.effectHelper()
            if (r0 == 0) goto Le2
            r0.prepare()
        Le2:
            return
        Le3:
            java.lang.String r2 = r9.Yi()
            goto Laf
        Le8:
            r3 = 0
            goto L5d
        Leb:
            r0 = r2
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget.Qh(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final int Xi(String triggerType) {
        Map map;
        String str;
        Integer intOrNull;
        IFeatureService iFeatureServiceLIZJ;
        InterfaceC912590ZkM featureManager;
        InterfaceC902890ZNk featureOuterService;
        IFeatureService iFeatureServiceLIZ;
        InterfaceC912590ZkM featureManager2;
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        if (C0ZVF.LIZ.getValue().getQosConstraintMove()) {
            return 0;
        }
        ABManager aBManager = ABManager.getInstance();
        C0ZU2 c0zu2 = C0ZU7.LIZ;
        C0ZU2 c0zu22 = (C0ZU2) aBManager.getValueSafely(true, "live_feed_player_qos_constraint", 31744, C0ZU2.class, c0zu2);
        if (c0zu22 == null) {
            c0zu22 = c0zu2;
        }
        if (!c0zu22.LIZ()) {
            return 0;
        }
        C0ZU2 c0zu23 = (C0ZU2) ABManager.getInstance().getValueSafely(true, "live_feed_player_qos_constraint", 31744, C0ZU2.class, c0zu2);
        if (c0zu23 != null) {
            c0zu2 = c0zu23;
        }
        List<String> listLIZIZ = c0zu2.LIZIZ();
        if (listLIZIZ != null) {
            for (String str2 : listLIZIZ) {
                if (C0ZTO.LIZ) {
                    C0ZTJ c0ztjQj = Qj();
                    if (c0ztjQj != null && (iFeatureServiceLIZJ = c0ztjQj.LIZJ()) != null && (featureManager = iFeatureServiceLIZJ.getFeatureManager()) != null) {
                        featureManager.LIZIZ(str2);
                    }
                } else {
                    ILiveService iLiveService = (ILiveService) this.g1.getValue();
                    if (iLiveService != null && (featureOuterService = iLiveService.getFeatureOuterService()) != null && (iFeatureServiceLIZ = ((C902900ZNl) featureOuterService).LIZ()) != null && (featureManager2 = iFeatureServiceLIZ.getFeatureManager()) != null) {
                        featureManager2.LIZIZ(str2);
                    }
                }
            }
        }
        C0ZTJ c0ztjQj2 = Qj();
        if (c0ztjQj2 == null || (map = (Map) c0ztjQj2.LJFF("preview_qos_constraint", new LinkedHashMap(), true, true)) == null || !(!map.isEmpty()) || (str = (String) map.get(triggerType)) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    @Subscribe
    public final void onEvent(C0ZUK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Room room = this.o;
        if (room != null && event.LIZ == room.getId()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trigger wormhole by touch! isInWormhole:");
            WormholePreview wormholePreview = this.v1;
            Boolean boolValueOf = null;
            if (wormholePreview != null) {
                boolValueOf = Boolean.valueOf(wormholePreview.isInWormhole());
            }
            sb.append(boolValueOf);
            C1EWF.LIZIZ(4, "wormhole", StringBuilderCache.release(sb));
            WormholePreview wormholePreview2 = this.v1;
            if (wormholePreview2 != null && (!wormholePreview2.isInWormhole())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("try touch pre room, mBackFromExitWormhole: ");
                sb2.append(wormholePreview2.LJIJJ);
                wormholePreview2.log(StringBuilderCache.release(sb2));
                if (wormholePreview2.LJJIJ) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onTouchPreRoom, room_id: ");
                    sb3.append(wormholePreview2.LJII);
                    sb3.append("...");
                    wormholePreview2.log(StringBuilderCache.release(sb3));
                    if (wormholePreview2.LIZIZ == 0) {
                        wormholePreview2.LJ();
                        C2037007rh c2037007rh = wormholePreview2.LIZLLL;
                        if (c2037007rh != null) {
                            QArchLiveData<Boolean> qArchLiveData = c2037007rh.b;
                            AbsPlayerWidget absPlayerWidget = wormholePreview2.LIZ;
                            Intrinsics.checkNotNull(absPlayerWidget, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                            qArchLiveData.observe(absPlayerWidget, wormholePreview2.LJJIJLIJ);
                        }
                        if (wormholePreview2.LJIJJ) {
                            wormholePreview2.LIZIZ = 1;
                        } else {
                            wormholePreview2.LIZIZ = 1;
                            wormholePreview2.LJFF();
                        }
                    }
                }
            }
        }
    }

    @Subscribe
    public final void onEvent(C1127704Mm event) {
        C904550ZTu c904550ZTu;
        Long l;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Eh().l && (c904550ZTu = this.L1) != null) {
            Room room = this.o;
            c904550ZTu.log("onEnterCurrentRoom begin ");
            if (C904550ZTu.LIZLLL() && !c904550ZTu.LIZJ) {
                c904550ZTu.LIZLLL = room;
                c904550ZTu.LIZIZ = this;
                boolean zDi = Di();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEnterCurrentRoom result:");
                sb.append(zDi);
                sb.append(' ');
                c904550ZTu.log(StringBuilderCache.release(sb));
                c904550ZTu.LIZJ = zDi;
                if (zDi) {
                    TransmitHandler transmitHandler = c904550ZTu.LIZ;
                    RunnableC904560ZTv runnableC904560ZTv = c904550ZTu.LJ;
                    ILiveService liveService = TTLiveService.getLiveService();
                    long jLongValue = 1000;
                    if (liveService != null && (l = (Long) liveService.getLiveSettingValue("live_non_same_stream_back_preview_delay_duration", 1000L)) != null) {
                        jLongValue = l.longValue();
                    }
                    transmitHandler.postDelayed(runnableC904560ZTv, jLongValue);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006e A[PHI: r8 r12
      0x006e: PHI (r8v3 int) = (r8v2 int), (r8v0 int), (r8v0 int) binds: [B:30:0x0067, B:19:0x004f, B:25:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x006e: PHI (r12v1 int) = (r12v0 int), (r12v4 int), (r12v4 int) binds: [B:30:0x0067, B:19:0x004f, B:25:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0073 A[PHI: r3 r8 r12
      0x0073: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:32:0x006f, B:33:0x0071, B:26:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x0073: PHI (r8v4 int) = (r8v3 int), (r8v3 int), (r8v7 int) binds: [B:32:0x006f, B:33:0x0071, B:26:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x0073: PHI (r12v2 int) = (r12v1 int), (r12v1 int), (r12v4 int) binds: [B:32:0x006f, B:33:0x0071, B:26:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:35:0x007c, B:39:0x0093, B:41:0x00a0, B:43:0x00a4, B:45:0x00a8, B:48:0x00af), top: B:59:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00eb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ec A[RETURN] */
    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String Ki(java.lang.String r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget.Ki(java.lang.String, java.lang.String):java.lang.String");
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final void tj(Room room, String eventType, String reason) throws JSONException {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("event_type", eventType);
            String str = Eh().o;
            if (str == null) {
                str = "";
            }
            jSONObject.put("request_id", str);
            jSONObject.put("room_id", room.getId());
            jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
            jSONObject.put("enter_from_merge", Eh().j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.liv153", "molivder", "java/lang/Exception", ProfileManager.VERSION);
        }
        ((C0ZUQ) C0ZUQ.LIZIZ()).monitorStatus("ttlive_live_stream_data_error", 1, jSONObject);
        C1EWF.LIZIZ(6, "LivePlayerWidget", " ttlive_live_stream_data_error valid room reason:" + jSONObject);
    }

    public final void Mj(int i, int i2, String str) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        IRenderView renderView;
        View selfView;
        ILivePlayerClient client;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        ILivePlayerClient client2;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController2;
        ILivePlayerClient client3;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController3;
        C903530ZPw c903530ZPwContext;
        String str2;
        IRenderView renderView2;
        int height;
        int i3;
        boolean z;
        View view;
        ILiveService liveService;
        Object parent;
        int iLIZLLL;
        View view2;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = i2;
        ViewGroup viewGroup = this.containerView;
        Object parent2 = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 != null) {
            if (intRef.element <= 0) {
                ViewGroup viewGroup2 = this.containerView;
                if (viewGroup2 != null) {
                    parent = viewGroup2.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof View) && (view2 = (View) parent) != null) {
                    iLIZLLL = view2.getWidth();
                } else {
                    Lazy lazy = LiveScreenUtils.LIZ;
                    iLIZLLL = LiveScreenUtils.LIZLLL(this.context);
                }
                intRef.element = iLIZLLL;
            }
            if (intRef2.element <= 0) {
                ViewGroup viewGroup3 = this.containerView;
                if (viewGroup3 != null) {
                    parent2 = viewGroup3.getParent();
                }
                if ((parent2 instanceof View) && (view = (View) parent2) != null) {
                    height = view.getHeight();
                    if (height > 0 && (liveService = TTLiveService.getLiveService()) != null) {
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(liveService.getLiveSettingValue("live_preview_holder_height_opt", bool), bool)) {
                            if (this instanceof C0ZUT) {
                                z = true;
                                i3 = height;
                            } else {
                                i3 = C14HE.LJIJ + height;
                                z = true;
                            }
                        }
                        intRef2.element = i3;
                        String strPj = Pj();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("use parentHeight:");
                        sb.append(z);
                        sb.append(", parentHeight:");
                        sb.append(height);
                        sb.append(", bottom:");
                        sb.append(C14HE.LJIJ);
                        sb.append(", viewPagerHeight:");
                        sb.append(C920003bv.LIZ.LIZJ);
                        sb.append("}, source:");
                        sb.append(str);
                        C1EWF.LIZIZ(4, strPj, StringBuilderCache.release(sb));
                    }
                } else {
                    height = 0;
                }
                int i4 = C14HE.LJIIL;
                i3 = C920003bv.LIZ.LIZJ + C14HE.LJIJ;
                z = false;
                intRef2.element = i3;
                String strPj2 = Pj();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("use parentHeight:");
                sb2.append(z);
                sb2.append(", parentHeight:");
                sb2.append(height);
                sb2.append(", bottom:");
                sb2.append(C14HE.LJIJ);
                sb2.append(", viewPagerHeight:");
                sb2.append(C920003bv.LIZ.LIZJ);
                sb2.append("}, source:");
                sb2.append(str);
                C1EWF.LIZIZ(4, strPj2, StringBuilderCache.release(sb2));
            }
            layoutParams2.width = intRef.element;
            layoutParams2.height = intRef2.element;
            layoutParams2.gravity = 48;
            layoutParams2.topMargin = 0;
            layoutParams2.leftMargin = 0;
            ViewGroup viewGroup4 = this.containerView;
            if (viewGroup4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup4, layoutParams2);
            }
        }
        C0ZVG c0zvg = this.M;
        if (c0zvg != null) {
            c0zvg.v.setValue(TuplesKt.to(Integer.valueOf(intRef.element), Integer.valueOf(intRef2.element)));
        }
        final ILiveService liveService2 = TTLiveService.getLiveService();
        if (liveService2 != null) {
            String str3 = "";
            if (this.w == null && C0ZU3.LIZ.LIZ()) {
                C1EWF.LIZIZ(4, Pj(), "livePlayerLayoutManager is null, recreate it");
                ILivePlayerClient iLivePlayerClient = this.u;
                if (iLivePlayerClient != null && (renderView2 = iLivePlayerClient.getRenderView()) != null) {
                    ILivePlayerClient iLivePlayerClient2 = this.u;
                    if (iLivePlayerClient2 != null) {
                        IPlayerFeature.LIZ.getClass();
                        iLivePlayerClient2.registerPlayerFeature(IPlayerFeature.Companion.LIZ("use_new_layout"));
                    }
                    ILivePlayerPosition livePlayerPosition = liveService2.getLivePlayerPosition(renderView2);
                    InterfaceC904770ZUq interfaceC904770ZUqPi = Pi();
                    if (interfaceC904770ZUqPi != null && interfaceC904770ZUqPi.LJ(uj(""))) {
                        livePlayerPosition.setGravity(51);
                        livePlayerPosition.setScaleType(1);
                    }
                    this.v = livePlayerPosition;
                    C0ZVG c0zvg2 = this.M;
                    if (c0zvg2 != null) {
                        c0zvg2.u = !C0ZUU.LIZIZ();
                    }
                    C0ZVG c0zvg3 = this.M;
                    if (c0zvg3 != null) {
                        c0zvg3.s = this.v;
                    }
                    ILivePlayerLayoutManager livePlayerLayoutManager = liveService2.getLivePlayerLayoutManager();
                    this.w = livePlayerLayoutManager;
                    C0ZVG c0zvg4 = this.M;
                    if (c0zvg4 != null) {
                        c0zvg4.r = livePlayerLayoutManager;
                    }
                    if (livePlayerLayoutManager != null) {
                        ILivePlayerPosition iLivePlayerPosition = this.v;
                        Intrinsics.checkNotNull(iLivePlayerPosition);
                        livePlayerLayoutManager.init(iLivePlayerPosition);
                    }
                }
            } else if (this.w == null) {
                C1EWF.LIZIZ(4, Pj(), "livePlayerLayoutManager is null, but switch is false");
            }
            ILivePlayerLayoutManager iLivePlayerLayoutManager = this.w;
            if (iLivePlayerLayoutManager != null) {
                ILivePlayerClient iLivePlayerClient3 = this.u;
                if (iLivePlayerClient3 != null && (c903530ZPwContext = iLivePlayerClient3.context()) != null && (str2 = c903530ZPwContext.LJIIL) != null) {
                    str3 = str2;
                }
                String strUj = uj(str3);
                LivePlayerLayoutContext livePlayerLayoutContext = liveService2.getLivePlayerLayoutContext(new LayoutContextCollect() { // from class: X.0ZNd
                    public final Pair<Integer, Integer> LIZ;

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final Function0<ExtraLayoutData> LIZ() {
                        return null;
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final C903270ZOw LIZIZ() {
                        return null;
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final Function0<ExtraLayoutData> LIZLLL() {
                        return null;
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final DataCenter getDataCenter() {
                        return null;
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final ILivePlayerPosition getPreviewPlayerPosition() {
                        return null;
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final Context getActivityContext() {
                        return this.LIZIZ.context;
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final ILivePlayerClient getLivePlayerClient() {
                        return this.LIZIZ.u;
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final Room getRoom() {
                        return this.LIZIZ.o;
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final int getScreenHeight() {
                        return intRef2.element;
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final int getScreenWidth() {
                        return intRef.element;
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final LiveMode getStreamType() {
                        Room room = this.LIZIZ.o;
                        if (room != null) {
                            return room.getStreamType();
                        }
                        return null;
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final StreamUrl getStreamUrl() {
                        return AbsPlayerWidget.dj(this.LIZIZ.o);
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final int getVideoHeight() {
                        return this.LIZ.getSecond().intValue();
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final int getVideoWidth() {
                        return this.LIZ.getFirst().intValue();
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final boolean isPortrait() {
                        C0ZVG c0zvg5 = this.LIZIZ.M;
                        if (c0zvg5 != null) {
                            return c0zvg5.u;
                        }
                        return true;
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final C903220ZOr LIZJ() {
                        C183O c183oLJFF;
                        C1HOT gameStickerServiceV2 = liveService2.getGameStickerServiceV2();
                        if (gameStickerServiceV2 != null && (c183oLJFF = gameStickerServiceV2.LJFF(GameStickerScene.PREVIEW)) != null) {
                            return c183oLJFF.al1();
                        }
                        return null;
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final C0ZP4 getUseScene() {
                        C903530ZPw c903530ZPwContext2;
                        C0ZP4 c0zp4;
                        ILivePlayerClient iLivePlayerClient4 = this.LIZIZ.u;
                        if (iLivePlayerClient4 == null || (c903530ZPwContext2 = iLivePlayerClient4.context()) == null || (c0zp4 = c903530ZPwContext2.LIZJ) == null) {
                            return C0ZP4.LIZ;
                        }
                        return c0zp4;
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public final int getMarginTop() {
                        AbstractC916380ZqT abstractC916380ZqT;
                        Room room = this.LIZIZ.o;
                        if (room != null && room.isMergeVSRoom()) {
                            LivePlayerWidget livePlayerWidget = this.LIZIZ;
                            livePlayerWidget.getClass();
                            C909390ZfC c909390ZfC = (C909390ZfC) livePlayerWidget.Nh(C909390ZfC.class);
                            if (c909390ZfC != null && (abstractC916380ZqT = c909390ZfC.b) != null) {
                                return abstractC916380ZqT.LJIIIZ();
                            }
                            return 100;
                        }
                        return LayoutContextCollect.DefaultImpls.getMarginTop(this);
                    }

                    @Override // com.bytedance.android.live.platformplayer.layout.LayoutContextCollect
                    public void onPlayerEvent(LivePlayerEvent event) {
                        MutableLiveData<LivePlayerEvent> mutableLiveData;
                        Intrinsics.checkNotNullParameter(event, "event");
                        C0ZVG c0zvg5 = this.LIZIZ.M;
                        if (c0zvg5 != null && (mutableLiveData = c0zvg5.f2669t) != null) {
                            mutableLiveData.setValue(event);
                        }
                    }

                    {
                        Pair<Integer, Integer> videoSize;
                        ILivePlayerClient iLivePlayerClient4 = this.LIZIZ.u;
                        this.LIZ = (iLivePlayerClient4 == null || (videoSize = iLivePlayerClient4.getVideoSize()) == null) ? TuplesKt.to(0, 0) : videoSize;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(livePlayerLayoutContext, "getLivePlayerLayoutContext(...)");
                iLivePlayerLayoutManager.onLayout(strUj, livePlayerLayoutContext, str);
            }
        }
        LivePlayerView livePlayerView = this.f7909t;
        if (livePlayerView != null && (client = livePlayerView.getClient()) != null && (iLivePlayerExtraRenderControllerExtraRenderController = client.extraRenderController()) != null && iLivePlayerExtraRenderControllerExtraRenderController.isEnable()) {
            C0ZVG c0zvg5 = this.M;
            if (c0zvg5 != null && c0zvg5.u) {
                LivePlayerView livePlayerView2 = this.f7909t;
                if (livePlayerView2 != null && (client3 = livePlayerView2.getClient()) != null && (iLivePlayerExtraRenderControllerExtraRenderController3 = client3.extraRenderController()) != null) {
                    iLivePlayerExtraRenderControllerExtraRenderController3.LJIILIIL();
                }
            } else {
                LivePlayerView livePlayerView3 = this.f7909t;
                if (livePlayerView3 != null && (client2 = livePlayerView3.getClient()) != null && (iLivePlayerExtraRenderControllerExtraRenderController2 = client2.extraRenderController()) != null) {
                    iLivePlayerExtraRenderControllerExtraRenderController2.LJIIL();
                }
            }
        }
        LivePlayerView livePlayerView4 = this.f7909t;
        if (livePlayerView4 != null && (renderView = livePlayerView4.getRenderView()) != null && (selfView = renderView.getSelfView()) != null) {
            selfView.addOnLayoutChangeListener(this.b2);
        }
    }
}
