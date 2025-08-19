package kotlin.jvm.internal;

import X.C1202560hI3;
import X.C1203200hJ5;
import X.C1203220hJ7;
import X.C897670Z3i;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.creationassistant.CreationAssistantPanel;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.input.creationassistant.AiInputCreationAssistantPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiModuleClickEvent;
import defpackage.t2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes20.dex */
public class ALambdaS143S0201000_26 extends Lambda implements Function2 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS143S0201000_26 aLambdaS143S0201000_26, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        t2 requirementDetail = (t2) obj2;
        Intrinsics.checkNotNullParameter(requirementDetail, "requirementDetail");
        ((C1203220hJ7) aLambdaS143S0201000_26.l0).LIZLLL = Integer.valueOf(iIntValue);
        C1203200hJ5 c1203200hJ5 = ((AiInputCreationAssistantPresenter) aLambdaS143S0201000_26.l1).j;
        if (c1203200hJ5 != null) {
            c1203200hJ5.notifyItemChanged(aLambdaS143S0201000_26.i2);
        }
        SearchAiModuleClickEvent searchAiModuleClickEvent = new SearchAiModuleClickEvent();
        searchAiModuleClickEvent.LJJI("button_type", "click_board_request");
        searchAiModuleClickEvent.LJLJL("help_me_write_panel");
        searchAiModuleClickEvent.LJJI("list_result_type", ((C1203220hJ7) aLambdaS143S0201000_26.l0).LIZJ());
        searchAiModuleClickEvent.LJJI("click_detail", requirementDetail.LIZ());
        searchAiModuleClickEvent.post();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS143S0201000_26 aLambdaS143S0201000_26, Object obj, Object obj2) {
        String enterFrom;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        int iIntValue = ((Number) obj).intValue();
        t2 requirementDetail = (t2) obj2;
        Intrinsics.checkNotNullParameter(requirementDetail, "requirementDetail");
        ((C1203220hJ7) aLambdaS143S0201000_26.l0).LIZLLL = Integer.valueOf(iIntValue);
        C1203200hJ5 c1203200hJ5 = ((CreationAssistantPanel) aLambdaS143S0201000_26.l1).d;
        if (c1203200hJ5 != null) {
            c1203200hJ5.notifyItemChanged(aLambdaS143S0201000_26.i2);
        }
        SearchAiModuleClickEvent searchAiModuleClickEvent = new SearchAiModuleClickEvent();
        searchAiModuleClickEvent.LJJI("button_type", "click_board_request");
        SearchAiViewModel viewModel = ((CreationAssistantPanel) aLambdaS143S0201000_26.l1).getViewModel();
        String str = null;
        if (viewModel != null && (c1202560hI3 = viewModel.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
            enterFrom = enterMobParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        searchAiModuleClickEvent.LJJIJIIJI(enterFrom);
        searchAiModuleClickEvent.LJLJL("help_me_write_panel");
        if (((CreationAssistantPanel) aLambdaS143S0201000_26.l1).getViewModel() != null) {
            str = "ai_chat";
        }
        searchAiModuleClickEvent.LJLJLJ(str);
        searchAiModuleClickEvent.LJJI("list_result_type", ((C1203220hJ7) aLambdaS143S0201000_26.l0).LIZJ());
        searchAiModuleClickEvent.LJJIIZ(C897670Z3i.LIZIZ("a1128.b91781.c403345", ((CreationAssistantPanel) aLambdaS143S0201000_26.l1).getViewModel()));
        searchAiModuleClickEvent.LJJI("click_detail", requirementDetail.LIZ());
        searchAiModuleClickEvent.post();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S0201000_26(C1203220hJ7 c1203220hJ7, CreationAssistantPanel creationAssistantPanel, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c1203220hJ7;
        this.l1 = creationAssistantPanel;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS143S0201000_26(C1203220hJ7 c1203220hJ7, AiInputCreationAssistantPresenter aiInputCreationAssistantPresenter, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c1203220hJ7;
        this.l1 = aiInputCreationAssistantPresenter;
        this.i2 = i;
    }
}
