package kotlin.jvm.internal;

import X.C1790750wak;
import X.C1807300x1R;
import X.C2254751D6w;
import X.C484490IsW;
import X.C968660bCn;
import X.InterfaceC1790950wb4;
import X.InterfaceC19806212Un;
import X.InterfaceC19806512Uq;
import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.share.BdpShareBaseInfo;
import com.byted.mgl.merge.service.api.share.BdpShareCallback;
import com.bytedance.alligator.tools.now.camera.shoot.permission.SystemPermissionComponent;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.autotest.BdpAutoTestService;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocation;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.living.img.GLiveMsgDrawable;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.minigame.merge.miniapp.business.ad.VideoAdInterceptor;
import com.ss.android.ugc.aweme.miniapp.utils.DataConvertUtils;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.share.BdpShareServiceImpl;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameRouterDepend;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;
import com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenPlatformGetLocationMethod;
import com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine;
import com.tt.miniapp.map.LocationCore;
import com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager;
import com.tt.miniapp.permission.contextservice.manager.PhoneNumberOptimizeAB;
import com.tt.miniapp.permission.ui.BaseAuthView;
import com.tt.miniapp.permission.ui.FacialVerifyAuthView;
import com.tt.miniapp.permission.ui.IdentityInfoAuthView;
import com.tt.miniapp.permission.ui.MultipleAuthView;
import com.tt.miniapp.permission.ui.NormalAuthView;
import com.tt.miniapp.permission.ui.PhoneNumberAuthView;
import com.tt.miniapp.permission.ui.PhoneNumberAuthViewV2;
import com.tt.miniapp.permission.ui.SubscribeMsgLynxView;
import com.tt.miniapp.permission.ui.UserInfoAuthView;
import com.tt.miniapp.permission.ui.UserTotalInfoAuthView;
import com.tt.miniapp.permission.ui.dialog.AuthDialogImpl;
import com.tt.miniapp.process.bridge.InnerHostProcessBridgeFlavor;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ALambdaS154S0400000_35 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S0400000_35(SystemPermissionComponent systemPermissionComponent, View view, ViewGroup viewGroup, View view2, int i) {
        super(0);
        this.$t = i;
        this.l3 = systemPermissionComponent;
        this.l0 = view;
        this.l1 = viewGroup;
        this.l2 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S0400000_35(BdpShareServiceImpl bdpShareServiceImpl, Activity activity, BdpShareBaseInfo bdpShareBaseInfo, BdpShareCallback bdpShareCallback, int i) {
        super(0);
        this.$t = i;
        this.l3 = bdpShareServiceImpl;
        this.l0 = activity;
        this.l2 = bdpShareBaseInfo;
        this.l1 = bdpShareCallback;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS154S0400000_35 aLambdaS154S0400000_35) {
        ((BdpShareServiceImpl) aLambdaS154S0400000_35.l3).LJFF((Activity) aLambdaS154S0400000_35.l0, (BdpShareBaseInfo) aLambdaS154S0400000_35.l2, (BdpShareCallback) aLambdaS154S0400000_35.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS154S0400000_35 aLambdaS154S0400000_35) {
        ((BdpShareServiceImpl) aLambdaS154S0400000_35.l3).LJFF((Activity) aLambdaS154S0400000_35.l0, (BdpShareBaseInfo) aLambdaS154S0400000_35.l2, (BdpShareCallback) aLambdaS154S0400000_35.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS154S0400000_35 aLambdaS154S0400000_35) {
        ((BdpShareServiceImpl) aLambdaS154S0400000_35.l3).LJFF((Activity) aLambdaS154S0400000_35.l0, (BdpShareBaseInfo) aLambdaS154S0400000_35.l2, (BdpShareCallback) aLambdaS154S0400000_35.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS154S0400000_35 aLambdaS154S0400000_35) {
        C484490IsW c484490IsW = C484490IsW.LIZ;
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS154S0400000_35.l1;
        c484490IsW.getClass();
        File fileLIZIZ = C484490IsW.LIZIZ(bdpAppContext, true, 0.0f);
        if (fileLIZIZ != null) {
            ((com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo) aLambdaS154S0400000_35.l3).imageUrl = fileLIZIZ.getAbsolutePath();
        }
        ((Intent) aLambdaS154S0400000_35.l2).putExtra("extra_data", DataConvertUtils.convertToMicroShareInfo((com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo) aLambdaS154S0400000_35.l3));
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) aLambdaS154S0400000_35.l0, (Intent) aLambdaS154S0400000_35.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS154S0400000_35 aLambdaS154S0400000_35) {
        IMiniGameRouterDepend routerDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend();
        if (routerDepend != null) {
            Activity activity = (Activity) aLambdaS154S0400000_35.l0;
            GlobalMicroAppParams.MicroShareInfo microShareInfoLIZ = C1807300x1R.LIZ((BdpShareBaseInfo) aLambdaS154S0400000_35.l2);
            final BdpShareCallback bdpShareCallback = (BdpShareCallback) aLambdaS154S0400000_35.l1;
            final BdpShareServiceImpl bdpShareServiceImpl = (BdpShareServiceImpl) aLambdaS154S0400000_35.l3;
            routerDepend.openFancyQrCodeDialog(activity, microShareInfoLIZ, new OnMicroShareEventListener() { // from class: X.0x1V
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onDialogClick(String str, String str2) {
                    OnMicroShareEventListener.CC.$default$onDialogClick(this, str, str2);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onDialogHide(String str) {
                    OnMicroShareEventListener.CC.$default$onDialogHide(this, str);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onDialogShow(String str) {
                    OnMicroShareEventListener.CC.$default$onDialogShow(this, str);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onFail(String str) {
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onItemClick(String shareType, boolean z) {
                    Intrinsics.checkNotNullParameter(shareType, "shareType");
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onSuccess(String str) {
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onCancel(String resultJsonStr) {
                    Intrinsics.checkNotNullParameter(resultJsonStr, "resultJsonStr");
                    BdpShareCallback bdpShareCallback2 = bdpShareCallback;
                    if (bdpShareCallback2 != null) {
                        bdpShareCallback2.onCancel(resultJsonStr);
                    }
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onFail(String resultJsonStr, List<Object> list) {
                    Intrinsics.checkNotNullParameter(resultJsonStr, "resultJsonStr");
                    BdpShareCallback bdpShareCallback2 = bdpShareCallback;
                    if (bdpShareCallback2 != null) {
                        bdpShareServiceImpl.getClass();
                        bdpShareCallback2.onFail(resultJsonStr, BdpShareServiceImpl.LIZ(list));
                    }
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onSuccess(String resultJsonStr, List<Object> list) {
                    Intrinsics.checkNotNullParameter(resultJsonStr, "resultJsonStr");
                    BdpShareCallback bdpShareCallback2 = bdpShareCallback;
                    if (bdpShareCallback2 != null) {
                        bdpShareServiceImpl.getClass();
                        bdpShareCallback2.onSuccess(resultJsonStr, BdpShareServiceImpl.LIZ(list));
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS154S0400000_35 aLambdaS154S0400000_35) {
        SystemPermissionComponent systemPermissionComponent = (SystemPermissionComponent) aLambdaS154S0400000_35.l3;
        View view = (View) aLambdaS154S0400000_35.l0;
        systemPermissionComponent.getClass();
        SystemPermissionComponent.LIZLLL(view);
        ((ArrayList) ((SystemPermissionComponent) aLambdaS154S0400000_35.l3).LJ).remove("android.permission.CAMERA");
        if (((ArrayList) ((SystemPermissionComponent) aLambdaS154S0400000_35.l3).LJ).isEmpty()) {
            Function0<Unit> function0 = ((SystemPermissionComponent) aLambdaS154S0400000_35.l3).LIZJ;
            if (function0 != null) {
                function0.invoke();
            }
            Function0<Unit> function02 = ((SystemPermissionComponent) aLambdaS154S0400000_35.l3).LIZIZ;
            if (function02 != null) {
                function02.invoke();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) aLambdaS154S0400000_35.l1, (View) aLambdaS154S0400000_35.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS154S0400000_35 aLambdaS154S0400000_35) {
        try {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(((GLiveMsgDrawable) aLambdaS154S0400000_35.l3).getCtx().getResources(), new FileInputStream((File) aLambdaS154S0400000_35.l0));
            ((GameLiveServiceImpl) aLambdaS154S0400000_35.l1).getMUIHelper$minigame_ext_live_stream_release().getMMsgBitmapPool$minigame_ext_live_stream_release().put(((File) aLambdaS154S0400000_35.l0).getAbsolutePath(), new SoftReference<>(bitmapDrawable));
            BdpLogger.d("GLive.client.m.living.ui.img", "FileImage loaded：" + ((GLiveMsgDrawable) aLambdaS154S0400000_35.l3).mDrawable);
            ((GLiveMsgDrawable) aLambdaS154S0400000_35.l3).updateDrawable2Show(bitmapDrawable, (TextView) aLambdaS154S0400000_35.l2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.mi.l.mod.liv114.img.GLiveMsgDrawable$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("GLive.client.m.living.ui.img", "FileImage load error", th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS154S0400000_35 aLambdaS154S0400000_35) {
        BdpLogger.i("LocationCore", "start get location by ipc");
        BdpLocation hostLocation = InnerHostProcessBridgeFlavor.getHostLocation();
        if (hostLocation != null) {
            LocationCore locationCore = (LocationCore) aLambdaS154S0400000_35.l3;
            hostLocation.setFrom("ipc");
            locationCore.updateCache(hostLocation);
        }
        if (((AtomicBoolean) aLambdaS154S0400000_35.l1).compareAndSet(false, true)) {
            Integer num = (Integer) ((Ref.ObjectRef) aLambdaS154S0400000_35.l2).element;
            if (num != null) {
                BdpPool.cancelTask(num.intValue());
            }
            ((ValueCallback) aLambdaS154S0400000_35.l0).onReceiveValue(LocationCore.cacheLocation);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS154S0400000_35 aLambdaS154S0400000_35) {
        GameAdModel gameAdModel = (GameAdModel) aLambdaS154S0400000_35.l0;
        gameAdModel.type = "show";
        final GameAdModel gameAdModel2 = (GameAdModel) aLambdaS154S0400000_35.l2;
        final VideoAdInterceptor videoAdInterceptor = (VideoAdInterceptor) aLambdaS154S0400000_35.l3;
        gameAdModel.setOnAdStateChangeListener(new OnAdStateChangeListener() { // from class: X.0wyQ
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.OnAdStateChangeListener
            public final void onAdStateChange(String str, String str2, JSONObject jSONObject) {
                gameAdModel2.onAdStateChanged(str2, jSONObject);
                videoAdInterceptor.getMIsNeedShowVideoAd().set(false);
            }
        });
        ((AdApiService) ((VideoAdInterceptor) aLambdaS154S0400000_35.l3).getAppContext().getService(AdApiService.class)).operateVideoAd((GameAdModel) aLambdaS154S0400000_35.l0, (AdCallback) aLambdaS154S0400000_35.l1);
        AppBrandLogger.d("VideoAdInterceptorForIncentiveCard", "mIsNeedShowVideoAd change to false");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS154S0400000_35 r30) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS154S0400000_35.invoke$8(kotlin.jvm.internal.ALambdaS154S0400000_35):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS154S0400000_35 aLambdaS154S0400000_35) {
        C2254751D6w c2254751D6w = C2254751D6w.LIZIZ;
        String str = ((PzEngine) aLambdaS154S0400000_35.l3).LIZIZ;
        List list = (List) aLambdaS154S0400000_35.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1790950wb4) it.next()).id());
        }
        List list2 = (List) aLambdaS154S0400000_35.l2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((InterfaceC1790950wb4) it2.next()).id());
        }
        List<C1790750wak> list3 = (List) aLambdaS154S0400000_35.l0;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        for (C1790750wak c1790750wak : list3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("(id:");
            sb.append(c1790750wak.LIZ.id());
            sb.append(" cause:");
            sb.append(c1790750wak.LIZIZ);
            sb.append(" msg:");
            sb.append(c1790750wak.LIZJ);
            sb.append(')');
            arrayList3.add(StringBuilderCache.release(sb));
        }
        c2254751D6w.LIZLLL(str, new C968660bCn(str, arrayList, arrayList2, arrayList3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS154S0400000_35 aLambdaS154S0400000_35) {
        BaseAuthView identityInfoAuthView;
        int i = ((AuthViewProperty) aLambdaS154S0400000_35.l2).authViewType;
        if (i != 10) {
            switch (i) {
                case 1:
                    identityInfoAuthView = new NormalAuthView(((BaseAuthUIManager) aLambdaS154S0400000_35.l3).getAppContext(), (Activity) aLambdaS154S0400000_35.l0, (AuthViewProperty) aLambdaS154S0400000_35.l2);
                    break;
                case 2:
                    if (PhoneNumberOptimizeAB.INSTANCE.getEnablePhoneNumberAuthOpt()) {
                        identityInfoAuthView = new PhoneNumberAuthViewV2(((BaseAuthUIManager) aLambdaS154S0400000_35.l3).getAppContext(), (Activity) aLambdaS154S0400000_35.l0, (AuthViewProperty) aLambdaS154S0400000_35.l2);
                        break;
                    } else {
                        identityInfoAuthView = new PhoneNumberAuthView(((BaseAuthUIManager) aLambdaS154S0400000_35.l3).getAppContext(), (Activity) aLambdaS154S0400000_35.l0, (AuthViewProperty) aLambdaS154S0400000_35.l2);
                        break;
                    }
                case 3:
                    identityInfoAuthView = new UserInfoAuthView(((BaseAuthUIManager) aLambdaS154S0400000_35.l3).getAppContext(), (Activity) aLambdaS154S0400000_35.l0, (AuthViewProperty) aLambdaS154S0400000_35.l2);
                    break;
                case 4:
                    identityInfoAuthView = new SubscribeMsgLynxView(((BaseAuthUIManager) aLambdaS154S0400000_35.l3).getAppContext(), (Activity) aLambdaS154S0400000_35.l0, (AuthViewProperty) aLambdaS154S0400000_35.l2);
                    break;
                case 5:
                    identityInfoAuthView = new MultipleAuthView(((BaseAuthUIManager) aLambdaS154S0400000_35.l3).getAppContext(), (Activity) aLambdaS154S0400000_35.l0, (AuthViewProperty) aLambdaS154S0400000_35.l2);
                    break;
                case 6:
                    identityInfoAuthView = new FacialVerifyAuthView(((BaseAuthUIManager) aLambdaS154S0400000_35.l3).getAppContext(), (Activity) aLambdaS154S0400000_35.l0, (AuthViewProperty) aLambdaS154S0400000_35.l2);
                    break;
                case 7:
                    identityInfoAuthView = new UserTotalInfoAuthView(((BaseAuthUIManager) aLambdaS154S0400000_35.l3).getAppContext(), (Activity) aLambdaS154S0400000_35.l0, (AuthViewProperty) aLambdaS154S0400000_35.l2);
                    break;
            }
        } else {
            identityInfoAuthView = new IdentityInfoAuthView(((BaseAuthUIManager) aLambdaS154S0400000_35.l3).getAppContext(), (Activity) aLambdaS154S0400000_35.l0, (AuthViewProperty) aLambdaS154S0400000_35.l2);
        }
        final BaseAuthUIManager baseAuthUIManager = (BaseAuthUIManager) aLambdaS154S0400000_35.l3;
        AuthViewProperty authViewProperty = (AuthViewProperty) aLambdaS154S0400000_35.l2;
        final AppAuthResultListener appAuthResultListener = (AppAuthResultListener) aLambdaS154S0400000_35.l1;
        if (((BdpAutoTestService) BdpManager.getInst().getService(BdpAutoTestService.class)).getIsAppAutoTest()) {
            if (baseAuthUIManager.mAuthView == null) {
                baseAuthUIManager.mAuthView = new Stack<>();
            }
            Stack<BaseAuthView> stack = baseAuthUIManager.mAuthView;
            Intrinsics.checkNotNull(stack);
            stack.push(identityInfoAuthView);
        }
        final AuthDialogImpl authDialogImpl = new AuthDialogImpl(baseAuthUIManager.getAppContext(), identityInfoAuthView);
        authDialogImpl.setResultListener(new AppAuthResultListener() { // from class: com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager$showAuthDialog$1$1$1
            @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
            public void onError(String str) {
                appAuthResultListener.onError(str);
                authDialogImpl.dismiss();
            }

            @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
            public void onDenied(List<AppAuthResultListener.PermissionEntity> resultList, SandboxJsonObject sandboxJsonObject) {
                Intrinsics.checkNotNullParameter(resultList, "resultList");
                appAuthResultListener.onDenied(resultList, sandboxJsonObject);
                authDialogImpl.dismiss();
            }

            @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
            public void onGranted(List<AppAuthResultListener.PermissionEntity> resultList, SandboxJsonObject sandboxJsonObject) {
                Intrinsics.checkNotNullParameter(resultList, "resultList");
                appAuthResultListener.onGranted(resultList, sandboxJsonObject);
                authDialogImpl.dismiss();
            }
        });
        authDialogImpl.setEventListener(new IAuthDialog.OnAuthEventListener() { // from class: com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager$showAuthDialog$1$1$2
            @Override // com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog.OnAuthEventListener
            public final void onAuthEvent(IAuthDialog dialog, AuthEvent event, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                Intrinsics.checkNotNullParameter(event, "event");
                baseAuthUIManager.onAuthViewEvent(dialog, event, jSONObject);
            }
        });
        AuthorizeEventManager authorizeEventManager = ((AuthorizationService) baseAuthUIManager.getAppContext().getService(AuthorizationService.class)).getAuthorizeEventManager();
        Integer num = authViewProperty.permissionId;
        if (num != null) {
            authorizeEventManager.reportAuthAlertShow(num.intValue());
        }
        authDialogImpl.show();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS154S0400000_35(AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, Ref.ObjectRef<Integer> objectRef, ValueCallback<BdpLocation> valueCallback, LocationCore locationCore) {
        super(0);
        this.$t = locationCore;
        this.l1 = atomicBoolean;
        this.l2 = atomicBoolean2;
        this.l0 = objectRef;
        this.l3 = valueCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS154S0400000_35(PzEngine pzEngine, PzEngine pzEngine2, List<? extends InterfaceC1790950wb4> list, List<InterfaceC1790950wb4> list2, List<C1790750wak> list3) {
        super(0);
        this.$t = list3;
        this.l3 = pzEngine;
        this.l1 = pzEngine2;
        this.l2 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S0400000_35(BdpAppContext bdpAppContext, Intent intent, com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo bdpShareBaseInfo, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpAppContext;
        this.l2 = intent;
        this.l3 = bdpShareBaseInfo;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S0400000_35(Activity activity, BdpShareBaseInfo bdpShareBaseInfo, BdpShareCallback bdpShareCallback, BdpShareServiceImpl bdpShareServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l2 = bdpShareBaseInfo;
        this.l1 = bdpShareCallback;
        this.l3 = bdpShareServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S0400000_35(GLiveMsgDrawable gLiveMsgDrawable, File file, GameLiveServiceImpl gameLiveServiceImpl, TextView textView, int i) {
        super(0);
        this.$t = i;
        this.l3 = gLiveMsgDrawable;
        this.l0 = file;
        this.l1 = gameLiveServiceImpl;
        this.l2 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS154S0400000_35(OpenPlatformGetLocationMethod openPlatformGetLocationMethod, OpenPlatformGetLocationMethod openPlatformGetLocationMethod2, IBDXBridgeContext iBDXBridgeContext, InterfaceC19806212Un interfaceC19806212Un, CompletionBlock<InterfaceC19806512Uq> completionBlock) {
        super(0);
        this.$t = completionBlock;
        this.l3 = openPlatformGetLocationMethod;
        this.l0 = openPlatformGetLocationMethod2;
        this.l2 = iBDXBridgeContext;
        this.l1 = interfaceC19806212Un;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS154S0400000_35(AuthViewProperty authViewProperty, BaseAuthUIManager baseAuthUIManager, Activity activity, AppAuthResultListener appAuthResultListener, int i) {
        super(0);
        this.$t = i;
        this.l2 = authViewProperty;
        this.l3 = baseAuthUIManager;
        this.l0 = activity;
        this.l1 = appAuthResultListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS154S0400000_35(GameAdModel gameAdModel, GameAdModel gameAdModel2, VideoAdInterceptor videoAdInterceptor, AdCallback<?> adCallback, GameAdModel gameAdModel3) {
        super(0);
        this.$t = gameAdModel3;
        this.l0 = gameAdModel;
        this.l3 = gameAdModel2;
        this.l1 = videoAdInterceptor;
        this.l2 = adCallback;
    }
}
