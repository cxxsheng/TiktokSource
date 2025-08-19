package kotlin.jvm.internal;

import X.C1754050vdY;
import X.C1859830yOA;
import X.C19305510Xy;
import Y.ACallableS12S0210000_12;
import Y.AConsumerS99S0100000_12;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.abtest.ImBizCellTopStatusMigrationExp;
import com.ss.android.ugc.aweme.im.abtest.ImCancelTopSortOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListStore;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectPanelData;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.CSBBoxSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.WorkBenchSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh.TimeUpdateTask;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.ExternalSessionStickTopManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostDraftComponent;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.gamora.VEFileDownloadListenerWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS125S0110000_12 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS125S0110000_12 aLambdaS125S0110000_12) {
        if (aLambdaS125S0110000_12.z1) {
            TimeUpdateTask timeUpdateTask = (TimeUpdateTask) aLambdaS125S0110000_12.l0;
            QmiHandler.removeCallbacks2(timeUpdateTask.c, timeUpdateTask.f);
        } else {
            ((TimeUpdateTask) aLambdaS125S0110000_12.l0).LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS125S0110000_12 aLambdaS125S0110000_12) {
        int i;
        MutableLiveData<Integer> mutableLiveData = ((VEFileDownloadListenerWrapper) aLambdaS125S0110000_12.l0).LJFF;
        if (aLambdaS125S0110000_12.z1) {
            i = 1;
        } else {
            i = 2;
        }
        mutableLiveData.setValue(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS125S0110000_12 aLambdaS125S0110000_12) {
        IAVDraftService iAVDraftServiceDraftService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAVDraftServiceDraftService = orNull.draftService()) != null) {
            PostDraftComponent postDraftComponent = (PostDraftComponent) aLambdaS125S0110000_12.l0;
            boolean z = aLambdaS125S0110000_12.z1;
            postDraftComponent.getClass();
            C19305510Xy.LIZ("PostDraftComponent <loadDraftBox> start");
            Task.call(new ACallableS12S0210000_12(iAVDraftServiceDraftService, postDraftComponent, z, 1), iAVDraftServiceDraftService.executor());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS125S0110000_12 aLambdaS125S0110000_12) {
        long jLongValue;
        Object first = null;
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "fetchSocialEffectListByNetwork set value", null);
        if (Intrinsics.areEqual(((EffectPanelData) aLambdaS125S0110000_12.l0).getFromNet(), Boolean.TRUE)) {
            jLongValue = System.currentTimeMillis();
        } else {
            Pair pair = (Pair) ((LinkedHashMap) EffectListStore.LIZIZ).get(Boolean.valueOf(aLambdaS125S0110000_12.z1));
            if (pair != null) {
                jLongValue = ((Number) pair.getSecond()).longValue();
            } else {
                jLongValue = 0;
            }
        }
        Map<Boolean, Pair<EffectPanelData, Long>> map = EffectListStore.LIZIZ;
        map.put(Boolean.valueOf(aLambdaS125S0110000_12.z1), new Pair<>(aLambdaS125S0110000_12.l0, Long.valueOf(jLongValue)));
        LiveData liveData = EffectListStore.LIZ;
        Pair pair2 = (Pair) ((LinkedHashMap) map).get(Boolean.valueOf(aLambdaS125S0110000_12.z1));
        if (pair2 != null) {
            first = pair2.getFirst();
        }
        liveData.setValue(first);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS125S0110000_12 aLambdaS125S0110000_12) {
        if (ImCancelTopSortOptExp.LIZ()) {
            IMModuleTag iMModuleTag = IMModuleTag.UNPINNED_SORTED;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("csbbox pin click ");
            sb.append(((CSBBoxSessionInteract) aLambdaS125S0110000_12.l0).a);
            sb.append(' ');
            sb.append(((CSBBoxSessionInteract) aLambdaS125S0110000_12.l0).i);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (aLambdaS125S0110000_12.z1) {
                C1754050vdY.LJ().LJJZZIII(System.currentTimeMillis(), ((CSBBoxSessionInteract) aLambdaS125S0110000_12.l0).a);
            }
        }
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("CSBBoxSessionInteract_stick_op", true);
        C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
        CSBBoxSessionInteract cSBBoxSessionInteract = new CSBBoxSessionInteract(((CSBBoxSessionInteract) aLambdaS125S0110000_12.l0).l);
        c1859830yOALJIIIIZZ.getClass();
        C1859830yOA.LJIIL(cSBBoxSessionInteract, traceLog);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS125S0110000_12 aLambdaS125S0110000_12) {
        boolean z;
        if (ImBizCellTopStatusMigrationExp.LIZ()) {
            boolean z2 = ExternalSessionStickTopManager.LIZ;
            ExternalSessionStickTopManager.LIZIZ(!aLambdaS125S0110000_12.z1).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS82S0110000_12((WorkBenchSessionInteract) aLambdaS125S0110000_12.l0, aLambdaS125S0110000_12.z1, 13), 53));
        } else {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            if (((WorkBenchSessionInteract) aLambdaS125S0110000_12.l0).i <= 0) {
                z = true;
            } else {
                z = false;
            }
            c1754050vdYLJ.LIZ.storeBoolean("key_workbench_is_stick", z);
            if (ImCancelTopSortOptExp.LIZ()) {
                IMModuleTag iMModuleTag = IMModuleTag.UNPINNED_SORTED;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("work bench pin click ");
                sb.append(((WorkBenchSessionInteract) aLambdaS125S0110000_12.l0).a);
                sb.append(' ');
                sb.append(((WorkBenchSessionInteract) aLambdaS125S0110000_12.l0).i);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (aLambdaS125S0110000_12.z1) {
                    C1754050vdY.LJ().LJJZZIII(System.currentTimeMillis(), ((WorkBenchSessionInteract) aLambdaS125S0110000_12.l0).a);
                }
            }
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("WorkBenchSessionInteract_stick_op", true);
            C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
            WorkBenchSessionInteract workBenchSessionInteract = (WorkBenchSessionInteract) aLambdaS125S0110000_12.l0;
            WorkBenchSessionInteract workBenchSessionInteract2 = new WorkBenchSessionInteract(workBenchSessionInteract.l, workBenchSessionInteract.h);
            c1859830yOALJIIIIZZ.getClass();
            C1859830yOA.LJIIL(workBenchSessionInteract2, traceLog);
            SessionPageEventUtils.LJIILJJIL("workbench_top_click", AFLambdaS309S0000000_12.get$arr$(251), null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0110000_12(boolean z, WorkBenchSessionInteract workBenchSessionInteract, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = workBenchSessionInteract;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0110000_12(boolean z, TimeUpdateTask timeUpdateTask, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = timeUpdateTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0110000_12(PostDraftComponent postDraftComponent, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = postDraftComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0110000_12(CSBBoxSessionInteract cSBBoxSessionInteract, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = cSBBoxSessionInteract;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0110000_12(VEFileDownloadListenerWrapper vEFileDownloadListenerWrapper, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = vEFileDownloadListenerWrapper;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0110000_12(Object obj, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
