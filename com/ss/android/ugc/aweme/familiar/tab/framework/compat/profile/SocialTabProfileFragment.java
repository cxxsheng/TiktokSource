package com.ss.android.ugc.aweme.familiar.tab.framework.compat.profile;

import X.AbstractC19287710Rc;
import X.C10P5;
import X.C1D11;
import X.C1D1Z;
import X.C2253201D0x;
import X.C2253211D0y;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class SocialTabProfileFragment extends AbstractC19287710Rc implements IProfileTabVisibleListener {
    public static final /* synthetic */ int o = 0;
    public IProfileTabManager l;

    /* renamed from: m, reason: collision with root package name */
    public C10P5 f9754m;
    public C2253201D0x n;

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/familiar/tab/framework/compat/profile/SocialTabProfileFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SocialTabProfileFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
    }

    public final C1D1Z HV() {
        C2253201D0x c2253201D0x = this.n;
        if (c2253201D0x != null) {
            return (C1D1Z) c2253201D0x.uV(C1D1Z.class);
        }
        return null;
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        C1D1Z c1d1zHV = HV();
        if (c1d1zHV != null) {
            c1d1zHV.LJIILLIIL();
        }
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        C1D1Z c1d1zHV = HV();
        if (c1d1zHV != null) {
            return c1d1zHV.LJJI();
        }
        return null;
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        C1D1Z c1d1zHV = HV();
        if (c1d1zHV == null || !c1d1zHV.LJJJZ()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
        C1D1Z c1d1zHV = HV();
        if (c1d1zHV != null) {
            c1d1zHV.LLLLZLL();
        }
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        C1D1Z c1d1zHV = HV();
        if (c1d1zHV != null) {
            return c1d1zHV.isEmpty();
        }
        return true;
    }

    @Override // X.AbstractC19287710Rc
    public final int j7() {
        C1D1Z c1d1zHV = HV();
        if (c1d1zHV != null) {
            return c1d1zHV.j7();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C2253211D0y.LIZIZ(getArguments());
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void W(User user) {
        super.W(user);
        C1D1Z c1d1zHV = HV();
        if (c1d1zHV != null) {
            c1d1zHV.l7(user);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        String string;
        C1D11 c1d11;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("bundle_key_social_tab_config")) != null && (c1d11 = (C1D11) ((LinkedHashMap) C2253201D0x.f).get(string)) != null) {
            C2253211D0y.LIZ(arguments, string, c1d11);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String str;
        String string;
        super.onCreate(bundle);
        C1D11 c1d11LIZIZ = C2253211D0y.LIZIZ(getArguments());
        if (c1d11LIZIZ == null) {
            return;
        }
        C10P5 c10p5 = this.f9754m;
        if (c10p5 == null || (str = c10p5.LJIIL) == null) {
            str = "";
        }
        c1d11LIZIZ.LJIIJ = str;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("bundle_key_social_tab_config")) != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("social_tab_fragment");
            sb.append('_');
            sb.append(string);
            if (childFragmentManager.findFragmentByTag(StringBuilderCache.release(sb)) == null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("wrap_by_profile_");
                sb2.append(string);
                C2253201D0x c2253201D0xLIZJ = C2253211D0y.LIZJ(StringBuilderCache.release(sb2), c1d11LIZIZ);
                this.n = c2253201D0xLIZJ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("social_tab_fragment");
                sb3.append('_');
                sb3.append(string);
                fragmentTransactionBeginTransaction.replace(R.id.content, c2253201D0xLIZJ, StringBuilderCache.release(sb3));
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener
    public final void V0(boolean z, IProfileTabVisibleListener.VisibleChangeType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        C1D1Z c1d1zHV = HV();
        if (c1d1zHV != null) {
            c1d1zHV.V0(z, changeType);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1D1Z c1d1zHV = HV();
        if (c1d1zHV != null) {
            c1d1zHV.n7(this.f9754m, new ALambdaS879S0100000_48(this, BuildConfig.VERSION_CODE));
        }
        if (this.c) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1D1c
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1D0T c1d0t;
                    C2253201D0x c2253201D0x = this.a.n;
                    if (c2253201D0x != null && (c1d0t = (C1D0T) c2253201D0x.uV(C1D0T.class)) != null) {
                        c1d0t.LLILZLL();
                    }
                }
            });
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        this.d = data.LIZLLL;
        this.l = data.LJIJJ;
        this.f9754m = data;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FrameLayout frameLayout = new FrameLayout(inflater.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(R.id.content);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.familiar.tab.framework.compat.profile.SocialTabProfileFragment.onCreateView()");
        return frameLayout;
    }
}
