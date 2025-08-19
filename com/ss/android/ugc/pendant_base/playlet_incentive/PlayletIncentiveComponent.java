package com.ss.android.ugc.pendant_base.playlet_incentive;

import X.C03FU;
import X.C0UT6;
import X.C1126820fJt;
import X.C1129430fO6;
import X.C1132900fTh;
import X.C1132940fTl;
import X.C1132980fTp;
import X.C1132990fTq;
import X.C1133130fU4;
import X.C1134430fWA;
import X.C1134510fWI;
import X.C1134550fWM;
import X.C1134660fWX;
import X.C1134710fWc;
import X.C1136360fZH;
import X.C1136680fZn;
import X.C1690660tzJ;
import X.C1694520u5X;
import X.C1697090u9g;
import X.C778720UZv;
import X.C779860Ubl;
import X.InterfaceC1129310fNu;
import X.InterfaceC1129440fO7;
import X.InterfaceC1131920fS7;
import X.InterfaceC1132130fSS;
import X.InterfaceC1132230fSc;
import X.InterfaceC1134890fWu;
import X.InterfaceC1135470fXq;
import X.InterfaceC1659530tB6;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.KeyEventDispatcher;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.abtest.PlayletIncentiveRoiAb;
import com.ss.android.ugc.pendant.abtest.PlayletIncentiveRoiHotAb;
import com.ss.android.ugc.pendant.feed_vv_style.FeedVVType;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.EntertainmentVideoPaidWay;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS101S1200000_19;
import kotlin.jvm.internal.ALambdaS248S0300000_25;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PlayletIncentiveComponent extends AbsFeedComponent implements InterfaceC1134890fWu {
    public static volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public static volatile boolean f14060m;
    public int j;
    public Disposable k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletIncentiveComponent";
    }

    @Override // X.InterfaceC1134890fWu
    public final Map<String, String> LJJJJJ() {
        return C1697090u9g.LJII("playlet", "", MapsKt__MapsKt.emptyMap(), getCurrentAweme(), null, Boolean.FALSE);
    }

    @Override // X.InterfaceC1134890fWu
    public final String LJJIIJ() {
        InterfaceC1129310fNu interfaceC1129310fNu;
        PlayletVideoParam playletVideoParamM;
        if (AppMonitor.INSTANCE.getCurrentActivity() == null) {
            ActivityStack.getTopActivity();
        }
        if (!(getNullableActivity() instanceof InterfaceC1129310fNu)) {
            return null;
        }
        KeyEventDispatcher.Component nullableActivity = getNullableActivity();
        if (!(nullableActivity instanceof InterfaceC1129310fNu) || (interfaceC1129310fNu = (InterfaceC1129310fNu) nullableActivity) == null || (playletVideoParamM = interfaceC1129310fNu.M()) == null) {
            return null;
        }
        return playletVideoParamM.getBizParam();
    }

    @Override // X.InterfaceC1134890fWu
    public final String LJJJJZ() {
        InterfaceC1129310fNu interfaceC1129310fNu;
        PlayletVideoParam playletVideoParamM;
        if (AppMonitor.INSTANCE.getCurrentActivity() == null) {
            ActivityStack.getTopActivity();
        }
        if (!(getNullableActivity() instanceof InterfaceC1129310fNu)) {
            return null;
        }
        KeyEventDispatcher.Component nullableActivity = getNullableActivity();
        if (!(nullableActivity instanceof InterfaceC1129310fNu) || (interfaceC1129310fNu = (InterfaceC1129310fNu) nullableActivity) == null || (playletVideoParamM = interfaceC1129310fNu.M()) == null) {
            return null;
        }
        return playletVideoParamM.getTransferParams();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy eventype:");
        sb.append(getEventType());
        sb.append(",previousPage:");
        sb.append(this.a.getFeedParamP().getPreviousPage());
        C779860Ubl.LIZ("PlayletIncentiveComponent", StringBuilderCache.release(sb));
        C779860Ubl.LIZJ("PlayletIncentiveComponent", "onDestroy");
        C1134430fWA.LIZ.getClass();
        C1134430fWA.LJI = false;
        EventBusWrapper.unregister(this);
        LJLL();
    }

    public static void LJJZ() {
        C1132990fTq c1132990fTqLLLZI;
        InterfaceC1132230fSc interfaceC1132230fSc;
        String strLIZIZ;
        C1134430fWA.LIZ.getClass();
        C1134430fWA.LJIILLIIL.compareAndSet(true, false);
        C1134430fWA.LJIJ.setValue(Boolean.FALSE);
        if (C1134430fWA.LIZLLL != null) {
            GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
            InterfaceC1132230fSc interfaceC1132230fSc2 = (InterfaceC1132230fSc) goldPendantService.query(InterfaceC1132230fSc.class);
            if (interfaceC1132230fSc2 != null && (c1132990fTqLLLZI = interfaceC1132230fSc2.LLLZI()) != null && (interfaceC1132230fSc = (InterfaceC1132230fSc) goldPendantService.query(InterfaceC1132230fSc.class)) != null) {
                C1132980fTp c1132980fTpLIZJ = c1132990fTqLLLZI.LIZJ();
                if (c1132980fTpLIZJ != null) {
                    strLIZIZ = c1132980fTpLIZJ.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                interfaceC1132230fSc.LJIJI(strLIZIZ);
            }
            InterfaceC1132230fSc interfaceC1132230fSc3 = (InterfaceC1132230fSc) goldPendantService.query(InterfaceC1132230fSc.class);
            if (interfaceC1132230fSc3 != null) {
                interfaceC1132230fSc3.LLJJJJLIIL(C1134430fWA.LIZLLL, true, null);
            }
            C1134430fWA.LIZLLL = null;
        }
    }

    public final String LJLIL() {
        String str;
        String ugPendantPanyType;
        InterfaceC1129310fNu interfaceC1129310fNu;
        if (AppMonitor.INSTANCE.getCurrentActivity() == null) {
            ActivityStack.getTopActivity();
        }
        Map<String, String> mapLJII = C1697090u9g.LJII("playlet", "", MapsKt__MapsKt.emptyMap(), getCurrentAweme(), null, Boolean.FALSE);
        String str2 = "";
        if (mapLJII == null || (str = mapLJII.get("ce_content_pany_type")) == null) {
            str = "";
        }
        if (getNullableActivity() instanceof InterfaceC1129310fNu) {
            KeyEventDispatcher.Component nullableActivity = getNullableActivity();
            PlayletVideoParam playletVideoParamM = null;
            if ((nullableActivity instanceof InterfaceC1129310fNu) && (interfaceC1129310fNu = (InterfaceC1129310fNu) nullableActivity) != null) {
                playletVideoParamM = interfaceC1129310fNu.M();
            }
            if (StringsKt__StringsKt.isBlank(str)) {
                if (playletVideoParamM != null && (ugPendantPanyType = playletVideoParamM.getUgPendantPanyType()) != null) {
                    str2 = ugPendantPanyType;
                }
                str = str2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("panyType:");
        sb.append(str);
        C779860Ubl.LIZ("PlayletIncentiveComponent", StringBuilderCache.release(sb));
        return str;
    }

    public final String LJLJI() {
        String str;
        InterfaceC1129310fNu interfaceC1129310fNu;
        PlayletVideoParam playletVideoParamM;
        String playletId;
        SeriesStructV2 seriesStructV2;
        if (AppMonitor.INSTANCE.getCurrentActivity() == null) {
            ActivityStack.getTopActivity();
        }
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || (seriesStructV2 = currentAweme.seriesInfo) == null || (str = seriesStructV2.seriesId) == null) {
            str = "";
        }
        if (StringsKt__StringsKt.isBlank(str) && (getNullableActivity() instanceof InterfaceC1129310fNu)) {
            KeyEventDispatcher.Component nullableActivity = getNullableActivity();
            if (!(nullableActivity instanceof InterfaceC1129310fNu) || (interfaceC1129310fNu = (InterfaceC1129310fNu) nullableActivity) == null || (playletVideoParamM = interfaceC1129310fNu.M()) == null || (playletId = playletVideoParamM.getPlayletId()) == null) {
                return "";
            }
            return playletId;
        }
        return str;
    }

    public final void LJLL() {
        IVideoPendant iVideoPendantLIZIZ;
        if (this.j != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resumePendantCount, hasHandleBlockOverlay = ");
            sb.append(this.j);
            C779860Ubl.LIZJ("PlayletIncentiveComponent", StringBuilderCache.release(sb));
            if (this.j == 1) {
                IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
                if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
                    iVideoPendantLIZIZ.startPendantCount();
                    return;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("resumePendantCount, hasHandleBlockOverlay = ");
            sb2.append(this.j);
            C779860Ubl.LIZJ("PlayletIncentiveComponent", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.InterfaceC1134890fWu
    public final JSONObject getAwemeInfo() throws JSONException, NumberFormatException {
        String str;
        String str2;
        int i;
        long totalEpisode;
        long watchedEpisode;
        long totalDuration;
        InterfaceC1129310fNu interfaceC1129310fNu;
        SeriesStructV2 seriesStructV2;
        InterfaceC1129310fNu interfaceC1129310fNu2;
        PlayletVideoParam playletVideoParamM;
        SeriesStructV2 seriesStructV22;
        SeriesStatsStruct seriesStatsStruct;
        InterfaceC1129310fNu interfaceC1129310fNu3;
        PlayletVideoParam playletVideoParamM2;
        SeriesStructV2 seriesStructV23;
        SeriesStatsStruct seriesStatsStruct2;
        SeriesStructV2 seriesStructV24;
        Map<String, String> mapLJII = C1697090u9g.LJII("playlet", "", MapsKt__MapsKt.emptyMap(), getCurrentAweme(), null, Boolean.FALSE);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("playlet_id", LJLJI());
        Aweme currentAweme = getCurrentAweme();
        PlayletVideoParam playletVideoParamM3 = null;
        if (currentAweme != null && (seriesStructV24 = currentAweme.seriesInfo) != null) {
            str = seriesStructV24.seriesName;
        } else {
            str = null;
        }
        jSONObject.put("playlet_name", str);
        jSONObject.put("playlet_type", LJLIL());
        if (mapLJII != null) {
            str2 = mapLJII.get("episode_rank");
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            try {
                Intrinsics.checkNotNull(str2);
                i = Integer.parseInt(str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla128.pla129", "gford", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            i = 1;
        }
        jSONObject.put("from_order", i);
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() == null) {
            ActivityStack.getTopActivity();
        }
        Aweme currentAweme2 = getCurrentAweme();
        long totalDuration2 = 0;
        if (currentAweme2 != null && (seriesStructV23 = currentAweme2.seriesInfo) != null && (seriesStatsStruct2 = seriesStructV23.stats) != null) {
            totalEpisode = seriesStatsStruct2.totalEpisode;
        } else {
            totalEpisode = 0;
        }
        if (totalEpisode <= 0 && (getNullableActivity() instanceof InterfaceC1129310fNu)) {
            KeyEventDispatcher.Component nullableActivity = getNullableActivity();
            if (nullableActivity instanceof InterfaceC1129310fNu) {
                interfaceC1129310fNu3 = (InterfaceC1129310fNu) nullableActivity;
            } else {
                interfaceC1129310fNu3 = null;
            }
            if (interfaceC1129310fNu3 != null) {
                playletVideoParamM2 = interfaceC1129310fNu3.M();
            } else {
                playletVideoParamM2 = null;
            }
            if (playletVideoParamM2 != null) {
                totalEpisode = playletVideoParamM2.getTotalEpisode();
            } else {
                totalEpisode = 0;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTotalEpisode:");
        sb.append(totalEpisode);
        C779860Ubl.LIZ("PlayletIncentiveComponent", StringBuilderCache.release(sb));
        jSONObject.put("total_episode", totalEpisode);
        if (appMonitor.getCurrentActivity() == null) {
            ActivityStack.getTopActivity();
        }
        Aweme currentAweme3 = getCurrentAweme();
        if (currentAweme3 != null && (seriesStructV22 = currentAweme3.seriesInfo) != null && (seriesStatsStruct = seriesStructV22.stats) != null) {
            watchedEpisode = seriesStatsStruct.currentEpisode;
        } else {
            watchedEpisode = 0;
        }
        if (watchedEpisode <= 0 && (getNullableActivity() instanceof InterfaceC1129310fNu)) {
            KeyEventDispatcher.Component nullableActivity2 = getNullableActivity();
            if (nullableActivity2 instanceof InterfaceC1129310fNu) {
                interfaceC1129310fNu2 = (InterfaceC1129310fNu) nullableActivity2;
            } else {
                interfaceC1129310fNu2 = null;
            }
            if (interfaceC1129310fNu2 != null) {
                playletVideoParamM = interfaceC1129310fNu2.M();
            } else {
                playletVideoParamM = null;
            }
            if (playletVideoParamM != null) {
                watchedEpisode = playletVideoParamM.getWatchedEpisode();
            } else {
                watchedEpisode = 0;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getWatchedEpisode:");
        sb2.append(watchedEpisode);
        C779860Ubl.LIZ("PlayletIncentiveComponent", StringBuilderCache.release(sb2));
        jSONObject.put("watched_episode", watchedEpisode);
        if (appMonitor.getCurrentActivity() == null) {
            ActivityStack.getTopActivity();
        }
        Aweme currentAweme4 = getCurrentAweme();
        if (currentAweme4 != null && (seriesStructV2 = currentAweme4.seriesInfo) != null) {
            totalDuration = seriesStructV2.getTotalDuration();
        } else {
            totalDuration = 0;
        }
        if (totalDuration <= 0 && (getNullableActivity() instanceof InterfaceC1129310fNu)) {
            KeyEventDispatcher.Component nullableActivity3 = getNullableActivity();
            if (nullableActivity3 instanceof InterfaceC1129310fNu) {
                interfaceC1129310fNu = (InterfaceC1129310fNu) nullableActivity3;
            } else {
                interfaceC1129310fNu = null;
            }
            if (interfaceC1129310fNu != null) {
                playletVideoParamM3 = interfaceC1129310fNu.M();
            }
            if (playletVideoParamM3 != null) {
                totalDuration2 = playletVideoParamM3.getTotalDuration();
            }
            totalDuration = totalDuration2;
        }
        jSONObject.put("total_duration", totalDuration);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getAwemeInfo:");
        sb3.append(jSONObject);
        C779860Ubl.LIZ("PlayletIncentiveComponent", StringBuilderCache.release(sb3));
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletIncentiveComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJLJJLL(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "playlet"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L1c
            boolean r0 = X.C1134510fWI.LIZ
            java.lang.String r1 = X.C1134510fWI.LJ
            java.lang.String r0 = r2.LJLJI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1c
            r0 = 1
        L17:
            com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveComponent.l = r0
            boolean r0 = com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveComponent.l
            return r0
        L1c:
            r0 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveComponent.LJLJJLL(java.lang.String):boolean");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEventHandleSwitchSeries(C0UT6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C779860Ubl.LIZJ("PlayletIncentiveComponent", "onEventHandleSwitchSeries");
        LJLLI(FetchPendantEnter.FROM_SWITCH_SERIES, event.LIZIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJLJL(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "playlet"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L20
            boolean r0 = X.C1134510fWI.LIZ
            boolean r0 = X.C1134510fWI.LIZ
            if (r0 == 0) goto L20
            java.lang.String r1 = X.C1134510fWI.LJFF
            java.lang.String r0 = r2.LJLJI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L20
            r0 = 1
        L1b:
            com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveComponent.f14060m = r0
            boolean r0 = com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveComponent.f14060m
            return r0
        L20:
            r0 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveComponent.LJLJL(java.lang.String):boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        C779860Ubl.LIZJ("PlayletIncentiveComponent", "handlePauseP");
        C1134430fWA c1134430fWA = C1134430fWA.LIZ;
        c1134430fWA.getClass();
        C1134430fWA.LJJ.remove("playlet");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePauseP eventype:");
        sb.append(getEventType());
        sb.append(",previousPage:");
        sb.append(this.a.getFeedParamP().getPreviousPage());
        C779860Ubl.LIZ("PlayletIncentiveComponent", StringBuilderCache.release(sb));
        c1134430fWA.getClass();
        C1134430fWA.LJIILLIIL.compareAndSet(true, false);
        c1134430fWA.getClass();
        C1134430fWA.LJIJ.setValue(Boolean.FALSE);
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.isDisposed();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void tryHandlePendant(C1136680fZn event) {
        IVideoPendant iVideoPendantLIZIZ;
        IVideoPendant iVideoPendantLIZIZ2;
        Intrinsics.checkNotNullParameter(event, "event");
        C1134430fWA.LIZ.getClass();
        C1134430fWA.LJIILL.set(!event.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEventPlayletCountDownEvent is called, event = ");
        sb.append(event);
        sb.append('.');
        C779860Ubl.LIZJ("PlayletIncentiveComponent", StringBuilderCache.release(sb));
        if (event.LIZ) {
            C779860Ubl.LIZJ("PlayletIncentiveComponent", "tryResumePendant");
            this.j = 2;
            IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
            if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ2 = iPendantFactoryLJII.LIZIZ()) != null) {
                iVideoPendantLIZIZ2.startPendantCount();
                return;
            }
            return;
        }
        C779860Ubl.LIZJ("PlayletIncentiveComponent", "tryPausePendant");
        this.j = 1;
        IPendantFactory iPendantFactoryLJII2 = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII2 == null || (iVideoPendantLIZIZ = iPendantFactoryLJII2.LIZIZ()) == null) {
            return;
        }
        iVideoPendantLIZIZ.stopPendantCount();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        InterfaceC1131920fS7 interfaceC1131920fS7;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
        InterfaceC1131920fS7 interfaceC1131920fS72 = (InterfaceC1131920fS7) goldPendantService.query(InterfaceC1131920fS7.class);
        if (interfaceC1131920fS72 != null && !interfaceC1131920fS72.LJJJJLI() && (interfaceC1131920fS7 = (InterfaceC1131920fS7) goldPendantService.query(InterfaceC1131920fS7.class)) != null) {
            interfaceC1131920fS7.LLLLIL(true);
        }
        InterfaceC1132130fSS interfaceC1132130fSS = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
        if (interfaceC1132130fSS != null) {
            interfaceC1132130fSS.LJJLIIIJJI();
        }
        C1134430fWA.LIZ.getClass();
        ConcurrentHashMap<String, InterfaceC1134890fWu> concurrentHashMap = C1134430fWA.LJJ;
        if (!concurrentHashMap.containsKey("playlet")) {
            concurrentHashMap.put("playlet", this);
        }
        LJLL();
        C779860Ubl.LIZJ("PlayletIncentiveComponent", "handleResumeP");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResumeP eventype:");
        sb.append(getEventType());
        sb.append(",previousPage:");
        sb.append(this.a.getFeedParamP().getPreviousPage());
        C779860Ubl.LIZ("PlayletIncentiveComponent", StringBuilderCache.release(sb));
        IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
        if (iVideoPendantLIZIZ != null) {
            iVideoPendantLIZIZ.tryHideArrowAndShowPendant();
        }
        MutableLiveData<RequestStatus> mutableLiveData = C1134430fWA.LJIIJ;
        if (mutableLiveData.getValue() != RequestStatus.COMPLETED) {
            mutableLiveData.observeForever(new C03FU(new ALambdaS903S0100000_19(this, 668)));
        } else {
            LJLLI(FetchPendantEnter.FROM_ENTER_PLAYLET, LJLJI());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEventHandleExtentWithAntiBrushing(C1136360fZH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C779860Ubl.LIZJ("PlayletIncentiveComponent", "onEventHandleExtentWithAntiBrushing");
        InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
        if (interfaceC1132230fSc != null) {
            NormalizedExtendData normalizedExtendData = C1134710fWc.LIZJ;
            if (normalizedExtendData == null) {
                normalizedExtendData = new NormalizedExtendData(new C1133130fU4(new C1132900fTh(C1134550fWM.LIZ, null, null, null, null, false, null, null, 254), new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl("立即解锁", "#FFDB7F", false, null, 12.0f, null)), null, null, new C1126820fJt(null, Integer.valueOf(R.drawable.__res_0x7f084b76), "#FFC531", 11, 11, 25), 2, false, null, null, 230), 0, 0, 0, new View.OnClickListener() { // from class: X.04rF
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1269804rF.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1269804rF viewOnClickListenerC1269804rF, View view) {
                        String simpleName;
                        viewOnClickListenerC1269804rF.getClass();
                        C1134710fWc.LIZ("titleAreaClick");
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1269804rF.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla128.PlayletDataUtils$createAntiBrushingData$1", "com_ss_android_ugc_pendant_base_playlet_incentive_PlayletDataUtils$createAntiBrushingData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }, new View.OnClickListener() { // from class: X.04rH
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1270004rH.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1270004rH viewOnClickListenerC1270004rH, View view) {
                        String simpleName;
                        viewOnClickListenerC1270004rH.getClass();
                        C1134710fWc.LIZ("centerAreaClick");
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1270004rH.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla128.PlayletDataUtils$createAntiBrushingData$2", "com_ss_android_ugc_pendant_base_playlet_incentive_PlayletDataUtils$createAntiBrushingData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }, 124), "iaa_preview_limit_tip", 5000L, 800, null, C1134550fWM.LIZIZ, 16);
                C1134710fWc.LIZJ = normalizedExtendData;
            }
            interfaceC1132230fSc.LLLLZ(normalizedExtendData, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJL(FetchPendantEnter fetchPendantEnter) {
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null && !(validTopActivity instanceof InterfaceC1135470fXq) && !(validTopActivity instanceof InterfaceC1129310fNu) && !validTopActivity.getClass().getName().equals("com.ss.android.excitingvideo.ExcitingVideoActivity")) {
            ALog.e("enhance_video_tag", "is not playlet activity");
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "playlet";
        C1134430fWA.LIZ.getClass();
        boolean z = false;
        if (C1134430fWA.LJ()) {
            C1134430fWA.LJIJJ.set(true);
            if (PlayletIncentiveRoiAb.LIZ()) {
                C1134430fWA.LJIILLIIL.compareAndSet(true, false);
                C1134430fWA.LJIJ.setValue(Boolean.FALSE);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryFetchPendantData, PlayletIncentiveRoiAb.value = ");
                sb.append(PlayletIncentiveRoiAb.LIZ());
                sb.append(", PlayletIncentiveRoiHotAb.value = ");
                sb.append(PlayletIncentiveRoiHotAb.LIZ());
                C779860Ubl.LIZ("PlayletIncentiveComponent", StringBuilderCache.release(sb));
                return;
            }
            objectRef.element = "playlet_task_page";
        }
        if (C1134430fWA.LJI()) {
            objectRef.element = "playlet_task_page";
        }
        String strLIZ = C1134430fWA.LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            objectRef.element = "playlet_task_page";
        }
        C1134430fWA.LJIILLIIL.compareAndSet(false, true);
        JsonObject jsonObject = new JsonObject();
        String str = C1134430fWA.LJII;
        String str2 = LiveAudienceAvatarConfig.DEFAULT;
        if (str == null) {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        if (str.length() != 0) {
            str2 = str;
        }
        jsonObject.addProperty("pendant_unique_key", str2);
        jsonObject.addProperty("local_scene", (String) objectRef.element);
        jsonObject.addProperty("forward_server", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(getAwemeInfo()));
        String strLIZ2 = C1134430fWA.LIZ();
        if (strLIZ2 != null) {
            jsonObject.addProperty("biz_param", strLIZ2);
        }
        if (LJLJJLL((String) objectRef.element)) {
            jsonObject.addProperty("speed_status", Boolean.TRUE);
        }
        if (LJLJL((String) objectRef.element)) {
            jsonObject.addProperty("strengthen_status", Boolean.TRUE);
        }
        InterfaceC1132130fSS interfaceC1132130fSS = (InterfaceC1132130fSS) GoldPendantService.INSTANCE.query(InterfaceC1132130fSS.class);
        if (interfaceC1132130fSS != null && interfaceC1132130fSS.LLIIIZ()) {
            z = true;
        }
        jsonObject.addProperty("is_hit_pendant_version2_experiment", Boolean.valueOf(z));
        C1134430fWA.LIZJ(jsonObject, new ALambdaS248S0300000_25(fetchPendantEnter, (FetchPendantEnter) this, (PlayletIncentiveComponent) objectRef, (Ref.ObjectRef<String>) 24), new ALambdaS909S0100000_25(this, 305));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        boolean z;
        AdChargeConfig adChargeConfig;
        EntertainmentVideoPaidWay entertainmentVideoPaidWay;
        IVideoPendant iVideoPendantLIZIZ;
        C1129430fO6 pendantPipelineConfig;
        InterfaceC1129440fO7 interfaceC1129440fO7;
        IVideoPendant iVideoPendantLIZIZ2;
        C1129430fO6 pendantPipelineConfig2;
        InterfaceC1129440fO7 interfaceC1129440fO72;
        List<C778720UZv> listLIZIZ;
        Float fLIZIZ;
        Boolean boolValueOf;
        super.onPageSelected(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected，currenAwemeIsNull:");
        if (getCurrentAweme() == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(",adChargeConfig:");
        Aweme currentAweme = getCurrentAweme();
        Object obj = null;
        if (currentAweme != null) {
            adChargeConfig = currentAweme.adChargeConfig;
        } else {
            adChargeConfig = null;
        }
        sb.append(adChargeConfig);
        sb.append("entertainmentVideoPaidWay:");
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            entertainmentVideoPaidWay = currentAweme2.entertainmentVideoPaidWay;
        } else {
            entertainmentVideoPaidWay = null;
        }
        sb.append(entertainmentVideoPaidWay);
        C779860Ubl.LIZ("PlayletIncentiveComponent", StringBuilderCache.release(sb));
        if (PlayletIncentiveRoiAb.LIZ() || PlayletIncentiveRoiHotAb.LIZ()) {
            Aweme currentAweme3 = getCurrentAweme();
            if (currentAweme3 != null && currentAweme3.isAd()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onPageSelected, try showNormalExtend and getInterruptAdData，isBlackBoxNode:");
                C1134430fWA.LIZ.getClass();
                AtomicBoolean atomicBoolean = C1134430fWA.LJIIL;
                sb2.append(atomicBoolean.get());
                sb2.append("， PlayletIncentiveUtils.canChangePendantWhenAd():");
                sb2.append(C1134660fWX.LIZ());
                C779860Ubl.LIZ("PlayletIncentiveComponent", StringBuilderCache.release(sb2));
                if (C1134660fWX.LIZ() && atomicBoolean.get()) {
                    C1134660fWX.LIZJ().storeLong("change_pandent_when_ad", System.currentTimeMillis());
                    C779860Ubl.LIZ("PlayletIncentiveComponent", "onPageSelected, showNormalExtend and getInterruptAdData");
                    InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
                    if (interfaceC1132230fSc != null) {
                        NormalizedExtendData normalizedExtendData = C1134710fWc.LIZIZ;
                        if (normalizedExtendData == null) {
                            normalizedExtendData = new NormalizedExtendData(new C1133130fU4(new C1132900fTh(C1134550fWM.LJ, null, null, null, null, false, null, null, 254), new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl("跳过后无额外奖励", "#FFFFFF", false, null, 12.0f, null)), null, null, null, null, false, null, null, 254), 0, 0, 0, null, null, 508), "iaa_preview_limit_tip", 5000L, 800, null, C1134550fWM.LJFF, 16);
                            C1134710fWc.LIZIZ = normalizedExtendData;
                        }
                        interfaceC1132230fSc.LLLLZ(normalizedExtendData, null);
                    }
                }
            } else if (C1694520u5X.LIZIZ.LJFF(getCurrentAweme())) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onPageSelected, try showNormalExtend and getUnlockData, isBlackBoxNode:");
                C1134430fWA.LIZ.getClass();
                AtomicBoolean atomicBoolean2 = C1134430fWA.LJIIL;
                sb3.append(atomicBoolean2.get());
                sb3.append("，PlayletIncentiveUtils.canChangePendantWhenNewIAA():");
                sb3.append(C1134660fWX.LIZIZ());
                C779860Ubl.LIZ("PlayletIncentiveComponent", StringBuilderCache.release(sb3));
                if (C1134660fWX.LIZIZ() && atomicBoolean2.get()) {
                    C1134660fWX.LIZJ().storeLong("change_pandent_when_iaa", System.currentTimeMillis());
                    C779860Ubl.LIZ("PlayletIncentiveComponent", "onPageSelected, showNormalExtend and getUnlockData");
                    InterfaceC1132230fSc interfaceC1132230fSc2 = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
                    if (interfaceC1132230fSc2 != null) {
                        NormalizedExtendData normalizedExtendData2 = C1134710fWc.LIZ;
                        if (normalizedExtendData2 == null) {
                            normalizedExtendData2 = new NormalizedExtendData(new C1133130fU4(new C1132900fTh(C1134550fWM.LIZJ, null, null, null, null, false, null, null, 254), new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl("立即解锁", "#FFDB7F", false, null, 12.0f, null)), null, null, new C1126820fJt(null, Integer.valueOf(R.drawable.__res_0x7f084b76), "#FFC531", 11, 11, 25), 2, false, null, null, 230), 0, 0, 0, new View.OnClickListener() { // from class: X.04rG
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ViewEventTracker.onViewClick(view);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view);
                                    } else {
                                        OperateMonitor.onClick(view, ViewOnClickListenerC1269904rG.class.getName());
                                        LIZ(this, view);
                                    }
                                }

                                public static void LIZ(ViewOnClickListenerC1269904rG viewOnClickListenerC1269904rG, View view) {
                                    String simpleName;
                                    viewOnClickListenerC1269904rG.getClass();
                                    C1134710fWc.LIZ("titleAreaClick");
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb4 = new StringBuilder();
                                            sb4.append(System.currentTimeMillis());
                                            sb4.append(",2,");
                                            sb4.append(viewOnClickListenerC1269904rG.toString());
                                            sb4.append(',');
                                            if (view == null) {
                                                simpleName = null;
                                            } else {
                                                simpleName = view.getClass().getSimpleName();
                                            }
                                            sb4.append(simpleName);
                                            sb4.append(',');
                                            sb4.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb4.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla128.PlayletDataUtils$createUnlockData$1", "com_ss_android_ugc_pendant_base_playlet_incentive_PlayletDataUtils$createUnlockData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            }, new View.OnClickListener() { // from class: X.04rI
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ViewEventTracker.onViewClick(view);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view);
                                    } else {
                                        OperateMonitor.onClick(view, ViewOnClickListenerC1270104rI.class.getName());
                                        LIZ(this, view);
                                    }
                                }

                                public static void LIZ(ViewOnClickListenerC1270104rI viewOnClickListenerC1270104rI, View view) {
                                    String simpleName;
                                    viewOnClickListenerC1270104rI.getClass();
                                    C1134710fWc.LIZ("centerAreaClick");
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb4 = new StringBuilder();
                                            sb4.append(System.currentTimeMillis());
                                            sb4.append(",2,");
                                            sb4.append(viewOnClickListenerC1270104rI.toString());
                                            sb4.append(',');
                                            if (view == null) {
                                                simpleName = null;
                                            } else {
                                                simpleName = view.getClass().getSimpleName();
                                            }
                                            sb4.append(simpleName);
                                            sb4.append(',');
                                            sb4.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb4.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla128.PlayletDataUtils$createUnlockData$2", "com_ss_android_ugc_pendant_base_playlet_incentive_PlayletDataUtils$createUnlockData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            }, 124), "iaa_preview_limit_tip", 5000L, 800, null, C1134550fWM.LIZLLL, 16);
                            C1134710fWc.LIZ = normalizedExtendData2;
                        }
                        interfaceC1132230fSc2.LLLLZ(normalizedExtendData2, null);
                    }
                }
            }
        }
        InterfaceC1132130fSS interfaceC1132130fSS = (InterfaceC1132130fSS) GoldPendantService.INSTANCE.query(InterfaceC1132130fSS.class);
        if (interfaceC1132130fSS == null || (boolValueOf = Boolean.valueOf(interfaceC1132130fSS.LLIIIZ())) == null || Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            boolean z2 = C1134510fWI.LIZ;
            String id = LJLJI();
            Intrinsics.checkNotNullParameter(id, "id");
            float fFloatValue = 1.0f;
            if (C1134510fWI.LIZJ.contains(id)) {
                IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
                if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ2 = iPendantFactoryLJII.LIZIZ()) != null && (pendantPipelineConfig2 = iVideoPendantLIZIZ2.getPendantPipelineConfig()) != null && (interfaceC1129440fO72 = pendantPipelineConfig2.LIZJ) != null) {
                    C1134430fWA.LIZ.getClass();
                    C1132990fTq c1132990fTq = C1134430fWA.LIZLLL;
                    if (c1132990fTq != null && (listLIZIZ = c1132990fTq.LIZIZ()) != null) {
                        Iterator<T> it = listLIZIZ.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (Intrinsics.areEqual(((C778720UZv) next).LIZLLL(), FeedVVType.PLAYLET.getType())) {
                                obj = next;
                                break;
                            }
                        }
                        C778720UZv c778720UZv = (C778720UZv) obj;
                        if (c778720UZv != null && (fLIZIZ = c778720UZv.LIZIZ()) != null) {
                            fFloatValue = fLIZIZ.floatValue();
                        }
                    }
                    interfaceC1129440fO72.LJIIJ(fFloatValue, "default");
                    return;
                }
                return;
            }
            IPendantFactory iPendantFactoryLJII2 = PendantFactoryImpl.LJII();
            if (iPendantFactoryLJII2 == null || (iVideoPendantLIZIZ = iPendantFactoryLJII2.LIZIZ()) == null || (pendantPipelineConfig = iVideoPendantLIZIZ.getPendantPipelineConfig()) == null || (interfaceC1129440fO7 = pendantPipelineConfig.LIZJ) == null) {
                return;
            }
            interfaceC1129440fO7.LJIIJ(1.0f, "default");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void Hq(IFeedViewHolder feedViewHolder, int i) {
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        LJLL();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated eventype:");
        sb.append(getEventType());
        sb.append(",previousPage:");
        sb.append(this.a.getFeedParamP().getPreviousPage());
        C779860Ubl.LIZ("PlayletIncentiveComponent", StringBuilderCache.release(sb));
        EventBusWrapper.register(this);
        C779860Ubl.LIZJ("PlayletIncentiveComponent", "onViewCreated");
    }

    public final void LJLLI(FetchPendantEnter fetchPendantEnter, String str) {
        if (!PlayletIncentiveRoiAb.LIZ() && !PlayletIncentiveRoiHotAb.LIZ()) {
            LJL(fetchPendantEnter);
        } else if (!TextUtils.isEmpty(LJLIL())) {
            C779860Ubl.LIZJ("PlayletIncentiveComponent", "tryFetchPendantData, panyType is not empty");
            LJL(fetchPendantEnter);
        } else {
            C779860Ubl.LIZJ("PlayletIncentiveComponent", "tryFetchPendantData, panyType is empty and delay");
            this.k = Observable.timer(1000L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS101S1200000_19(this, fetchPendantEnter, str, 12), 228), new AConsumerS106S0100000_19((Function1) AFLambdaS356S0000000_4.get$arr$(662), 228));
        }
    }
}
