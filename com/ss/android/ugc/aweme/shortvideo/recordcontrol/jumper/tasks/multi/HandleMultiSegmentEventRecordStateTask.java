package com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.tasks.multi;

import X.AbstractC753930Tb2;
import X.C0R5J;
import X.C0R5P;
import X.C0R93;
import X.C0T42;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.wave.core.WaveNode;
import com.google.common.base.Optional;
import com.ss.android.ugc.aweme.setting.EnablePreReleaseGPUResource;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.helper.MultiEditMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.record.ASRecorderWorkspaceProvider;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.tasks.multi.HandleMultiSegmentEventRecordStateTask;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.tasks.single.HandleSingleVideoEventRecordStateTask;
import com.ss.android.ugc.tools.performance.check.JumpProgressRuntimeException;
import com.ss.android.vesdk.runtime.VEMem;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class HandleMultiSegmentEventRecordStateTask extends AbstractC753930Tb2 {
    public final RecordControlCoreComponent<?> a;
    public final Function0<InterfaceC687550QrG> b;
    public final Function0<InterfaceC688630Qt0> c;
    public final Lazy d;

    public final InterfaceC687550QrG LIZLLL() {
        return (InterfaceC687550QrG) this.d.getValue();
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof ShortVideoContext) {
                if (next != null) {
                    final ShortVideoContext shortVideoContext = (ShortVideoContext) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C0R5P) {
                            if (next2 != null) {
                                final C0R5P c0r5p = (C0R5P) next2;
                                final WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
                                c0r5p.LIZIZ = new C0R5J() { // from class: X.0R7n
                                    @Override // X.C0R5J
                                    public final void LIZ(int i) {
                                        int iIntValue = -50005;
                                        if (i != -7) {
                                            if (i != 1) {
                                                C0R93 c0r93 = startNodeCallback;
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("multi video record stopped, error code :");
                                                sb.append(i);
                                                JumpProgressRuntimeException.RecordStateError recordStateError = new JumpProgressRuntimeException.RecordStateError(StringBuilderCache.release(sb));
                                                Integer num = HandleSingleVideoEventRecordStateTask.j.get(Integer.valueOf(i));
                                                if (num != null) {
                                                    iIntValue = num.intValue();
                                                }
                                                c0r93.LIZJ(iIntValue, recordStateError);
                                                return;
                                            }
                                            InterfaceC687550QrG interfaceC687550QrGLIZLLL = this.LIZLLL();
                                            Intrinsics.checkNotNull(interfaceC687550QrGLIZLLL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ui.component.DMTCameraApiComponent");
                                            InterfaceC690560Qw7 interfaceC690560Qw7 = (InterfaceC690560Qw7) interfaceC687550QrGLIZLLL;
                                            HandleMultiSegmentEventRecordStateTask handleMultiSegmentEventRecordStateTask = this;
                                            ShortVideoContext shortVideoContext2 = shortVideoContext;
                                            handleMultiSegmentEventRecordStateTask.getClass();
                                            if (shortVideoContext2.b.y == 1) {
                                                handleMultiSegmentEventRecordStateTask.LIZLLL().l0().getMediaController().enableAudio(true);
                                            }
                                            if (shortVideoContext2.LIZ()) {
                                                if (shortVideoContext2.isMuted()) {
                                                    handleMultiSegmentEventRecordStateTask.LIZLLL().l0().getMediaController().enableAudio(false);
                                                } else {
                                                    handleMultiSegmentEventRecordStateTask.LIZLLL().l0().getMediaController().enableAudio(true);
                                                }
                                            }
                                            if (C685550Qo2.LIZ(shortVideoContext2) && shortVideoContext2.b.s.g) {
                                                float[] fArrLJJIJL = handleMultiSegmentEventRecordStateTask.LIZLLL().l0().getMediaController().LJJIJL();
                                                if (fArrLJJIJL.length == 2) {
                                                    float f = fArrLJJIJL[0];
                                                    if (f != 0.0f) {
                                                        float f2 = fArrLJJIJL[1];
                                                        if (f2 != 0.0f) {
                                                            DuetContext duetContext = shortVideoContext2.b.s;
                                                            duetContext.e = f;
                                                            duetContext.f = f2;
                                                        }
                                                    }
                                                }
                                            }
                                            C695260R8v c695260R8vLJJ = interfaceC690560Qw7.aE().LJJ();
                                            c695260R8vLJJ.LIZ = shortVideoContext2.b.j.sv().getPath();
                                            c695260R8vLJJ.LIZIZ = shortVideoContext2.b.j.M4().getPath();
                                            c695260R8vLJJ.LJ = handleMultiSegmentEventRecordStateTask.LIZLLL().l0().getMediaController();
                                            c695260R8vLJJ.LIZLLL = false;
                                            c695260R8vLJJ.LJI = true;
                                            c695260R8vLJJ.LJII = VEMem.getInstance().inLowMemMode();
                                            c695260R8vLJJ.LJFF = EnablePreReleaseGPUResource.enable();
                                            c695260R8vLJJ.LIZJ = C695070R8c.LJ(shortVideoContext2);
                                            final HandleMultiSegmentEventRecordStateTask handleMultiSegmentEventRecordStateTask2 = this;
                                            final ShortVideoContext shortVideoContext3 = shortVideoContext;
                                            final C0R5P c0r5p2 = c0r5p;
                                            final C0R93 c0r932 = startNodeCallback;
                                            C0R91 c0r91 = new C0R91() { // from class: X.0R7t
                                                @Override // X.C0R91
                                                public final void LIZ(int i2, String str, String str2, String str3) {
                                                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("MultiEditLog: concat statusCode: ");
                                                    sb2.append(i2);
                                                    C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb2));
                                                    C695040R7z c695040R7z = new C695040R7z(str, str2, str3, i2);
                                                    HandleMultiSegmentEventRecordStateTask handleMultiSegmentEventRecordStateTask3 = handleMultiSegmentEventRecordStateTask2;
                                                    ShortVideoContext shortVideoContext4 = shortVideoContext3;
                                                    String str4 = c0r5p2.LIZ;
                                                    Intrinsics.checkNotNullExpressionValue(str4, "getReason(...)");
                                                    InterfaceC688630Qt0 interfaceC688630Qt0Invoke = handleMultiSegmentEventRecordStateTask2.c.invoke();
                                                    handleMultiSegmentEventRecordStateTask3.a.U.LIZ();
                                                    C0R8M c0r8m = new C0R8M(c695040R7z, null, 11);
                                                    c0r8m.LIZ = null;
                                                    ICaptureSessionProtoService iCaptureSessionProtoServiceL0 = handleMultiSegmentEventRecordStateTask3.LIZLLL().l0();
                                                    MultiEditMobEventHelper.LIZLLL(shortVideoContext4);
                                                    if (iCaptureSessionProtoServiceL0.getMediaController().LJJJJIZL()) {
                                                        Throwable th = new Throwable();
                                                        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                                                        EnsureManager.ensureNotReachHere(th, "fail to stopRecord before goNext(Normal)");
                                                    }
                                                    Optional optionalFromNullable = Optional.fromNullable(C695070R8c.LJFF(shortVideoContext4, str3, str4, iCaptureSessionProtoServiceL0));
                                                    Intrinsics.checkNotNullExpressionValue(optionalFromNullable, "getMultiEditVideoStatusRecordDataNew(...)");
                                                    c0r8m.LIZIZ = (MultiEditVideoStatusRecordData) optionalFromNullable.orNull();
                                                    if (i2 >= 0 && interfaceC688630Qt0Invoke != null) {
                                                        interfaceC688630Qt0Invoke.d9();
                                                    }
                                                    c0r932.LIZIZ(c0r8m, false);
                                                }
                                            };
                                            Workspace workspace = shortVideoContext3.b.j;
                                            Intrinsics.checkNotNullExpressionValue(workspace, "getWorkspace(...)");
                                            c695260R8vLJJ.LIZ(c0r91, new C1764500vuP(new ASRecorderWorkspaceProvider(workspace)), C701330RWe.LJJJJL(shortVideoContext));
                                            return;
                                        }
                                        C0R93 c0r933 = startNodeCallback;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("multi video record stopped, DURATION_TOO_SHORT, error code :");
                                        sb2.append(i);
                                        JumpProgressRuntimeException.RecordStateError recordStateError2 = new JumpProgressRuntimeException.RecordStateError(StringBuilderCache.release(sb2));
                                        Integer num2 = HandleSingleVideoEventRecordStateTask.j.get(Integer.valueOf(i));
                                        if (num2 != null) {
                                            iIntValue = num2.intValue();
                                        }
                                        c0r933.LIZJ(iIntValue, recordStateError2);
                                    }
                                };
                                this.a.Q0(c0r5p, new ALambdaS900S0100000_16(c0r5p, 546));
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.GoNextUiEvent");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
    }

    public HandleMultiSegmentEventRecordStateTask(FragmentActivity activity, RecordControlCoreComponent recordControlCoreComponent, Function0 cameraApiComponent, Function0 stickerRootApi) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(recordControlCoreComponent, "recordControlCoreComponent");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(stickerRootApi, "stickerRootApi");
        this.a = recordControlCoreComponent;
        this.b = cameraApiComponent;
        this.c = stickerRootApi;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 574));
    }
}
