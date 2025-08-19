package com.ss.android.ugc.aweme.live.soloktv.util;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.MiddlewareBinding;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes42.dex */
public final class NewInstanceFactory implements ViewModelProvider.Factory {
    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        try {
            T tNewInstance = modelClass.newInstance();
            if (tNewInstance instanceof JediViewModel) {
                JediViewModel jediViewModel = (JediViewModel) tNewInstance;
                MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(modelClass);
                if (middlewareBindingCreate != null) {
                    middlewareBindingCreate.binding(jediViewModel);
                }
                jediViewModel.initialize(AFLambdaS405S0000000_46.get$arr$(187));
            }
            Intrinsics.checkNotNull(tNewInstance);
            return tNewInstance;
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.sol.uti.new49", "c", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            throw new RuntimeException("Cannot create an instance of " + modelClass, e);
        } catch (InstantiationException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.sol.uti.new49", "c", "java/lang/InstantiationException", ProfileManager.VERSION);
            throw new RuntimeException("Cannot create an instance of " + modelClass, e2);
        }
    }
}
