package com.ss.android.ugc.aweme.search.visualsearch.container.fragment;

import X.C0ZF3;
import X.C0ZHJ;
import X.C0ZHN;
import X.C0ZJ6;
import X.C1194790h5W;
import X.C1194880h5f;
import X.C1196770h8i;
import X.C776510URi;
import X.C837900WnB;
import X.C850710XIs;
import X.C885570Yhs;
import X.C891230Yr0;
import X.C893280YuJ;
import X.C894520YwJ;
import X.C896120Yyt;
import X.C901330ZHk;
import X.C901390ZHq;
import X.InterfaceC901380ZHp;
import X.InterfaceC901450ZHw;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment;
import com.ss.android.ugc.aweme.search.dynamic.business.config.TabDynamicDocumentFactory;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class VisualSearchModuleFragment extends ModuleFragment<C1194880h5f> {
    public DynamicDocument F;
    public VisualSearchResultViewModel G;
    public VisualSearchViewModel H;

    /* renamed from: J, reason: collision with root package name */
    public C896120Yyt f12199J;
    public boolean K;
    public RecyclerView M;
    public boolean I = true;
    public final String L = "vision_general";
    public final AObjectS159S0100000_21 N = new AObjectS159S0100000_21(this, 348);

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment
    public final void JV(int i, View view) {
    }

    public abstract void UV(Integer num);

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment, X.C0ZHK, X.C900270ZDi, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/visualsearch/container/fragment/VisualSearchModuleFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment, X.C0ZHK, X.C900270ZDi, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VisualSearchModuleFragment";
    }

    public String TV() {
        return this.L;
    }

    @Override // X.C0ZHK, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        C896120Yyt c896120Yyt;
        super.onPause();
        if (this.s && (c896120Yyt = this.f12199J) != null) {
            c896120Yyt.Zk1(getActivity(), this, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment, X.C0ZHK, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        C896120Yyt c896120Yyt;
        super.onResume();
        if (this.s && (c896120Yyt = this.f12199J) != null) {
            c896120Yyt.Zk1(getActivity(), this, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment
    public final void RV() {
        C1196770h8i<C0ZJ6<C1194880h5f>> c1196770h8iU6;
        C0ZJ6<C1194880h5f> c0zj6;
        C1194880h5f c1194880h5f;
        if (AvOutsideServiceImpl.LIZ().abTestService().abSearchVisionQuestionTabEnable()) {
            INetworkModule<C1194880h5f> iNetworkModuleMV = MV();
            if (iNetworkModuleMV != null && (c1196770h8iU6 = iNetworkModuleMV.U6()) != null && (c0zj6 = c1196770h8iU6.LJ) != null && (c1194880h5f = c0zj6.LIZIZ) != null && c1194880h5f.getBusinessData() != null) {
                super.RV();
                return;
            }
            return;
        }
        super.RV();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment
    public final void PV() {
        C1196770h8i<C0ZJ6<C1194880h5f>> c1196770h8iU6;
        C0ZJ6<C1194880h5f> c0zj6;
        C1194880h5f c1194880h5fWv;
        InterfaceC901450ZHw interfaceC901450ZHwNV = NV();
        if (interfaceC901450ZHwNV != null) {
            interfaceC901450ZHwNV.showLoading();
        }
        INetworkModule<C1194880h5f> iNetworkModuleMV = MV();
        if (iNetworkModuleMV != null && (c1196770h8iU6 = iNetworkModuleMV.U6()) != null && (c0zj6 = c1196770h8iU6.LJ) != null) {
            try {
                C1194880h5f c1194880h5f = c0zj6.LIZIZ;
                if (c1194880h5f.getBusinessData() != null) {
                    InterfaceC901450ZHw interfaceC901450ZHwNV2 = NV();
                    if (interfaceC901450ZHwNV2 != null) {
                        interfaceC901450ZHwNV2.reset();
                    }
                    if (c0zj6.LIZ.LIZ == INetworkModule.RequestType.REFRESH) {
                        C901330ZHk c901330ZHkHV = HV();
                        INetworkModule<C1194880h5f> iNetworkModuleMV2 = MV();
                        if (iNetworkModuleMV2 != null) {
                            c1194880h5fWv = iNetworkModuleMV2.wv();
                        } else {
                            c1194880h5fWv = null;
                        }
                        c901330ZHkHV.LJIIIZ = c1194880h5fWv;
                        HV().LJIIJ = c1194880h5f;
                        C901330ZHk c901330ZHkHV2 = HV();
                        C776510URi c776510URi = c0zj6.LIZJ;
                        c901330ZHkHV2.LJIIJJI = c776510URi;
                        if (c776510URi == null || !c776510URi.LIZ) {
                            InterfaceC901380ZHp<? super C1194880h5f> interfaceC901380ZHpKV = KV();
                            if (interfaceC901380ZHpKV != null) {
                                interfaceC901380ZHpKV.LJJJJL();
                            }
                        } else {
                            InterfaceC901380ZHp<? super C1194880h5f> interfaceC901380ZHpKV2 = KV();
                            if (interfaceC901380ZHpKV2 != null) {
                                interfaceC901380ZHpKV2.LJJIL();
                            }
                        }
                        InterfaceC901380ZHp<? super C1194880h5f> interfaceC901380ZHpKV3 = KV();
                        if (interfaceC901380ZHpKV3 != null) {
                            interfaceC901380ZHpKV3.LJJIZ(c1194880h5f);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.con.fra.vis16", "hpre3d", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment
    public final void OV(C0ZJ6<C1194880h5f> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.LIZIZ.getBusinessData() != null) {
            super.OV(data);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment, X.C0ZHK, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.G = C837900WnB.LIZ(getActivity());
        this.H = C1194790h5W.LIZ(getActivity());
        this.f12199J = C891230Yr0.LIZ(this);
    }

    @Override // X.C0ZHK
    public final void IV(Bundle bundle) {
        C901390ZHq c901390ZHq;
        C0ZHJ c0zhj;
        C901390ZHq c901390ZHq2;
        C901330ZHk c901330ZHkLJIILLIIL;
        for (C0ZHN c0zhn : this.q) {
            boolean z = c0zhn instanceof C901390ZHq;
            if (z && (c901390ZHq = (C901390ZHq) c0zhn) != null && c901390ZHq.a != null) {
                if (z && (c901390ZHq2 = (C901390ZHq) c0zhn) != null && (c901330ZHkLJIILLIIL = c901390ZHq2.LJIILLIIL()) != null) {
                    this.r = c901330ZHkLJIILLIIL;
                }
                if ((c0zhn instanceof C0ZHJ) && (c0zhj = (C0ZHJ) c0zhn) != null) {
                    c0zhj.onCreate(bundle);
                }
            }
        }
        if (this.r == null) {
            super.IV(bundle);
        }
    }

    @Override // X.C0ZHK, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        MutableLiveData mutableLiveDataDl1;
        View view;
        MutableLiveData mutableLiveDataDl12;
        VisualSearchResultViewModel visualSearchResultViewModel;
        C896120Yyt c896120Yyt = this.f12199J;
        if (c896120Yyt != null) {
            c896120Yyt.Zk1(getActivity(), this, z);
        }
        super.setUserVisibleHint(z);
        if (z) {
            if (!this.I && (visualSearchResultViewModel = this.G) != null) {
                visualSearchResultViewModel.j = "switch_tab";
            }
            VisualSearchResultViewModel visualSearchResultViewModel2 = this.G;
            if (visualSearchResultViewModel2 != null && (mutableLiveDataDl12 = visualSearchResultViewModel2.dl1(TV())) != null) {
                mutableLiveDataDl12.observe(this, this.N);
            }
            if (AvOutsideServiceImpl.LIZ().abTestService().abSearchVisionQuestionTabEnable() && (view = getView()) != null) {
                view.requestLayout();
            }
        } else {
            VisualSearchResultViewModel visualSearchResultViewModel3 = this.G;
            if (visualSearchResultViewModel3 != null && (mutableLiveDataDl1 = visualSearchResultViewModel3.dl1(TV())) != null) {
                mutableLiveDataDl1.removeObserver(this.N);
            }
        }
        BtmViewPagerUtils.INSTANCE.setUserVisibleHint(this, z);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment, X.C0ZHK, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Context context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.M = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cj);
        if (this.K && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z2u)) != null) {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#fbfbfb"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#f8f8f8")});
            gradientDrawable.setShape(0);
            gradientDrawable.setGradientType(0);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) C850710XIs.LIZIZ(60);
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
        Map<String, Object> map = C894520YwJ.LIZ;
        if (C894520YwJ.LJ(TV()) && (context = getContext()) != null) {
            this.F = TabDynamicDocumentFactory.LIZ.LIZ(new C893280YuJ(null, TV(), null, this, context, new C885570Yhs(this.M), false, false, null, 1925));
            C0ZF3 c0zf3 = HV().LJIILJJIL;
            if (c0zf3 != null) {
                CachalotContext cachalotContext = c0zf3.k;
                Intrinsics.checkNotNull(cachalotContext);
                if (cachalotContext != null) {
                    cachalotContext.LIZIZ(DynamicDocument.class, new ALambdaS852S0100000_21(this, 1024));
                }
            }
        }
    }
}
