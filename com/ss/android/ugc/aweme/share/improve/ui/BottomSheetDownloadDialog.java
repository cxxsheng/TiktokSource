package com.ss.android.ugc.aweme.share.improve.ui;

import X.C1067490dmC;
import X.C1079320e5H;
import X.C1085550eFK;
import X.C1093580eSH;
import X.C1093850eSi;
import X.C1273204rn;
import X.C16EO;
import X.C1846860y3F;
import X.C1919150zvq;
import X.C1994307ko;
import X.C20690715r4;
import X.C20728915xE;
import X.C21629519e6;
import X.C2256591DDy;
import X.C562730LvQ;
import X.InterfaceC1067450dm8;
import X.InterfaceC1067480dmB;
import X.InterfaceC1094210eTI;
import X.InterfaceC1992507kW;
import X.InterfaceC20702915t2;
import X.InterfaceC2256521DDr;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.LinkShareIntensifyConfigSettings;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.experiment.OutsideShareRecomIMExperiment;
import com.ss.android.ugc.aweme.metrics.ShareVideoEvent;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.share.improve.action.DownloadAction;
import com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDownloadDialog;
import com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadExtensionsKt;
import com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadProgressLayout;
import com.ss.android.ugc.aweme.share.service.IShareFeedService;
import com.ss.android.ugc.aweme.share.utils.ShareAppJumpUtils;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.KeyFrom;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class BottomSheetDownloadDialog extends BottomSheetDialog implements InterfaceC2256521DDr {
    public final Aweme aweme;
    public ActivityStack.OnAppBackGroundListener backgroundListener;
    public final Lazy buttonParam$delegate;
    public final String enterFrom;
    public final C20728915xE galleryShareHelper;
    public boolean isReturnFromOutside;
    public LinearLayout mOptionsView;
    public View mRootView;
    public C1846860y3F param;
    public final String scene;
    public final int schemaType;
    public final SharePackage sharePackage;

    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        return true;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    private final void cancelDownload() {
        this.galleryShareHelper.LJIJJ(this.aweme);
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    private final void tryToFixNPEWhenCallingOnTouch() {
        CoordinatorLayout coordinatorLayoutFindParentCoordinatorLayout = findParentCoordinatorLayout(this.mRootView);
        if (coordinatorLayoutFindParentCoordinatorLayout != null) {
            coordinatorLayoutFindParentCoordinatorLayout.setMotionEventSplittingEnabled(false);
        }
    }

    public final C20690715r4 getButtonParam() {
        return (C20690715r4) this.buttonParam$delegate.getValue();
    }

    private final void jumpToWechat() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(null), 2, null);
    }

    private final void register() {
        if (OutsideShareRecomIMExperiment.LIZ() <= -1) {
            return;
        }
        if (this.backgroundListener == null) {
            this.backgroundListener = new ActivityStack.OnAppBackGroundListener() { // from class: com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDownloadDialog.register.1
                @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                public final void onAppBackground() {
                }

                @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                public final void onAppForeground() {
                    Bundle extras;
                    String string;
                    BottomSheetDownloadDialog bottomSheetDownloadDialog = BottomSheetDownloadDialog.this;
                    bottomSheetDownloadDialog.isReturnFromOutside = true;
                    C1846860y3F c1846860y3F = bottomSheetDownloadDialog.param;
                    if (c1846860y3F != null) {
                        c1846860y3F.LJIIJJI = true;
                    }
                    Aweme aweme = bottomSheetDownloadDialog.aweme;
                    String enterFrom = bottomSheetDownloadDialog.getEnterFrom();
                    SharePackage sharePackage = BottomSheetDownloadDialog.this.sharePackage;
                    String str = "";
                    if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString("panel_type", "")) != null) {
                        str = string;
                    }
                    ShareDownloadExtensionsKt.LIZLLL(null, null, aweme, enterFrom, str, "download", AFLambdaS365S0000000_12.get$arr$(684));
                }
            };
        }
        ActivityStack.addAppBackGroundListener(this.backgroundListener);
    }

    private final void startDownload() {
        C20728915xE c20728915xE = this.galleryShareHelper;
        c20728915xE.LJJLIIIIJ = new InterfaceC20702915t2() { // from class: X.15r3
            @Override // X.InterfaceC20702915t2
            public final void onDownloadFailure() {
                ((ShareDownloadProgressLayout) this.a.findViewById(R.id.gdh)).LIZIZ();
            }

            @Override // X.InterfaceC20702915t2
            public final void onDownloadProgress(int i, long j) {
                ((ShareDownloadProgressLayout) this.a.findViewById(R.id.gdh)).LJ(i, j);
            }

            @Override // X.InterfaceC20702915t2
            public final void onDownloadSuccess(String str, Boolean bool) throws JSONException, Resources.NotFoundException {
                ((ShareDownloadProgressLayout) this.a.findViewById(R.id.gdh)).LIZLLL(this.a.getButtonParam().LIZ, true, !bool.booleanValue(), true);
                ((ShareDownloadProgressLayout) this.a.findViewById(R.id.gdh)).setSuccessText(this.a.getButtonParam().LIZIZ);
                if (Intrinsics.areEqual(this.a.getButtonParam().LIZ.key(), "album")) {
                    WechatChannel wechatChannel = new WechatChannel();
                    IShareFeedService iShareFeedServiceLJJI = ShareFeedImpl.LJJI();
                    KeyFrom from = KeyFrom.common;
                    Intrinsics.checkNotNullParameter(from, "from");
                    if (iShareFeedServiceLJJI.LJIIL(this.a.aweme, new C1084960eEN("weixin"))) {
                        Context context = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        if (wechatChannel.isInstalled(context)) {
                            BottomSheetDownloadDialog bottomSheetDownloadDialog = this.a;
                            C1093850eSi.LIZIZ(bottomSheetDownloadDialog.schemaType, "download_share", bottomSheetDownloadDialog.getEnterFrom(), "weixin");
                            BottomSheetDownloadDialog bottomSheetDownloadDialog2 = this.a;
                            C1093850eSi.LIZIZ(bottomSheetDownloadDialog2.schemaType, "download_share", bottomSheetDownloadDialog2.getEnterFrom(), "album");
                            View viewFindViewById = this.a.findViewById(R.id._4_0_res_0x7f0aca81);
                            BottomSheetDownloadDialog bottomSheetDownloadDialog3 = this.a;
                            viewFindViewById.setVisibility(0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(bottomSheetDownloadDialog3, wechatChannel, 1035));
                            TextView textView = (TextView) this.a.findViewById(R.id._4_2_res_0x7f0aca83);
                            textView.setText(textView.getContext().getResources().getString(R.string.__res_0x7f118081, textView.getContext().getResources().getString(R.string.__res_0x7f118080)));
                            this.a.fixPeekHeight();
                        }
                    }
                }
            }
        };
        Aweme aweme = this.aweme;
        String str = DownloadAction.p;
        c20728915xE.LJIJI(aweme, DownloadAction.p);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Function0<Unit> function0;
        super.dismiss();
        cancelDownload();
        C1846860y3F c1846860y3F = this.param;
        if (c1846860y3F != null && (function0 = c1846860y3F.LJIILIIL) != null) {
            function0.invoke();
        }
        ActivityStack.removeAppBackGroundListener(this.backgroundListener);
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.mRootView;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._01h_res_0x7f0aafcd)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    public final void fixPeekHeight() {
        try {
            View view = this.mRootView;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.15r5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object parent;
                        int measuredHeight;
                        View view2 = this.a.mRootView;
                        if (view2 != null) {
                            parent = view2.getParent();
                        } else {
                            parent = null;
                        }
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
                        if (bottomSheetBehaviorFrom != null) {
                            View view3 = this.a.mRootView;
                            if (view3 != null) {
                                measuredHeight = view3.getMeasuredHeight();
                            } else {
                                measuredHeight = 0;
                            }
                            bottomSheetBehaviorFrom.setPeekHeight(measuredHeight);
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.imp.ui.bot29", "fixpeehe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final C20690715r4 getProgressChannel() {
        Intent intentMakeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_GALLERY");
        intentMakeMainSelectorActivity.addFlags(268435456);
        if (intentMakeMainSelectorActivity.resolveActivity(getContext().getPackageManager()) != null) {
            IntentChannel intentChannel = new IntentChannel() { // from class: com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDownloadDialog$getProgressChannel$albumChannel$1
                @Override // com.ss.android.ugc.aweme.sharer.IntentChannel
                public final String LJIIIIZZ() {
                    return "";
                }

                @Override // X.InterfaceC1094210eTI
                public final int LJIIJ() {
                    return 0;
                }

                @Override // X.InterfaceC1094210eTI
                public final String key() {
                    return "album";
                }

                @Override // X.InterfaceC1094210eTI
                public final String label() {
                    return "";
                }
            };
            String string = getContext().getString(R.string.__res_0x7f11806a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C1919150zvq c1919150zvq = LinkShareIntensifyConfigSettings.LIZ;
            String strLIZIZ = ((C1919150zvq) LinkShareIntensifyConfigSettings.LIZIZ.getValue()).LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                string = strLIZIZ;
            }
            return new C20690715r4(intentChannel, string, new ALambdaS567S0200000_42(this, intentMakeMainSelectorActivity, 49));
        }
        IntentChannel intentChannel2 = new IntentChannel() { // from class: com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDownloadDialog.getProgressChannel.2
            @Override // com.ss.android.ugc.aweme.sharer.IntentChannel
            public final String LJIIIIZZ() {
                return "";
            }

            @Override // X.InterfaceC1094210eTI
            public final int LJIIJ() {
                return 0;
            }

            @Override // X.InterfaceC1094210eTI
            public final String key() {
                return "save_album";
            }

            @Override // X.InterfaceC1094210eTI
            public final String label() {
                return "";
            }
        };
        String string2 = getContext().getString(R.string.__res_0x7f11806b);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        C1919150zvq c1919150zvq2 = LinkShareIntensifyConfigSettings.LIZ;
        String strLIZIZ2 = ((C1919150zvq) LinkShareIntensifyConfigSettings.LIZIZ.getValue()).LIZIZ();
        if (strLIZIZ2 != null && strLIZIZ2.length() != 0) {
            string2 = strLIZIZ2;
        }
        return new C20690715r4(intentChannel2, string2, AFLambdaS340S0000000_42.get$arr$(303));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initViews() {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDownloadDialog.initViews():void");
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    private final CoordinatorLayout findParentCoordinatorLayout(View view) {
        View view2 = null;
        if (view == null) {
            return null;
        }
        if (view instanceof CoordinatorLayout) {
            return (CoordinatorLayout) view;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            view2 = (View) parent;
        }
        return findParentCoordinatorLayout(view2);
    }

    public final void addShareMob(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        Bundle bundle = new Bundle();
        sharePackage.getExtras().putBundle("multi_share_panel_model", bundle);
        bundle.putString("enter_method", "download");
    }

    private final HashMap<String, Object> getDownloadParams(InterfaceC1094210eTI interfaceC1094210eTI) {
        String identifier;
        HashMap<String, Object> map = new HashMap<>();
        map.put("schema_type", 1);
        SharePackage sharePackage = this.sharePackage;
        if (sharePackage == null || (identifier = sharePackage.getIdentifier()) == null) {
            identifier = "";
        }
        map.put("object_id", identifier);
        map.put("enter_from", this.enterFrom);
        map.put("share_channel", interfaceC1094210eTI.key());
        map.put("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
        return map;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws JSONException {
        Bundle extras;
        String string;
        setContentView(R.layout.__res_0x7f0d3385);
        initViews();
        if (OutsideShareRecomIMExperiment.LIZ() > -1) {
            register();
            Aweme aweme = this.aweme;
            String str = this.enterFrom;
            SharePackage sharePackage = this.sharePackage;
            String str2 = "";
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString("panel_type", "")) != null) {
                str2 = string;
            }
            ShareDownloadExtensionsKt.LIZLLL(null, null, aweme, str, str2, "download", null);
        }
        C1093850eSi.LIZJ(this.schemaType, "download_share", this.enterFrom);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDownloadDialog$jumpToWechat$1", f = "BottomSheetDownloadDialog.kt", i = {0}, l = {358}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDownloadDialog$jumpToWechat$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = BottomSheetDownloadDialog.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDownloadDialog$jumpToWechat$1$1", f = "BottomSheetDownloadDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDownloadDialog$jumpToWechat$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ BottomSheetDownloadDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03681(BottomSheetDownloadDialog bottomSheetDownloadDialog, Continuation<? super C03681> continuation) {
                super(2, continuation);
                this.this$0 = bottomSheetDownloadDialog;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03681(this.this$0, continuation);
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
                    try {
                        ShareAppJumpUtils.LIZ(ShareManager.inst().getShareItem("weixin"), this.this$0.getContext(), TokenCert.Companion.with("bpea-ug_appjump_out_app_share_video"), false);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha.imp.ui.BottomSheetDownloadDialog$jumpToWechat$1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(th);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new C03681(BottomSheetDownloadDialog.this, null), 2, null);
            return Unit.INSTANCE;
        }
    }

    public final void clickWechatButton(InterfaceC1094210eTI interfaceC1094210eTI) {
        ShareAppJumpUtils.LIZ(ShareManager.inst().getShareItem(interfaceC1094210eTI.key()), getContext(), TokenCert.Companion.with("bpea-ug_appjump_out_app_share_video"), true);
        C1093850eSi.LIZ(this.schemaType, "download_share", this.enterFrom, interfaceC1094210eTI.key());
        HashMap<String, Object> shareParams = getDownloadParams(interfaceC1094210eTI);
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Object> entry : shareParams.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_share_after_download", jSONObject, "com.ss.android.ugc.aweme.shareplatform.monitor.ShareTeaMobHelper", "com.ss.android.ugc.aweme.shareplatform.monitor.ShareTeaMobHelper", "download", "(Ljava/util/Map;)V", "0");
        if (!OutsideShareRecomIMExperiment.LIZIZ()) {
            dismiss();
        }
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("share_video");
        mobClickObtain.setLabelName("download");
        mobClickObtain.setValue(C16EO.LIZIZ(this.aweme));
        Aweme aweme = this.aweme;
        String str = this.enterFrom;
        C1093580eSH.LIZIZ.LJFF().LIZJ();
        mobClickObtain.setJsonObject(C1085550eFK.LIZ(aweme, str, null, "list", false).build());
        MobClickHelper.onEvent(mobClickObtain);
        mobShareVideo(interfaceC1094210eTI.key(), "download");
    }

    private final void mobShareVideo(String str, String str2) {
        String aid;
        Bundle extras;
        ShareVideoEvent shareVideoEvent = new ShareVideoEvent();
        String str3 = this.enterFrom;
        shareVideoEvent.LIZJ = str3;
        shareVideoEvent.LJJJLL = str2;
        shareVideoEvent.LJJLIIIIJ = str3;
        C21629519e6.LJJJJLI(this.aweme);
        shareVideoEvent.LJJJZ = "download_then_share";
        shareVideoEvent.LJJJLIIL = str;
        shareVideoEvent.LJJJJIZL(this.aweme);
        shareVideoEvent.LJJL = 0;
        C562730LvQ c562730LvQ = C1994307ko.b;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c562730LvQ.getClass();
        shareVideoEvent.LJ("from_group_id", C562730LvQ.LIZ(context).getFromGroupId(), InterfaceC1992507kW.LIZ);
        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
        Context context2 = getContext();
        String str4 = this.enterFrom;
        Aweme aweme = this.aweme;
        String string = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(context2, str4, aid);
        c1067490dmC.getClass();
        shareVideoEvent.LJIJJ(C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ), new String[0]);
        SharePackage sharePackage = this.sharePackage;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString("panel_type");
        }
        if (StringUtilsKt.isNonNullOrEmpty(string)) {
            shareVideoEvent.LIZLLL("panel_type", string);
        }
        shareVideoEvent.post();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BottomSheetDownloadDialog(Context context, Aweme aweme, String enterFrom, C20728915xE galleryShareHelper, String scene, SharePackage sharePackage, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(galleryShareHelper, "galleryShareHelper");
        Intrinsics.checkNotNullParameter(scene, "scene");
        IPadCustomViewService iPadCustomViewServiceLIZIZ = PadCustomViewServiceImpl.LIZIZ();
        if (Intrinsics.areEqual(enterFrom, "chat_setting")) {
            i2 = R.style.__res_0x7f120aed;
        } else {
            i2 = R.style.__res_0x7f120aec;
        }
        super(context, iPadCustomViewServiceLIZIZ.LJIIIIZZ(i2, true));
        this.aweme = aweme;
        this.enterFrom = enterFrom;
        this.galleryShareHelper = galleryShareHelper;
        this.scene = scene;
        this.sharePackage = sharePackage;
        this.schemaType = i;
        this.buttonParam$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 569));
    }
}
