package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.commenttab;

import X.C0KG3;
import X.C1200500hEj;
import X.C1207240hPb;
import X.C1207750hQQ;
import X.C1209980hU1;
import X.C1210030hU6;
import X.C882050YcC;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.SearchAiEntityViewModel;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiEvaluationTabPresenter extends C882050YcC<C1207240hPb<C1209980hU1>> {
    public int c = R.id.cmw;

    @Override // X.C882050YcC
    public final void T(C1207240hPb<C1209980hU1> c1207240hPb) {
        FragmentActivity activity;
        C1207240hPb<C1209980hU1> model = c1207240hPb;
        Intrinsics.checkNotNullParameter(model, "model");
        C1209980hU1 c1209980hU1 = model.c;
        if (c1209980hU1 == null) {
            String str = this.a;
            Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
            C1200500hEj.LJIIIIZZ(str, "onBind, commentTabInfo is null!");
            return;
        }
        String str2 = this.a;
        Intrinsics.checkNotNullExpressionValue(str2, "<get-TAG>(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind, commentTabInfo: ");
        sb.append(c1209980hU1);
        C1200500hEj.LIZIZ(str2, StringBuilderCache.release(sb));
        Fragment fragment = model.b;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            SearchAiEntityViewModel.f.getClass();
            final SearchAiEntityViewModel searchAiEntityViewModelLIZ = C0KG3.LIZ(activity);
            if (searchAiEntityViewModelLIZ == null) {
                String str3 = this.a;
                Intrinsics.checkNotNullExpressionValue(str3, "<get-TAG>(...)");
                C1200500hEj.LJIIIIZZ(str3, "onBind, activity is finish!");
                return;
            }
            TextView textView = (TextView) getQuery().findViewByIdFromParent(R.id._3f8_res_0x7f0abf50);
            if (textView != null) {
                textView.setText(c1209980hU1.getTitle());
                if (Build.VERSION.SDK_INT >= 28) {
                    textView.setTypeface(Typeface.create(textView.getTypeface(), LivePhotoEditExperiments.DEFAULT, false));
                }
                List<C1210030hU6> listLIZIZ = c1209980hU1.LIZIZ();
                if (listLIZIZ != null && listLIZIZ.size() >= 2) {
                    U(R.id.cmw, listLIZIZ.get(0), activity);
                    U(R.id.cgk, listLIZIZ.get(1), activity);
                    C1207750hQQ c1207750hQQ = searchAiEntityViewModelLIZ.a;
                    if (c1207750hQQ != null) {
                        c1207750hQQ.LJIJJ = listLIZIZ.get(0).LIZIZ();
                        c1207750hQQ.LJIJJLI = listLIZIZ.get(1).LIZIZ();
                    }
                    RadioGroup radioGroup = (RadioGroup) getQuery().findViewByIdFromParent(R.id.v88);
                    if (radioGroup != null) {
                        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.0hU7
                            @Override // android.widget.RadioGroup.OnCheckedChangeListener
                            public final void onCheckedChanged(RadioGroup radioGroup2, int i) {
                                SearchAiEntityViewModel.EvaluationTab checkedTab;
                                this.LIZ.c = i;
                                if (i != R.id.cmw && i == R.id.cgk) {
                                    checkedTab = SearchAiEntityViewModel.EvaluationTab.COMPLAINT;
                                } else {
                                    checkedTab = SearchAiEntityViewModel.EvaluationTab.RECOMMEND;
                                }
                                SearchAiEntityViewModel searchAiEntityViewModel = searchAiEntityViewModelLIZ;
                                searchAiEntityViewModel.getClass();
                                Intrinsics.checkNotNullParameter(checkedTab, "checkedTab");
                                searchAiEntityViewModel.d.setValue(checkedTab);
                            }
                        });
                        return;
                    }
                    String str4 = this.a;
                    Intrinsics.checkNotNullExpressionValue(str4, "<get-TAG>(...)");
                    C1200500hEj.LJIIIIZZ(str4, "onBind, rg_evaluation_tabs View is null!");
                    return;
                }
                String str5 = this.a;
                Intrinsics.checkNotNullExpressionValue(str5, "<get-TAG>(...)");
                C1200500hEj.LJII(str5, "onBind, tabs illegality");
                View viewFindViewByIdFromParent = getQuery().findViewByIdFromParent(R.id.v88);
                if (viewFindViewByIdFromParent == null) {
                    return;
                }
                viewFindViewByIdFromParent.setVisibility(8);
                return;
            }
            String str6 = this.a;
            Intrinsics.checkNotNullExpressionValue(str6, "<get-TAG>(...)");
            C1200500hEj.LJIIIIZZ(str6, "onBind, tvTitle get null!");
            return;
        }
        String str7 = this.a;
        Intrinsics.checkNotNullExpressionValue(str7, "<get-TAG>(...)");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onBind, activity is null! fragment: ");
        sb2.append(model.b);
        C1200500hEj.LJIIIIZZ(str7, StringBuilderCache.release(sb2));
    }

    public final void U(int i, C1210030hU6 c1210030hU6, final FragmentActivity fragmentActivity) {
        boolean z;
        final AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) getQuery().findViewByIdFromParent(i);
        if (appCompatRadioButton != null) {
            if (i == this.c) {
                z = true;
            } else {
                z = false;
            }
            appCompatRadioButton.setChecked(z);
            Locale locale = Locale.getDefault();
            String strLJIIIIZZ = SearchTool.LJIIIIZZ(R.string.__res_0x7f1104bb);
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "";
            }
            String str = String.format(locale, strLJIIIIZZ, Arrays.copyOf(new Object[]{c1210030hU6.LIZ(), Integer.valueOf(c1210030hU6.LIZIZ())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            appCompatRadioButton.setText(str);
            final Function2<View, Boolean, Unit> function2 = new Function2<View, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.commenttab.AiEvaluationTabPresenter$bindTabData$1$listener$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(View view, Boolean bool) {
                    Typeface typefaceCreate;
                    boolean zBooleanValue = bool.booleanValue();
                    Intrinsics.checkNotNullParameter(view, "<unused var>");
                    String str2 = this.this$0.a;
                    Intrinsics.checkNotNullExpressionValue(str2, "<get-TAG>(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bindTabData onCheckedChanged[");
                    sb.append((Object) appCompatRadioButton.getText());
                    sb.append("], isChecked: ");
                    sb.append(zBooleanValue);
                    C1200500hEj.LIZIZ(str2, StringBuilderCache.release(sb));
                    if (zBooleanValue) {
                        appCompatRadioButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f0605a5));
                    } else {
                        appCompatRadioButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.TextSecondary));
                    }
                    if (Build.VERSION.SDK_INT >= 28) {
                        AppCompatRadioButton appCompatRadioButton2 = appCompatRadioButton;
                        if (zBooleanValue) {
                            typefaceCreate = Typeface.create(appCompatRadioButton2.getTypeface(), LivePhotoEditExperiments.DEFAULT, false);
                        } else {
                            typefaceCreate = Typeface.create(appCompatRadioButton2.getTypeface(), 400, false);
                        }
                        appCompatRadioButton2.setTypeface(typefaceCreate);
                    }
                    return Unit.INSTANCE;
                }
            };
            function2.invoke(appCompatRadioButton, Boolean.valueOf(appCompatRadioButton.isChecked()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(appCompatRadioButton, new CompoundButton.OnCheckedChangeListener(function2) { // from class: X.0hU8
                public final /* synthetic */ Function2 a;

                {
                    Intrinsics.checkNotNullParameter(function2, "function");
                    this.a = function2;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final /* synthetic */ void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                    this.a.invoke(compoundButton, Boolean.valueOf(z2));
                }
            });
            return;
        }
        String str2 = this.a;
        Intrinsics.checkNotNullExpressionValue(str2, "<get-TAG>(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindTabData, [");
        sb.append(c1210030hU6.LIZ());
        sb.append("] get null!");
        C1200500hEj.LJIIIIZZ(str2, StringBuilderCache.release(sb));
    }
}
