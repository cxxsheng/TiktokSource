package com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.tasks.multi;

import X.AbstractC745160T4t;
import X.AbstractC753930Tb2;
import X.C0R50;
import X.C0R5C;
import X.C0R8M;
import X.C0R93;
import X.C0RXF;
import X.C0T42;
import X.C694390R5m;
import X.C695040R7z;
import X.C695060R8b;
import X.C695120R8h;
import X.C705360Ret;
import X.InterfaceC687550QrG;
import X.InterfaceC690940Qwj;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.wave.core.DispatchPath;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import com.ss.android.ugc.tools.performance.check.JumpProgressRuntimeException;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MultiSegmentIntentBuildTask extends AbstractC753930Tb2 implements ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final ViewModelProvider b;
    public final LifecycleOwner c;
    public final Intent d;
    public final RecordControlCoreComponent<?> e;
    public final Function0<InterfaceC687550QrG> f;
    public final Function0<InterfaceC690940Qwj> g;
    public final Function0<Map<String, AVMusic>> h;
    public final Function0<RecordRatioApiComponent> i;
    public final Lazy j;
    public C0R8M k;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            processActionOnResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            removeObserver();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void processActionOnResume() {
        removeObserver();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void removeObserver() {
        this.c.getLifecycle().removeObserver(this);
    }

    @Override // X.AbstractC753930Tb2
    public final boolean LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        removeObserver();
        super.LIZ(cause, callback);
        return false;
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        C695040R7z c695040R7z;
        Object next;
        AVMusicWaveBean aVMusicWaveBean;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            c695040R7z = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0R8M)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0R8M c0r8m = (C0R8M) next;
        this.k = c0r8m;
        if (c0r8m != null) {
            c695040R7z = c0r8m.LIZJ;
            aVMusicWaveBean = c0r8m.LIZ;
            multiEditVideoStatusRecordData = c0r8m.LIZIZ;
        } else {
            aVMusicWaveBean = null;
            multiEditVideoStatusRecordData = null;
        }
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (next2 instanceof ShortVideoContext) {
                if (next2 != null) {
                    ShortVideoContext shortVideoContext = (ShortVideoContext) next2;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    AVPerformance aVPerformance = AVPerformance.a;
                    aVPerformance.step("av_video_edit_first_frame", "goEditActivityStart");
                    Intrinsics.checkNotNull(c695040R7z);
                    int i = c695040R7z.LIZLLL;
                    if (multiEditVideoStatusRecordData == null) {
                        this.e.iE0(new C0R50("go edit activity"));
                        this.e.W0(false);
                        C694390R5m c694390R5m = (C694390R5m) this.j.getValue();
                        if (c694390R5m != null) {
                            c694390R5m.Zk1("MultiSegmentIntentBuildTask#recordDataIsNull", false);
                        }
                        this.e.LLZLI(true);
                        this.e.getClass();
                        Throwable th = new Throwable();
                        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                        EnsureManager.ensureNotReachHere(th, "recordData is null");
                        ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-50015, new JumpProgressRuntimeException.MultiRecordDataError());
                        return;
                    }
                    String str = multiEditVideoStatusRecordData.curMultiEditVideoRecordData.segmentDataList.get(0).videoPath;
                    String str2 = multiEditVideoStatusRecordData.curMultiEditVideoRecordData.segmentDataList.get(0).audioPath;
                    nodeCallback.LIZ(new C695060R8b(i, str, str2), DispatchPath.OUTER);
                    if (i < 0) {
                        String string = this.a.getString(R.string.__res_0x7f111e5d, Integer.valueOf(i));
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        if ((i == -10021 || i == -2000) && (fragmentActivity = this.a) != null) {
                            string = fragmentActivity.getString(R.string.__res_0x7f11253f);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("msg: ");
                        sb.append(string);
                        sb.append(", statusCode:");
                        sb.append(i);
                        ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-50011, new JumpProgressRuntimeException.ConcatMultiVideoError(StringBuilderCache.release(sb)));
                        return;
                    }
                    InterfaceC687550QrG interfaceC687550QrGInvoke = this.f.invoke();
                    shortVideoContext.b.B = ((C705360Ret) interfaceC687550QrGInvoke.Ep()).LJIIZILJ;
                    shortVideoContext.E5 = new BigDecimal(interfaceC687550QrGInvoke.l0().getCameraController().LLL()).setScale(1, 4).floatValue();
                    this.e.dr0();
                    FragmentActivity fragmentActivity2 = this.a;
                    C0R5C c0r5c = this.e.U;
                    Intent intent = this.d;
                    int cameraFacing = interfaceC687550QrGInvoke.getCameraFacing();
                    Intrinsics.checkNotNull(str);
                    C0RXF c0rxf = new C0RXF(fragmentActivity2, c0r5c, 0L, shortVideoContext, intent, cameraFacing, aVMusicWaveBean, multiEditVideoStatusRecordData, str, str2, jCurrentTimeMillis);
                    Intrinsics.checkNotNull(c0rxf);
                    C695120R8h c695120R8h = new C695120R8h(c0rxf, this.g.invoke(), this.h, null, 16);
                    C0R8M c0r8m2 = this.k;
                    if (c0r8m2 != null) {
                        c0r8m2.LIZLLL = c695120R8h;
                    }
                    if (shortVideoContext.LJJIIJ()) {
                        nodeCallback.LIZ("", DispatchPath.OUTER);
                    }
                    C694390R5m c694390R5m2 = (C694390R5m) this.j.getValue();
                    if (c694390R5m2 != null) {
                        c694390R5m2.Zk1("MultiSegmentIntentBuildTask#goEditActivity", false);
                    }
                    interfaceC687550QrGInvoke.D40();
                    this.e.getClass();
                    aVPerformance.step("av_video_edit_first_frame", "goEditActivityEnd");
                    if (this.c.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                        ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(this.k, false);
                        return;
                    } else {
                        this.c.getLifecycle().addObserver(this);
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MultiSegmentIntentBuildTask(FragmentActivity activity, ViewModelProvider viewModelProvider, LifecycleOwner lifecycleOwner, Intent intent, RecordControlCoreComponent<?> recordControlCoreComponent, Function0<? extends InterfaceC687550QrG> cameraApi, Function0<? extends InterfaceC690940Qwj> beautyApi, Function0<? extends Map<String, AVMusic>> getRecommendMusic, Function0<? extends RecordRatioApiComponent> recordRatioApi) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(recordControlCoreComponent, "recordControlCoreComponent");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(beautyApi, "beautyApi");
        Intrinsics.checkNotNullParameter(getRecommendMusic, "getRecommendMusic");
        Intrinsics.checkNotNullParameter(recordRatioApi, "recordRatioApi");
        this.a = activity;
        this.b = viewModelProvider;
        this.c = lifecycleOwner;
        this.d = intent;
        this.e = recordControlCoreComponent;
        this.f = cameraApi;
        this.g = beautyApi;
        this.h = getRecommendMusic;
        this.i = recordRatioApi;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 575));
    }
}
