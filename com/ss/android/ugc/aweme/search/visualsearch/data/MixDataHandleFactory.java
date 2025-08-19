package com.ss.android.ugc.aweme.search.visualsearch.data;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.MixChunkDataHandleModule;
import com.ss.android.ugc.aweme.search.model.GlobalDoodleViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MixDataHandleFactory implements IModule.IFactory {
    public static volatile MixDataHandleFactory LIZ;

    public static MixDataHandleFactory LIZ() {
        if (LIZ == null) {
            synchronized (MixDataHandleFactory.class) {
                if (LIZ == null) {
                    LIZ = new MixDataHandleFactory();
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
        return "dataHandleModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new MixChunkDataHandleModule() { // from class: X.0YYM
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.MixDataHandleModule
            public final void Z0(C898510Z6o result) {
                FragmentActivity fragmentActivity;
                Intrinsics.checkNotNullParameter(result, "result");
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
                    ((GlobalDoodleViewModel) ViewModelProviders.of(fragmentActivity).get("deconstruct", GlobalDoodleViewModel.class)).Yk1().setValue(C898070Z4w.LJFF(result));
                }
            }
        };
    }
}
