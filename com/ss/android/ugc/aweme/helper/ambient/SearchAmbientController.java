package com.ss.android.ugc.aweme.helper.ambient;

import X.C1177030gcs;
import X.C1177470gda;
import X.C1177920geJ;
import X.C893090Yu0;
import X.InterfaceC1177820ge9;
import X.InterfaceC901590ZIk;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.commodity.experiment.ECSearchAmbientOptAB;
import com.ss.android.ugc.aweme.discover.commodity.helper.CapsuleTextAmbientHelper;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.discover.tabguide.TabGuideHelper;
import com.ss.android.ugc.aweme.helper.ambient.config.AmbientBindParams;
import com.ss.android.ugc.aweme.helper.ambient.config.AmbientClientConfig;
import com.ss.android.ugc.aweme.helper.ambient.config.AmbientInitConfig;
import com.ss.android.ugc.aweme.helper.ambient.lifecycle.AmbientLifeCycleParams;
import com.ss.android.ugc.aweme.helper.ambient.lifecycle.AmbientShowParams;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAmbientController extends ViewModel implements InterfaceC901590ZIk, InterfaceC1177820ge9 {
    public static final /* synthetic */ int h = 0;
    public SearchBackgroundConfig b;
    public AmbientClientConfig c;
    public AmbientBindParams d;
    public AmbientInitConfig e;
    public final /* synthetic */ C1177470gda a = new C1177470gda();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(383));
    public Boolean g = Boolean.TRUE;

    @Override // X.InterfaceC1177820ge9
    public final void L51(AmbientLifeCycleParams lifeCycleParams) {
        Intrinsics.checkNotNullParameter(lifeCycleParams, "lifeCycleParams");
        this.a.L51(lifeCycleParams);
    }

    @Override // X.InterfaceC1177820ge9
    public final void bX0(AmbientShowParams showParams) {
        Intrinsics.checkNotNullParameter(showParams, "showParams");
        this.a.bX0(showParams);
    }

    @Override // X.InterfaceC1177820ge9
    public final void nN0(AmbientShowParams showParams) {
        Intrinsics.checkNotNullParameter(showParams, "showParams");
        this.a.nN0(showParams);
    }

    @Override // X.InterfaceC1177820ge9
    public final void sS0(AmbientLifeCycleParams lifeCycleParams) {
        Intrinsics.checkNotNullParameter(lifeCycleParams, "lifeCycleParams");
        this.a.sS0(lifeCycleParams);
    }

    @Override // X.InterfaceC901590ZIk
    public final SearchBackgroundConfig getSearchBackgroundConfig() {
        return this.b;
    }

    public final C1177030gcs Yk1() {
        return (C1177030gcs) this.f.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019e  */
    @Override // X.InterfaceC901590ZIk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void lw(com.ss.android.ugc.aweme.helper.ambient.config.AmbientBindParams r15) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.helper.ambient.SearchAmbientController.lw(com.ss.android.ugc.aweme.helper.ambient.config.AmbientBindParams):void");
    }

    @Override // X.InterfaceC901590ZIk
    public final void Xi0(FragmentActivity context, AmbientInitConfig ambientInitConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = ambientInitConfig;
        ArrayList arrayList = new ArrayList();
        final CapsuleTextAmbientHelper capsuleTextAmbientHelper = C893090Yu0.LIZ(context).ul1().LJL;
        final AmbientInitConfig ambientInitConfig2 = this.e;
        arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1177820ge9[]{new InterfaceC1177820ge9() { // from class: X.0gdc
            @Override // X.InterfaceC1177820ge9
            public final void L51(AmbientLifeCycleParams lifeCycleParams) {
                Intrinsics.checkNotNullParameter(lifeCycleParams, "lifeCycleParams");
            }

            @Override // X.InterfaceC1177820ge9
            public final void sS0(AmbientLifeCycleParams lifeCycleParams) {
                Intrinsics.checkNotNullParameter(lifeCycleParams, "lifeCycleParams");
            }

            @Override // X.InterfaceC1177820ge9
            public final void bX0(AmbientShowParams showParams) {
                Integer numValueOf;
                SearchHeaderBackgroundConfig searchHeaderBackgroundConfig;
                Intrinsics.checkNotNullParameter(showParams, "showParams");
                Set<Integer> set = TabGuideHelper.LIZ;
                SearchBackgroundConfig searchBackgroundConfig = showParams.getSearchBackgroundConfig();
                if (searchBackgroundConfig != null && (searchHeaderBackgroundConfig = searchBackgroundConfig.getSearchHeaderBackgroundConfig()) != null) {
                    numValueOf = Integer.valueOf(searchHeaderBackgroundConfig.getHeaderContentType());
                } else {
                    numValueOf = null;
                }
                TabGuideHelper.LJFF(numValueOf, false);
            }

            @Override // X.InterfaceC1177820ge9
            public final void nN0(AmbientShowParams showParams) {
                Integer numValueOf;
                SearchHeaderBackgroundConfig searchHeaderBackgroundConfig;
                Intrinsics.checkNotNullParameter(showParams, "showParams");
                Set<Integer> set = TabGuideHelper.LIZ;
                SearchBackgroundConfig searchBackgroundConfig = showParams.getSearchBackgroundConfig();
                if (searchBackgroundConfig != null && (searchHeaderBackgroundConfig = searchBackgroundConfig.getSearchHeaderBackgroundConfig()) != null) {
                    numValueOf = Integer.valueOf(searchHeaderBackgroundConfig.getHeaderContentType());
                } else {
                    numValueOf = null;
                }
                TabGuideHelper.LJFF(numValueOf, true);
            }
        }, new InterfaceC1177820ge9(capsuleTextAmbientHelper) { // from class: X.0gdF
            public final CapsuleTextAmbientHelper a;
            public SearchBackgroundConfig b;

            @Override // X.InterfaceC1177820ge9
            public final void sS0(AmbientLifeCycleParams lifeCycleParams) {
                Intrinsics.checkNotNullParameter(lifeCycleParams, "lifeCycleParams");
            }

            {
                this.a = capsuleTextAmbientHelper;
            }

            @Override // X.InterfaceC1177820ge9
            public final void L51(AmbientLifeCycleParams lifeCycleParams) {
                Intrinsics.checkNotNullParameter(lifeCycleParams, "lifeCycleParams");
                this.b = lifeCycleParams.getSearchBackgroundConfig();
            }

            @Override // X.InterfaceC1177820ge9
            public final void bX0(AmbientShowParams showParams) {
                CapsuleTextAmbientHelper capsuleTextAmbientHelper2;
                Intrinsics.checkNotNullParameter(showParams, "showParams");
                ECSearchAmbientOptAB eCSearchAmbientOptAB = ECSearchAmbientOptAB.LIZ;
                int source = showParams.getSource();
                eCSearchAmbientOptAB.getClass();
                if (!ECSearchAmbientOptAB.LJFF(source) && (capsuleTextAmbientHelper2 = this.a) != null) {
                    capsuleTextAmbientHelper2.LIZ();
                }
            }

            @Override // X.InterfaceC1177820ge9
            public final void nN0(AmbientShowParams showParams) {
                int headerContentType;
                SearchHeaderBackgroundConfig searchHeaderBackgroundConfig;
                SearchHeaderBackgroundConfig searchHeaderBackgroundConfig2;
                Intrinsics.checkNotNullParameter(showParams, "showParams");
                CapsuleTextAmbientHelper capsuleTextAmbientHelper2 = this.a;
                if (capsuleTextAmbientHelper2 != null) {
                    SearchBackgroundConfig searchBackgroundConfig = this.b;
                    int searchBarType = 0;
                    if (searchBackgroundConfig != null && (searchHeaderBackgroundConfig2 = searchBackgroundConfig.getSearchHeaderBackgroundConfig()) != null) {
                        headerContentType = searchHeaderBackgroundConfig2.getHeaderContentType();
                    } else {
                        headerContentType = 0;
                    }
                    SearchBackgroundConfig searchBackgroundConfig2 = this.b;
                    if (searchBackgroundConfig2 != null && (searchHeaderBackgroundConfig = searchBackgroundConfig2.getSearchHeaderBackgroundConfig()) != null) {
                        searchBarType = searchHeaderBackgroundConfig.getSearchBarType();
                    }
                    capsuleTextAmbientHelper2.inAmbient(headerContentType, searchBarType);
                }
            }
        }, new InterfaceC1177820ge9(ambientInitConfig2) { // from class: X.0gde
            public final AmbientInitConfig a;

            @Override // X.InterfaceC1177820ge9
            public final void L51(AmbientLifeCycleParams lifeCycleParams) {
                Intrinsics.checkNotNullParameter(lifeCycleParams, "lifeCycleParams");
            }

            @Override // X.InterfaceC1177820ge9
            public final void sS0(AmbientLifeCycleParams lifeCycleParams) {
                Intrinsics.checkNotNullParameter(lifeCycleParams, "lifeCycleParams");
            }

            {
                this.a = ambientInitConfig2;
            }

            @Override // X.InterfaceC1177820ge9
            public final void nN0(AmbientShowParams showParams) {
                Function0<FrameLayout> contentAreaContainerProvider;
                FrameLayout frameLayoutInvoke;
                Function0<FrameLayout> expandAreaContainerProvider;
                FrameLayout frameLayoutInvoke2;
                Intrinsics.checkNotNullParameter(showParams, "showParams");
                AmbientInitConfig ambientInitConfig3 = this.a;
                if (ambientInitConfig3 != null && (expandAreaContainerProvider = ambientInitConfig3.getExpandAreaContainerProvider()) != null && (frameLayoutInvoke2 = expandAreaContainerProvider.invoke()) != null) {
                    frameLayoutInvoke2.setVisibility(0);
                }
                AmbientInitConfig ambientInitConfig4 = this.a;
                if (ambientInitConfig4 != null && (contentAreaContainerProvider = ambientInitConfig4.getContentAreaContainerProvider()) != null && (frameLayoutInvoke = contentAreaContainerProvider.invoke()) != null) {
                    frameLayoutInvoke.setVisibility(0);
                }
            }

            @Override // X.InterfaceC1177820ge9
            public final void bX0(AmbientShowParams showParams) {
                Function0<FrameLayout> contentAreaContainerProvider;
                FrameLayout frameLayoutInvoke;
                Function0<FrameLayout> expandAreaContainerProvider;
                FrameLayout frameLayoutInvoke2;
                Function0<FrameLayout> contentAreaContainerProvider2;
                FrameLayout frameLayoutInvoke3;
                Function0<FrameLayout> expandAreaContainerProvider2;
                FrameLayout frameLayoutInvoke4;
                Intrinsics.checkNotNullParameter(showParams, "showParams");
                ECSearchAmbientOptAB eCSearchAmbientOptAB = ECSearchAmbientOptAB.LIZ;
                eCSearchAmbientOptAB.getClass();
                if (ECSearchAmbientOptAB.LIZIZ) {
                    if (!eCSearchAmbientOptAB.isSourceScroll(showParams.getSource())) {
                        AmbientInitConfig ambientInitConfig3 = this.a;
                        if (ambientInitConfig3 != null && (expandAreaContainerProvider2 = ambientInitConfig3.getExpandAreaContainerProvider()) != null && (frameLayoutInvoke4 = expandAreaContainerProvider2.invoke()) != null) {
                            frameLayoutInvoke4.setVisibility(4);
                        }
                        AmbientInitConfig ambientInitConfig4 = this.a;
                        if (ambientInitConfig4 != null && (contentAreaContainerProvider2 = ambientInitConfig4.getContentAreaContainerProvider()) != null && (frameLayoutInvoke3 = contentAreaContainerProvider2.invoke()) != null) {
                            frameLayoutInvoke3.setVisibility(4);
                            return;
                        }
                        return;
                    }
                    return;
                }
                AmbientInitConfig ambientInitConfig5 = this.a;
                if (ambientInitConfig5 != null && (expandAreaContainerProvider = ambientInitConfig5.getExpandAreaContainerProvider()) != null && (frameLayoutInvoke2 = expandAreaContainerProvider.invoke()) != null) {
                    frameLayoutInvoke2.setVisibility(4);
                }
                AmbientInitConfig ambientInitConfig6 = this.a;
                if (ambientInitConfig6 == null || (contentAreaContainerProvider = ambientInitConfig6.getContentAreaContainerProvider()) == null || (frameLayoutInvoke = contentAreaContainerProvider.invoke()) == null) {
                    return;
                }
                frameLayoutInvoke.setVisibility(4);
            }
        }, Yk1()}));
        List<InterfaceC1177820ge9> ambientLifeCycleObservers = ambientInitConfig.getAmbientLifeCycleObservers();
        if (ambientLifeCycleObservers != null) {
            arrayList.addAll(ambientLifeCycleObservers);
        }
        ((HashSet) this.a.a).clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C1177470gda c1177470gda = this.a;
            if (next == null) {
                c1177470gda.getClass();
            } else {
                ((HashSet) c1177470gda.a).add(next);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SearchAmbientController_init] observer.size: ");
        sb.append(arrayList.size());
        C1177920geJ.LIZIZ(StringBuilderCache.release(sb));
    }
}
