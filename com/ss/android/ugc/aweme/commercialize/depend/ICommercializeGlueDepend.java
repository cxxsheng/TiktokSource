package com.ss.android.ugc.aweme.commercialize.depend;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes40.dex */
public interface ICommercializeGlueDepend {
    List<IBridgeMethod> LIZ(ContextProviderFactory contextProviderFactory);

    boolean LIZIZ(Activity activity);

    boolean LIZJ(String str, Aweme aweme, int i);

    boolean LIZLLL(Aweme aweme);

    boolean LJ(Aweme aweme);

    List<IBridgeMethod> LJFF(ContextProviderFactory contextProviderFactory);

    boolean LJI(Aweme aweme);

    boolean startAdsAppActivity(Context context, String str);
}
