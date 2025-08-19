package com.ss.android.ugc.aweme.im.sdk.module.session.fold;

import X.C1720520ulT;
import X.C1728470uyI;
import X.C1738730vEq;
import X.C1837890xom;
import X.C1846980y3R;
import X.C1E64;
import X.C398280Fcl;
import X.InterfaceC1721500un3;
import X.InterfaceC1728110uxi;
import X.InterfaceC1738710vEo;
import X.InterfaceC1847080y3b;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FoldListFragment extends Fragment implements InterfaceC1721500un3, C1E64, InterfaceC1738710vEo, SceneInterface {
    public ImTextTitleBar d;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(132));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 532));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/module/session/fold/FoldListFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FoldListFragment";
    }

    @Override // X.InterfaceC1721500un3
    public final RipsScene getScene() {
        return RipsScene.SessionList;
    }

    @Override // X.C1E64
    public final boolean enableContextProvider() {
        return C1846980y3R.LIZ.LIZIZ();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1738730vEq.LIZJ(this);
    }

    @Override // X.InterfaceC1721500un3
    public final InterfaceC1728110uxi getRipsContext() {
        return (InterfaceC1728110uxi) this.c.getValue();
    }

    @Override // X.C1E64
    public final FragmentActivity provideActivity() {
        return (FragmentActivity) this.e.getValue();
    }

    @Override // X.C1E64
    public final Application provideApplication() {
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return application;
    }

    @Override // X.C1E64
    public final Context provideApplicationContext() {
        Context applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    @Override // X.C1E64
    public final Context provideContext() {
        return (Context) this.e.getValue();
    }

    @Override // X.InterfaceC1738710vEo
    public final void refreshUnReadCount(int i) {
        ImTextTitleBar imTextTitleBar = this.d;
        if (imTextTitleBar != null) {
            imTextTitleBar.setLeftUnReadCount(i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ImTextTitleBar imTextTitleBar;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ImTextTitleBar imTextTitleBar2 = (ImTextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title_bar);
        this.d = imTextTitleBar2;
        if (imTextTitleBar2 != null) {
            imTextTitleBar2.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0LyX
                @Override // X.InterfaceC1847080y3b
                public final void LIZ() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void R3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void S3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void T3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void U3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void V3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void W3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void X3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void Y3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZIZ() {
                    FragmentActivity activity = this.LIZ.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
            });
        }
        ImTextTitleBar imTextTitleBar3 = this.d;
        if (imTextTitleBar3 != null) {
            imTextTitleBar3.setLeftUnReadCount(C1738730vEq.LIZ());
        }
        if (ImSafeGroupBigFontSetting.LIZ() && (imTextTitleBar = this.d) != null) {
            C398280Fcl.LIZ(imTextTitleBar);
        }
        C1738730vEq.LIZIZ(this);
        RipsDslKt.attach(this, null, new ALambdaS867S0100000_36(this, 533));
        C1837890xom.LIZ();
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext((Context) this.e.getValue()), R.layout.__res_0x7f0d1811, viewGroup, false);
    }

    @Override // X.InterfaceC1721500un3
    public final <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindInternal(T t2, int i, Class<T> cls, Class<L> cls2, Class<S> cls3) {
        C1728470uyI.LIZ(this, t2, i, cls, cls2, cls3);
    }
}
