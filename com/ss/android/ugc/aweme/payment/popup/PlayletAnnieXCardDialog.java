package com.ss.android.ugc.aweme.payment.popup;

import X.C1573860qwv;
import X.C1692890u2u;
import X.InterfaceC1659530tB6;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.feedrefresh.preload.EntBillPreloadViewModel;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieCardStep;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieXCardMonitor;
import com.ss.android.ugc.aweme.payment.inneranniex.OpenAnnieXCardVM;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS307S0300000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class PlayletAnnieXCardDialog extends AppCompatDialogFragment implements IAnnieXLifeCycle, JsEventSubscriber {
    public static final C1573860qwv Companion = new Object() { // from class: X.0qwv
    };
    public FrameLayout annieContainer;
    public AnnieXLynxView annieView;
    public AnnieXLynxModel annieXLynxModel;
    public Aweme currentAweme;
    public View currentRootContainer;
    public View debugArea;
    public TextView debugHasUpdateData;
    public IDetailFeedContext<FeedParam> detailFeedContext;
    public FragmentActivity fragmentActivity;
    public boolean hasRegiterFeEventCenter;
    public boolean hasSuccessUpdateData;
    public final Lazy preloadVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 775));
    public final Lazy openAnnieXCardVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 774));
    public String currentClientSessionId = "";
    public final Lazy logTag$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 771));
    public String currentCardType = "";

    public final AnnieXLynxModel getAnnieXLynxModel() {
        return this.annieXLynxModel;
    }

    public final Aweme getCurrentAweme() {
        return this.currentAweme;
    }

    public final IDetailFeedContext<FeedParam> getDetailFeedContext() {
        return this.detailFeedContext;
    }

    public final FragmentActivity getFragmentActivity() {
        return this.fragmentActivity;
    }

    public final ContextProviderFactory createContentProviderFactory() {
        return new ContextProviderFactory();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        release();
    }

    private final EntBillPreloadViewModel getPreloadVM() {
        return (EntBillPreloadViewModel) this.preloadVM$delegate.getValue();
    }

    private final void release() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 776));
    }

    public final Uri getCurrentUri() {
        AnnieXLynxModel annieXLynxModel = this.annieXLynxModel;
        if (annieXLynxModel != null) {
            return annieXLynxModel.getOriginalUri();
        }
        return null;
    }

    public final String getLogTag() {
        return (String) this.logTag$delegate.getValue();
    }

    public final OpenAnnieXCardVM getOpenAnnieXCardVM() {
        return (OpenAnnieXCardVM) this.openAnnieXCardVM$delegate.getValue();
    }

    private final String getMEventType() {
        FeedParam feedParamLJJIL;
        String eventType;
        IDetailFeedContext<FeedParam> iDetailFeedContext = this.detailFeedContext;
        if (iDetailFeedContext == null || (feedParamLJJIL = iDetailFeedContext.LJJIL()) == null || (eventType = feedParamLJJIL.getEventType()) == null) {
            return "";
        }
        return eventType;
    }

    private final VideoItemParams getVideoItemParams() {
        InterfaceC1659530tB6 feedContextNullable;
        IFeedViewHolder currentViewHolderP;
        IDetailFeedContext<FeedParam> iDetailFeedContext = this.detailFeedContext;
        if (iDetailFeedContext != null && (feedContextNullable = iDetailFeedContext.getFeedContextNullable()) != null && (currentViewHolderP = feedContextNullable.getCurrentViewHolderP()) != null) {
            return currentViewHolderP.getVideoItemParams();
        }
        return null;
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onDataUpdated(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onPageUpdate(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onRuntimeReady(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
        IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
        IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onTemplateBundleReady(TemplateBundle templateBundle) {
        IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onTimingSetup(Map<String, Object> map) {
        IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
    }

    public final void setAnnieXLynxModel(AnnieXLynxModel annieXLynxModel) {
        this.annieXLynxModel = annieXLynxModel;
    }

    public final void setCurrentAweme(Aweme aweme) {
        this.currentAweme = aweme;
    }

    public final void setDetailFeedContext(IDetailFeedContext<FeedParam> iDetailFeedContext) {
        this.detailFeedContext = iDetailFeedContext;
    }

    public final void setFragmentActivity(FragmentActivity fragmentActivity) {
        this.fragmentActivity = fragmentActivity;
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public String shouldRedirectImageUrl(String str) {
        return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        release();
    }

    public final void showDuxToast(String str) {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS209S1100000_33(this, str, 28));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1209f3);
        this.currentCardType = "iap_ent_bill";
        this.hasSuccessUpdateData = false;
        this.hasRegiterFeEventCenter = false;
        setCancelable(false);
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            attributes.gravity = 81;
            window.setAttributes(attributes);
        }
        return dialogOnCreateDialog;
    }

    private final void initView(View view) {
        this.currentRootContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ii9);
        this.annieContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.azv);
        this.debugArea = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c99);
        this.debugHasUpdateData = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c98);
        View view2 = this.debugArea;
        if (view2 != null) {
            ViewExtensionsKt.makeGone(view2);
        }
        TextView textView = this.debugHasUpdateData;
        if (textView != null) {
            textView.setText("未找到注入数据");
        }
        View view3 = this.currentRootContainer;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 3332));
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onFirstScreen(AnnieXLynxView annieXLynxView) {
        Map mapYk1;
        String json;
        IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
        Aweme aweme = this.currentAweme;
        String aid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        AutoOpenAnnieXCardMonitor.LIZIZ(aid, AutoOpenAnnieCardStep.FIRST_SCREEN);
        EntBillPreloadViewModel preloadVM = getPreloadVM();
        if (preloadVM != null && (mapYk1 = preloadVM.Yk1(this.currentAweme, TicketEntrance.AUTO_SHOW, getVideoItemParams())) != null) {
            Object obj = mapYk1.get("client_data_status_msg");
            if (obj == null) {
                obj = "no_status_msg";
            }
            try {
                json = GsonUtil.toJson(mapYk1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.po.PlayletAnnieXCardDialog", "ofirscr", "java/lang/Exception", ProfileManager.VERSION);
                TextView textView = this.debugHasUpdateData;
                if (textView != null) {
                    textView.setText("注入异常");
                }
                ALog.e(getLogTag(), "onFirstScreen update Json error," + e);
                json = "";
            }
            Intrinsics.checkNotNull(json);
            if (json.length() > 0) {
                AnnieXLynxView annieXLynxView2 = this.annieView;
                if (annieXLynxView2 != null) {
                    annieXLynxView2.updateData(json);
                }
                TextView textView2 = this.debugHasUpdateData;
                if (textView2 != null) {
                    textView2.setText("已注入");
                }
                TextView textView3 = this.debugHasUpdateData;
                if (textView3 != null) {
                    ViewExtensionsKt.LJIIIIZZ(textView3);
                }
                ALog.i(getLogTag(), "onFirstScreen update Json data, clientDataStatusMsg = " + obj);
                this.hasSuccessUpdateData = true;
            }
            if (mapYk1.isEmpty() || !mapYk1.containsKey("client_data_status") || Intrinsics.areEqual(mapYk1.get("client_data_status"), "0")) {
                TextView textView4 = this.debugHasUpdateData;
                if (textView4 != null) {
                    textView4.setText("注入失败-" + obj);
                }
                TextView textView5 = this.debugHasUpdateData;
                if (textView5 != null) {
                    ViewExtensionsKt.LJIIIIZZ(textView5);
                }
                ALog.i(getLogTag(), "onFirstScreen update Json data, but clientDataStatus 0, clientDataStatusMsg = " + obj);
                return;
            }
            return;
        }
        TextView textView6 = this.debugHasUpdateData;
        if (textView6 != null) {
            textView6.setText("注入null");
        }
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Map<String, Object> map;
        String string;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        String logTag = getLogTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive jsEvent:");
        sb.append(jsEvent.getEventName());
        sb.append(", ");
        XReadableMap params = jsEvent.getParams();
        String aid = null;
        if (params != null) {
            map = params.toMap();
        } else {
            map = null;
        }
        sb.append(map);
        sb.append(", currentClientSessionId = ");
        sb.append(this.currentClientSessionId);
        ALog.i(logTag, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(jsEvent.getEventName(), "pay_panel_visit_recall")) {
            XReadableMap params2 = jsEvent.getParams();
            if (params2 != null) {
                string = params2.getString("client_session_id");
            } else {
                string = null;
            }
            Aweme aweme = this.currentAweme;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            AutoOpenAnnieXCardMonitor.LIZIZ(aid, AutoOpenAnnieCardStep.RECEIVE_ENT_BILL_RECALL);
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS864S0100000_33(this, 772));
            if (!Intrinsics.areEqual(this.currentClientSessionId, string)) {
                String logTag2 = getLogTag();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onReceiveJsEvent dismatch, currentClientSessionId = ");
                sb2.append(this.currentClientSessionId);
                sb2.append(", receiveClientSessionId = ");
                sb2.append(string);
                ALog.i(logTag2, StringBuilderCache.release(sb2));
                return;
            }
        }
        if (Intrinsics.areEqual(jsEvent.getEventName(), "annie_ent_bill_panel_close")) {
            List<String> list = C1692890u2u.LJIIIZ;
            ALog.i("AutoOpenPayPageChecker", "stopOpenPayPage");
            C1692890u2u.LJIIJJI = false;
            setViewsState(false, "on Payment Page Close");
        }
        if (Intrinsics.areEqual(jsEvent.getEventName(), "ent_bill_pay_status_change")) {
            MapModeKtxKt.runOnUiThread(this, 200L, new ALambdaS864S0100000_33(this, 773));
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onPageStart(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onTemplateReady(String str, boolean z) {
        IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
        String logTag = getLogTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadStart :uri=");
        sb.append(uri);
        ALog.i(logTag, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
        String logTag = getLogTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadUriSuccess :uri=");
        sb.append(uri);
        ALog.i(logTag, StringBuilderCache.release(sb));
    }

    private final void initAnnieView(Aweme aweme, AnnieXLynxModel annieXLynxModel) {
        EntBillPreloadViewModel preloadVM;
        if (this.currentCardType.length() == 0) {
            ALog.e(getLogTag(), "initAnnieView currentCardType empty return");
            return;
        }
        if (this.annieView != null && this.hasSuccessUpdateData && (preloadVM = getPreloadVM()) != null && preloadVM.al1(this.currentAweme)) {
            ALog.w(getLogTag(), "initAnnieView already has success updateData return");
        } else {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS307S0300000_33(this, annieXLynxModel, aweme, 10));
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
        this.annieView = null;
        setViewsState(false, "onLoadFail");
        String logTag = getLogTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail,e:");
        sb.append(e);
        ALog.e(logTag, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
        this.annieView = null;
        setViewsState(false, "onLoadFailed");
        String logTag = getLogTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail(annieXLynxView), e:");
        sb.append(str);
        ALog.e(logTag, StringBuilderCache.release(sb));
    }

    public final void setViewsState(boolean z, String str) {
        Dialog dialog;
        ALog.i(getLogTag(), "setViewsState show=" + z + ",source=" + str);
        View view = this.currentRootContainer;
        if (view != null) {
            ViewExtentionKt.LIZIZ(view, z);
        }
        OpenAnnieXCardVM openAnnieXCardVM = getOpenAnnieXCardVM();
        if (openAnnieXCardVM != null) {
            openAnnieXCardVM.d = z;
        }
        if (!z) {
            try {
                if (isAdded() && (dialog = getDialog()) != null && dialog.isShowing()) {
                    dismiss();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.po.PlayletAnnieXCardDialog", "setViewsState", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String aid;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.annieXLynxModel != null && this.fragmentActivity != null) {
            initView(view);
            ALog.i(getLogTag(), "start listen openAnnieXCardFlow");
            AnnieXLynxModel annieXLynxModel = this.annieXLynxModel;
            if (annieXLynxModel != null) {
                Aweme aweme = this.currentAweme;
                String aid2 = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                AutoOpenAnnieXCardMonitor.LIZIZ(aid, AutoOpenAnnieCardStep.START_INNIT_ANNIE_VIEW);
                if (this.annieView == null) {
                    initAnnieView(this.currentAweme, annieXLynxModel);
                    setViewsState(true, "onBind LoadUri1");
                    return;
                }
                Aweme aweme2 = this.currentAweme;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                AutoOpenAnnieXCardMonitor.LIZIZ(aid2, AutoOpenAnnieCardStep.START_LOAD_URI);
                long jCurrentTimeMillis = System.currentTimeMillis();
                TemplateData globalProps = annieXLynxModel.getGlobalProps();
                if (globalProps != null) {
                    globalProps.put("ce_open_time", Long.valueOf(jCurrentTimeMillis));
                }
                AnnieXLynxView annieXLynxView = this.annieView;
                if (annieXLynxView != null) {
                    annieXLynxView.markOpenTime(annieXLynxModel, Long.valueOf(jCurrentTimeMillis));
                }
                AnnieXLynxView annieXLynxView2 = this.annieView;
                if (annieXLynxView2 != null) {
                    annieXLynxView2.setExtraTiming(MapsKt__MapsKt.hashMapOf(TuplesKt.to("open_time", Long.valueOf(jCurrentTimeMillis))));
                }
                String logTag = getLogTag();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveOpenFlow setExtraTiming: open_time =");
                sb.append(jCurrentTimeMillis);
                ALog.i(logTag, StringBuilderCache.release(sb));
                AnnieXLynxView annieXLynxView3 = this.annieView;
                if (annieXLynxView3 != null) {
                    annieXLynxView3.load(annieXLynxModel, createContentProviderFactory(), this);
                }
                setViewsState(true, "onBind LoadUri2");
                return;
            }
            return;
        }
        dismissAllowingStateLoss();
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onModuleMethodInvoked(String str, String str2, int i) {
        IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d097d, viewGroup, false);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        Object obj;
        Map map3;
        IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
        String aid = null;
        if (map == null) {
            obj = null;
        } else {
            try {
                obj = map.get("metrics");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.po.PlayletAnnieXCardDialog", "otimu", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        if (obj instanceof Map) {
            map3 = (Map) obj;
        } else {
            map3 = null;
        }
        StringBuilder sb = new StringBuilder();
        if (map3 != null) {
            for (Map.Entry entry : map3.entrySet()) {
                sb.append(((String) entry.getKey()) + " -> " + ((Number) entry.getValue()).longValue());
                sb.append('\n');
            }
        }
        String logTag = getLogTag();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onTimingUpdate aid=");
        Aweme aweme = this.currentAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb2.append(aid);
        sb2.append(", timingUpdateStr=");
        sb2.append((Object) sb);
        ALog.i(logTag, sb2.toString());
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
        IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
    }
}
