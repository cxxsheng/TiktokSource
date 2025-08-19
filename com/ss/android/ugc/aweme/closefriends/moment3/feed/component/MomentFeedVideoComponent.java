package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.C1400630mRW;
import X.C1402880mV9;
import X.C437640Gz9;
import X.C437650GzA;
import X.C983003m5;
import X.InterfaceC1400690mRc;
import X.InterfaceC1400710mRe;
import X.InterfaceC1400720mRf;
import X.InterfaceC1659530tB6;
import X.InterfaceC437660GzB;
import Y.AObjectS64S0110000_29;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.viewmodel.MomentFeedVideoStateViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentFeedVideoComponent extends MomentBaseFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MomentFeedVideoComponent";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentFeedVideoComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean rq(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LJJZ() instanceof InterfaceC1400710mRe) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Gz9] */
    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent
    public final void LJL(LifecycleOwner lifecycleOwner) {
        C983003m5<Boolean> c983003m5;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        MomentFeedVideoStateViewModel momentFeedVideoStateViewModelLJI = LJIIIIZZ().LJI();
        if (momentFeedVideoStateViewModelLJI != null) {
            momentFeedVideoStateViewModelLJI.If1(MuteModeService.LIZIZ.LJII());
        }
        Context context = getContext();
        if (context != null) {
            try {
                if (C437650GzA.LIZ == null) {
                    C437650GzA.LIZ = new BroadcastReceiver() { // from class: X.0Gz9
                        public AsyncContext _async_context;

                        @Override // android.content.BroadcastReceiver
                        public final void onReceive(Context context2, Intent intent) {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                LIZ(context2, intent);
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }

                        public static void LIZ(Context context2, Intent intent) {
                            Integer numValueOf;
                            String action;
                            AudioManager audioManager;
                            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                            LocationManagerLancet.dealWithLocationEnableChanged(intent);
                            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                PlayerJatoHelper.onReceiverReceive();
                            }
                            int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = -1;
                            Object systemService = null;
                            if (intent != null) {
                                numValueOf = Integer.valueOf(intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1));
                                action = intent.getAction();
                            } else {
                                numValueOf = null;
                                action = null;
                            }
                            if (Intrinsics.areEqual(action, "android.media.VOLUME_CHANGED_ACTION") && numValueOf != null && numValueOf.intValue() == 3) {
                                if (context2 != null) {
                                    systemService = context2.getSystemService("audio");
                                }
                                if ((systemService instanceof AudioManager) && (audioManager = (AudioManager) systemService) != null) {
                                    iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3);
                                }
                                InterfaceC437660GzB interfaceC437660GzB = C437650GzA.LIZIZ;
                                if (interfaceC437660GzB != null) {
                                    interfaceC437660GzB.LIZ(iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume);
                                }
                            }
                        }
                    };
                }
                C437640Gz9 c437640Gz9 = C437650GzA.LIZ;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, c437640Gz9, intentFilter);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.vi.mom17", "regrec4", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        ((ArrayList) this.l).add(new ALambdaS841S0100000_10(this, 112));
        C437650GzA.LIZIZ = new InterfaceC437660GzB() { // from class: X.0mRi
            @Override // X.InterfaceC437660GzB
            public final void LIZ(int i) {
                C1402880mV9 c1402880mV9LJJLI;
                C982903m4<InterfaceC1400690mRc> c982903m4Ek0;
                InterfaceC1400690mRc value;
                MomentFeedVideoStateViewModel momentFeedVideoStateViewModelLJI2;
                if (this.LIZ.LJIILIIL().d41().getValue() == MomentPageFloorFloorType.FEED && (c1402880mV9LJJLI = this.LIZ.LJJLI()) != null && (c982903m4Ek0 = c1402880mV9LJJLI.Ek0()) != null && (value = c982903m4Ek0.getValue()) != null && (value instanceof InterfaceC1400710mRe) && (momentFeedVideoStateViewModelLJI2 = this.LIZ.LJIIIIZZ().LJI()) != null) {
                    momentFeedVideoStateViewModelLJI2.Yk1();
                }
            }
        };
        C1400630mRW c1400630mRWLJII = LJIIIIZZ().LJII();
        if (c1400630mRWLJII != null && (c983003m5 = c1400630mRWLJII.a) != null) {
            c983003m5.observe(lifecycleOwner(), new AObjectS64S0110000_29(this, 1));
        }
        LJIILIIL().d41().observe(lifecycleOwner(), new AObjectS64S0110000_29(this, 2));
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean checkCanPlay(Aweme aweme, int i) {
        C1402880mV9 c1402880mV9LJJLI;
        InterfaceC1400690mRc interfaceC1400690mRcYk1;
        if (aweme == null || (c1402880mV9LJJLI = LJJLI()) == null || (interfaceC1400690mRcYk1 = c1402880mV9LJJLI.Yk1(aweme)) == null || !(interfaceC1400690mRcYk1 instanceof InterfaceC1400720mRf)) {
            return false;
        }
        return true;
    }
}
