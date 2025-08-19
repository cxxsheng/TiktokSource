package com.ss.android.ugc.aweme.feed.component;

import X.C0IPE;
import X.C0IPI;
import X.C0XNU;
import X.C20092213cj;
import X.C851880XNf;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.bytedance.android.replay.ReplayCollector;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.component.ReplayFeedPlayComponent;
import com.ss.android.ugc.aweme.feed.component.ReplayVideoPlayCollector;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ReplayFeedPlayComponent extends AbsFeedComponent {
    public final SparseArray<C0IPE> j;
    public final Lazy k;
    public final C0IPI l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ReplayFeedPlayComponent";
    }

    public final String LJJZ() {
        String strCurrentShowTab;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() instanceof IMainActivity) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility == null || (strCurrentShowTab = topTabAbility.currentShowTab()) == null) {
                return "";
            }
            return strCurrentShowTab;
        }
        Activity currentActivity = appMonitor.getCurrentActivity();
        if (currentActivity != null) {
            return currentActivity.getClass().getSimpleName();
        }
        return "unknown";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        ReplayVideoPlayCollector collector = ReplayVideoPlayCollector.LIZJ;
        Intrinsics.checkNotNullParameter(collector, "collector");
        ConcurrentLinkedQueue<C0XNU> concurrentLinkedQueue = ReplayCollector.LIZ;
        collector.getClass();
        ReplayCollector.LIZIZ.remove(collector);
        C851880XNf.LIZIZ.remove(collector);
        C20092213cj.b.LJI(this.k.getValue());
        FragmentActivity nullableActivity = getNullableActivity();
        if (nullableActivity != null) {
            try {
                LocalBroadcastManager.getInstance(nullableActivity).unregisterReceiver(this.l);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.com3.ReplayFeedPlayComponent", "unr1bro1rec4", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0IPI] */
    public ReplayFeedPlayComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new SparseArray<>();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 327));
        this.l = new BroadcastReceiver() { // from class: X.0IPI
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Intent intent) {
                int intExtra;
                String action;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    if (intent != null) {
                        if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                    } else {
                        return;
                    }
                } else if (intent == null) {
                    return;
                }
                if (!TextUtils.isEmpty(intent.getAction()) && (intExtra = intent.getIntExtra("player_hash", -1)) != -1 && (action = intent.getAction()) != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode != -1620504154) {
                        if (iHashCode != -404776500) {
                            if (iHashCode == 1746758365 && action.equals("CrossTalkDetectPlayerStatusChangeNotification")) {
                                String stringExtra = intent.getStringExtra("player_type");
                                Intrinsics.checkNotNull(stringExtra);
                                if (stringExtra.length() != 0) {
                                    int intExtra2 = intent.getIntExtra("play_state", 0);
                                    ReplayFeedPlayComponent replayFeedPlayComponent = this.LIZ;
                                    synchronized (this) {
                                        C0IPE c0ipe = replayFeedPlayComponent.j.get(intExtra);
                                        if (intExtra2 == 1) {
                                            if (c0ipe == null) {
                                                C0IPE c0ipe2 = new C0IPE();
                                                c0ipe2.LIZIZ = intExtra;
                                                c0ipe2.LJIIIZ = replayFeedPlayComponent.LJJZ();
                                                replayFeedPlayComponent.j.put(intExtra, c0ipe2);
                                                ReplayVideoPlayCollector replayVideoPlayCollector = ReplayVideoPlayCollector.LIZJ;
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(stringExtra);
                                                sb.append("Playing");
                                                String strRelease = StringBuilderCache.release(sb);
                                                String[] strArr = {c0ipe2.LJIIIZ, String.valueOf(intExtra)};
                                                replayVideoPlayCollector.getClass();
                                                ReplayVideoPlayCollector.LJIILIIL(strRelease, strArr);
                                            }
                                        } else if (c0ipe != null) {
                                            C0IPE c0ipe3 = replayFeedPlayComponent.j.get(intExtra);
                                            if (c0ipe3 != null) {
                                                ReplayVideoPlayCollector replayVideoPlayCollector2 = ReplayVideoPlayCollector.LIZJ;
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append(stringExtra);
                                                sb2.append("Stop");
                                                String strRelease2 = StringBuilderCache.release(sb2);
                                                String[] strArr2 = {c0ipe3.LJIIIZ, String.valueOf(intExtra)};
                                                replayVideoPlayCollector2.getClass();
                                                ReplayVideoPlayCollector.LJIILIIL(strRelease2, strArr2);
                                            }
                                            replayFeedPlayComponent.j.remove(intExtra);
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (action.equals("com.bytedance.android.livesdk.player.monitor.ACTION_LIVE_PLAYER_PLAYING")) {
                            ReplayFeedPlayComponent replayFeedPlayComponent2 = this.LIZ;
                            synchronized (this) {
                                if (replayFeedPlayComponent2.j.get(intExtra) != null) {
                                    return;
                                }
                                C0IPE c0ipe4 = new C0IPE();
                                c0ipe4.LIZIZ = intExtra;
                                c0ipe4.LJIIIZ = replayFeedPlayComponent2.LJJZ();
                                replayFeedPlayComponent2.j.put(intExtra, c0ipe4);
                                ReplayVideoPlayCollector replayVideoPlayCollector3 = ReplayVideoPlayCollector.LIZJ;
                                String[] strArr3 = new String[2];
                                String str = c0ipe4.LJIIIZ;
                                if (str == null) {
                                    str = "";
                                }
                                strArr3[0] = str;
                                strArr3[1] = String.valueOf(intExtra);
                                replayVideoPlayCollector3.getClass();
                                ReplayVideoPlayCollector.LJIILIIL("LivePlaying", strArr3);
                                return;
                            }
                        }
                        return;
                    }
                    if (action.equals("com.bytedance.android.livesdk.player.monitor.ACTION_LIVE_PLAYER_STOP_OR_RELEASE")) {
                        ReplayFeedPlayComponent replayFeedPlayComponent3 = this.LIZ;
                        synchronized (this) {
                            C0IPE c0ipe5 = replayFeedPlayComponent3.j.get(intExtra);
                            if (c0ipe5 != null) {
                                ReplayVideoPlayCollector replayVideoPlayCollector4 = ReplayVideoPlayCollector.LIZJ;
                                String[] strArr4 = {c0ipe5.LJIIIZ, String.valueOf(intExtra)};
                                replayVideoPlayCollector4.getClass();
                                ReplayVideoPlayCollector.LJIILIIL("LiveStop", strArr4);
                            }
                            replayFeedPlayComponent3.j.remove(intExtra);
                        }
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C20092213cj.b.LJFF(this.k.getValue());
        C851880XNf.LIZ(ReplayVideoPlayCollector.LIZJ);
        FragmentActivity nullableActivity = getNullableActivity();
        if (nullableActivity != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("CrossTalkDetectPlayerStatusChangeNotification");
            intentFilter.addAction("com.bytedance.android.livesdk.player.monitor.ACTION_LIVE_PLAYER_PLAYING");
            intentFilter.addAction("com.bytedance.android.livesdk.player.monitor.ACTION_LIVE_PLAYER_STOP_OR_RELEASE");
            if (intentFilter.countActions() > 0) {
                LocalBroadcastManager.getInstance(nullableActivity).registerReceiver(this.l, intentFilter);
            }
        }
    }
}
