package com.ss.android.ugc.aweme.view;

import X.C05RL;
import X.C05WL;
import X.C05WM;
import X.C1273204rn;
import X.C13370054z;
import X.C2256591DDy;
import X.C756090TeW;
import X.InterfaceC20723815wP;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DMTBottomListDialog extends BottomSheetDialog implements InterfaceC20723815wP, InterfaceC2256481DDn {
    public static final C05WM Companion = new Object() { // from class: X.05WM
    };
    public static final int DEFAULT_ITEM_DECORATION_COLOR = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823");
    public static final int DEFAULT_ITEM_DP = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 0.5f);
    public boolean cancelByPressBack;
    public String clickDownloadSource;
    public final Lazy contentRecyclerView$delegate;
    public final List<C756090TeW> data;
    public final C756090TeW lastItemInfo;
    public final Lazy mLastItemContainer$delegate;
    public final Lazy mLastItemIcon$delegate;
    public final Lazy mLastItemTextTv$delegate;
    public final Lazy mTitleTv$delegate;
    public final Function0<Unit> onCancelClickListener;
    public final Function0<Unit> onDismissListener;
    public final Function1<C756090TeW, Unit> onItemClickListener;
    public final C05WL titleInfo;

    private final int getViewId() {
        return R.layout.__res_0x7f0d0276;
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public final String getClickDownloadSource() {
        return this.clickDownloadSource;
    }

    public final List<C756090TeW> getData() {
        return this.data;
    }

    @Override // X.InterfaceC20723815wP
    public void hideSheet() {
        dismiss();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // X.InterfaceC20723815wP
    public boolean isShow() {
        return isShowing();
    }

    private final RecyclerView getContentRecyclerView() {
        return (RecyclerView) this.contentRecyclerView$delegate.getValue();
    }

    private final View getMLastItemContainer() {
        return (View) this.mLastItemContainer$delegate.getValue();
    }

    private final ImageView getMLastItemIcon() {
        return (ImageView) this.mLastItemIcon$delegate.getValue();
    }

    private final TextView getMLastItemTextTv() {
        return (TextView) this.mLastItemTextTv$delegate.getValue();
    }

    private final DmtTextView getMTitleTv() {
        return (DmtTextView) this.mTitleTv$delegate.getValue();
    }

    private final void initCancelView() {
        bindView(R.id.ba__res_0x7f0a0d0c, new ALambdaS833S0100000_2(this, 446));
    }

    private final void initView() {
        initTitle();
        initLastItem();
        initContentRecyclerView();
        initCancelView();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.onDismissListener.invoke();
    }

    @Override // X.InterfaceC20723815wP
    public void showSheet() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.v.dmt11", "sshe1", "java/lang/Throwable", ProfileManager.VERSION);
            dismiss();
        }
    }

    private final void initContentRecyclerView() {
        getContentRecyclerView().setAdapter(new C13370054z(this.data, this.onItemClickListener));
        getContentRecyclerView().setLayoutManager(new LinearLayoutManager(getContext()));
        getContentRecyclerView().addItemDecoration(new C05RL(DEFAULT_ITEM_DECORATION_COLOR, DEFAULT_ITEM_DP));
    }

    private final void initTitle() {
        getMTitleTv().setText(this.titleInfo.LIZ);
        Integer num = this.titleInfo.LIZIZ;
        if (num != null) {
            getMTitleTv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), num.intValue()));
        }
    }

    private final void initLastItem() {
        if (this.lastItemInfo == null) {
            View mLastItemContainer = getMLastItemContainer();
            if (mLastItemContainer != null) {
                mLastItemContainer.setVisibility(8);
                return;
            }
            return;
        }
        getMLastItemTextTv().setText(this.lastItemInfo.LIZ);
        Integer num = this.lastItemInfo.LIZIZ;
        if (num != null) {
            getMLastItemTextTv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), num.intValue()));
        }
        getMLastItemIcon().setImageResource(this.lastItemInfo.LIZJ);
        getMLastItemContainer().setVisibility(0);
        getMLastItemContainer().setContentDescription(this.lastItemInfo.LIZ);
    }

    public final void setClickDownloadSource(String str) {
        this.clickDownloadSource = str;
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(function0, 4366));
        }
        return viewFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DMTBottomListDialog(Context context, List<C756090TeW> data, C756090TeW c756090TeW, C05WL titleInfo, Function1<? super C756090TeW, Unit> onItemClickListener, Function0<Unit> onCancelClickListener, Function0<Unit> onDismissListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(titleInfo, "titleInfo");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        Intrinsics.checkNotNullParameter(onCancelClickListener, "onCancelClickListener");
        Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
        this.data = data;
        this.lastItemInfo = c756090TeW;
        this.titleInfo = titleInfo;
        this.onItemClickListener = onItemClickListener;
        this.onCancelClickListener = onCancelClickListener;
        this.onDismissListener = onDismissListener;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.contentRecyclerView$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS833S0100000_2(this, 445));
        this.mTitleTv$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS833S0100000_2(this, 452));
        this.mLastItemContainer$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS833S0100000_2(this, 448));
        this.mLastItemTextTv$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS833S0100000_2(this, 451));
        this.mLastItemIcon$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS833S0100000_2(this, 450));
    }
}
