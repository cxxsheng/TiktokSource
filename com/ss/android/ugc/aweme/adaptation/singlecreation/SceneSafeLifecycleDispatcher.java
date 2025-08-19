package com.ss.android.ugc.aweme.adaptation.singlecreation;

import X.C2273731DsO;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS322S0300000_49;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class SceneSafeLifecycleDispatcher {
    public final C2273731DsO<?> LIZ;
    public State LIZIZ;
    public final TransmitHandler LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State ACTIVITY_CREATED;
        public static final State NONE;
        public static final State PAUSE;
        public static final State RESUME;
        public static final State START;
        public static final State STOP;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("NONE", 0);
            NONE = state;
            State state2 = new State("ACTIVITY_CREATED", 1);
            ACTIVITY_CREATED = state2;
            State state3 = new State("START", 2);
            START = state3;
            State state4 = new State("RESUME", 3);
            RESUME = state4;
            State state5 = new State("PAUSE", 4);
            PAUSE = state5;
            State state6 = new State("STOP", 5);
            STOP = state6;
            State[] stateArr = {state, state2, state3, state4, state5, state6};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public final void LIZJ() {
        LIZ(new ALambdaS880S0100000_49(this, 119));
    }

    public final void LIZLLL() {
        LIZ(new ALambdaS880S0100000_49(this, 120));
    }

    public final void LJFF() {
        LIZ(new ALambdaS880S0100000_49(this, BuildConfig.VERSION_CODE));
    }

    public final void LJI() {
        LIZ(new ALambdaS880S0100000_49(this, 122));
    }

    public final void LJII() {
        LIZ(new ALambdaS880S0100000_49(this, 123));
    }

    public final void LJ(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        LIZ(new ALambdaS574S0200000_49(this, outState, 13));
    }

    public final void LIZ(Function0<Unit> function0) {
        try {
            function0.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ada1.singlecreation.SceneSafeLifecycleDispatcher", "invokeAndThrowExceptionToNextUILoop", "java/lang/Throwable", ProfileManager.VERSION);
            this.LIZJ.post(new Runnable() { // from class: X.0lBa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    throw th;
                }
            });
            throw th;
        }
    }

    public SceneSafeLifecycleDispatcher(C2273731DsO<?> lifecycleDispatcher) {
        Intrinsics.checkNotNullParameter(lifecycleDispatcher, "lifecycleDispatcher");
        this.LIZ = lifecycleDispatcher;
        this.LIZIZ = State.NONE;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SceneSafeLifecycleDispatcher_<init>_handler");
        this.LIZJ = transmitHandler;
    }

    public final void LIZIZ(VideoRecordNewActivity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LIZ(new ALambdaS322S0300000_49(this, activity, bundle, 4));
    }
}
