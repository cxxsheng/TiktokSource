package com.ss.android.ugc.aweme.teen.host.utils;

import X.C335401Bt;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes22.dex */
public final class TeenPopupWindowMonitor {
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
                    LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, arrayList);
                }
            }
        }
    }

    public static void LIZJ(String str, String str2, String str3, String str4, String str5) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new TeenPopupWindowMonitor$reportWindowIntercepted$1(str, str2, str3, str4, str5, null), 2, null);
    }
}
