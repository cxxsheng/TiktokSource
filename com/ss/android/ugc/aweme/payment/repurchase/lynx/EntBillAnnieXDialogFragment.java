package com.ss.android.ugc.aweme.payment.repurchase.lynx;

import O.O;
import X.AnonymousClass0993;
import X.C1440650nU4;
import X.C1557330qWG;
import X.C1694830u62;
import X.C1694840u63;
import X.C2256571DDw;
import X.InterfaceC856300Xbl;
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
import androidx.appcompat.app.AppCompatDialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.business.AnnieBusinessUtil;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.io.Serializable;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS184S1100000_8;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class EntBillAnnieXDialogFragment extends AppCompatDialogFragment implements InterfaceC856300Xbl, IAnnieXLifeCycle, JsEventSubscriber, SceneInterface {
    public static final C1694840u63 Companion = new Object() { // from class: X.0u63
    };
    public final CoroutineScope _coroutineIOScope;
    public final CoroutineScope _coroutineMainScope;
    public AnnieXLynxView annieView;
    public ViewGroup containerRoot;
    public Aweme currentAweme;
    public Uri currentUri;
    public View debugArea;
    public View debugHasUpdateData;
    public C1694830u62 entBillParam;
    public long injectDataTime;
    public boolean isFirstScreen;
    public Map<String, String> logParams;
    public FeedParam param;
    public View rootView;
    public PlayletVideoParam seriesParam;
    public long startLoadUriTime;
    public long startLoadUrlTiming;
    public final Lazy rePurchaseVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 849));
    public String enterFrom = "";
    public String previousPage = "";
    public String schema = "";

    @Override // X.InterfaceC856300Xbl
    public void dismissPopView() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/payment/repurchase/lynx/EntBillAnnieXDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "EntBillAnnieXDialogFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
    }

    public final ContextProviderFactory createContentProviderFactory() {
        return new ContextProviderFactory();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        initDialogWindow();
    }

    private final RePurchaseVM getRePurchaseVM() {
        return (RePurchaseVM) this.rePurchaseVM$delegate.getValue();
    }

    @Override // X.InterfaceC856300Xbl
    public View getRootView() {
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        EventCenter.unregisterJsEventSubscriber("close_auto_pay_ent_bill", this);
    }

    public final void initAnnieView() {
        Context context = getContext();
        if (context != null) {
            initAnnieEnv(context);
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS558S0200000_33(this, context, 80));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.isFirstScreen = false;
        View view = this.debugHasUpdateData;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        View view2 = this.debugArea;
        if (view2 != null) {
            ViewExtensionsKt.makeGone(view2);
        }
    }

    private final int getDialogHeight() {
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && Intrinsics.areEqual(this.enterFrom, "livesdk_co_play")) {
            return C2256571DDw.LIZIZ.LJIILLIIL(false);
        }
        return UIUtils.getScreenHeight(getContext());
    }

    private final void initArguments() {
        FeedParam feedParam;
        PlayletVideoParam playletVideoParam;
        String eventType;
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("feed_param");
            String previousPage = null;
            if (serializable instanceof FeedParam) {
                feedParam = (FeedParam) serializable;
            } else {
                feedParam = null;
            }
            this.param = feedParam;
            Serializable serializable2 = arguments.getSerializable("playlet_video_list_params");
            if (serializable2 instanceof PlayletVideoParam) {
                playletVideoParam = (PlayletVideoParam) serializable2;
            } else {
                playletVideoParam = null;
            }
            this.seriesParam = playletVideoParam;
            FeedParam feedParam2 = this.param;
            if (feedParam2 != null) {
                eventType = feedParam2.getEventType();
            } else {
                eventType = null;
            }
            this.enterFrom = eventType;
            FeedParam feedParam3 = this.param;
            if (feedParam3 != null) {
                previousPage = feedParam3.getPreviousPage();
            }
            this.previousPage = previousPage;
        }
    }

    private final void processUrl() {
        Uri uri = Uri.parse(new C1440650nU4(this.schema).LJ());
        String host = uri.getHost();
        if (host == null || !host.equals("webcast_redirect")) {
            Intrinsics.checkNotNull(uri);
            this.currentUri = uri;
            initAnnieView();
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this._coroutineIOScope, null, null, new AnonymousClass1(null), 3, null);
    }

    public EntBillAnnieXDialogFragment() {
        Uri uri = Uri.parse("");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        this.currentUri = uri;
        this._coroutineMainScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
        this._coroutineIOScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
    }

    private final void initDialogWindow() {
        Window window;
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && Intrinsics.areEqual(this.enterFrom, "livesdk_co_play")) {
            return;
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, getDialogHeight());
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            window.setWindowAnimations(R.style.__res_0x7f120918);
            window.setDimAmount(0.0f);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setCancelable(true);
        }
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

    public final void updateCurrentAweme(Aweme aweme) {
        this.currentAweme = aweme;
    }

    public final void updateEntBillParam(C1694830u62 c1694830u62) {
        this.entBillParam = c1694830u62;
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public String shouldRedirectImageUrl(String str) {
        return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.isFirstScreen = false;
    }

    public final void showDuxToast(String str) {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS184S1100000_8(this, str, 11));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.payment.repurchase.lynx.EntBillAnnieXDialogFragment$processUrl$1", f = "EntBillAnnieXDialogFragment.kt", i = {}, l = {271, 278}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.payment.repurchase.lynx.EntBillAnnieXDialogFragment$processUrl$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EntBillAnnieXDialogFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.payment.repurchase.lynx.EntBillAnnieXDialogFragment$processUrl$1$1", f = "EntBillAnnieXDialogFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.payment.repurchase.lynx.EntBillAnnieXDialogFragment$processUrl$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ EntBillAnnieXDialogFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03391(EntBillAnnieXDialogFragment entBillAnnieXDialogFragment, Continuation<? super C03391> continuation) {
                super(2, continuation);
                this.this$0 = entBillAnnieXDialogFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03391(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.initAnnieView();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String str2 = "";
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.rep17.ly.EntBillAnnieXDialogFragment$processUrl$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("processUrl error:");
                sb.append(e);
                ALog.e("EntBillAnnieXDF", StringBuilderCache.release(sb));
                str = "";
            }
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                ALog.i("EntBillAnnieXDF", "start short url redirect");
                String str3 = EntBillAnnieXDialogFragment.this.schema;
                this.label = 1;
                obj = C1557330qWG.LIZ(str3, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            str = (String) obj;
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && (!StringsKt__StringsKt.isBlank(str))) {
                EntBillAnnieXDialogFragment entBillAnnieXDialogFragment = EntBillAnnieXDialogFragment.this;
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                entBillAnnieXDialogFragment.currentUri = uri;
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C03391 c03391 = new C03391(EntBillAnnieXDialogFragment.this, null);
                this.label = 2;
                if (BuildersKt.withContext(main, c03391, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                EntBillAnnieXDialogFragment entBillAnnieXDialogFragment2 = EntBillAnnieXDialogFragment.this;
                Aweme aweme = entBillAnnieXDialogFragment2.currentAweme;
                String string = entBillAnnieXDialogFragment2.currentUri.toString();
                if (string != null) {
                    str2 = string;
                }
                AnonymousClass0993.LIZ(aweme, str2, false, Boxing.boxInt(101), "短链解析失败");
            }
            return Unit.INSTANCE;
        }
    }

    @JvmStatic
    public static final EntBillAnnieXDialogFragment newInstance(Bundle bundle) {
        Companion.getClass();
        if (bundle == null) {
            bundle = new Bundle();
        }
        EntBillAnnieXDialogFragment entBillAnnieXDialogFragment = new EntBillAnnieXDialogFragment();
        entBillAnnieXDialogFragment.setArguments(bundle);
        return entBillAnnieXDialogFragment;
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1206f3);
        this.isFirstScreen = false;
        initArguments();
        Context context = getContext();
        if (context != null) {
            initAnnieEnv(context);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        if (dialogOnCreateDialog.getWindow() != null) {
            initDialogWindow();
        }
        setTransparentStatusBar(dialogOnCreateDialog.getWindow());
        return dialogOnCreateDialog;
    }

    private final void initAnnieEnv(Context context) {
        IExternalBrowserService iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
        if (iExternalBrowserService != null) {
            iExternalBrowserService.initAnnie();
        }
        IExternalBrowserService iExternalBrowserService2 = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
        if (iExternalBrowserService2 != null) {
            iExternalBrowserService2.initAnnieXCardLiveEnv();
        }
        AnnieBusinessUtil.INSTANCE.initBulletSDK(getContext(), this.currentUri, "card");
        AnnieX.INSTANCE.ensureLynxInitialized(context);
    }

    public final void loadUrl(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        ALog.i("EntBillAnnieXDF", O.C("start loadUrl originalSchema:", schema));
        this.startLoadUriTime = System.currentTimeMillis();
        try {
            this.schema = schema;
            processUrl();
            this.startLoadUrlTiming = System.currentTimeMillis();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.rep17.ly.ent26", "lour", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            ALog.e("EntBillAnnieXDF", message);
        }
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Map<String, Object> map;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive jsEvent:");
        sb.append(jsEvent.getEventName());
        sb.append(", ");
        XReadableMap params = jsEvent.getParams();
        if (params != null) {
            map = params.toMap();
        } else {
            map = null;
        }
        sb.append(map);
        ALog.i("EntBillAnnieXDF", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(jsEvent.getEventName(), "close_auto_pay_ent_bill")) {
            XReadableMap params2 = jsEvent.getParams();
            if (params2 != null && params2.getInt("is_error") == 1 && (aweme = this.currentAweme) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("receive js load error, start request repurchase for ");
                sb2.append(aweme.getAid());
                ALog.i("EntBillAnnieXDF", StringBuilderCache.release(sb2));
                RePurchaseVM rePurchaseVM = getRePurchaseVM();
                if (rePurchaseVM != null) {
                    rePurchaseVM.Zk1(aweme, false);
                }
            }
            dismiss();
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onFirstScreen(AnnieXLynxView annieXLynxView) {
        String json;
        IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
        ALog.i("EntBillAnnieXDF", "onFirstScreen");
        C1694830u62 c1694830u62 = this.entBillParam;
        if (c1694830u62 != null) {
            try {
                json = GsonUtil.toJson(c1694830u62);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.rep17.ly.ent26", "ofirscr", "java/lang/Exception", ProfileManager.VERSION);
                Aweme aweme = this.currentAweme;
                String string = this.currentUri.toString();
                if (string == null) {
                    string = "";
                }
                AnonymousClass0993.LIZ(aweme, string, true, 104, "onFirstScreen update Json error");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFirstScreen update Json error,");
                sb.append(e);
                ALog.e("EntBillAnnieXDF", StringBuilderCache.release(sb));
                json = "";
            }
            Intrinsics.checkNotNull(json);
            if (json.length() > 0) {
                AnnieXLynxView annieXLynxView2 = this.annieView;
                if (annieXLynxView2 != null) {
                    annieXLynxView2.updateData(json);
                }
                View view = this.debugHasUpdateData;
                if (view != null) {
                    ViewExtensionsKt.LJIIIIZZ(view);
                }
                System.currentTimeMillis();
                Aweme aweme2 = this.currentAweme;
                String string2 = this.currentUri.toString();
                if (string2 == null) {
                    string2 = "";
                }
                AnonymousClass0993.LIZ(aweme2, string2, true, 0, "");
                ALog.i("EntBillAnnieXDF", "onFirstScreen update Json data:".concat(json));
            }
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
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadStart :uri=");
        sb.append(uri);
        ALog.i("EntBillAnnieXDF", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadUriSuccess :uri=");
        sb.append(uri);
        ALog.i("EntBillAnnieXDF", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail,e:");
        sb.append(e);
        ALog.i("EntBillAnnieXDF", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
        Aweme aweme = this.currentAweme;
        String string = this.currentUri.toString();
        String str2 = "";
        if (string == null) {
            string = "";
        }
        if (str != null) {
            str2 = str;
        }
        AnonymousClass0993.LIZ(aweme, string, false, 105, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail(annieXLynxView), e:");
        sb.append(str);
        ALog.i("EntBillAnnieXDF", StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.rootView;
        View view3 = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        this.containerRoot = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.c96);
        View view4 = this.rootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view4 = null;
        }
        this.debugArea = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.c99);
        View view5 = this.rootView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view3 = view5;
        }
        this.debugHasUpdateData = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.c98);
        View view6 = this.debugArea;
        if (view6 != null) {
            ViewExtensionsKt.makeGone(view6);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onModuleMethodInvoked(String str, String str2, int i) {
        IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d07fe, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
        IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
    }
}
