package com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit;

import X.C831970Wdc;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.selection.DuxSelectionPanelItemView;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.bytedance.dux.selection.DuxSingleSelectionPanelView;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorRoleSelectPanel;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

@Deprecated(message = "实验观测,不再迭代!. 请使用 CoCreatorRoleSelectPanel 替代,实验后此方法下线")
/* loaded from: classes14.dex */
public final class CoCreatorRoleSelectPanel extends DuxBasicPanelFragment {
    public final int initialIndex;
    public Function2<? super CoCreatorRoleSelectPanel, ? super Integer, Unit> listener;
    public final List<DuxSelectionPanelView.SelectionItemData> roles;

    public final CoCreatorRoleSelectPanel setItemSelectListener(Function2<? super CoCreatorRoleSelectPanel, ? super Integer, Unit> listener) {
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
        setMaxPanelHeight(MathKt__MathJVMKt.roundToInt(ScreenUtils.getScreenHeight(getActivity()) * 0.9d));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        setPanelHeader(new C831970Wdc(contextRequireContext, true));
        return super.onCreateDialog(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CoCreatorRoleSelectPanel(List<? extends DuxSelectionPanelView.SelectionItemData> roles, int i) {
        Intrinsics.checkNotNullParameter(roles, "roles");
        this.roles = roles;
        this.initialIndex = i;
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DuxSingleSelectionPanelView duxSingleSelectionPanelView = (DuxSingleSelectionPanelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d1l);
        duxSingleSelectionPanelView.setItems(this.roles);
        duxSingleSelectionPanelView.select(this.initialIndex);
        duxSingleSelectionPanelView.registerItemSelectListener(new DuxSingleSelectionPanelView.OnItemSelectListener() { // from class: X.0WiW
            @Override // com.bytedance.dux.selection.DuxSingleSelectionPanelView.OnItemSelectListener
            public final void onItemSelected(DuxSelectionPanelItemView view2, int i) {
                Intrinsics.checkNotNullParameter(view2, "view");
                CoCreatorRoleSelectPanel coCreatorRoleSelectPanel = this.LIZ;
                Function2<? super CoCreatorRoleSelectPanel, ? super Integer, Unit> function2 = coCreatorRoleSelectPanel.listener;
                if (function2 != null) {
                    function2.invoke(coCreatorRoleSelectPanel, Integer.valueOf(i));
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b71, viewGroup, false);
    }
}
