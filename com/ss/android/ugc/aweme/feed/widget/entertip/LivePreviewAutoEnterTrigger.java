package com.ss.android.ugc.aweme.feed.widget.entertip;

import X.C1EWD;
import X.C912950Zkw;
import X.C916910ZrK;
import X.C919250Zv6;
import X.C920400Zwx;
import X.InterfaceC920470Zx4;
import X.InterfaceC920480Zx5;
import X.RunnableC919210Zv2;
import Y.AConsumerS109S0100000_22;
import android.util.LruCache;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.feed.autoenter.AutoEnterFrequencyControlManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.LimitedSizeHashMap;
import com.ss.android.ugc.aweme.feed.widget.entertip.LivePreviewAutoEnterTrigger;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.utils.GlobalHandler;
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
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS147S1100000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePreviewAutoEnterTrigger {
    public static final Lazy<JSONObject> LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(879));
    public final VHPreviewContext LIZ;
    public final C916910ZrK LIZIZ;
    public InterfaceC920470Zx4 LIZJ;
    public InterfaceC920480Zx5 LIZLLL;
    public CompositeDisposable LJ;
    public Disposable LJFF;
    public final AutoEnterFrequencyController LJI;
    public String LJII;
    public Aweme LJIIIIZZ;
    public final LruCache<Long, Pair<Boolean, Long>> LJIIIZ;
    public final Lazy LJIIJ;
    public RunnableC919210Zv2 LJIIJJI;
    public C919250Zv6 LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;

    public final long LIZIZ() {
        Lazy<JSONObject> lazy;
        JSONObject value;
        if (C912950Zkw.LIZIZ(this.LIZ.j)) {
            return ((Number) this.LJIILIIL.getValue()).longValue();
        }
        if (LiveAutoEnterUtils.LIZIZ().LJI() == 2 && (value = (lazy = LJIILL).getValue()) != null && value.optBoolean("predict_auto_enter_enable", false)) {
            JSONObject value2 = lazy.getValue();
            Intrinsics.checkNotNull(value2);
            return value2.optLong("predict_auto_enter_stay_duration", LiveAutoEnterUtils.LIZ(this.LIZ, this.LJIIIIZZ).LJFF());
        }
        Pair<Boolean, Long> pair = this.LJIIIZ.get(this.LIZ.b);
        if (LiveAutoEnterUtils.LIZIZ().LJI() != 0 && pair != null && pair.getFirst().booleanValue() && pair.getSecond().longValue() >= 0) {
            return pair.getSecond().longValue();
        }
        return LiveAutoEnterUtils.LIZ(this.LIZ, this.LJIIIIZZ).LJFF();
    }

    @Subscribe
    public final void onLiveTabSkylightEvent(C920400Zwx event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            LIZ("live_sky_show");
        }
    }

    public final void LIZ(String str) {
        if (Intrinsics.areEqual(str, "enter_live")) {
            Disposable disposableSubscribe = Observable.just(this).delay(1000L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS147S1100000_22(this, str, 13), BuildConfig.VERSION_CODE));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LJ.add(disposableSubscribe);
        } else {
            this.LJII = str;
            Disposable disposable = this.LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            InterfaceC920470Zx4 interfaceC920470Zx4 = this.LIZJ;
            if (interfaceC920470Zx4 != null) {
                interfaceC920470Zx4.LIZLLL();
            }
            this.LJFF = null;
            InterfaceC920480Zx5 interfaceC920480Zx5 = this.LIZLLL;
            if (interfaceC920480Zx5 != null) {
                interfaceC920480Zx5.LIZ(0L);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel Reason is: ");
        sb.append(this.LJII);
        C1EWD.LIZJ(4, "LivePreviewAutoEnterTrigger", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.0Zv2] */
    public final void LIZJ(boolean z) {
        Long lValueOf;
        List<String> list = LiveAutoEnterUtils.LIZ;
        if (!LiveAutoEnterUtils.LIZJ(this.LIZ.j)) {
            return;
        }
        this.LJIIIZ.put(this.LIZ.b, TuplesKt.to(Boolean.FALSE, -1L));
        Long lValueOf2 = null;
        this.LJIIL = null;
        if (z) {
            if (this.LJIIJJI == null) {
                this.LJIIJJI = new Runnable() { // from class: X.0Zv2
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Zv6] */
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
                        ILiveService iLiveService = (ILiveService) this.a.LJIIJ.getValue();
                        if (iLiveService != null) {
                            final LivePreviewAutoEnterTrigger livePreviewAutoEnterTrigger = this.a;
                            Room room = livePreviewAutoEnterTrigger.LIZ.G;
                            try {
                                JSONObject jSONObjectPutOpt = new JSONObject().putOpt("enter_from", livePreviewAutoEnterTrigger.LIZ.j);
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent84.liv684", "gpre7p", "java/lang/Exception", ProfileManager.VERSION);
                                jSONObject = new JSONObject();
                            }
                            if (livePreviewAutoEnterTrigger.LJIIL == null) {
                                livePreviewAutoEnterTrigger.LJIIL = new InterfaceC910970Zhk() { // from class: X.0Zv6
                                    @Override // X.InterfaceC910970Zhk
                                    public final void LIZ(JSONObject jSONObject2) {
                                        if (jSONObject2 != null) {
                                            LivePreviewAutoEnterTrigger livePreviewAutoEnterTrigger2 = livePreviewAutoEnterTrigger;
                                            long jOptLong = jSONObject2.optLong("predict_auto_enter_room_id");
                                            Long l = livePreviewAutoEnterTrigger2.LIZ.b;
                                            if (l != null && jOptLong == l.longValue()) {
                                                livePreviewAutoEnterTrigger2.LJIIIZ.put(livePreviewAutoEnterTrigger2.LIZ.b, TuplesKt.to(Boolean.valueOf(jSONObject2.optBoolean("predict_auto_enter_enable")), Long.valueOf(jSONObject2.optLong("predict_auto_enter_stay_duration", -1L))));
                                            }
                                        }
                                    }
                                };
                            }
                            iLiveService.startAiPredict("aweme_live_preview_auto_enter", jSONObject, livePreviewAutoEnterTrigger.LJIIL);
                        }
                    }
                };
            }
            RunnableC919210Zv2 runnableC919210Zv2 = this.LJIIJJI;
            if (runnableC919210Zv2 != null) {
                GlobalHandler.getMainHandler().post(runnableC919210Zv2);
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
        RunnableC919210Zv2 runnableC919210Zv22 = this.LJIIJJI;
        if (runnableC919210Zv22 != null) {
            QmiHandler.removeCallbacks2(GlobalHandler.getMainHandler(), runnableC919210Zv22);
            this.LJIIJJI = null;
        }
        this.LJIIL = null;
    }

    public LivePreviewAutoEnterTrigger(VHPreviewContext previewContext, C916910ZrK c916910ZrK) {
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        this.LIZ = previewContext;
        this.LIZIZ = c916910ZrK;
        this.LJ = new CompositeDisposable();
        this.LJI = new AutoEnterFrequencyController(previewContext, c916910ZrK);
        this.LJIIIZ = new LruCache<>(3);
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(880));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(881));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 729));
    }
}
