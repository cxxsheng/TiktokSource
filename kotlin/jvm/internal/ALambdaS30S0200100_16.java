package kotlin.jvm.internal;

import X.C0RGI;
import X.C683860QlJ;
import X.C695040R7z;
import X.C698970RNc;
import X.InterfaceC675770QVw;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.ImVideoPublishExperimentWrapper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.ImEditFlowResult;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.story.next.QuickShootRecordNextAction;
import com.ss.android.ugc.aweme.tools.infini.flow.ImMessageEditFlowControl;
import com.ss.android.ugc.aweme.tools.infini.flow.ImShootEditFlowControl;
import com.ss.android.ugc.aweme.tools.infini.flow.ImShootEditFlowControlKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicModule;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarEffectSlotItem;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public class ALambdaS30S0200100_16 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0200100_16(Ref.LongRef longRef, Ref.LongRef longRef2, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = longRef;
        this.l1 = longRef2;
        this.j2 = j;
    }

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

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS30S0200100_16 aLambdaS30S0200100_16, Object obj) {
        C698970RNc it = (C698970RNc) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C683860QlJ c683860QlJ = (C683860QlJ) aLambdaS30S0200100_16.l1;
        MapModeKtxKt.runOnUiThread(c683860QlJ, 0L, new ALambdaS34S0300100_16(c683860QlJ, it, aLambdaS30S0200100_16.j2, (Ref.LongRef) aLambdaS30S0200100_16.l0, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S0200100_16 aLambdaS30S0200100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.param("als_lazy_component_register_duration", ((Ref.LongRef) aLambdaS30S0200100_16.l0).element - ((Ref.LongRef) aLambdaS30S0200100_16.l1).element);
        path.param("als_lazy_component_build_duration", aLambdaS30S0200100_16.j2 - ((Ref.LongRef) aLambdaS30S0200100_16.l0).element);
        path.param("als_lazy_component_attach_all_duration", aLambdaS30S0200100_16.j2 - ((Ref.LongRef) aLambdaS30S0200100_16.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS30S0200100_16 aLambdaS30S0200100_16, Object obj) {
        String conversationId;
        ImEditOutData imEditOutData = (ImEditOutData) obj;
        if (imEditOutData != null) {
            imEditOutData.setSendStartTime(aLambdaS30S0200100_16.j2);
        }
        ImMessageEditFlowControl imMessageEditFlowControl = (ImMessageEditFlowControl) aLambdaS30S0200100_16.l1;
        ArrayList arrayList = new ArrayList();
        if (imEditOutData == null || (conversationId = imEditOutData.getConversationId()) == null) {
            conversationId = "";
        }
        arrayList.add(conversationId);
        imMessageEditFlowControl.LIZIZ(imEditOutData, arrayList, (IFlowResultCallback) aLambdaS30S0200100_16.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS30S0200100_16 aLambdaS30S0200100_16, Object obj) {
        C0RGI c0rgi = (C0RGI) obj;
        RecommendMusicModule recommendMusicModule = RecommendMusicModule.LIZ;
        Intrinsics.checkNotNull(c0rgi);
        long j = aLambdaS30S0200100_16.j2;
        recommendMusicModule.getClass();
        RecommendMusicModule.LJ(c0rgi, j, false);
        ((Function1) aLambdaS30S0200100_16.l0).invoke(c0rgi);
        ((Function1) aLambdaS30S0200100_16.l1).invoke(c0rgi);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS30S0200100_16 aLambdaS30S0200100_16, Object obj) {
        Disposable disposable;
        ((Function1) aLambdaS30S0200100_16.l1).invoke(Long.valueOf(aLambdaS30S0200100_16.j2));
        Function1 function1 = (Function1) aLambdaS30S0200100_16.l0;
        RecommendMusicModule.LIZ.getClass();
        function1.invoke(RecommendMusicModule.LIZJ);
        Disposable disposable2 = RecommendMusicModule.LIZLLL;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = RecommendMusicModule.LIZLLL) != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS30S0200100_16 aLambdaS30S0200100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((EditEffectPanelPerfMonitor) aLambdaS30S0200100_16.l1).LJFF().builder());
        creativeMobEvent.appendParam(EditEffectPanelPerfMonitor.LJI((EditEffectPanelPerfMonitor) aLambdaS30S0200100_16.l1, null, null, 14).builder());
        String str = (String) ((Map) aLambdaS30S0200100_16.l0).get("first_screen_count");
        if (str == null) {
            str = "0";
        }
        creativeMobEvent.appendParam("first_screen_count", str);
        ((EditEffectPanelPerfMonitor) aLambdaS30S0200100_16.l1).LIZ(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS30S0200100_16 aLambdaS30S0200100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("prop_id", ((Effect) aLambdaS30S0200100_16.l0).getEffectId());
        boolean z = true;
        creativeMobEvent.appendParam("status", 1);
        RecordDockBarEffectSlotItem.n.getClass();
        if (RecordDockBarEffectSlotItem.p) {
            RecordDockBarEffectSlotItem.p = false;
        } else {
            z = false;
        }
        creativeMobEvent.appendParam("cold_start", Boolean.valueOf(z));
        creativeMobEvent.appendParam("duration", aLambdaS30S0200100_16.j2);
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) aLambdaS30S0200100_16.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) aLambdaS30S0200100_16.l1).F);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS30S0200100_16 aLambdaS30S0200100_16, Object obj) {
        boolean z;
        PublishNoLandingStack publishNoLandingStack;
        ImEditOutData imEditOutData = (ImEditOutData) obj;
        if (imEditOutData != null) {
            imEditOutData.setSendStartTime(aLambdaS30S0200100_16.j2);
            imEditOutData.setNeedSaveToAlbum(((Boolean) ImVideoPublishExperimentWrapper.LIZJ.getValue()).booleanValue());
            IMProxy.get().getShootPublishShare().LJIIIIZZ(imEditOutData);
            ImShootEditFlowControl imShootEditFlowControl = (ImShootEditFlowControl) aLambdaS30S0200100_16.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImCompileFlowControl no edit compileCost ");
            sb.append(imEditOutData.getCompileCost());
            imShootEditFlowControl.LIZIZ(StringBuilderCache.release(sb));
            IFlowResultCallback iFlowResultCallback = (IFlowResultCallback) aLambdaS30S0200100_16.l0;
            String shootWay = ((ImShootEditFlowControl) aLambdaS30S0200100_16.l1).LIZ().getEditReportModel().getShootWay();
            ((ImShootEditFlowControl) aLambdaS30S0200100_16.l1).getClass();
            FlowPage flowPage = FlowPage.EDITOR;
            ((ImShootEditFlowControl) aLambdaS30S0200100_16.l1).getClass();
            IFlowResultCallback.DefaultImpls.onResult$default(iFlowResultCallback, shootWay, flowPage, "IMShootEditFlowControl", true, 0, new ImEditFlowResult(imEditOutData, false), null, 64, null);
            InterfaceC675770QVw interfaceC675770QVw = (InterfaceC675770QVw) ServiceManager.get().getService(InterfaceC675770QVw.class);
            ImShootEditFlowControl imShootEditFlowControl2 = (ImShootEditFlowControl) aLambdaS30S0200100_16.l1;
            interfaceC675770QVw.LIZ(imShootEditFlowControl2.LIZ(), imShootEditFlowControl2.a);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mango/edit, old stack is null? ");
            FlowConfig flowConfig = ((ImShootEditFlowControl) aLambdaS30S0200100_16.l1).c.getCreationData().getFlowConfig();
            if (flowConfig != null && flowConfig.getPublishNoLandingStack() != null) {
                z = false;
            } else {
                z = true;
            }
            sb2.append(z);
            IMLog.i(StringBuilderCache.release(sb2));
            FlowConfig flowConfig2 = ((ImShootEditFlowControl) aLambdaS30S0200100_16.l1).c.getCreationData().getFlowConfig();
            if (flowConfig2 != null && (publishNoLandingStack = flowConfig2.getPublishNoLandingStack()) != null) {
                publishNoLandingStack.processActivityStack(true, AFLambdaS371S0000000_16.get$arr$(439));
            }
        } else {
            ImShootEditFlowControl imShootEditFlowControl3 = (ImShootEditFlowControl) aLambdaS30S0200100_16.l1;
            imShootEditFlowControl3.getClass();
            MapModeKtxKt.runOnUiThread(imShootEditFlowControl3, 0L, new ALambdaS847S0100000_16(imShootEditFlowControl3, 1027));
            ((ImShootEditFlowControl) aLambdaS30S0200100_16.l1).LIZIZ("ImCompileFlowControl toastError ");
        }
        ImShootEditFlowControl imShootEditFlowControl4 = (ImShootEditFlowControl) aLambdaS30S0200100_16.l1;
        imShootEditFlowControl4.getClass();
        MapModeKtxKt.runOnUiThread(imShootEditFlowControl4, 0L, AFLambdaS314S0000000_16.get$arr$(774));
        ImShootEditFlowControlKt.LIZ("ImShootFlowControlUIEditor.CallbackTAG");
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x026e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS30S0200100_16 r22, java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 653
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS30S0200100_16.invoke$1(kotlin.jvm.internal.ALambdaS30S0200100_16, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0200100_16(long j, ImMessageEditFlowControl imMessageEditFlowControl, IFlowResultCallback iFlowResultCallback, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = imMessageEditFlowControl;
        this.l0 = iFlowResultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0200100_16(long j, QuickShootRecordNextAction quickShootRecordNextAction, C695040R7z c695040R7z, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = quickShootRecordNextAction;
        this.l0 = c695040R7z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0200100_16(long j, ImShootEditFlowControl imShootEditFlowControl, IFlowResultCallback iFlowResultCallback, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = imShootEditFlowControl;
        this.l0 = iFlowResultCallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS30S0200100_16) (LINE:67436547) kotlin.jvm.internal.ALambdaS30S0200100_16.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS30S0200100_16) (LINE:67436549) kotlin.jvm.internal.ALambdaS30S0200100_16.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS30S0200100_16, kotlin.jvm.internal.Lambda] */
    public ALambdaS30S0200100_16(long j, long j2, Function1<? super C0RGI, Unit> function1, Function1<? super C0RGI, Unit> function12) {
        long j3;
        Object obj;
        lambda.$t = function12;
        lambda.j2 = j3;
        lambda.l0 = obj;
        lambda.l1 = function1;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS30S0200100_16) (LINE:67502087) kotlin.jvm.internal.ALambdaS30S0200100_16.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS30S0200100_16(Function1 function1, Function1<? super Long, Unit> function12, long j, Function1<? super C0RGI, Unit> function13) {
        Object obj;
        super(1);
        this.$t = function13;
        this.l1 = function1;
        this.j2 = function12;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0200100_16(C683860QlJ c683860QlJ, long j, Ref.LongRef longRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = c683860QlJ;
        this.j2 = j;
        this.l0 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS30S0200100_16) (LINE:67633159) kotlin.jvm.internal.ALambdaS30S0200100_16.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS30S0200100_16(EditEffectPanelPerfMonitor editEffectPanelPerfMonitor, EditEffectPanelPerfMonitor editEffectPanelPerfMonitor2, long j, Map<String, String> map) {
        Object obj;
        super(1);
        this.$t = map;
        this.l1 = editEffectPanelPerfMonitor;
        this.j2 = editEffectPanelPerfMonitor2;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0200100_16(Effect effect, long j, ShortVideoContext shortVideoContext, int i) {
        super(1);
        this.$t = i;
        this.l0 = effect;
        this.j2 = j;
        this.l1 = shortVideoContext;
    }
}
