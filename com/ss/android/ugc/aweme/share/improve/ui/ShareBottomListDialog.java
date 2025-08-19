package com.ss.android.ugc.aweme.share.improve.ui;

import X.AnonymousClass0551;
import X.AnonymousClass0553;
import X.AnonymousClass0558;
import X.C055A;
import X.C05RM;
import X.C1D8O;
import X.C1DE0;
import X.C2256591DDy;
import X.InterfaceC20723815wP;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ShareBottomListDialog extends BottomSheetDialog implements InterfaceC20723815wP, C1D8O {
    public static final AnonymousClass0558 Companion = new Object() { // from class: X.0558
    };
    public static final int DEFAULT_ITEM_DECORATION_COLOR = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823");
    public static final int DEFAULT_ITEM_DP = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 0.5f);
    public boolean cancelByPressBack;
    public final Lazy contentRecyclerView$delegate;
    public final List<AnonymousClass0553> data;
    public final C055A headerInfo;
    public final Function0<Unit> onCancelClickListener;
    public final Function1<AnonymousClass0553, Unit> onItemClickListener;

    private final int getViewId() {
        return R.layout.__res_0x7f0d335a;
    }

    @Override // X.C1D8O
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    public final List<AnonymousClass0553> getData() {
        return this.data;
    }

    @Override // X.InterfaceC20723815wP
    public void hideSheet() {
        dismiss();
    }

    @Override // X.InterfaceC20723815wP
    public boolean isShow() {
        return isShowing();
    }

    private final RecyclerView getContentRecyclerView() {
        return (RecyclerView) this.contentRecyclerView$delegate.getValue();
    }

    private final void initCancelView() {
        bindView(R.id.x1j, new ALambdaS833S0100000_2(this, 395));
    }

    private final void initView() {
        initHeader();
        initContentRecyclerView();
        initCancelView();
    }

    private final void initHeader() {
        View viewFindViewById = findViewById(R.id.ib1);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.x1o);
        }
        findViewById(R.id.x1p);
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View viewFindViewById = findViewById(R.id.x1k);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = findViewById(R.id.x1j);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, false, new C1DE0(0.0f, 0.0f, 0.0f, 8.0f), null, false, false, false, false, false, false, 4091);
    }

    @Override // X.InterfaceC20723815wP
    public void showSheet() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha.imp.ui.sha165", "sshe1", "java/lang/Throwable", ProfileManager.VERSION);
            dismiss();
        }
    }

    private final void initContentRecyclerView() {
        getContentRecyclerView().setAdapter(new AnonymousClass0551(this.data, this.onItemClickListener));
        getContentRecyclerView().setLayoutManager(new LinearLayoutManager(getContext()));
        getContentRecyclerView().addItemDecoration(new C05RM(DEFAULT_ITEM_DECORATION_COLOR, DEFAULT_ITEM_DP, 1));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getViewId());
        Window window = getWindow();
        if (window != null) {
            int screenHeight = UIUtils.getScreenHeight(window.getContext()) - UIUtils.getStatusBarHeight(window.getContext());
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.getAttributes().gravity = 80;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu).setBackgroundDrawable(new ColorDrawable(0));
            setCanceledOnTouchOutside(true);
        }
        initView();
    }

    public final View bindView(int i, Function0<Unit> function0) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(function0, 3854));
        }
        return viewFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShareBottomListDialog(Context context, List<AnonymousClass0553> data, C055A c055a, Function1<? super AnonymousClass0553, Unit> onItemClickListener, Function0<Unit> onCancelClickListener) {
        super(context, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(0, true));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        Intrinsics.checkNotNullParameter(onCancelClickListener, "onCancelClickListener");
        this.data = data;
        this.onItemClickListener = onItemClickListener;
        this.onCancelClickListener = onCancelClickListener;
        this.contentRecyclerView$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS833S0100000_2(this, 394));
    }
}
