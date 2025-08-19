package com.bytedance.aweme.fluent.inflater;

import X.C20302414Pj;
import X.InterfaceC1301930jsK;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.aweme.fluent.view.FluentCostComponent;
import com.bytedance.aweme.fluent.view.IFluentView;
import java.util.HashMap;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS455S0000000_41;

/* loaded from: classes37.dex */
public final class FluentCleanFactory implements InterfaceC1301930jsK {
    public static final HashMap<String, Function2<Context, AttributeSet, View>> LIZ;

    static {
        HashMap<String, Function2<Context, AttributeSet, View>> map = new HashMap<>();
        LIZ = map;
        map.put("RelativeLayout", AFLambdaS455S0000000_41.get$arr$(10));
        map.put("TextView", AFLambdaS455S0000000_41.get$arr$(13));
        map.put("SeekBar", AFLambdaS455S0000000_41.get$arr$(14));
        map.put("ProgressBar", AFLambdaS455S0000000_41.get$arr$(15));
        map.put("FrameLayout", AFLambdaS455S0000000_41.get$arr$(16));
        map.put("LinearLayout", AFLambdaS455S0000000_41.get$arr$(17));
        map.put("ScrollView", AFLambdaS455S0000000_41.get$arr$(18));
        map.put("TableLayout", AFLambdaS455S0000000_41.get$arr$(19));
        map.put("AbsoluteLayout", AFLambdaS455S0000000_41.get$arr$(20));
        map.put("GridLayout", AFLambdaS455S0000000_41.get$arr$(0));
        map.put("ListView", AFLambdaS455S0000000_41.get$arr$(1));
        map.put("SearchView", AFLambdaS455S0000000_41.get$arr$(2));
        map.put("Button", AFLambdaS455S0000000_41.get$arr$(3));
        map.put("EditText", AFLambdaS455S0000000_41.get$arr$(4));
        map.put("ImageButton", AFLambdaS455S0000000_41.get$arr$(5));
        map.put("ImageView", AFLambdaS455S0000000_41.get$arr$(6));
        map.put("RadioGroup", AFLambdaS455S0000000_41.get$arr$(7));
        map.put("CheckBox", AFLambdaS455S0000000_41.get$arr$(8));
        map.put("RadioButton", AFLambdaS455S0000000_41.get$arr$(9));
        map.put("ToggleButton", AFLambdaS455S0000000_41.get$arr$(11));
        map.put("View", AFLambdaS455S0000000_41.get$arr$(12));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1301930jsK
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewInvoke;
        View view2 = null;
        view2 = null;
        if (C20302414Pj.LIZJ) {
            HashMap<String, Function2<Context, AttributeSet, View>> map = LIZ;
            if (map != null) {
                if (map.containsKey(str)) {
                    long jNanoTime = System.nanoTime();
                    Function2<Context, AttributeSet, View> function2 = map.get(str);
                    if (function2 != null && (viewInvoke = function2.invoke(context, attributeSet)) != 0) {
                        IFluentView iFluentView = (IFluentView) viewInvoke;
                        FluentCostComponent mFluentCostComponent = iFluentView.getMFluentCostComponent();
                        if (mFluentCostComponent != null) {
                            mFluentCostComponent.setMCreateCost$fluentlib_release((System.nanoTime() - jNanoTime) / 1000);
                        }
                        FluentCostComponent mFluentCostComponent2 = iFluentView.getMFluentCostComponent();
                        view2 = viewInvoke;
                        if (mFluentCostComponent2 != null) {
                            mFluentCostComponent2.updateScene$fluentlib_release();
                            view2 = viewInvoke;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.aweme.fluent.view.IFluentView");
                    }
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
            }
        }
        return view2;
    }
}
