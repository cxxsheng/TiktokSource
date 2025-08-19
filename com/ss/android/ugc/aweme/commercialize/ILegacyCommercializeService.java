package com.ss.android.ugc.aweme.commercialize;

import android.content.Context;
import com.ss.android.ugc.aweme.app.IAdsUriJumperService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes18.dex */
public interface ILegacyCommercializeService {
    Boolean LJII(Context context, Aweme aweme);

    void LJIIIIZZ(Context context, Aweme aweme, String str);

    IAdsUriJumperService LJIIIZ();

    void LJIIJ(UrlModel urlModel, Long l, String str);

    /* renamed from: com.ss.android.ugc.aweme.commercialize.ILegacyCommercializeService$-CC, reason: invalid class name */
    /* loaded from: classes22.dex */
    public final /* synthetic */ class CC {
        public static ILegacyCommercializeService impl() {
            return LegacyCommercializeServiceImpl.LIZ();
        }
    }
}
