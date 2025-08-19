package com.ss.android.ugc.aweme.favorites.folder.ui;

import X.AbstractC19259810Gj;
import X.C1090930eO0;
import X.C10H8;
import X.C10HZ;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C19252910Ds;
import X.C1EDE;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2254708li;
import Y.AActionS598S0100000_38;
import Y.ACListenerS50S0200000_38;
import Y.ACListenerS75S0100000_38;
import Y.AConsumerS125S0100000_38;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesApiWrapper;
import com.ss.android.ugc.aweme.favorites.folder.ui.adapter.ChooseFavoritesFolderHorizontalAdapter;
import com.ss.android.ugc.aweme.favorites.folder.ui.adapter.ChooseFavoritesFolderVerticalAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS105S0110000_38;
import kotlin.jvm.internal.ALambdaS149S0110000_38;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public class ChooseFavoritesFolderDialog extends BottomSheetDialog {
    public static final C10HZ Companion = new Object() { // from class: X.10HZ
    };
    public Function3<? super Dialog, ? super Integer, ? super FavoritesFolderInfo, Unit> callback;
    public Disposable favorDisposable;
    public final Lazy folderHorizontalAdapter$delegate;
    public final Lazy folderVerticalAdapter$delegate;
    public final Lazy foldersAdapter$delegate;
    public boolean hasMore;
    public long internalCursor;
    public boolean isLoading;
    public final Lazy mobPanelType$delegate;
    public final Function1<Integer, Unit> preloadAction;
    public Runnable preloadMoreDelayTask;
    public Disposable pullDisposable;
    public RecyclerView recyclerView;
    public Function0<Unit> removeListener;
    public final Lazy useVerticalStyle$delegate;

    private final String mobCancelPos(boolean z) {
        return z ? "click_blank" : "click_button";
    }

    public Function3<Dialog, Integer, FavoritesFolderInfo, Unit> getCallback() {
        return this.callback;
    }

    public final Disposable getFavorDisposable() {
        return this.favorDisposable;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        fixWindowWidthIssue();
    }

    private final String getMobPanelType() {
        return (String) this.mobPanelType$delegate.getValue();
    }

    public final ChooseFavoritesFolderHorizontalAdapter getFolderHorizontalAdapter() {
        return (ChooseFavoritesFolderHorizontalAdapter) this.folderHorizontalAdapter$delegate.getValue();
    }

    public final ChooseFavoritesFolderVerticalAdapter getFolderVerticalAdapter() {
        return (ChooseFavoritesFolderVerticalAdapter) this.folderVerticalAdapter$delegate.getValue();
    }

    public final AbstractC19259810Gj<FavoritesFolderInfo, ? extends RecyclerView.ViewHolder> getFoldersAdapter() {
        return (AbstractC19259810Gj) this.foldersAdapter$delegate.getValue();
    }

    public final boolean getUseVerticalStyle() {
        return ((Boolean) this.useVerticalStyle$delegate.getValue()).booleanValue();
    }

    private final void fixWindowWidthIssue() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            window.setAttributes(attributes);
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        getCallback().invoke(this, 0, null);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.pullDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    public final void toggleEmptyView() {
        boolean z;
        int i = 0;
        if (getFoldersAdapter().getItemCount() == 0) {
            z = true;
        } else {
            z = false;
        }
        View viewFindViewById = findViewById(R.id._18p_res_0x7f0ab734);
        if (viewFindViewById != null) {
            if (!z) {
                i = 8;
            }
            viewFindViewById.setVisibility(i);
        }
    }

    private final void configBottomSheetBehavior() {
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewById, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS75S0100000_38(this, 7));
            BottomSheetBehavior bottomSheetBehaviorLJI = BottomSheetBehavior.LJI(viewFindViewById);
            if (getUseVerticalStyle()) {
                Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
                int iLIZIZ = (int) (DuxUnitExtensionKt.LIZIZ(r1) * 0.6d);
                viewFindViewById.setBackgroundColor(0);
                viewFindViewById.getLayoutParams().height = iLIZIZ;
                bottomSheetBehaviorLJI.n = true;
                bottomSheetBehaviorLJI.setState(3);
                bottomSheetBehaviorLJI.setPeekHeight(iLIZIZ);
            }
            bottomSheetBehaviorLJI.LJFF(new C1EDE() { // from class: X.10FS
                @Override // X.C1EDE
                public final void LIZJ(View v, float f) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // X.C1EDE
                public final void LIZLLL(View v, int i) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (i == 5) {
                        this.a.getCallback().invoke(this.a, 0, null);
                        C10H8.LJI(null, null, C19252910Ds.LIZ().LJIJI, "click_blank");
                    }
                }
            });
        }
    }

    private final void scaleForLargeFontMode() {
        TextView textView = (TextView) findViewById(R.id.tv_title);
        if (textView != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            textView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(17));
        }
        TextView textView2 = (TextView) findViewById(R.id.tv_cancel);
        if (textView2 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            textView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        TextView textView3 = (TextView) findViewById(R.id._12b_res_0x7f0ab636);
        if (textView3 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            textView3.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
        }
    }

    public final void setFavorDisposable(Disposable disposable) {
        this.favorDisposable = disposable;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public void setCallback(Function3<? super Dialog, ? super Integer, ? super FavoritesFolderInfo, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "<set-?>");
        this.callback = function3;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof com.google.android.material.bottomsheet.BottomSheetDialog) || (bottomSheetDialog instanceof BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    public final List<FavoritesFolderInfo> filterFolder(List<FavoritesFolderInfo> list) {
        Long id;
        if (C19252910Ds.LIZ().LJIIIZ == null) {
            return CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Long id2 = ((FavoritesFolderInfo) obj).getId();
            FavoritesFolderInfo favoritesFolderInfo = C19252910Ds.LIZ().LJIIIZ;
            if (favoritesFolderInfo != null) {
                id = favoritesFolderInfo.getId();
            } else {
                id = null;
            }
            if (!Intrinsics.areEqual(id2, id)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public final void pullRemoteFavoritesFolders(boolean z) {
        if (this.isLoading) {
            return;
        }
        if (this.internalCursor == 0) {
            if (z) {
                return;
            }
        } else {
            if (!z) {
            }
            this.isLoading = true;
            ALambdaS149S0110000_38 aLambdaS149S0110000_38 = new ALambdaS149S0110000_38(this, z, 1);
            this.pullDisposable = FavoritesApiWrapper.LIZIZ((int) this.internalCursor, 8).doOnComplete(new AActionS598S0100000_38(aLambdaS149S0110000_38, 2)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS105S0110000_38(this, z, 3), 51), new AConsumerS125S0100000_38((Function1) new ALambdaS477S0200000_4((Function0) aLambdaS149S0110000_38, (Function0<Unit>) this, (ChooseFavoritesFolderDialog) 22), 51));
        }
        this.internalCursor = 0L;
        this.isLoading = true;
        ALambdaS149S0110000_38 aLambdaS149S0110000_382 = new ALambdaS149S0110000_38(this, z, 1);
        this.pullDisposable = FavoritesApiWrapper.LIZIZ((int) this.internalCursor, 8).doOnComplete(new AActionS598S0100000_38(aLambdaS149S0110000_382, 2)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS105S0110000_38(this, z, 3), 51), new AConsumerS125S0100000_38((Function1) new ALambdaS477S0200000_4((Function0) aLambdaS149S0110000_382, (Function0<Unit>) this, (ChooseFavoritesFolderDialog) 22), 51));
    }

    @Override // com.bytedance.dux.panel.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        Window window;
        FrameLayout.LayoutParams layoutParams;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d329d);
        View viewFindViewById = findViewById(R.id.n_7_res_0x7f0a5fc7);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.gravity = 80;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, null);
            viewFindViewById.requestLayout();
        }
        configBottomSheetBehavior();
        View viewFindViewById2 = findViewById(R.id.tv_cancel);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS50S0200000_38(viewFindViewById2, this, 4));
        }
        View viewFindViewById3 = findViewById(R.id.mtx);
        if (viewFindViewById3 != null) {
            float f = 48;
            LayoutParamExtensionsKt.setLayoutWidth(viewFindViewById3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            LayoutParamExtensionsKt.LIZLLL(viewFindViewById3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        View viewFindViewById4 = findViewById(R.id.f_5);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F2F2F2"));
        }
        View viewFindViewById5 = findViewById(R.id._4nf_res_0x7f0ac6c6);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setBackgroundColor(0);
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.vqw);
        if (recyclerView != null) {
            if (!getUseVerticalStyle()) {
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            } else {
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            }
            recyclerView.setAdapter(getFoldersAdapter());
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C2254708li c2254708li = new C2254708li(context);
            Drawable drawable = ContextCompat.getDrawable(recyclerView.getContext(), R.drawable.__res_0x7f084e6f);
            if (drawable != null) {
                c2254708li.b = drawable;
                c2254708li.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                c2254708li.e = 0;
                c2254708li.f = 0;
                c2254708li.g = 0;
            }
            recyclerView.addItemDecoration(c2254708li);
        }
        View viewFindViewById6 = findViewById(R.id.oao);
        if (viewFindViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById6, new ACListenerS75S0100000_38(this, 8));
        }
        TextView textView = (TextView) findViewById(R.id._12b_res_0x7f0ab636);
        if (textView != null) {
            textView.setText(getContext().getString(R.string.__res_0x7f117bd1));
        }
        View viewFindViewById7 = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById7, new ACListenerS75S0100000_38(this, 9));
        }
        if (!C19252910Ds.LIZ().LJIILIIL && (window = getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setWindowAnimations(-1);
        }
        C1090930eO0.LIZ(getWindow(), -1);
        toggleEmptyView();
        pullRemoteFavoritesFolders(false);
        scaleForLargeFontMode();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseFavoritesFolderDialog(Context context, Function3<? super Dialog, ? super Integer, ? super FavoritesFolderInfo, Unit> callback) {
        super(context, R.style.__res_0x7f120abd);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.mobPanelType$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(257));
        this.folderHorizontalAdapter$delegate = FavoritesExternalKt.LIZLLL(new ALambdaS563S0200000_38(context, this, 17));
        this.folderVerticalAdapter$delegate = FavoritesExternalKt.LIZLLL(new ALambdaS563S0200000_38(context, this, 18));
        this.foldersAdapter$delegate = FavoritesExternalKt.LIZLLL(new ALambdaS869S0100000_38(this, 204));
        this.preloadAction = new ALambdaS922S0100000_38(this, 306);
        this.useVerticalStyle$delegate = FavoritesExternalKt.LIZLLL(AFLambdaS336S0000000_38.get$arr$(258));
    }

    public void addToFavorites(FavoritesFolderInfo folderInfo, int i) {
        String str;
        List<? extends Aweme> list;
        Intrinsics.checkNotNullParameter(folderInfo, "folderInfo");
        ALambdaS563S0200000_38 aLambdaS563S0200000_38 = new ALambdaS563S0200000_38(this, folderInfo, 16);
        if (!Intrinsics.areEqual(C19252910Ds.LIZ().LJIJI, "batch_management") && (list = C19252910Ds.LIZ().LJ) != null && !list.isEmpty() && C19252910Ds.LIZ().LJ.get(0).getCollectStatus() == 0) {
            DmtToast.makeNeutralToast(getContext(), "已取消收藏，操作失败").show();
        } else {
            aLambdaS563S0200000_38.invoke();
        }
        getCallback().invoke(this, 2, null);
        Integer numValueOf = Integer.valueOf(i);
        String str2 = C19252910Ds.LIZ().LJIJI;
        if (folderInfo.isFake()) {
            str = "click_default_folder";
        } else {
            str = "click_folder";
        }
        C10H8.LJI(folderInfo, numValueOf, str2, str);
    }
}
