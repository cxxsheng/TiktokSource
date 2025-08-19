package com.ss.android.ugc.aweme.favorites.folder.ui;

import X.C1090930eO0;
import X.C10GE;
import X.C10H8;
import X.C1254790ieI;
import X.C1258404pP;
import X.C1865307Ce;
import X.C19252910Ds;
import X.C19253310Dw;
import X.C19262210Hh;
import X.C1EDE;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.AActionS598S0100000_38;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS75S0100000_38;
import Y.AConsumerS125S0100000_38;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesApiWrapper;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialogV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS105S0110000_38;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class ChooseFavoritesFolderDialogV2 extends BottomSheetDialog {
    public final Lazy adapter$delegate;
    public Function3<? super Dialog, ? super Integer, ? super FavoritesFolderInfo, Unit> callback;
    public Disposable favorDisposable;
    public boolean hasMore;
    public long internalCursor;
    public boolean isLoading;
    public final Function1<Integer, Unit> preloadAction;
    public Runnable preloadMoreDelayTask;
    public Disposable pullDisposable;
    public Function0<Unit> removeListener;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ClickPosition {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ClickPosition[] $VALUES;
        public static final ClickPosition CLICK_BLANK;
        public static final ClickPosition CLICK_FOLDER;
        public static final ClickPosition CLICK_NEW_FOLDER;
        public static final ClickPosition CLICK_SEE;
        public final String position;

        public static EnumEntries<ClickPosition> getEntries() {
            return $ENTRIES;
        }

        public final String getPosition() {
            return this.position;
        }

        public static ClickPosition[] values() {
            return (ClickPosition[]) $VALUES.clone();
        }

        static {
            ClickPosition clickPosition = new ClickPosition("CLICK_BLANK", 0, "click_blank");
            CLICK_BLANK = clickPosition;
            ClickPosition clickPosition2 = new ClickPosition("CLICK_FOLDER", 1, "click_folder");
            CLICK_FOLDER = clickPosition2;
            ClickPosition clickPosition3 = new ClickPosition("CLICK_NEW_FOLDER", 2, "click_new_folder");
            CLICK_NEW_FOLDER = clickPosition3;
            ClickPosition clickPosition4 = new ClickPosition("CLICK_SEE", 3, "click_see");
            CLICK_SEE = clickPosition4;
            ClickPosition[] clickPositionArr = {clickPosition, clickPosition2, clickPosition3, clickPosition4};
            $VALUES = clickPositionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(clickPositionArr);
        }

        public static ClickPosition valueOf(String str) {
            return (ClickPosition) Enum.valueOf(ClickPosition.class, str);
        }

        public ClickPosition(String str, int i, String str2) {
            this.position = str2;
        }
    }

    public Function3<Dialog, Integer, FavoritesFolderInfo, Unit> getCallback() {
        return this.callback;
    }

    public final Disposable getFavorDisposable() {
        return this.favorDisposable;
    }

    public final C19262210Hh getAdapter() {
        return (C19262210Hh) this.adapter$delegate.getValue();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        this.callback.invoke(this, 0, null);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.pullDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialogV2_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        mobDialogShow();
        fixWindowWidthIssue();
    }

    private final void fixWindowWidthIssue() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            window.setAttributes(attributes);
        }
    }

    private final void setWindow() {
        Window window;
        if (!C19252910Ds.LIZ().LJIILIIL && (window = getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setWindowAnimations(-1);
        }
        C1090930eO0.LIZ(getWindow(), -1);
    }

    private final void configBottomSheetBehavior() {
        int iRoundToInt;
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewById, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS75S0100000_38(this, 10));
            BottomSheetBehavior bottomSheetBehaviorLJI = BottomSheetBehavior.LJI(viewFindViewById);
            C10GE c10ge = C19253310Dw.LIZ;
            List<FavoritesFolderInfo> list = C19253310Dw.LIZIZ;
            if (list != null && !list.isEmpty()) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 243, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 210, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            viewFindViewById.setBackgroundColor(0);
            viewFindViewById.getLayoutParams().height = iRoundToInt;
            bottomSheetBehaviorLJI.n = true;
            bottomSheetBehaviorLJI.setState(3);
            bottomSheetBehaviorLJI.setPeekHeight(iRoundToInt);
            bottomSheetBehaviorLJI.LJFF(new C1EDE() { // from class: X.10FT
                @Override // X.C1EDE
                public final void LIZJ(View v, float f) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // X.C1EDE
                public final void LIZLLL(View v, int i) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (i == 5) {
                        ChooseFavoritesFolderDialogV2 chooseFavoritesFolderDialogV2 = this.a;
                        chooseFavoritesFolderDialogV2.callback.invoke(chooseFavoritesFolderDialogV2, 0, null);
                        C10H8.LJI(null, null, C19252910Ds.LIZ().LJIJI, "click_blank");
                    }
                }
            });
        }
    }

    private final void mobDialogShow() {
        Aweme aweme;
        String authorUid;
        String aid;
        List<? extends Aweme> list = C19252910Ds.LIZ().LJ;
        if (!list.isEmpty()) {
            aweme = list.get(0);
        } else {
            aweme = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", C19252910Ds.LIZ().LIZIZ);
        String str = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        C10GE c10ge = C19253310Dw.LIZ;
        eventMapBuilderNewBuilder.appendParam("folder_cnt", C19253310Dw.LIZLLL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_notice_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialogV2", "com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialogV2", "mobDialogShow", "()V", "0");
    }

    public final void setFavorDisposable(Disposable disposable) {
        this.favorDisposable = disposable;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialogV2_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public void setCallback(Function3<? super Dialog, ? super Integer, ? super FavoritesFolderInfo, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "<set-?>");
        this.callback = function3;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialogV2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialogV2_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialogV2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialogV2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialogV2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public final void createFavouriteFolder(int i) {
        this.callback.invoke(this, 1, null);
        mobDialogClick(ClickPosition.CLICK_NEW_FOLDER);
        C10H8.LIZIZ();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialogV2_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialogV2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialogV2_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialogV2_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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

    public final void mobDialogClick(ClickPosition clickPosition) {
        Aweme aweme;
        String authorUid;
        String aid;
        List<? extends Aweme> list = C19252910Ds.LIZ().LJ;
        if (!list.isEmpty()) {
            aweme = list.get(0);
        } else {
            aweme = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", C19252910Ds.LIZ().LIZIZ);
        String str = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        eventMapBuilderNewBuilder.appendParam("click_position", clickPosition.getPosition());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_notice_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialogV2", "com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialogV2", "mobDialogClick", "(Lcom/ss/android/ugc/aweme/favorites/folder/ui/ChooseFavoritesFolderDialogV2$ClickPosition;)V", "0");
    }

    @Override // com.bytedance.dux.panel.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2a31);
        configBottomSheetBehavior();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id._1_6_res_0x7f0ab7be);
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        View viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS42S0100000_4(this, 249));
        }
        C1258404pP.LIZJ(findViewById(R.id.dnl), new ALambdaS922S0100000_38(this, 310));
        setWindow();
        pullRemoteFavoritesFolders(false);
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
            ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(this, 205);
            this.pullDisposable = FavoritesApiWrapper.LIZIZ((int) this.internalCursor, 8).doOnComplete(new AActionS598S0100000_38(aLambdaS869S0100000_38, 3)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS105S0110000_38(this, z, 4), 49), new AConsumerS125S0100000_38((Function1) new ALambdaS477S0200000_4((Function0) aLambdaS869S0100000_38, (Function0<Unit>) this, (ChooseFavoritesFolderDialogV2) 23), 49));
        }
        this.internalCursor = 0L;
        this.isLoading = true;
        ALambdaS869S0100000_38 aLambdaS869S0100000_382 = new ALambdaS869S0100000_38(this, 205);
        this.pullDisposable = FavoritesApiWrapper.LIZIZ((int) this.internalCursor, 8).doOnComplete(new AActionS598S0100000_38(aLambdaS869S0100000_382, 3)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS105S0110000_38(this, z, 4), 49), new AConsumerS125S0100000_38((Function1) new ALambdaS477S0200000_4((Function0) aLambdaS869S0100000_382, (Function0<Unit>) this, (ChooseFavoritesFolderDialogV2) 23), 49));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseFavoritesFolderDialogV2(Context context, Function3<? super Dialog, ? super Integer, ? super FavoritesFolderInfo, Unit> callback) {
        super(context, R.style.__res_0x7f120abd);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.adapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS563S0200000_38(context, this, 19));
        this.hasMore = true;
        this.preloadAction = new ALambdaS922S0100000_38(this, 311);
    }

    public final void addToFavorites(FavoritesFolderInfo favoritesFolderInfo, int i) {
        String str;
        List<? extends Aweme> list;
        mobDialogClick(ClickPosition.CLICK_FOLDER);
        ALambdaS563S0200000_38 aLambdaS563S0200000_38 = new ALambdaS563S0200000_38(this, favoritesFolderInfo, 20);
        if (Intrinsics.areEqual(C19252910Ds.LIZ().LJIJI, "batch_management") || (list = C19252910Ds.LIZ().LJ) == null || list.isEmpty() || C19252910Ds.LIZ().LJ.get(0).getCollectStatus() != 0) {
            aLambdaS563S0200000_38.invoke();
        }
        this.callback.invoke(this, 2, null);
        Integer numValueOf = Integer.valueOf(i);
        String str2 = C19252910Ds.LIZ().LJIJI;
        if (favoritesFolderInfo.isFake()) {
            str = "click_default_folder";
        } else {
            str = "click_folder";
        }
        C10H8.LJI(favoritesFolderInfo, numValueOf, str2, str);
    }
}
