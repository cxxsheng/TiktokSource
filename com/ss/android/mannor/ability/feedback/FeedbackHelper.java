package com.ss.android.mannor.ability.feedback;

import X.C1782870wO2;
import X.C1782890wO4;
import X.C1782900wO5;
import X.C1782920wO7;
import X.C1782930wO8;
import X.C1783230wOc;
import X.C21505118z8;
import Y.ACListenerS34S0300000_35;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.view.Window;
import android.view.WindowManager;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS448S0000000_35;
import kotlin.jvm.internal.ALambdaS258S0300000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class FeedbackHelper {
    public static final FeedbackHelper INSTANCE = new FeedbackHelper();
    public static List<C1782900wO5> reportItems = CollectionsKt__CollectionsKt.emptyList();
    public static String TAG = "FeedbackHelper";

    public final List<C1782900wO5> getReportItems() {
        return reportItems;
    }

    public final String getTAG() {
        return TAG;
    }

    public final void setTAG(String str) {
        TAG = str;
    }

    public final void setReportItems(List<C1782900wO5> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        reportItems = list;
    }

    @JvmStatic
    public static final void init(C1782930wO8 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Function3<? super Context, ? super C1783230wOc, ? super Function1<? super C1782890wO4, Unit>, Unit> function3 = C1782920wO7.LIZ;
        if (C1782920wO7.LIZ != null) {
            return;
        }
        C1782920wO7.LIZ = (AnonymousClass1) new Function3<Context, C1783230wOc, Function1<? super C1782890wO4, ? extends Unit>, Unit>() { // from class: com.ss.android.mannor.ability.feedback.FeedbackHelper.init.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Context context, C1783230wOc c1783230wOc, Function1<? super C1782890wO4, ? extends Unit> function1) {
                WindowManager.LayoutParams attributes;
                Context context2 = context;
                C1783230wOc params = c1783230wOc;
                final Function1<? super C1782890wO4, ? extends Unit> function12 = function1;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(params, "params");
                Dialog dialog = new Dialog(context2);
                dialog.setContentView(R.layout.__res_0x7f0d4474);
                Window window = dialog.getWindow();
                if (window != null && (attributes = window.getAttributes()) != null) {
                    attributes.width = -1;
                }
                Window window2 = dialog.getWindow();
                if (window2 != null) {
                    window2.setBackgroundDrawable(new ColorDrawable(0));
                }
                dialog.setCancelable(true);
                dialog.setCanceledOnTouchOutside(true);
                List<C1782900wO5> reportItems2 = FeedbackHelper.INSTANCE.getReportItems();
                if (reportItems2.isEmpty()) {
                    C21505118z8.LIZ.LIZ();
                    reportItems2 = CollectionsKt__CollectionsKt.emptyList();
                }
                List<C1782900wO5> list = reportItems2;
                if (true ^ list.isEmpty()) {
                    Context context3 = dialog.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "dialog.context");
                    C1782870wO2 c1782870wO2 = new C1782870wO2(context3, list, new ALambdaS258S0300000_35(params, (C1783230wOc) dialog, (Dialog) function12, (Function1<? super C1782890wO4, Unit>) 3));
                    dialog.findViewById(R.id.j88).setVisibility(0);
                    dialog.findViewById(R.id._0da_res_0x7f0aabe9).setVisibility(0);
                    ((GridView) dialog.findViewById(R.id.j88)).setAdapter((ListAdapter) c1782870wO2);
                } else {
                    dialog.findViewById(R.id._0da_res_0x7f0aabe9).setVisibility(8);
                    dialog.findViewById(R.id.j88).setVisibility(8);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dialog.findViewById(R.id._0aw_res_0x7f0aab86), new ACListenerS34S0300000_35(params, dialog, function12, 2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dialog.findViewById(R.id._0dr_res_0x7f0aabfb), new ACListenerS34S0300000_35(params, dialog, function12, 3));
                dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0wO6
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        Function1 function13 = function12;
                        if (function13 != null) {
                            function13.invoke(new C1782890wO4(0));
                        }
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dialog.findViewById(R.id._0cl_res_0x7f0aabcc), new ACListenerS34S0300000_35(params, dialog, function12, 4));
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                return Unit.INSTANCE;
            }
        };
        C1782920wO7.LIZIZ = new ALambdaS866S0100000_35(config, 226);
        C1782920wO7.LIZJ = AFLambdaS448S0000000_35.get$arr$(4);
        C1782920wO7.LIZLLL = AFLambdaS448S0000000_35.get$arr$(5);
    }

    public final List<C1782900wO5> getReportItems(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                int iOptInt = jSONObject.optInt("reason_type_id");
                String strOptString = jSONObject.optString("text");
                Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"text\")");
                arrayList.add(new C1782900wO5(iOptInt, strOptString));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.man1.abi.fee2.FeedbackHelper", "getReportItems", "java/lang/Exception", ProfileManager.VERSION);
        }
        return arrayList;
    }
}
