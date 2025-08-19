package com.ss.android.ugc.aweme.c2page.impl.service;

import com.ss.android.ugc.aweme.c2page.api.IC2ComponentService;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.CommonParamComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.FeatureUploadComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.SlideOptComponent;
import com.ss.android.ugc.aweme.c2page.impl.trait.component.p019new.FeedTraitComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2ComponentServiceImpl implements IC2ComponentService {
    public static volatile C2ComponentServiceImpl LIZIZ;

    public static C2ComponentServiceImpl LJ() {
        if (LIZIZ == null) {
            synchronized (C2ComponentServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2ComponentServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2ComponentService
    public final FeatureUploadComponent LIZ() {
        return new FeatureUploadComponent();
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2ComponentService
    public final CommonParamComponent LIZIZ() {
        return new CommonParamComponent();
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2ComponentService
    public final FeedTraitComponent LIZLLL() {
        return new FeedTraitComponent();
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2ComponentService
    public final SlideOptComponent LIZJ(String currentTopTabId) {
        Intrinsics.checkNotNullParameter(currentTopTabId, "currentTopTabId");
        return new SlideOptComponent(currentTopTabId);
    }
}
