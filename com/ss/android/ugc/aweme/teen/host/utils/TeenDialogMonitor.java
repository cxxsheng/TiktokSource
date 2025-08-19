package com.ss.android.ugc.aweme.teen.host.utils;

import X.C335401Bt;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes22.dex */
public final class TeenDialogMonitor {
    public static final TeenDialogMonitor INSTANCE = new TeenDialogMonitor();
    public static int LIZ;

    public static boolean LIZIZ(Activity activity) {
        String name = activity.getClass().getName();
        Intrinsics.checkNotNull(name);
        if (StringsKt__StringsJVMKt.startsWith$default(name, "com.ss.android.ugc.aweme.teen", false, 2, null)) {
            return true;
        }
        if (!C335401Bt.LIZ().LJFF().contains(activity.getClass().getSimpleName())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d3, code lost:
    
        r6 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void monitorDialogShow(final android.app.Dialog r8) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor.monitorDialogShow(android.app.Dialog):void");
    }

    public static void LIZ(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getChildCount() > 0) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TextView) {
                    TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    CharSequence text = textView.getText();
                    if (text != null && text.length() != 0) {
                        arrayList.add(textView.getText().toString());
                    }
                } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ListView) {
                    ListAdapter adapter = ((ListView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getAdapter();
                    if (adapter != null) {
                        int count = adapter.getCount();
                        for (int i2 = 0; i2 < count; i2++) {
                            arrayList.add(adapter.getItem(i2).toString());
                        }
                    }
                } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                    INSTANCE.getClass();
                    LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, arrayList);
                }
            }
        }
    }

    public static void LIZJ(String str, String str2, String str3, String str4) {
        String name;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            name = topActivity.getClass().getName();
        } else {
            name = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("intercept_type", str);
        eventMapBuilderNewBuilder.appendParam("dialog_name", str2);
        eventMapBuilderNewBuilder.appendParam("dialog_owner_activity", str3);
        eventMapBuilderNewBuilder.appendParam("dialog_top_activity", name);
        eventMapBuilderNewBuilder.appendParam("dialog_content", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_intercept_dialog_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor", "com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor", "reportDialogIntercepted", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
