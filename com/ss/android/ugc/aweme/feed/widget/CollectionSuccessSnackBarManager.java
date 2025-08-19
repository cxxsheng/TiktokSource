package com.ss.android.ugc.aweme.feed.widget;

import X.C1043940dAD;
import X.C1084110eD0;
import X.C194945118q;
import X.C194946118r;
import X.C194953118y;
import X.C19853012fF;
import X.C300630Bje;
import android.app.Activity;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class CollectionSuccessSnackBarManager implements ViewPager.OnPageChangeListener {
    public static final CollectionSuccessSnackBarManager a;
    public static final Lazy b;
    public static final List<Function0<Unit>> c;
    public static final Lazy d;

    public final void LIZJ() {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Subscribe
    public final void onShareDialogEvent(C1084110eD0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    static {
        CollectionSuccessSnackBarManager collectionSuccessSnackBarManager = new CollectionSuccessSnackBarManager();
        a = collectionSuccessSnackBarManager;
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(307));
        c = new ArrayList();
        d = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(308));
        EventBusWrapper.register(collectionSuccessSnackBarManager);
        ActivityStack.addAppBackGroundListener(C194953118y.a);
        new WeakReference(null);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        LIZJ();
    }

    @Subscribe
    public final void onCommentDialogEvent(C1043940dAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public static void LIZ(Function0 function0) {
        if (Intrinsics.areEqual(d.getValue(), ThreadMethodProxy.currentThread())) {
            function0.invoke();
            return;
        }
        Object value = b.getValue();
        ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(function0, (Function0<Unit>) 274);
        value.getClass();
        C19853012fF.LIZJ(aLambdaS869S0100000_38);
    }

    public final void LIZIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        float fLIZJ = C300630Bje.LIZJ(currentActivity, enterFrom);
        C194945118q c194945118q = new C194945118q(currentActivity);
        c194945118q.LJIJI = C300630Bje.LIZIZ(currentActivity);
        c194945118q.LJIJJ = (int) UIUtils.dip2Px(currentActivity, 48.0f);
        c194945118q.LIZIZ(R.drawable.__res_0x7f081448);
        c194945118q.LJ = c194945118q.LIZ.getString(R.string.__res_0x7f1119ec);
        AFLambdaS371S0000000_16 attrs = AFLambdaS371S0000000_16.get$arr$(100);
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        c194945118q.LJFF = attrs;
        c194945118q.LIZJ = new ALambdaS885S0100000_1(currentActivity, 176);
        c194945118q.LJIILLIIL = (int) fLIZJ;
        c194945118q.LJJ = Integer.valueOf(R.style.__res_0x7f1206e6);
        c194945118q.LIZ(R.drawable.__res_0x7f0812c8);
        LIZ(new ALambdaS869S0100000_38(new C194946118r(c194945118q), 275));
    }
}
