package kotlin.jvm.internal;

import X.C0LUS;
import X.C0VSS;
import X.C0ZHL;
import X.C1104540ejx;
import X.C1166630gM6;
import X.C1208220hRB;
import X.C1208230hRC;
import X.C1209290hSu;
import X.C1318500kJ3;
import X.C1IUN;
import X.InterfaceC1208540hRh;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextMarkdownControlPresenter;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.operation.AiChatOperationModule;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage.SearchBarViewHolder;
import com.ss.android.ugc.aweme.service.lite.ISearchGoldService;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public class ALambdaS154S1200000_26 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS154S1200000_26 aLambdaS154S1200000_26) {
        String aid;
        FragmentActivity activity = ((C1318500kJ3) aLambdaS154S1200000_26.l2).LIZIZ.getActivity();
        String str = aLambdaS154S1200000_26.s0;
        C0VSS c0vss = new C0VSS();
        Aweme aweme = ((C1318500kJ3) aLambdaS154S1200000_26.l2).LJIIJJI;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c0vss.LIZ.putString("group_id", aid);
        AccountProxyService.showLogin(activity, "", str, c0vss.LIZ, (AccountProxyService.OnLoginCallback) aLambdaS154S1200000_26.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS154S1200000_26 aLambdaS154S1200000_26) {
        Fragment fragment;
        Map map = (Map) aLambdaS154S1200000_26.l1;
        String strLIZ = C1208230hRC.LIZ(((AiChatOperationModule) aLambdaS154S1200000_26.l2).L0(), aLambdaS154S1200000_26.s0);
        C0ZHL c0zhlB0 = ((AiChatOperationModule) aLambdaS154S1200000_26.l2).B0();
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        C1208220hRB.LIZIZ(fragment, "select_text", strLIZ, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS154S1200000_26 aLambdaS154S1200000_26) {
        InterfaceC1208540hRh interfaceC1208540hRhLJ;
        if (ABManager.getInstance().getBooleanValue(true, "search_ai_chat_monitor_mob_exp", 31744, true) && (!StringsKt__StringsKt.isBlank(aLambdaS154S1200000_26.s0)) && (interfaceC1208540hRhLJ = ((C1209290hSu) aLambdaS154S1200000_26.l1).i.LJ()) != null) {
            AiStatusRecordInfo aiStatusRecordInfoLIZ = ((C1209290hSu) aLambdaS154S1200000_26.l1).i.LIZ();
            Boolean boolLJFF = ((C1209290hSu) aLambdaS154S1200000_26.l1).i.LJFF();
            if (boolLJFF != null) {
                boolLJFF.booleanValue();
            }
            interfaceC1208540hRhLJ.LJII(aiStatusRecordInfoLIZ, ((C1209290hSu) aLambdaS154S1200000_26.l1).n, (C0LUS) ((AiTextMarkdownControlPresenter) aLambdaS154S1200000_26.l2).u.getValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS154S1200000_26 aLambdaS154S1200000_26) {
        String aid;
        TextView textView;
        SearchBarViewHolder searchBarViewHolder = (SearchBarViewHolder) aLambdaS154S1200000_26.l2;
        Aweme aweme = (Aweme) aLambdaS154S1200000_26.l1;
        String aid2 = null;
        Integer numValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        searchBarViewHolder.LJIILJJIL = aid;
        C1IUN c1iun = C1IUN.LIZJ;
        ISearchGoldService iSearchGoldServiceLLLLZI = c1iun.LLLLZI();
        if (C1104540ejx.LIZ()) {
            SearchBarViewHolder searchBarViewHolder2 = (SearchBarViewHolder) aLambdaS154S1200000_26.l2;
            if (searchBarViewHolder2.LJIJJLI == 1) {
                searchBarViewHolder2.LJIIL(aLambdaS154S1200000_26.s0);
                if (C1104540ejx.LIZ == 2) {
                    SearchBarViewHolder searchBarViewHolder3 = (SearchBarViewHolder) aLambdaS154S1200000_26.l2;
                    if (searchBarViewHolder3.LJIIL == null) {
                        View view = searchBarViewHolder3.LIZJ;
                        if (view != null) {
                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ck_res_0x7f0aabcb);
                        } else {
                            textView = null;
                        }
                        searchBarViewHolder3.LJIIL = textView;
                    }
                    SearchBarViewHolder searchBarViewHolder4 = (SearchBarViewHolder) aLambdaS154S1200000_26.l2;
                    TextView textView2 = searchBarViewHolder4.LJIIL;
                    if (textView2 != null) {
                        C1166630gM6 searchTaskModel = c1iun.LLLLZI().getSearchTaskModel();
                        if (searchTaskModel != null) {
                            numValueOf = Integer.valueOf(searchTaskModel.LJII());
                        }
                        textView2.setText(searchBarViewHolder4.LJII(numValueOf));
                    }
                    TextView textView3 = ((SearchBarViewHolder) aLambdaS154S1200000_26.l2).LJIIL;
                    if (textView3 != null) {
                        textView3.setVisibility(0);
                    }
                    LinearLayout linearLayout = ((SearchBarViewHolder) aLambdaS154S1200000_26.l2).LJIILIIL;
                    if (linearLayout != null) {
                        linearLayout.requestLayout();
                    }
                }
            } else {
                searchBarViewHolder2.LJIIIIZZ();
            }
        } else {
            Boolean bool = Boolean.TRUE;
            String str = aLambdaS154S1200000_26.s0;
            Aweme aweme2 = (Aweme) aLambdaS154S1200000_26.l1;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (iSearchGoldServiceLLLLZI.isShowCoinIcon("detail_page", bool, str, aid2)) {
                ((SearchBarViewHolder) aLambdaS154S1200000_26.l2).LJIIL(aLambdaS154S1200000_26.s0);
                LinearLayout linearLayout2 = ((SearchBarViewHolder) aLambdaS154S1200000_26.l2).LJIILIIL;
                if (linearLayout2 != null) {
                    linearLayout2.requestLayout();
                }
            } else {
                ((SearchBarViewHolder) aLambdaS154S1200000_26.l2).LJIIIZ();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS154S1200000_26(String str, String str2, C1209290hSu c1209290hSu, AiTextMarkdownControlPresenter<S> aiTextMarkdownControlPresenter) {
        super(0);
        this.$t = aiTextMarkdownControlPresenter;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = c1209290hSu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS154S1200000_26(Map map, Map<String, ? extends Object> map2, AiChatOperationModule aiChatOperationModule, String str) {
        super(0);
        this.$t = str;
        this.l1 = map;
        this.l2 = map2;
        this.s0 = aiChatOperationModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1200000_26(SearchBarViewHolder searchBarViewHolder, Aweme aweme, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = searchBarViewHolder;
        this.l1 = aweme;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S1200000_26(C1318500kJ3 c1318500kJ3, String str, AccountProxyService.OnLoginCallback onLoginCallback, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1318500kJ3;
        this.s0 = str;
        this.l1 = onLoginCallback;
    }
}
