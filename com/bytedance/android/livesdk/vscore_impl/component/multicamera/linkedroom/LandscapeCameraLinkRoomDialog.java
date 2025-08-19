package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom;

import X.AnonymousClass0701;
import X.C07FE;
import X.C07JM;
import X.C07JQ;
import X.C07JV;
import X.C1621630sBy;
import X.C1883707Jg;
import X.C1883907Ji;
import X.C1884907Js;
import X.InterfaceC1162204Zt;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LandscapeCameraLinkRoomDialog extends AdaptiveDialogFragment implements C07FE {
    public static final C07JM Companion = new Object() { // from class: X.07JM
    };
    public boolean isVertical;
    public Context mContext;
    public DataCenter mDataCenter;

    public final Context getMContext() {
        return this.mContext;
    }

    public final DataCenter getMDataCenter() {
        return this.mDataCenter;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public boolean isVertical() {
        return this.isVertical;
    }

    @Override // X.C07FE
    public int getActualContentWidth() {
        return getDialogWidth();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.07JL] */
    private final Widget createWidget() {
        return new C1884907Js(new C07JQ() { // from class: X.07JL
            @Override // X.C07JQ
            public final void dismiss() {
                this.LIZ.dismiss();
            }
        });
    }

    private final int getDialogWidth() {
        IRoom iRoomLJ;
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            iRoomLJ = C1883907Ji.LJ(dataCenter);
        } else {
            iRoomLJ = null;
        }
        if (C1883707Jg.LJIIIZ(iRoomLJ)) {
            return UtilityKotlinExtentionsKt.LJIIJ(375);
        }
        return UtilityKotlinExtentionsKt.LJIIJ(264);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHa;
        MatchRoomLandScapeAnimUtil.LIZ.LJI("MatchRoomMultiCameraDialog");
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.mDataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtHa = c07jvLJIJI.Ha()) != null) {
            interfaceC1162204ZtHa.setValue(Boolean.FALSE);
        }
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHa;
        MatchRoomLandScapeAnimUtil.LIZ.LJI("MatchRoomMultiCameraDialog");
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.mDataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtHa = c07jvLJIJI.Ha()) != null) {
            interfaceC1162204ZtHa.setValue(Boolean.FALSE);
        }
        super.dismissAllowingStateLoss();
    }

    @Override // com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }

    public final void setMDataCenter(DataCenter dataCenter) {
        this.mDataCenter = dataCenter;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public void setVertical(boolean z) {
        this.isVertical = z;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        dismiss();
    }

    private final void loadWidget(Widget widget) {
        WidgetManager widgetManagerOf = WidgetManager.of(this, getView());
        widgetManagerOf.setDataCenter(this.mDataCenter);
        widgetManagerOf.load(R.id.container, widget);
    }

    @Override // com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        View bottomSheetView;
        Dialog dialog;
        View viewFindViewById;
        CoordinatorLayout.LayoutParams layoutParams3;
        CoordinatorLayout.LayoutParams layoutParams4;
        LiveBottomSheetDialog liveBottomSheetDialog;
        super.onActivityCreated(bundle);
        View view = getView();
        ViewGroup.LayoutParams layoutParams5 = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 != null) {
            layoutParams2.width = getDialogWidth();
            layoutParams2.gravity = 8388613;
            layoutParams2.height = C1621630sBy.LJIIZILJ(getActivity());
            View view2 = getView();
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
            }
        }
        Dialog dialog2 = getDialog();
        if ((dialog2 instanceof LiveBottomSheetDialog) && (liveBottomSheetDialog = (LiveBottomSheetDialog) dialog2) != null) {
            bottomSheetView = liveBottomSheetDialog.getBottomSheetView();
            if (bottomSheetView != null) {
                bottomSheetView.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0863a4));
                layoutParams5 = bottomSheetView.getLayoutParams();
            }
        } else {
            bottomSheetView = null;
        }
        if ((layoutParams5 instanceof CoordinatorLayout.LayoutParams) && (layoutParams4 = (CoordinatorLayout.LayoutParams) layoutParams5) != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams4).width = getDialogWidth();
            layoutParams4.gravity = 8388613;
            ((ViewGroup.MarginLayoutParams) layoutParams4).height = C1621630sBy.LJIIZILJ(getActivity());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bottomSheetView, layoutParams4);
        }
        if ((this.mContext instanceof Activity) && (dialog = getDialog()) != null && (viewFindViewById = dialog.findViewById(R.id._1fo_res_0x7f0ab2a4)) != null) {
            ViewGroup.LayoutParams layoutParams6 = viewFindViewById.getLayoutParams();
            if ((layoutParams6 instanceof CoordinatorLayout.LayoutParams) && (layoutParams3 = (CoordinatorLayout.LayoutParams) layoutParams6) != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams3).width = C1621630sBy.LJIJ() - getDialogWidth();
                layoutParams3.gravity = 8388611;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams3);
            }
            LiveAccessibilityHelper.LIZIZ(viewFindViewById, "关闭", true);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHa;
        Intrinsics.checkNotNullParameter(view, "view");
        MatchRoomLandScapeAnimUtil.LIZ.getClass();
        MatchRoomLandScapeAnimUtil.LJIJJ("MatchRoomMultiCameraDialog", this, -1);
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.mDataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtHa = c07jvLJIJI.Ha()) != null) {
            interfaceC1162204ZtHa.setValue(Boolean.TRUE);
        }
        super.onViewCreated(view, bundle);
        Context context = this.mContext;
        if (context != null && (context instanceof FragmentActivity)) {
            loadWidget(createWidget());
        } else {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3e77, viewGroup, false);
    }
}
