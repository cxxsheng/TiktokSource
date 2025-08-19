package com.ss.android.ugc.aweme.projectscreen_api.multi_device.search;

import X.AbstractC841160WsR;
import X.C1679520thL;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MultiDeviceResumePortraitDialog extends DuxBasicPanelFragment {
    public static final C1679520thL Companion = new C1679520thL();
    public static WeakReference<MultiDeviceResumePortraitDialog> dialogInst;
    public static boolean mIsLive;
    public static MultiDeviceSearchView searchView;
    public ViewGroup containerFl;
    public View contentView;
    public final Lazy screenHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 532));
    public final Lazy panelHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 981));

    private final int getPanelHeight() {
        return ((Number) this.panelHeight$delegate.getValue()).intValue();
    }

    public final int getScreenHeight() {
        return ((Number) this.screenHeight$delegate.getValue()).intValue();
    }

    public final void setContentView(View view) {
        this.contentView = view;
    }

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
        setPanelHeader(new AbstractC841160WsR(contextRequireContext) { // from class: X.0WsS
            @Override // com.bytedance.dux.panel.header.BasicPanelHeader
            public final View LIZLLL() {
                View viewInflate = View.inflate(BasicPanelHeader.LIZ(this, this.LIZ), R.layout.__res_0x7f0d2632, null);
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.contentView == null) {
            dismiss();
        }
        Context context = getContext();
        if (context != null) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.containerFl = frameLayout;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, getPanelHeight()));
            View view = this.contentView;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, getPanelHeight()));
                ViewGroup viewGroup2 = this.containerFl;
                if (viewGroup2 != null) {
                    viewGroup2.addView(view);
                }
            }
            return this.containerFl;
        }
        return null;
    }
}
