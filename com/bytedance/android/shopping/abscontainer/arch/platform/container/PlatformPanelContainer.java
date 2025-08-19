package com.bytedance.android.shopping.abscontainer.arch.platform.container;

import X.AbstractC354900Doz;
import X.AbstractC355830DqU;
import X.C355550Dq2;
import X.C355560Dq3;
import X.C355810DqS;
import X.C355920Dqd;
import X.C356390DrO;
import X.C356580Drh;
import X.C356660Drp;
import X.C356930DsG;
import X.InterfaceC354840Dot;
import X.InterfaceC355980Dqj;
import X.InterfaceC356610Drk;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.shopping.abscontainer.arch.core.starter.PageInfo;
import com.bytedance.android.shopping.abscontainer.arch.platform.container.PlatformPanelContainer;
import com.ss.android.ugc.aweme.R;
import java.io.Serializable;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class PlatformPanelContainer<STATE extends InterfaceC354840Dot, PROPS extends C355810DqS> extends AppCompatDialogFragment implements InterfaceC356610Drk<STATE, PROPS>, InterfaceC355980Dqj {
    public static final C356930DsG Companion = new Object() { // from class: X.0DsG
    };
    public C356580Drh<STATE, PROPS> abstractContainer;
    public PageInfo pageInfo;
    public ConstraintLayout rootLayout;

    @Override // X.InterfaceC355980Dqj
    public Object getPlatformContainer() {
        return this;
    }

    @Override // X.InterfaceC356610Drk
    public abstract /* synthetic */ PROPS initCustomProps(PageInfo pageInfo);

    @Override // X.InterfaceC356610Drk
    public abstract /* synthetic */ STATE initCustomState();

    @Override // X.InterfaceC356610Drk
    public abstract /* synthetic */ C356390DrO injectCustomAbilities(YaTaInstance yaTaInstance);

    @Override // X.InterfaceC356610Drk
    public abstract /* synthetic */ Set<Object> injectSliceCustomElements();

    @Override // X.InterfaceC356610Drk
    public abstract /* synthetic */ AbstractC355830DqU<STATE, PROPS> injectUplinkApi();

    @Override // X.InterfaceC356610Drk
    public void preloadLayout(InterfaceC355980Dqj platformContainerDelegate) {
        Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
    }

    public void forceCloseContainer() {
        dismissAllowingStateLoss();
    }

    @Override // X.InterfaceC355980Dqj
    public ConstraintLayout getRootView() {
        return getRootLayout();
    }

    @Override // X.InterfaceC355980Dqj
    public Activity getContainerContext() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    @Override // X.InterfaceC355980Dqj
    public Window getContainerWindow() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            return dialog.getWindow();
        }
        return null;
    }

    public final ConstraintLayout getRootLayout() {
        ConstraintLayout constraintLayout = this.rootLayout;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootLayout");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C356580Drh<STATE, PROPS> c356580Drh = this.abstractContainer;
        if (c356580Drh != null) {
            c356580Drh.LIZIZ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C356580Drh<STATE, PROPS> c356580Drh = this.abstractContainer;
        if (c356580Drh != null) {
            c356580Drh.LJFF.LJIJJLI();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C356580Drh<STATE, PROPS> c356580Drh = this.abstractContainer;
        if (c356580Drh != null) {
            c356580Drh.LJFF.LJIJI();
        }
    }

    @Override // X.InterfaceC355980Dqj
    public void closeContainer() {
        C356580Drh<STATE, PROPS> c356580Drh = this.abstractContainer;
        if (c356580Drh == null || !c356580Drh.LJFF.LJIIIZ().LIZ) {
            dismissAllowingStateLoss();
        }
    }

    @Override // X.InterfaceC355980Dqj
    public View getActivityDecorView() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(requireActivity().getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        return viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
    }

    public final void setRootLayout(ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.rootLayout = constraintLayout;
    }

    @Override // X.InterfaceC356610Drk
    public C355560Dq3 initView(ConstraintLayout rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return C355920Dqd.LIZ.LIZ(rootView);
    }

    @Override // X.InterfaceC356610Drk
    public C356660Drp<STATE, PROPS> injectBizModule(C355550Dq2<STATE, PROPS> containerContext) {
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        return new C356660Drp<>();
    }

    @Override // X.InterfaceC356610Drk
    public Set<AbstractC354900Doz<STATE, PROPS>> injectCustomEvents(C355550Dq2<STATE, PROPS> containerContext) {
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        return SetsKt__SetsKt.emptySet();
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new PlatformPanelStyleDialog(contextRequireContext, getTheme());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        PageInfo pageInfo = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("pageInfo");
        } else {
            serializable = null;
        }
        if (serializable instanceof PageInfo) {
            pageInfo = (PageInfo) serializable;
        }
        this.pageInfo = pageInfo;
        setStyle(0, R.style.__res_0x7f12061a);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (!manager.isStateSaved()) {
            super.show(manager, str);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        PageInfo pageInfo = this.pageInfo;
        if (pageInfo != null) {
            C356580Drh<STATE, PROPS> c356580Drh = new C356580Drh<>(this, this, pageInfo);
            this.abstractContainer = c356580Drh;
            c356580Drh.LIZ();
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener(this) { // from class: X.0Drz
                public final /* synthetic */ PlatformPanelContainer<STATE, PROPS> a;

                {
                    this.a = this;
                }

                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 0) {
                        this.a.closeContainer();
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ConstraintLayout constraintLayout = new ConstraintLayout(getContext());
        constraintLayout.setClipChildren(false);
        constraintLayout.setClipToPadding(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, new ViewGroup.LayoutParams(-1, -1));
        setRootLayout(constraintLayout);
        if (viewGroup != null) {
            viewGroup.addView(getRootLayout());
        }
        return getRootLayout();
    }
}
