package com.ss.android.ugc.aweme.mute.mutecommon;

import X.C02JK;
import X.C2209211BRs;
import X.C2250091CvM;
import X.InterfaceC2250071CvK;
import android.app.Activity;
import android.media.AudioManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.player.SimAudioFocusManagerRequestProxyCall;
import com.ss.android.ugc.aweme.mute.api.IAudioFocusManageService;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteModeSpecialSceneManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS321S0300000_48;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes44.dex */
public final class AudioFocusUtils implements IAudioFocusManageService {
    public static final AudioFocusUtils LIZ = new AudioFocusUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(792));
    public static volatile Function0<? extends Object> LIZJ;

    @Override // com.ss.android.ugc.aweme.mute.api.IAudioFocusManageService
    public final void LIZJ(SimAudioFocusManagerRequestProxyCall simAudioFocusManagerRequestProxyCall) {
        LIZJ = simAudioFocusManagerRequestProxyCall;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IAudioFocusManageService
    public final boolean LIZIZ(InterfaceC2250071CvK interfaceC2250071CvK) {
        FragmentActivity fragmentActivity;
        VoiceSceneUtils voiceSceneUtils = VoiceSceneUtils.LIZ;
        C2250091CvM c2250091CvM = MuteModeSpecialSceneManager.LIZ;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        String simpleName = null;
        if (currentActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) currentActivity;
        } else {
            fragmentActivity = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activity is ");
        if (fragmentActivity != null) {
            simpleName = fragmentActivity.getClass().getSimpleName();
        }
        sb.append(simpleName);
        C02JK.LIZIZ(StringBuilderCache.release(sb), new String[]{"a_log"});
        if ((fragmentActivity == null || C2209211BRs.LIZ(fragmentActivity).f.LIZJ("NOTIFICATION") || C2209211BRs.LIZ(fragmentActivity).f.LIZJ("USER")) && (interfaceC2250071CvK == null || (interfaceC2250071CvK.LIZ() & 8) == 8)) {
            C02JK.LIZIZ("cannot request due to no voice", new String[]{"a_log"});
            return false;
        }
        MuteModeUtils muteModeUtils = MuteModeUtils.LIZ;
        if (MuteModeUtils.LJFF()) {
            C02JK.LIZIZ("cannot request due to mute mode", new String[]{"a_log"});
            return false;
        }
        C02JK.LIZIZ("can request normally", new String[]{"a_log"});
        return true;
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IAudioFocusManageService
    public final void LIZ(String msg, String[] channel) throws JSONException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(channel, "channel");
        C02JK.LIZ("AudioFocusMonitor", msg, channel);
    }

    public final int LIZLLL(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, InterfaceC2250071CvK interfaceC2250071CvK) {
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener2;
        AudioManager audioManager = (AudioManager) LIZIZ.getValue();
        Object obj = onAudioFocusChangeListener;
        if (audioManager != null) {
            if (onAudioFocusChangeListener == null) {
                obj = AFLambdaS346S0000000_48.get$arr$(420);
            }
            if (obj instanceof AudioManager.OnAudioFocusChangeListener) {
                onAudioFocusChangeListener2 = (AudioManager.OnAudioFocusChangeListener) obj;
            } else {
                onAudioFocusChangeListener2 = null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager, onAudioFocusChangeListener2);
        }
        return 1;
    }

    public final int LJ(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Integer num, Integer num2, InterfaceC2250071CvK interfaceC2250071CvK) {
        ALambdaS321S0300000_48 aLambdaS321S0300000_48 = new ALambdaS321S0300000_48(onAudioFocusChangeListener, num, num2, 13);
        if (LIZIZ(interfaceC2250071CvK)) {
            Integer num3 = (Integer) aLambdaS321S0300000_48.invoke();
            if (num3 == null) {
                return 1;
            }
            return num3.intValue();
        }
        LIZJ = new ALambdaS856S0100000_25(aLambdaS321S0300000_48, (Function0<Unit>) 241);
        return 1;
    }
}
