package com.ss.android.ugc.aweme.feed.service;

import X.C888403Sl;
import X.C888803Sp;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Set;
import kotlin.jvm.JvmStatic;

/* loaded from: classes12.dex */
public interface IMultipleFeedSequenceConfigProvider {
    public static final C888803Sp Companion = C888803Sp.LIZ;

    C888403Sl provideSequenceConfig();

    /* renamed from: com.ss.android.ugc.aweme.feed.service.IMultipleFeedSequenceConfigProvider$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static Set<IMultipleFeedSequenceConfigProvider> allProvider() {
            IMultipleFeedSequenceConfigProvider.Companion.getClass();
            return ServiceManager.get().getServices(IMultipleFeedSequenceConfigProvider.class, true);
        }
    }
}
