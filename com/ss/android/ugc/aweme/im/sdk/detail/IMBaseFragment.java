package com.ss.android.ugc.aweme.im.sdk.detail;

import X.AbstractC1846960y3P;
import X.C06SA;
import X.C1832830xgc;
import X.C1846880y3H;
import X.C1846890y3I;
import X.InterfaceC1216840hf5;
import X.InterfaceC1834850xjs;
import X.InterfaceC1834940xk1;
import Y.ATListenerS620S0100000_13;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class IMBaseFragment extends CommonPageFragment implements InterfaceC1834940xk1 {
    public final C06SA c;
    public InterfaceC1834850xjs d;
    public C06SA e;
    public C1832830xgc f;

    public static final class Companion {
    }

    public abstract String getFragmentTag();

    public abstract int getLayoutId();

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/detail/IMBaseFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "IMBaseFragment";
    }

    public abstract void initParams();

    public abstract void initView();

    public int uV(int i) {
        return i;
    }

    public View vV() {
        return null;
    }

    public void wV() {
    }

    public void xV() {
    }

    public boolean jN() {
        onBackPressed();
        return false;
    }

    public void onBackPressed() {
        FragmentManager childFragmentManager;
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null && (childFragmentManager = parentFragment.getChildFragmentManager()) != null) {
            childFragmentManager.popBackStack();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C1832830xgc c1832830xgc = this.f;
        if (c1832830xgc != null) {
            c1832830xgc.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        View view = getView();
        if (view != null) {
            view.setFocusableInTouchMode(true);
        }
        View view2 = getView();
        if (view2 != null) {
            view2.setOnKeyListener(new View.OnKeyListener() { // from class: X.0xjr
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view3, int i, KeyEvent keyEvent) {
                    if (keyEvent.getAction() == 1 && i == 4) {
                        this.a.onBackPressed();
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    public IMBaseFragment(C06SA c06sa, InterfaceC1834850xjs interfaceC1834850xjs) {
        this.c = c06sa;
        this.d = interfaceC1834850xjs;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Activity activity;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initParams();
        initView();
        if (this.d != null) {
            this.f = new C1832830xgc();
            Context context = getContext();
            Window window = null;
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                window = activity.getWindow();
            }
            C1832830xgc c1832830xgc = this.f;
            if (c1832830xgc != null) {
                Context context2 = getContext();
                Intrinsics.checkNotNull(context2);
                Intrinsics.checkNotNullParameter(context2, "context");
                c1832830xgc.LIZ = context2;
                View view2 = getView();
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                c1832830xgc.LIZ(view2, window, new InterfaceC1216840hf5() { // from class: X.0xjq
                    @Override // X.InterfaceC1216840hf5
                    public final void onClosed() {
                        this.LIZ.wV();
                        InterfaceC1834850xjs interfaceC1834850xjs = this.LIZ.d;
                        if (interfaceC1834850xjs != null) {
                            interfaceC1834850xjs.onClose();
                        }
                        this.LIZ.getClass();
                        this.LIZ.getClass();
                    }

                    @Override // X.InterfaceC1216840hf5
                    public final void onOpened(int i) {
                        int iUV = this.LIZ.uV(i);
                        this.LIZ.xV();
                        InterfaceC1834850xjs interfaceC1834850xjs = this.LIZ.d;
                        if (interfaceC1834850xjs != null) {
                            interfaceC1834850xjs.LIZ(iUV);
                        }
                        this.LIZ.getClass();
                        this.LIZ.getClass();
                    }
                });
            }
        }
        View view3 = getView();
        if (view3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view3, new ATListenerS620S0100000_13(this, 6));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        AbstractC1846960y3P abstractC1846960y3P;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (ImSafeGroupBigFontSetting.LIZ()) {
            abstractC1846960y3P = C1846890y3I.LIZ;
        } else {
            abstractC1846960y3P = C1846880y3H.LIZ;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, abstractC1846960y3P)), getLayoutId(), viewGroup, false);
    }
}
