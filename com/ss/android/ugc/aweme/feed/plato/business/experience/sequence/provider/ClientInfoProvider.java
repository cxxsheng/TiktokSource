package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.provider;

import X.C030H;
import X.C036U;
import X.C809502zC;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.ISequenceItemProviderService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ClientInfoProvider implements ISequenceItemProviderService {
    public static ClientInfoProvider LIZIZ() {
        return new ClientInfoProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ISequenceItemProviderService
    public final Collection<C809502zC> LIZ() {
        return C030H.LIZ(TuplesKt.to("system", new C036U() { // from class: X.02zU
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return "Android";
            }
        }), TuplesKt.to("app_update_version_code", new C036U() { // from class: X.02zV
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Long.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
            }
        }), TuplesKt.to(Constants.EXTRA_KEY_APP_VERSION_CODE, new C036U() { // from class: X.02zW
            @Override // X.C036U
            public final Object LIZ(Object obj, Object obj2) {
                return obj2 != null ? obj2 : obj;
            }

            @Override // X.C036U
            public final Object LIZIZ(Aweme aweme, String tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return Long.valueOf(AppContextManager.INSTANCE.getVersionCode());
            }
        }));
    }
}
