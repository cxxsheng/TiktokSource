package com.ss.android.ugc.aweme.commercialize.views.bottomdialog;

import X.C05GR;
import X.C0G0D;
import X.C1358860lM9;
import X.C2220521Bol;
import X.C2311091FRo;
import X.InterfaceC1358870lMA;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.views.bottomdialog.AdBottomDialogConfirmView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class OptionListPickerDialog extends AdBottomDialog {
    public static final C2311091FRo Companion = new Object() { // from class: X.1FRo
    };
    public C05GR callback;
    public final Lazy mCancelView$delegate;
    public final Lazy mConfirmView$delegate;
    public final Lazy mListContainer$delegate;
    public final List<C1358860lM9> mOptionListAdapters;
    public final List<RecyclerView> mOptionListViews;
    public final C2220521Bol params;

    @Override // com.ss.android.ugc.aweme.commercialize.views.bottomdialog.AdBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0b9b;
    }

    public final C05GR getCallback() {
        return this.callback;
    }

    public final C2220521Bol getParams() {
        return this.params;
    }

    private final DmtTextView getMCancelView() {
        return (DmtTextView) this.mCancelView$delegate.getValue();
    }

    private final LinearLayout getMListContainer() {
        return (LinearLayout) this.mListContainer$delegate.getValue();
    }

    public final AdBottomDialogConfirmView getMConfirmView() {
        return (AdBottomDialogConfirmView) this.mConfirmView$delegate.getValue();
    }

    private final void initListener() {
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.1FRn
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.initFirstList();
                this.a.initSelected();
            }
        });
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.05GS
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C05GR callback = this.a.getCallback();
                if (callback != null) {
                    callback.onCanceled();
                }
            }
        });
    }

    private final void initViews() {
        AdBottomDialogConfirmView mConfirmView = getMConfirmView();
        if (mConfirmView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mConfirmView, new ACListenerS40S0100000_2(this, 1692));
            mConfirmView.setClickable(false);
        }
        DmtTextView mCancelView = getMCancelView();
        if (mCancelView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mCancelView, new ACListenerS40S0100000_2(this, 1693));
        }
    }

    public final void initFirstList() {
        C1358860lM9 c1358860lM9 = this.mOptionListAdapters.get(0);
        c1358860lM9.a.addAll(C0G0D.LIZ(this.params.LIZIZ()));
        c1358860lM9.notifyDataSetChanged();
        this.mOptionListViews.get(0).setVisibility(0);
    }

    public final void initSelected() {
        List<Integer> listLIZJ = this.params.LIZJ();
        if (listLIZJ != null && (!listLIZJ.isEmpty())) {
            int iMin = Math.min(listLIZJ.size(), this.mOptionListAdapters.size());
            for (int i = 0; i < iMin; i++) {
                if (listLIZJ.get(i).intValue() >= 0 && listLIZJ.get(i).intValue() < this.mOptionListAdapters.get(i).a.size()) {
                    this.mOptionListAdapters.get(i).LLLLIL(listLIZJ.get(i).intValue());
                    this.mOptionListViews.get(i).scrollToPosition(listLIZJ.get(i).intValue());
                }
            }
        }
    }

    private final void initList() {
        int iLIZ = this.params.LIZ();
        for (final int i = 0; i < iLIZ; i++) {
            if (i > 0) {
                View view = new View(getContext());
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1e000000"));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(UnitUtils.dp2px(0.5d), -1));
                LinearLayout mListContainer = getMListContainer();
                if (mListContainer != null) {
                    mListContainer.addView(view);
                }
            }
            RecyclerView recyclerView = new RecyclerView(getContext());
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setVisibility(4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new LinearLayout.LayoutParams(0, -1, 1.0f));
            ArrayList arrayList = new ArrayList();
            boolean z = true;
            if (this.params.LIZ() != 1) {
                z = false;
            }
            final C1358860lM9 c1358860lM9 = new C1358860lM9(arrayList, z);
            c1358860lM9.d = new InterfaceC1358870lMA() { // from class: X.1FRm
                @Override // X.InterfaceC1358870lMA
                public final void LIZ(int i2) {
                    if (i == this.mOptionListAdapters.size() - 1 && i2 != -1) {
                        AdBottomDialogConfirmView mConfirmView = this.getMConfirmView();
                        if (mConfirmView != null) {
                            mConfirmView.setClickable(true);
                            return;
                        }
                        return;
                    }
                    AdBottomDialogConfirmView mConfirmView2 = this.getMConfirmView();
                    if (mConfirmView2 != null) {
                        mConfirmView2.setClickable(false);
                    }
                    int iLIZ2 = this.getParams().LIZ();
                    for (int i3 = i + 1; i3 < iLIZ2; i3++) {
                        C1358860lM9 c1358860lM92 = this.mOptionListAdapters.get(i3);
                        c1358860lM92.a.clear();
                        c1358860lM92.c = -1;
                        if (i3 == i + 1 && i2 != -1) {
                            List<AnonymousClass0832> list = c1358860lM92.a;
                            List<AnonymousClass0832> listLIZ = c1358860lM9.a.get(i2).LIZ();
                            if (listLIZ == null) {
                                listLIZ = CollectionsKt__CollectionsKt.emptyList();
                            }
                            list.addAll(listLIZ);
                            this.mOptionListViews.get(i3).setVisibility(0);
                        } else {
                            this.mOptionListViews.get(i3).setVisibility(4);
                        }
                        c1358860lM92.notifyDataSetChanged();
                    }
                }
            };
            recyclerView.setAdapter(c1358860lM9);
            LinearLayout mListContainer2 = getMListContainer();
            if (mListContainer2 != null) {
                mListContainer2.addView(recyclerView);
            }
            this.mOptionListViews.add(recyclerView);
            this.mOptionListAdapters.add(c1358860lM9);
        }
    }

    public final void setCallback(C05GR c05gr) {
        this.callback = c05gr;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.views.bottomdialog.AdBottomDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initViews();
        initList();
        initListener();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptionListPickerDialog(Context context, C2220521Bol params) {
        super(context);
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
        this.mListContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 198));
        this.mConfirmView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 197));
        this.mCancelView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 196));
        this.mOptionListViews = new ArrayList();
        this.mOptionListAdapters = new ArrayList();
    }
}
