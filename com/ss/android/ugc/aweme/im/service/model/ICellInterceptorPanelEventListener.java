package com.ss.android.ugc.aweme.im.service.model;

import X.InterfaceC1838970xqW;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public interface ICellInterceptorPanelEventListener extends IPanelEventListener {

    public static final class DefaultImpls {
        public static void onPanelEvent(ICellInterceptorPanelEventListener iCellInterceptorPanelEventListener, PanelEvent panelEvent) {
            Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
        }

        public static void onShow(ICellInterceptorPanelEventListener iCellInterceptorPanelEventListener, BottomSheetDialog bottomSheetDialog) {
        }
    }

    void LIZ(DmtStatusView dmtStatusView);

    void LIZJ(boolean z);

    boolean LIZLLL(View view, PanelEvent panelEvent, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW);

    void LJ(PanelEvent panelEvent);

    @Override // com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
    void onPanelEvent(PanelEvent panelEvent);

    void onShow(BottomSheetDialog bottomSheetDialog);
}
