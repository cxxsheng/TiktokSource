package com.bytedance.android.marketing.sdk.api;

import X.InterfaceC2339261Gan;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes7.dex */
public interface IMarketingServiceV2 {

    public static final class DefaultImpls {
    }

    String LIZ(ServiceBuilder serviceBuilder, long j, Map<String, ? extends Object> map, String str, String str2);

    String LIZIZ();

    Function1<Map<String, ? extends Object>, Map<String, Object>> LIZJ();

    void LIZLLL(Context context, String str, Object obj, String str2, String str3, String str4);

    String LJ(ServiceBuilder serviceBuilder, Function2<? super String, ? super String, Unit> function2);

    void LJFF(String str, FrameLayout frameLayout, InterfaceC2339261Gan interfaceC2339261Gan, String str2, String str3, Map<String, ? extends Object> map);

    void LJI(Context context, String str);

    void LJII(Function1<? super Map<String, ? extends Object>, ? extends Map<String, ? extends Object>> function1);

    void changeComponentVisible(Context context, String str, boolean z);
}
