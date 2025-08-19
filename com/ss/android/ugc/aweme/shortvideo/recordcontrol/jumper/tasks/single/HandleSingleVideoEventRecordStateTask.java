package com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.tasks.single;

import X.AbstractC753930Tb2;
import X.C0R50;
import X.C0R58;
import X.C0R5J;
import X.C0R5P;
import X.C0R93;
import X.C0T42;
import X.InterfaceC687550QrG;
import X.InterfaceC690940Qwj;
import X.InterfaceC699930RQu;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.setting.EnablePreReleaseGPUResource;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.record.ASRecorderWorkspaceProvider;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.tasks.single.HandleSingleVideoEventRecordStateTask;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.performance.check.JumpProgressRuntimeException;
import com.ss.android.vesdk.runtime.VEMem;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class HandleSingleVideoEventRecordStateTask extends AbstractC753930Tb2 {
    public static final Map<Integer, Integer> j = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(-1, -50006), TuplesKt.to(-2, -50007), TuplesKt.to(-3, -50008), TuplesKt.to(-6, -50008), TuplesKt.to(-7, -50014), TuplesKt.to(-8, -50016));
    public final FragmentActivity a;
    public final ViewModelProvider b;
    public final Intent c;
    public final RecordControlCoreComponent<?> d;
    public final Function0<InterfaceC687550QrG> e;
    public final Function0<InterfaceC690940Qwj> f;
    public final Function0<Map<String, AVMusic>> g;
    public final Lazy h;
    public final Lazy i;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            C0R5P c0r5p = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C0R50) {
                if (next != null) {
                    final C0R50 event = (C0R50) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof Long) {
                            if (next2 != null) {
                                long jLongValue = ((Long) next2).longValue();
                                Iterator<T> it3 = args.LIZ.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next3 = it3.next();
                                    if (next3 instanceof ShortVideoContext) {
                                        if (next3 != null) {
                                            final ShortVideoContext shortVideoContext = (ShortVideoContext) next3;
                                            RecordControlCoreComponent<?> recordControlCoreComponent = this.d;
                                            recordControlCoreComponent.getClass();
                                            Intrinsics.checkNotNullParameter(event, "event");
                                            long jLJJIZ = recordControlCoreComponent.s0().getMediaController().LJJIZ() / 1000;
                                            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("handleEventRecordState,durationSDK:");
                                            sb.append(jLJJIZ);
                                            sb.append(",eventState:");
                                            sb.append(event.LIZ);
                                            sb.append(",reason:");
                                            sb.append(event.LJI);
                                            sb.append(",lastRecordFrameNum:");
                                            sb.append(recordControlCoreComponent.s0().getMediaController().LJJLIIIJLLLLLLLZ());
                                            sb.append(",enableNoLastRecordFrame:");
                                            sb.append(recordControlCoreComponent.b.LJIIJJI.invoke().booleanValue());
                                            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                                            if (event.LIZ == 1 && jLongValue != -1) {
                                                recordControlCoreComponent.on0(event);
                                                CameraComponentModel cameraComponentModel = recordControlCoreComponent.e;
                                                cameraComponentModel.f = recordControlCoreComponent.b.LIZLLL.invoke(cameraComponentModel).intValue();
                                                i = -5001;
                                            } else {
                                                if (0 <= jLJJIZ && jLJJIZ < 11) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                if (z || (recordControlCoreComponent.s0().getMediaController().LJJLIIIJLLLLLLLZ() <= 0 && !recordControlCoreComponent.b.LJIIJJI.invoke().booleanValue())) {
                                                    int i2 = event.LIZ;
                                                    if (i2 == 5 || i2 == 10) {
                                                        c0r5p = new C0R5P("stop_record");
                                                        i = 0;
                                                    } else if (jLongValue != -1) {
                                                        recordControlCoreComponent.on0(event);
                                                        i = -5002;
                                                    } else {
                                                        i = -5003;
                                                    }
                                                } else {
                                                    recordControlCoreComponent.z0(C0R58.LIZ(recordControlCoreComponent.e.LIZJ(), recordControlCoreComponent.e.LIZIZ(), false));
                                                    int i3 = event.LIZ;
                                                    if (i3 != 2) {
                                                        if (i3 != 7 && i3 != 10) {
                                                            if (i3 != 4) {
                                                                if (i3 != 5) {
                                                                    i = -5004;
                                                                } else {
                                                                    c0r5p = new C0R5P("stop_record");
                                                                }
                                                            } else {
                                                                c0r5p = new C0R5P("click_next");
                                                            }
                                                        } else {
                                                            c0r5p = new C0R5P("stop_record");
                                                        }
                                                    } else {
                                                        c0r5p = new C0R5P("record_full");
                                                    }
                                                    i = 0;
                                                }
                                            }
                                            Pair pair = new Pair(c0r5p, Integer.valueOf(i));
                                            if (event.LIZJ && event.LIZ == 0 && pair.getFirst() == null) {
                                                pair = new Pair(new C0R5P("stop_record"), 0);
                                                ((C0R5P) pair.getFirst()).LIZJ = true;
                                            }
                                            C0R5P c0r5p2 = (C0R5P) pair.getFirst();
                                            if (c0r5p2 != null) {
                                                final WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
                                                c0r5p2.LIZIZ = new C0R5J() { // from class: X.0R7m
                                                    /* JADX WARN: Type inference failed for: r1v0, types: [X.0R8N] */
                                                    @Override // X.C0R5J
                                                    public final void LIZ(int i4) {
                                                        int iIntValue;
                                                        C695040R7z c695040R7z = null;
                                                        if (i4 != -4) {
                                                            if (i4 != 1) {
                                                                C0R93 c0r93 = startNodeCallback;
                                                                StringBuilder sb2 = StringBuilderCache.get();
                                                                sb2.append("single video record stopped, ");
                                                                sb2.append(event.LIZ());
                                                                sb2.append(", error code :");
                                                                sb2.append(i4);
                                                                JumpProgressRuntimeException.RecordStateError recordStateError = new JumpProgressRuntimeException.RecordStateError(StringBuilderCache.release(sb2));
                                                                Integer num = HandleSingleVideoEventRecordStateTask.j.get(Integer.valueOf(i4));
                                                                if (num != null) {
                                                                    iIntValue = num.intValue();
                                                                } else {
                                                                    iIntValue = -50005;
                                                                }
                                                                c0r93.LIZJ(iIntValue, recordStateError);
                                                                return;
                                                            }
                                                            final long jCurrentTimeMillis = System.currentTimeMillis();
                                                            InterfaceC687550QrG interfaceC687550QrG = (InterfaceC687550QrG) this.LIZ.i.getValue();
                                                            Intrinsics.checkNotNull(interfaceC687550QrG, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ui.component.DMTCameraApiComponent");
                                                            final InterfaceC690560Qw7 interfaceC690560Qw7 = (InterfaceC690560Qw7) interfaceC687550QrG;
                                                            ICaptureSessionService<AwemeCaptureSessionKey> iCaptureSessionServiceL0 = interfaceC690560Qw7.l0();
                                                            HandleSingleVideoEventRecordStateTask handleSingleVideoEventRecordStateTask = this.LIZ;
                                                            ShortVideoContext shortVideoContext2 = shortVideoContext;
                                                            IMediaController mediaController = iCaptureSessionServiceL0.getMediaController();
                                                            handleSingleVideoEventRecordStateTask.getClass();
                                                            C695260R8v c695260R8vLJJ = interfaceC690560Qw7.aE().LJJ();
                                                            c695260R8vLJJ.LIZ = shortVideoContext2.b.j.sv().getPath();
                                                            c695260R8vLJJ.LIZIZ = shortVideoContext2.b.j.M4().getPath();
                                                            c695260R8vLJJ.LJ = mediaController;
                                                            c695260R8vLJJ.LIZLLL = false;
                                                            c695260R8vLJJ.LJI = true;
                                                            c695260R8vLJJ.LJII = VEMem.getInstance().inLowMemMode();
                                                            c695260R8vLJJ.LJFF = EnablePreReleaseGPUResource.enable();
                                                            c695260R8vLJJ.LIZJ = C1280490jJk.LIZ(shortVideoContext2.b.j.sv().getPath(), Integer.valueOf((int) shortVideoContext2.b.i), Integer.valueOf(shortVideoContext2.b.d), Integer.valueOf(shortVideoContext2.b.e), null);
                                                            final HandleSingleVideoEventRecordStateTask handleSingleVideoEventRecordStateTask2 = this.LIZ;
                                                            final ShortVideoContext shortVideoContext3 = shortVideoContext;
                                                            final C0R93 c0r932 = startNodeCallback;
                                                            C0R91 c0r91 = new C0R91() { // from class: X.0R8d
                                                                /* JADX WARN: Removed duplicated region for block: B:36:0x01e0  */
                                                                /* JADX WARN: Removed duplicated region for block: B:41:0x020a  */
                                                                /* JADX WARN: Removed duplicated region for block: B:51:0x024b  */
                                                                /* JADX WARN: Removed duplicated region for block: B:68:0x028d  */
                                                                @Override // X.C0R91
                                                                /*
                                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                                    To view partially-correct add '--show-bad-code' argument
                                                                */
                                                                public final void LIZ(int r30, java.lang.String r31, java.lang.String r32, java.lang.String r33) throws java.io.IOException {
                                                                    /*
                                                                        Method dump skipped, instructions count: 868
                                                                        To view this dump add '--comments-level debug' option
                                                                    */
                                                                    throw new UnsupportedOperationException("Method not decompiled: X.C695080R8d.LIZ(int, java.lang.String, java.lang.String, java.lang.String):void");
                                                                }
                                                            };
                                                            Workspace workspace = shortVideoContext3.b.j;
                                                            Intrinsics.checkNotNullExpressionValue(workspace, "getWorkspace(...)");
                                                            c695260R8vLJJ.LIZ(c0r91, new C1764500vuP(new ASRecorderWorkspaceProvider(workspace)), C701330RWe.LJJJJL(shortVideoContext));
                                                            return;
                                                        }
                                                        startNodeCallback.LIZIZ(new C0R8M(c695040R7z, new AbstractC695140R8j<Unit>() { // from class: X.0R8N
                                                        }, 7), true);
                                                    }
                                                };
                                                this.d.Q0(c0r5p2, new ALambdaS900S0100000_16(c0r5p2, 547));
                                                return;
                                            }
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("single video goNextUIEvent is null, ");
                                            sb2.append(event.LIZ());
                                            sb2.append(", childErrorCode:");
                                            sb2.append(((Number) pair.getSecond()).intValue());
                                            ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-500051, new JumpProgressRuntimeException.RecordStateError(StringBuilderCache.release(sb2)));
                                            return;
                                        }
                                    }
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.creativex.recorder.camera.api.StopRecordingCommandEvent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HandleSingleVideoEventRecordStateTask(FragmentActivity activity, ViewModelProvider viewModelProvider, Intent intent, RecordControlCoreComponent<?> recordControlCoreComponent, Function0<? extends InterfaceC687550QrG> cameraApiComponent, Function0<? extends InterfaceC690940Qwj> beautyApi, Function0<? extends Map<String, AVMusic>> getRecommendMusic) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(recordControlCoreComponent, "recordControlCoreComponent");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(beautyApi, "beautyApi");
        Intrinsics.checkNotNullParameter(getRecommendMusic, "getRecommendMusic");
        this.a = activity;
        this.b = viewModelProvider;
        this.c = intent;
        this.d = recordControlCoreComponent;
        this.e = cameraApiComponent;
        this.f = beautyApi;
        this.g = getRecommendMusic;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 577));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 576));
    }
}
