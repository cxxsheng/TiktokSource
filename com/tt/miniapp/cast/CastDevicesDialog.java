package com.tt.miniapp.cast;

import X.C0XNL;
import X.C1261570ipE;
import X.C818860VxZ;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.cast.common.api.IBrowseListener;
import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.ILoadingWithText;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CastDevicesDialog extends Dialog {
    public final boolean isAutoDismiss;
    public CastDevicesAdapter mAdapter;
    public IBrowseListener mBrowseResultCallback;
    public int mBrowsingCallCount;
    public boolean mBrowsingTimeOut;
    public CastInfo mCastInfo;
    public final boolean mIsPortrait;
    public IOnCastDialogStateChangedListener mOnCastDialogStateChangedListener;
    public Runnable mWhenBrowsingTimeOutTask;
    public ViewGroup vCastDevicesContainer;
    public RecyclerView vCastDevicesRecycler;
    public TextView vCastHelpTips;
    public ViewGroup vDeviceNotFoundContainer;
    public ILoadingWithText vLoadingView;
    public ViewGroup vSearchTipsContainer;

    public void com_tt_miniapp_cast_CastDevicesDialog__hide$___twin___() {
        super.hide();
    }

    public void com_tt_miniapp_cast_CastDevicesDialog__onStart$___twin___() {
        INVOKESPECIAL_com_tt_miniapp_cast_CastDevicesDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_tt_miniapp_cast_CastDevicesDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_tt_miniapp_cast_CastDevicesDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_tt_miniapp_cast_CastDevicesDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_tt_miniapp_cast_CastDevicesDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final boolean getMIsPortrait() {
        return this.mIsPortrait;
    }

    public final void release() {
        this.mBrowseResultCallback = null;
        this.mCastInfo = null;
    }

    private final void uiShowCastDevicesList() {
        UIUtils.setViewVisibility(this.vCastDevicesContainer, 0);
        UIUtils.setViewVisibility(this.vSearchTipsContainer, 8);
    }

    private final void initRecyclerView() {
        CastDevicesAdapter castDevicesAdapter = new CastDevicesAdapter(new Function3<CastDevicesAdapter, Integer, ServiceInfoWrapper, Unit>() { // from class: com.tt.miniapp.cast.CastDevicesDialog.initRecyclerView.1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(CastDevicesAdapter castDevicesAdapter2, Integer num, ServiceInfoWrapper serviceInfoWrapper) {
                CastDevicesAdapter adapter = castDevicesAdapter2;
                int iIntValue = num.intValue();
                ServiceInfoWrapper serviceInfoWrapper2 = serviceInfoWrapper;
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                Intrinsics.checkNotNullParameter(serviceInfoWrapper2, "serviceInfoWrapper");
                ServiceInfo serviceInfo = serviceInfoWrapper2.getServiceInfo();
                adapter.notifyItemUnSelected();
                serviceInfoWrapper2.setSelected(true);
                adapter.notifyItemChanged(iIntValue);
                IOnCastDialogStateChangedListener iOnCastDialogStateChangedListener = CastDevicesDialog.this.mOnCastDialogStateChangedListener;
                if (iOnCastDialogStateChangedListener != null) {
                    iOnCastDialogStateChangedListener.onCastDeviceSelected(serviceInfo);
                }
                CastDevicesDialog castDevicesDialog = CastDevicesDialog.this;
                if (castDevicesDialog.isAutoDismiss && castDevicesDialog.isShowing()) {
                    CastDevicesDialog.this.dismiss();
                }
                return Unit.INSTANCE;
            }
        });
        this.mAdapter = castDevicesAdapter;
        this.vCastDevicesRecycler.setAdapter(castDevicesAdapter);
        this.vCastDevicesRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        this.vCastDevicesRecycler.setOverScrollMode(2);
    }

    public final void setOnCastDialogStateChangeListener(IOnCastDialogStateChangedListener iOnCastDialogStateChangedListener) {
        this.mOnCastDialogStateChangedListener = iOnCastDialogStateChangedListener;
    }

    public static void INVOKESPECIAL_com_tt_miniapp_cast_CastDevicesDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_tt_miniapp_cast_CastDevicesDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CastDevicesDialog castDevicesDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(castDevicesDialog, false);
        }
        castDevicesDialog.com_tt_miniapp_cast_CastDevicesDialog__hide$___twin___();
    }

    public static void com_tt_miniapp_cast_CastDevicesDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CastDevicesDialog castDevicesDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(castDevicesDialog, true);
        }
        castDevicesDialog.com_tt_miniapp_cast_CastDevicesDialog__onStart$___twin___();
    }

    public static void com_tt_miniapp_cast_CastDevicesDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CastDevicesDialog castDevicesDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(castDevicesDialog, false);
        }
        castDevicesDialog.com_tt_miniapp_cast_CastDevicesDialog__onStop$___twin___();
    }

    private final void initByteCast(Context context) {
        if (context == null) {
            return;
        }
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.tt.miniapp.cast.CastDevicesDialog.initByteCast.1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ByteCastSourceManager.setBrowseResultListener(CastDevicesDialog.this.mBrowseResultCallback);
                ByteCastSourceManager.startBrowse();
                BdpPool.postLogic(ImSdkSlowDbOpCostLimitSettings.DEFAULT, CastDevicesDialog.this.mWhenBrowsingTimeOutTask);
                CastDevicesDialog.this.uiShowSearchTipsView(true);
                IOnCastDialogStateChangedListener iOnCastDialogStateChangedListener = CastDevicesDialog.this.mOnCastDialogStateChangedListener;
                if (iOnCastDialogStateChangedListener != null) {
                    iOnCastDialogStateChangedListener.onCastDialogShow();
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new DialogInterface.OnDismissListener() { // from class: com.tt.miniapp.cast.CastDevicesDialog.initByteCast.2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                CastDevicesDialog castDevicesDialog = CastDevicesDialog.this;
                castDevicesDialog.mBrowsingTimeOut = true;
                BdpPool.cancelRunnable(castDevicesDialog.mWhenBrowsingTimeOutTask);
                IOnCastDialogStateChangedListener iOnCastDialogStateChangedListener = CastDevicesDialog.this.mOnCastDialogStateChangedListener;
                if (iOnCastDialogStateChangedListener != null) {
                    iOnCastDialogStateChangedListener.onCastDialogDismiss();
                }
                CastDevicesDialog.this.release();
            }
        });
    }

    public final void uiSetCastDeviceData(List<? extends ServiceInfo> list) {
        if (list != null && !list.isEmpty()) {
            CastDevicesAdapter castDevicesAdapter = this.mAdapter;
            if (castDevicesAdapter != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new ServiceInfoWrapper(false, (ServiceInfo) it.next()));
                }
                castDevicesAdapter.setWrapperData(arrayList);
            }
            uiShowCastDevicesList();
        }
    }

    public final void uiShowSearchTipsView(boolean z) {
        if (getContext() != null && isShowing()) {
            if (z) {
                this.vLoadingView.show();
                this.vLoadingView.getView().setVisibility(0);
                this.vDeviceNotFoundContainer.setVisibility(8);
            } else {
                this.vDeviceNotFoundContainer.setVisibility(0);
                this.vLoadingView.getView().setVisibility(8);
            }
            UIUtils.setViewVisibility(this.vCastDevicesContainer, 8);
            UIUtils.setViewVisibility(this.vSearchTipsContainer, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastDevicesDialog(Context activityContext, boolean z, boolean z2) {
        float f;
        float[] fArr;
        super(activityContext, R.style.Theme.Panel);
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        this.mIsPortrait = z;
        this.isAutoDismiss = z2;
        this.mBrowseResultCallback = new IBrowseListener() { // from class: com.tt.miniapp.cast.CastDevicesDialog$mBrowseResultCallback$1
            @Override // com.byted.cast.common.api.IBrowseListener
            public final /* synthetic */ void onBrowseInvalidDevice(int i, List list) {
                IBrowseListener.CC.$default$onBrowseInvalidDevice(this, i, list);
            }

            @Override // com.byted.cast.common.api.IBrowseListener
            public final /* synthetic */ void onError(int i, String str) {
                IBrowseListener.CC.$default$onError(this, i, str);
            }

            @Override // com.byted.cast.common.api.IBrowseListener
            public final void onBrowse(int i, List<ServiceInfo> list) {
                CastDevicesDialog castDevicesDialog = this.this$0;
                castDevicesDialog.mBrowsingCallCount++;
                castDevicesDialog.mBrowsingTimeOut = true;
                if (i == 17100001) {
                    if (list != null && !list.isEmpty()) {
                        this.this$0.uiSetCastDeviceData(list);
                    } else {
                        return;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("browse result code = ");
                sb.append(i);
                sb.append(", devices = ");
                sb.append(list);
                BdpLogger.d("CastDevicesDialog", StringBuilderCache.release(sb));
            }
        };
        this.mWhenBrowsingTimeOutTask = new Runnable() { // from class: com.tt.miniapp.cast.CastDevicesDialog$mWhenBrowsingTimeOutTask$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CastDevicesDialog castDevicesDialog = this.this$0;
                if (!castDevicesDialog.mBrowsingTimeOut && castDevicesDialog.isShowing() && this.this$0.getContext() != null) {
                    this.this$0.mBrowsingTimeOut = true;
                    ByteCastSourceManager.stopBrowse();
                    BdpPool.postMain(new ALambdaS878S0100000_47(this.this$0, 289));
                }
            }
        };
        setContentView(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d24c4);
        View viewFindViewById = findViewById(com.ss.android.ugc.aweme.R.id._34y_res_0x7f0ac33b);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.vSearchTipsContainer)");
        this.vSearchTipsContainer = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(com.ss.android.ugc.aweme.R.id._34e_res_0x7f0ac327);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.vDeviceNotFoundContainer)");
        this.vDeviceNotFoundContainer = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(com.ss.android.ugc.aweme.R.id._339_res_0x7f0ac31e);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.vCastDevicesContainer)");
        this.vCastDevicesContainer = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(com.ss.android.ugc.aweme.R.id._33__res_0x7f0ac321);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(R.id.vCastHelpTips)");
        TextView textView = (TextView) viewFindViewById4;
        this.vCastHelpTips = textView;
        Context context = getContext();
        if (z) {
            f = 16.0f;
        } else {
            f = 34.0f;
        }
        textView.setPadding(0, 0, DensityUtil.dip2px(context, f), 0);
        View viewFindViewById5 = findViewById(com.ss.android.ugc.aweme.R.id._33__res_0x7f0ac31f);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(R.id.vCastDevicesRecycler)");
        this.vCastDevicesRecycler = (RecyclerView) viewFindViewById5;
        ILoadingWithText loadingView = ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).getLoadingView(getContext());
        Intrinsics.checkNotNullExpressionValue(loadingView, "getInst().getService(Bdp…).getLoadingView(context)");
        this.vLoadingView = loadingView;
        loadingView.setLoadingViewBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")));
        this.vLoadingView.setLoadingSrcSize(Float.valueOf(DensityUtil.dip2px(getContext(), 40.0f)));
        this.vLoadingView.setSpaceBetween(Float.valueOf(DensityUtil.dip2px(getContext(), 4.0f)));
        this.vLoadingView.setLoadingTextSize(Float.valueOf(14.0f));
        this.vLoadingView.setLoadingTextColor(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823")));
        this.vLoadingView.setLoadingText(getContext().getString(com.ss.android.ugc.aweme.R.string.__res_0x7f115962));
        View view = this.vLoadingView.getView();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        this.vSearchTipsContainer.addView(view);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 67108864);
            window.getAttributes().dimAmount = 0.6f;
            if (z) {
                window.setLayout(-1, DensityUtil.dip2px(window.getContext(), 340.0f));
                window.setGravity(80);
                window.getAttributes().windowAnimations = com.ss.android.ugc.aweme.R.style.__res_0x7f120979;
            } else {
                window.setLayout(DensityUtil.dip2px(window.getContext(), 380.0f), -1);
                window.setGravity(8388613);
                window.getAttributes().windowAnimations = com.ss.android.ugc.aweme.R.style.__res_0x7f12097a;
            }
        }
        setCanceledOnTouchOutside(true);
        View viewFindViewById6 = findViewById(com.ss.android.ugc.aweme.R.id._33__res_0x7f0ac320);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float fDip2px = DensityUtil.dip2px(activityContext, 12.0f);
        if (z) {
            fArr = new float[]{fDip2px, fDip2px, fDip2px, fDip2px, 0.0f, 0.0f, 0.0f, 0.0f};
        } else {
            fArr = new float[]{fDip2px, fDip2px, 0.0f, 0.0f, 0.0f, 0.0f, fDip2px, fDip2px};
        }
        gradientDrawable.setCornerRadii(fArr);
        gradientDrawable.setColor(-1);
        viewFindViewById6.setBackground(gradientDrawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.vCastHelpTips, new View.OnClickListener() { // from class: com.tt.miniapp.cast.CastDevicesDialog.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_tt_miniapp_cast_CastDevicesDialog$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public final void com_tt_miniapp_cast_CastDevicesDialog$4__onClick$___twin___(View view2) {
                IOnCastDialogStateChangedListener iOnCastDialogStateChangedListener = CastDevicesDialog.this.mOnCastDialogStateChangedListener;
                if (iOnCastDialogStateChangedListener != null) {
                    iOnCastDialogStateChangedListener.onCastGuideBtnClicked();
                }
                CastDevicesDialog castDevicesDialog = CastDevicesDialog.this;
                if (castDevicesDialog.isAutoDismiss && castDevicesDialog.isShowing()) {
                    CastDevicesDialog.this.dismiss();
                }
            }

            public static void com_tt_miniapp_cast_CastDevicesDialog$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass4 anonymousClass4, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_cast_CastDevicesDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass4.getClass().getName());
                    com_tt_miniapp_cast_CastDevicesDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view2);
                }
            }

            public static void com_tt_miniapp_cast_CastDevicesDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass4 anonymousClass4, View view2) {
                String simpleName;
                anonymousClass4.com_tt_miniapp_cast_CastDevicesDialog$4__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass4.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.cas.CastDevicesDialog$4", "com_tt_miniapp_cast_CastDevicesDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        initByteCast(activityContext);
        initRecyclerView();
    }
}
