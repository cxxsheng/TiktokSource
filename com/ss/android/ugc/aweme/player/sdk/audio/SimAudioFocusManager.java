package com.ss.android.ugc.aweme.player.sdk.audio;

import X.C0W6Y;
import X.C20100413e3;
import X.C20122713he;
import X.C20167013on;
import X.C20167113oo;
import X.C20167313oq;
import X.HandlerC20166913om;
import X.InterfaceC20167513os;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.player.SimAudioFocusManagerRequestProxyCall;
import com.ss.android.ugc.aweme.mute.api.AudioFocusManageBugfixSwitchSettings;
import com.ss.android.ugc.aweme.mute.api.IAudioFocusManageService;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.AudioFocusManageServiceImpl;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.audio.SimAudioFocusManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.utils.ThreadUtil;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SimAudioFocusManager implements C0W6Y {
    public static final Lazy<SimAudioFocusManager> LJIIJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS338S0000000_40.get$arr$(752));
    public HandlerC20166913om LIZ;
    public boolean LIZIZ;
    public volatile boolean LIZJ;
    public AudioManager LIZLLL;
    public C20122713he LJ;
    public final C20167313oq LJFF = C20167313oq.a;
    public final WeakHashMap<Object, C20167013on> LJI = new WeakHashMap<>();
    public final WeakHashMap<Object, C20167013on> LJII = new WeakHashMap<>();
    public final LinkedList<C20167013on> LJIIIIZZ = new LinkedList<>();
    public final WeakHashMap<Object, Integer> LJIIIZ = new WeakHashMap<>();

    public final void LJFF() {
        if (this.LIZ == null) {
            final Looper looper = ThreadUtil.getHandlerThread("SimAudioFocusManager").getLooper();
            TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.13om
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LJI(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public final void LJI(Message msg) {
                    WeakReference weakReference;
                    boolean z;
                    int i;
                    int iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus;
                    int iIntValue;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    int i2 = msg.what;
                    int iIntValue2 = 1;
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5 || Intrinsics.areEqual(msg.obj, this.r.LJ)) {
                                        return;
                                    }
                                    if (Intrinsics.areEqual(msg.obj, this.r.LJFF) && PlayerSettingCenter.INSTANCE.getPlayerkitAudioFocusCompeteFix()) {
                                        Integer num = this.r.LJIIIZ.get(msg.obj);
                                        if (num == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = num.intValue() - 1;
                                        }
                                        this.r.LJIIIZ.put(msg.obj, Integer.valueOf(iIntValue));
                                        Integer num2 = this.r.LJIIIZ.get(msg.obj);
                                        Intrinsics.checkNotNull(num2);
                                        if (num2.intValue() <= 0) {
                                            this.r.LJIIIZ.remove(msg.obj);
                                            return;
                                        }
                                        return;
                                    }
                                    this.r.LJIIIZ.remove(msg.obj);
                                    return;
                                }
                                if (Intrinsics.areEqual(msg.obj, this.r.LJ)) {
                                    return;
                                }
                                if (Intrinsics.areEqual(msg.obj, this.r.LJFF) && PlayerSettingCenter.INSTANCE.getPlayerkitAudioFocusCompeteFix()) {
                                    Integer num3 = this.r.LJIIIZ.get(msg.obj);
                                    if (num3 != null) {
                                        iIntValue2 = 1 + num3.intValue();
                                    }
                                    this.r.LJIIIZ.put(msg.obj, Integer.valueOf(iIntValue2));
                                    return;
                                }
                                this.r.LJIIIZ.put(msg.obj, 1);
                                return;
                            }
                            SimAudioFocusManager simAudioFocusManager = this.r;
                            Object obj = msg.obj;
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                            simAudioFocusManager.LJII(((Boolean) obj).booleanValue());
                            return;
                        }
                        SimAudioFocusManager simAudioFocusManager2 = this.r;
                        simAudioFocusManager2.getClass();
                        Object obj2 = msg.obj;
                        if (obj2 instanceof C20167113oo) {
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.sdk.audio.SimAudioFocusManager.AudioFocusMsg");
                            C20167113oo c20167113oo = (C20167113oo) obj2;
                            simAudioFocusManager2.LJIIIIZZ();
                            if (simAudioFocusManager2.LIZLLL != null) {
                                simAudioFocusManager2.LJIILL();
                                if (simAudioFocusManager2.LJI.containsKey(c20167113oo.LIZIZ) || simAudioFocusManager2.LJII.containsKey(c20167113oo.LIZIZ) || SimAudioFocusManager.LJIIJ(simAudioFocusManager2.LJIIIIZZ, c20167113oo.LIZIZ)) {
                                    simAudioFocusManager2.LJI.remove(c20167113oo.LIZIZ);
                                    simAudioFocusManager2.LJII.remove(c20167113oo.LIZIZ);
                                    SimAudioFocusManager.LJIIJJI(simAudioFocusManager2.LJIIIIZZ, c20167113oo.LIZIZ);
                                    if (simAudioFocusManager2.LJI.isEmpty() && simAudioFocusManager2.LJII.isEmpty() && simAudioFocusManager2.LJIIIIZZ.isEmpty()) {
                                        try {
                                            AudioManager audioManager = simAudioFocusManager2.LIZLLL;
                                            Intrinsics.checkNotNull(audioManager);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager, simAudioFocusManager2.LJ);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.sd.au.sim18", "abaaufocint1", "java/lang/Throwable", ProfileManager.VERSION);
                                        }
                                        simAudioFocusManager2.LIZIZ = false;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    SimAudioFocusManager simAudioFocusManager3 = this.r;
                    simAudioFocusManager3.getClass();
                    Object obj3 = msg.obj;
                    if (obj3 instanceof C20167113oo) {
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.sdk.audio.SimAudioFocusManager.AudioFocusMsg");
                        C20167113oo c20167113oo2 = (C20167113oo) obj3;
                        simAudioFocusManager3.LJIIIIZZ();
                        if (simAudioFocusManager3.LIZLLL != null) {
                            simAudioFocusManager3.LJIILL();
                            if (!simAudioFocusManager3.LJI.containsKey(c20167113oo2.LIZIZ)) {
                                simAudioFocusManager3.LJII.putAll(simAudioFocusManager3.LJI);
                            }
                            simAudioFocusManager3.LJI.clear();
                            WeakHashMap<Object, C20167013on> weakHashMap = simAudioFocusManager3.LJI;
                            Object obj4 = c20167113oo2.LIZIZ;
                            int i3 = c20167113oo2.LIZ;
                            WeakReference weakReference2 = new WeakReference(c20167113oo2.LIZIZ);
                            InterfaceC20167513os interfaceC20167513os = c20167113oo2.LIZJ;
                            WeakReference weakReference3 = null;
                            if (interfaceC20167513os != null) {
                                weakReference = new WeakReference(interfaceC20167513os);
                            } else {
                                weakReference = null;
                            }
                            Handler handler = c20167113oo2.LIZLLL;
                            if (handler != null) {
                                weakReference3 = new WeakReference(handler);
                            }
                            weakHashMap.put(obj4, new C20167013on(i3, weakReference2, weakReference, weakReference3));
                            if (!simAudioFocusManager3.LIZIZ) {
                                try {
                                    AudioManager audioManager2 = simAudioFocusManager3.LIZLLL;
                                    Intrinsics.checkNotNull(audioManager2);
                                    C20122713he c20122713he = simAudioFocusManager3.LJ;
                                    if (PlayerSettingCenter.isRequestAudioFocusTransient().booleanValue()) {
                                        i = 2;
                                    } else {
                                        i = 1;
                                    }
                                    iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager2, c20122713he, 3, i);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pl.sd.au.sim18", "reaufocint1", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                if (iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus == 1 || iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus == 2 || iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus == 3 || iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus == 4) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                simAudioFocusManager3.LIZIZ = z;
                            }
                            simAudioFocusManager3.LJII(simAudioFocusManager3.LIZIZ);
                        }
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "SimAudioFocusManager_checkStart");
            this.LIZ = (HandlerC20166913om) transmitHandler;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.13he] */
    public final void LJIIIIZZ() {
        if (this.LIZLLL == null) {
            try {
                Object systemService = Config.getInstance().context().getApplicationContext().getSystemService("audio");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                this.LIZLLL = (AudioManager) systemService;
                this.LJ = new AudioManager.OnAudioFocusChangeListener() { // from class: X.13he
                    public AsyncContext _async_context;

                    @Override // android.media.AudioManager.OnAudioFocusChangeListener
                    public final void onAudioFocusChange(int i) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 3;
                            boolean z = true;
                            if (i != 1 && i != 2 && i != 3 && i != 4) {
                                z = false;
                            }
                            messageObtain.obj = Boolean.valueOf(z);
                            HandlerC20166913om handlerC20166913om = this.a.LIZ;
                            Intrinsics.checkNotNull(handlerC20166913om);
                            handlerC20166913om.sendMessage(messageObtain);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }
                };
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.sd.au.sim18", "ensauman", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final void LJIILL() {
        LJIILJJIL(this.LJI);
        LJIILJJIL(this.LJII);
        LinkedList<C20167013on> linkedList = this.LJIIIIZZ;
        int i = 0;
        while (i < linkedList.size()) {
            if (linkedList.get(i).LIZIZ.get() == null) {
                Intrinsics.checkNotNull(linkedList.remove(i));
            } else {
                i++;
            }
        }
    }

    public static void LJIILJJIL(WeakHashMap weakHashMap) {
        Iterator it = weakHashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((Map.Entry) it.next()).getValue() == null) {
                it.remove();
            }
        }
    }

    public static C20167113oo LJ(C20167013on c20167013on) {
        Object obj;
        InterfaceC20167513os interfaceC20167513os;
        Handler handler = null;
        if (c20167013on == null || (obj = c20167013on.LIZIZ.get()) == null) {
            return null;
        }
        int i = c20167013on.LIZ;
        WeakReference<InterfaceC20167513os> weakReference = c20167013on.LIZJ;
        if (weakReference != null) {
            interfaceC20167513os = weakReference.get();
        } else {
            interfaceC20167513os = null;
        }
        WeakReference<Handler> weakReference2 = c20167013on.LIZLLL;
        if (weakReference2 != null) {
            handler = weakReference2.get();
        }
        return new C20167113oo(i, obj, interfaceC20167513os, handler);
    }

    public static String LJIIIZ(String str) {
        StackTraceElement[] stackTrace = new RuntimeException("SimAudioFocusManager").getStackTrace();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" ");
        Iterator it = ArrayIteratorKt.iterator(stackTrace);
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append("\n\t");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LJIIL(Object obj) {
        for (Map.Entry<Object, C20167013on> entry : this.LJII.entrySet()) {
            C20167113oo c20167113ooLJ = LJ(entry.getValue());
            if (c20167113ooLJ != null) {
                this.LJIIIIZZ.add(entry.getValue());
                LJIILIIL(false, c20167113ooLJ, obj);
            }
        }
        this.LJII.clear();
    }

    public final void LJII(boolean z) {
        this.LIZIZ = z;
        if (z) {
            this.LJIIIZ.clear();
        }
        if (this.LIZIZ) {
            if (!this.LJI.isEmpty()) {
                for (Map.Entry<Object, C20167013on> entry : this.LJI.entrySet()) {
                    if (!this.LJII.containsKey(entry.getKey())) {
                        LinkedList<C20167013on> linkedList = this.LJIIIIZZ;
                        Object key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                        if (LJIIJ(linkedList, key)) {
                            LinkedList<C20167013on> linkedList2 = this.LJIIIIZZ;
                            Object key2 = entry.getKey();
                            Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                            LJIIJJI(linkedList2, key2);
                        }
                    }
                    C20167113oo c20167113ooLJ = LJ(entry.getValue());
                    if (c20167113ooLJ != null) {
                        this.LJII.remove(entry.getKey());
                        Object key3 = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key3, "<get-key>(...)");
                        LJIIL(key3);
                        this.LJII.put(entry.getKey(), entry.getValue());
                        Object key4 = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key4, "<get-key>(...)");
                        LJIILIIL(true, c20167113ooLJ, key4);
                    }
                }
                this.LJI.clear();
            } else if (!this.LJIIIIZZ.isEmpty()) {
                C20167013on last = this.LJIIIIZZ.getLast();
                Intrinsics.checkNotNullExpressionValue(last, "getLast(...)");
                C20167013on c20167013on = last;
                C20167113oo c20167113ooLJ2 = LJ(c20167013on);
                if (c20167113ooLJ2 != null) {
                    LJIIJJI(this.LJIIIIZZ, c20167113ooLJ2.LIZIZ);
                    this.LJII.put(c20167113ooLJ2.LIZIZ, c20167013on);
                    LJIILIIL(true, c20167113ooLJ2, c20167113ooLJ2.LIZIZ);
                }
            }
        } else {
            Object obj = new Object();
            for (Map.Entry<Object, C20167013on> entry2 : this.LJI.entrySet()) {
                if (!this.LJII.containsKey(entry2.getKey())) {
                    LinkedList<C20167013on> linkedList3 = this.LJIIIIZZ;
                    Object key5 = entry2.getKey();
                    Intrinsics.checkNotNullExpressionValue(key5, "<get-key>(...)");
                    if (LJIIJ(linkedList3, key5)) {
                        C20167113oo c20167113ooLJ3 = LJ(entry2.getValue());
                        if (c20167113ooLJ3 != null) {
                            LJIILIIL(false, c20167113ooLJ3, obj);
                        }
                    } else {
                        C20167113oo c20167113ooLJ4 = LJ(entry2.getValue());
                        if (c20167113ooLJ4 != null) {
                            this.LJIIIIZZ.add(entry2.getValue());
                            LJIILIIL(false, c20167113ooLJ4, obj);
                        }
                    }
                }
            }
            this.LJI.clear();
            LJIIL(obj);
        }
        Iterator<C20167013on> it = this.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public static boolean LJIIJ(LinkedList linkedList, Object obj) {
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((C20167013on) it.next()).LIZIZ.get(), obj)) {
                return true;
            }
        }
        return false;
    }

    public static void LJIIJJI(LinkedList linkedList, Object obj) {
        int i = 0;
        while (i < linkedList.size()) {
            Object obj2 = ((C20167013on) linkedList.get(i)).LIZIZ.get();
            if (obj2 != null && !Intrinsics.areEqual(obj2, obj)) {
                i++;
            } else {
                Intrinsics.checkNotNull(linkedList.remove(i));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0W6Y
    public final void LIZ(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, AudioFocusRequest audioFocusRequest) {
        if (PlayerLog.LIZ) {
            PlayerLog.LIZIZ("AudioFocus", LJIIIZ("requestAudioFocus"));
        }
        if (!this.LIZJ) {
            return;
        }
        if (!PlayerSettingCenter.INSTANCE.getPlayerkitAudioFocusCompeteFix() && onAudioFocusChangeListener == null && audioFocusRequest == 0) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 4;
        if (onAudioFocusChangeListener == null) {
            if (audioFocusRequest == 0) {
                onAudioFocusChangeListener = this.LJFF;
            } else {
                onAudioFocusChangeListener = audioFocusRequest;
            }
        }
        messageObtain.obj = onAudioFocusChangeListener;
        HandlerC20166913om handlerC20166913om = this.LIZ;
        Intrinsics.checkNotNull(handlerC20166913om);
        handlerC20166913om.sendMessage(messageObtain);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0W6Y
    public final void LIZJ(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, AudioFocusRequest audioFocusRequest) {
        if (PlayerLog.LIZ) {
            PlayerLog.LIZIZ("AudioFocus", LJIIIZ("abandonAudioFocus"));
        }
        if (!this.LIZJ) {
            return;
        }
        if (!PlayerSettingCenter.INSTANCE.getPlayerkitAudioFocusCompeteFix() && onAudioFocusChangeListener == null && audioFocusRequest == 0) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 5;
        if (onAudioFocusChangeListener == null) {
            if (audioFocusRequest == 0) {
                onAudioFocusChangeListener = this.LJFF;
            } else {
                onAudioFocusChangeListener = audioFocusRequest;
            }
        }
        messageObtain.obj = onAudioFocusChangeListener;
        HandlerC20166913om handlerC20166913om = this.LIZ;
        Intrinsics.checkNotNull(handlerC20166913om);
        handlerC20166913om.sendMessage(messageObtain);
    }

    @Override // X.C0W6Y
    public final void LIZIZ(Object obj, InterfaceC20167513os interfaceC20167513os, Handler handler) {
        List listLIZ = AudioFocusManageBugfixSwitchSettings.LIZ();
        if (listLIZ != null && listLIZ.contains("sim_player")) {
            LJI(obj, interfaceC20167513os, handler);
            return;
        }
        IAudioFocusManageService iAudioFocusManageServiceLIZLLL = AudioFocusManageServiceImpl.LIZLLL();
        if (MuteModeService.LIZIZ.LJIJJLI() && !iAudioFocusManageServiceLIZLLL.LIZIZ(null)) {
            iAudioFocusManageServiceLIZLLL.LIZJ(new SimAudioFocusManagerRequestProxyCall(obj, interfaceC20167513os, handler));
            iAudioFocusManageServiceLIZLLL.LIZ("SimAudioFocusManager cannot request audio focus called by one business", new String[]{"a_log"});
        } else {
            LJI(obj, interfaceC20167513os, handler);
        }
    }

    @Override // X.C0W6Y
    public final void LIZLLL(int i, int i2, int i3) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setStreamVolume streamType ");
            sb.append(i);
            sb.append(" index ");
            sb.append(i2);
            sb.append(" flags ");
            sb.append(i3);
            PlayerLog.LIZIZ("setStreamVolume", LJIIIZ(StringBuilderCache.release(sb)));
        }
    }

    public final void LJI(Object key, InterfaceC20167513os interfaceC20167513os, Handler handler) {
        Intrinsics.checkNotNullParameter(key, "key");
        LJFF();
        this.LIZJ = true;
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = new C20167113oo(1, key, interfaceC20167513os, handler);
        HandlerC20166913om handlerC20166913om = this.LIZ;
        Intrinsics.checkNotNull(handlerC20166913om);
        handlerC20166913om.sendMessage(messageObtain);
    }

    public final void LJIILIIL(final boolean z, final C20167113oo c20167113oo, Object obj) {
        final boolean z2 = true;
        if (!(obj instanceof C20100413e3) && !(!this.LJIIIZ.isEmpty())) {
            z2 = false;
        }
        Handler handler = c20167113oo.LIZLLL;
        if (handler == null) {
            InterfaceC20167513os interfaceC20167513os = c20167113oo.LIZJ;
            if (interfaceC20167513os != null) {
                interfaceC20167513os.LIZ(z, z2);
                return;
            }
            return;
        }
        handler.post(new Runnable() { // from class: X.13op
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC20167513os interfaceC20167513os2 = c20167113oo.LIZJ;
                if (interfaceC20167513os2 != null) {
                    interfaceC20167513os2.LIZ(z, z2);
                }
            }
        });
    }
}
