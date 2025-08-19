package com.ss.android.ugc.aweme.sharer.panelmodel.base;

import X.C1069070dok;
import X.C1069130doq;
import X.C1075080dyR;
import X.C811450Vlc;
import X.C853520XTn;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.sharer.panelmodel.PanelBuilder$buildPanel$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DialogPanel extends BottomSheetDialog {
    public static final C1075080dyR Companion = new Object() { // from class: X.0dyR
    };
    public final Fragment fragment;
    public final Context inContext;
    public int inputMode;
    public QUIModule mRootUIModule;
    public final boolean needCustomSlideOff;
    public Function0<Unit> outsideListener;
    public C1069070dok panelModel;
    public final int style;
    public final QUIManager uiManager;

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final Function0<Unit> getOutsideListener() {
        return this.outsideListener;
    }

    public final C1069070dok getPanelModel() {
        C1069070dok c1069070dok = this.panelModel;
        if (c1069070dok != null) {
            return c1069070dok;
        }
        Intrinsics.throwUninitializedPropertyAccessException("panelModel");
        return null;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        QUIModule qUIModule = this.mRootUIModule;
        if (qUIModule != null) {
            qUIModule.getUiManager().unbind(qUIModule.getClass());
        }
    }

    public final void setOutsideListener(Function0<Unit> function0) {
        this.outsideListener = function0;
    }

    public final void setPanelModel(C1069070dok c1069070dok) {
        Intrinsics.checkNotNullParameter(c1069070dok, "<set-?>");
        this.panelModel = c1069070dok;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PanelBuilder$buildPanel$1 panelBuilder$buildPanel$1LIZ = C1069130doq.LIZ(getPanelModel());
        this.uiManager.init((QUIModule) panelBuilder$buildPanel$1LIZ, this.inContext, true);
        Fragment fragment = this.fragment;
        if (fragment != null) {
            this.uiManager.setFragment(fragment);
        }
        setContentView(this.uiManager.rootView());
        getPanelModel().e = this;
        getPanelModel().g = this.uiManager.rootView();
        this.uiManager.bind(PanelBuilder$buildPanel$1.class, getPanelModel());
        this.mRootUIModule = panelBuilder$buildPanel$1LIZ;
        Window window = getWindow();
        if (window != null) {
            C853520XTn.LJIILL(window);
            window.setSoftInputMode(this.inputMode);
        }
        C811450Vlc.LIZ(this, this.uiManager.rootView(), true, false);
        View viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3875));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getContext().getString(R.string.__res_0x7f1187bc));
            sb.append("，按钮");
            viewFindViewById.setContentDescription(StringBuilderCache.release(sb));
            viewFindViewById.setImportantForAccessibility(1);
        }
        if (this.needCustomSlideOff) {
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(findViewById(R.id.ehu));
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.05A3
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (bottomSheetBehaviorFrom.getState() == 2 && f < -0.4f) {
                        this.dismiss();
                    }
                }
            });
        }
    }

    public final void init(C1069070dok panelModel, int i) {
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        setPanelModel(panelModel);
        this.inputMode = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogPanel(Context inContext, Fragment fragment, int i, boolean z) {
        super(inContext, i);
        Intrinsics.checkNotNullParameter(inContext, "inContext");
        this.inContext = inContext;
        this.fragment = fragment;
        this.style = i;
        this.needCustomSlideOff = z;
        this.uiManager = new QUIManager();
        this.inputMode = 16;
    }
}
