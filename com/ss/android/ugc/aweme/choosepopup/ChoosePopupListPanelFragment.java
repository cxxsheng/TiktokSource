package com.ss.android.ugc.aweme.choosepopup;

import X.C0G0D;
import X.C1335990klG;
import X.C1336000klH;
import X.C2227308hI;
import X.C2252381Cz3;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraCreationType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS251S0300000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes22.dex */
public final class ChoosePopupListPanelFragment extends BottomSheetDialogFragment implements SceneInterface {
    public C1336000klH config;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/choosepopup/ChoosePopupListPanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChoosePopupListPanelFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f120294;
    }

    public final C1336000klH getConfig$follow_shot_impl_release() {
        return this.config;
    }

    public final void setConfig$follow_shot_impl_release(C1336000klH c1336000klH) {
        this.config = c1336000klH;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null && this.config == null) {
            dismiss();
        }
    }

    private final void initView(View view) throws Throwable {
        List<C1335990klG> listLIZJ;
        List listFilterNotNull;
        C1336000klH c1336000klH = this.config;
        if (c1336000klH == null) {
            return;
        }
        EventConfig eventConfigLIZLLL = c1336000klH.LIZLLL();
        if (eventConfigLIZLLL != null) {
            eventConfigLIZLLL.mob$follow_shot_impl_release();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_cancel);
        KeyEvent.Callback callback = null;
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String strLIZ = c1336000klH.LIZ();
        int i = 0;
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            if (textView != null) {
                textView.setText(strLIZ);
                ViewExtensionFunctionsKt.onDebounceClick(500L, textView, new ALambdaS912S0100000_28(this, 47));
            }
        } else if (textView != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, textView, new ALambdaS912S0100000_28(this, 47));
        }
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mf__res_0x7f0a5428);
        if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LinearLayout) {
            callback = callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        ViewGroup viewGroup = (ViewGroup) callback;
        if (viewGroup != null && (listLIZJ = c1336000klH.LIZJ()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLIZJ)) != null) {
            for (Object obj : listFilterNotNull) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                initItem((C1335990klG) obj, c1336000klH, viewGroup, i);
                i = i2;
            }
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.choosepopup.ChoosePopupListPanelFragment$jumpItem$1", f = "ChoosePopupListPanelProvider.kt", i = {}, l = {321, 298}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.choosepopup.ChoosePopupListPanelFragment$jumpItem$1, reason: invalid class name */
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
                r0 = 123(0x7b, float:1.72E-43)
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
                java.lang.String r0 = "ChoosePopupListPanel"
                java.lang.Object r0 = com.bytedance.ies.ugc.aweme.category.utils.ServiceUtilsKt.LIZ(r4, r0, r8)
                if (r0 != r3) goto L12
                return r3
            L99:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.choosepopup.ChoosePopupListPanelFragment.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    private final boolean checkShouldEnterSocialCamera(C1336000klH c1336000klH, C1335990klG c1335990klG) {
        ISocialCameraFollowShootService.EnterFrom enterFrom;
        String strLIZIZ = c1336000klH.LIZIZ();
        if (Intrinsics.areEqual(strLIZIZ, "trends_page")) {
            enterFrom = ISocialCameraFollowShootService.EnterFrom.TRENDS_DETAIL;
        } else if (Intrinsics.areEqual(strLIZIZ, "trends_feed")) {
            enterFrom = ISocialCameraFollowShootService.EnterFrom.TRENDS_DETAIL_FEED;
        } else {
            return false;
        }
        return C2252381Cz3.LIZIZ.LJ().LIZ(c1336000klH.LJ(), c1335990klG.LIZJ(), enterFrom);
    }

    private final void initIcon(View view, C1335990klG c1335990klG) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_icon);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof SmartImageView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (smartImageView == null) {
            return;
        }
        Integer num = c1335990klG.LJII;
        if (num != null) {
            int iIntValue = num.intValue();
            ViewExtensionsKt.LJIIIIZZ(smartImageView);
            smartImageView.setActualImageResource(iIntValue);
            return;
        }
        UrlModel urlModelLIZIZ = c1335990klG.LIZIZ();
        if (urlModelLIZIZ != null) {
            ViewExtensionsKt.LJIIIIZZ(smartImageView);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLIZIZ));
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f08202a);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.config == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1213, viewGroup, false);
    }

    public final void jumpItem(Activity activity, C1336000klH c1336000klH, C1335990klG c1335990klG) {
        Boolean boolInvoke;
        String strLIZJ;
        Function0<Boolean> function0 = c1335990klG.LJIIIIZZ;
        if (function0 != null) {
            boolInvoke = function0.invoke();
        } else {
            boolInvoke = null;
        }
        if (!C0G0D.LIZLLL(boolInvoke) && (strLIZJ = c1335990klG.LIZJ()) != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
            if (C0G0D.LIZLLL(c1335990klG.LJFF()) && TrendsDetailUtils.LJI(strLIZJ) && checkShouldEnterSocialCamera(c1336000klH, c1335990klG)) {
                C2252381Cz3.LIZIZ.LIZLLL().LJI(activity, strLIZJ, new SocialCameraConfig(SocialCameraCreationType.FOLLOW_SHOOT, SocialCameraFeatureType.FOLLOW_SHOOT, SocialCameraFlowType.FOLLOW_SHOOT));
                return;
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(strLIZJ, activity, null);
            KProperty<Object>[] kPropertyArr = CoroutinesUtilsKt.LIZ;
            CoroutinesUtilsKt.LJIIIZ(null, anonymousClass1);
        }
    }

    private final void initItem(C1335990klG c1335990klG, C1336000klH c1336000klH, ViewGroup viewGroup, int i) throws Throwable {
        if (i != 0) {
            ViewUtilsKt.LJFF(R.layout.__res_0x7f0d1214, viewGroup, true);
        }
        View viewLJFF = ViewUtilsKt.LJFF(R.layout.__res_0x7f0d1216, viewGroup, false);
        viewGroup.addView(viewLJFF);
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewLJFF, new ALambdaS251S0300000_28(c1335990klG, this, c1336000klH, 4));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJFF, R.id.tv_title);
        View view = null;
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (textView != null) {
            textView.setText(c1335990klG.LJ());
        }
        String strLIZLLL = c1335990klG.LIZLLL();
        if (strLIZLLL != null && !StringsKt__StringsKt.isBlank(strLIZLLL)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJFF, R.id.tv_subtitle);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof TextView) {
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            }
            TextView textView2 = (TextView) view;
            if (textView2 != null) {
                ViewExtensionsKt.LJIIIIZZ(textView2);
                textView2.setText(strLIZLLL);
            }
        }
        initIcon(viewLJFF, c1335990klG);
    }
}
