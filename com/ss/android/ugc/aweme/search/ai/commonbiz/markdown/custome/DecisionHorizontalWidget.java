package com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.custome;

import X.C1200500hEj;
import X.C1209290hSu;
import X.C1209390hT4;
import android.net.Uri;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import io.noties.markwon.html.customdata.ICustomDataSpan;
import io.noties.markwon.html.customdata.ICustomDataWidget;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class DecisionHorizontalWidget implements ICustomDataWidget {
    public final FrameLayout a;
    public final Lazy b;

    @Override // io.noties.markwon.html.customdata.ICustomDataWidget
    public final void onRecycle() {
        ICustomDataWidget.DefaultImpls.onRecycle(this);
    }

    public final View LIZIZ() {
        return (View) this.b.getValue();
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataWidget
    public final View asView() {
        View viewLIZIZ = LIZIZ();
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "<get-view>(...)");
        return viewLIZIZ;
    }

    public DecisionHorizontalWidget(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 324));
    }

    @Override // io.noties.markwon.html.customdata.ICustomDataWidget
    public final Size onReuse(TextView textView, ICustomDataSpan iCustomDataSpan, Map<String, ? extends Object> map) {
        return ICustomDataWidget.DefaultImpls.onReuse(this, textView, iCustomDataSpan, map);
    }

    public final void LIZJ(String str, String str2, String str3, C1209290hSu c1209290hSu, String str4) {
        Object objCreateFailure;
        String str5;
        String str6;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        Object obj;
        String string7;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Map<String, Object> map = null;
        if (StringsKt__StringsKt.isBlank(str)) {
            C1200500hEj.LJ("DecisionHorizontalWidget", "jumpSchema: jumpSchema is blank!", null);
            return;
        }
        try {
            objCreateFailure = Uri.parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.commonbiz.mar4.custome.DecisionHorizontalWidget", "jusc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String strValueOf = String.valueOf(objCreateFailure);
        if (c1209290hSu != null) {
            map = c1209290hSu.e;
        }
        Objects.toString(map);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(LIZIZ().getContext(), strValueOf);
        smartRouteBuildRoute.withParam("related_keyword", str2);
        smartRouteBuildRoute.withParam("extra_log_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("enter_from_button", str3)));
        if (c1209290hSu != null) {
            Map<String, String> map2 = c1209290hSu.h;
            String str7 = "";
            if (map2 == null || (str5 = map2.get("ai_entity_search_scene")) == null) {
                str5 = "";
            }
            if (!Intrinsics.areEqual(str5, "ai_entity")) {
                str6 = "general_search";
            } else {
                str6 = "search_result";
            }
            smartRouteBuildRoute.withParam("enter_from", str6);
            Map<String, Object> map3 = c1209290hSu.e;
            if (map3 == null || (obj7 = map3.get("group_id")) == null || (string = obj7.toString()) == null) {
                string = "";
            }
            smartRouteBuildRoute.withParam("group_id", string);
            Map<String, Object> map4 = c1209290hSu.e;
            if (map4 == null || (obj6 = map4.get("search_result_id")) == null || (string2 = obj6.toString()) == null) {
                string2 = "";
            }
            smartRouteBuildRoute.withParam("search_result_id", string2);
            Map<String, Object> map5 = c1209290hSu.e;
            if (map5 == null || (obj5 = map5.get("list_item_id")) == null || (string3 = obj5.toString()) == null) {
                string3 = "";
            }
            smartRouteBuildRoute.withParam("list_item_id", string3);
            Map<String, Object> map6 = c1209290hSu.e;
            if (map6 == null || (obj4 = map6.get("log_pb")) == null || (string4 = obj4.toString()) == null) {
                string4 = "";
            }
            smartRouteBuildRoute.withParam("log_pb", string4);
            Map<String, Object> map7 = c1209290hSu.e;
            if (map7 == null || (obj3 = map7.get("impr_id")) == null || (string5 = obj3.toString()) == null) {
                string5 = "";
            }
            smartRouteBuildRoute.withParam("impr_id", string5);
            Map<String, Object> map8 = c1209290hSu.e;
            if (map8 == null || (obj2 = map8.get("is_aladdin")) == null || (string6 = obj2.toString()) == null) {
                string6 = "";
            }
            smartRouteBuildRoute.withParam("is_aladdin", string6);
            Map<String, Object> map9 = c1209290hSu.e;
            if (map9 != null && (obj = map9.get("search_id")) != null && (string7 = obj.toString()) != null) {
                str7 = string7;
            }
            smartRouteBuildRoute.withParam("pre_general_search_id", str7);
            smartRouteBuildRoute.withParam("ai_entity_search_scene", str5);
            if (Intrinsics.areEqual(str5, "general_search")) {
                str5 = "douyin_ai_card_offline";
            } else if (Intrinsics.areEqual(str5, "ai_entity")) {
                str5 = "ai_chat_integration";
            }
            smartRouteBuildRoute.withParam("token_type", str5);
        } else {
            C1200500hEj.LJIIIIZZ("DecisionHorizontalWidget", "jumpSchema: textComponentModel is null!");
        }
        smartRouteBuildRoute.withParam("enter_method", "ai_entity_words");
        smartRouteBuildRoute.withParam("title_text", str4);
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02db  */
    @Override // io.noties.markwon.html.customdata.ICustomDataWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Size bindData(android.widget.TextView r24, android.text.Spanned r25, io.noties.markwon.html.customdata.ICustomDataSpan r26, int r27, java.util.Map<java.lang.String, ? extends java.lang.Object> r28) {
        /*
            Method dump skipped, instructions count: 742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.custome.DecisionHorizontalWidget.bindData(android.widget.TextView, android.text.Spanned, io.noties.markwon.html.customdata.ICustomDataSpan, int, java.util.Map):android.util.Size");
    }

    public static final void LIZ(DecisionTitleMobEvent decisionTitleMobEvent, DecisionHorizontalWidget decisionHorizontalWidget, String str, C1209290hSu c1209290hSu, C1209390hT4 c1209390hT4, String str2) {
        String str3;
        Map<String, Object> map;
        String strLIZJ;
        decisionHorizontalWidget.getClass();
        if (Intrinsics.areEqual(str, "ai_entity")) {
            str3 = "search_result";
        } else {
            str3 = "general_search";
        }
        decisionTitleMobEvent.LJJIJIIJI(str3);
        Map<String, Object> map2 = null;
        if (c1209290hSu != null) {
            map = c1209290hSu.e;
        } else {
            map = null;
        }
        decisionTitleMobEvent.LJJLIIIJL(String.valueOf(map));
        if (c1209390hT4 != null) {
            strLIZJ = c1209390hT4.LIZJ();
        } else {
            strLIZJ = null;
        }
        decisionTitleMobEvent.LJJZ(strLIZJ);
        decisionTitleMobEvent.LJJIIJ("a1128.b91781.c32539");
        if (c1209290hSu != null) {
            map2 = c1209290hSu.e;
        }
        decisionTitleMobEvent.LJJ(map2, false);
        decisionTitleMobEvent.LJJI("title_content", str2);
        Intrinsics.checkNotNull(decisionTitleMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.custome.DecisionTitleMobEvent");
    }
}
