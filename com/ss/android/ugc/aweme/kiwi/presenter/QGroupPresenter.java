package com.ss.android.ugc.aweme.kiwi.presenter;

import X.C19853012fF;
import X.C818080VwJ;
import X.InterfaceC791860Uv7;
import X.InterfaceC818090VwK;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS24S0401000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "废弃，其没有实现 QIMust 接口，孩子 presenter 实现QIMust了也不会调用, 容易踩坑", replaceWith = @ReplaceWith(expression = "QGroupPresenter2", imports = {}))
/* loaded from: classes28.dex */
public class QGroupPresenter implements QIPresenter, InterfaceC791860Uv7 {
    public InterfaceC818090VwK componentContext;
    public boolean hasBind;
    public final ArrayList<QIPresenter> presenters = new ArrayList<>();
    public final ArrayList<Integer> viewIds = new ArrayList<>();

    public final ArrayList<QIPresenter> getPresenters() {
        return this.presenters;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final boolean hasBind() {
        return this.hasBind;
    }

    /* renamed from: com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter$onLifecycleEvent$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass2(Object obj) {
            super(0, obj, QGroupPresenter.class, "unbind", "unbind()V", 0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((QGroupPresenter) this.receiver).unbind();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void unbind() {
        if (this.hasBind) {
            Iterator<QIPresenter> it = this.presenters.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                QIPresenter next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.unbind();
            }
            this.hasBind = false;
        }
    }

    public final QGroupPresenter add(QIPresenter presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        add(0, presenter);
        return this;
    }

    public final QGroupPresenter addAll(List<? extends QIPresenter> list) {
        if (list != null) {
            for (QIPresenter qIPresenter : list) {
                if (qIPresenter != null) {
                    add(qIPresenter);
                }
            }
        }
        return this;
    }

    @Override // X.InterfaceC791860Uv7, X.InterfaceC791880Uv9
    public void onLifecycleEvent(FluxComponentLifecycle.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C818080VwJ.LIZ(this, this.componentContext, event, new AnonymousClass1(this), new AnonymousClass2(this));
    }

    @Override // X.InterfaceC791860Uv7
    public void initializeContext(InterfaceC818090VwK context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.componentContext = context;
        Iterator<QIPresenter> it = this.presenters.iterator();
        while (it.hasNext()) {
            QIPresenter next = it.next();
            if (next instanceof InterfaceC791860Uv7) {
                ((InterfaceC791860Uv7) next).initializeContext(context);
            }
        }
    }

    public final QGroupPresenter add(int i, QIPresenter presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.presenters.add(presenter);
        this.viewIds.add(Integer.valueOf(i));
        return this;
    }

    public final QGroupPresenter addIf(boolean z, Function0<? extends QIPresenter> create) {
        Intrinsics.checkNotNullParameter(create, "create");
        if (!z) {
            return this;
        }
        add(create.invoke());
        return this;
    }

    /* renamed from: com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter$onLifecycleEvent$1, reason: invalid class name */
    /* loaded from: classes15.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<QModel, View, QUIManager, Unit> {
        public AnonymousClass1(Object obj) {
            super(3, obj, QGroupPresenter.class, "bind", "bind(Lcom/ss/android/ugc/aweme/kiwi/model/QModel;Landroid/view/View;Lcom/ss/android/ugc/aweme/kiwi/ui/QUIManager;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(QModel qModel, View view, QUIManager qUIManager) {
            invoke2(qModel, view, qUIManager);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(QModel qModel, View p1, QUIManager qUIManager) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            ((QGroupPresenter) this.receiver).bind(qModel, p1, qUIManager);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void bind(QModel qModel, View view, QUIManager qUIManager) {
        Intrinsics.checkNotNullParameter(view, "view");
        int size = this.presenters.size();
        for (int i = 0; i < size; i++) {
            Integer num = this.viewIds.get(i);
            if (num != null && num.intValue() == 0) {
                this.presenters.get(i).bind(qModel, view, qUIManager);
            } else {
                QIPresenter qIPresenter = this.presenters.get(i);
                Integer num2 = this.viewIds.get(i);
                Intrinsics.checkNotNullExpressionValue(num2, "get(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, num2.intValue());
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.view.View");
                qIPresenter.bind(qModel, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, qUIManager);
            }
        }
        this.hasBind = true;
    }

    public final void scatterBind(QModel qModel, View view, QUIManager qUIManager, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        int size = this.presenters.size();
        for (int i = 0; i < size; i++) {
            Integer num = this.viewIds.get(i);
            if (num != null && num.intValue() == 0) {
                C19853012fF.LIZLLL(new ALambdaS24S0401000_33(this, i, qModel, view, qUIManager, 0), z);
            } else {
                C19853012fF.LIZLLL(new ALambdaS24S0401000_33(this, i, qModel, view, qUIManager, 1), z);
            }
        }
        C19853012fF.LIZLLL(new ALambdaS864S0100000_33(this, 478), z);
    }
}
