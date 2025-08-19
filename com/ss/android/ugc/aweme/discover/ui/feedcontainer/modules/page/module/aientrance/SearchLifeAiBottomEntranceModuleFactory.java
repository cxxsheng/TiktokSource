package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.aientrance;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat.SearchAiBottomEntranceModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat.SearchAiBottomVM;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class SearchLifeAiBottomEntranceModuleFactory implements IModule.IFactory {
    public static volatile SearchLifeAiBottomEntranceModuleFactory LIZ;

    public static SearchLifeAiBottomEntranceModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (SearchLifeAiBottomEntranceModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new SearchLifeAiBottomEntranceModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "poi";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "SearchAiBottomEntranceModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new SearchAiBottomEntranceModule() { // from class: X.0h0S
            @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat.SearchAiBottomEntranceModule
            public final C1191710h0Y I0() {
                C0ZHL c0zhlB0;
                Object next;
                View feedView;
                ViewGroup viewGroup;
                C0ZHL c0zhlB02 = B0();
                if (c0zhlB02 == null || (c0zhlB0 = B0()) == null) {
                    return null;
                }
                Iterator<T> it = c0zhlB0.LIZLLL.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC891850Ys0) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof InterfaceC891850Ys0)) {
                    next = null;
                }
                InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
                if (interfaceC891850Ys0 != null) {
                    feedView = interfaceC891850Ys0.getFeedView();
                } else {
                    feedView = null;
                }
                if (!(feedView instanceof ViewGroup) || (viewGroup = (ViewGroup) feedView) == null) {
                    return null;
                }
                int iIndexOfChild = viewGroup.indexOfChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.vua)) + 1;
                FrameLayout frameLayout = new FrameLayout(c0zhlB0.LIZ);
                viewGroup.addView(frameLayout, iIndexOfChild, new FrameLayout.LayoutParams(-1, -1));
                return new C1191710h0Y(c0zhlB02.LIZ, frameLayout, c0zhlB02.LIZIZ);
            }

            @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat.SearchAiBottomEntranceModule
            public final void J0(int i) {
                boolean z;
                QLiveData<Boolean> qLiveData;
                C1191710h0Y c1191710h0Y = this.d;
                if (c1191710h0Y != null) {
                    if (i == C1165780gKj.LJ) {
                        z = true;
                    } else {
                        z = false;
                    }
                    SearchAiBottomVM searchAiBottomVM = (SearchAiBottomVM) c1191710h0Y.LJ.getValue();
                    if (searchAiBottomVM != null && (qLiveData = searchAiBottomVM.a) != null) {
                        qLiveData.postValue(Boolean.valueOf(z));
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.mix.searchfloat.SearchAiBottomEntranceModule
            public final void L0(C1191700h0X model) {
                String str;
                Context context;
                FragmentActivity fragmentActivity;
                PageConfig pageConfig;
                Intrinsics.checkNotNullParameter(model, "model");
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 == null || (pageConfig = c0zhlB0.LJ) == null || (str = pageConfig.LIZ) == null) {
                    str = "general_search";
                }
                model.l = str;
                model.f3033m = Boolean.TRUE;
                C0ZHL c0zhlB02 = B0();
                String groupId = null;
                if (c0zhlB02 != null) {
                    context = c0zhlB02.LIZ;
                } else {
                    context = null;
                }
                if (!C1168140gOX.LJJIFFI(context)) {
                    C0ZHL c0zhlB03 = B0();
                    if (c0zhlB03 != null) {
                        fragmentActivity = c0zhlB03.LIZJ;
                    } else {
                        fragmentActivity = null;
                    }
                    SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(fragmentActivity).a;
                    if (searchEnterParam != null) {
                        groupId = searchEnterParam.getGroupId();
                    }
                    model.n = groupId;
                }
            }
        };
    }
}
