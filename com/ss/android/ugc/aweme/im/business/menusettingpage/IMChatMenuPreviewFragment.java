package com.ss.android.ugc.aweme.im.business.menusettingpage;

import X.AbstractC1866010yY8;
import X.C1723610uqS;
import X.C1726380uuv;
import X.C1726410uuy;
import X.C1846880y3H;
import X.C1865790yXm;
import X.InterfaceC1718760uid;
import X.InterfaceC1834940xk1;
import X.InterfaceC1847080y3b;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMChatMenuPreviewFragment extends AbstractC1866010yY8 implements InterfaceC1834940xk1 {
    public LinearLayout e;
    public C1723610uqS f;
    public ImTextTitleBar g;
    public ViewGroup h;
    public int j;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 328));

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "IMChatMenuPreviewFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/menusettingpage/IMChatMenuPreviewFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "IMChatMenuPreviewFragment";
    }

    @Override // X.InterfaceC1834940xk1
    public final boolean jN() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        FragmentActivity activity;
        Window window;
        super.onDestroyView();
        if (this.j != 0 && (activity = getActivity()) != null && (window = activity.getWindow()) != null) {
            window.setStatusBarColor(this.j);
        }
        C1723610uqS c1723610uqS = this.f;
        if (c1723610uqS != null) {
            Iterator it = ((ArrayList) c1723610uqS.LIZIZ).iterator();
            while (it.hasNext()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss((PopupWindow) it.next());
            }
        }
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        int statusBarColor;
        Window window;
        Window window2;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (window2 = activity.getWindow()) != null) {
            statusBarColor = window2.getStatusBarColor();
        } else {
            statusBarColor = 0;
        }
        this.j = statusBarColor;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (window = activity2.getWindow()) != null) {
            window.setStatusBarColor(0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0ur3] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        List<C1726380uuv> listLIZ;
        DmtTextView rightTexView;
        Drawable drawable;
        MutableLiveData<C1726410uuy> mutableLiveDataZk1;
        C1726410uuy value;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m6w);
        this.g = (ImTextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title_bar);
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x0d);
        C1723610uqS c1723610uqS = new C1723610uqS(new InterfaceC1718760uid() { // from class: X.0ur3
            @Override // X.InterfaceC1718760uid
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1718760uid
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1718760uid
            public final LinearLayout LJ() {
                return null;
            }

            @Override // X.InterfaceC1718760uid
            public final boolean LJFF() {
                return true;
            }

            @Override // X.InterfaceC1718760uid
            public final void LJI(Boolean bool) {
            }

            @Override // X.InterfaceC1718760uid
            public final LinearLayout LIZ() {
                return this.LIZ.e;
            }

            @Override // X.InterfaceC1718760uid
            public final ViewGroup LIZIZ() {
                return this.LIZ.e;
            }
        });
        this.f = c1723610uqS;
        IMChatMenuViewModel iMChatMenuViewModel = (IMChatMenuViewModel) this.k.getValue();
        if (iMChatMenuViewModel != null && (mutableLiveDataZk1 = iMChatMenuViewModel.Zk1()) != null && (value = mutableLiveDataZk1.getValue()) != null) {
            listLIZ = value.LIZ();
        } else {
            listLIZ = null;
        }
        c1723610uqS.LIZIZ(listLIZ);
        View view2 = getView();
        if (view2 != null) {
            if (C1865790yXm.LJIILJJIL()) {
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                drawable = ContextCompat.getDrawable(context, R.drawable.im_bg_menu_preview_out_dark);
            } else {
                Context context2 = getContext();
                Intrinsics.checkNotNull(context2);
                drawable = ContextCompat.getDrawable(context2, R.drawable.im_bg_menu_preview_out);
            }
            view2.setBackground(drawable);
        }
        ImTextTitleBar imTextTitleBar = this.g;
        if (imTextTitleBar != null) {
            imTextTitleBar.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0uvC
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
                    FragmentManager fragmentManager = this.LIZ.getFragmentManager();
                    if (fragmentManager != null) {
                        fragmentManager.popBackStack();
                    }
                }
            });
        }
        ImTextTitleBar imTextTitleBar2 = this.g;
        if (imTextTitleBar2 != null && (rightTexView = imTextTitleBar2.getRightTexView()) != null) {
            rightTexView.setText("");
        }
        ImTextTitleBar imTextTitleBar3 = this.g;
        if (imTextTitleBar3 != null) {
            imTextTitleBar3.setTitle(R.string.__res_0x7f11467b);
        }
        IMExtKt.LJIILL(this.g, StatusBarUtil.getStatusBarHeight());
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, C1846880y3H.LIZ)), R.layout.__res_0x7f0d1837, viewGroup, false);
    }
}
