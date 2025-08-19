package com.ss.android.ugc.aweme.search.voice.component;

import X.AbstractC1163050gGK;
import X.C0ZDI;
import X.C1162890gG4;
import X.C1163810gHY;
import X.C1172740gVx;
import X.C511030JuE;
import X.C788130Up6;
import X.InterfaceC1162990gGE;
import X.InterfaceC1163310gGk;
import Y.AObjectS157S0100000_19;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.VoiceSearchExperiment;
import com.ss.android.ugc.aweme.search.component.SearchComponentContext;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public abstract class AbsVosComponent extends AbstractC1163050gGK implements InterfaceC1162990gGE {
    public int b;
    public int c;
    public final Lazy d;
    public final VoiceSearchExperiment.Config e;

    public abstract void LJIIL(int i, int i2);

    public abstract void LJIILIIL();

    public abstract void LJIILJJIL();

    public abstract void LJIILL(C1172740gVx c1172740gVx);

    public final SearchIntermediateViewModel LIZLLL() {
        return this.a.LIZJ();
    }

    public final VosViewModel LJIIIZ() {
        return (VosViewModel) this.d.getValue();
    }

    public final String LIZJ() {
        String groupId;
        SearchEnterParam searchEnterParam = this.a.LIZIZ().a;
        if (searchEnterParam == null || (groupId = searchEnterParam.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    public final InterfaceC1163310gGk LJ() {
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity fragmentActivity = this.a.LIZ;
        c788130Up6.getClass();
        return (InterfaceC1163310gGk) C788130Up6.LJFF(InterfaceC1163310gGk.class, fragmentActivity);
    }

    public final String LJI() {
        String str;
        C1172740gVx value = LJIIIZ().D.getValue();
        if (value == null || (str = value.LIZ) == null) {
            return "null";
        }
        return str;
    }

    public final String getEnterFrom() {
        String enterSearchFrom;
        SearchEnterParam searchEnterParam = this.a.LIZIZ().a;
        if (searchEnterParam == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
            return "";
        }
        return enterSearchFrom;
    }

    public final String LJIIIIZZ() {
        Integer value = LIZLLL().yl1().getValue();
        if (value != null) {
            if (value.intValue() == 2) {
                if (LJIIIZ().dl1()) {
                    if (this.c == 0) {
                        return "result_page_sug";
                    }
                    return "middle_page_sug";
                }
                return "middle_page";
            }
            if (value.intValue() == 0 && LJIIIZ().cl1()) {
                return "search_result_page";
            }
            return "middle_page";
        }
        return "middle_page";
    }

    public void LJIIJ() {
        int iIntValue;
        InterfaceC1163310gGk interfaceC1163310gGkLJ = LJ();
        if (interfaceC1163310gGkLJ != null) {
            interfaceC1163310gGkLJ.N41(this.a.LIZIZ, new AObjectS157S0100000_19(this, 83));
        }
        Integer value = LIZLLL().yl1().getValue();
        if (value != null && (iIntValue = value.intValue()) == 0) {
            this.c = iIntValue;
            this.b = iIntValue;
        }
        LIZLLL().yl1().observe(this.a.LIZIZ, new C511030JuE(new ALambdaS910S0100000_26(this, 646)));
        LJIIIZ().C.observe(this.a.LIZIZ, new C511030JuE(new ALambdaS910S0100000_26(this, 647)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsVosComponent(SearchComponentContext componentContext) {
        super(componentContext);
        Intrinsics.checkNotNullParameter(componentContext, "componentContext");
        this.b = -1;
        this.c = -1;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(componentContext, 1057));
        VoiceSearchExperiment.Config config = VoiceSearchExperiment.LIZ;
        Intrinsics.checkNotNull(config);
        this.e = config;
        LJIIJ();
    }

    public final boolean LIZIZ(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        VoiceSearchExperiment.Config configZk1 = LJIIIZ().Zk1();
        if (configZk1 != null && configZk1.canSoftVadPrefetch() && Intrinsics.areEqual(this.a.LJ(), LiveAudienceAvatarConfig.DEFAULT) && Intrinsics.areEqual(this.a.LIZ().getTargetTabName(param), "general")) {
            return true;
        }
        return false;
    }

    public final SearchResultParam LIZ(String str) {
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setKeyword(str);
        searchResultParam.setSearchFrom("voice_input_middle_page");
        String str2 = LJIIIZ().c;
        if (StringsKt__StringsKt.isBlank(str2)) {
            str2 = "middle_page";
        }
        searchResultParam.setWordReason(str2);
        searchResultParam.setVosId(LJIIIZ().h);
        searchResultParam.setVosTouchType(LJIIIZ().bl1());
        searchResultParam.setEnterType(LJIIIZ().k);
        Map<String, C0ZDI> map = C1163810gHY.LIZ;
        Intrinsics.checkNotNull(searchResultParam);
        C1162890gG4.LIZLLL(searchResultParam, this.a.LIZ, "voi");
        return searchResultParam;
    }
}
