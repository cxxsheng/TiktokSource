package kotlin.jvm.internal;

import X.AbstractC1103060ehZ;
import X.C1025390cgI;
import X.C1039703vE;
import X.C1103020ehV;
import X.C1126450fJI;
import X.C1131540fRV;
import X.C1131610fRc;
import X.C1132950fTm;
import X.C1132980fTp;
import X.C1132990fTq;
import X.C1134430fWA;
import X.C1134720fWd;
import X.InterfaceC1101920efj;
import X.InterfaceC1102640egt;
import X.InterfaceC1103330ei0;
import X.InterfaceC1133380fUT;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.evade.VideoTaskEvadeRuleManager;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView;
import com.ss.android.ugc.pendant.normalize.NormalizedConstants$Mob$BarType;
import com.ss.android.ugc.pendant_base.ad_coins_task.AdCoinsTaskApplog;
import com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent;
import com.ss.android.ugc.pendant_base.normalize.component.NormalizedPendantAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class ALambdaS43S0310000_25 extends Lambda implements Function0 {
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
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS43S0310000_25 aLambdaS43S0310000_25) {
        ((MainPendantView) aLambdaS43S0310000_25.l2).d2((C1134720fWd) aLambdaS43S0310000_25.l1, aLambdaS43S0310000_25.z3, (Function0) aLambdaS43S0310000_25.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS43S0310000_25 aLambdaS43S0310000_25) {
        ((MainPendantView) aLambdaS43S0310000_25.l2).d2((C1134720fWd) aLambdaS43S0310000_25.l1, aLambdaS43S0310000_25.z3, (Function0) aLambdaS43S0310000_25.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS43S0310000_25 aLambdaS43S0310000_25) {
        C1132950fTm c1132950fTmLJI;
        C1132980fTp c1132980fTpLIZJ = ((C1132990fTq) aLambdaS43S0310000_25.l1).LIZJ();
        if (c1132980fTpLIZJ != null && (c1132950fTmLJI = c1132980fTpLIZJ.LJI()) != null) {
            c1132950fTmLJI.LJIIIZ();
        }
        C1134430fWA.LIZ.getClass();
        C1134430fWA.LJIJI.set(true);
        ((NormalizedPendantAdapter) aLambdaS43S0310000_25.l2).c((C1132990fTq) aLambdaS43S0310000_25.l1);
        ((NormalizedPendantAdapter) aLambdaS43S0310000_25.l2).e((C1132990fTq) aLambdaS43S0310000_25.l1, aLambdaS43S0310000_25.z3, (ICoinAwardExitService) aLambdaS43S0310000_25.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS43S0310000_25 aLambdaS43S0310000_25) {
        NormalizedPendantAdapter normalizedPendantAdapter = (NormalizedPendantAdapter) aLambdaS43S0310000_25.l2;
        normalizedPendantAdapter.g.LJIIJJI(normalizedPendantAdapter.LLZZ());
        final NormalizedPendantAdapter normalizedPendantAdapter2 = (NormalizedPendantAdapter) aLambdaS43S0310000_25.l2;
        NormalizedExtendComponent normalizedExtendComponent = normalizedPendantAdapter2.g;
        final NormalizedExtendData normalizedExtendData = (NormalizedExtendData) aLambdaS43S0310000_25.l0;
        final InterfaceC1133380fUT interfaceC1133380fUT = (InterfaceC1133380fUT) aLambdaS43S0310000_25.l1;
        final boolean z = aLambdaS43S0310000_25.z3;
        normalizedExtendComponent.LLLLZLLLI(normalizedExtendData, new C1126450fJI(normalizedPendantAdapter2, normalizedExtendData, interfaceC1133380fUT, z) { // from class: X.0fTd
            public final InterfaceC1133320fUN LIZ;
            public final InterfaceC1133320fUN LIZIZ;
            public final /* synthetic */ InterfaceC1133380fUT LIZJ;
            public final /* synthetic */ boolean LIZLLL;
            public final /* synthetic */ NormalizedExtendData LJ;
            public final /* synthetic */ NormalizedPendantAdapter LJFF;

            @Override // X.C1126450fJI, X.InterfaceC1133380fUT
            public final InterfaceC1133320fUN LIZLLL() {
                return this.LIZIZ;
            }

            @Override // X.C1126450fJI, X.InterfaceC1133380fUT
            public final InterfaceC1133320fUN LJ() {
                return this.LIZ;
            }

            @Override // X.C1126450fJI, X.InterfaceC1133320fUN
            public final void onFailed() {
                this.LJFF.LLZZLLIL();
                this.LJFF.a();
                InterfaceC1133380fUT interfaceC1133380fUT2 = this.LIZJ;
                if (interfaceC1133380fUT2 != null) {
                    interfaceC1133380fUT2.onFailed();
                }
            }

            @Override // X.C1126450fJI, X.InterfaceC1133320fUN
            public final void LIZJ(boolean z2) {
                this.LJFF.LLZZLLIL();
                this.LJFF.a();
                InterfaceC1133380fUT interfaceC1133380fUT2 = this.LIZJ;
                if (interfaceC1133380fUT2 != null) {
                    interfaceC1133380fUT2.LIZJ(z2);
                }
            }

            @Override // X.C1126450fJI, X.InterfaceC1133320fUN
            public final void LIZIZ(boolean z2) {
                if (this.LIZLLL) {
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("activity_name", this.LJ.LIZIZ), TuplesKt.to("bar_type", NormalizedConstants$Mob$BarType.NOTICE.getType()));
                    Map<String, String> map = this.LJ.LJFF;
                    if (map != null) {
                        mapMutableMapOf.putAll(map);
                    }
                    C1132100fSP.LJIIIZ(mapMutableMapOf);
                    if (Intrinsics.areEqual(this.LJ.LIZIZ, "ad_coins_guide") || Intrinsics.areEqual(this.LJ.LIZIZ, "ad_coins_start_guide")) {
                        AdCoinsTaskApplog.LIZ(AdCoinsTaskApplog.BarType.EXPAND);
                    }
                }
                this.LJFF.LLZZLLIL();
                this.LJFF.a();
                InterfaceC1133380fUT interfaceC1133380fUT2 = this.LIZJ;
                if (interfaceC1133380fUT2 != null) {
                    interfaceC1133380fUT2.LIZIZ(z2);
                }
            }

            {
                InterfaceC1133320fUN interfaceC1133320fUNLJ;
                this.LIZJ = interfaceC1133380fUT;
                this.LIZLLL = z;
                if (interfaceC1133380fUT != null) {
                    interfaceC1133320fUNLJ = interfaceC1133380fUT.LJ();
                } else {
                    interfaceC1133320fUNLJ = null;
                }
                this.LIZ = interfaceC1133320fUNLJ;
                this.LIZIZ = interfaceC1133380fUT != null ? interfaceC1133380fUT.LIZLLL() : null;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS43S0310000_25 aLambdaS43S0310000_25) {
        C1132950fTm c1132950fTmLJI;
        C1132980fTp c1132980fTpLIZJ = ((C1132990fTq) aLambdaS43S0310000_25.l1).LIZJ();
        if (c1132980fTpLIZJ != null && (c1132950fTmLJI = c1132980fTpLIZJ.LJI()) != null) {
            c1132950fTmLJI.LJIIIZ();
        }
        C1134430fWA.LIZ.getClass();
        C1134430fWA.LJIJI.set(true);
        if (aLambdaS43S0310000_25.z3) {
            NormalizedPendantAdapter normalizedPendantAdapter = (NormalizedPendantAdapter) aLambdaS43S0310000_25.l2;
            C1132990fTq c1132990fTq = (C1132990fTq) aLambdaS43S0310000_25.l1;
            normalizedPendantAdapter.getClass();
            if (!NormalizedPendantAdapter.h(c1132990fTq)) {
                ((NormalizedPendantAdapter) aLambdaS43S0310000_25.l2).b((C1132990fTq) aLambdaS43S0310000_25.l1, (InterfaceC1133380fUT) aLambdaS43S0310000_25.l0);
            }
        }
        ((NormalizedPendantAdapter) aLambdaS43S0310000_25.l2).LLZZZIL((C1132990fTq) aLambdaS43S0310000_25.l1, null);
        ((NormalizedPendantAdapter) aLambdaS43S0310000_25.l2).d((C1132990fTq) aLambdaS43S0310000_25.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S0310000_25 aLambdaS43S0310000_25) {
        boolean zBooleanValue;
        ArrayList<C1103020ehV> arrayList = ((BaseRuleManager) aLambdaS43S0310000_25.l2).getMBoundTask().get((ITask) aLambdaS43S0310000_25.l1);
        if (arrayList != null) {
            BaseRuleManager baseRuleManager = (BaseRuleManager) aLambdaS43S0310000_25.l2;
            boolean z = aLambdaS43S0310000_25.z3;
            Function1 function1 = (Function1) aLambdaS43S0310000_25.l0;
            boolean defaultRuleValue = baseRuleManager.getDefaultRuleValue();
            StringBuilder sb = new StringBuilder();
            Iterator<C1103020ehV> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C1103020ehV next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C1103020ehV c1103020ehV = next;
                Boolean bool = (Boolean) c1103020ehV.LIZIZ.LIZ;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                defaultRuleValue = baseRuleManager.operateRule(defaultRuleValue, zBooleanValue);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(' ');
                sb2.append(c1103020ehV.LIZIZ);
                sb2.append(" -> ");
                sb2.append(c1103020ehV.LIZIZ.LIZ);
                sb2.append(" \n");
                sb.append(StringBuilderCache.release(sb2));
            }
            if (!Intrinsics.areEqual(baseRuleManager.getMLastMatchRule(), Boolean.valueOf(defaultRuleValue)) || !z) {
                function1.invoke(Boolean.valueOf(defaultRuleValue));
            }
            String tag = baseRuleManager.getTAG();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append((Object) sb);
            sb3.append(" : mLastMatch ");
            sb3.append(baseRuleManager.getMLastMatchRule());
            sb3.append(" match : ");
            sb3.append(defaultRuleValue);
            ALog.d(tag, StringBuilderCache.release(sb3));
            baseRuleManager.setMLastMatchRule(Boolean.valueOf(defaultRuleValue));
        } else {
            ((Function1) aLambdaS43S0310000_25.l0).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S0310000_25 aLambdaS43S0310000_25) {
        String str;
        C1025390cgI c1025390cgI;
        boolean defaultEvade;
        ArrayList<C1103020ehV> arrayList = ((VideoTaskEvadeRuleManager) aLambdaS43S0310000_25.l2).getMBoundTask().get((ITask) aLambdaS43S0310000_25.l1);
        if (arrayList != null) {
            VideoTaskEvadeRuleManager videoTaskEvadeRuleManager = (VideoTaskEvadeRuleManager) aLambdaS43S0310000_25.l2;
            ITask iTask = (ITask) aLambdaS43S0310000_25.l1;
            Function1 function1 = (Function1) aLambdaS43S0310000_25.l0;
            boolean z = aLambdaS43S0310000_25.z3;
            boolean defaultRuleValue = videoTaskEvadeRuleManager.getDefaultRuleValue();
            Iterator<C1103020ehV> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C1103020ehV next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C1103020ehV c1103020ehV = next;
                Boolean bool = (Boolean) c1103020ehV.LIZIZ.LIZ;
                if (bool != null) {
                    defaultEvade = bool.booleanValue();
                } else {
                    defaultEvade = videoTaskEvadeRuleManager.getDefaultEvade();
                }
                defaultRuleValue = videoTaskEvadeRuleManager.operateRule(defaultRuleValue, defaultEvade);
                String tag = videoTaskEvadeRuleManager.getTAG();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rule ");
                sb.append(c1103020ehV.LIZIZ);
                sb.append(" value ");
                sb.append(c1103020ehV.LIZIZ.LIZ);
                ALog.d(tag, StringBuilderCache.release(sb));
            }
            if (videoTaskEvadeRuleManager.mTaskFinish && defaultRuleValue) {
                ArrayList<C1103020ehV> arrayList2 = videoTaskEvadeRuleManager.getMBoundTask().get(iTask);
                if (arrayList2 != null) {
                    Iterator<C1103020ehV> it2 = arrayList2.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        C1103020ehV next2 = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                        AbstractC1103060ehZ abstractC1103060ehZ = next2.LIZIZ;
                        InterfaceC1101920efj<Boolean> mObserver = videoTaskEvadeRuleManager.getMObserver();
                        if (mObserver != null) {
                            abstractC1103060ehZ.LIZJ(mObserver);
                        }
                    }
                }
                videoTaskEvadeRuleManager.getMBoundTask().remove(iTask);
            }
            C1039703vE.LIZ.getClass();
            Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
            if (obj == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            if (!(obj instanceof InterfaceC1102640egt)) {
                obj = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
            if (interfaceC1103330ei0 == null || (c1025390cgI = (C1025390cgI) interfaceC1103330ei0.getValue()) == null || (str = c1025390cgI.LIZ) == null) {
                str = "";
            }
            if (!Intrinsics.areEqual(videoTaskEvadeRuleManager.getMLastMatchRule(), Boolean.valueOf(defaultRuleValue)) || !Intrinsics.areEqual(videoTaskEvadeRuleManager.mLastPage, str)) {
                function1.invoke(Boolean.valueOf(defaultRuleValue));
                videoTaskEvadeRuleManager.mLastPage = str;
            } else if (z) {
                function1.invoke(Boolean.valueOf(defaultRuleValue));
            }
            videoTaskEvadeRuleManager.setMLastMatchRule(Boolean.valueOf(defaultRuleValue));
        } else {
            ((Function1) aLambdaS43S0310000_25.l0).invoke(Boolean.valueOf(((VideoTaskEvadeRuleManager) aLambdaS43S0310000_25.l2).getDefaultEvade()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d6  */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v2, types: [float] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS43S0310000_25 r13) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS43S0310000_25.invoke$7(kotlin.jvm.internal.ALambdaS43S0310000_25):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0310000_25(NormalizedPendantAdapter normalizedPendantAdapter, NormalizedExtendData normalizedExtendData, InterfaceC1133380fUT interfaceC1133380fUT, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l2 = normalizedPendantAdapter;
        this.l0 = normalizedExtendData;
        this.l1 = interfaceC1133380fUT;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0310000_25(C1132990fTq c1132990fTq, NormalizedPendantAdapter normalizedPendantAdapter, boolean z, ICoinAwardExitService iCoinAwardExitService, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1132990fTq;
        this.l2 = normalizedPendantAdapter;
        this.z3 = z;
        this.l0 = iCoinAwardExitService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS43S0310000_25(C1132990fTq c1132990fTq, boolean z, NormalizedPendantAdapter normalizedPendantAdapter, InterfaceC1133380fUT interfaceC1133380fUT, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1132990fTq;
        this.z3 = z;
        this.l2 = normalizedPendantAdapter;
        this.l0 = interfaceC1133380fUT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS43S0310000_25(C1131610fRc c1131610fRc, C1131610fRc c1131610fRc2, C1131540fRV c1131540fRV, boolean z, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = c1131610fRc;
        this.l0 = c1131610fRc2;
        this.z3 = c1131540fRV;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS43S0310000_25(VideoTaskEvadeRuleManager videoTaskEvadeRuleManager, VideoTaskEvadeRuleManager videoTaskEvadeRuleManager2, ITask iTask, Function1<? super Boolean, Unit> function1, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l2 = videoTaskEvadeRuleManager;
        this.l1 = videoTaskEvadeRuleManager2;
        this.l0 = iTask;
        this.z3 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS43S0310000_25(MainPendantView mainPendantView, MainPendantView mainPendantView2, C1134720fWd c1134720fWd, boolean z, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = mainPendantView;
        this.l1 = mainPendantView2;
        this.z3 = c1134720fWd;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS43S0310000_25(BaseRuleManager baseRuleManager, BaseRuleManager baseRuleManager2, ITask iTask, Function1<? super Boolean, Unit> function1, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l2 = baseRuleManager;
        this.l1 = baseRuleManager2;
        this.l0 = iTask;
        this.z3 = function1;
    }
}
