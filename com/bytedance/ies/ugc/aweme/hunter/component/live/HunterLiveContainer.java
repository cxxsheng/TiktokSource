package com.bytedance.ies.ugc.aweme.hunter.component.live;

import X.C07W0;
import X.C0XNL;
import X.C0Y56;
import X.C0ZT3;
import X.C1684210tou;
import X.C1684220tov;
import X.C1972707hK;
import X.C670050Q9w;
import X.C909210Zeu;
import X.C941470aUw;
import X.C941480aUx;
import X.C945430abK;
import X.InterfaceC311710C3q;
import X.InterfaceC669630Q8g;
import X.InterfaceC904320ZSx;
import X.InterfaceC909370ZfA;
import X.InterfaceC942190aW6;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.feedv2.widget.LivePreviewMultiLinkCommonWidget;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hunter.component.HunterDataManager;
import com.bytedance.ies.ugc.aweme.hunter.component.live.HunterLiveContainer;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.InteractFeedViewManager;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.multilink.LivePreviewMultiLinkLoader;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.IWRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS31S0500000_19;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes16.dex */
public final class HunterLiveContainer extends FrameLayout implements InterfaceC942190aW6, MessageHub {
    public C1684220tov a;
    public final RemoteImageView b;
    public final Lazy c;
    public final Lazy d;
    public IMessageManager e;
    public Aweme f;
    public String g;
    public String h;
    public String i;
    public int j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> f7718m;
    public String n;
    public HashMap<String, Object> o;
    public long p;
    public final C07W0 q;

    @Override // X.InterfaceC942190aW6
    public final void LIZ(int i, int i2) {
    }

    @Override // X.InterfaceC942190aW6
    public final void onReplayFreePlayCountDown(long j) {
    }

    @Override // X.InterfaceC942190aW6
    public final void onReplayFreePlayEnd() {
    }

    @Override // X.InterfaceC942190aW6
    public final void onReplayFreePlayStart() {
    }

    @Override // X.InterfaceC942190aW6
    public final void onReplayHasFullRight() {
    }

    public final Aweme getMAweme() {
        return this.f;
    }

    public final int getMAwemeIndex() {
        return this.j;
    }

    public final Function2<String, Map<String, ? extends Object>, Unit> getMEventChangeListener() {
        return this.f7718m;
    }

    public final String getSessionId() {
        return this.g;
    }

    private final InteractFeedViewManager getMInteractFeedViewManager() {
        return (InteractFeedViewManager) this.c.getValue();
    }

    private final C0ZT3 getMultiLinkPreviewWidget() {
        return (C0ZT3) this.d.getValue();
    }

    @Override // X.InterfaceC942190aW6
    public final void LJJIJL() {
        LJI("resume", new HashMap());
    }

    @Override // X.InterfaceC942190aW6
    public final void onLiveEnd() {
        LJIIJJI();
        LJI("end", new HashMap());
    }

    @Override // X.InterfaceC942190aW6
    public final void onPlayCompleted() {
        LJIIJJI();
        LJI("end", new HashMap());
    }

    @Override // X.InterfaceC942190aW6
    public final void onStallStart() {
        LJI("stallstart", new HashMap());
    }

    @Override // X.InterfaceC942190aW6
    public final void onRenderFirstFrame() {
        this.p = System.currentTimeMillis();
        getMInteractFeedViewManager().LJIJJ(System.currentTimeMillis());
        LJI("firstframe", new HashMap());
    }

    @Override // X.InterfaceC942190aW6
    public final void onStopped() {
        LJIIJJI();
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
        }
        LJI("stop", new HashMap());
    }

    public final void LIZJ() {
        Aweme aweme = this.f;
        if (aweme != null) {
            C1684220tov c1684220tov = this.a;
            if (c1684220tov != null) {
                c1684220tov.LJIILL(new C945430abK(aweme));
            }
            LJI("ready", new HashMap());
            this.q.a = AwemeUtilsKt.LIZ(aweme);
        }
    }

    public final void LJIIJ() {
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), this.q);
            IMessageManager iMessageManager2 = this.e;
            if (iMessageManager2 != null) {
                iMessageManager2.removeMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), this.q);
            }
            IMessageManager iMessageManager3 = this.e;
            if (iMessageManager3 != null) {
                iMessageManager3.stopMessage(false);
            }
            IMessageManager iMessageManager4 = this.e;
            if (iMessageManager4 != null) {
                iMessageManager4.release();
            }
        }
        this.e = null;
    }

    public final void LJIIJJI() {
        if (this.b.getVisibility() != 0) {
            this.b.setVisibility(0);
            IInteractFeedView iInteractFeedView = getMInteractFeedViewManager().y;
            if (iInteractFeedView != null) {
                iInteractFeedView.LJIIIZ();
            }
            getMInteractFeedViewManager().LJIJ();
            getMultiLinkPreviewWidget().LIZIZ();
        }
    }

    public final void LJFF() {
        InterfaceC909370ZfA live;
        if (this.l) {
            return;
        }
        this.l = true;
        DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.HUNTER_LIVE);
        ALambdaS906S0100000_22 aLambdaS906S0100000_22 = new ALambdaS906S0100000_22(this, 259);
        DClientConfig dClientConfig = builderDSL.LIZ;
        C909210Zeu c909210Zeu = new C909210Zeu();
        aLambdaS906S0100000_22.invoke(c909210Zeu);
        dClientConfig.LJIIZILJ = c909210Zeu;
        C1684220tov c1684220tovLIZJ = C1684210tou.LIZJ(this, builderDSL.LIZJ());
        this.a = c1684220tovLIZJ;
        c1684220tovLIZJ.LJIILL(new C0Y56() { // from class: X.0Zet
            @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
            public final int modelType() {
                return 0;
            }

            @Override // X.C0Y56
            public final InterfaceC1684060tof getPlayModel() {
                final HunterLiveContainer hunterLiveContainer = this.a;
                return new InterfaceC1683600tnv() { // from class: X.0tnx
                    @Override // X.InterfaceC1684060tof
                    public final RenderType LIZIZ() {
                        return null;
                    }

                    @Override // X.InterfaceC1684060tof
                    public final Drawable LIZLLL() {
                        return null;
                    }

                    @Override // X.InterfaceC1684060tof
                    public final Drawable LJ() {
                        return null;
                    }

                    @Override // X.InterfaceC1684060tof
                    public final BlurOptions LJI() {
                        return null;
                    }

                    @Override // X.InterfaceC1684060tof
                    public final Pair<Float, Float> getContainerSize() {
                        return null;
                    }

                    @Override // X.InterfaceC1684060tof
                    public final C1683440tnf LIZ() {
                        return C1683610tnw.LJ(this);
                    }

                    @Override // X.InterfaceC1684060tof
                    public final Float LIZJ() {
                        return C1683610tnw.LIZ(this);
                    }

                    @Override // X.InterfaceC1684060tof
                    public final FakeHorizontalStruct LJFF() {
                        return C1683610tnw.LIZJ(this);
                    }

                    @Override // X.InterfaceC1684060tof
                    public final UrlModel LJII() {
                        return C1683610tnw.LIZIZ(this);
                    }

                    @Override // X.InterfaceC1683600tnv
                    public final Aweme getAweme() {
                        return hunterLiveContainer.getMAweme();
                    }

                    @Override // X.InterfaceC1684060tof
                    public final String id() {
                        return C1683610tnw.LIZLLL(this);
                    }
                };
            }
        });
        C1684220tov c1684220tov = this.a;
        if (c1684220tov != null && (live = c1684220tov.getLive()) != null) {
            live.LJJJJI(this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.b);
        addView(this.b, -1, -1);
    }

    @Override // X.InterfaceC942190aW6
    public final void onPlay() {
        if (this.b.getVisibility() != 8) {
            this.b.setVisibility(8);
        }
        getMInteractFeedViewManager().LJIILLIIL();
        getMInteractFeedViewManager().LJIILL();
        getMInteractFeedViewManager().LJIIZILJ();
        C0ZT3 multiLinkPreviewWidget = getMultiLinkPreviewWidget();
        if (multiLinkPreviewWidget.LIZ()) {
            multiLinkPreviewWidget.d.setVisibility(0);
            multiLinkPreviewWidget.g = true;
            InterfaceC904320ZSx interfaceC904320ZSx = multiLinkPreviewWidget.e;
            if (interfaceC904320ZSx != null) {
                ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJIJ();
            }
        }
        LJI("play", new HashMap());
    }

    public final void setMAweme(Aweme aweme) {
        this.f = aweme;
    }

    public final void setMAwemeIndex(int i) {
        this.j = i;
    }

    public final void setMEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.f7718m = function2;
    }

    @Override // X.InterfaceC942190aW6
    public final void LIZIZ(Pair<Integer, Integer> size) {
        Intrinsics.checkNotNullParameter(size, "size");
    }

    public final void setLogExtra(HashMap<String, Object> logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.o = logExtra;
    }

    public final void setSessionId(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.g = sessionId;
    }

    public final void setMuted(boolean z) {
        InterfaceC909370ZfA live;
        this.k = z;
        C1684220tov c1684220tov = this.a;
        if (c1684220tov != null && (live = c1684220tov.getLive()) != null) {
            live.LJJIJLIJ(z);
        }
    }

    @Override // X.InterfaceC942190aW6
    public final void onPlayFailed(String str) {
        LJIIJJI();
        Pair[] pairArr = new Pair[1];
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("msg", str);
        LJI("error", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    public final void setAwemeIndex(int i) {
        this.j = i;
        if (this.h.length() > 0) {
            LJFF();
            HunterDataManager hunterDataManager = HunterDataManager.INSTANCE;
            String str = this.h;
            int i2 = this.j;
            hunterDataManager.getClass();
            this.f = HunterDataManager.LIZJ(i2, str);
            LIZJ();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.com3.l.HunterLiveContainer", "com_bytedance_ies_ugc_aweme_hunter_component_live_HunterLiveContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCacheKey(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        this.h = cacheKey;
        if (this.j >= 0) {
            LJFF();
            HunterDataManager hunterDataManager = HunterDataManager.INSTANCE;
            String str = this.h;
            int i = this.j;
            hunterDataManager.getClass();
            this.f = HunterDataManager.LIZJ(i, str);
            LIZJ();
        }
    }

    public final void setObjectFit(String objectFit) {
        InterfaceC909370ZfA live;
        RenderType renderType;
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        if (!Intrinsics.areEqual(this.i, objectFit)) {
            this.i = objectFit;
            C1684220tov c1684220tov = this.a;
            if (c1684220tov != null && (live = c1684220tov.getLive()) != null) {
                if (Intrinsics.areEqual(this.i, "fill")) {
                    renderType = RenderType.FIT_CROP;
                } else {
                    renderType = RenderType.FIT_INSIDE;
                }
                live.LJJJI(renderType);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HunterLiveContainer(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.b = remoteImageView;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS547S0200000_22(context, this, 111));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 459));
        this.g = "";
        this.h = "";
        this.i = "contain";
        this.j = -1;
        this.o = new HashMap<>();
        this.q = new C07W0(context, this);
        addView(remoteImageView, -1, -1);
    }

    public final void LIZLLL(Callback callback) {
        String requestId;
        LiveStateManagerV2 liveStateManagerV2LLLIILIL = LiveOuterService.LLLLLLIL().LLLIILIL();
        Intrinsics.checkNotNullExpressionValue(liveStateManagerV2LLLIILIL, "getLiveStateManagerV2(...)");
        Aweme aweme = this.f;
        if (aweme != null) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            LiveStateApi liveStateApiLJI = liveStateManagerV2LLLIILIL.LJI();
            String authorUid = aweme.getAuthorUid();
            String strValueOf = String.valueOf(liveStateManagerV2LLLIILIL.LJ(aweme, "hunter_live"));
            Aweme aweme2 = this.f;
            if (aweme2 == null || (requestId = aweme2.getRequestId()) == null) {
                requestId = "";
            }
            liveStateApiLJI.checkUserLiveStatus(authorUid, strValueOf, "0", "0", requestId, "", (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.ies.ugc.aweme.hunter.component.live.HunterLiveContainer$checkRoomEndStatus$1$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }).second, "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS31S0500000_19(liveStateManagerV2LLLIILIL, aweme, this, javaOnlyMap, callback, 0), 29));
        }
    }

    public final void LJIIIIZZ(Callback callback) {
        InterfaceC909370ZfA live;
        ILivePlayerClient livePlayClient;
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("ui_method", "pause");
        C1684220tov c1684220tov = this.a;
        if (c1684220tov != null && (live = c1684220tov.getLive()) != null && (livePlayClient = live.getLivePlayClient()) != null) {
            livePlayClient.pause();
            javaOnlyMap.putString("message", "success");
            callback.invoke(0, javaOnlyMap);
        }
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
        }
        IInteractFeedView iInteractFeedView = getMInteractFeedViewManager().y;
        if (iInteractFeedView != null) {
            iInteractFeedView.LJIIIZ();
        }
        getMInteractFeedViewManager().LJIJ();
        getMultiLinkPreviewWidget().LIZIZ();
    }

    public final void LJIILIIL(Callback callback) throws JSONException {
        InterfaceC909370ZfA live;
        Intrinsics.checkNotNullParameter(callback, "callback");
        HunterDataManager hunterDataManager = HunterDataManager.INSTANCE;
        String str = this.h;
        hunterDataManager.getClass();
        HunterDataManager.LIZ(str);
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("ui_method", "stopAndRelease");
        C1684220tov c1684220tov = this.a;
        if (c1684220tov != null && (live = c1684220tov.getLive()) != null) {
            live.stopLive();
        }
        C1684220tov c1684220tov2 = this.a;
        if (c1684220tov2 != null) {
            c1684220tov2.release();
            javaOnlyMap.putString("message", "success");
            callback.invoke(0, javaOnlyMap);
        }
        InteractFeedViewManager mInteractFeedViewManager = getMInteractFeedViewManager();
        Disposable disposable = mInteractFeedViewManager.f11005J;
        if (disposable != null) {
            disposable.dispose();
        }
        IInteractFeedView iInteractFeedView = mInteractFeedViewManager.y;
        if (iInteractFeedView != null) {
            iInteractFeedView.reset();
        }
        LJIIJ();
        getMultiLinkPreviewWidget().O3();
        LJI("released", new HashMap());
    }

    @Override // X.InterfaceC942190aW6
    public final void onSeiUpdate(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        LJI("sei", MapsKt__MapsKt.hashMapOf(TuplesKt.to("sei", sei)));
        getMInteractFeedViewManager().parseSeiData(sei);
        C0ZT3 multiLinkPreviewWidget = getMultiLinkPreviewWidget();
        multiLinkPreviewWidget.getClass();
        if (multiLinkPreviewWidget.LIZ()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "app_data", false, 2, (Object) null)) {
                multiLinkPreviewWidget.n = sei;
            }
            InterfaceC904320ZSx interfaceC904320ZSx = multiLinkPreviewWidget.e;
            if (interfaceC904320ZSx != null) {
                ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJIIZILJ(sei);
            }
            LivePreviewMultiLinkLoader livePreviewMultiLinkLoader = multiLinkPreviewWidget.c;
            if (livePreviewMultiLinkLoader != null) {
                livePreviewMultiLinkLoader.LIZJ(sei);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setPoster(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "poster"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r3 = r4.i
            int r0 = r5.length()
            if (r0 != 0) goto L1d
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r4.b
            int r0 = r0.getVisibility()
            r1 = 8
            if (r0 == r1) goto L1c
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r4.b
            r0.setVisibility(r1)
        L1c:
            return
        L1d:
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r2 = r4.b
            int r1 = r3.hashCode()
            r0 = 3143043(0x2ff583, float:4.404341E-39)
            if (r1 == r0) goto L58
            r0 = 94852023(0x5a753b7, float:1.5735357E-35)
            if (r1 == r0) goto L4d
            r0 = 951526612(0x38b724d4, float:8.73298E-5)
            if (r1 != r0) goto L63
            java.lang.String r0 = "contain"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L63
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.FIT_CENTER
        L3c:
            r2.setScaleType(r0)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r4.b
            r0.setImageURI(r5)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r4.b
            com.ss.android.ugc.aweme.base.FrescoHelper.bindImage(r0, r5)
            r4.LJIIJJI()
            return
        L4d:
            java.lang.String r0 = "cover"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L63
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.CENTER_CROP
            goto L3c
        L58:
            java.lang.String r0 = "fill"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L63
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.FIT_CENTER
            goto L3c
        L63:
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.FIT_XY
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hunter.component.live.HunterLiveContainer.setPoster(java.lang.String):void");
    }

    public final void LJIIL(Callback callback) {
        String string;
        InterfaceC909370ZfA live;
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("ui_method", "stop");
        C1684220tov c1684220tov = this.a;
        if (c1684220tov != null && (live = c1684220tov.getLive()) != null) {
            live.stopLive();
            LJIIJJI();
            javaOnlyMap.putString("message", "success");
            if (callback != null) {
                callback.invoke(0, javaOnlyMap);
            }
        }
        if (this.p > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.p;
            Aweme aweme = this.f;
            if (aweme != null) {
                LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
                liveLogParamLJFF.LIZIZ(Long.valueOf(jCurrentTimeMillis), "duration");
                liveLogParamLJFF.LIZJ("action_type", "click");
                liveLogParamLJFF.LIZJ("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
                liveLogParamLJFF.LIZJ("request_id", aweme.getRequestId());
                for (String str : this.o.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                    String str2 = str;
                    Object obj = this.o.get(str2);
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "";
                    }
                    liveLogParamLJFF.LIZJ(str2, string);
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) liveLogParamLJFF.toHashMap());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_duration_v2", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hunter.component.live.HunterLiveContainer", "com.bytedance.ies.ugc.aweme.hunter.component.live.HunterLiveContainer", "mobWindowDurationV2", "()V", "0");
            }
        }
        this.p = 0L;
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void addMessageListener(int i, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(i, listener);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void removeMessageListener(int i, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(i, listener);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final <T extends IMessage> T LJ(String messageMethod, String str) {
        T t2;
        IWRDSMessageManager iWRDSMessageManager;
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        IMessageManager iMessageManager = this.e;
        if ((iMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iMessageManager) != null) {
            t2 = (T) iWRDSMessageManager.getNewestWRDSMessage(messageMethod, str);
        } else {
            t2 = null;
        }
        if (t2 instanceof IMessage) {
            return t2;
        }
        return null;
    }

    public final void LJI(String str, Map<String, ? extends Object> map) {
        if (!TextUtils.equals(this.n, str)) {
            this.n = str;
            Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = this.f7718m;
            if (function2 != null) {
                function2.invoke(str, map);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void addMessageListener(String method, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(method, listener);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void removeMessageListener(String method, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(method, listener);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void removeWRDSListener(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener) {
        IWRDSManager iWRDSManager;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        OnRoomDataSyncListener dataSyncListener = listener.getDataSyncListener();
        if (dataSyncListener != null) {
            IMessageManager iMessageManager = this.e;
            if ((iMessageManager instanceof IWRDSManager) && (iWRDSManager = (IWRDSManager) iMessageManager) != null) {
                iWRDSManager.removeDataSyncListener(dataSyncListener);
            }
        }
    }

    public final void LJIIIZ(ReadableMap params, Callback callback) {
        Room roomLIZ;
        boolean z;
        InterfaceC669630Q8g interfaceC669630Q8gLJJIIJZLJL;
        LivePlayerView playerView;
        InterfaceC909370ZfA live;
        InterfaceC909370ZfA live2;
        InterfaceC909370ZfA live3;
        InterfaceC909370ZfA live4;
        IMessageManager searchPreviewMessageManager;
        long roomId;
        Room roomLIZ2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC311710C3q ktvComponentFeedViewManage = null;
        if (params.getBoolean("need_check_room_end_status", false)) {
            LIZLLL(null);
        }
        Aweme aweme = this.f;
        if (aweme != null) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.putString("ui_method", "play");
            C1684220tov c1684220tov = this.a;
            if (c1684220tov != null && (live4 = c1684220tov.getLive()) != null) {
                C941480aUx c941480aUxLIZ = C941470aUw.LIZ(aweme);
                c941480aUxLIZ.LIZIZ = this.k;
                live4.LJJIJIIJIL(c941480aUxLIZ);
                LJIIJ();
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null) {
                    Aweme aweme2 = this.f;
                    if (aweme2 != null && (roomLIZ2 = AwemeUtilsKt.LIZ(aweme2)) != null) {
                        roomId = roomLIZ2.getRoomId();
                    } else {
                        roomId = 0;
                    }
                    searchPreviewMessageManager = liveService.getSearchPreviewMessageManager(roomId, getContext(), new HashMap());
                } else {
                    searchPreviewMessageManager = null;
                }
                this.e = searchPreviewMessageManager;
                if (searchPreviewMessageManager != null) {
                    searchPreviewMessageManager.startMessage();
                }
                IMessageManager iMessageManager = this.e;
                if (iMessageManager != null) {
                    iMessageManager.addMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), this.q);
                }
                IMessageManager iMessageManager2 = this.e;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), this.q);
                }
                getMInteractFeedViewManager().LJJIFFI(this);
                C0ZT3 multiLinkPreviewWidget = getMultiLinkPreviewWidget();
                if (multiLinkPreviewWidget.LIZ()) {
                    String str = multiLinkPreviewWidget.b;
                    int iHashCode = multiLinkPreviewWidget.hashCode();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("call updateMsgHub: ");
                    sb.append(this);
                    multiLinkPreviewWidget.a8(iHashCode, str, StringBuilderCache.release(sb), false);
                    multiLinkPreviewWidget.h = this;
                    MessageHub.DefaultImpls.addWRDSListener$default(this, PreviewSyncDataType.KTV_DRESS_SYNC_DATA, multiLinkPreviewWidget.p, false, 4, null);
                    MessageHub messageHub = multiLinkPreviewWidget.h;
                    if (messageHub != null) {
                        MessageHub.DefaultImpls.addWRDSListener$default(messageHub, PreviewSyncDataType.KTV_STREAM_SING_SYNC_DATA, multiLinkPreviewWidget.p, false, 4, null);
                    }
                }
                javaOnlyMap.putString("message", "success");
                callback.invoke(0, javaOnlyMap);
            }
        }
        Aweme aweme3 = this.f;
        if (aweme3 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme3)) != null) {
            if (roomLIZ.getStreamUrl() != null && roomLIZ.getId() > 0) {
                z = true;
            } else {
                z = false;
            }
            String string = FormatExtensionKtKt.getString(this.o, "enter_from_merge");
            if (string == null) {
                string = FormatExtensionKtKt.getString(this.o, "enter_from");
            }
            String string2 = FormatExtensionKtKt.getString(this.o, "enter_method");
            InteractFeedViewManager mInteractFeedViewManager = getMInteractFeedViewManager();
            C1684220tov c1684220tov2 = this.a;
            if (c1684220tov2 != null && (live3 = c1684220tov2.getLive()) != null) {
                interfaceC669630Q8gLJJIIJZLJL = live3.LJJIIJZLJL();
            } else {
                interfaceC669630Q8gLJJIIJZLJL = null;
            }
            mInteractFeedViewManager.LJJI(interfaceC669630Q8gLJJIIJZLJL);
            InteractFeedViewManager mInteractFeedViewManager2 = getMInteractFeedViewManager();
            C1684220tov c1684220tov3 = this.a;
            if (c1684220tov3 != null && (live2 = c1684220tov3.getLive()) != null) {
                playerView = live2.getPlayerView();
            } else {
                playerView = null;
            }
            mInteractFeedViewManager2.setMLivePlayerView(playerView);
            getMInteractFeedViewManager().LJFF(roomLIZ, z, string, string2);
            C0ZT3 multiLinkPreviewWidget2 = getMultiLinkPreviewWidget();
            C1684220tov c1684220tov4 = this.a;
            if (c1684220tov4 != null) {
                live = c1684220tov4.getLive();
            } else {
                live = null;
            }
            multiLinkPreviewWidget2.getClass();
            if (multiLinkPreviewWidget2.LIZ()) {
                String str2 = multiLinkPreviewWidget2.b;
                int iHashCode2 = multiLinkPreviewWidget2.hashCode();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("call bind: roomId = ");
                sb2.append(roomLIZ.getId());
                sb2.append(", linkMap = ");
                sb2.append(roomLIZ.linkMap);
                sb2.append(", linkerDetail = ");
                sb2.append(roomLIZ.linkerDetail);
                multiLinkPreviewWidget2.a8(iHashCode2, str2, StringBuilderCache.release(sb2), true);
                multiLinkPreviewWidget2.O3();
                multiLinkPreviewWidget2.j = live;
                multiLinkPreviewWidget2.i = roomLIZ;
                multiLinkPreviewWidget2.k = string;
                multiLinkPreviewWidget2.l = string2;
                multiLinkPreviewWidget2.f2666m = z;
                LivePreviewMultiLinkLoader livePreviewMultiLinkLoader = new LivePreviewMultiLinkLoader(multiLinkPreviewWidget2, multiLinkPreviewWidget2);
                multiLinkPreviewWidget2.c = livePreviewMultiLinkLoader;
                livePreviewMultiLinkLoader.LIZ(roomLIZ, z);
                ILiveService liveService2 = TTLiveService.getLiveService();
                if (liveService2 != null) {
                    ktvComponentFeedViewManage = liveService2.getKtvComponentFeedViewManage();
                }
                multiLinkPreviewWidget2.f = ktvComponentFeedViewManage;
                if (ktvComponentFeedViewManage != null) {
                    InterfaceC904320ZSx interfaceC904320ZSx = multiLinkPreviewWidget2.e;
                    C670050Q9w c670050Q9w = (C670050Q9w) ktvComponentFeedViewManage;
                    c670050Q9w.LJ = multiLinkPreviewWidget2;
                    c670050Q9w.LJFF = interfaceC904320ZSx;
                }
            }
        }
        getMInteractFeedViewManager().LJIILLIIL();
        getMInteractFeedViewManager().LJIILL();
        getMInteractFeedViewManager().LJIIZILJ();
        C0ZT3 multiLinkPreviewWidget3 = getMultiLinkPreviewWidget();
        if (multiLinkPreviewWidget3.LIZ()) {
            multiLinkPreviewWidget3.d.setVisibility(0);
            multiLinkPreviewWidget3.g = true;
            InterfaceC904320ZSx interfaceC904320ZSx2 = multiLinkPreviewWidget3.e;
            if (interfaceC904320ZSx2 != null) {
                ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx2).LJIJ();
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void addWRDSListener(IPreviewSyncDataType type, final OnWRDSDataUpdateListener listener, boolean z) {
        IWRDSManager iWRDSManager;
        RoomDataSync dataSync;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMessageManager iMessageManager = this.e;
        if (iMessageManager instanceof IWRDSManager) {
            iWRDSManager = (IWRDSManager) iMessageManager;
        } else {
            iWRDSManager = null;
        }
        if (z && iWRDSManager != null && (dataSync = iWRDSManager.getDataSync(type.getSyncKey())) != null) {
            listener.LIZLLL(dataSync.getDecodeValue(), type.getSyncKey());
        }
        listener.setDataSyncListener(new OnRoomDataSyncListener() { // from class: X.0Zes
            @Override // com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener
            public final void onClear() {
            }

            @Override // com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener
            public final void onRoomDataSync(RoomDataSync roomDataSync) {
                Intrinsics.checkNotNullParameter(roomDataSync, "roomDataSync");
                listener.LIZLLL(roomDataSync.getDecodeValue(), roomDataSync.getKey());
            }
        });
        if (iWRDSManager != null) {
            String syncKey = type.getSyncKey();
            OnRoomDataSyncListener dataSyncListener = listener.getDataSyncListener();
            Intrinsics.checkNotNull(dataSyncListener);
            iWRDSManager.addDataSyncListener(syncKey, dataSyncListener);
        }
    }
}
