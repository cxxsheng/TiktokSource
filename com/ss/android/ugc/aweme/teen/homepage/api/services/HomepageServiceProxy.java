package com.ss.android.ugc.aweme.teen.homepage.api.services;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class HomepageServiceProxy implements IHomepageService {
    public static final HomepageServiceProxy INSTANCE = new HomepageServiceProxy();
    public final /* synthetic */ IHomepageService LIZ = (IHomepageService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(IHomepageService.class));

    @Override // com.ss.android.ugc.aweme.teen.homepage.api.services.IHomepageService
    public void addNitaView() {
        this.LIZ.addNitaView();
    }

    @Override // com.ss.android.ugc.aweme.teen.homepage.api.services.IHomepageService
    public boolean isHomepageVisible() {
        return this.LIZ.isHomepageVisible();
    }

    @Override // com.ss.android.ugc.aweme.teen.homepage.api.services.IHomepageService
    public void preloadNitaView() {
        this.LIZ.preloadNitaView();
    }
}
