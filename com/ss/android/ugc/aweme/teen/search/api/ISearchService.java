package com.ss.android.ugc.aweme.teen.search.api;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public interface ISearchService {
    public static final Companion Companion = Companion.LIZIZ;

    boolean isVoiceSearchEnabled();

    public static final class Companion implements ISearchService {
        public static final /* synthetic */ Companion LIZIZ = new Companion();
        public final /* synthetic */ ISearchService LIZ;

        @Override // com.ss.android.ugc.aweme.teen.search.api.ISearchService
        public boolean isVoiceSearchEnabled() {
            return this.LIZ.isVoiceSearchEnabled();
        }

        public Companion() {
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            this.LIZ = (ISearchService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ISearchService.class));
        }
    }
}
