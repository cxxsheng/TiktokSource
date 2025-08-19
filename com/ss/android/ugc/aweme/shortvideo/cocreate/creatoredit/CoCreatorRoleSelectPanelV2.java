package com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit;

import X.C05Q6;
import X.C1373670lk2;
import X.C1386130m48;
import X.C1389480m9X;
import X.C679090Qdc;
import X.C831970Wdc;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.widget.RadiusLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.cocreate.ui.CoCreatorRoleSelectRecyclerView;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class CoCreatorRoleSelectPanelV2 extends DuxBasicPanelFragment {
    public static final C1389480m9X Companion = new Object() { // from class: X.0m9X
    };
    public View coCreatorMainTitleView;
    public View coCreatorTipsView;
    public final String enterFrom;
    public final boolean isFullScreenPanel;
    public Function2<? super CoCreatorRoleSelectPanelV2, ? super Integer, Unit> listener;
    public CoCreatorRoleSelectRecyclerView rcCoCreatorSelectionView;
    public final List<C05Q6> roles;

    private final void initListener() {
        CoCreatorRoleSelectRecyclerView coCreatorRoleSelectRecyclerView = this.rcCoCreatorSelectionView;
        if (coCreatorRoleSelectRecyclerView != null) {
            coCreatorRoleSelectRecyclerView.setOnItemClickListener(new ALambdaS886S0100000_2(this, 348));
        }
        View view = this.coCreatorTipsView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3881));
        }
    }

    private final void initData() {
        CoCreatorRoleSelectRecyclerView coCreatorRoleSelectRecyclerView = this.rcCoCreatorSelectionView;
        if (coCreatorRoleSelectRecyclerView != null) {
            List<C05Q6> list = this.roles;
            Intrinsics.checkNotNullParameter(list, "list");
            ((ArrayList) coCreatorRoleSelectRecyclerView.b).clear();
            ((ArrayList) coCreatorRoleSelectRecyclerView.b).addAll(list);
            RecyclerView.Adapter adapter = coCreatorRoleSelectRecyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
        CoCreatorRoleSelectRecyclerView coCreatorRoleSelectRecyclerView2 = this.rcCoCreatorSelectionView;
        if (coCreatorRoleSelectRecyclerView2 != null) {
            coCreatorRoleSelectRecyclerView2.setDrawLastItemDivLine(this.isFullScreenPanel);
        }
    }

    private final void initFlag() {
        Window window;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 8192);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setStatusBarColor(0);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if ((getDialog() instanceof DuxBasePanelDialog) && this.isFullScreenPanel) {
            Dialog dialog = getDialog();
            Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.bytedance.dux.panel.DuxBasePanelDialog");
            DuxBasePanelDialog duxBasePanelDialog = (DuxBasePanelDialog) dialog;
            duxBasePanelDialog.hideHeader();
            duxBasePanelDialog.getBehavior().l = false;
        }
    }

    public final CoCreatorRoleSelectPanelV2 setItemSelectListener(Function2<? super CoCreatorRoleSelectPanelV2, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        return this;
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06011f);
        setAutoSwitchDayNight(true);
        setAdaptNavBarColor(true);
        setNavBarColor(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor));
        if (this.isFullScreenPanel) {
            setClipTopCorner(false);
            setExpandable(true);
            setBackgroundDimEnable(false);
            int fullScreenHeight = ScreenUtils.getFullScreenHeight(getContext()) - ScreenUtils.getStatusBarHeight();
            if (fullScreenHeight > 0) {
                setMaxPanelHeight(fullScreenHeight);
                setExpandedHeight(Integer.valueOf(fullScreenHeight));
                setCollapsedHeight(Integer.valueOf(fullScreenHeight));
            }
        } else {
            setMaxPanelHeight(MathKt__MathJVMKt.roundToInt(ScreenUtils.getScreenHeight(getActivity()) * 0.9d));
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            setPanelHeader(new C831970Wdc(contextRequireContext, true));
        }
        return super.onCreateDialog(bundle);
    }

    private final void initViews(View view) {
        DuxBasePanelDialog duxBasePanelDialog;
        View viewInflate;
        DuxBasePanelDialog duxBasePanelDialog2;
        RadiusLayout headerContainer;
        this.rcCoCreatorSelectionView = (CoCreatorRoleSelectRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vfo);
        this.coCreatorMainTitleView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1yi_res_0x7f0ab59d);
        Dialog dialog = getDialog();
        if ((dialog instanceof DuxBasePanelDialog) && (duxBasePanelDialog2 = (DuxBasePanelDialog) dialog) != null && (headerContainer = duxBasePanelDialog2.getHeaderContainer()) != null) {
            headerContainer.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06011f));
        }
        this.coCreatorTipsView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mrt);
        if (this.isFullScreenPanel) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pe_);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dnr);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            CoCreatorRoleSelectRecyclerView coCreatorRoleSelectRecyclerView = this.rcCoCreatorSelectionView;
            if (coCreatorRoleSelectRecyclerView != null) {
                C679090Qdc.LIZJ(coCreatorRoleSelectRecyclerView, Integer.valueOf(UtilityKotlinExtentionsKt.getDpInt(8)), 0, Integer.valueOf(UtilityKotlinExtentionsKt.getDpInt(8)), null);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1yg_res_0x7f0ab59b);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            C1373670lk2.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d1n);
            if (viewStub != null && (viewInflate = viewStub.inflate()) != null) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1yd_res_0x7f0ab598);
                if (textView != null) {
                    textView.setText(requireContext().getString(R.string.__res_0x7f118cb5));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 3882));
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1ye_res_0x7f0ab599);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS40S0100000_2(this, 3883));
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1yj_res_0x7f0ab59e);
                if (textView2 != null) {
                    textView2.setText(requireContext().getString(R.string.__res_0x7f118caa));
                }
            }
            Dialog dialog2 = getDialog();
            if ((dialog2 instanceof DuxBasePanelDialog) && (duxBasePanelDialog = (DuxBasePanelDialog) dialog2) != null) {
                RadiusLayout contentContainer = duxBasePanelDialog.getContentContainer();
                if (contentContainer != null) {
                    ViewExKt.updateLayout(contentContainer, -100, -1);
                }
                RadiusLayout contentContainer2 = duxBasePanelDialog.getContentContainer();
                if (contentContainer2 != null) {
                    C679090Qdc.LIZJ(contentContainer2, null, null, null, Integer.valueOf(ScreenUtils.getStatusBarHeight()));
                    return;
                }
                return;
            }
            return;
        }
        CoCreatorRoleSelectRecyclerView coCreatorRoleSelectRecyclerView2 = this.rcCoCreatorSelectionView;
        if (coCreatorRoleSelectRecyclerView2 == null) {
            return;
        }
        coCreatorRoleSelectRecyclerView2.setBackgroundResource(R.drawable.__res_0x7f08106a);
    }

    public CoCreatorRoleSelectPanelV2(List<C05Q6> roles, String str) {
        Intrinsics.checkNotNullParameter(roles, "roles");
        this.roles = roles;
        this.enterFrom = str;
        this.isFullScreenPanel = Intrinsics.areEqual(str, "from_co_search_page");
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews(view);
        initData();
        initListener();
        if (this.isFullScreenPanel) {
            initFlag();
        }
    }

    public final void showBubbleGuide(View view, Activity activity) {
        if (view == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d0b73, (ViewGroup) null);
        if (activity != null) {
            C1386130m48 c1386130m48 = new C1386130m48();
            c1386130m48.LIZ.LIZLLL = false;
            Intrinsics.checkNotNull(viewInflate);
            c1386130m48.LIZLLL(viewInflate);
            c1386130m48.LIZ.LJFF = true;
            c1386130m48.LIZ.LJII = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0601d2));
            c1386130m48.LIZ.LJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int width = view.getWidth();
            Intrinsics.checkNotNull(this.coCreatorTipsView);
            c1386130m48.LIZ.LJIIIIZZ = (width + r0.getWidth()) - TypedValue.applyDimension(2, (float) 1.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            CreativeStylePopoverFactory.LIZ(activity, 1610, c1386130m48).LJIILIIL(view, 80, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b72, viewGroup, false);
    }
}
