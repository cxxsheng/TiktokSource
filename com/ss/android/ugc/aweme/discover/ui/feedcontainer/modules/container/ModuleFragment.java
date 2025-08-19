package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container;

import X.C0UJM;
import X.C0ZHK;
import X.C0ZJ2;
import X.C0ZJ6;
import X.C1182980gmT;
import X.C1183850gns;
import X.C1196770h8i;
import X.C1IUN;
import X.C899050Z8q;
import X.C901330ZHk;
import X.C901340ZHl;
import X.C901410ZHs;
import X.C901420ZHt;
import X.InterfaceC901380ZHp;
import X.InterfaceC901450ZHw;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.ss.android.ugc.aweme.discover.absettings.SearchPlayInfoLeakOpt;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class ModuleFragment<T> extends C0ZHK {
    public static final C901340ZHl D;
    public static final /* synthetic */ KProperty<Object>[] E;
    public boolean B;
    public String x;
    public int y;
    public String z;
    public final C901410ZHs u = new C901410ZHs(this);
    public final C901410ZHs v = new C901410ZHs(this);
    public final C901410ZHs w = new C901410ZHs(this);
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21((ModuleFragment) this, 622));
    public boolean C = true;

    public void PV() {
    }

    public void SV(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Override // X.C0ZHK, X.C900270ZDi, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/container/ModuleFragment";
    }

    @Override // X.C0ZHK, X.C900270ZDi, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ModuleFragment";
    }

    public void RV() {
        InterfaceC901450ZHw interfaceC901450ZHwNV = NV();
        if (interfaceC901450ZHwNV != null) {
            interfaceC901450ZHwNV.reset();
        }
    }

    @Override // X.InterfaceC872300Y3t
    public final String getIdentifier() {
        String str = this.x;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("identifier");
            return null;
        }
        return str;
    }

    @Override // X.C0ZHK, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.B = false;
        JV(-1, getView());
    }

    public final InterfaceC901380ZHp<? super T> KV() {
        C901410ZHs c901410ZHs = this.w;
        KProperty<Object> property = E[2];
        c901410ZHs.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        return (InterfaceC901380ZHp) c901410ZHs.LIZ;
    }

    public final INetworkModule<T> MV() {
        C901410ZHs c901410ZHs = this.u;
        KProperty<Object> property = E[0];
        c901410ZHs.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        return (INetworkModule) c901410ZHs.LIZ;
    }

    public final InterfaceC901450ZHw NV() {
        C901410ZHs c901410ZHs = this.v;
        KProperty<Object> property = E[1];
        c901410ZHs.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        return (InterfaceC901450ZHw) c901410ZHs.LIZ;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(ModuleFragment.class, "networkModule", "getNetworkModule()Lcom/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/base/proto/INetworkModule;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(ModuleFragment.class, "statusViewModule", "getStatusViewModule()Lcom/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/base/proto/IStatusViewModule;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(ModuleFragment.class, "feedViewModule", "getFeedViewModule()Lcom/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/base/proto/IFeedViewModule;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        E = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        D = new C901340ZHl();
    }

    @Override // X.C0ZHK, X.C900270ZDi, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Lazy lazy = SearchPlayInfoLeakOpt.LIZ;
        if (((Boolean) SearchPlayInfoLeakOpt.LIZ.getValue()).booleanValue()) {
            q qVar = q.a.LIZ;
            String str = this.x;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("identifier");
                str = null;
            }
            qVar.LIZ(str);
        }
    }

    @Override // X.InterfaceC901430ZHu
    public final void iP(C1183850gns<?> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        INetworkModule<T> iNetworkModuleMV = MV();
        if (iNetworkModuleMV != null) {
            iNetworkModuleMV.iP(request);
        }
        HV().LJI = request;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i = newConfig.orientation;
        if (i != this.y) {
            this.y = i;
            JV(newConfig.screenWidthDp, getView());
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        String str = this.x;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("identifier");
            str = null;
        }
        outState.putString("identifier", str);
        outState.putString("btmPageId", this.z);
    }

    public void OV(C0ZJ6<T> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        T t2 = data.LIZIZ;
        if (t2 != null) {
            int i = C0UJM.LIZ[data.LIZ.LIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    InterfaceC901380ZHp<? super T> interfaceC901380ZHpKV = KV();
                    if (interfaceC901380ZHpKV != null) {
                        interfaceC901380ZHpKV.LJJIIJ(t2);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC901380ZHp<? super T> interfaceC901380ZHpKV2 = KV();
            if (interfaceC901380ZHpKV2 == null) {
                return;
            }
            interfaceC901380ZHpKV2.LJJIZ(t2);
        }
    }

    @Override // X.InterfaceC901430ZHu
    public final void Rx(C1183850gns<?> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        SearchResultShowEvent searchResultShowEventLJIILIIL = C1182980gmT.LIZ.LJIILIIL(this.p);
        if (searchResultShowEventLJIILIIL != null) {
            if (this.C) {
                searchResultShowEventLJIILIIL.LJIIL();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            SV(linkedHashMap);
            searchResultShowEventLJIILIIL.LJJIFFI(linkedHashMap);
            searchResultShowEventLJIILIIL.LJLJI = null;
            searchResultShowEventLJIILIIL.LJII(this.B);
        }
        if (this.C) {
            this.C = false;
        }
        INetworkModule<T> iNetworkModuleMV = MV();
        if (iNetworkModuleMV != null) {
            iNetworkModuleMV.Rx(request);
        }
        HV().LJI = request;
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ZHz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1176270gbe.LJIIJ = true;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0ZHK, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C1196770h8i<C0ZJ2> c1196770h8iQ6;
        C1196770h8i<C0ZJ6<T>> c1196770h8iU6;
        boolean z;
        super.onCreate(bundle);
        if (bundle != null) {
            String string = bundle.getString("btmPageId");
            if (string != null) {
                this.z = string;
            }
            String string2 = bundle.getString("identifier");
            if (string2 != null) {
                this.x = string2;
            }
        }
        C901330ZHk c901330ZHkHV = HV();
        String str = this.x;
        C1196770h8i<C0ZJ6<?>> c1196770h8i = 0;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("identifier");
            str = null;
        }
        c901330ZHkHV.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c901330ZHkHV.LJIILLIIL = str;
        if (!TextUtils.isEmpty(this.z)) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            String str2 = this.z;
            if (str2 == null) {
                str2 = "";
            }
            btmSDK.registerPageInstance(this, str2, true);
        }
        C901330ZHk c901330ZHkHV2 = HV();
        INetworkModule<T> iNetworkModuleMV = MV();
        if (iNetworkModuleMV != null) {
            c1196770h8iQ6 = iNetworkModuleMV.q6();
        } else {
            c1196770h8iQ6 = null;
        }
        c901330ZHkHV2.LJII = c1196770h8iQ6;
        C901330ZHk c901330ZHkHV3 = HV();
        INetworkModule<T> iNetworkModuleMV2 = MV();
        if (iNetworkModuleMV2 != null) {
            c1196770h8iU6 = iNetworkModuleMV2.U6();
        } else {
            c1196770h8iU6 = null;
        }
        if (c1196770h8iU6 instanceof C1196770h8i) {
            c1196770h8i = c1196770h8iU6;
        }
        c901330ZHkHV3.LJIIIIZZ = c1196770h8i;
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        this.B = z;
        HV().LJIIZILJ = this.o;
    }

    public void JV(int i, View view) {
        if (C899050Z8q.LIZ) {
            C1IUN.LIZJ.LLILZLL(i, view);
        }
    }

    @Override // X.InterfaceC901430ZHu
    public void Rv(C901420ZHt requestAction, C1183850gns<?> request) {
        Intrinsics.checkNotNullParameter(requestAction, "requestAction");
        Intrinsics.checkNotNullParameter(request, "request");
        INetworkModule<T> iNetworkModuleMV = MV();
        if (iNetworkModuleMV != null) {
            iNetworkModuleMV.Rv(requestAction, request);
        }
        HV().LJI = request;
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ZI0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1176270gbe.LJIIJ = true;
                }
            });
        }
    }

    @Override // X.C0ZHK, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C1196770h8i<C0ZJ6<T>> c1196770h8iU6;
        C1196770h8i<C0ZJ2> c1196770h8iQ6;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        INetworkModule<T> iNetworkModuleMV = MV();
        if (iNetworkModuleMV != null && (c1196770h8iQ6 = iNetworkModuleMV.q6()) != null) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            c1196770h8iQ6.LIZ(viewLifecycleOwner, new AObjectS159S0100000_21(this, 241));
        }
        PV();
        INetworkModule<T> iNetworkModuleMV2 = MV();
        if (iNetworkModuleMV2 != null && (c1196770h8iU6 = iNetworkModuleMV2.U6()) != null) {
            LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            c1196770h8iU6.LIZ(viewLifecycleOwner2, new AObjectS159S0100000_21(this, 242));
        }
        this.y = getResources().getConfiguration().orientation;
    }

    @Override // X.C0ZHK, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View statusView;
        ViewGroup viewGroup2;
        View feedView;
        ViewGroup viewGroup3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        Context context = getContext();
        View viewLJJIJL = null;
        if (context == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        InterfaceC901380ZHp<? super T> interfaceC901380ZHpKV = KV();
        if (interfaceC901380ZHpKV != null && (feedView = interfaceC901380ZHpKV.getFeedView()) != null) {
            ViewParent parent = feedView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, feedView);
            }
            frameLayout.addView(feedView);
        }
        InterfaceC901450ZHw interfaceC901450ZHwNV = NV();
        if (interfaceC901450ZHwNV != null && (statusView = interfaceC901450ZHwNV.getStatusView()) != null) {
            ViewParent parent2 = statusView.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, statusView);
            }
            frameLayout.addView(statusView);
        }
        C901330ZHk c901330ZHkHV = HV();
        InterfaceC901380ZHp<? super T> interfaceC901380ZHpKV2 = KV();
        if (interfaceC901380ZHpKV2 != null) {
            viewLJJIJL = interfaceC901380ZHpKV2.LJJIJL();
        }
        c901330ZHkHV.LJFF = viewLJJIJL;
        return frameLayout;
    }
}
