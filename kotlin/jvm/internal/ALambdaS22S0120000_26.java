package kotlin.jvm.internal;

import X.C0Z1B;
import X.C1172620gVl;
import X.C1175810gau;
import X.C1181120gjT;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.ui.SearchIntermediateView;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes20.dex */
public class ALambdaS22S0120000_26 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S0120000_26 aLambdaS22S0120000_26, Object obj, Object obj2) {
        String str;
        ((Boolean) obj).booleanValue();
        String str2 = (String) obj2;
        ((SearchResultFragment) aLambdaS22S0120000_26.l0).f.setText("");
        ((SearchResultFragment) aLambdaS22S0120000_26.l0).f.setCursorVisible(true);
        ((SearchResultFragment) aLambdaS22S0120000_26.l0).getClass();
        if (!SearchResultFragment.LW()) {
            ((SearchResultFragment) aLambdaS22S0120000_26.l0).MX(null, null);
        } else {
            SearchResultFragment searchResultFragment = (SearchResultFragment) aLambdaS22S0120000_26.l0;
            SearchIntermediateView searchIntermediateView = searchResultFragment.p;
            if (searchIntermediateView != null && searchIntermediateView.getOpenSugFromState() == 2) {
                str = "result_page";
            } else {
                str = "middle_page";
            }
            searchResultFragment.MX("page", str);
        }
        C1181120gjT.LIZLLL("SearchLog", "handleBackPressed return true, 当前在Sug页面, 返回中间页.");
        ((SearchResultFragment) aLambdaS22S0120000_26.l0).CW("sug", "square", str2, aLambdaS22S0120000_26.z2, aLambdaS22S0120000_26.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S0120000_26 aLambdaS22S0120000_26, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        if (Intrinsics.areEqual(str, "drawer")) {
            ((SearchResultFragment) aLambdaS22S0120000_26.l0).A.Tl1();
        }
        EditText editText = ((SearchResultFragment) aLambdaS22S0120000_26.l0).f;
        if (editText != null) {
            SearchTool.LIZ(new ALambdaS857S0100000_26(editText, 152));
            editText.getText().clearSpans();
            editText.setText("");
            editText.setSelection(editText.length());
        }
        SearchResultParam searchResultParam = ((SearchResultFragment) aLambdaS22S0120000_26.l0).G3;
        if (searchResultParam != null) {
            searchResultParam.setKeyword("");
        }
        C1172620gVl c1172620gVlZW = ((SearchResultFragment) aLambdaS22S0120000_26.l0).ZW();
        if (c1172620gVlZW != null) {
            c1172620gVlZW.Yk1("", "update_keyword");
        }
        FragmentActivity activity = ((SearchResultFragment) aLambdaS22S0120000_26.l0).getActivity();
        if (activity != null) {
            C0Z1B.LIZIZ(activity, AFLambdaS384S0000000_26.get$arr$(25));
        }
        C1181120gjT.LIZLLL("SearchLog", "handleBackPressed return true, 当前在结果页, 返回中间页.");
        ((SearchResultFragment) aLambdaS22S0120000_26.l0).getClass();
        if (SearchResultFragment.LW()) {
            ((SearchResultFragment) aLambdaS22S0120000_26.l0).MX("page", "result_page");
        }
        ((SearchResultFragment) aLambdaS22S0120000_26.l0).DX();
        ((SearchResultFragment) aLambdaS22S0120000_26.l0).CW("result", "square", str, aLambdaS22S0120000_26.z2, aLambdaS22S0120000_26.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S0120000_26 aLambdaS22S0120000_26, Object obj, Object obj2) {
        SearchResultParam searchResultParamLJJ;
        String keyword;
        String string;
        ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        ((SearchResultFragment) aLambdaS22S0120000_26.l0).setCurrentState(2);
        ((SearchResultFragment) aLambdaS22S0120000_26.l0).f.setCursorVisible(false);
        ((SearchResultFragment) aLambdaS22S0120000_26.l0).aW(true);
        C1175810gau c1175810gauVW = ((SearchResultFragment) aLambdaS22S0120000_26.l0).VW();
        String str2 = "";
        if (c1175810gauVW != null) {
            Editable text = ((SearchResultFragment) aLambdaS22S0120000_26.l0).f.getText();
            if (text == null || (string = text.toString()) == null) {
                string = "";
            }
            c1175810gauVW.NV(string);
        }
        SearchResultFragment searchResultFragment = (SearchResultFragment) aLambdaS22S0120000_26.l0;
        if (!searchResultFragment.jX(searchResultFragment.LJJ())) {
            SearchResultFragment searchResultFragment2 = (SearchResultFragment) aLambdaS22S0120000_26.l0;
            if (!searchResultFragment2.kX(searchResultFragment2.LJJ())) {
                if (((SearchResultFragment) aLambdaS22S0120000_26.l0).LJJ() != null && (searchResultParamLJJ = ((SearchResultFragment) aLambdaS22S0120000_26.l0).LJJ()) != null && (keyword = searchResultParamLJJ.getKeyword()) != null) {
                    str2 = keyword;
                }
                if (!TextUtils.isEmpty(str2)) {
                    ((SearchResultFragment) aLambdaS22S0120000_26.l0).f.setText(str2);
                }
            }
        }
        C1181120gjT.LIZLLL("SearchLog", "handleBackPressed return true, 当前在来自于结果页的Sug页面, 返回结果页.");
        ((SearchResultFragment) aLambdaS22S0120000_26.l0).CW("sug", "result", str, aLambdaS22S0120000_26.z2, aLambdaS22S0120000_26.z1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0120000_26(SearchResultFragment searchResultFragment, boolean z, boolean z2, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchResultFragment;
        this.z2 = z;
        this.z1 = z2;
    }
}
