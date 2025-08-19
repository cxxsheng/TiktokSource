package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity;

import X.C0KG3;
import X.C1207750hQQ;
import androidx.lifecycle.ViewModel;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes20.dex */
public final class SearchAiEntityViewModel extends ViewModel {
    public static final C0KG3 f = new C0KG3();
    public C1207750hQQ a;
    public long b;
    public Job c;
    public final MutableStateFlow<EvaluationTab> d;
    public final StateFlow<EvaluationTab> e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EvaluationTab {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EvaluationTab[] $VALUES;
        public static final EvaluationTab COMPLAINT;
        public static final EvaluationTab RECOMMEND;

        public static EnumEntries<EvaluationTab> getEntries() {
            return $ENTRIES;
        }

        public static EvaluationTab[] values() {
            return (EvaluationTab[]) $VALUES.clone();
        }

        static {
            EvaluationTab evaluationTab = new EvaluationTab("RECOMMEND", 0);
            RECOMMEND = evaluationTab;
            EvaluationTab evaluationTab2 = new EvaluationTab("COMPLAINT", 1);
            COMPLAINT = evaluationTab2;
            EvaluationTab[] evaluationTabArr = {evaluationTab, evaluationTab2};
            $VALUES = evaluationTabArr;
            $ENTRIES = EnumEntriesKt.enumEntries(evaluationTabArr);
        }

        public static EvaluationTab valueOf(String str) {
            return (EvaluationTab) Enum.valueOf(EvaluationTab.class, str);
        }

        public EvaluationTab(String str, int i) {
        }
    }

    public SearchAiEntityViewModel() {
        MutableStateFlow<EvaluationTab> MutableStateFlow = StateFlowKt.MutableStateFlow(EvaluationTab.RECOMMEND);
        this.d = MutableStateFlow;
        this.e = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final void Yk1(Function1<? super EvaluationTab, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Job job = this.c;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        EvaluationTab checkedTab = EvaluationTab.RECOMMEND;
        Intrinsics.checkNotNullParameter(checkedTab, "checkedTab");
        this.d.setValue(checkedTab);
        this.c = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new SearchAiEntityViewModel$collectTabCheck$1(this, block, null), 2, null);
    }
}
