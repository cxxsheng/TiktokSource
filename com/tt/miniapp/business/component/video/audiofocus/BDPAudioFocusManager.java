package com.tt.miniapp.business.component.video.audiofocus;

import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BDPAudioFocusManager {
    public static final Companion Companion = new Companion();
    public static final Lazy<BDPAudioFocusManager> instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS333S0000000_35.get$arr$(262));
    public AudioManager.OnAudioFocusChangeListener mAudioFocusListener;
    public final ConcurrentLinkedDeque<BDPAudioFocusRequest> mAudioFocusRequests = new ConcurrentLinkedDeque<>();
    public BDPAudioFocusRequest.FocusType mAudioFocusState = BDPAudioFocusRequest.FocusType.FOCUS_NONE;
    public AudioManager mAudioManager;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BDPAudioFocusRequest.FocusType.values().length];
            try {
                iArr[BDPAudioFocusRequest.FocusType.GAIN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.bu.com3.vi.aud53.BDPAudioFocusManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[BDPAudioFocusRequest.FocusType.GAIN_TRANSIENT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.bu.com3.vi.aud53.BDPAudioFocusManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[BDPAudioFocusRequest.FocusType.GAIN_TRANSIENT_MAY_DUCK.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.bu.com3.vi.aud53.BDPAudioFocusManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[BDPAudioFocusRequest.FocusType.GAIN_TRANSIENT_EXCLUSIVE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.bu.com3.vi.aud53.BDPAudioFocusManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* loaded from: classes4.dex */
    public static final class Companion {
        public final BDPAudioFocusManager getInstance() {
            return BDPAudioFocusManager.instance$delegate.getValue();
        }
    }

    private final boolean audioFocusRequestsHasSelfOnly() {
        Iterator<BDPAudioFocusRequest> it = this.mAudioFocusRequests.iterator();
        while (it.hasNext()) {
            if (it.next().getShareMode() == BDPAudioFocusRequest.ShareMode.SELF_ONLY) {
                return true;
            }
        }
        return false;
    }

    private final void abandonAudioFocusInner(BdpAppContext bdpAppContext) {
        initAudioManager(bdpAppContext);
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager, this.mAudioFocusListener);
        }
        synchronized (this.mAudioFocusRequests) {
            this.mAudioFocusState = BDPAudioFocusRequest.FocusType.FOCUS_NONE;
        }
    }

    private final BDPAudioFocusRequest.FocusType gainToLoss(BDPAudioFocusRequest.FocusType focusType) {
        int i = WhenMappings.$EnumSwitchMapping$0[focusType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return BDPAudioFocusRequest.FocusType.FOCUS_NONE;
                    }
                } else {
                    return BDPAudioFocusRequest.FocusType.FOCUS_LOSS_TRANSIENT_CAN_DUCK;
                }
            }
            return BDPAudioFocusRequest.FocusType.LOSS_TRANSIENT;
        }
        return BDPAudioFocusRequest.FocusType.LOSS;
    }

    private final void initAudioManager(BdpAppContext bdpAppContext) {
        if (this.mAudioManager != null) {
            return;
        }
        Object systemService = bdpAppContext.getApplicationContext().getSystemService("audio");
        if (systemService instanceof AudioManager) {
            this.mAudioManager = (AudioManager) systemService;
        }
    }

    private final boolean isGainFocus(BDPAudioFocusRequest.FocusType focusType) {
        int i = WhenMappings.$EnumSwitchMapping$0[focusType.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return true;
        }
        return false;
    }

    public final void release(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        abandonAudioFocusInner(context);
        this.mAudioFocusRequests.clear();
        this.mAudioManager = null;
        this.mAudioFocusListener = null;
    }

    public final void abandonAudioFocus(BdpAppContext context, BDPAudioFocusRequest request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        this.mAudioFocusRequests.remove(request);
        if (request.getShareMode() == BDPAudioFocusRequest.ShareMode.SELF_ONLY) {
            Iterator<BDPAudioFocusRequest> it = this.mAudioFocusRequests.iterator();
            while (it.hasNext()) {
                it.next().getListener().onAudioFocusChanged(BDPAudioFocusRequest.FocusType.GAIN.getValue());
            }
        }
        if (this.mAudioFocusRequests.size() == 0) {
            abandonAudioFocusInner(context);
        }
    }

    public final BDPAudioFocusRequest.Result requestAudioFocus(BdpAppContext context, BDPAudioFocusRequest request) {
        int iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).pauseFeedPlayerAndCancelPlayTiming();
        if (request.getShareMode() == BDPAudioFocusRequest.ShareMode.SELF_ONLY || audioFocusRequestsHasSelfOnly()) {
            Iterator<BDPAudioFocusRequest> it = this.mAudioFocusRequests.iterator();
            while (it.hasNext()) {
                it.next().getListener().onAudioFocusChanged(gainToLoss(request.getRequestFocusType()).getValue());
            }
        }
        if (!this.mAudioFocusRequests.contains(request)) {
            this.mAudioFocusRequests.offer(request);
        }
        if (isGainFocus(this.mAudioFocusState)) {
            return BDPAudioFocusRequest.Result.FOCUS_REQUEST_GRANTED;
        }
        initAudioManager(context);
        if (this.mAudioManager == null) {
            return BDPAudioFocusRequest.Result.FOCUS_REQUEST_FAILED;
        }
        if (this.mAudioFocusListener == null) {
            this.mAudioFocusListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.tt.miniapp.business.component.video.audiofocus.BDPAudioFocusManager.requestAudioFocus.1
                public AsyncContext _async_context;

                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        com_tt_miniapp_business_component_video_audiofocus_BDPAudioFocusManager$requestAudioFocus$1_fork_by_transmit_onAudioFocusChange(i);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public final void com_tt_miniapp_business_component_video_audiofocus_BDPAudioFocusManager$requestAudioFocus$1_fork_by_transmit_onAudioFocusChange(int i) {
                    BDPAudioFocusManager bDPAudioFocusManager = BDPAudioFocusManager.this;
                    synchronized (bDPAudioFocusManager.mAudioFocusRequests) {
                        bDPAudioFocusManager.mAudioFocusState = BDPAudioFocusRequest.Companion.convertToFocusType(i);
                        Iterator<BDPAudioFocusRequest> it2 = bDPAudioFocusManager.mAudioFocusRequests.iterator();
                        while (it2.hasNext()) {
                            it2.next().getListener().onAudioFocusChanged(bDPAudioFocusManager.mAudioFocusState.getValue());
                        }
                    }
                }
            };
        }
        try {
            AudioManager audioManager = this.mAudioManager;
            Intrinsics.checkNotNull(audioManager);
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.mAudioFocusListener;
            BDPAudioFocusRequest.Companion companion = BDPAudioFocusRequest.Companion;
            iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, onAudioFocusChangeListener, companion.convertToSystemUsage(request.getUsage()), companion.convertToSystemGainType(request.getRequestFocusType()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.bu.com3.vi.aud53.BDPAudioFocusManager", "reaufoc", "java/lang/Throwable", ProfileManager.VERSION);
            iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus = 0;
        }
        return BDPAudioFocusRequest.Companion.convertToRequestResult(iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus);
    }
}
