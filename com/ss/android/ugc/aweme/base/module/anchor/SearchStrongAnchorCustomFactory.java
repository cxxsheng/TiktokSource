package com.ss.android.ugc.aweme.base.module.anchor;

import X.C0Y27;
import com.ss.android.ugc.aweme.base.module.ISearchComponentCustomFactory;
import com.ss.android.ugc.aweme.base.module.SearchBaseCustomModule;
import com.ss.android.ugc.aweme.base.module.anchor.SearchStrongAnchorComponentModule;
import com.ss.android.ugc.aweme.discover.mixfeed.components.SearchComponentType;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.ServiceProvider;

/* loaded from: classes15.dex */
public final class SearchStrongAnchorCustomFactory implements ISearchComponentCustomFactory {
    public static volatile SearchStrongAnchorCustomFactory LIZIZ;

    public static SearchStrongAnchorCustomFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (SearchStrongAnchorCustomFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchStrongAnchorCustomFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.base.module.ISearchComponentCustomFactory
    public final C0Y27 getProtocol() {
        return new C0Y27() { // from class: X.0Y24
            @Override // X.C0Y27
            public final SearchComponentType getComponentType() {
                return SearchComponentType.STRONG_ANCHOR;
            }

            @Override // X.C0Y27
            public final String getContainerType() {
                return SearchStrongAnchorComponentModule.ContainerType.SINGLE.getValue();
            }
        };
    }

    public SearchStrongAnchorCustomFactory() {
        ServiceManager.get().bind(ISearchComponentCustomFactory.class, new ServiceProvider() { // from class: X.0Y26
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return this.LIZ;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.base.module.ISearchComponentCustomFactory
    public final SearchBaseCustomModule LIZ(int i) {
        return new PoiStrongAnchorContentModule(i);
    }
}
