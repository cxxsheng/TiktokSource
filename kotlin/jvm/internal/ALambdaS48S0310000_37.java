package kotlin.jvm.internal;

import X.C1910210zhQ;
import X.C1910400zhj;
import X.C1912220zkf;
import X.C1916390zrO;
import X.C1916670zrq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoUpdateData;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.log.error.BODY_UPDATE_ERROR;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class ALambdaS48S0310000_37 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS48S0310000_37 aLambdaS48S0310000_37) {
        if (aLambdaS48S0310000_37.z3) {
            LynxView lynxView = (LynxView) aLambdaS48S0310000_37.l1;
            if (lynxView != null) {
                lynxView.attachEngineToUIThread();
            }
        } else {
            LynxView lynxView2 = (LynxView) aLambdaS48S0310000_37.l1;
            if (lynxView2 != null) {
                lynxView2.detachEngineFromUIThread();
            }
        }
        ((JavaOnlyMap) aLambdaS48S0310000_37.l2).putInt("code", 1);
        ((Callback) aLambdaS48S0310000_37.l0).invoke((JavaOnlyMap) aLambdaS48S0310000_37.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS48S0310000_37 aLambdaS48S0310000_37) {
        try {
            String str = ((DitoUpdateData) aLambdaS48S0310000_37.l2).LIZIZ;
            int iHashCode = str.hashCode();
            if (iHashCode != -934610812) {
                if (iHashCode != -838846263) {
                    if (iHashCode == 1845399899 && str.equals("loadMore")) {
                        C1910210zhQ c1910210zhQ = (C1910210zhQ) aLambdaS48S0310000_37.l0;
                        DitoUpdateData ditoUpdateData = (DitoUpdateData) aLambdaS48S0310000_37.l2;
                        c1910210zhQ.notifyItemRangeInserted(ditoUpdateData.LIZJ, ditoUpdateData.LIZLLL);
                    }
                } else if (str.equals("update")) {
                    C1910210zhQ c1910210zhQ2 = (C1910210zhQ) aLambdaS48S0310000_37.l0;
                    DitoUpdateData ditoUpdateData2 = (DitoUpdateData) aLambdaS48S0310000_37.l2;
                    c1910210zhQ2.notifyItemRangeChanged(ditoUpdateData2.LIZJ, ditoUpdateData2.LIZLLL);
                }
            } else if (str.equals("remove")) {
                C1910210zhQ c1910210zhQ3 = (C1910210zhQ) aLambdaS48S0310000_37.l0;
                DitoUpdateData ditoUpdateData3 = (DitoUpdateData) aLambdaS48S0310000_37.l2;
                c1910210zhQ3.notifyItemRangeRemoved(ditoUpdateData3.LIZJ, ditoUpdateData3.LIZLLL);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.co.man.DitoUpdateData$update$doUpdate$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateType:");
            sb.append(((DitoUpdateData) aLambdaS48S0310000_37.l2).LIZIZ);
            sb.append(",startIndex:");
            sb.append(((DitoUpdateData) aLambdaS48S0310000_37.l2).LIZJ);
            sb.append(",length:");
            sb.append(((DitoUpdateData) aLambdaS48S0310000_37.l2).LIZLLL);
            sb.append(",adapterSize:");
            sb.append(((ArrayList) ((C1910210zhQ) aLambdaS48S0310000_37.l0).c).size());
            sb.append(",fixIllegalState:");
            sb.append(aLambdaS48S0310000_37.z3);
            DitoExtUtilsKt.LJIIJ((DitoViewModel) aLambdaS48S0310000_37.l1, BODY_UPDATE_ERROR.LIZ, StringBuilderCache.release(sb), new LinkedHashMap(), e, null);
            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" DitoUpdateData ");
            sb2.append(e);
            c1916670zrq.e("dito_log", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS48S0310000_37 aLambdaS48S0310000_37) {
        try {
            String str = ((com.bytedance.locallife.dito.core.manager.DitoUpdateData) aLambdaS48S0310000_37.l2).LIZIZ;
            int iHashCode = str.hashCode();
            if (iHashCode != -934610812) {
                if (iHashCode != -838846263) {
                    if (iHashCode == 1845399899 && str.equals("loadMore")) {
                        C1910400zhj c1910400zhj = (C1910400zhj) aLambdaS48S0310000_37.l0;
                        com.bytedance.locallife.dito.core.manager.DitoUpdateData ditoUpdateData = (com.bytedance.locallife.dito.core.manager.DitoUpdateData) aLambdaS48S0310000_37.l2;
                        c1910400zhj.notifyItemRangeInserted(ditoUpdateData.LIZJ, ditoUpdateData.LIZLLL);
                    }
                } else if (str.equals("update")) {
                    C1910400zhj c1910400zhj2 = (C1910400zhj) aLambdaS48S0310000_37.l0;
                    com.bytedance.locallife.dito.core.manager.DitoUpdateData ditoUpdateData2 = (com.bytedance.locallife.dito.core.manager.DitoUpdateData) aLambdaS48S0310000_37.l2;
                    c1910400zhj2.notifyItemRangeChanged(ditoUpdateData2.LIZJ, ditoUpdateData2.LIZLLL);
                }
            } else if (str.equals("remove")) {
                C1910400zhj c1910400zhj3 = (C1910400zhj) aLambdaS48S0310000_37.l0;
                com.bytedance.locallife.dito.core.manager.DitoUpdateData ditoUpdateData3 = (com.bytedance.locallife.dito.core.manager.DitoUpdateData) aLambdaS48S0310000_37.l2;
                c1910400zhj3.notifyItemRangeRemoved(ditoUpdateData3.LIZJ, ditoUpdateData3.LIZLLL);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.dit.co.man.DitoUpdateData$update$doUpdate$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateType:");
            sb.append(((com.bytedance.locallife.dito.core.manager.DitoUpdateData) aLambdaS48S0310000_37.l2).LIZIZ);
            sb.append(",startIndex:");
            sb.append(((com.bytedance.locallife.dito.core.manager.DitoUpdateData) aLambdaS48S0310000_37.l2).LIZJ);
            sb.append(",length:");
            sb.append(((com.bytedance.locallife.dito.core.manager.DitoUpdateData) aLambdaS48S0310000_37.l2).LIZLLL);
            sb.append(",adapterSize:");
            sb.append(((ArrayList) ((C1910400zhj) aLambdaS48S0310000_37.l0).c).size());
            sb.append(",fixIllegalState:");
            sb.append(aLambdaS48S0310000_37.z3);
            C1912220zkf.LJIIJ((com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aLambdaS48S0310000_37.l1, com.bytedance.locallife.dito.log.error.BODY_UPDATE_ERROR.LIZ, StringBuilderCache.release(sb), new LinkedHashMap(), e, null);
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" DitoUpdateData ");
            sb2.append(e);
            c1916390zrO.e("dito_log", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0310000_37(boolean z, LynxView lynxView, JavaOnlyMap javaOnlyMap, Callback callback, int i) {
        super(0);
        this.$t = i;
        this.z3 = z;
        this.l1 = lynxView;
        this.l2 = javaOnlyMap;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0310000_37(DitoUpdateData ditoUpdateData, C1910210zhQ c1910210zhQ, boolean z, DitoViewModel ditoViewModel, int i) {
        super(0);
        this.$t = i;
        this.l2 = ditoUpdateData;
        this.l0 = c1910210zhQ;
        this.z3 = z;
        this.l1 = ditoViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S0310000_37(com.bytedance.locallife.dito.core.manager.DitoUpdateData ditoUpdateData, C1910400zhj c1910400zhj, boolean z, com.bytedance.locallife.dito.core.viewmodel.DitoViewModel ditoViewModel, int i) {
        super(0);
        this.$t = i;
        this.l2 = ditoUpdateData;
        this.l0 = c1910400zhj;
        this.z3 = z;
        this.l1 = ditoViewModel;
    }
}
