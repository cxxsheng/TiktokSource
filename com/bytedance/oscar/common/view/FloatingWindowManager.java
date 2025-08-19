package com.bytedance.oscar.common.view;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class FloatingWindowManager {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;
    public static final FloatingWindowManager LIZJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FloatingWindowManager.class), "lifecycle", "getLifecycle()Lcom/bytedance/oscar/common/view/FloatingActivityLifecycle;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LIZJ = new FloatingWindowManager();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(119));
    }

    @JvmStatic
    public static final boolean LIZ(Activity activity) {
        Window window = activity.getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "activity.window.decorView");
        IBinder windowToken = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWindowToken();
        FWindow.LJI.getClass();
        List listLIZIZ = FWindow.LIZIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        Iterator it = listLIZIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        Iterator it2 = CollectionsKt___CollectionsKt.toList(arrayList).iterator();
        int i = 0;
        while (true) {
            if (it2.hasNext()) {
                if (Intrinsics.areEqual(it2.next(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        FWindow.LJI.getClass();
        List listLIZ = FWindow.LIZ();
        IBinder iBinder = ((WindowManager.LayoutParams) listLIZ.get(i)).token;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listLIZ) {
            if (true ^ ((WindowManager.LayoutParams) obj).getTitle().equals("Oscar")) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((WindowManager.LayoutParams) it3.next()).token);
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            Object next = it4.next();
            if (Intrinsics.areEqual(next, windowToken) || next == null || Intrinsics.areEqual(next, iBinder)) {
                arrayList4.add(next);
            }
        }
        if (arrayList4.size() <= 1) {
            return false;
        }
        return true;
    }
}
