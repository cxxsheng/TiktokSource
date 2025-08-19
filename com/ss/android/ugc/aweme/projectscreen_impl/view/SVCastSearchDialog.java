package com.ss.android.ugc.aweme.projectscreen_impl.view;

import X.AbstractC841160WsR;
import X.C2264881De7;
import X.C2265011DeK;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.ott.sourceui.api.plugin.view.ICastPluginSearchDialog;
import com.bytedance.ott.sourceui.api.plugin.view.ICastPluginSearchView;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SVCastSearchDialog extends DuxBasicPanelFragment implements ICastPluginSearchDialog {
    public static final C2265011DeK Companion = new Object() { // from class: X.1DeK
    };
    public static WeakReference<SVCastSearchDialog> dialogInst;
    public ViewGroup containerFl;
    public View contentView;
    public final Lazy screenHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 533));
    public final Lazy panelHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 495));

    private final int getPanelHeight() {
        return ((Number) this.panelHeight$delegate.getValue()).intValue();
    }

    public final int getScreenHeight() {
        return ((Number) this.screenHeight$delegate.getValue()).intValue();
    }

    public final void setContentView(View view) {
        this.contentView = view;
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C2264881De7.LIZJ.setValue(Boolean.FALSE);
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.view.ICastPluginSearchDialog
    public void changeView(View view) {
        if (view != null) {
            ViewGroup viewGroup = this.containerFl;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
            ViewGroup viewGroup2 = this.containerFl;
            if (viewGroup2 != null) {
                viewGroup2.addView(view);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setFixedPanelHeight(true);
        setMaxPanelHeight(getPanelHeight());
        setBackgroundDimEnable(false);
        final Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        setPanelHeader(new AbstractC841160WsR(contextRequireContext) { // from class: X.0WsT
            @Override // com.bytedance.dux.panel.header.BasicPanelHeader
            public final View LIZLLL() {
                View viewInflate = View.inflate(BasicPanelHeader.LIZ(this, this.LIZ), R.layout.__res_0x7f0d35bd, null);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                return viewInflate;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextRequireContext, false, 0);
                Intrinsics.checkNotNullParameter(contextRequireContext, "context");
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ICastPluginSearchView iCastPluginSearchView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.contentView == null) {
            dismiss();
        }
        Context context = getContext();
        if (context == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.containerFl = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, getPanelHeight()));
        View view = this.contentView;
        if (view != 0) {
            if ((view instanceof ICastPluginSearchView) && (iCastPluginSearchView = (ICastPluginSearchView) view) != null) {
                iCastPluginSearchView.setDialog(this);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, getPanelHeight()));
            ViewGroup viewGroup2 = this.containerFl;
            if (viewGroup2 != null) {
                viewGroup2.addView(view);
            }
        }
        return this.containerFl;
    }
}
