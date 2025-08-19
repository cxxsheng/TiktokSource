package com.ss.android.ugc.aweme.lvideo.videotask.down;

import X.C1101710efO;
import X.C832370WeG;
import X.C832380WeH;
import X.C832390WeI;
import X.InterfaceC880270YYk;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelLazy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lvideo.ab.VideoTaskPauseWhenBufferSetting;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.VideoTaskReason;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes19.dex */
public final class LVTVideoTaskActivityVM extends ViewModel implements InterfaceC880270YYk {
    public static final /* synthetic */ int e = 0;
    public final /* synthetic */ C832380WeH a = C832370WeG.LIZ("vm");
    public final MutableStateFlow<Boolean> b;
    public final MutableStateFlow<Pair<Boolean, VideoTaskReason>> c;
    public final Map<String, String> d;

    @Override // X.InterfaceC880270YYk
    public final void gD() {
        this.a.LIZ.log("exit scene", null);
        this.b.setValue(Boolean.FALSE);
    }

    public LVTVideoTaskActivityVM() {
        Boolean bool = Boolean.FALSE;
        this.b = StateFlowKt.MutableStateFlow(bool);
        this.c = StateFlowKt.MutableStateFlow(TuplesKt.to(bool, VideoTaskReason.INIT));
        this.d = new LinkedHashMap();
    }

    @Override // X.InterfaceC880270YYk
    public final void vT() {
        try {
            if (!(!this.d.isEmpty())) {
                "Failed requirement.".toString();
                throw new IllegalArgumentException("Failed requirement.");
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lv.vid4.dow14.lvt6", "ensce", "java/lang/Exception", ProfileManager.VERSION);
            this.a.LIZ.getClass();
            CrashlyticsWrapper.catchException(e2);
        }
        this.a.LIZ.log("enter scene", null);
        this.b.setValue(Boolean.TRUE);
    }

    @Override // X.InterfaceC880270YYk
    public final void ae0(VideoTaskReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        sB(reason, null);
    }

    @Override // X.InterfaceC880270YYk
    public final void f00(Map<String, String> mobDataMap) {
        Intrinsics.checkNotNullParameter(mobDataMap, "mobDataMap");
        ((LinkedHashMap) this.d).clear();
        this.d.putAll(mobDataMap);
    }

    /* loaded from: classes18.dex */
    public static final class Companion {
        public static Lazy LIZ(ComponentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                return new ViewModelLazy(Reflection.getOrCreateKotlinClass(LVTVideoTaskActivityVM.class), new ALambdaS855S0100000_24(activity, 657), new ALambdaS855S0100000_24(activity, 656), new ALambdaS549S0200000_24((Function0) null, activity, 86));
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.vid4.dow14.lvt3", "glaz", "java/lang/IllegalStateException", ProfileManager.VERSION);
                return LazyKt__LazyKt.lazyOf(new LVTVideoTaskActivityVM());
            }
        }
    }

    @Override // X.InterfaceC880270YYk
    public final void KF(VideoTaskReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C832390WeI c832390WeI = this.a.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video play stop, reason=");
        sb.append(reason);
        c832390WeI.log(StringBuilderCache.release(sb), null);
        if (!((Boolean) VideoTaskPauseWhenBufferSetting.LIZ.getValue()).booleanValue() && C1101710efO.LIZ.contains(reason)) {
            this.a.LIZ.log("not changing playing state when buffering", null);
        } else {
            this.c.setValue(TuplesKt.to(Boolean.FALSE, reason));
        }
    }

    @Override // X.InterfaceC880270YYk
    public final void sB(VideoTaskReason reason, String str) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C832390WeI c832390WeI = this.a.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video play start, reason=");
        sb.append(reason);
        c832390WeI.log(StringBuilderCache.release(sb), null);
        if (!((Boolean) VideoTaskPauseWhenBufferSetting.LIZ.getValue()).booleanValue() && C1101710efO.LIZ.contains(reason)) {
            this.a.LIZ.log("not changing playing state when buffering", null);
            return;
        }
        if (str != null) {
            this.d.put("module", str);
        }
        this.c.setValue(TuplesKt.to(Boolean.TRUE, reason));
    }
}
