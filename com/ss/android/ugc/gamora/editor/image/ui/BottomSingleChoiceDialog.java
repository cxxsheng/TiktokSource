package com.ss.android.ugc.gamora.editor.image.ui;

import X.C1262204q1;
import X.C1289604uR;
import X.C392701Xu;
import X.InterfaceC20723815wP;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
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
public final class BottomSingleChoiceDialog extends BottomSheetDialog implements InterfaceC20723815wP {
    public final Lazy adapter$delegate;
    public final List<C392701Xu> itemsData;
    public final Lazy mContentRecyclerView$delegate;
    public final Lazy mSubTitleTv$delegate;
    public final Lazy mTitleTv$delegate;
    public Function1<? super C392701Xu, Unit> onItemClickListener;
    public final C1289604uR titleInfoData;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d027a;
    }

    @Override // X.InterfaceC20723815wP
    public void hideSheet() {
        dismiss();
    }

    @Override // X.InterfaceC20723815wP
    public boolean isShow() {
        return isShowing();
    }

    private final C1262204q1 getAdapter() {
        return (C1262204q1) this.adapter$delegate.getValue();
    }

    private final RecyclerView getMContentRecyclerView() {
        return (RecyclerView) this.mContentRecyclerView$delegate.getValue();
    }

    private final TextView getMSubTitleTv() {
        return (TextView) this.mSubTitleTv$delegate.getValue();
    }

    private final TextView getMTitleTv() {
        return (TextView) this.mTitleTv$delegate.getValue();
    }

    private final void initView() {
        getMContentRecyclerView().setLayoutManager(new LinearLayoutManager(getContext()));
        getMContentRecyclerView().setAdapter(getAdapter());
        getMTitleTv();
        throw null;
    }

    @Override // X.InterfaceC20723815wP
    public void showSheet() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.ima.ui.bot21", "sshe1", "java/lang/Throwable", ProfileManager.VERSION);
            dismiss();
        }
    }

    private final void setBottomAttribute() {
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
    }

    public final void setOnItemClickListener(Function1<? super C392701Xu, Unit> function1) {
        this.onItemClickListener = function1;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutId());
        setBottomAttribute();
        initView();
    }

    public final View bindView(int i, Function0<Unit> function0) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(function0, 4422));
        }
        return viewFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSingleChoiceDialog(Context context, List<C392701Xu> itemsData, C1289604uR titleInfoData) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemsData, "itemsData");
        Intrinsics.checkNotNullParameter(titleInfoData, "titleInfoData");
        this.itemsData = itemsData;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.mContentRecyclerView$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS833S0100000_2(this, 499));
        this.mTitleTv$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS833S0100000_2(this, 501));
        this.mSubTitleTv$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS833S0100000_2(this, LivePhotoEditExperiments.DEFAULT));
        this.adapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 498));
    }
}
