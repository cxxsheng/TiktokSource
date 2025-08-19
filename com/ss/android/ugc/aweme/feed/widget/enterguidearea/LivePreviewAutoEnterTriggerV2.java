package com.ss.android.ugc.aweme.feed.widget.enterguidearea;

import X.AbstractC916820ZrB;
import X.C013A;
import X.C0LNJ;
import X.C0LNR;
import X.C1EWD;
import X.C779660UbR;
import X.C912950Zkw;
import X.C916910ZrK;
import X.C919240Zv5;
import X.C920400Zwx;
import X.InterfaceC920470Zx4;
import X.InterfaceC920480Zx5;
import X.RunnableC919200Zv1;
import Y.AConsumerS109S0100000_22;
import android.util.LruCache;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.autoenter.AutoEnterFrequencyControlManager;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewEndLiveCardExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.LimitedSizeHashMap;
import com.ss.android.ugc.aweme.feed.widget.enterguidearea.LivePreviewAutoEnterTriggerV2;
import com.ss.android.ugc.aweme.feed.widget.entertip.AutoEnterFrequencyController;
import com.ss.android.ugc.aweme.feed.widget.entertip.LiveAutoEnterUtils;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.utils.GlobalHandler;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePreviewAutoEnterTriggerV2 {
    public static final Lazy<JSONObject> LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(869));
    public final VHPreviewContext LIZ;
    public final C916910ZrK LIZIZ;
    public final Function1<Class<? extends AbstractC916820ZrB>, Integer> LIZJ;
    public InterfaceC920470Zx4 LIZLLL;
    public InterfaceC920480Zx5 LJ;
    public final CompositeDisposable LJFF;
    public Disposable LJI;
    public final AutoEnterFrequencyController LJII;
    public String LJIIIIZZ;
    public Aweme LJIIIZ;
    public final LruCache<Long, Pair<Boolean, Long>> LJIIJ;
    public final Lazy LJIIJJI;
    public RunnableC919200Zv1 LJIIL;
    public C919240Zv5 LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;

    public final void LJ() {
        Aweme aweme;
        IRoom liveRoom;
        Room room;
        boolean z = C013A.LIZ;
        if (C013A.LIZ && Intrinsics.areEqual(this.LIZ.j, "homepage_video_hotsoon") && (aweme = this.LJIIIZ) != null && (liveRoom = aweme.getLiveRoom()) != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
            room.enableAutoEnter = true;
        }
    }

    public final void LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" onLoad");
        C1EWD.LIZJ(3, "LivePreviewAutoEnterTrigger", StringBuilderCache.release(sb));
        Disposable disposableSubscribe = this.LIZ.getVhEvent().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 495), 182));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LJFF.add(disposableSubscribe);
        Disposable disposableSubscribe2 = this.LIZ.ql1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 496), 182));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        this.LJFF.add(disposableSubscribe2);
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [T, kotlin.Unit] */
    public final long LIZIZ() {
        Lazy<JSONObject> lazy;
        JSONObject value;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (C912950Zkw.LIZIZ(this.LIZ.j)) {
            return ((Number) this.LJIILJJIL.getValue()).longValue();
        }
        if (LiveAutoEnterUtils.LIZIZ().LJI() == 2 && (value = (lazy = LJIIZILJ).getValue()) != null && value.optBoolean("predict_auto_enter_enable", false)) {
            JSONObject value2 = lazy.getValue();
            Intrinsics.checkNotNull(value2);
            return value2.optLong("predict_auto_enter_stay_duration", LiveAutoEnterUtils.LIZ(this.LIZ, this.LJIIIZ).LJFF());
        }
        Pair<Boolean, Long> pair = this.LJIIJ.get(this.LIZ.b);
        if (LiveAutoEnterUtils.LIZIZ().LJI() != 0 && pair != null && pair.getFirst().booleanValue() && pair.getSecond().longValue() >= 0) {
            return pair.getSecond().longValue();
        }
        return LiveAutoEnterUtils.LIZ(this.LIZ, this.LJIIIZ).LJFF();
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00fa, code lost:
    
        if (r1.optBoolean("predict_auto_enter_enable", false) != true) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01a9, code lost:
    
        if (r7.LJIIJ.get(r7.LIZ.b).getFirst().booleanValue() == false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.enterguidearea.LivePreviewAutoEnterTriggerV2.LJFF():void");
    }

    @Subscribe
    public final void onLiveTabSkylightEvent(C920400Zwx event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            LIZ("live_sky_show");
        } else {
            if (!((Boolean) this.LJIILL.getValue()).booleanValue()) {
                return;
            }
            LJFF();
        }
    }

    public final void LIZ(String str) {
        this.LJIIIIZZ = str;
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJI = null;
        if (Intrinsics.areEqual(str, "live_end")) {
            C779660UbR c779660UbR = LivePreviewEndLiveCardExp.LIZ;
            if (LivePreviewEndLiveCardExp.LIZ(this.LIZ.j) && !this.LIZ.ql1().getValue().booleanValue()) {
                ALog.i("LivePreviewAutoEnterTrigger", "cancelAutoEnterTask: post");
                Aweme aweme = this.LJIIIZ;
                EventBusWrapper.post(new C0LNR(aweme, new C0LNJ(this.LIZ.j, -1, aweme, "boost")));
            }
        }
        if (Intrinsics.areEqual(str, "enter_live")) {
            Disposable disposableSubscribe = Observable.just(this).delay(3500L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 494), 182));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LJFF.add(disposableSubscribe);
        } else {
            InterfaceC920470Zx4 interfaceC920470Zx4 = this.LIZLLL;
            if (interfaceC920470Zx4 != null) {
                interfaceC920470Zx4.LIZLLL();
            }
            InterfaceC920480Zx5 interfaceC920480Zx5 = this.LJ;
            if (interfaceC920480Zx5 != null) {
                interfaceC920480Zx5.LIZ(0L);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel Reason is: ");
        sb.append(this.LJIIIIZZ);
        C1EWD.LIZJ(4, "LivePreviewAutoEnterTrigger", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.0Zv1] */
    public final void LJI(boolean z) {
        Long lValueOf;
        List<String> list = LiveAutoEnterUtils.LIZ;
        if (!LiveAutoEnterUtils.LIZJ(this.LIZ.j)) {
            return;
        }
        this.LJIIJ.put(this.LIZ.b, TuplesKt.to(Boolean.FALSE, -1L));
        Long lValueOf2 = null;
        this.LJIILIIL = null;
        if (z) {
            if (this.LJIIL == null) {
                this.LJIIL = new Runnable() { // from class: X.0Zv1
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Zv5] */
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        JSONObject jSONObject;
                        Long lValueOf3;
                        String anchorId;
                        Integer numValueOf;
                        Long lValueOf4;
                        Long lValueOf5;
                        Long lValueOf6;
                        Integer numValueOf2;
                        Long lValueOf7;
                        User owner;
                        User owner2;
                        FollowInfo followInfo;
                        User owner3;
                        FollowInfo followInfo2;
                        User owner4;
                        FollowInfo followInfo3;
                        ILiveService iLiveService = (ILiveService) this.a.LJIIJJI.getValue();
                        if (iLiveService != null) {
                            final LivePreviewAutoEnterTriggerV2 livePreviewAutoEnterTriggerV2 = this.a;
                            Room room = livePreviewAutoEnterTriggerV2.LIZ.G;
                            try {
                                JSONObject jSONObjectPutOpt = new JSONObject().putOpt("enter_from", livePreviewAutoEnterTriggerV2.LIZ.j);
                                Long lValueOf8 = null;
                                if (room != null) {
                                    lValueOf3 = Long.valueOf(room.getRoomId());
                                } else {
                                    lValueOf3 = null;
                                }
                                JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("room_id", lValueOf3);
                                if (room != null) {
                                    anchorId = room.getAnchorId();
                                } else {
                                    anchorId = null;
                                }
                                JSONObject jSONObjectPutOpt3 = jSONObjectPutOpt2.putOpt("anchor_id", anchorId);
                                if (room != null) {
                                    numValueOf = Integer.valueOf(room.getUserCount());
                                } else {
                                    numValueOf = null;
                                }
                                JSONObject jSONObjectPutOpt4 = jSONObjectPutOpt3.putOpt("user_count", numValueOf);
                                if (room != null && (owner4 = room.getOwner()) != null && (followInfo3 = owner4.getFollowInfo()) != null) {
                                    lValueOf4 = Long.valueOf(followInfo3.getFollowerCount());
                                } else {
                                    lValueOf4 = null;
                                }
                                JSONObject jSONObjectPutOpt5 = jSONObjectPutOpt4.putOpt("anchor_fans_count", lValueOf4);
                                if (room != null && (owner3 = room.getOwner()) != null && (followInfo2 = owner3.getFollowInfo()) != null) {
                                    lValueOf5 = Long.valueOf(followInfo2.getFollowingCount());
                                } else {
                                    lValueOf5 = null;
                                }
                                JSONObject jSONObjectPutOpt6 = jSONObjectPutOpt5.putOpt("anchor_follow_count", lValueOf5);
                                if (room != null && (owner2 = room.getOwner()) != null && (followInfo = owner2.getFollowInfo()) != null) {
                                    lValueOf6 = Long.valueOf(followInfo.followStatus);
                                } else {
                                    lValueOf6 = null;
                                }
                                JSONObject jSONObjectPutOpt7 = jSONObjectPutOpt6.putOpt("follow_status", lValueOf6);
                                if (room != null && (owner = room.getOwner()) != null) {
                                    numValueOf2 = Integer.valueOf(owner.getGender());
                                } else {
                                    numValueOf2 = null;
                                }
                                JSONObject jSONObjectPutOpt8 = jSONObjectPutOpt7.putOpt("anchor_gender", numValueOf2);
                                ArrayList<Long> arrayList = AutoEnterFrequencyControlManager.LIZJ;
                                JSONObject jSONObjectPutOpt9 = jSONObjectPutOpt8.putOpt("interrupted_room_count", Integer.valueOf(arrayList.size()));
                                if (room != null) {
                                    lValueOf7 = Long.valueOf(room.getId());
                                } else {
                                    lValueOf7 = null;
                                }
                                JSONObject jSONObjectPutOpt10 = jSONObjectPutOpt9.putOpt("was_interrupted", Boolean.valueOf(CollectionsKt___CollectionsKt.contains(arrayList, lValueOf7)));
                                LimitedSizeHashMap<String, Object> limitedSizeHashMap = AutoEnterFrequencyControlManager.LIZIZ;
                                JSONObject jSONObjectPutOpt11 = jSONObjectPutOpt10.putOpt("triggered_room_count", Integer.valueOf(limitedSizeHashMap.size()));
                                if (room != null) {
                                    lValueOf8 = Long.valueOf(room.getId());
                                }
                                jSONObject = jSONObjectPutOpt11.putOpt("was_triggered", Boolean.valueOf(limitedSizeHashMap.containsKey(String.valueOf(lValueOf8)))).putOpt("room_params", new WeakReference(room));
                                Intrinsics.checkNotNullExpressionValue(jSONObject, "putOpt(...)");
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent17.liv438", "gpre7p", "java/lang/Exception", ProfileManager.VERSION);
                                jSONObject = new JSONObject();
                            }
                            if (livePreviewAutoEnterTriggerV2.LJIILIIL == null) {
                                livePreviewAutoEnterTriggerV2.LJIILIIL = new InterfaceC910970Zhk() { // from class: X.0Zv5
                                    @Override // X.InterfaceC910970Zhk
                                    public final void LIZ(JSONObject jSONObject2) {
                                        if (jSONObject2 != null) {
                                            LivePreviewAutoEnterTriggerV2 livePreviewAutoEnterTriggerV22 = livePreviewAutoEnterTriggerV2;
                                            long jOptLong = jSONObject2.optLong("predict_auto_enter_room_id");
                                            Long l = livePreviewAutoEnterTriggerV22.LIZ.b;
                                            if (l != null && jOptLong == l.longValue()) {
                                                livePreviewAutoEnterTriggerV22.LJIIJ.put(livePreviewAutoEnterTriggerV22.LIZ.b, TuplesKt.to(Boolean.valueOf(jSONObject2.optBoolean("predict_auto_enter_enable")), Long.valueOf(jSONObject2.optLong("predict_auto_enter_stay_duration", -1L))));
                                            }
                                        }
                                    }
                                };
                            }
                            iLiveService.startAiPredict("aweme_live_preview_auto_enter", jSONObject, livePreviewAutoEnterTriggerV2.LJIILIIL);
                        }
                    }
                };
            }
            RunnableC919200Zv1 runnableC919200Zv1 = this.LJIIL;
            if (runnableC919200Zv1 != null) {
                GlobalHandler.getMainHandler().post(runnableC919200Zv1);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("triggerOrResetPrediction: onBind:");
            sb.append(z);
            sb.append(", roomId:");
            Room room = this.LIZ.G;
            if (room != null) {
                lValueOf2 = Long.valueOf(room.getId());
            }
            sb.append(lValueOf2);
            Logger.d("LAI-LivePreviewAutoEnterTrigger", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("triggerOrResetPrediction: onBind:");
        sb2.append(z);
        sb2.append(", roomId:");
        Room room2 = this.LIZ.G;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        sb2.append(lValueOf);
        Logger.d("LAI-LivePreviewAutoEnterTrigger", StringBuilderCache.release(sb2));
        RunnableC919200Zv1 runnableC919200Zv12 = this.LJIIL;
        if (runnableC919200Zv12 != null) {
            QmiHandler.removeCallbacks2(GlobalHandler.getMainHandler(), runnableC919200Zv12);
            this.LJIIL = null;
        }
        this.LJIILIIL = null;
    }

    public final void LIZJ(Aweme aweme, InterfaceC920470Zx4 interfaceC920470Zx4, InterfaceC920480Zx5 interfaceC920480Zx5) {
        this.LJIIIZ = aweme;
        AutoEnterFrequencyController autoEnterFrequencyController = this.LJII;
        autoEnterFrequencyController.LJFF = aweme;
        autoEnterFrequencyController.LIZJ = 0L;
        autoEnterFrequencyController.LIZLLL = false;
        this.LIZLLL = interfaceC920470Zx4;
        this.LJ = interfaceC920480Zx5;
        if (interfaceC920480Zx5 != null) {
            interfaceC920480Zx5.LIZIZ(new ALambdaS853S0100000_22(this, 724));
        }
        LJI(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LivePreviewAutoEnterTriggerV2(VHPreviewContext previewContext, C916910ZrK c916910ZrK, Function1<? super Class<? extends AbstractC916820ZrB>, Integer> getWidgetVisiable) {
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        Intrinsics.checkNotNullParameter(getWidgetVisiable, "getWidgetVisiable");
        this.LIZ = previewContext;
        this.LIZIZ = c916910ZrK;
        this.LIZJ = getWidgetVisiable;
        this.LJFF = new CompositeDisposable();
        this.LJII = new AutoEnterFrequencyController(previewContext, c916910ZrK);
        this.LJIIJ = new LruCache<>(3);
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(870));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(872));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(871));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 723));
    }
}
