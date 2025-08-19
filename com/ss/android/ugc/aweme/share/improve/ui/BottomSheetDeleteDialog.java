package com.ss.android.ugc.aweme.share.improve.ui;

import X.C0G0V;
import X.C1091580eP3;
import X.C1273204rn;
import X.C1693080u3D;
import X.C19512111Fk;
import X.C1D8K;
import X.C1D8M;
import X.C1D8O;
import X.C21629519e6;
import X.C2255381D9h;
import X.C2256591DDy;
import X.C244700qI;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS242S0200000_6;
import Y.ACListenerS265S0200000_48;
import Y.ACListenerS567S0100000_48;
import Y.ATListenerS652S0100000_48;
import Y.AUListenerS191S0100000_3;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.DeleteSheetForRecentDelete;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.payment.experiment.ChargeVideoDeleteDialogText;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.share.improve.action.delete.DeletePanelPCEntranceExperiment;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes44.dex */
public final class BottomSheetDeleteDialog extends BottomSheetDialog implements C1D8O {
    public static final C1D8K Companion = new Object() { // from class: X.1D8K
    };
    public Integer deleteAwemeEditMaxMinuteElapsed;
    public View mContentView;
    public final C1D8M privacyPresenter;
    public boolean windowInit;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog", f = "BottomSheetDeleteDialog.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {205}, m = "showDialog", n = {"this", "aweme", "listener", "enterFrom", "publishService", "finalShowPrivacy", "showDeleteAndReedit", "tryReeditAfterConfirmDelete", "draftOpt", "$this$showDialog_u24lambda_u2414", "showEditAweme", "useNewStyle"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$10", "Z$0", "Z$1"})
    /* renamed from: com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog$showDialog$2, reason: invalid class name */
    public static final class AnonymousClass2 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$10;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public Object L$6;
        public Object L$7;
        public Object L$8;
        public Object L$9;
        public boolean Z$0;
        public boolean Z$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BottomSheetDeleteDialog.this.showDialog(null, null, null, false, false, this);
        }
    }

    @Override // X.C1D8O
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    private final void mobGuideShow() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "post");
        eventMapBuilderNewBuilder.appendParam("enter_method", "delete");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("manage_on_pc_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog", "com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog", "mobGuideShow", "()V", "0");
    }

    public final void mobGuideClick() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "post");
        eventMapBuilderNewBuilder.appendParam("enter_method", "delete");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("manage_on_pc_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog", "com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog", "mobGuideClick", "()V", "0");
    }

    private final void initWindow() {
        Window window;
        if (this.windowInit) {
            return;
        }
        this.windowInit = true;
        if (getWindow() != null && (window = getWindow()) != null) {
            window.setGravity(80);
            setCanceledOnTouchOutside(true);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.requestFeature(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(window.getContext(), R.color.BGInputReverse));
            window.setDimAmount(0.0f);
        }
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View view = this.mContentView;
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c2a);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3om_res_0x7f0ac0a9);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fvc);
            if (textView != null) {
                float f = 60;
                textView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView.getPaddingTop(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView.getPaddingBottom());
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    private final void touchAlpha(View view) {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS652S0100000_48(this, 9));
    }

    public final void showNewPCGuide(Activity activity) {
        String str;
        if (activity != null) {
            Uri.Builder builderBuildUpon = Uri.parse(C19512111Fk.LIZIZ.getPcGuideSchema()).buildUpon();
            if (IPadUIService.LIZ.getInstance().LJIILJJIL()) {
                Intrinsics.checkNotNull(builderBuildUpon);
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "gravity", "center");
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "height", "560");
                if (UIUtils.getScreenWidth(activity) >= 960) {
                    str = "500";
                } else {
                    str = "420";
                }
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "width", str);
            } else {
                Intrinsics.checkNotNull(builderBuildUpon);
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "gravity", "bottom");
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "height_percent", C244700qI.LIZ);
            }
            HunterUtilsKt.addQueryParameter(builderBuildUpon, Scene.SCENE_SERVICE, "post");
            SmartRouter.buildRoute(activity, builderBuildUpon.build().toString()).open();
        }
    }

    public final void showDialog(C1091580eP3 config) {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        TextView textView;
        Drawable drawableMutate;
        Drawable drawableMutate2;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!isShowing()) {
            Object parent = null;
            View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d3367, null);
            this.mContentView = viewInflate;
            if (viewInflate != null) {
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3ov_res_0x7f0ac0b2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS16S0200000_2(config, this, 1033));
                Intrinsics.checkNotNull(textView2);
                touchAlpha(textView2);
                Drawable background = textView2.getBackground();
                if (background != null && (drawableMutate2 = background.mutate()) != null) {
                    drawableMutate2.setAlpha(0);
                }
                String str = config.LIZIZ;
                if (str != null) {
                    textView2.setText(str);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3ps_res_0x7f0ac0d8).setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3o4_res_0x7f0ac0bb).setVisibility(8);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3ox_res_0x7f0ac0b4);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3om_res_0x7f0ac0a9);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS16S0200000_2(config, this, 1034));
                Intrinsics.checkNotNull(textView3);
                touchAlpha(textView3);
                Drawable background2 = textView3.getBackground();
                if (background2 != null && (drawableMutate = background2.mutate()) != null) {
                    drawableMutate.setAlpha(0);
                }
                String str2 = config.LIZJ;
                if (str2 != null) {
                    textView3.setText(str2);
                }
                String str3 = config.LIZ;
                if (str3 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fvc)) != null) {
                    textView.setText(str3);
                }
            }
            initWindow();
            View view2 = this.mContentView;
            Intrinsics.checkNotNull(view2);
            setContentView(view2);
            Window window = getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundResource(android.R.color.transparent);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
            View view3 = this.mContentView;
            if (view3 != null) {
                parent = view3.getParent();
            }
            if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
                view.setBackgroundResource(android.R.color.transparent);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.1CmQ, X.1D8M] */
    public BottomSheetDeleteDialog(final Context context, C1091580eP3 c1091580eP3) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(context, "context");
        IPadCustomViewService iPadCustomViewServiceLIZIZ = PadCustomViewServiceImpl.LIZIZ();
        if (c1091580eP3 != null && (num = c1091580eP3.LJ) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.style.__res_0x7f120718;
        }
        super(context, iPadCustomViewServiceLIZIZ.LJIIIIZZ(iIntValue, true));
        ?? r1 = new C2255381D9h(context) { // from class: X.1D8M
            public final /* synthetic */ Context j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                this.j = context;
            }

            @Override // X.C2255381D9h, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception e) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onFailed(e);
                Throwable thLIZIZ = C819590Vyk.LIZIZ(e);
                if (thLIZIZ instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) thLIZIZ;
                    if (apiServerException.getErrorCode() == 2752) {
                        C819590Vyk.LJI(this.j, (Exception) thLIZIZ, R.string.__res_0x7f1156b1);
                    }
                    if (!TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), apiServerException.getErrorMsg()).show();
                    }
                }
            }
        };
        r1.bindModel(new C0G0V());
        this.privacyPresenter = r1;
    }

    private final Pair<String, String> genConfirmDeleteDialogTitleAndMsg(Aweme aweme, boolean z) {
        String string;
        String string2;
        if (C21629519e6.LJJJZ(aweme)) {
            BrandService brandService = BrandService.INSTANCE;
            String string3 = brandService.getString(R.string.__res_0x7f118062);
            if (z) {
                string2 = getContext().getString(R.string.__res_0x7f11805a);
            } else {
                string2 = brandService.getString("{social_brand}将被永久删除且无法找回");
            }
            Intrinsics.checkNotNull(string2);
            return new Pair<>(brandService.getString(string3), brandService.getString(string2));
        }
        if (C21629519e6.LJIJI(aweme)) {
            BrandService brandService2 = BrandService.INSTANCE;
            brandService2.getClass();
            Map<String, String> map = BrandService.LIZIZ;
            String string4 = brandService2.getString("确认删除{social_brand}", map);
            brandService2.getClass();
            return new Pair<>(string4, brandService2.getString("{social_brand}将被永久删除且无法找回", map));
        }
        if (z) {
            string = getContext().getString(R.string.__res_0x7f118059);
        } else {
            string = "作品将被永久删除且无法找回";
        }
        Intrinsics.checkNotNull(string);
        String string5 = getContext().getString(R.string.__res_0x7f118061);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return new Pair<>(string5, string);
    }

    private final void initBottomTextView(View view, Activity activity) {
        Lazy lazy = DeletePanelPCEntranceExperiment.LIZ;
        if (((Boolean) DeletePanelPCEntranceExperiment.LIZ.getValue()).booleanValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c1v);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c1x);
            if (textView != null) {
                String stringValue = SettingsManager.getInstance().getStringValue("delete_aweme_pc_guide_text", "批量删除作品，去");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                textView.setText(stringValue);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c1w);
            if (textView2 != null) {
                String stringValue2 = SettingsManager.getInstance().getStringValue("delete_aweme_pc_guide_link", "电脑端管理");
                Intrinsics.checkNotNullExpressionValue(stringValue2, "getStringValue(...)");
                textView2.setText(stringValue2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c1w);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(this, activity, 1032));
            }
            mobGuideShow();
        }
    }

    private final void setupItemTextAndHintForMoment(boolean z, boolean z2) {
        TextView textView;
        if (z) {
            TextView textView2 = (TextView) findViewById(R.id._3ov_res_0x7f0ac0b2);
            if (textView2 != null) {
                BrandService brandService = BrandService.INSTANCE;
                brandService.getClass();
                textView2.setText(brandService.getString("删除{social_brand}", BrandService.LIZIZ));
            }
            TextView textView3 = (TextView) findViewById(R.id._3oy_res_0x7f0ac0b5);
            if (textView3 != null) {
                BrandService brandService2 = BrandService.INSTANCE;
                brandService2.getClass();
                textView3.setText(brandService2.getString("{social_brand}将被永久删除且无法找回", BrandService.LIZIZ));
                return;
            }
            return;
        }
        if (z2 || (textView = (TextView) findViewById(R.id.fvc)) == null) {
            return;
        }
        BrandService brandService3 = BrandService.INSTANCE;
        brandService3.getClass();
        textView.setText(brandService3.getString("你的{social_brand}将被永久删除，无法找回。确认删除？", BrandService.LIZIZ));
    }

    public final void doDrawableAlpha(Drawable drawable, int i, int i2) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS191S0100000_3(drawable, 47));
        valueAnimatorOfInt.setDuration(150L);
        valueAnimatorOfInt.start();
    }

    public final void showBanDeleteConfirmDialog(Activity activity, Aweme aweme, Function0<Unit> function0) {
        DmtDialog.Builder builder = new DmtDialog.Builder(activity);
        builder.setMessage(R.string.__res_0x7f110bfb);
        builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(R.string.__res_0x7f110bfa, new ACListenerS242S0200000_6(activity, function0, 30));
        builder.create().showDefaultDialog();
    }

    public static final void showChargeAwemeConfirmDialog$mob(Aweme aweme, String str, String str2) {
        Integer numValueOf;
        String str3;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
        String aid = null;
        if (entertainmentProductStruct != null) {
            numValueOf = Integer.valueOf(entertainmentProductStruct.biz);
        } else {
            numValueOf = null;
        }
        int type = VideoType.LONG_VIDEO.getType();
        if (numValueOf != null && numValueOf.intValue() == type) {
            str3 = "album";
        } else {
            int type2 = VideoType.SERIES.getType();
            if (numValueOf != null && numValueOf.intValue() == type2) {
                str3 = "playlet";
            } else {
                int type3 = VideoType.MIX.getType();
                if (numValueOf != null && numValueOf.intValue() == type3) {
                    str3 = "compilation";
                } else {
                    int type4 = VideoType.AWEME.getType();
                    if (numValueOf != null && numValueOf.intValue() == type4) {
                        str3 = UGCMonitor.TYPE_VIDEO;
                    } else {
                        str3 = "";
                    }
                }
            }
        }
        eventMapBuilder.appendParam("content_type", str3);
        if (aweme.getMixInfo() != null) {
            MixStruct mixInfo = aweme.getMixInfo();
            if (mixInfo != null) {
                aid = mixInfo.mixId;
            }
        } else {
            SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
            if (seriesStructV2 != null) {
                aid = seriesStructV2.seriesId;
            } else {
                LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
                if (lVideoBriefStruct != null) {
                    AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
                    if (albumInfoStruct != null) {
                        aid = albumInfoStruct.albumId;
                    }
                } else {
                    aid = aweme.getAid();
                }
            }
        }
        eventMapBuilder.appendParam("content_id", aid);
        eventMapBuilder.appendParam("item_id", aweme.getAid());
        if (str2.length() > 0) {
            eventMapBuilder.appendParam("button_name", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog", "com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog", "showChargeAwemeConfirmDialog$mob", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public final void showChargeAwemeConfirmDialog(Activity activity, Aweme aweme, Function0<Unit> function0) {
        boolean z;
        String string;
        if (C1693080u3D.LJIJ(aweme)) {
            string = activity.getString(R.string.__res_0x7f1181df);
        } else {
            Lazy lazy = ChargeVideoDeleteDialogText.LIZ;
            String str = (String) lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(str, "<get-value>(...)");
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            int iIntValue = 7;
            if (z) {
                String str2 = (String) lazy.getValue();
                Intrinsics.checkNotNullExpressionValue(str2, "<get-value>(...)");
                EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
                if (entertainmentProductStruct != null) {
                    Integer numValueOf = Integer.valueOf(entertainmentProductStruct.watchPeriod);
                    if (numValueOf.intValue() > 0) {
                        iIntValue = numValueOf.intValue();
                    }
                }
                string = StringsKt__StringsJVMKt.replace(str2, "%d", String.valueOf(iIntValue), true);
            } else {
                Object[] objArr = new Object[1];
                EntertainmentProductStruct entertainmentProductStruct2 = aweme.entertainmentProductInfo;
                if (entertainmentProductStruct2 != null) {
                    Integer numValueOf2 = Integer.valueOf(entertainmentProductStruct2.watchPeriod);
                    if (numValueOf2.intValue() > 0) {
                        iIntValue = numValueOf2.intValue();
                    }
                }
                objArr[0] = Integer.valueOf(iIntValue);
                string = activity.getString(R.string.__res_0x7f118130, objArr);
            }
        }
        Intrinsics.checkNotNull(string);
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
        duxAlertDialogBuilder.title(R.string.__res_0x7f11812f);
        duxAlertDialogBuilder.message(string);
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f11812e, new ACListenerS567S0100000_48(aweme, 16), (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f118057, new ACListenerS265S0200000_48(aweme, function0, 4), (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        TextView messageView = duxAlertDialogBuild.getMessageView();
        if (messageView != null) {
            messageView.setGravity(8388611);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
        showChargeAwemeConfirmDialog$mob(aweme, "paidvideo_delete_popshow", "");
    }

    public final void showConfirmDialog(Activity activity, final Aweme aweme, final Function0<Unit> function0) {
        ButtonStyleController.TextColorType textColorType;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("item_id", aweme.getAid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_delect_toast_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog", "com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog", "showConfirmDialog", "(Landroid/app/Activity;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lkotlin/jvm/functions/Function0;)V", "0");
        boolean zLJJZZI = C21629519e6.LJJZZI(aweme);
        Pair<String, String> pairGenConfirmDeleteDialogTitleAndMsg = genConfirmDeleteDialogTitleAndMsg(aweme, zLJJZZI);
        Lazy lazy = DeleteSheetForRecentDelete.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            textColorType = ButtonStyleController.TextColorType.Negative;
        } else {
            textColorType = null;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
        duxAlertDialogBuilder.title(pairGenConfirmDeleteDialogTitleAndMsg.getFirst());
        duxAlertDialogBuilder.message(pairGenConfirmDeleteDialogTitleAndMsg.getSecond());
        duxAlertDialogBuilder.LJIIL(R.string.__res_0x7f118057, new DialogInterface.OnClickListener() { // from class: X.0LbF
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
                eventMapBuilder2.appendParam("item_id", aweme.getAid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_delect_toast_click", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog", "com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog$showConfirmDialog$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
                function0.invoke();
            }
        }, textColorType);
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new DialogInterface.OnClickListener() { // from class: X.1D8L
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
            }
        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        if (!zLJJZZI && !((Boolean) lazy.getValue()).booleanValue()) {
            TextView messageView = duxAlertDialogBuild.getMessageView();
            if (messageView != null) {
                messageView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f0601e7));
            }
        } else {
            TextView messageView2 = duxAlertDialogBuild.getMessageView();
            if (messageView2 != null) {
                messageView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.TextReverse3));
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
    }

    private final void setupItemTextAndHint(boolean z, boolean z2, boolean z3, Aweme aweme) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        if (C21629519e6.LJIJI(aweme)) {
            setupItemTextAndHintForMoment(z, z3);
            return;
        }
        if (((Boolean) DeleteSheetForRecentDelete.LIZ.getValue()).booleanValue()) {
            View viewFindViewById = findViewById(R.id._3pt_res_0x7f0ac0d9);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            View viewFindViewById2 = findViewById(R.id._3oy_res_0x7f0ac0b5);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
            TextView textView4 = (TextView) findViewById(R.id._3ov_res_0x7f0ac0b2);
            if (textView4 != null) {
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView4.getContext(), R.color.__res_0x7f0601e7));
            }
        }
        if (!C21629519e6.LJJJZ(aweme)) {
            return;
        }
        if (z2 && (textView3 = (TextView) findViewById(R.id._3ps_res_0x7f0ac0d8)) != null) {
            textView3.setText(BrandService.INSTANCE.getString("设为私密{social_brand}"));
        }
        if (z) {
            if (z2 && (textView2 = (TextView) findViewById(R.id._3pt_res_0x7f0ac0d9)) != null) {
                textView2.setText(BrandService.INSTANCE.getString("保留{social_brand}且仅自己可见"));
            }
            TextView textView5 = (TextView) findViewById(R.id._3ov_res_0x7f0ac0b2);
            if (textView5 != null) {
                textView5.setText(BrandService.INSTANCE.getString("删除{social_brand}"));
            }
            TextView textView6 = (TextView) findViewById(R.id._3oy_res_0x7f0ac0b5);
            if (textView6 != null) {
                textView6.setText(BrandService.INSTANCE.getString("{social_brand}将被永久删除且无法找回"));
                return;
            }
            return;
        }
        if (z3 || (textView = (TextView) findViewById(R.id.fvc)) == null) {
            return;
        }
        textView.setText(BrandService.INSTANCE.getString("你的{social_brand}将被永久删除，无法找回。确认删除？"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x026c  */
    /* JADX WARN: Type inference failed for: r15v8, types: [X.0e5Z] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object showDialog(com.ss.android.ugc.aweme.feed.model.Aweme r25, X.InterfaceC2238708j8<X.C21629419e5> r26, java.lang.String r27, boolean r28, boolean r29, kotlin.coroutines.Continuation<? super kotlin.Unit> r30) {
        /*
            Method dump skipped, instructions count: 852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog.showDialog(com.ss.android.ugc.aweme.feed.model.Aweme, X.08j8, java.lang.String, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
