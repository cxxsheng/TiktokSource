package com.ss.android.ugc.aweme.viewopt;

import X.C0W70;
import X.C0W71;
import X.C0W7H;
import Y.AConsumerS107S0100000_20;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.viewopt.SystemFlagMerger;
import com.ss.android.ugc.aweme.viewopt.SystemFlagMergerFreq;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SystemFlagMerger {
    public static Disposable LIZIZ;
    public static final HashMap<String, C0W70> LIZ = new HashMap<>();
    public static final C0W7H LIZJ = new C0W71() { // from class: X.0W7H
        @Override // X.C0W71
        public final void onChanged(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            Disposable disposable = SystemFlagMerger.LIZIZ;
            if (disposable == null || disposable.isDisposed()) {
                SystemFlagMerger.LIZIZ = Observable.just(1).delay(((Number) SystemFlagMergerFreq.LIZ.getValue()).intValue() * 16, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(196), 85));
            }
        }
    };

    public static void LJFF() {
        Iterator<Map.Entry<String, C0W70>> it = LIZ.entrySet().iterator();
        while (it.hasNext()) {
            C0W70 value = it.next().getValue();
            Function0<Integer> function0 = value.LIZLLL;
            if (function0 != null) {
                int iIntValue = function0.invoke().intValue();
                value.LIZIZ = iIntValue;
                value.LIZJ = iIntValue;
            }
        }
    }

    public static int LIZJ(Object target) {
        Intrinsics.checkNotNullParameter(target, "target");
        C0W70 c0w70 = LIZ.get("systemUiVisibility");
        if (c0w70 == null) {
            return -1;
        }
        Function1<Object, Boolean> function1 = c0w70.LJFF;
        if (function1 != null && !function1.invoke(target).booleanValue()) {
            return -1;
        }
        return c0w70.LIZJ;
    }

    public static void LIZLLL(final Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        HashMap<String, C0W70> map = LIZ;
        C0W70 c0w70 = new C0W70("windowAttrs");
        c0w70.LIZLLL = new ALambdaS841S0100000_10(window, 130);
        c0w70.LJ = new ALambdaS904S0100000_20(window, 337);
        c0w70.LJFF = new ALambdaS886S0100000_2(window, 412);
        C0W7H c0w7h = LIZJ;
        c0w70.LJI = c0w7h;
        map.put("windowAttrs", c0w70);
        C0W70 c0w702 = new C0W70("systemUiVisibility");
        c0w702.LIZLLL = new ALambdaS851S0100000_20(window, 812);
        c0w702.LJ = new ALambdaS904S0100000_20(window, 338);
        c0w702.LJFF = new Function1<Object, Boolean>() { // from class: com.ss.android.ugc.aweme.viewopt.SystemFlagMerger$init$2$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Object it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)));
            }
        };
        c0w702.LJI = c0w7h;
        map.put("systemUiVisibility", c0w702);
    }

    public static boolean LIZ(int i, Object target) {
        Intrinsics.checkNotNullParameter(target, "target");
        C0W70 c0w70 = LIZ.get("windowAttrs");
        if (c0w70 == null) {
            return false;
        }
        Function1<Object, Boolean> function1 = c0w70.LJFF;
        if (function1 != null && !function1.invoke(target).booleanValue()) {
            return false;
        }
        c0w70.LIZ(i, i);
        return true;
    }

    public static boolean LIZIZ(int i, Object target) {
        Intrinsics.checkNotNullParameter(target, "target");
        C0W70 c0w70 = LIZ.get("windowAttrs");
        if (c0w70 == null) {
            return false;
        }
        Function1<Object, Boolean> function1 = c0w70.LJFF;
        if (function1 != null && !function1.invoke(target).booleanValue()) {
            return false;
        }
        c0w70.LIZ(0, i);
        return true;
    }

    public static boolean LJ(int i, int i2, String key, Object target) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(target, "target");
        C0W70 c0w70 = LIZ.get(key);
        if (c0w70 == null) {
            return false;
        }
        Function1<Object, Boolean> function1 = c0w70.LJFF;
        if (function1 != null && !function1.invoke(target).booleanValue()) {
            return false;
        }
        c0w70.LIZ(i, i2);
        return true;
    }
}
