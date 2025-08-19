package com.ss.android.ugc.aweme.mute.mutecommon;

import X.C963740b4r;
import X.InterfaceC2250071CvK;
import X.InterfaceC2250081CvL;
import android.media.AudioManager;
import com.bytedance.android.live.player.api.LivePlayer;
import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.mutebusiness.settings.MuteModeKeepBackgroundMediaSetting;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MuteModeUtils implements InterfaceC2250081CvL {
    public static boolean LIZIZ;
    public static final MuteModeUtils LIZ = new MuteModeUtils();
    public static final C963740b4r LIZJ = new C963740b4r(Boolean.FALSE, new AtomicBoolean(false));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(507));

    public static boolean LJ() {
        C963740b4r c963740b4r = LIZJ;
        if (c963740b4r != null) {
            return Intrinsics.areEqual(c963740b4r.LIZ, Boolean.TRUE);
        }
        return false;
    }

    public static boolean LJFF() {
        C963740b4r c963740b4r = LIZJ;
        if (c963740b4r == null) {
            c963740b4r = new C963740b4r(Boolean.FALSE, new AtomicBoolean(false));
        }
        AtomicBoolean atomicBoolean = c963740b4r.LIZIZ;
        if (atomicBoolean == null || !atomicBoolean.get()) {
            return false;
        }
        return true;
    }

    public static void LJI() {
        Iterator it = ((CopyOnWriteArrayList) LIZLLL.getValue()).iterator();
        while (it.hasNext()) {
            ((IMuteModeChangeListener) it.next()).onMuteModeHearVoiceStatusChanged(!LJFF());
        }
    }

    public static void LJII() {
        Iterator it = ((CopyOnWriteArrayList) LIZLLL.getValue()).iterator();
        while (it.hasNext()) {
            ((IMuteModeChangeListener) it.next()).onMuteModeStatusChanged(LJ() ? 1 : 0);
        }
    }

    public static void LJIIIZ() {
        C963740b4r c963740b4r;
        AtomicBoolean atomicBoolean;
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener;
        if (LJ() && (c963740b4r = LIZJ) != null && (atomicBoolean = c963740b4r.LIZIZ) != null && atomicBoolean.compareAndSet(false, true)) {
            if (!LIZIZ) {
                TTVideoEngine.setIntValue(960, 1);
                LIZIZ = true;
            }
            TTVideoEngine.setIntValue(961, 1);
            LJI();
            if (((Boolean) MuteModeKeepBackgroundMediaSetting.LIZ.getValue()).booleanValue()) {
                LivePlayer.playerService().featureManager().LIZ(false);
                AudioFocusUtils audioFocusUtils = AudioFocusUtils.LIZ;
                AudioFocusUtils audioFocusUtils2 = AudioFocusUtils.LIZ;
                Function function = AFLambdaS346S0000000_48.get$arr$(400);
                if (function instanceof AudioManager.OnAudioFocusChangeListener) {
                    onAudioFocusChangeListener = (AudioManager.OnAudioFocusChangeListener) function;
                } else {
                    onAudioFocusChangeListener = null;
                }
                audioFocusUtils2.LIZLLL(onAudioFocusChangeListener, null);
            }
        }
    }

    @Override // X.InterfaceC2250081CvL
    public final void LIZJ(InterfaceC2250071CvK interfaceC2250071CvK) {
        if (!LJ()) {
            return;
        }
        if (LJFF()) {
            VoiceSceneUtils voiceSceneUtils = VoiceSceneUtils.LIZ;
            if (VoiceSceneUtils.LJ()) {
                LJIIIIZZ(interfaceC2250071CvK);
                return;
            }
            return;
        }
        VoiceSceneUtils voiceSceneUtils2 = VoiceSceneUtils.LIZ;
        if (VoiceSceneUtils.LJ()) {
            return;
        }
        LJIIIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f3  */
    /* JADX WARN: Type inference failed for: r0v33, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(X.InterfaceC2250071CvK r6) {
        /*
            X.0b4r r0 = com.ss.android.ugc.aweme.mute.mutecommon.MuteModeUtils.LIZJ
            r5 = 1
            r1 = 0
            if (r0 == 0) goto L60
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.LIZIZ
            if (r0 == 0) goto L60
            boolean r0 = r0.compareAndSet(r5, r1)
            if (r0 != r5) goto L60
            boolean r0 = com.ss.android.ugc.aweme.mute.mutecommon.MuteModeUtils.LIZIZ
            if (r0 != 0) goto L1b
            r0 = 960(0x3c0, float:1.345E-42)
            com.ss.ttvideoengine.TTVideoEngine.setIntValue(r0, r5)
            com.ss.android.ugc.aweme.mute.mutecommon.MuteModeUtils.LIZIZ = r5
        L1b:
            r0 = 961(0x3c1, float:1.347E-42)
            com.ss.ttvideoengine.TTVideoEngine.setIntValue(r0, r1)
            LJI()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.mute.mutebusiness.settings.MuteModeKeepBackgroundMediaSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.mute.mutecommon.VoiceSceneUtils r0 = com.ss.android.ugc.aweme.mute.mutecommon.VoiceSceneUtils.LIZ
            java.util.List r1 = com.ss.android.ugc.aweme.mute.mutecommon.VoiceSceneUtils.LIZJ()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L61
            java.util.Iterator r1 = r1.iterator()
        L43:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L61
            java.lang.Object r0 = r1.next()
            X.1CvK r0 = (X.InterfaceC2250071CvK) r0
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L43
        L55:
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService r0 = com.bytedance.android.live.player.api.LivePlayer.playerService()
            X.0ZTp r0 = r0.featureManager()
            r0.LIZ(r5)
        L60:
            return
        L61:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteModeSpecialSceneManager.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = (com.ss.android.ugc.aweme.live.ILiveOuterService) r0
            if (r0 == 0) goto Lf3
            r0.LLJJJIL()
            java.util.HashMap<java.lang.Long, java.lang.Long> r0 = X.C0UY3.LIZ
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lf3
            boolean r0 = X.C160700ck.LIZ
            if (r0 != 0) goto Lf3
            r3 = 1
        L7d:
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto La3
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteModeSpecialSceneManager.LIZJ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.classroom.service_api.api.IClassroomOuterService r0 = (com.bytedance.classroom.service_api.api.IClassroomOuterService) r0
            if (r0 == 0) goto Lf1
            boolean r0 = r0.isInClassroomPage()
        L9d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.value = r0
        La3:
            com.ss.aweme.paas.CallResult r0 = r2.getCallResult()
            T r0 = r0.value
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r3 != 0) goto L55
            if (r0 != 0) goto L55
            com.ss.android.ugc.aweme.mute.mutecommon.AudioFocusUtils r0 = com.ss.android.ugc.aweme.mute.mutecommon.AudioFocusUtils.LIZ
            boolean r0 = r0.LIZIZ(r6)
            if (r0 == 0) goto L55
            kotlin.jvm.functions.Function0<? extends java.lang.Object> r2 = com.ss.android.ugc.aweme.mute.mutecommon.AudioFocusUtils.LIZJ
            if (r2 == 0) goto Ld0
            java.lang.String r1 = "use last request to request"
            java.lang.String r0 = "a_log"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            X.C02JK.LIZIZ(r1, r0)
            java.lang.Object r0 = r2.invoke()
            if (r0 != 0) goto L55
        Ld0:
            com.ss.android.ugc.aweme.mute.mutecommon.AudioFocusUtils r4 = com.ss.android.ugc.aweme.mute.mutecommon.AudioFocusUtils.LIZ
            r0 = 401(0x191, float:5.62E-43)
            kotlin.jvm.internal.AFLambdaS346S0000000_48 r3 = kotlin.jvm.internal.AFLambdaS346S0000000_48.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS346S0000000_48 r3 = (kotlin.jvm.internal.AFLambdaS346S0000000_48) r3
            boolean r0 = r3 instanceof android.media.AudioManager.OnAudioFocusChangeListener
            r2 = 0
            if (r0 == 0) goto Lef
            android.media.AudioManager$OnAudioFocusChangeListener r3 = (android.media.AudioManager.OnAudioFocusChangeListener) r3
        Le1:
            r0 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r4.LJ(r3, r1, r0, r2)
            goto L55
        Lef:
            r3 = r2
            goto Le1
        Lf1:
            r0 = 0
            goto L9d
        Lf3:
            r3 = 0
            goto L7d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mute.mutecommon.MuteModeUtils.LJIIIIZZ(X.1CvK):void");
    }
}
