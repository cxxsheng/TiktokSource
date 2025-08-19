package com.ss.android.ugc.aweme.search.visualsearch.fragment;

import X.AbstractC1190640gyp;
import X.AnonymousClass0305;
import X.C0ZH1;
import X.C1190550gyg;
import X.C1194790h5W;
import X.C781860Uez;
import X.C799702xc;
import X.C837900WnB;
import X.C867790XuI;
import X.C891240Yr1;
import X.InterfaceC1190580gyj;
import X.InterfaceC1190660gyr;
import Y.AObserverS256S0100000_26;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityFragmentId;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityId;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityManagerFactoryDowngrade;
import com.ss.android.ugc.aweme.newhubble.ability.IAbilityManagerFactory;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.search.model.QueryContentType;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VisualSearchResultPanelFragment extends AbstractC1190640gyp implements C0ZH1 {
    public static final /* synthetic */ int k = 0;
    public VisualSearchResultViewModel e;
    public VisualSearchViewModel f;
    public boolean g = true;
    public final Lazy h;
    public final AObserverS256S0100000_26 j;

    @Override // X.AbstractC1190640gyp, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/visualsearch/fragment/VisualSearchResultPanelFragment";
    }

    @Override // X.AbstractC1190640gyp, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VisualSearchResultPanelFragment";
    }

    public VisualSearchResultPanelFragment() {
        AnonymousClass0305 anonymousClass0305 = new AnonymousClass0305(AbilityFragmentId.VISUAL_SEARCH_RESULT_PANEL.getId());
        AbilityId abilityId = AbilityId.VISUAL_SEARCH_ABILITY;
        anonymousClass0305.LIZIZ(null, abilityId.getId());
        anonymousClass0305.LIZIZ(null, AbilityId.VISUAL_VIEW_CONTROLLER.getId());
        anonymousClass0305.LIZIZ(null, AbilityId.REBUILD_CONTAINER.getId());
        anonymousClass0305.LIZIZ(null, AbilityId.VISUAL_FEEL_GOOD.getId());
        anonymousClass0305.LIZIZ(null, AbilityId.VISUAL_AUDIO_INPUT_ASSIST.getId());
        anonymousClass0305.LIZIZ(new C1190550gyg(abilityId.getId(), 2), AbilityId.AI_ADAPTER_ABILITY.getId());
        anonymousClass0305.LIZIZ(null, AbilityId.VISUAL_MEMORY_MONITOR.getId());
        C781860Uez c781860Uez = this.c;
        c781860Uez.getClass();
        for (C799702xc c799702xc : anonymousClass0305.LIZIZ) {
            IAbilityManagerFactory.LIZ.getClass();
            AbilityManagerFactoryDowngrade abilityManagerFactoryDowngrade = (IAbilityManagerFactory) ServiceManagerExt.getOrNull(IAbilityManagerFactory.class);
            InterfaceC1190660gyr interfaceC1190660gyrLIZ = (abilityManagerFactoryDowngrade == null ? IAbilityManagerFactory.Companion.LIZIZ.getValue() : abilityManagerFactoryDowngrade).LIZ(c799702xc);
            if (interfaceC1190660gyrLIZ != null) {
                String id = c799702xc.LIZ;
                Intrinsics.checkNotNullParameter(id, "id");
                if (!c781860Uez.LIZ.containsKey(id)) {
                    c781860Uez.LIZ.put(id, interfaceC1190660gyrLIZ);
                }
            }
        }
        this.d = anonymousClass0305;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1041));
        this.j = new AObserverS256S0100000_26(this, 95);
    }

    @Override // X.AbstractC1190640gyp, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.e = C837900WnB.LIZ(getActivity());
        this.f = C1194790h5W.LIZ(getActivity());
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b4329", (String) null);
    }

    @Override // X.C0ZH1
    public final C891240Yr1 eS(String identification) {
        Object next;
        Intrinsics.checkNotNullParameter(identification, "identification");
        Iterator<T> it = this.c.LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0ZH1) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0ZH1)) {
            next = null;
        }
        C0ZH1 c0zh1 = (C0ZH1) next;
        if (c0zh1 == null) {
            return null;
        }
        return c0zh1.eS(identification);
    }

    @Override // X.C0ZH1
    public final void Hu(String identification, C891240Yr1 savedState) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(identification, "identification");
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        Iterator<T> it = this.c.LIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0ZH1) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0ZH1) {
            obj = next;
        }
        C0ZH1 c0zh1 = (C0ZH1) obj;
        if (c0zh1 != null) {
            c0zh1.Hu(identification, savedState);
        }
    }

    @Override // X.AbstractC1190640gyp, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData mutableLiveDataDl1;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC1190580gyj interfaceC1190580gyj = (InterfaceC1190580gyj) this.h.getValue();
        if (interfaceC1190580gyj != null) {
            VisualSearchViewModel visualSearchViewModel = this.f;
            if (visualSearchViewModel == null || (str = visualSearchViewModel.j) == null) {
                str = "";
            }
            interfaceC1190580gyj.LJIIIIZZ(new SearchData(str, null, new NextLiveData(Boolean.FALSE), new NextLiveData(Boolean.FALSE), 0, null, null, null, null, System.currentTimeMillis(), System.currentTimeMillis(), null, QueryContentType.TEXT, false, false, false, false, null, false, 0, null, null, false, null, C867790XuI.LIZ(), null, null, null));
        }
        VisualSearchResultViewModel visualSearchResultViewModel = this.e;
        if (visualSearchResultViewModel != null && (mutableLiveDataDl1 = visualSearchResultViewModel.dl1("vision_general")) != null) {
            mutableLiveDataDl1.observe(getViewLifecycleOwner(), this.j);
        }
    }

    @Override // X.AbstractC1190640gyp, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3230, viewGroup, false);
    }
}
