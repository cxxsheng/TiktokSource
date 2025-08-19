package com.bytedance.ies.ugc.aweme.classroom.ui.fragment;

import X.C843710WwY;
import X.C845180Wyv;
import X.C845580WzZ;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.AppUtils;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* loaded from: classes14.dex */
public abstract class ClassroomBaseFragment extends AbsFragment {
    public final ViewModelLazy c;
    public final ViewModelLazy d;
    public final Lazy e;
    public final Function1<QGroupPresenter2, Unit> f;

    public abstract int getLayoutId();

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/classroom/ui/fragment/ClassroomBaseFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ClassroomBaseFragment";
    }

    public abstract List<QUIModule> subModules();

    public List<QIPresenter> subPresenters() {
        return null;
    }

    public final class ClassroomRootModule extends QUIModule {
        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final String moduleName() {
            return "ClassroomBaseFragment$ClassroomRootModule";
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final List<QUIModule> subModules() {
            return ClassroomBaseFragment.this.subModules();
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final QIPresenter presenter() {
            List<QIPresenter> listSubPresenters = ClassroomBaseFragment.this.subPresenters();
            if (listSubPresenters == null) {
                return null;
            }
            QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
            ClassroomBaseFragment classroomBaseFragment = ClassroomBaseFragment.this;
            Iterator<T> it = listSubPresenters.iterator();
            while (it.hasNext()) {
                qGroupPresenter2.add((QIPresenter) it.next());
            }
            classroomBaseFragment.f.invoke(qGroupPresenter2);
            return qGroupPresenter2;
        }

        public ClassroomRootModule() {
            super(-1, null);
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final View onCreateView(Context context, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(context, "context");
            View viewRequireView = ClassroomBaseFragment.this.requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
            return viewRequireView;
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        ((QUIManager) this.e.getValue()).unbind(ClassroomRootModule.class);
        super.onDestroyView();
    }

    public ClassroomBaseFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C845180Wyv.class);
        ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20((Fragment) this, 199);
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(81);
        C845580WzZ.LIZ(this, orCreateKotlinClass, aLambdaS851S0100000_20, aFLambdaS318S0000000_20);
        this.c = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(C843710WwY.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.d = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(ClassroomLessonOperationViewModel.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(71));
        this.f = AFLambdaS378S0000000_20.get$arr$(51);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        QUIManager qUIManager = (QUIManager) this.e.getValue();
        ClassroomRootModule classroomRootModule = new ClassroomRootModule();
        Context context = getContext();
        if (context == null && (context = view.getContext()) == null) {
            context = ((IBaseHostApp) AppUtils.LIZ.getValue()).getCurrentActivity();
            Intrinsics.checkNotNull(context);
        }
        qUIManager.init(classroomRootModule, context, this);
        ((QUIManager) this.e.getValue()).setFragment(this);
        ((QUIManager) this.e.getValue()).bind(ClassroomRootModule.class, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
    }
}
