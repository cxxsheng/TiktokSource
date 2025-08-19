package com.bytedance.android.shopping.commentv3.view;

import X.C20562215Rh;
import X.C20562315Ri;
import X.C621002Np;
import X.C826770WOq;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS696S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SheetPanelDialog extends BottomSheetDialog {
    public final C20562315Ri actionContext;
    public final TextView cancelTv;
    public CloseReason closeReason;
    public final List<?> panelCellList;
    public final Map<?, ?> panelCloseActionMap;
    public final Map<?, ?> panelShowActionMap;
    public RecyclerView sheetPanelRv;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes23.dex */
    public static final class CloseReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CloseReason[] $VALUES;
        public static final CloseReason CLICK_ACTION;
        public static final CloseReason CLICK_CANCEL;
        public static final CloseReason NONE;

        public static EnumEntries<CloseReason> getEntries() {
            return $ENTRIES;
        }

        public static CloseReason[] values() {
            return (CloseReason[]) $VALUES.clone();
        }

        static {
            CloseReason closeReason = new CloseReason("NONE", 0);
            NONE = closeReason;
            CloseReason closeReason2 = new CloseReason("CLICK_ACTION", 1);
            CLICK_ACTION = closeReason2;
            CloseReason closeReason3 = new CloseReason("CLICK_CANCEL", 2);
            CLICK_CANCEL = closeReason3;
            CloseReason[] closeReasonArr = {closeReason, closeReason2, closeReason3};
            $VALUES = closeReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(closeReasonArr);
        }

        public static CloseReason valueOf(String str) {
            return (CloseReason) Enum.valueOf(CloseReason.class, str);
        }

        public CloseReason(String str, int i) {
        }
    }

    private final void monitorPanelShow() {
        C20562315Ri c20562315Ri;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Map<?, ?> map = this.panelShowActionMap;
        if (map != null) {
            SlcCommonAction slcCommonActionFromMap = SlcCommonAction.Companion.fromMap(C621002Np.LJI(map));
            if (slcCommonActionFromMap != null && (c20562315Ri = this.actionContext) != null) {
                Window window = getWindow();
                if (window != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                }
                c20562315Ri.LIZ(new C20562215Rh(slcCommonActionFromMap, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 12));
            }
        }
    }

    public final void monitorPanelClose() {
        C20562315Ri c20562315Ri;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Map<?, ?> map = this.panelCloseActionMap;
        if (map != null) {
            SlcCommonAction slcCommonActionFromMap = SlcCommonAction.Companion.fromMap(C621002Np.LJI(map));
            if (slcCommonActionFromMap != null && (c20562315Ri = this.actionContext) != null) {
                Window window = getWindow();
                if (window != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                }
                c20562315Ri.LIZ(new C20562215Rh(slcCommonActionFromMap, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 12));
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.sheetPanelRv = (RecyclerView) findViewById(R.id.u__res_0x7f0a03ae);
        C826770WOq c826770WOq = new C826770WOq(this);
        RecyclerView recyclerView = this.sheetPanelRv;
        if (recyclerView != null) {
            recyclerView.setAdapter(c826770WOq);
        }
        RecyclerView recyclerView2 = this.sheetPanelRv;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()) { // from class: com.bytedance.android.shopping.commentv3.view.SheetPanelDialog.onCreate.1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return false;
                }
            });
        }
        List<?> list = this.panelCellList;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Object obj : list) {
                if (obj instanceof Map) {
                    arrayList.add(C621002Np.LJI((Map) obj));
                }
            }
        }
        ((ArrayList) c826770WOq.a).clear();
        ((ArrayList) c826770WOq.a).addAll(arrayList);
        c826770WOq.notifyDataSetChanged();
        monitorPanelShow();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS696S0100000_2(this, 3));
        TextView textView = this.cancelTv;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 870));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SheetPanelDialog(Context context, int i, C20562315Ri c20562315Ri, Map<?, ?> map, Map<?, ?> map2, List<?> panelCellList) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panelCellList, "panelCellList");
        this.actionContext = c20562315Ri;
        this.panelShowActionMap = map;
        this.panelCloseActionMap = map2;
        this.panelCellList = panelCellList;
        setContentView(R.layout.__res_0x7f0d0c80);
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.color.transparent);
        }
        this.cancelTv = (TextView) findViewById(R.id.bz6);
        this.closeReason = CloseReason.NONE;
    }
}
