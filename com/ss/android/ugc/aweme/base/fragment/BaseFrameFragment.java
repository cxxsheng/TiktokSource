package com.ss.android.ugc.aweme.base.fragment;

import X.AbstractC1161500gDp;
import X.AbstractC2265311Deo;
import X.C1BUA;
import X.C1E7N;
import X.InterfaceC202384140t;
import X.InterfaceC202449143g;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes44.dex */
public abstract class BaseFrameFragment extends C1E7N implements InterfaceC202384140t, C1BUA, QViewModelOwner {

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC202449143g f8619t;
    public long w;
    public final QUIManager s = new QUIManager();
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 46));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 47));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 184));

    public abstract int FV();

    public abstract AbstractC2265311Deo GV();

    public List HV() {
        return null;
    }

    public abstract AbstractC1161500gDp IV();

    @Override // X.C1BUA
    public final void XC() {
    }

    @Override // X.C1E7N, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/base/fragment/BaseFrameFragment";
    }

    @Override // X.C1E7N, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseFrameFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory() { // from class: X.0dsC
            @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (modelClass.isAssignableFrom(this.a.u.getValue().getClass())) {
                    T t2 = (T) this.a.u.getValue();
                    Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.base.fragment.BaseFrameFragment.<get-factory>.<no name provided>.create");
                    return t2;
                }
                return (T) super.create(modelClass);
            }
        };
    }

    @Override // X.C1E7N
    public final void BV() {
        this.u.getValue().getClass();
        throw null;
    }

    @Override // X.C1E7N, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        super.onDestroyView();
        this.s.unbind(this.x.getValue().getClass());
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        this.f8619t = interfaceC202449143g;
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        ViewModelProviders.of(this, getFactory()).get(AbstractC1161500gDp.class).getClass();
        throw null;
    }

    @Override // X.C1E7N
    public final void EV(int i, boolean z) {
        ((AbstractC2265311Deo) this.v.getValue()).LLJJL(i, z);
    }

    @Override // X.C1E7N, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.s.bind(this.x.getValue().getClass(), new QModel() { // from class: X.1DfP
            @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
            public final int modelType() {
                return 0;
            }
        });
        String strDc = dc();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.w;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("current_tab", strDc);
        eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_homepage_tab_view_create", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.fragment.BaseFrameFragment", "com.ss.android.ugc.aweme.base.fragment.BaseFrameFragment", "reportCreateViewEvent", "(Ljava/lang/String;J)V", "0");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("view ");
        sb.append(dc());
        sb.append(" create duration:");
        sb.append(SystemClock.elapsedRealtime() - this.w);
        ALog.d("BaseFrameFragment", StringBuilderCache.release(sb));
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.w = SystemClock.elapsedRealtime();
        QUIManager qUIManager = this.s;
        QUIModule qUIModule = (QUIModule) this.x.getValue();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(qUIModule, contextRequireContext, true);
        return this.s.rootView();
    }
}
