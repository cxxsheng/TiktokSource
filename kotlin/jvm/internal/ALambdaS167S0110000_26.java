package kotlin.jvm.internal;

import X.C1181120gjT;
import X.C677230Qac;
import android.widget.EditText;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes20.dex */
public class ALambdaS167S0110000_26 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S0110000_26(SearchResultFragment searchResultFragment, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchResultFragment;
        this.z1 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS167S0110000_26 aLambdaS167S0110000_26, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((SearchResultFragment) aLambdaS167S0110000_26.l0).DX();
        SearchResultFragment searchResultFragment = (SearchResultFragment) aLambdaS167S0110000_26.l0;
        boolean z = aLambdaS167S0110000_26.z1;
        searchResultFragment.CW("result", C677230Qac.LIZ(), (String) obj2, z, false);
        FragmentActivity activity = ((SearchResultFragment) aLambdaS167S0110000_26.l0).getActivity();
        if (activity != null) {
            ActivityCompat.finishAfterTransition(activity);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS167S0110000_26 aLambdaS167S0110000_26, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((SearchResultFragment) aLambdaS167S0110000_26.l0).DX();
        SearchResultFragment searchResultFragment = (SearchResultFragment) aLambdaS167S0110000_26.l0;
        boolean z = aLambdaS167S0110000_26.z1;
        searchResultFragment.CW("result", C677230Qac.LIZ(), (String) obj2, z, false);
        C1181120gjT.LIZLLL("SearchLog", "handleBackPressed return true, 当前在结果页, 点击返回 -> 跳过中间页");
        FragmentActivity activity = ((SearchResultFragment) aLambdaS167S0110000_26.l0).getActivity();
        if (activity != null) {
            ActivityCompat.finishAfterTransition(activity);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS167S0110000_26 aLambdaS167S0110000_26, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        ((SearchResultFragment) aLambdaS167S0110000_26.l0).nW(2);
        ((SearchResultFragment) aLambdaS167S0110000_26.l0).kW("open_sug");
        EditText editText = ((SearchResultFragment) aLambdaS167S0110000_26.l0).f;
        if (editText != null) {
            editText.setCursorVisible(true);
        }
        EditText editText2 = ((SearchResultFragment) aLambdaS167S0110000_26.l0).f;
        if (editText2 != null) {
            editText2.setSelection(editText2.getText().length());
        }
        C1181120gjT.LIZLLL("SearchLog", "handleBackPressed return true, 当前在结果页, 返回sug.");
        ((SearchResultFragment) aLambdaS167S0110000_26.l0).DX();
        ((SearchResultFragment) aLambdaS167S0110000_26.l0).CW("result", "sug", str, aLambdaS167S0110000_26.z1, false);
        return Unit.INSTANCE;
    }
}
