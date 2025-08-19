package com.bytedance.android.window.shop.holder;

import X.C357840Dtj;
import Y.AObjectS739S0100000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.holder.WindowLynxHolder;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.commerce.base.view.ViewKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowExtensionLynxModule extends QUIModule {
    public final Fragment a;
    public final ViewGroup b;
    public final WindowLynxHolder c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "WindowExtensionLynxModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QFragmentPresenter() { // from class: X.0NOV
            public C0NJY a;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
            public final void onUnBind() {
                super.onUnBind();
                if (this.a != null) {
                    this.b.b.setVisibility(8);
                    this.b.c.onUnbind();
                }
            }

            {
                super(this.b.a);
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
            public final void onBind(QModel qModel) {
                C0NJY c0njy;
                if (qModel instanceof C0NJY) {
                    c0njy = (C0NJY) qModel;
                } else {
                    c0njy = null;
                }
                this.a = c0njy;
                if (c0njy != null && !c0njy.LIZLLL()) {
                    this.b.b.setVisibility(0);
                    Iterator<T> it = ViewKt.getChildren(this.b.b).iterator();
                    while (it.hasNext()) {
                        ((View) it.next()).setVisibility(0);
                    }
                    WindowLynxHolder windowLynxHolder = this.b.c;
                    windowLynxHolder.getClass();
                    windowLynxHolder.l2(c0njy);
                    return;
                }
                this.b.b.setVisibility(8);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowExtensionLynxModule(Fragment fragment, ViewGroup rootView, boolean z) {
        WindowLayoutType windowLayoutType;
        super(-1, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = fragment;
        this.b = rootView;
        WindowLynxHolder windowLynxHolder = new WindowLynxHolder(fragment, new AObjectS739S0100000_14(this, 0), false);
        if (z) {
            windowLayoutType = WindowLayoutType.SINGLECOLUMN;
        } else {
            windowLayoutType = WindowLayoutType.DOUBLECOLUMN;
        }
        Intrinsics.checkNotNullParameter(windowLayoutType, "<set-?>");
        windowLynxHolder.A = windowLayoutType;
        rootView.addView(windowLynxHolder.itemView, -1, -2);
        rootView.setPadding(0, C357840Dtj.LIZIZ(9), 0, 0);
        this.c = windowLynxHolder;
    }
}
