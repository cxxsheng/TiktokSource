package com.ss.android.ugc.aweme.marketing.impl.appwidget.guide;

import X.C0I3S;
import X.C0XNL;
import X.C1111930evs;
import X.C1111940evt;
import X.C1112020ew1;
import X.C292420BRl;
import X.C390101Wu;
import X.C779002uH;
import X.InterfaceC1111910evq;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS62S0100000_25;
import Y.AConsumerS112S0100000_25;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.loading.ECDuxLoadingAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.uikit.recyclerview.LoadingStatusView;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.experiment.WidgetMobRefactorSettings;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.marketing.impl.appwidget.guide.MarketingWidgetGuideDialog;
import com.ss.android.ugc.aweme.marketing.impl.model.ShopWidgetInfoApi;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class MarketingWidgetGuideDialog extends BottomSheetDialogFragment {
    public static final C1111940evt Companion = new Object() { // from class: X.0evt
    };
    public AppWidgetKey appWidgetKey;
    public boolean autoDismissed;
    public C1112020ew1 config;
    public Disposable disposable;
    public int initPosition;
    public InterfaceC1111910evq listener;
    public Function0<Unit> onFinishInvoke;
    public String showFrom;
    public int totalDistance;

    public final AppWidgetKey getAppWidgetKey() {
        return this.appWidgetKey;
    }

    public final C1112020ew1 getConfig() {
        return this.config;
    }

    public final InterfaceC1111910evq getListener() {
        return this.listener;
    }

    public final String getShowFrom() {
        return this.showFrom;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    private final void hideStatusView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    private final void initView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h5t)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS62S0100000_25(this, 24));
        }
    }

    private final void showLoadingView() {
        LoadingStatusView loadingStatusView;
        View view = getView();
        if (view != null && (loadingStatusView = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje)) != null) {
            loadingStatusView.showLoading();
        }
    }

    public final boolean isSaving() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        if (view == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s9j)) == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public final void showErrorView() {
        LoadingStatusView loadingStatusView;
        View view = getView();
        if (view != null && (loadingStatusView = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje)) != null) {
            loadingStatusView.showError();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        try {
            EventCenter.enqueueEvent(new Event("ec.event.MallMarketingPinWidgetDismiss", 0L, null));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mar.im.app3.gu.mar14", "dis", "java/lang/Exception", ProfileManager.VERSION);
        }
        Function0<Unit> function0 = this.onFinishInvoke;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void dismissSafely() {
        Disposable disposable;
        try {
            Disposable disposable2 = this.disposable;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.disposable) != null) {
                disposable.dispose();
            }
            dismiss();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.app3.gu.mar14", "dissaf1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void initLoadingView() {
        LoadingStatusView loadingStatusView;
        View view = getView();
        if (view != null && (loadingStatusView = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje)) != null) {
            LoadingStatusView.Builder builderCreateDefaultBuilder = LoadingStatusView.Builder.createDefaultBuilder(getContext());
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            ECDuxLoadingAnimationView eCDuxLoadingAnimationView = new ECDuxLoadingAnimationView(contextRequireContext, null, 6);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDuxLoadingAnimationView, layoutParams);
            builderCreateDefaultBuilder.setLoadingView(eCDuxLoadingAnimationView);
            builderCreateDefaultBuilder.setErrorText(R.string.__res_0x7f115428, new ACListenerS40S0100000_2(this, 3098));
            loadingStatusView.setBuilder(builderCreateDefaultBuilder);
        }
    }

    public final void initData() {
        String string;
        Bundle bundle;
        showLoadingView();
        if (this.appWidgetKey == AppWidgetKey.DESKTOP_ICON_SHOPPING) {
            ShopWidgetInfoApi shopWidgetInfoApi = (ShopWidgetInfoApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://growth.ecombdapi.com").build().create(ShopWidgetInfoApi.class);
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("scene_name", "ecom_desktop_icon");
            C1112020ew1 c1112020ew1 = this.config;
            if (c1112020ew1 == null || (bundle = c1112020ew1.LIZJ) == null || (string = bundle.getString("install_name")) == null) {
                string = "ecom_shopping_icon";
            }
            pairArr[1] = TuplesKt.to("install_name", string);
            this.disposable = shopWidgetInfoApi.requestSceneStrategyConfig("DesktopAppNormalRequestMethod_ug_desktop_guide", "ug_desktop_guide", FormatExtensionKtKt.toJSONString(MapsKt__MapsKt.mutableMapOf(pairArr)), 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 141), 91), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 142), 91));
            return;
        }
        this.disposable = ((ShopWidgetInfoApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://growth.ecombdapi.com").build().create(ShopWidgetInfoApi.class)).getWidgetGuideResponse().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS888S0100000_4(this, 575), 91), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 143), 91));
    }

    public final void setAppWidgetKey(AppWidgetKey appWidgetKey) {
        this.appWidgetKey = appWidgetKey;
    }

    public final void setConfig(C1112020ew1 c1112020ew1) {
        this.config = c1112020ew1;
    }

    public final void setListener(InterfaceC1111910evq interfaceC1111910evq) {
        this.listener = interfaceC1111910evq;
    }

    public final void setShowFrom(String str) {
        this.showFrom = str;
    }

    private final void initDialog(final Dialog dialog) {
        dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.05Fu
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Window window = dialog.getWindow();
                View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = null;
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackground(new ColorDrawable(0));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getLayoutParams());
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
                bottomSheetBehaviorFrom.setState(4);
                final MarketingWidgetGuideDialog marketingWidgetGuideDialog = this;
                bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.05Fv
                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onSlide(View bottomSheet, float f) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        marketingWidgetGuideDialog.onSlide(f);
                    }

                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onStateChanged(View bottomSheet, int i) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        if (i == 5) {
                            marketingWidgetGuideDialog.dismissSafely();
                        }
                    }
                });
            }
        });
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        initDialog(dialogOnCreateDialog);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (!this.autoDismissed) {
            C1111930evs c1111930evs = C1111930evs.LIZ;
            String str = this.showFrom;
            c1111930evs.getClass();
            C1111930evs.LIZIZ(str, "cancel");
            InterfaceC1111910evq interfaceC1111910evq = this.listener;
            if (interfaceC1111910evq != null) {
                interfaceC1111910evq.LIZJ(null);
            }
        }
    }

    public final void onSlide(float f) {
        View viewFindViewById;
        int height;
        Dialog dialog = getDialog();
        View viewFindViewById2 = null;
        if (dialog != null) {
            viewFindViewById = dialog.findViewById(R.id.pdz);
        } else {
            viewFindViewById = null;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            viewFindViewById2 = dialog2.findViewById(R.id.e29);
        }
        if (viewFindViewById == null) {
            return;
        }
        if (this.totalDistance == 0) {
            Rect rect = new Rect();
            if (viewFindViewById2 != null) {
                viewFindViewById2.getLocalVisibleRect(rect);
                height = viewFindViewById2.getHeight();
            } else {
                height = 0;
            }
            this.totalDistance = height - rect.height();
            this.initPosition = rect.height();
        }
        viewFindViewById.setY((this.initPosition + (this.totalDistance * f)) - viewFindViewById.getHeight());
    }

    public final void showSavingProgress(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (z) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4gq_res_0x7f0ac5b9)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
            }
            View view2 = getView();
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s9j)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                return;
            }
            return;
        }
        View view3 = getView();
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._4gq_res_0x7f0ac5b9)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        View view4 = getView();
        if (view4 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.s9j)) == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
    }

    public final void updateView(final C779002uH c779002uH) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        RecyclerView recyclerView;
        View view = getView();
        if (view != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rou)) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            final List<C390101Wu> listLIZ = c779002uH.LIZ();
            if (listLIZ == null) {
                listLIZ = CollectionsKt__CollectionsKt.emptyList();
            }
            recyclerView.setAdapter(new RecyclerView.Adapter<C292420BRl>(listLIZ) { // from class: X.0BRk
                public final List<C390101Wu> a;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.size();
                }

                {
                    Intrinsics.checkNotNullParameter(listLIZ, "imageList");
                    this.a = listLIZ;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d23b8, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C292420BRl(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    String strLIZIZ;
                    ConstraintLayout.LayoutParams layoutParams;
                    int iLIZJ;
                    C292420BRl holder = (C292420BRl) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    C390101Wu c390101Wu = (C390101Wu) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
                    SmartImageView smartImageView = holder.a;
                    if (c390101Wu == null || (strLIZIZ = c390101Wu.LIZIZ()) == null) {
                        strLIZIZ = "";
                    }
                    smartImageView.setImageURI(strLIZIZ);
                    ViewGroup.LayoutParams layoutParams2 = holder.a.getLayoutParams();
                    if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        int iLIZ = 1;
                        if (c390101Wu != null) {
                            iLIZJ = c390101Wu.LIZJ();
                        } else {
                            iLIZJ = 1;
                        }
                        sb.append(iLIZJ);
                        sb.append(':');
                        if (c390101Wu != null) {
                            iLIZ = c390101Wu.LIZ();
                        }
                        sb.append(iLIZ);
                        layoutParams.dimensionRatio = StringBuilderCache.release(sb);
                    }
                }
            });
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._2fn_res_0x7f0ab8ec)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS62S0100000_25(this, 25));
        }
        View view3 = getView();
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._4gq_res_0x7f0ac5b9)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.marketing.impl.appwidget.guide.MarketingWidgetGuideDialog.updateView.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    ViewEventTracker.onViewClick(view4);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view4);
                    } else {
                        OperateMonitor.onClick(view4, AnonymousClass3.class.getName());
                        LIZ(this, view4);
                    }
                }

                public static void LIZ(AnonymousClass3 anonymousClass3, View view4) {
                    String simpleName;
                    if (!MarketingWidgetGuideDialog.this.isSaving()) {
                        MarketingWidgetGuideDialog.this.showSavingProgress(true);
                        String strLIZIZ = c779002uH.LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        final ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(MarketingWidgetGuideDialog.this, 576);
                        Lighten.load(strLIZIZ).download(new ImageDownloadListener() { // from class: X.0HTk
                            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                            public final void onCanceled() {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                            public final void onFailed(Throwable th) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                            public final void onProgress(float f) {
                            }

                            /* JADX WARN: Removed duplicated region for block: B:36:0x00fd  */
                            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onCompleted(java.io.File r14) throws java.io.IOException {
                                /*
                                    Method dump skipped, instructions count: 257
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C445810HTk.onCompleted(java.io.File):void");
                            }
                        });
                        InterfaceC1111910evq listener = MarketingWidgetGuideDialog.this.getListener();
                        if (listener != null) {
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("is_save_photo", true);
                            listener.LIZIZ(bundle);
                        }
                        C1111930evs c1111930evs = C1111930evs.LIZ;
                        String showFrom = MarketingWidgetGuideDialog.this.getShowFrom();
                        c1111930evs.getClass();
                        C1111930evs.LIZIZ(showFrom, "save_photo");
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass3.toString());
                            sb.append(',');
                            if (view4 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mar.im.app3.gu.MarketingWidgetGuideDialog$updateView$3", "com_ss_android_ugc_aweme_marketing_impl_appwidget_guide_MarketingWidgetGuideDialog$updateView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view4 = getView();
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.pdz)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        View view5 = getView();
        if (view5 != null) {
            TimonTransmit.android_view_View_post(view5, new Runnable() { // from class: X.05bH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.onSlide(0.0f);
                }
            });
        }
        hideStatusView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initLoadingView();
        initView();
        initData();
        if (((Boolean) WidgetMobRefactorSettings.LIZ.getValue()).booleanValue()) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("show_from", this.showFrom);
            bundle2.putString("user_id", AccountProxyService.userService().getCurUserId());
            bundle2.putString("device_id", DeviceRegisterManager.getDeviceId());
            bundle2.putString("EVENT_ORIGIN_FEATURE", "TEMAI");
            AppWidgetKey appWidgetKey = AppWidgetKey.SHOPPING_APP_WIDGET;
            C0I3S.LJIL(appWidgetKey);
            C0I3S.LJIJ(appWidgetKey, "long_picture", -1, bundle2);
            return;
        }
        C1111930evs c1111930evs = C1111930evs.LIZ;
        String str = this.showFrom;
        c1111930evs.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("widget_type", "ug_ecom_widget");
        eventMapBuilderNewBuilder.appendParam("load_type", "long_picture");
        eventMapBuilderNewBuilder.appendParam("show_from", str);
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder.appendParam("device_id", DeviceRegisterManager.getDeviceId());
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_widget_guide_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.marketing.impl.utils.ShopWidgetMobHelper", "com.ss.android.ugc.aweme.marketing.impl.utils.ShopWidgetMobHelper", "mobWidgetGuideShow", "(Ljava/lang/String;)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(requireContext()), R.layout.__res_0x7f0d23b9, viewGroup, false);
    }
}
