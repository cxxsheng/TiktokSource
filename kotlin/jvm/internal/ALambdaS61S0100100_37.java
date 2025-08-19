package kotlin.jvm.internal;

import X.C1877020ypt;
import X.C1879060ytB;
import X.C1881880yxj;
import X.C1901220zSv;
import X.C1G59;
import X.C425060Ger;
import X.RunnableC1883400z0B;
import X.RunnableC1883470z0I;
import android.graphics.drawable.Animatable;
import android.os.SystemClock;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.animation.tasklet.IconMoveAnimationTasklet;
import com.bytedance.android.live.liveinteract.animation.tasklet.PathEffectAnimationTasklet;
import com.bytedance.android.live.liveinteract.animation.tasklet.WebPAnimationTasklet;
import com.bytedance.creationkit.jni.NPError;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.ApplyGenericTemplateActionWithProcess;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneMobUtils;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneTaskError;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import io.reactivex.SingleEmitter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public class ALambdaS61S0100100_37 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS61S0100100_37 aLambdaS61S0100100_37, Object obj) {
        if (obj instanceof BaseControllerListener) {
            ((BaseControllerListener) obj).onControllerStart((ImageRequest) aLambdaS61S0100100_37.l0, aLambdaS61S0100100_37.j1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS61S0100100_37 aLambdaS61S0100100_37, Object obj) {
        UploadAuthKeyConfig it = (UploadAuthKeyConfig) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1G59.LIZJ(C1901220zSv.LIZIZ, "authkey success");
        SingleEmitter singleEmitter = (SingleEmitter) aLambdaS61S0100100_37.l0;
        Intrinsics.checkNotNull(singleEmitter);
        C1881880yxj.LIZIZ(singleEmitter, it);
        Lazy lazy = VoiceCloneMobUtils.LIZ;
        VoiceCloneMobUtils.LJFF(0, -1, aLambdaS61S0100100_37.j1, "auth_key", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS61S0100100_37 aLambdaS61S0100100_37, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SingleEmitter singleEmitter = (SingleEmitter) aLambdaS61S0100100_37.l0;
        Intrinsics.checkNotNull(singleEmitter);
        String message = it.getMessage();
        if (message == null) {
            message = "";
        }
        C1881880yxj.LIZ(singleEmitter, new VoiceCloneTaskError.AuthKeyError(message, -1, aLambdaS61S0100100_37.j1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS61S0100100_37 r6, java.lang.Object r7) {
        /*
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r2 = r7.booleanValue()
            long r4 = android.os.SystemClock.uptimeMillis()
            long r0 = r6.j1
            long r4 = r4 - r0
            if (r2 == 0) goto L2e
            java.lang.Object r3 = r6.l0
            com.bytedance.android.live.liveinteract.animation.tasklet.IconMoveAnimationTasklet r3 = (com.bytedance.android.live.liveinteract.animation.tasklet.IconMoveAnimationTasklet) r3
            boolean r0 = r3.LJIILIIL
            if (r0 == 0) goto L2e
            r1 = 2000(0x7d0, double:9.88E-321)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L2e
            boolean r0 = r3.LJIILJJIL
            if (r0 != 0) goto L2b
            r3.LIZLLL()
            java.lang.Object r1 = r6.l0
            com.bytedance.android.live.liveinteract.animation.tasklet.IconMoveAnimationTasklet r1 = (com.bytedance.android.live.liveinteract.animation.tasklet.IconMoveAnimationTasklet) r1
            r0 = 1
            r1.LJIILJJIL = r0
        L2b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2e:
            java.lang.Object r0 = r6.l0
            com.bytedance.android.live.liveinteract.animation.tasklet.IconMoveAnimationTasklet r0 = (com.bytedance.android.live.liveinteract.animation.tasklet.IconMoveAnimationTasklet) r0
            java.util.List<com.bytedance.android.live.core.widget.HSImageView> r0 = r0.LJIIIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r2 = r0.iterator()
        L3a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4b
            java.lang.Object r1 = r2.next()
            com.facebook.drawee.view.DraweeView r1 = (com.facebook.drawee.view.DraweeView) r1
            r0 = 0
            r1.setController(r0)
            goto L3a
        L4b:
            java.lang.Object r2 = r6.l0
            com.bytedance.android.live.liveinteract.animation.tasklet.IconMoveAnimationTasklet r2 = (com.bytedance.android.live.liveinteract.animation.tasklet.IconMoveAnimationTasklet) r2
            X.0zE2 r0 = r2.LIZLLL
            android.widget.FrameLayout r1 = r0.I4()
            X.0z0C r0 = new X.0z0C
            r0.<init>(r2, r1)
            t.TimonTransmit.android_view_View_post(r1, r0)
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS61S0100100_37.invoke$1(kotlin.jvm.internal.ALambdaS61S0100100_37, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS61S0100100_37 aLambdaS61S0100100_37, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jUptimeMillis = SystemClock.uptimeMillis() - aLambdaS61S0100100_37.j1;
        if (!zBooleanValue && jUptimeMillis < 2000) {
            Iterator it = ((ArrayList) ((PathEffectAnimationTasklet) aLambdaS61S0100100_37.l0).LJIIIZ).iterator();
            while (it.hasNext()) {
                ((DraweeView) it.next()).setController(null);
            }
            PathEffectAnimationTasklet pathEffectAnimationTasklet = (PathEffectAnimationTasklet) aLambdaS61S0100100_37.l0;
            FrameLayout frameLayout = pathEffectAnimationTasklet.LJIILIIL;
            if (frameLayout != null) {
                TimonTransmit.android_view_View_post(frameLayout, new RunnableC1883470z0I(pathEffectAnimationTasklet));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS61S0100100_37 aLambdaS61S0100100_37, Object obj) {
        Animatable animatable;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jUptimeMillis = SystemClock.uptimeMillis() - aLambdaS61S0100100_37.j1;
        HSImageView hSImageView = null;
        if (zBooleanValue && jUptimeMillis < 1000) {
            HSImageView hSImageView2 = ((WebPAnimationTasklet) aLambdaS61S0100100_37.l0).LJFF;
            if (hSImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
            } else {
                hSImageView = hSImageView2;
            }
            hSImageView.setVisibility(0);
            DraweeController controller = hSImageView.getController();
            if (controller != null && (animatable = controller.getAnimatable()) != null) {
                animatable.start();
            }
        } else {
            ((WebPAnimationTasklet) aLambdaS61S0100100_37.l0).LIZJ();
            WebPAnimationTasklet webPAnimationTasklet = (WebPAnimationTasklet) aLambdaS61S0100100_37.l0;
            HSImageView hSImageView3 = webPAnimationTasklet.LJFF;
            if (hSImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
            } else {
                hSImageView = hSImageView3;
            }
            TimonTransmit.android_view_View_post(hSImageView, new RunnableC1883400z0B(webPAnimationTasklet));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS61S0100100_37 aLambdaS61S0100100_37, Object obj) {
        Status status;
        C1877020ypt c1877020ypt;
        GenericTemplate genericTemplate;
        C1877020ypt c1877020ypt2;
        Function1<String, Unit> function1;
        C425060Ger it = (C425060Ger) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TaskStatus task = ((ApplyGenericTemplateActionWithProcess) aLambdaS61S0100100_37.l0).LIZ.LIZIZ.getTask();
        if (task != null) {
            status = task.getStatus();
        } else {
            status = null;
        }
        if (status == Status.TASK_AIGC_START) {
            ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess = (ApplyGenericTemplateActionWithProcess) aLambdaS61S0100100_37.l0;
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS70S0200100_37(applyGenericTemplateActionWithProcess.LIZ.LIZIZ, -2L, applyGenericTemplateActionWithProcess, 0));
            if (it.LIZIZ.length() > 0 && (function1 = ((ApplyGenericTemplateActionWithProcess) aLambdaS61S0100100_37.l0).LIZ.LJFF) != null) {
                function1.invoke(it.LIZIZ);
            }
            C1879060ytB c1879060ytB = ((ApplyGenericTemplateActionWithProcess) aLambdaS61S0100100_37.l0).LIZ;
            EditEffectPanelPerfMonitor editEffectPanelPerfMonitor = c1879060ytB.LJ;
            if (editEffectPanelPerfMonitor != null && (genericTemplate = c1879060ytB.LIZIZ) != null && (c1877020ypt2 = editEffectPanelPerfMonitor.LIZJ.get(EditEffectPanelPerfMonitor.LJIIIZ(genericTemplate))) != null) {
                c1877020ypt2.LJJIIZI = false;
            }
            C1879060ytB c1879060ytB2 = ((ApplyGenericTemplateActionWithProcess) aLambdaS61S0100100_37.l0).LIZ;
            EditEffectPanelPerfMonitor editEffectPanelPerfMonitor2 = c1879060ytB2.LJ;
            if (editEffectPanelPerfMonitor2 != null) {
                GenericTemplate genericTemplate2 = c1879060ytB2.LIZIZ;
                long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS61S0100100_37.j1;
                if (genericTemplate2 != null && (c1877020ypt = editEffectPanelPerfMonitor2.LIZJ.get(EditEffectPanelPerfMonitor.LJIIIZ(genericTemplate2))) != null) {
                    c1877020ypt.LJJIIJZLJL = jCurrentTimeMillis;
                }
            }
            ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess2 = (ApplyGenericTemplateActionWithProcess) aLambdaS61S0100100_37.l0;
            GenericTemplate genericTemplate3 = applyGenericTemplateActionWithProcess2.LIZ.LIZIZ;
            Job job = applyGenericTemplateActionWithProcess2.LIZJ;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS311S0300000_37(genericTemplate3, applyGenericTemplateActionWithProcess2, (NPError) null, 37));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS61S0100100_37 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS61S0100100_37.invoke$4(kotlin.jvm.internal.ALambdaS61S0100100_37, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS61S0100100_37 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS61S0100100_37.invoke$5(kotlin.jvm.internal.ALambdaS61S0100100_37, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0100100_37(ImageRequest imageRequest, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = imageRequest;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0100100_37(AbsDitoFmpPlugin absDitoFmpPlugin, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = absDitoFmpPlugin;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0100100_37(com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin absDitoFmpPlugin, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = absDitoFmpPlugin;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0100100_37(ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = applyGenericTemplateActionWithProcess;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS61S0100100_37) (LINE:50724864) kotlin.jvm.internal.ALambdaS61S0100100_37.$t int, block:B:2:0x0000 */
    public ALambdaS61S0100100_37(SingleEmitter singleEmitter, SingleEmitter<UploadAuthKeyConfig> singleEmitter2, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = singleEmitter;
        this.j1 = singleEmitter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0100100_37(long j, PathEffectAnimationTasklet pathEffectAnimationTasklet, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = pathEffectAnimationTasklet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0100100_37(long j, IconMoveAnimationTasklet iconMoveAnimationTasklet, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = iconMoveAnimationTasklet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0100100_37(long j, WebPAnimationTasklet webPAnimationTasklet, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = webPAnimationTasklet;
    }
}
