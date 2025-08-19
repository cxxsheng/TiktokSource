package com.ss.android.ugc.gamora.editor.image.ui;

import X.C05RL;
import X.C1279004sj;
import X.C1289604uR;
import X.C1290504ua;
import X.C1290604ub;
import X.C392701Xu;
import X.C765500Tth;
import X.InterfaceC20723815wP;
import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class BottomMultipleChoiceDialog extends BottomSheetDialog implements InterfaceC20723815wP {
    public static final C1290604ub Companion = new Object() { // from class: X.04ub
    };
    public static final int DEFAULT_ITEM_DECORATION_COLOR = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823");
    public static final int DEFAULT_ITEM_DP = (int) UIUtils.dip2Px(C765500Tth.LIZIZ(), 0.5f);
    public final FragmentActivity activity;
    public final Lazy adapter$delegate;
    public final List<C392701Xu> itemsData;
    public final Lazy mContentRecyclerView$delegate;
    public final Lazy mNextBtn$delegate;
    public final Lazy mSubTitleTv$delegate;
    public final Lazy mTitleTv$delegate;
    public MutableLiveData<Unit> onCheckedChangeEvent;
    public final Function1<List<Integer>, Unit> onNextBtnClick;
    public final C1289604uR titleInfoData;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d0278;
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    @Override // X.InterfaceC20723815wP
    public void hideSheet() {
        dismiss();
    }

    public final void changeCheckEvent() {
        this.onCheckedChangeEvent.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC20723815wP
    public boolean isShow() {
        return isShowing();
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

    public final C1279004sj getAdapter() {
        return (C1279004sj) this.adapter$delegate.getValue();
    }

    public final TextView getMNextBtn() {
        return (TextView) this.mNextBtn$delegate.getValue();
    }

    private final void initEvent() {
        this.onCheckedChangeEvent.observe(this.activity, new C1290504ua(new ALambdaS886S0100000_2(this, 429)));
    }

    @Override // X.InterfaceC20723815wP
    public void showSheet() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.ima.ui.bot32", "sshe1", "java/lang/Throwable", ProfileManager.VERSION);
            dismiss();
        }
    }

    private final void initView() {
        getMContentRecyclerView().setLayoutManager(new LinearLayoutManager(getContext()));
        getMContentRecyclerView().setAdapter(getAdapter());
        getMContentRecyclerView().addItemDecoration(new C05RL(DEFAULT_ITEM_DECORATION_COLOR, DEFAULT_ITEM_DP));
        getMTitleTv();
        throw null;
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

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutId());
        setBottomAttribute();
        initView();
        initEvent();
    }

    public final View bindView(int i, Function0<Unit> function0) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(function0, 4421));
        }
        return viewFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BottomMultipleChoiceDialog(FragmentActivity activity, List<C392701Xu> itemsData, C1289604uR titleInfoData, Function1<? super List<Integer>, Unit> onNextBtnClick) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(itemsData, "itemsData");
        Intrinsics.checkNotNullParameter(titleInfoData, "titleInfoData");
        Intrinsics.checkNotNullParameter(onNextBtnClick, "onNextBtnClick");
        this.activity = activity;
        this.itemsData = itemsData;
        this.onNextBtnClick = onNextBtnClick;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.mContentRecyclerView$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS833S0100000_2(this, 494));
        this.mTitleTv$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS833S0100000_2(this, 497));
        this.mSubTitleTv$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS833S0100000_2(this, 496));
        this.mNextBtn$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS833S0100000_2(this, 495));
        this.adapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 493));
        this.onCheckedChangeEvent = new MutableLiveData<>();
    }
}
