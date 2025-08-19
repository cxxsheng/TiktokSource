package com.ss.android.ugc.aweme.commercialize.search.depend;

import X.C0YGE;
import X.C1554520qRj;
import X.InterfaceC1565800qjv;
import X.InterfaceC879330YUu;
import android.app.Activity;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes15.dex */
public interface ICommercialFlowFeedDepend {
    C0YGE LIZLLL(C1554520qRj c1554520qRj, Context context);

    void LJ(Aweme aweme);

    void LJFF(Aweme aweme);

    void LJI(Activity activity, Aweme aweme);

    InterfaceC879330YUu LJII();

    boolean LJIIIIZZ(Activity activity);

    void LJIIIZ(Aweme aweme);

    boolean LJIIJ(Context context, Aweme aweme, ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback, String str);

    void LJIIJJI(Context context, C1554520qRj c1554520qRj, Aweme aweme);

    boolean LJIIL(Activity activity);

    void LJIILIIL(Activity activity);

    void LJIILJJIL(AwemeRawAd awemeRawAd, long j, Boolean bool, InterfaceC1565800qjv interfaceC1565800qjv);

    void LJIILL(Context context, Aweme aweme);

    void LJIILLIIL(Aweme aweme);

    void LJIIZILJ(Context context, Aweme aweme);

    void LJIJ(Context context, Aweme aweme, String str, String str2);

    RecyclerView.Adapter LJIJI(Activity activity, List list, Function1 function1, Function1 function12);

    boolean dismissAnchorLightWebPage(Activity activity);

    boolean isAnchorLightWebPageShowing(Activity activity);

    public static final class DefaultImpls {
        public static /* synthetic */ void executeSearchFormTask$default(ICommercialFlowFeedDepend iCommercialFlowFeedDepend, Context context, Aweme aweme, String str, String str2, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    str = null;
                }
                if ((i & 8) != 0) {
                    str2 = "";
                }
                iCommercialFlowFeedDepend.LJIJ(context, aweme, str, str2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeSearchFormTask");
        }
    }
}
