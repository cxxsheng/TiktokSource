package com.ss.android.ugc.aweme.teen.base.quick.container;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class TeenModule extends QUIModule {
    public View a;
    public Integer b;
    public Function0<? extends QIPresenter> c;
    public Function1<? super List<QUIModule>, Unit> d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QIPresenter presenter() {
        Function0<? extends QIPresenter> function0 = this.c;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        Function1<? super List<QUIModule>, Unit> function1 = this.d;
        if (function1 != null) {
            function1.invoke(arrayList);
        }
        return arrayList;
    }

    public TeenModule(Object obj) {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = this.a;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            Integer num = this.b;
            if (num != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), num.intValue(), viewGroup, false);
                Fragment fragment = getUiManager().getFragment();
                if (fragment != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(R.id.z6o, fragment);
                }
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
            } else {
                return new FrameLayout(context);
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
