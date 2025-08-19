package com.ss.android.ugc.aweme.teen.homepage.services;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaFullInflaterFactory;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.api.TeenServiceProxy;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchPreloadExp;
import com.ss.android.ugc.aweme.teen.homepage.api.services.IHomepageService;
import com.ss.android.ugc.aweme.teen.homepage.bottomview.MainBottomTabView;
import com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HomepageServiceImpl implements IHomepageService {
    public static volatile HomepageServiceImpl LIZ;

    public static HomepageServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (HomepageServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomepageServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.homepage.api.services.IHomepageService
    public final boolean isHomepageVisible() {
        return TeenHomePageFragment.x;
    }

    @Override // com.ss.android.ugc.aweme.teen.homepage.api.services.IHomepageService
    public final void addNitaView() {
        Nita nita = Nita.INSTANCE;
        nita.addNitaView(new AbsGlobalNitaView() { // from class: X.0jxb
            @Override // com.bytedance.nita.api.INitaView
            public final int theme() {
                return 0;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return "HomepageNitaView";
            }

            @Override // com.bytedance.nita.api.INitaView
            public final NitaSchdulerType schdulerType() {
                return NitaSchdulerType.AT_ONCE;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final NitaViewFactory viewFactory() {
                return NitaFullInflaterFactory.INSTANCE;
            }

            @Override // com.bytedance.nita.api.INitaView
            public final int[] layoutResIds() {
                return new int[]{R.layout.__res_0x7f0d3690, R.layout.__res_0x7f0d3678, R.layout.__res_0x7f0d3679, R.layout.__res_0x7f0d3677};
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final void onAllContextReplaced(View view, Activity activity, int i) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (i == R.layout.__res_0x7f0d3679) {
                    ((MainBottomTabView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qdv)).setActivity((FragmentActivity) activity);
                }
            }
        });
        if (TeenColdLaunchPreloadExp.LIZ().LIZ()) {
            nita.addNitaView(new AbsGlobalNitaView() { // from class: X.0jxg
                @Override // com.bytedance.nita.api.INitaView
                public final int theme() {
                    return 0;
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final String viewTag() {
                    return "TabNitaView";
                }

                @Override // com.bytedance.nita.api.INitaView
                public final NitaSchdulerType schdulerType() {
                    return NitaSchdulerType.AT_ONCE;
                }

                @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                public final NitaViewFactory viewFactory() {
                    return NitaFullInflaterFactory.INSTANCE;
                }

                @Override // com.bytedance.nita.api.INitaView
                public final int[] layoutResIds() {
                    ArrayList arrayList = new ArrayList();
                    Integer numValueOf = Integer.valueOf(R.layout.__res_0x7f0d367d);
                    arrayList.add(numValueOf);
                    arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d367c));
                    TeenServiceProxy teenServiceProxy = TeenServiceProxy.INSTANCE;
                    teenServiceProxy.getMultiAppAdapter().LIZLLL();
                    teenServiceProxy.getMultiAppAdapter().LIZJ();
                    arrayList.add(numValueOf);
                    return CollectionsKt___CollectionsKt.toIntArray(arrayList);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.homepage.api.services.IHomepageService
    public final void preloadNitaView() {
        Nita nita = Nita.INSTANCE;
        nita.preCreateView("HomepageNitaView", 1, null);
        if (TeenColdLaunchPreloadExp.LIZ().LIZ()) {
            nita.preCreateView("TabNitaView", 1, null);
        }
    }
}
