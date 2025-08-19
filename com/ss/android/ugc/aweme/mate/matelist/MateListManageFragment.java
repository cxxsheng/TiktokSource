package com.ss.android.ugc.aweme.mate.matelist;

import X.C0FFA;
import X.C0FFD;
import X.C0FFI;
import X.C0FFK;
import X.C0FFO;
import X.C0FFP;
import X.C0FFQ;
import X.C0FFR;
import X.C372560EcN;
import X.C375130EgW;
import X.InterfaceC19394510nU;
import X.InterfaceC391260FFp;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.mate.common.guide.MateListGuideVM;
import com.ss.android.ugc.aweme.mate.matelist.list.MateListModule;
import com.ss.android.ugc.aweme.mate.matelist.search.MateSearchEvent;
import com.ss.android.ugc.aweme.mate.matelist.search.MateSearchModule;
import com.ss.android.ugc.aweme.recuser.decoupling.GridLayoutInfoGroup;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class MateListManageFragment extends AmeBaseFragment implements InterfaceC19394510nU, InterfaceC391260FFp {
    public static final /* synthetic */ int k = 0;
    public MateSearchModule c;
    public MateListModule d;
    public final CoroutineScope e = C372560EcN.LIZ(null, "mate_list_manage");
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 355));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 354));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 356));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 357));

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mate/matelist/MateListManageFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MateListManageFragment";
    }

    @Override // X.InterfaceC19394510nU
    public final void LJIILLIIL() {
        C0FFP c0ffp;
        C0FFK c0ffk = (C0FFK) this.j.getValue();
        if ((c0ffk instanceof C0FFP) && (c0ffp = (C0FFP) c0ffk) != null) {
            c0ffp.LJIILLIIL();
        }
    }

    @Override // X.InterfaceC19394510nU
    public final boolean LJJJZ() {
        C0FFK c0ffk = (C0FFK) this.j.getValue();
        if ((c0ffk instanceof C0FFP) && c0ffk != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC391260FFp
    public final void Uv() {
        C0FFO c0ffo;
        C0FFK c0ffk = (C0FFK) this.j.getValue();
        if ((c0ffk instanceof C0FFO) && (c0ffo = (C0FFO) c0ffk) != null) {
            c0ffo.Uv();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(", onDestroy");
        MateListUtils.LJI("mate_list_life", StringBuilderCache.release(sb));
    }

    public MateListManageFragment() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(", create object");
        MateListUtils.LJI("mate_list_life", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC19394510nU
    public final void Mw(boolean z) {
        C0FFP c0ffp;
        C0FFK c0ffk = (C0FFK) this.j.getValue();
        if ((c0ffk instanceof C0FFP) && (c0ffp = (C0FFP) c0ffk) != null) {
            c0ffp.Mw(z);
        }
    }

    @Override // X.InterfaceC391260FFp
    public final void vo(C0FFR pageParams) {
        C0FFO c0ffo;
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        C0FFK c0ffk = (C0FFK) this.j.getValue();
        if ((c0ffk instanceof C0FFO) && (c0ffo = (C0FFO) c0ffk) != null) {
            c0ffo.vo(pageParams);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        MateListModule mateListModule = this.d;
        if (mateListModule != null) {
            ((GridLayoutManager) mateListModule.o.getValue()).setSpanCount(((GridLayoutInfoGroup) mateListModule.n.getValue()).getSpanCount());
            RecyclerView recyclerView = mateListModule.c;
            if (recyclerView != null) {
                recyclerView.invalidateItemDecorations();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uV(boolean r4) {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.mate.matelist.search.MateSearchModule r2 = r3.c
            if (r2 == 0) goto L2d
            com.ss.android.ugc.aweme.mate.matelist.list.MateListModule r0 = r3.d
            if (r0 == 0) goto L28
            com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM r0 = r0.LIZIZ()
            com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo r0 = r0.g
            java.util.List r0 = r0.LJ()
            int r0 = r0.size()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            java.lang.String r0 = " 位朋友"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r0 != 0) goto L2a
        L28:
            java.lang.String r0 = ""
        L2a:
            r2.LJ(r0, r4)
        L2d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.matelist.MateListManageFragment.uV(boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        C375130EgW.LIZ(this.e, this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(", MateListManageFragment, onCreate isFromHomePage:");
        sb.append(((Boolean) this.g.getValue()).booleanValue());
        sb.append(", tabContainerMode:");
        sb.append(((Number) this.h.getValue()).intValue());
        MateListUtils.LJI("mate_list_life", StringBuilderCache.release(sb));
        if (((Boolean) this.g.getValue()).booleanValue()) {
            str = "list_homepage";
        } else {
            str = "list_default";
        }
        MateListGuideVM mateListGuideVMLIZ = C0FFI.LIZ(this);
        if (mateListGuideVMLIZ != null) {
            mateListGuideVMLIZ.al1(str, "friends_list");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0FFF] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        FrameLayout frameLayout;
        MateListModule mateListModule;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C0FFD c0ffd = new C0FFD(contextRequireContext, this);
        this.d = new MateListModule(c0ffd);
        FrameLayout frameLayout2 = (FrameLayout) this.f.getValue();
        if (frameLayout2 != null && (mateListModule = this.d) != null) {
            mateListModule.LIZLLL(frameLayout2);
        }
        this.c = new MateSearchModule(new C0FFA(c0ffd.LIZ, c0ffd.LIZIZ));
        View view2 = getView();
        if (view2 != null && (frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.i6h)) != null) {
            MateSearchModule mateSearchModule = this.c;
            if (mateSearchModule != null) {
                mateSearchModule.LIZJ(frameLayout, new ALambdaS839S0100000_8(this, 353));
            }
            MateSearchModule mateSearchModule2 = this.c;
            if (mateSearchModule2 != null) {
                View view3 = mateSearchModule2.LIZJ;
                if (view3 != null) {
                    ViewExtentionKt.LIZIZ(view3, false);
                }
                MateSearchEvent value = mateSearchModule2.LJIIIZ.getValue();
                if (value != MateSearchEvent.Init && value != MateSearchEvent.Quit) {
                    MateListUtils.LJFF("quitSearch when switch search invisible");
                    mateSearchModule2.LIZLLL();
                }
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.e, null, null, new MateListManageFragment$initSearch$2(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.e, null, null, new MateListManageFragment$initSearch$3(this, null), 3, null);
        uV(false);
        BuildersKt__Builders_commonKt.launch$default(this.e, null, null, new MateListManageFragment$initSearch$4(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.e, null, null, new MateListManageFragment$initSearch$5(this, null), 3, null);
        ?? r3 = new C0FFQ() { // from class: X.0FFF
            @Override // X.C0FFQ
            public final void LIZ() {
                MateListModule mateListModule2 = this.LIZ.d;
                if (mateListModule2 != null) {
                    MateListGuideVM mateListGuideVM = mateListModule2.g;
                    if (mateListGuideVM != null) {
                        mateListGuideVM.cl1();
                    }
                    mateListModule2.LIZIZ().el1("");
                }
            }

            @Override // X.C0FFQ
            public final void LIZIZ(C0FFR c0ffr) {
                if (((Number) this.LIZ.h.getValue()).intValue() == 2 && c0ffr != null) {
                    int iIntValue = ((Number) C1DCZ.LIZIZ.LIZLLL().LJ("mate_manage").value()).intValue();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", c0ffr.LIZ);
                    eventMapBuilderNewBuilder.appendParam("enter_method", c0ffr.LIZIZ);
                    eventMapBuilderNewBuilder.appendParam("friends_num", iIntValue);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_friends_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.matelist.utils.MateListMobUtils", "com.ss.android.ugc.aweme.mate.matelist.utils.MateListMobUtils", "mobEnterFriendList", "(Lcom/ss/android/ugc/aweme/mate/managepage/PageParams;)V", "0");
                }
            }
        };
        C0FFK c0ffk = (C0FFK) this.j.getValue();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        c0ffk.LIZ(viewLifecycleOwner, r3);
        ((C0FFK) this.j.getValue()).LIZIZ(getArguments());
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1330, viewGroup, false);
    }
}
