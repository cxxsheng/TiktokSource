package com.bytedance.android.shopping.anchorv4.voavhs.head.view;

import X.C0CT0;
import X.C0CTK;
import X.C0DU9;
import X.C0XNL;
import X.C321090CbY;
import X.C321570CcK;
import X.C321940Ccv;
import X.C322150CdG;
import X.C322530Cds;
import X.C322600Cdz;
import X.C325090Ci0;
import X.C328270Cn8;
import X.C329630CpK;
import X.C337620D5h;
import X.C357840Dtj;
import X.InterfaceC321340Cbx;
import X.InterfaceC321930Ccu;
import X.InterfaceC325100Ci1;
import X.InterfaceC328280Cn9;
import X.InterfaceC329470Cp4;
import X.InterfaceC332890Cua;
import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import Y.AOSubscribeS30S1000000_7;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.rxjava.ECObservable;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.ECVideoFloatManagerListener;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.GaussianBlurConfig;
import com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4CommentVideoEntryLayout;
import com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.video.VideoCoverLayout;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class AnchorV4VideoView extends FrameLayout implements C0CTK, C0CT0, InterfaceC325100Ci1 {
    public Object A;
    public boolean B;
    public boolean C;
    public boolean D;
    public VideoCoverLayout E;
    public InterfaceC321340Cbx F;
    public final /* synthetic */ C328270Cn8 a;
    public ImageView b;
    public View c;
    public ProgressBar d;
    public final PlayerBlock e;
    public C329630CpK f;
    public Function0<Unit> g;
    public String h;
    public C321570CcK i;
    public final List<Function1<Float, Unit>> j;
    public InterfaceC321930Ccu k;
    public GaussianBlurConfig l;

    /* renamed from: m, reason: collision with root package name */
    public final View f7065m;
    public final ECDraweeView n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public String f7066t;
    public boolean u;
    public final AnchorV4CommentVideoEntryLayout v;
    public boolean w;
    public Bitmap x;
    public Bitmap y;
    public final C322600Cdz z;

    @Override // X.C0CT0
    public void LIZ(boolean z) {
    }

    @Override // X.C0CT0
    public void LJFF(float f) {
    }

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    @Override // X.C0CTM
    public final void onPause() {
    }

    @Override // X.C0CTK
    public final void onPlayStatusChange(boolean z) {
    }

    @Override // X.C0CTM
    public final void onResume() {
    }

    public final PlayerBlock getPlayerBlock() {
        return this.e;
    }

    static {
        new Object() { // from class: X.0CRF
        };
    }

    @Override // X.C0CT0
    public void LJII() {
        PlayerBlock playerBlock = this.e;
        if (playerBlock != null) {
            playerBlock.LJJIFFI();
        }
    }

    @Override // X.C0CT0
    public final void LIZJ() {
        PlayerBlock playerBlock = this.e;
        if (playerBlock != null) {
            playerBlock.LJJI(false, false, false);
        }
        this.a.LIZ();
    }

    public final Float getVideoProgress() {
        PlayerBlock playerBlock = this.e;
        if (playerBlock != null) {
            return Float.valueOf(playerBlock.getPlayProgress());
        }
        return null;
    }

    public final String getVideoType() {
        C321570CcK c321570CcK = this.i;
        if (c321570CcK != null && c321570CcK.LJIIIIZZ) {
            return "test_tab";
        }
        return "main_video";
    }

    private final InterfaceC328280Cn9 getHeadAbility() {
        C321940Ccv c321940CcvLJIIL;
        InterfaceC321340Cbx interfaceC321340Cbx = this.F;
        if (interfaceC321340Cbx != null) {
            c321940CcvLJIIL = interfaceC321340Cbx.LJIIL();
        } else {
            c321940CcvLJIIL = null;
        }
        if (!(c321940CcvLJIIL instanceof InterfaceC328280Cn9)) {
            return null;
        }
        return c321940CcvLJIIL;
    }

    @Override // X.C0CT0
    public void LIZIZ() {
        PlayerBlock playerBlock;
        C321570CcK c321570CcK = this.i;
        if (c321570CcK != null && c321570CcK.LJIIIIZZ) {
            PlayerBlock playerBlock2 = this.e;
            if (playerBlock2 != null) {
                playerBlock2.LJJII(false);
                return;
            }
            return;
        }
        InterfaceC328280Cn9 headAbility = getHeadAbility();
        if ((headAbility != null && headAbility.LIZJ()) || (playerBlock = this.e) == null) {
            return;
        }
        playerBlock.LJJII(true);
    }

    public final void LJ() {
        ECUrlModel eCUrlModel;
        String firstUrl;
        if (ECSettingKeys.getEC_PDP_TRY_FIX_BLUR_CRASH()) {
            C321570CcK c321570CcK = this.i;
            if (c321570CcK != null && (eCUrlModel = c321570CcK.LIZJ) != null && (firstUrl = eCUrlModel.getFirstUrl()) != null && !this.D) {
                this.D = true;
                Disposable disposableSubscribe = Observable.create(new AOSubscribeS30S1000000_7(firstUrl, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 238), 47));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C325090Ci0.LIZ(disposableSubscribe, this);
                return;
            }
            return;
        }
        ECDraweeView eCDraweeView = this.n;
        if (eCDraweeView != null) {
            TimonTransmit.android_view_View_postDelayed(eCDraweeView, new Runnable() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView$blurCoverImage$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Bitmap drawingCache;
                    C321090CbY.LIZ.getClass();
                    if (BusinessSample.getIESEC_HEAD_COMPONENT_OPT()) {
                        final AnchorV4VideoView anchorV4VideoView = this.a;
                        Observable observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: X.0Cjy
                            @Override // io.reactivex.ObservableOnSubscribe
                            public final void subscribe(ObservableEmitter<Bitmap> emitter) {
                                Bitmap drawingCache2;
                                Intrinsics.checkNotNullParameter(emitter, "emitter");
                                ECDraweeView eCDraweeView2 = anchorV4VideoView.n;
                                if (eCDraweeView2 != null) {
                                    eCDraweeView2.setDrawingCacheEnabled(true);
                                }
                                ECDraweeView eCDraweeView3 = anchorV4VideoView.n;
                                if (eCDraweeView3 != null) {
                                    eCDraweeView3.buildDrawingCache(true);
                                }
                                ECDraweeView eCDraweeView4 = anchorV4VideoView.n;
                                if (eCDraweeView4 != null && (drawingCache2 = eCDraweeView4.getDrawingCache()) != null) {
                                    emitter.onNext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawingCache2));
                                }
                                ECDraweeView eCDraweeView5 = anchorV4VideoView.n;
                                if (eCDraweeView5 != null) {
                                    eCDraweeView5.setDrawingCacheEnabled(false);
                                }
                            }
                        }).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread());
                        final AnchorV4VideoView anchorV4VideoView2 = this.a;
                        Disposable disposableSubscribe2 = observableObserveOn.subscribe(new AConsumerS95S0100000_7((Function1) new Function1<Bitmap, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView$blurCoverImage$1.2
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                                Bitmap bitmap2 = bitmap;
                                AnchorV4VideoView anchorV4VideoView3 = anchorV4VideoView2;
                                Intrinsics.checkNotNull(bitmap2);
                                GaussianBlurConfig gaussianBlurConfig = anchorV4VideoView2.l;
                                if (gaussianBlurConfig != null) {
                                    gaussianBlurConfig.getMaskColor();
                                }
                                anchorV4VideoView3.LJIIIZ(bitmap2);
                                return Unit.INSTANCE;
                            }
                        }, 47), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView$blurCoverImage$1.3
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                Throwable th2 = th;
                                Intrinsics.checkNotNull(th2);
                                ECExceptionMonitor.ensureNotReachHere(th2);
                                return Unit.INSTANCE;
                            }
                        }, 47));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
                        C325090Ci0.LIZ(disposableSubscribe2, this.a);
                        return;
                    }
                    ECDraweeView eCDraweeView2 = this.a.n;
                    if (eCDraweeView2 != null) {
                        eCDraweeView2.setDrawingCacheEnabled(true);
                    }
                    ECDraweeView eCDraweeView3 = this.a.n;
                    if (eCDraweeView3 != null) {
                        eCDraweeView3.buildDrawingCache(true);
                    }
                    ECDraweeView eCDraweeView4 = this.a.n;
                    if (eCDraweeView4 != null && (drawingCache = eCDraweeView4.getDrawingCache()) != null) {
                        AnchorV4VideoView anchorV4VideoView3 = this.a;
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawingCache);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        GaussianBlurConfig gaussianBlurConfig = anchorV4VideoView3.l;
                        if (gaussianBlurConfig != null) {
                            gaussianBlurConfig.getMaskColor();
                        }
                        anchorV4VideoView3.LJIIIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    }
                    ECDraweeView eCDraweeView5 = this.a.n;
                    if (eCDraweeView5 == null) {
                        return;
                    }
                    eCDraweeView5.setDrawingCacheEnabled(false);
                }
            }, 100L);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    @Override // X.C0CTM
    public final void onDestroy() {
        Integer numLJI;
        IAdapterService iAdapterService;
        IVideoFloatWindowAdapter liveWindowService;
        C329630CpK c329630CpK = this.f;
        if (c329630CpK != null) {
            numLJI = c329630CpK.LJI();
        } else {
            numLJI = null;
        }
        LJIIJ(numLJI, "quit", false);
        this.u = true;
        PlayerBlock playerBlock = this.e;
        if (playerBlock != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            InterfaceC329470Cp4 interfaceC329470Cp4 = playerBlock.a;
            if (interfaceC329470Cp4 != null) {
                interfaceC329470Cp4.LJ(jElapsedRealtime - playerBlock.y, playerBlock.getFromEntrance());
            }
            playerBlock.y = jElapsedRealtime;
            ?? r0 = playerBlock.f7025m;
            if (r0 != 0) {
                r0.release();
            }
        }
        this.a.LIZ();
        if (this.B) {
            Object obj = this.A;
            if (obj != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
                liveWindowService.removeVideoFloatManagerListener(obj);
            }
            this.B = false;
        }
    }

    @Override // X.C0CTK
    public final void LJIIJJI(boolean z) {
        int i;
        View view = this.c;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        InterfaceC321930Ccu interfaceC321930Ccu = this.k;
        if (interfaceC321930Ccu != null) {
            interfaceC321930Ccu.LJIJ(z);
        }
    }

    @Override // X.C0CTK
    public final void LJIL(boolean z) {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setSelected(!z);
        }
        VideoCoverLayout videoCoverLayout = this.E;
        if (videoCoverLayout != null) {
            videoCoverLayout.setAudioState(z);
        }
    }

    @Override // X.C0CTK
    public final void onPlayProgressChange(float f) {
        float fFloor = (float) Math.floor(f);
        ProgressBar progressBar = this.d;
        if (progressBar != null) {
            progressBar.setProgress((int) fFloor);
        }
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            Function1 function1 = (Function1) it.next();
            if (function1 != null) {
                function1.invoke(Float.valueOf(f));
            }
        }
        VideoCoverLayout videoCoverLayout = this.E;
        if (videoCoverLayout != null) {
            videoCoverLayout.setProgress(f / 100);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.v.AnchorV4VideoView", "com_bytedance_android_shopping_anchorv4_voavhs_head_view_AnchorV4VideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIIZ(Bitmap bitmap) {
        float f;
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap2;
        View view = this.f7065m;
        if (view == null) {
            return;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tkc);
        imageView.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tke);
        if (!this.p) {
            view.setVisibility(0);
            this.p = true;
        }
        if (this.q && this.r) {
            f = 2.5f;
        } else {
            f = 2.0f;
        }
        Intrinsics.checkNotNull(imageView);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = (int) (bitmap.getWidth() * f);
        layoutParams.height = (int) (f * bitmap.getHeight());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        Drawable drawable = imageView.getDrawable();
        if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap2 = bitmapDrawable.getBitmap()) != null) {
            bitmap2.recycle();
        }
        imageView.setImageBitmap(bitmap);
    }

    @Override // X.C0CT0
    public final void LJIIL(boolean z) {
        String strLJII;
        PlayerBlock playerBlock = this.e;
        if (playerBlock != null) {
            playerBlock.LJJI(true, z, false);
        }
        PlayerBlock playerBlock2 = this.e;
        if (playerBlock2 != null && !playerBlock2.getCompleteMode()) {
            LJIILIIL(false);
        }
        LJIILIIL(true);
        InterfaceC321930Ccu interfaceC321930Ccu = this.k;
        String strLJII2 = null;
        if (interfaceC321930Ccu != null) {
            String str = this.h;
            C329630CpK c329630CpK = this.f;
            if (c329630CpK != null) {
                strLJII = c329630CpK.LJII();
            } else {
                strLJII = null;
            }
            interfaceC321930Ccu.LJJI(str, strLJII);
        }
        this.f7066t = "click_tab";
        InterfaceC321930Ccu interfaceC321930Ccu2 = this.k;
        if (interfaceC321930Ccu2 != null) {
            String videoType = getVideoType();
            C329630CpK c329630CpK2 = this.f;
            if (c329630CpK2 != null) {
                strLJII2 = c329630CpK2.LJII();
            }
            interfaceC321930Ccu2.LJIJI(videoType, strLJII2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Cdz] */
    public AnchorV4VideoView(Context context) {
        ECDraweeView eCDraweeView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C328270Cn8();
        this.j = new ArrayList();
        this.s = -1L;
        this.f7066t = "auto";
        this.z = new ECVideoFloatManagerListener() { // from class: X.0Cdz
            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onClick() {
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onClose(boolean z) {
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onReturnClick() {
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onShow() {
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onMuteButtonClick(boolean z) {
                PlayerBlock playerBlock;
                PlayerBlock playerBlock2;
                if (!z && (playerBlock = this.LIZ.e) != null && playerBlock.isPlaying() && (playerBlock2 = this.LIZ.e) != null && !playerBlock2.v && !playerBlock2.LJIILLIIL()) {
                    playerBlock2.LJIIJ(null, false);
                }
            }
        };
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0cd4, this, true);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mk__res_0x7f0a54ef);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mla);
        this.d = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s9g);
        PlayerBlock playerBlock = (PlayerBlock) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tkb);
        this.e = playerBlock;
        if (playerBlock != null) {
            playerBlock.LJIILIIL(null, true);
            playerBlock.setPlayBlockClickListener(new Function1<Boolean, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    bool.booleanValue();
                    AnchorV4VideoView.this.f7066t = "click_button";
                    return Unit.INSTANCE;
                }
            });
            playerBlock.LIZLLL(new Function1<Boolean, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    AnchorV4VideoView.this.o = bool.booleanValue();
                    return Unit.INSTANCE;
                }
            });
            playerBlock.LJFF(this);
            playerBlock.p = new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView.3
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Function0<Unit> function0 = AnchorV4VideoView.this.g;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    return Unit.INSTANCE;
                }
            };
            TimonTransmit.android_view_View_post(playerBlock, new Runnable() { // from class: X.0CdR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AnchorV4VideoView anchorV4VideoView = this.a;
                    anchorV4VideoView.getHeight();
                    anchorV4VideoView.getClass();
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tkd);
        this.f7065m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C0DU9.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            if (playerBlock != null) {
                playerBlock.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
                eCDraweeView = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(playerBlock, R.id.b1q);
            }
            eCDraweeView = null;
        } else if (playerBlock != null) {
            eCDraweeView = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(playerBlock, R.id.b1q);
        } else {
            eCDraweeView = null;
        }
        this.n = eCDraweeView;
        AnchorV4CommentVideoEntryLayout anchorV4CommentVideoEntryLayout = (AnchorV4CommentVideoEntryLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eeu);
        this.v = anchorV4CommentVideoEntryLayout;
        InterfaceC328280Cn9 headAbility = getHeadAbility();
        if (C337620D5h.LJIIIIZZ(headAbility != null ? Boolean.valueOf(headAbility.LJIIIZ()) : null) && anchorV4CommentVideoEntryLayout != null) {
            ViewGroup.LayoutParams layoutParams = anchorV4CommentVideoEntryLayout.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = C357840Dtj.LIZIZ(48);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(anchorV4CommentVideoEntryLayout, marginLayoutParams);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView$processVideoBlur$1] */
    public final void LJIILIIL(final boolean z) {
        int iIntValue;
        final int iLIZIZ;
        Observable<Long> observableFilter;
        final GaussianBlurConfig gaussianBlurConfig = this.l;
        if (gaussianBlurConfig == null) {
            return;
        }
        Integer fps = gaussianBlurConfig.getFps();
        if (fps != null) {
            iIntValue = fps.intValue();
        } else {
            iIntValue = 24;
        }
        Integer radius = gaussianBlurConfig.getRadius();
        if (radius != null) {
            iLIZIZ = radius.intValue();
        } else {
            iLIZIZ = C357840Dtj.LIZIZ(20);
        }
        if (z) {
            this.w = false;
            Observable<Long> observableInterval = ECObservable.interval(1000 / iIntValue, TimeUnit.MILLISECONDS);
            final Function1<Long, Boolean> function1 = new Function1<Long, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView$getEventSequence$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                    Long it = l;
                    Intrinsics.checkNotNullParameter(it, "it");
                    PlayerBlock playerBlock = this.this$0.e;
                    boolean z2 = true;
                    if (playerBlock == null || !playerBlock.isPlaying() || this.this$0.o) {
                        z2 = false;
                    }
                    return Boolean.valueOf(z2);
                }
            };
            observableFilter = observableInterval.filter(new Predicate(function1) { // from class: X.0Ce0
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            Intrinsics.checkNotNull(observableFilter);
        } else {
            Observable<Long> observableSubscribeOn = Observable.rangeLong(0L, 5L).subscribeOn(Schedulers.computation());
            final Function1<Long, Boolean> function12 = new Function1<Long, Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView$getEventSequence$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                    Long it = l;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(!this.this$0.o);
                }
            };
            observableFilter = observableSubscribeOn.filter(new Predicate(function12) { // from class: X.0Ce0
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            Intrinsics.checkNotNull(observableFilter);
        }
        Disposable disposableSubscribe = observableFilter.observeOn(Schedulers.computation()).flatMap(new AFunctionS441S0100000_7((AnchorV4VideoView$processVideoBlur$1) new Function1<Long, ObservableSource<? extends Bitmap>>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView$processVideoBlur$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<? extends Bitmap> invoke(Long l) {
                Long it = l;
                Intrinsics.checkNotNullParameter(it, "it");
                final AnchorV4VideoView anchorV4VideoView = this.this$0;
                anchorV4VideoView.getClass();
                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView$getVideoFrame$1
                    public final /* synthetic */ boolean LIZIZ = true;

                    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<Bitmap> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        AnchorV4VideoView anchorV4VideoView2 = anchorV4VideoView;
                        Bitmap bitmap = anchorV4VideoView2.y;
                        if (this.LIZIZ && bitmap != null) {
                            emitter.onNext(bitmap.copy(bitmap.getConfig(), true));
                            return;
                        }
                        PlayerBlock playerBlock = anchorV4VideoView2.e;
                        if (playerBlock == null) {
                            return;
                        }
                        ALambdaS480S0200000_7 aLambdaS480S0200000_7 = new ALambdaS480S0200000_7(anchorV4VideoView2, (AnchorV4VideoView) emitter, (ObservableEmitter<Bitmap>) 77);
                        ?? r0 = playerBlock.f7025m;
                        if (r0 == 0) {
                            return;
                        }
                        r0.getFrame(aLambdaS480S0200000_7);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                return observableCreate;
            }
        }, 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<Bitmap, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView$processVideoBlur$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                Bitmap bitmap2 = bitmap;
                if (z) {
                    AnchorV4VideoView anchorV4VideoView = this;
                    if (!anchorV4VideoView.w) {
                        Intrinsics.checkNotNull(bitmap2);
                        gaussianBlurConfig.getMaskColor();
                        anchorV4VideoView.LJIIIZ(bitmap2);
                    }
                    this.w = true;
                } else {
                    AnchorV4VideoView anchorV4VideoView2 = this;
                    Intrinsics.checkNotNull(bitmap2);
                    gaussianBlurConfig.getMaskColor();
                    anchorV4VideoView2.LJIIIZ(bitmap2);
                }
                return Unit.INSTANCE;
            }
        }, 47), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView$processVideoBlur$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Intrinsics.checkNotNull(th2);
                ECExceptionMonitor.ensureNotReachHere(th2);
                return Unit.INSTANCE;
            }
        }, 47));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C325090Ci0.LIZ(disposableSubscribe, this);
    }

    public final void setIsSmallComponent(boolean z) {
        int i;
        int i2;
        int i3;
        View view;
        boolean z2 = false;
        if (!z && C322530Cds.LIZ()) {
            View view2 = this.c;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            ProgressBar progressBar = this.d;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            this.b = null;
            this.c = null;
            this.d = null;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VideoCoverLayout videoCoverLayout = new VideoCoverLayout(context, new InterfaceC332890Cua() { // from class: X.0Cdr
                @Override // X.InterfaceC332890Cua
                public final boolean LJI() {
                    return false;
                }

                @Override // X.InterfaceC332890Cua
                public final boolean isPlaying() {
                    PlayerBlock playerBlock = this.LIZ.e;
                    if (playerBlock == null || !playerBlock.isPlaying()) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC332890Cua
                public final void LIZ() {
                    AnchorV4CommentVideoEntryLayout anchorV4CommentVideoEntryLayout;
                    InterfaceC321340Cbx interfaceC321340Cbx = this.LIZ.F;
                    if (interfaceC321340Cbx != null) {
                        interfaceC321340Cbx.LIZLLL(false);
                    }
                    AnchorV4CommentVideoEntryLayout anchorV4CommentVideoEntryLayout2 = this.LIZ.v;
                    if ((anchorV4CommentVideoEntryLayout2 != null && anchorV4CommentVideoEntryLayout2.getVisibility() == 8) || (anchorV4CommentVideoEntryLayout = this.LIZ.v) == null) {
                        return;
                    }
                    C337470D4s.LJIIIZ(anchorV4CommentVideoEntryLayout);
                }

                @Override // X.InterfaceC332890Cua
                public final void LIZIZ() {
                    AnchorV4CommentVideoEntryLayout anchorV4CommentVideoEntryLayout;
                    InterfaceC321340Cbx interfaceC321340Cbx = this.LIZ.F;
                    if (interfaceC321340Cbx != null) {
                        interfaceC321340Cbx.LIZLLL(true);
                    }
                    AnchorV4CommentVideoEntryLayout anchorV4CommentVideoEntryLayout2 = this.LIZ.v;
                    if ((anchorV4CommentVideoEntryLayout2 != null && anchorV4CommentVideoEntryLayout2.getVisibility() == 8) || (anchorV4CommentVideoEntryLayout = this.LIZ.v) == null) {
                        return;
                    }
                    C337470D4s.LIZJ(3, anchorV4CommentVideoEntryLayout, false);
                }

                @Override // X.InterfaceC332890Cua
                public final void LIZJ(float f) {
                    PlayerBlock playerBlock = this.LIZ.e;
                    if (playerBlock != null) {
                        playerBlock.LJJIIZ(f * 100);
                    }
                }

                @Override // X.InterfaceC332890Cua
                public final void LJ(boolean z3) {
                    String strLJII;
                    AnchorV4VideoView anchorV4VideoView = this.LIZ;
                    InterfaceC321930Ccu interfaceC321930Ccu = anchorV4VideoView.k;
                    if (interfaceC321930Ccu != null) {
                        boolean z4 = !z3;
                        String videoType = anchorV4VideoView.getVideoType();
                        C329630CpK c329630CpK = this.LIZ.f;
                        if (c329630CpK != null) {
                            strLJII = c329630CpK.LJII();
                        } else {
                            strLJII = null;
                        }
                        interfaceC321930Ccu.LJJ(z4, videoType, strLJII);
                    }
                }

                @Override // X.InterfaceC332890Cua
                public final void LJFF(boolean z3) {
                    String strLJII;
                    AnchorV4VideoView anchorV4VideoView = this.LIZ;
                    InterfaceC321930Ccu interfaceC321930Ccu = anchorV4VideoView.k;
                    if (interfaceC321930Ccu != null) {
                        boolean z4 = !z3;
                        String videoType = anchorV4VideoView.getVideoType();
                        C329630CpK c329630CpK = this.LIZ.f;
                        if (c329630CpK != null) {
                            strLJII = c329630CpK.LJII();
                        } else {
                            strLJII = null;
                        }
                        interfaceC321930Ccu.LJJIJIIJI(z4, videoType, strLJII);
                    }
                }

                @Override // X.InterfaceC332890Cua
                public final void LIZLLL(boolean z3) {
                    String strLJII;
                    PlayerBlock playerBlock = this.LIZ.e;
                    if (playerBlock != null && playerBlock.isPlaying()) {
                        PlayerBlock playerBlock2 = this.LIZ.e;
                        if (playerBlock2 != null) {
                            playerBlock2.LJJIFFI();
                        }
                    } else {
                        PlayerBlock playerBlock3 = this.LIZ.e;
                        if (playerBlock3 != null) {
                            playerBlock3.LJI();
                        }
                    }
                    AnchorV4VideoView anchorV4VideoView = this.LIZ;
                    InterfaceC321930Ccu interfaceC321930Ccu = anchorV4VideoView.k;
                    if (interfaceC321930Ccu != null) {
                        String videoType = anchorV4VideoView.getVideoType();
                        C329630CpK c329630CpK = this.LIZ.f;
                        if (c329630CpK != null) {
                            strLJII = c329630CpK.LJII();
                        } else {
                            strLJII = null;
                        }
                        interfaceC321930Ccu.LJIIL(z3, videoType, strLJII);
                    }
                }

                @Override // X.InterfaceC332890Cua
                public final void LJII(boolean z3) {
                    String strLJII;
                    PlayerBlock playerBlock = this.LIZ.e;
                    if (playerBlock != null) {
                        playerBlock.LJIIJ(null, true);
                    }
                    AnchorV4VideoView anchorV4VideoView = this.LIZ;
                    InterfaceC321930Ccu interfaceC321930Ccu = anchorV4VideoView.k;
                    if (interfaceC321930Ccu != null) {
                        boolean z4 = !z3;
                        String videoType = anchorV4VideoView.getVideoType();
                        C329630CpK c329630CpK = this.LIZ.f;
                        if (c329630CpK != null) {
                            strLJII = c329630CpK.LJII();
                        } else {
                            strLJII = null;
                        }
                        interfaceC321930Ccu.LJJIZ(z4, videoType, strLJII);
                    }
                }
            });
            this.E = videoCoverLayout;
            ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            PlayerBlock playerBlock = this.e;
            int childCount = getChildCount();
            int i4 = -1;
            int i5 = 0;
            while (true) {
                if (i5 < childCount) {
                    if (Intrinsics.areEqual(getChildAt(i5), playerBlock)) {
                        break;
                    }
                    i4 = i5;
                    i5++;
                } else {
                    i5 = i4;
                    break;
                }
            }
            addView(videoCoverLayout, i5 + 1, layoutParams);
        }
        VideoCoverLayout videoCoverLayout2 = this.E;
        if (videoCoverLayout2 == null) {
            ImageView imageView = this.b;
            if (imageView != null) {
                PlayerBlock playerBlock2 = this.e;
                if (playerBlock2 != null && playerBlock2.v) {
                    z2 = true;
                }
                imageView.setSelected(!z2);
            }
            ImageView imageView2 = this.b;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new View.OnClickListener() { // from class: X.08SE
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ViewEventTracker.onViewClick(view3);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view3);
                        } else {
                            OperateMonitor.onClick(view3, C08SE.class.getName());
                            LIZ(this, view3);
                        }
                    }

                    public static void LIZ(C08SE c08se, View view3) {
                        String simpleName;
                        PlayerBlock playerBlock3 = c08se.a.e;
                        if (playerBlock3 != null) {
                            playerBlock3.LJIIJ(null, true);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c08se.toString());
                                sb.append(',');
                                if (view3 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view3.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.v.AnchorV4VideoView$initAudioConfig$1", "com_bytedance_android_shopping_anchorv4_voavhs_head_view_AnchorV4VideoView$initAudioConfig$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            View view3 = this.c;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            C322150CdG.LIZ.getClass();
            boolean zLIZ = C322150CdG.LIZ();
            if (zLIZ && (view = this.c) != null) {
                view.setPadding(C357840Dtj.LIZIZ(15), C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(15), C357840Dtj.LIZIZ(8));
            }
            ImageView imageView3 = this.b;
            if (imageView3 != null) {
                ViewGroup.LayoutParams layoutParams2 = imageView3.getLayoutParams();
                if (zLIZ) {
                    i2 = 40;
                } else {
                    i2 = 36;
                }
                layoutParams2.width = C357840Dtj.LIZIZ(Integer.valueOf(i2));
                if (zLIZ) {
                    i3 = 20;
                } else {
                    i3 = 24;
                }
                layoutParams2.height = C357840Dtj.LIZIZ(Integer.valueOf(i3));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams2);
            }
            ImageView imageView4 = this.b;
            if (imageView4 != null) {
                if (zLIZ) {
                    i = R.drawable.__res_0x7f0810d5;
                } else {
                    i = R.drawable.__res_0x7f0810d4;
                }
                imageView4.setImageResource(i);
                return;
            }
            return;
        }
        PlayerBlock playerBlock3 = this.e;
        if (playerBlock3 != null && playerBlock3.v) {
            z2 = true;
        }
        videoCoverLayout2.setAudioState(z2);
    }

    public final void LJIIJ(Integer num, String str, boolean z) {
        String str2;
        String strLJII;
        if (this.s < 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        InterfaceC321930Ccu interfaceC321930Ccu = this.k;
        if (interfaceC321930Ccu != null) {
            String str3 = this.f7066t;
            if (this.r) {
                str2 = "inflow";
            } else {
                str2 = "product";
            }
            long j = jElapsedRealtime - this.s;
            String videoType = getVideoType();
            C329630CpK c329630CpK = this.f;
            if (c329630CpK != null) {
                strLJII = c329630CpK.LJII();
            } else {
                strLJII = null;
            }
            interfaceC321930Ccu.LJI(str3, str2, j, str, num, videoType, strLJII, z, null);
        }
        this.s = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01cc A[PHI: r11
      0x01cc: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v6 java.lang.String), (r11v6 java.lang.String) binds: [B:109:0x017a, B:123:0x01c3, B:125:0x01ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C321570CcK r21, final X.InterfaceC321340Cbx r22, final X.C321490CcC r23, kotlin.jvm.functions.Function0 r24) {
        /*
            Method dump skipped, instructions count: 730
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView.LIZLLL(X.0CcK, X.0Cbx, X.0CcC, kotlin.jvm.functions.Function0):void");
    }
}
