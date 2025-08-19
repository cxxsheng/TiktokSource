package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.module.root;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.module.TeenFeedUIModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenFeedViewHolderRootUIModule extends TeenFeedUIModule {
    public final View a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TeenFeedViewHolderRootUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new TeenFeedViewHolderRootLongPressPresent();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        Object value = this.b.getValue();
        if (value != null) {
            arrayList.add(value);
        }
        Object value2 = this.c.getValue();
        if (value2 != null) {
            arrayList.add(value2);
        }
        Object value3 = this.d.getValue();
        if (value3 != null) {
            arrayList.add(value3);
        }
        return arrayList;
    }

    public TeenFeedViewHolderRootUIModule(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(956));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(957));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(955));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        List<QUIModule> subModules = getSubModules();
        if (subModules != null) {
            Iterator<T> it = subModules.iterator();
            while (it.hasNext()) {
                View view = ((QUIModule) it.next()).getView();
                if (view != null) {
                    view.setVisibility(i);
                }
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
