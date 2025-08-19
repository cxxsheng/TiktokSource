package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module;

import X.C0ZHL;

/* loaded from: classes15.dex */
public interface IModule {

    public static class DefaultFactory implements IFactory {
        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
        public final IModule create(Object obj) {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
        public final String getId() {
            return "";
        }

        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
        public final String getType() {
            return "";
        }
    }

    public interface IFactory {
        IModule create(Object obj);

        String getId();

        String getType();
    }

    void LLLLLLLZIL(C0ZHL c0zhl);

    void onDetach();

    void u(C0ZHL c0zhl);
}
