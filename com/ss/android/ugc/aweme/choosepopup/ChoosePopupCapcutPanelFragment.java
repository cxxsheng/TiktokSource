package com.ss.android.ugc.aweme.choosepopup;

import X.C0G0D;
import X.C1324980kTV;
import X.C1324990kTW;
import X.C1325630kUY;
import X.C1336010klI;
import X.C1336020klJ;
import X.C1336030klK;
import X.C1630040sPX;
import X.C2227308hI;
import X.C2252381Cz3;
import X.C240500pc;
import X.C433260Gs5;
import X.C433320GsB;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS115S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.UnderlineSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.data.AwemeModelManager;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.utils.TradeDouDurationManager;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.material.IFamiliarVideoCutService;
import com.ss.android.ugc.aweme.material.VideoCutDownloadStatusChangeEvent;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraCreationType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.functions.Functions;
import io.reactivex.rxkotlin.SubscribersKt;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS251S0300000_28;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class ChoosePopupCapcutPanelFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1336030klK Companion = new Object() { // from class: X.0klK
    };
    public TextView cancelDownloadText;
    public Drawable capcutItemBackground;
    public ViewGroup capcutItemMainTitleRoot;
    public Drawable capcutItemProgressBar;
    public TextView capcutItemTitle;
    public String capcutTitle;
    public boolean clickMobReported;
    public TextView complianceTextView;
    public boolean downloadActive;
    public C1336010klI downloadCompliance;
    public String downloadTitle;
    public String enterMethod;
    public CapcutPanelConfig panelConfig;
    public String shootEnterMethod;
    public MaterialStruct templateMaterial;
    public String trendsId;
    public boolean videoCutDownloadPause;
    public int videoCutDownloadProgress;
    public final Map<String, String> mobParam = new LinkedHashMap();
    public final IFamiliarVideoCutService familiarVideoCutService = FamiliarVideoCutServiceImpl.LJIJJ();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/choosepopup/ChoosePopupCapcutPanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChoosePopupCapcutPanelFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f120294;
    }

    public final CapcutPanelConfig getPanelConfig() {
        return this.panelConfig;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        updateDownloadState();
    }

    private final String getCapcutLink() {
        if (isFromTrends()) {
            String str = C240500pc.LIZ;
            return C240500pc.LIZ;
        }
        return "https://z.editorjianying.com/pC3K";
    }

    private final void dismissCancelDownloadButton() {
        TextView textView = this.cancelDownloadText;
        if (textView != null) {
            textView.setVisibility(8);
        }
        IFamiliarVideoCutService iFamiliarVideoCutService = this.familiarVideoCutService;
        if (iFamiliarVideoCutService != null) {
            iFamiliarVideoCutService.LIZIZ();
        }
    }

    private final boolean isCapcutInstalled() {
        IFamiliarVideoCutService iFamiliarVideoCutService = this.familiarVideoCutService;
        if (iFamiliarVideoCutService == null || !iFamiliarVideoCutService.LJIILJJIL(AppContextManager.INSTANCE.getApplicationContext())) {
            return false;
        }
        return true;
    }

    private final boolean isFromTrends() {
        if (!Intrinsics.areEqual(this.enterMethod, "trends_jianying_mv_try") && !Intrinsics.areEqual(this.enterMethod, "click_trends_publish") && !Intrinsics.areEqual(this.enterMethod, "trends_feed") && !Intrinsics.areEqual(this.enterMethod, "trends_page")) {
            return false;
        }
        return true;
    }

    private final void setCapcutAvailableState() {
        ViewGroup viewGroup = this.capcutItemMainTitleRoot;
        if (viewGroup != null) {
            viewGroup.setBackground(null);
        }
        TextView textView = this.capcutItemTitle;
        if (textView != null) {
            textView.setText(this.capcutTitle);
        }
        TextView textView2 = this.cancelDownloadText;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.complianceTextView;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        setDownloadProgress(100);
        dismissCancelDownloadButton();
    }

    private final void showCancelDownloadButton() {
        IFamiliarVideoCutService iFamiliarVideoCutService = this.familiarVideoCutService;
        if (iFamiliarVideoCutService != null && iFamiliarVideoCutService.LIZJ()) {
            TextView textView = this.cancelDownloadText;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.cancelDownloadText;
            if (textView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 1550));
            }
        }
    }

    private final void getDownloadComplianceFallback() {
        Single<C433260Gs5> videoCutComplianceInfoObservable;
        Single<C433260Gs5> singleSubscribeOn;
        Single<C433260Gs5> singleObserveOn;
        Consumer<? super C433260Gs5> aConsumerS115S0100000_28;
        CapcutApi.LIZ.getClass();
        CapcutApi capcutApi = C1336020klJ.LIZIZ;
        if (capcutApi != null && (videoCutComplianceInfoObservable = capcutApi.getVideoCutComplianceInfoObservable("douyin_dl_lv2_tr")) != null && (singleSubscribeOn = videoCutComplianceInfoObservable.subscribeOn(Schedulers.io())) != null && (singleObserveOn = singleSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(this, 119);
            if (aLambdaS893S0100000_9 == SubscribersKt.LIZ) {
                aConsumerS115S0100000_28 = Functions.LIZLLL;
                Intrinsics.checkExpressionValueIsNotNull(aConsumerS115S0100000_28, "Functions.emptyConsumer()");
            } else {
                aConsumerS115S0100000_28 = new AConsumerS115S0100000_28((Function1) aLambdaS893S0100000_9, 144);
            }
            C1630040sPX c1630040sPX = Functions.LJFF;
            Intrinsics.checkExpressionValueIsNotNull(c1630040sPX, "Functions.ON_ERROR_MISSING");
            Intrinsics.checkExpressionValueIsNotNull(singleObserveOn.subscribe(aConsumerS115S0100000_28, c1630040sPX), "subscribe(onSuccess.asCo…rror.asOnErrorConsumer())");
        }
    }

    private final void updateDownloadState() {
        if (isCapcutInstalled()) {
            setCapcutAvailableState();
            return;
        }
        int i = this.videoCutDownloadProgress;
        if (i <= 0) {
            if (!this.downloadActive) {
                TextView textView = this.cancelDownloadText;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                TextView textView2 = this.capcutItemTitle;
                if (textView2 != null) {
                    textView2.setText(this.downloadTitle);
                }
                setDownloadProgress(0);
                dismissCancelDownloadButton();
                return;
            }
        } else if (i >= 100) {
            setCapcutAvailableState();
            return;
        }
        TextView textView3 = this.cancelDownloadText;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        if (this.videoCutDownloadPause) {
            TextView textView4 = this.capcutItemTitle;
            if (textView4 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("继续下载 ");
                sb.append(this.videoCutDownloadProgress);
                sb.append('%');
                textView4.setText(StringBuilderCache.release(sb));
            }
        } else {
            TextView textView5 = this.capcutItemTitle;
            if (textView5 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("下载中 ");
                sb2.append(this.videoCutDownloadProgress);
                sb2.append('%');
                textView5.setText(StringBuilderCache.release(sb2));
            }
            IFamiliarVideoCutService iFamiliarVideoCutService = this.familiarVideoCutService;
            if (iFamiliarVideoCutService != null) {
                iFamiliarVideoCutService.LIZIZ();
            }
        }
        setDownloadProgress(this.videoCutDownloadProgress);
        showCancelDownloadButton();
    }

    public final void onCapcutClicked() {
        Long longOrNull;
        String strLIZJ;
        FragmentActivity activity;
        String strLJIIIZ;
        FragmentActivity activity2;
        String strLJFF;
        MaterialStruct materialStruct = this.templateMaterial;
        if (materialStruct != null && (strLJFF = materialStruct.LJFF()) != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJFF);
        } else {
            longOrNull = null;
        }
        if (isCapcutInstalled()) {
            IFamiliarVideoCutService iFamiliarVideoCutService = this.familiarVideoCutService;
            if (iFamiliarVideoCutService != null) {
                iFamiliarVideoCutService.LJIIL(createJumpToLvRequest(longOrNull));
            }
            MaterialStruct materialStruct2 = this.templateMaterial;
            String str = this.shootEnterMethod;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            mobCapcutShoot(materialStruct2, str, string);
            dismiss();
            return;
        }
        if (this.downloadActive) {
            IFamiliarVideoCutService iFamiliarVideoCutService2 = this.familiarVideoCutService;
            if (iFamiliarVideoCutService2 == null || (activity2 = getActivity()) == null) {
                return;
            }
            iFamiliarVideoCutService2.LJIJ(activity2);
            return;
        }
        MaterialStruct materialStruct3 = this.templateMaterial;
        if (materialStruct3 != null) {
            strLIZJ = materialStruct3.LIZJ();
        } else {
            strLIZJ = null;
        }
        IFamiliarVideoCutService iFamiliarVideoCutService3 = this.familiarVideoCutService;
        if (iFamiliarVideoCutService3 != null) {
            MaterialStruct materialStruct4 = this.templateMaterial;
            if (materialStruct4 != null) {
                strLJIIIZ = materialStruct4.LJIIIZ();
            } else {
                strLJIIIZ = null;
            }
            iFamiliarVideoCutService3.LJII(new C1324990kTW(longOrNull, null, null, null, null, strLIZJ, strLJIIIZ, createJumpToLvRequest(longOrNull), 28));
        }
        IFamiliarVideoCutService iFamiliarVideoCutService4 = this.familiarVideoCutService;
        if (iFamiliarVideoCutService4 == null || (activity = getActivity()) == null) {
            return;
        }
        iFamiliarVideoCutService4.LJIILIIL(activity, getVideoCutDownloadUrl(strLIZJ, TradeDouDurationManager.LIZ), null);
    }

    public final void setPanelConfig(CapcutPanelConfig capcutPanelConfig) {
        this.panelConfig = capcutPanelConfig;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String enterMethod;
        super.onCreate(bundle);
        if (bundle != null && this.panelConfig == null) {
            dismiss();
        }
        EventBusWrapper.register(this);
        CapcutPanelConfig capcutPanelConfig = this.panelConfig;
        if (capcutPanelConfig != null) {
            enterMethod = capcutPanelConfig.getEnterMethod();
        } else {
            enterMethod = null;
        }
        this.enterMethod = enterMethod;
    }

    private final void setDownloadProgress(int i) {
        ViewGroup viewGroup;
        Drawable drawable = this.capcutItemProgressBar;
        if (drawable != null) {
            drawable.setLevel(i * 100);
        }
        if (i < 100) {
            ViewGroup viewGroup2 = this.capcutItemMainTitleRoot;
            if ((viewGroup2 == null || viewGroup2.getBackground() == null) && (viewGroup = this.capcutItemMainTitleRoot) != null) {
                viewGroup.setBackground(this.capcutItemBackground);
            }
        }
    }

    public final void setDownloadCompliance(C1336010klI c1336010klI) {
        int i;
        this.downloadCompliance = c1336010klI;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1336010klI.LIZJ());
        sb.append(' ');
        sb.append(c1336010klI.LJ());
        spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
        appendLink(spannableStringBuilder, c1336010klI.LIZLLL());
        appendLink(spannableStringBuilder, c1336010klI.LJFF());
        appendLink(spannableStringBuilder, c1336010klI.LIZIZ());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("\n开发者：");
        sb2.append(c1336010klI.LIZ());
        spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
        SpannedString spannedString = new SpannedString(spannableStringBuilder);
        TextView textView = this.complianceTextView;
        if (textView != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(spannedString);
            if (!isCapcutInstalled()) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.choosepopup.ChoosePopupCapcutPanelFragment$jumpItem$1", f = "ChoosePopupCapcutPanelFragment.kt", i = {}, l = {688, 623}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.choosepopup.ChoosePopupCapcutPanelFragment$jumpItem$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ String $schema;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$schema = str;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$schema, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
            /*
                r8 = this;
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r8.label
                r5 = 2
                r4 = 0
                r6 = 1
                if (r0 == 0) goto L20
                if (r0 == r6) goto L47
                if (r0 != r5) goto L99
                kotlin.ResultKt.throwOnFailure(r9)
            L12:
                android.content.Context r1 = r8.$context
                java.lang.String r0 = r8.$schema
                com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r1, r0)
                r0.open()
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L20:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.String r0 = r8.$schema
                boolean r0 = com.ss.android.ugc.aweme.trends.utils.TrendsDetailUtils.LJI(r0)
                if (r0 == 0) goto L12
                com.ss.android.ugc.aweme.services.IExternalService$Companion r1 = com.ss.android.ugc.aweme.services.IExternalService.Companion
                r0 = 0
                com.ss.android.ugc.aweme.framework.services.dyext.AsyncService r2 = r1.asyncSpi(r0)
                android.content.Context r0 = r8.$context
                r2.withDialog(r0)
                kotlin.jvm.internal.ALambdaS893S0100000_9 r1 = new kotlin.jvm.internal.ALambdaS893S0100000_9
                r0 = 121(0x79, float:1.7E-43)
                r1.<init>(r2, r0)
                r8.label = r6
                java.lang.Object r6 = com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt.LJIILJJIL(r8, r1)
                if (r6 != r3) goto L50
                return r3
            L47:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlin.Result r9 = (kotlin.Result) r9
                java.lang.Object r6 = r9.m1875unboximpl()
            L50:
                java.lang.Throwable r7 = kotlin.Result.m1869exceptionOrNullimpl(r6)
                if (r7 == 0) goto L83
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "AsyncService "
                r1.append(r0)
                java.lang.Class<com.ss.android.ugc.aweme.services.IExternalService> r0 = com.ss.android.ugc.aweme.services.IExternalService.class
                kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                java.lang.String r0 = r0.getQualifiedName()
                r1.append(r0)
                java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.bytedance.ies.ugc.aweme.category.utils.LogLevel r0 = com.bytedance.ies.ugc.aweme.category.utils.LogLevel.VERBOSE
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "CategoryServices: "
                r1.<init>(r0)
                r1.append(r2)
                java.lang.String r0 = r1.toString()
                com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r7, r0)
            L83:
                boolean r0 = kotlin.Result.m1872isFailureimpl(r6)
                if (r0 != 0) goto L8a
                r4 = r6
            L8a:
                com.ss.android.ugc.aweme.services.IExternalService r4 = (com.ss.android.ugc.aweme.services.IExternalService) r4
                if (r4 == 0) goto L12
                r8.label = r5
                java.lang.String r0 = "ChoosePopupCapcutPanel"
                java.lang.Object r0 = com.bytedance.ies.ugc.aweme.category.utils.ServiceUtilsKt.LIZ(r4, r0, r8)
                if (r0 != r3) goto L12
                return r3
            L99:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.choosepopup.ChoosePopupCapcutPanelFragment.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final C1324980kTV createJumpToLvRequest(Long l) {
        String str;
        Serializable serializableExtra;
        FeedParam feedParam;
        String serverJumpLvSchema;
        String stringExtra;
        Intent intent;
        String stringExtra2;
        Intent intent2;
        Intent intent3;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "aweme";
        }
        String str2 = (String) callScope.getCallResult().value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append('_');
        if (isFromTrends()) {
            str = "trends_page";
        } else {
            str = "music_detail";
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        FragmentActivity activity = getActivity();
        String string = null;
        if (activity != null && (intent3 = activity.getIntent()) != null) {
            serializableExtra = intent3.getSerializableExtra("key_detail_feed_param");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof FeedParam) {
            feedParam = (FeedParam) serializableExtra;
        } else {
            feedParam = null;
        }
        String str3 = "";
        if (feedParam == null || (serverJumpLvSchema = feedParam.getServerJumpLvSchema()) == null) {
            serverJumpLvSchema = "";
        }
        FragmentActivity activity2 = getActivity();
        if (l != null) {
            string = l.toString();
        }
        Pair[] pairArr = new Pair[2];
        FragmentActivity activity3 = getActivity();
        if (activity3 == null || (intent2 = activity3.getIntent()) == null || (stringExtra = intent2.getStringExtra("from_entrance")) == null) {
            stringExtra = "";
        }
        pairArr[0] = TuplesKt.to("from_entrance", stringExtra);
        FragmentActivity activity4 = getActivity();
        if (activity4 != null && (intent = activity4.getIntent()) != null && (stringExtra2 = intent.getStringExtra("diversion_enter_from")) != null) {
            str3 = stringExtra2;
        }
        pairArr[1] = TuplesKt.to("diversion_enter_from", str3);
        return new C1324980kTV(serverJumpLvSchema, activity2, string, null, null, "single_song", strRelease, null, MapsKt__MapsKt.mapOf(pairArr), this.trendsId, this.shootEnterMethod);
    }

    private final void initView(View view) throws Throwable {
        Map<String, String> params;
        List<ItemConfig> items;
        List listFilterNotNull;
        CapcutPanelConfig capcutPanelConfig = this.panelConfig;
        if (capcutPanelConfig == null) {
            return;
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"trends_id", "trends_name", "trends_type", "music_id", "ugid"});
        EventConfig showEvent = capcutPanelConfig.getShowEvent();
        KeyEvent.Callback callback = null;
        if (showEvent != null) {
            params = showEvent.getParams();
        } else {
            params = null;
        }
        CommonUtilsKt.LJ(listListOf, params, this.mobParam, null);
        EventConfig showEvent2 = capcutPanelConfig.getShowEvent();
        if (showEvent2 != null) {
            showEvent2.mob$follow_shot_impl_release();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_cancel);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i = 0;
        if (textView != null) {
            String cancelText = capcutPanelConfig.getCancelText();
            if (cancelText != null && !StringsKt__StringsKt.isBlank(cancelText)) {
                textView.setText(cancelText);
            }
            ViewExtensionFunctionsKt.onDebounceClick(500L, textView, new ALambdaS912S0100000_28(this, 46));
        }
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mf__res_0x7f0a5428);
        if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LinearLayout) {
            callback = callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        ViewGroup viewGroup = (ViewGroup) callback;
        if (viewGroup != null && (items = capcutPanelConfig.getItems()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(items)) != null) {
            for (Object obj : listFilterNotNull) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                initItemList((ItemConfig) obj, capcutPanelConfig, viewGroup, i);
                i = i2;
            }
        }
    }

    @Subscribe
    public final void onVideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent event) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(event, "event");
        if (isDetached()) {
            return;
        }
        switch (C1325630kUY.LIZ[event.LIZ.ordinal()]) {
            case 1:
                this.videoCutDownloadProgress = 0;
                this.downloadActive = false;
                updateDownloadState();
                if (!this.downloadActive || (activity = getActivity()) == null) {
                    return;
                }
                mobShowTransferInstallStatus(activity, "download_cancel");
                return;
            case 2:
                this.videoCutDownloadPause = false;
                this.downloadActive = true;
                updateDownloadState();
                FragmentActivity activity2 = getActivity();
                if (activity2 == null) {
                    return;
                }
                mobShowTransferInstallStatus(activity2, "download_start");
                return;
            case 3:
                int i = event.LIZJ;
                this.videoCutDownloadPause = false;
                this.videoCutDownloadProgress = i;
                this.downloadActive = true;
                updateDownloadState();
                return;
            case 4:
                int i2 = event.LIZJ;
                this.videoCutDownloadPause = true;
                this.videoCutDownloadProgress = i2;
                this.downloadActive = true;
                updateDownloadState();
                FragmentActivity activity3 = getActivity();
                if (activity3 == null) {
                    return;
                }
                mobShowTransferInstallStatus(activity3, "download_suspend");
                return;
            case 5:
                this.downloadActive = false;
                updateDownloadState();
                return;
            case 6:
                this.videoCutDownloadPause = false;
                this.downloadActive = false;
                updateDownloadState();
                return;
            case 7:
                this.videoCutDownloadPause = false;
                this.downloadActive = false;
                this.videoCutDownloadProgress = event.LIZJ;
                updateDownloadState();
                FragmentActivity activity4 = getActivity();
                if (activity4 == null) {
                    return;
                }
                mobShowTransferInstallStatus(activity4, "download_finish");
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    private final /* synthetic */ <T> T getExtraData(ItemConfig itemConfig, String str) {
        T t2;
        Map<String, Object> handlerData = itemConfig.getHandlerData();
        if (handlerData != null && (t2 = (T) handlerData.get(str)) != null) {
            Intrinsics.reifiedOperationMarker(2, "T");
            return t2;
        }
        return null;
    }

    private final void appendLink(SpannableStringBuilder spannableStringBuilder, final C433320GsB c433320GsB) {
        if (c433320GsB == null) {
            return;
        }
        spannableStringBuilder.append(" ");
        int i = 0;
        Object[] objArr = {new UnderlineSpan(), new ClickableSpan() { // from class: X.0GsA
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setUnderlineText(true);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                SmartRouter.buildRoute(this.a.getContext(), c433320GsB.LIZ()).open();
            }
        }};
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c433320GsB.LIZIZ());
        do {
            spannableStringBuilder.setSpan(objArr[i], length, spannableStringBuilder.length(), 17);
            i++;
        } while (i < 2);
    }

    private final boolean checkShouldEnterSocialCamera(CapcutPanelConfig capcutPanelConfig, ItemConfig itemConfig) {
        ISocialCameraFollowShootService.EnterFrom enterFrom;
        String enterMethod = capcutPanelConfig.getEnterMethod();
        if (Intrinsics.areEqual(enterMethod, "trends_page")) {
            enterFrom = ISocialCameraFollowShootService.EnterFrom.TRENDS_DETAIL;
        } else if (Intrinsics.areEqual(enterMethod, "trends_feed")) {
            enterFrom = ISocialCameraFollowShootService.EnterFrom.TRENDS_DETAIL_FEED;
        } else {
            return false;
        }
        return C2252381Cz3.LIZIZ.LJ().LIZ(capcutPanelConfig.getSourceAwemeId(), itemConfig.getSchema(), enterFrom);
    }

    private final void initIcon(View view, ItemConfig itemConfig) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_icon);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof SmartImageView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (smartImageView == null) {
            return;
        }
        Integer iconRes = itemConfig.getIconRes();
        if (iconRes != null) {
            int iIntValue = iconRes.intValue();
            ViewExtensionsKt.LJIIIIZZ(smartImageView);
            smartImageView.setActualImageResource(iIntValue);
            return;
        }
        UrlModel icon = itemConfig.getIcon();
        if (icon != null) {
            ViewExtensionsKt.LJIIIIZZ(smartImageView);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(icon));
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f08202a);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.String] */
    private final String getVideoCutDownloadUrl(String str, String str2) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = getCapcutLink();
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "https://ugapk.com/VkP9";
        }
        String str3 = (String) callScope.getCallResult().value;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            str = str3;
        }
        String string = Uri.parse(str).buildUpon().appendQueryParameter("did", DeviceidManager.INSTANCE.tryGetDeviceId()).appendQueryParameter("item_id", str2).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void mobShowTransferInstallStatus(Context context, String str) {
        long jLongValue;
        String uid;
        User userLIZ;
        String strLJFF;
        Long longOrNull;
        IFamiliarVideoCutService iFamiliarVideoCutService = this.familiarVideoCutService;
        if (iFamiliarVideoCutService != null) {
            boolean z = true;
            if (!iFamiliarVideoCutService.LJIILJJIL(context)) {
                z = false;
            }
            int i = ObjectExtKt.toInt(z);
            MaterialStruct materialStruct = this.templateMaterial;
            if (materialStruct != null && (strLJFF = materialStruct.LJFF()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJFF)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            MaterialStruct materialStruct2 = this.templateMaterial;
            if (materialStruct2 == null || (userLIZ = materialStruct2.LIZ()) == null || (uid = userLIZ.getUid()) == null) {
                uid = "";
            }
            iFamiliarVideoCutService.LJIILL(str, i, 1, jLongValue, uid, "", "anchor", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initCapcutItem(android.view.ViewGroup r10, com.ss.android.ugc.aweme.choosepopup.ItemConfig r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.choosepopup.ChoosePopupCapcutPanelFragment.initCapcutItem(android.view.ViewGroup, com.ss.android.ugc.aweme.choosepopup.ItemConfig):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.panelConfig == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1213, viewGroup, false);
    }

    public final void jumpItem(Activity activity, CapcutPanelConfig capcutPanelConfig, ItemConfig itemConfig) {
        Boolean boolInvoke;
        String schema;
        Function0<Boolean> action = itemConfig.getAction();
        if (action != null) {
            boolInvoke = action.invoke();
        } else {
            boolInvoke = null;
        }
        if (!C0G0D.LIZLLL(boolInvoke) && (schema = itemConfig.getSchema()) != null && !StringsKt__StringsKt.isBlank(schema)) {
            if (C0G0D.LIZLLL(itemConfig.isNormalShot()) && TrendsDetailUtils.LJI(schema) && checkShouldEnterSocialCamera(capcutPanelConfig, itemConfig)) {
                C2252381Cz3.LIZIZ.LIZLLL().LJI(activity, schema, new SocialCameraConfig(SocialCameraCreationType.FOLLOW_SHOOT, SocialCameraFeatureType.FOLLOW_SHOOT, SocialCameraFlowType.FOLLOW_SHOOT));
                return;
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(schema, activity, null);
            KProperty<Object>[] kPropertyArr = CoroutinesUtilsKt.LIZ;
            CoroutinesUtilsKt.LJIIIZ(null, anonymousClass1);
        }
    }

    public final void mobCapcutShoot(MaterialStruct materialStruct, String str, String creationId) {
        IAVMonitorService iAVMonitorServiceMonitorService;
        IAVMobService iAVMobServiceProvideMobService;
        String strLJFF;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (iAVMonitorServiceMonitorService = iExternalService.monitorService()) != null && (iAVMobServiceProvideMobService = iAVMonitorServiceMonitorService.provideMobService()) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("shoot_way", "single_song");
            if (materialStruct != null) {
                strLJFF = materialStruct.LJFF();
            } else {
                strLJFF = null;
            }
            eventMapBuilderNewBuilder.appendParam("jianying_mv_id", strLJFF);
            eventMapBuilderNewBuilder.appendParam("enter_method", str);
            eventMapBuilderNewBuilder.appendParam("creation_id", creationId);
            eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
            AwemeModelManager.LIZ.getClass();
            eventMapBuilderNewBuilder.appendParam("last_group_id", AwemeModelManager.LIZ().LIZ);
            eventMapBuilderNewBuilder.appendParam(this.mobParam);
            iAVMobServiceProvideMobService.onEventV3("shoot", eventMapBuilderNewBuilder.builder());
        }
    }

    private final void initShootItem(ViewGroup viewGroup, ItemConfig itemConfig, CapcutPanelConfig capcutPanelConfig) throws Throwable {
        Object objOpt;
        JSONObject jSONObject;
        Object objOpt2;
        String str;
        String str2;
        Map<String, String> params;
        Object objOpt3;
        JSONObject jSONObject2;
        Object objOpt4;
        String str3;
        String str4;
        Map<String, String> params2;
        Uri uri;
        String queryParameter;
        JSONObject jSONObjectLJJIIJZLJL;
        Uri uri2;
        String queryParameter2;
        JSONObject jSONObjectLJJIIJZLJL2;
        View viewLJFF = ViewUtilsKt.LJFF(R.layout.__res_0x7f0d1216, viewGroup, false);
        viewGroup.addView(viewLJFF);
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewLJFF, new ALambdaS251S0300000_28(itemConfig, this, capcutPanelConfig, 3));
        String schema = itemConfig.getSchema();
        View view = null;
        if (schema != null && (uri2 = Uri.parse(schema)) != null && (queryParameter2 = uri2.getQueryParameter("config")) != null && (jSONObjectLJJIIJZLJL2 = CommonUtilsKt.LJJIIJZLJL(queryParameter2)) != null) {
            objOpt = jSONObjectLJJIIJZLJL2.opt("biz_data");
        } else {
            objOpt = null;
        }
        if (objOpt instanceof JSONObject) {
            jSONObject = (JSONObject) objOpt;
        } else {
            jSONObject = null;
        }
        if (jSONObject != null) {
            objOpt2 = jSONObject.opt("shoot_enter_method");
        } else {
            objOpt2 = null;
        }
        if (objOpt2 instanceof String) {
            str = (String) objOpt2;
        } else {
            str = null;
        }
        this.shootEnterMethod = str;
        if (str == null || str.length() == 0) {
            EventConfig clickEvent = itemConfig.getClickEvent();
            if (clickEvent != null && (params = clickEvent.getParams()) != null) {
                str2 = params.get("shoot_enter_method");
            } else {
                str2 = null;
            }
            if (!(str2 instanceof String)) {
                str2 = null;
            }
            this.shootEnterMethod = str2;
        }
        String schema2 = itemConfig.getSchema();
        if (schema2 != null && (uri = Uri.parse(schema2)) != null && (queryParameter = uri.getQueryParameter("config")) != null && (jSONObjectLJJIIJZLJL = CommonUtilsKt.LJJIIJZLJL(queryParameter)) != null) {
            objOpt3 = jSONObjectLJJIIJZLJL.opt("biz_data");
        } else {
            objOpt3 = null;
        }
        if (objOpt3 instanceof JSONObject) {
            jSONObject2 = (JSONObject) objOpt3;
        } else {
            jSONObject2 = null;
        }
        if (jSONObject2 != null) {
            objOpt4 = jSONObject2.opt("trends_id");
        } else {
            objOpt4 = null;
        }
        if (objOpt4 instanceof String) {
            str3 = (String) objOpt4;
        } else {
            str3 = null;
        }
        this.trendsId = str3;
        if (str3 == null || str3.length() == 0) {
            EventConfig clickEvent2 = itemConfig.getClickEvent();
            if (clickEvent2 != null && (params2 = clickEvent2.getParams()) != null) {
                str4 = params2.get("trends_id");
            } else {
                str4 = null;
            }
            if (!(str4 instanceof String)) {
                str4 = null;
            }
            this.trendsId = str4;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJFF, R.id.tv_title);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (textView != null) {
            textView.setText(itemConfig.getTitle());
        }
        String subtitle = itemConfig.getSubtitle();
        if (subtitle != null && !StringsKt__StringsKt.isBlank(subtitle)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJFF, R.id.tv_subtitle);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof TextView) {
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            }
            TextView textView2 = (TextView) view;
            if (textView2 != null) {
                ViewExtensionsKt.LJIIIIZZ(textView2);
                textView2.setText(subtitle);
            }
        }
        initIcon(viewLJFF, itemConfig);
    }

    private final void initItemList(ItemConfig itemConfig, CapcutPanelConfig capcutPanelConfig, ViewGroup viewGroup, int i) throws Throwable {
        if (i != 0) {
            ViewUtilsKt.LJFF(R.layout.__res_0x7f0d1214, viewGroup, true);
        }
        if (Intrinsics.areEqual(itemConfig.getHandlerName(), "video_cut")) {
            initCapcutItem(viewGroup, itemConfig);
        } else {
            initShootItem(viewGroup, itemConfig, capcutPanelConfig);
        }
    }
}
