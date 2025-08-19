package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.gallery;

import X.C1200900hFN;
import X.C1206100hNl;
import X.C1206180hNt;
import X.C1206490hOO;
import X.C1261570ipE;
import X.C2226908hE;
import X.C818860VxZ;
import X.C850810XJc;
import X.C850820XJd;
import X.C850830XJe;
import X.InterfaceC850850XJg;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.basecore.utils.AiImageHelper;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.gallery.SearchAiImageGalleryDialog;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBoundingBox;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.MMod;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class SearchAiImageGalleryDialog extends Dialog {
    public static final C1200900hFN Companion = new Object() { // from class: X.0hFN
    };
    public final Bitmap bitmap;
    public final C1206100hNl config;
    public ConstraintLayout containerView;
    public final C2226908hE imageUrlModel;
    public SmartImageView imageView;
    public ImageInfo lastTimeImageInfo;
    public final C1206490hOO onBreakPointChangeListener;
    public C850820XJd questionComponent;
    public Integer selectIndex;
    public RectF selectRect;

    public void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_gallery_SearchAiImageGalleryDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_gallery_SearchAiImageGalleryDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_gallery_SearchAiImageGalleryDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_gallery_SearchAiImageGalleryDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_gallery_SearchAiImageGalleryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_gallery_SearchAiImageGalleryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_gallery_SearchAiImageGalleryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final C1206100hNl getConfig() {
        return this.config;
    }

    public final ConstraintLayout getContainerView() {
        return this.containerView;
    }

    public final SmartImageView getImageView() {
        return this.imageView;
    }

    public final ImageInfo getLastTimeImageInfo() {
        return this.lastTimeImageInfo;
    }

    private final void autoDismissForFold() {
        if (SearchAiFoldAndPadUtils.LIZIZ() || SearchAiFoldAndPadUtils.LIZJ()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            C1206490hOO c1206490hOO = this.onBreakPointChangeListener;
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LIZJ(c1206490hOO);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            C1206490hOO c1206490hOO = this.onBreakPointChangeListener;
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LJIJI(c1206490hOO);
            super.dismiss();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.gal.sea355", "dis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void initView() {
        List<MMod> mmodList;
        Boolean bool;
        AiQueryBoundingBox aiQueryBoundingBox;
        C1206100hNl c1206100hNl = this.config;
        if (c1206100hNl != null && (aiQueryBoundingBox = c1206100hNl.LIZIZ) != null) {
            mmodList = aiQueryBoundingBox.getMmodList();
        } else {
            mmodList = null;
        }
        boolean zBooleanValue = false;
        if (mmodList != null && !mmodList.isEmpty()) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1206100hNl c1206100hNl2 = this.config;
            if (c1206100hNl2 != null && (bool = c1206100hNl2.LIZLLL) != null) {
                zBooleanValue = bool.booleanValue();
            }
            this.questionComponent = new C850820XJd(context, new C850830XJe(zBooleanValue, 1, 2046));
        }
        final DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) findViewById(R.id.loading_view);
        this.imageView = (SmartImageView) findViewById(R.id.image);
        this.containerView = (ConstraintLayout) findViewById(R.id.jp8);
        View viewFindViewById = findViewById(R.id.iv_close);
        autoDismissForFold();
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            SmartImageView smartImageView = this.imageView;
            if (smartImageView != null) {
                smartImageView.setImageBitmap(bitmap);
            }
            ImageInfo imageInfo = new ImageInfo(this.bitmap.getWidth(), this.bitmap.getHeight());
            SmartImageView smartImageView2 = this.imageView;
            Intrinsics.checkNotNull(smartImageView2);
            ConstraintLayout constraintLayout = this.containerView;
            Intrinsics.checkNotNull(constraintLayout);
            tryShowQuestionRect(imageInfo, smartImageView2, constraintLayout, null);
        } else {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(this.imageUrlModel);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.callerId("SearchAiImageGalleryDialog");
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
            lightenImageRequestBuilderLoad.into(this.imageView);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0hON
                @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onStart(Uri uri, View view) {
                    final DoubleColorBallAnimationView doubleColorBallAnimationView2 = doubleColorBallAnimationView;
                    SearchTool.LJIILJJIL(new Runnable() { // from class: X.0hOR
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            doubleColorBallAnimationView2.setVisibility(0);
                            doubleColorBallAnimationView2.startAnimate();
                        }
                    });
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    final DoubleColorBallAnimationView doubleColorBallAnimationView2 = doubleColorBallAnimationView;
                    SearchTool.LJIILJJIL(new Runnable() { // from class: X.0hOQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            doubleColorBallAnimationView2.stopAnimate();
                            doubleColorBallAnimationView2.setVisibility(8);
                        }
                    });
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo2, Animatable animatable) {
                    this.setLastTimeImageInfo(imageInfo2);
                    SearchAiImageGalleryDialog searchAiImageGalleryDialog = this;
                    SmartImageView imageView = searchAiImageGalleryDialog.getImageView();
                    Intrinsics.checkNotNull(imageView);
                    ConstraintLayout containerView = this.getContainerView();
                    Intrinsics.checkNotNull(containerView);
                    searchAiImageGalleryDialog.tryShowQuestionRect(imageInfo2, imageView, containerView, null);
                    final DoubleColorBallAnimationView doubleColorBallAnimationView2 = doubleColorBallAnimationView;
                    SearchTool.LJIILJJIL(new Runnable() { // from class: X.0hOP
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            doubleColorBallAnimationView2.stopAnimate();
                            doubleColorBallAnimationView2.setVisibility(8);
                        }
                    });
                }
            });
        }
        Intrinsics.checkNotNull(viewFindViewById);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = StatusBarUtil.getStatusBarHeight() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, marginLayoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3669));
            ConstraintLayout constraintLayout2 = this.containerView;
            if (constraintLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout2, new ACListenerS40S0100000_2(this, 3670));
            }
            SmartImageView smartImageView3 = this.imageView;
            if (smartImageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView3, new View.OnClickListener() { // from class: X.04jj
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1223204jj.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1223204jj viewOnClickListenerC1223204jj, View view) {
                        String simpleName;
                        viewOnClickListenerC1223204jj.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1223204jj.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.gal.SearchAiImageGalleryDialog$initView$5", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_gallery_SearchAiImageGalleryDialog$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new DialogInterface.OnDismissListener() { // from class: X.0hOL
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    Integer num;
                    C1206100hNl config;
                    InterfaceC850850XJg interfaceC850850XJg;
                    SearchAiImageGalleryDialog searchAiImageGalleryDialog = this.a;
                    Integer num2 = searchAiImageGalleryDialog.selectIndex;
                    RectF rectF = searchAiImageGalleryDialog.selectRect;
                    if (num2 != null && rectF != null) {
                        C1206100hNl config2 = searchAiImageGalleryDialog.getConfig();
                        if (config2 != null) {
                            num = config2.LIZ;
                        } else {
                            num = null;
                        }
                        if (!Intrinsics.areEqual(num2, num) && (config = this.a.getConfig()) != null && (interfaceC850850XJg = config.LJ) != null) {
                            interfaceC850850XJg.LIZ(num2.intValue(), rectF);
                        }
                    }
                }
            });
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public final void setContainerView(ConstraintLayout constraintLayout) {
        this.containerView = constraintLayout;
    }

    public final void setImageView(SmartImageView smartImageView) {
        this.imageView = smartImageView;
    }

    public final void setLastTimeImageInfo(ImageInfo imageInfo) {
        this.lastTimeImageInfo = imageInfo;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_gallery_SearchAiImageGalleryDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_gallery_SearchAiImageGalleryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SearchAiImageGalleryDialog searchAiImageGalleryDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(searchAiImageGalleryDialog, false);
        }
        searchAiImageGalleryDialog.com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_gallery_SearchAiImageGalleryDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_gallery_SearchAiImageGalleryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SearchAiImageGalleryDialog searchAiImageGalleryDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(searchAiImageGalleryDialog, true);
        }
        searchAiImageGalleryDialog.com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_gallery_SearchAiImageGalleryDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_gallery_SearchAiImageGalleryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SearchAiImageGalleryDialog searchAiImageGalleryDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(searchAiImageGalleryDialog, false);
        }
        searchAiImageGalleryDialog.com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_gallery_SearchAiImageGalleryDialog__onStop$___twin___();
    }

    private final Size calculateImageViewSizeState(ImageInfo imageInfo) {
        C1206180hNt c1206180hNtLIZIZ = AiImageHelper.LIZIZ(new SizeF(imageInfo.getWidth(), imageInfo.getHeight()), new SizeF(DuxUnitExtensionKt.LIZ(Integer.valueOf(UIUtils.getScreenWidth(getContext()))), DuxUnitExtensionKt.LIZ(Integer.valueOf(UIUtils.getScreenHeight(getContext())))), ScaleType.FIT_CENTER);
        if (c1206180hNtLIZIZ != null) {
            return c1206180hNtLIZIZ.LIZIZ;
        }
        return null;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2f05);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
            if (Build.VERSION.SDK_INT >= 28) {
                window.getAttributes().layoutInDisplayCutoutMode = 1;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 134217728);
        }
        initView();
    }

    private final void updateViewSize(Size size, View view) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = size.getWidth();
                layoutParams.height = size.getHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hOO] */
    public SearchAiImageGalleryDialog(Context context, C2226908hE c2226908hE, C1206100hNl c1206100hNl, Bitmap bitmap) {
        Integer num;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.imageUrlModel = c2226908hE;
        this.config = c1206100hNl;
        this.bitmap = bitmap;
        if (c1206100hNl != null) {
            num = c1206100hNl.LIZ;
        } else {
            num = null;
        }
        this.selectIndex = num;
        this.onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0hOO
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate breakPointUpdate) {
                Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                if (this.a.getContainerView() != null && this.a.getImageView() != null && this.a.getLastTimeImageInfo() != null) {
                    SearchAiImageGalleryDialog searchAiImageGalleryDialog = this.a;
                    ImageInfo lastTimeImageInfo = searchAiImageGalleryDialog.getLastTimeImageInfo();
                    SmartImageView imageView = searchAiImageGalleryDialog.getImageView();
                    Intrinsics.checkNotNull(imageView);
                    ConstraintLayout containerView = searchAiImageGalleryDialog.getContainerView();
                    Intrinsics.checkNotNull(containerView);
                    searchAiImageGalleryDialog.tryShowQuestionRect(lastTimeImageInfo, imageView, containerView, searchAiImageGalleryDialog.selectIndex);
                }
            }
        };
    }

    public final void tryShowQuestionRect(ImageInfo imageInfo, View view, ConstraintLayout constraintLayout, Integer num) {
        Size sizeCalculateImageViewSizeState;
        AiQueryBoundingBox aiQueryBoundingBox;
        boolean zBooleanValue;
        if (imageInfo == null || (sizeCalculateImageViewSizeState = calculateImageViewSizeState(imageInfo)) == null) {
            return;
        }
        updateViewSize(sizeCalculateImageViewSizeState, view);
        C1206100hNl c1206100hNl = this.config;
        if (c1206100hNl != null && (aiQueryBoundingBox = c1206100hNl.LIZIZ) != null) {
            C850820XJd c850820XJd = this.questionComponent;
            if (c850820XJd != null) {
                c850820XJd.LIZIZ(sizeCalculateImageViewSizeState, constraintLayout, view, aiQueryBoundingBox, R.id.image, R.id.w2d, c1206100hNl.LIZ, false);
            }
            C850820XJd c850820XJd2 = this.questionComponent;
            if (c850820XJd2 != null) {
                Boolean bool = this.config.LIZJ;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                C850810XJc c850810XJc = c850820XJd2.LIZJ;
                if (c850810XJc != null) {
                    c850810XJc.setEnableSelectDetection(zBooleanValue);
                }
            }
            if (num != null) {
                num.intValue();
                C850820XJd c850820XJd3 = this.questionComponent;
                if (c850820XJd3 != null) {
                    int iIntValue = num.intValue();
                    C850810XJc c850810XJc2 = c850820XJd3.LIZJ;
                    if (c850810XJc2 != null) {
                        c850810XJc2.setSelectedIndex(iIntValue);
                    }
                }
            }
            C850820XJd c850820XJd4 = this.questionComponent;
            if (c850820XJd4 != null) {
                c850820XJd4.LIZ(new InterfaceC850850XJg() { // from class: X.0hOM
                    @Override // X.InterfaceC850850XJg
                    public final void LIZ(int i, RectF rect) {
                        Intrinsics.checkNotNullParameter(rect, "rect");
                        this.LIZ.selectIndex = Integer.valueOf(i);
                        this.LIZ.selectRect = rect;
                    }
                });
            }
        }
    }
}
