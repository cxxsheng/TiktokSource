package com.ss.android.ugc.aweme.feed.danmaku.ui.setting;

import X.C08D4;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class DQSGroupModule extends QUIModule {
    public final List<C08D4> a;
    public final boolean b;
    public final Map<String, Function1<Map<String, ? extends Object>, QUIModule>> c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DQSGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QPresenter() { // from class: X.08ee
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                List<View> children = DitoUIUtils.INSTANCE.getChildren(getView());
                if (!(children instanceof Collection) || !children.isEmpty()) {
                    Iterator<T> it = children.iterator();
                    while (it.hasNext()) {
                        if (((View) it.next()).getVisibility() == 0) {
                            return;
                        }
                    }
                }
                getView().setVisibility(8);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        Object objInvoke;
        List<C08D4> list = this.a;
        ArrayList arrayList = new ArrayList();
        for (C08D4 c08d4 : list) {
            Function1 function1 = (Function1) ((LinkedHashMap) this.c).get(c08d4.LIZ);
            if (function1 != null && (objInvoke = function1.invoke(c08d4.LIZIZ)) != null) {
                arrayList.add(objInvoke);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        view.setTag(R.id.if__res_0x7f0a3a84, Boolean.valueOf(this.b));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        RoundedLinearLayout roundedLinearLayout = new RoundedLinearLayout(context, null);
        roundedLinearLayout.setOrientation(1);
        roundedLinearLayout.setBackgroundColor(-1);
        roundedLinearLayout.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        float f = 6;
        marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundedLinearLayout, marginLayoutParams);
        return roundedLinearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DQSGroupModule(List<C08D4> items, boolean z) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(items, "items");
        this.a = items;
        this.b = z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.c = linkedHashMap;
        linkedHashMap.put("close", AFLambdaS378S0000000_20.get$arr$(104));
        linkedHashMap.put("alpha", AFLambdaS378S0000000_20.get$arr$(105));
        linkedHashMap.put("font_size", AFLambdaS378S0000000_20.get$arr$(106));
        linkedHashMap.put("speed", AFLambdaS378S0000000_20.get$arr$(107));
        linkedHashMap.put("show_line_count", AFLambdaS378S0000000_20.get$arr$(108));
        linkedHashMap.put("blocking_words", AFLambdaS378S0000000_20.get$arr$(109));
        linkedHashMap.put("danmaku_list", AFLambdaS378S0000000_20.get$arr$(110));
        linkedHashMap.put("danmaku_management", AFLambdaS378S0000000_20.get$arr$(111));
        linkedHashMap.put("smart_mode_switch", AFLambdaS378S0000000_20.get$arr$(112));
        linkedHashMap.put("close_danmaku_for_all_video", AFLambdaS378S0000000_20.get$arr$(103));
    }
}
