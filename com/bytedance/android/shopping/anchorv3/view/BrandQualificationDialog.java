package com.bytedance.android.shopping.anchorv3.view;

import X.C05B2;
import X.C05KZ;
import X.C333640Cvn;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv3.repository.dto.ProductFormat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class BrandQualificationDialog extends BottomSheetDialogFragment {
    public static final C05B2 Companion = new Object() { // from class: X.05B2
    };
    public Button btnComplete;
    public C05KZ mAdapter;
    public ProductFormat mData;
    public RecyclerView rvPics;
    public TextView tvTitle;

    private final int getPeekHeight() {
        return (int) UIUtils.dip2Px(getContext(), 570.0f);
    }

    private final void initActions() {
        Button button = this.btnComplete;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 853));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        try {
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.055c
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Window window;
                        Dialog dialog = this.a.getDialog();
                        if (dialog != null && (window = dialog.getWindow()) != null) {
                            window.setWindowAnimations(R.style.__res_0x7f120523);
                        }
                    }
                }, 300L);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.bra2", "ores3", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        AppCompatDialog appCompatDialog;
        View viewFindViewById;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        super.onStart();
        Dialog dialog = getDialog();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null) {
            Window window = appCompatDialog.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundDrawable(new ColorDrawable(0));
            }
            AppCompatDelegate delegate = appCompatDialog.getDelegate();
            if (delegate != null && (viewFindViewById = delegate.findViewById(R.id.ehu)) != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.height = getPeekHeight();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, marginLayoutParams);
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
                bottomSheetBehaviorFrom.setPeekHeight(getPeekHeight());
                bottomSheetBehaviorFrom.setState(3);
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(activity, R.style.__res_0x7f1202e4);
        bottomSheetDialog.requestWindowFeature(1);
        return bottomSheetDialog;
    }

    private final void initViews(View view) {
        String strLIZJ;
        if (view == null) {
            return;
        }
        this.btnComplete = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.an3);
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aqv);
        this.rvPics = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.apz);
        this.mAdapter = new C05KZ();
        RecyclerView recyclerView = this.rvPics;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView2 = this.rvPics;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.mAdapter);
        }
        ProductFormat productFormat = this.mData;
        ProductFormat productFormat2 = null;
        if (productFormat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
            productFormat = null;
        }
        String type = productFormat.getType();
        boolean z = false;
        if (type != null && type.equals("0")) {
            z = true;
        }
        TextView textView = this.tvTitle;
        if (textView != null) {
            if (z) {
                strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f111720);
            } else {
                strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f111704);
            }
            textView.setText(strLIZJ);
        }
        C05KZ c05kz = this.mAdapter;
        if (c05kz != null) {
            ProductFormat productFormat3 = this.mData;
            if (productFormat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mData");
            } else {
                productFormat2 = productFormat3;
            }
            List<ECUrlModel> picUrls = productFormat2.getPicUrls();
            ArrayList arrayList = new ArrayList();
            if (picUrls != null) {
                arrayList.addAll(picUrls);
            }
            c05kz.a = arrayList;
            c05kz.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews(view);
        initActions();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            return PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0c95, viewGroup, false);
        }
        return null;
    }
}
