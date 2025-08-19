package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.doodle;

import X.C0YSN;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.search.model.GlobalDoodleViewModel;

/* loaded from: classes12.dex */
public class DeconstructHandleGlobalDoodleConfigModuleFactory implements IModule.IFactory {
    public static volatile DeconstructHandleGlobalDoodleConfigModuleFactory LIZ;

    public static DeconstructHandleGlobalDoodleConfigModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (DeconstructHandleGlobalDoodleConfigModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new DeconstructHandleGlobalDoodleConfigModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "deconstruct";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "HandleGlobalDoodle";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new C0YSN() { // from class: X.0YSM
            @Override // X.C0YSN
            public final void I0() {
                FragmentActivity fragmentActivity;
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
                    ((GlobalDoodleViewModel) ViewModelProviders.of(fragmentActivity).get("deconstruct", GlobalDoodleViewModel.class)).Yk1().setValue(this.g);
                }
            }
        };
    }
}
