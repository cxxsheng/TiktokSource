package kotlin.jvm.internal;

import X.C1429820nCb;
import X.C1482800oa3;
import X.InterfaceC1438920nRH;
import X.InterfaceC1458630nx4;
import X.InterfaceC1482660oZp;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.livesdk.chatroom.ui.EditIntroductionFragment;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS237S1100000_30 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;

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
    public ALambdaS237S1100000_30(String str, JsBridge2 jsBridge2, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = jsBridge2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S1100000_30(String str, EditIntroductionFragment editIntroductionFragment, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = editIntroductionFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS237S1100000_30 aLambdaS237S1100000_30, Object obj, Object obj2) {
        Sticker sticker = (Sticker) obj;
        InterfaceC1438920nRH interfaceC1438920nRH = (InterfaceC1438920nRH) aLambdaS237S1100000_30.l1;
        String str = aLambdaS237S1100000_30.s0;
        Intrinsics.checkNotNull(sticker);
        interfaceC1438920nRH.LIZIZ(sticker, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS237S1100000_30(InterfaceC1438920nRH interfaceC1438920nRH, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = interfaceC1438920nRH;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS237S1100000_30 aLambdaS237S1100000_30, Object obj, Object obj2) throws JSONException {
        String str;
        C1429820nCb c1429820nCb;
        String str2 = (String) obj;
        String str3 = (String) obj2;
        if (str2 != null && str2.length() != 0) {
            InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
            String str4 = aLambdaS237S1100000_30.s0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", aLambdaS237S1100000_30.s0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append('.');
            sb.append(str3);
            jSONObject.put("method", StringBuilderCache.release(sb));
            JSONObject jSONObject2 = new JSONObject();
            AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(((JsBridge2) aLambdaS237S1100000_30.l1).LIZJ.LIZ());
            if (annieBizConfig == null || (c1429820nCb = annieBizConfig.LIZIZ) == null || (str = c1429820nCb.LIZ) == null) {
                str = "88888";
            }
            jSONObject2.put("virtual_aid", str);
            interfaceC1458630nx4LJZ.LIZIZ(null, "host_method_call", str4, jSONObject, null, null, jSONObject2, 0, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS237S1100000_30 aLambdaS237S1100000_30, Object obj, Object obj2) {
        Editable editableText;
        Editable editableText2;
        int selectionStart;
        Drawable drawable = (Drawable) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        ImageSpan imageSpan = new ImageSpan(drawable, aLambdaS237S1100000_30.s0);
        SpannableString spannableString = new SpannableString(aLambdaS237S1100000_30.s0);
        int selectionStart2 = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, imageSpan, 0, aLambdaS237S1100000_30.s0.length(), 33);
        EditText editText = ((EditIntroductionFragment) aLambdaS237S1100000_30.l1).mEditView;
        if (editText != null && (editableText2 = editText.getEditableText()) != null) {
            EditText editText2 = ((EditIntroductionFragment) aLambdaS237S1100000_30.l1).mEditView;
            if (editText2 != null) {
                selectionStart = editText2.getSelectionStart();
            } else {
                selectionStart = 0;
            }
            editableText2.insert(selectionStart, spannableString);
        }
        EditText editText3 = ((EditIntroductionFragment) aLambdaS237S1100000_30.l1).mEditView;
        if (editText3 != null && (editableText = editText3.getEditableText()) != null) {
            EditText editText4 = ((EditIntroductionFragment) aLambdaS237S1100000_30.l1).mEditView;
            if (editText4 != null) {
                selectionStart2 = editText4.getSelectionStart();
            }
            editableText.insert(selectionStart2, "\n");
        }
        return Unit.INSTANCE;
    }
}
