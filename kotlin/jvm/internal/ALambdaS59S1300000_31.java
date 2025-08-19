package kotlin.jvm.internal;

import X.C0KVJ;
import X.C1528380plZ;
import X.C1529640pnb;
import X.C1547710qGk;
import X.C1556240qUV;
import X.C1561060qcH;
import X.C592010N3s;
import X.InterfaceC1497030ox0;
import X.InterfaceC1549710qJy;
import X.InterfaceC1564260qhR;
import X.InterfaceC1564270qhS;
import X.InterfaceC1564370qhc;
import Y.ACallableS30S0400000_31;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.opt.MallElementResourceLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.lynx.resource.forest.ForestTemplateResourceProvider;
import com.bytedance.ies.ugc.aweme.commercialize.splash.landpage.BulletSplashLandPage;
import com.bytedance.ies.xelement.api.XResourceFrom;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.ies.xelement.api.XResourceType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionCallback;
import com.bytedance.sdk.xbridge.cn.runtime.depend.PermissionState;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeMethodHelper;
import com.bytedance.timon.calendar.PermissionRequestHandler;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.LynxResourceResponse;
import com.lynx.tasm.resourceprovider.template.TemplateProviderResult;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.jsb.xbridge.OpenPromoteRedPacketPopupWindowXBridge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.xbridge.depend.runtime.BDXHostCalendarDependImpl;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes26.dex */
public class ALambdaS59S1300000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS59S1300000_31 aLambdaS59S1300000_31, Object obj) {
        File file = (File) obj;
        String name = file.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "file.name");
        if (StringsKt__StringsJVMKt.endsWith$default(name, ".gkfsf", false, 2, null)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            ((Ref.IntRef) aLambdaS59S1300000_31.l2).element++;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS59S1300000_31 aLambdaS59S1300000_31, Object obj) {
        InterfaceC1549710qJy interfaceC1549710qJyLIZ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((BulletSplashLandPage) aLambdaS59S1300000_31.l3).b = zBooleanValue;
        if (!zBooleanValue && (interfaceC1549710qJyLIZ = BulletSplashLandPage.LIZ()) != null) {
            interfaceC1549710qJyLIZ.LIZJ((FragmentManager) aLambdaS59S1300000_31.l1, (C1547710qGk) aLambdaS59S1300000_31.l2, aLambdaS59S1300000_31.s0, new ALambdaS915S0100000_31((BulletSplashLandPage) aLambdaS59S1300000_31.l3, 98));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS59S1300000_31 aLambdaS59S1300000_31, Object obj) {
        C1556240qUV fill = (C1556240qUV) obj;
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        String str = aLambdaS59S1300000_31.s0;
        fill.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        fill.LIZ = str;
        Map<String, String> map = (Map) aLambdaS59S1300000_31.l3;
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        fill.LIZLLL = map;
        fill.LIZIZ = (FragmentActivity) aLambdaS59S1300000_31.l1;
        fill.LIZJ = (Aweme) aLambdaS59S1300000_31.l2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS59S1300000_31 aLambdaS59S1300000_31, Object obj) {
        C1556240qUV fill = (C1556240qUV) obj;
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        String str = aLambdaS59S1300000_31.s0;
        fill.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        fill.LIZ = str;
        Map<String, String> map = (Map) aLambdaS59S1300000_31.l3;
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        fill.LIZLLL = map;
        fill.LIZIZ = (FragmentActivity) aLambdaS59S1300000_31.l1;
        fill.LIZJ = (Aweme) aLambdaS59S1300000_31.l2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS59S1300000_31 aLambdaS59S1300000_31, Object obj) {
        String strName;
        C1529640pnb response = (C1529640pnb) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed()) {
            ForestTemplateResourceProvider forestTemplateResourceProvider = (ForestTemplateResourceProvider) aLambdaS59S1300000_31.l3;
            LynxResourceCallback lynxResourceCallback = (LynxResourceCallback) aLambdaS59S1300000_31.l1;
            LynxResourceRequest.LynxResourceType lynxResourceType = (LynxResourceRequest.LynxResourceType) aLambdaS59S1300000_31.l2;
            ACallableS30S0400000_31 aCallableS30S0400000_31 = new ACallableS30S0400000_31(forestTemplateResourceProvider, response, lynxResourceCallback, lynxResourceType, 1);
            if (lynxResourceType != LynxResourceRequest.LynxResourceType.LynxResourceTypeDynamicComponent || Intrinsics.areEqual(aLambdaS59S1300000_31.s0, ProfileManager.VERSION)) {
                aCallableS30S0400000_31.call();
            } else {
                Task.call(aCallableS30S0400000_31, Task.BACKGROUND_EXECUTOR);
            }
        } else {
            LynxResourceCallback lynxResourceCallback2 = (LynxResourceCallback) aLambdaS59S1300000_31.l1;
            if (lynxResourceCallback2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                LynxResourceRequest.LynxResourceType lynxResourceType2 = (LynxResourceRequest.LynxResourceType) aLambdaS59S1300000_31.l2;
                if (lynxResourceType2 != null) {
                    strName = lynxResourceType2.name();
                } else {
                    strName = null;
                }
                sb.append(strName);
                sb.append(" load error, ");
                sb.append(response.getErrorInfo());
                lynxResourceCallback2.onResponse(LynxResourceResponse.onFailed(new Error(StringBuilderCache.release(sb))));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS59S1300000_31 aLambdaS59S1300000_31, Object obj) {
        Activity activity;
        final PermissionRequestHandler hanlder = (PermissionRequestHandler) obj;
        Intrinsics.checkNotNullParameter(hanlder, "hanlder");
        IHostPermissionDepend iHostPermissionDependLJ = C0KVJ.LJ((IBDXBridgeContext) aLambdaS59S1300000_31.l1);
        if (iHostPermissionDependLJ != null) {
            WeakReference weakReference = (WeakReference) aLambdaS59S1300000_31.l2;
            BDXHostCalendarDependImpl bDXHostCalendarDependImpl = (BDXHostCalendarDependImpl) aLambdaS59S1300000_31.l3;
            IBDXBridgeContext iBDXBridgeContext = (IBDXBridgeContext) aLambdaS59S1300000_31.l1;
            String str = aLambdaS59S1300000_31.s0;
            Context context = (Context) weakReference.get();
            if (context != null && (activity = XBridgeMethodHelper.INSTANCE.getActivity(context)) != null) {
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                bDXHostCalendarDependImpl.getClass();
                hybridLogger.i("BDXHostCalendarDependImpl", "requestPermission WRITE_CALENDAR...", null, null);
                iHostPermissionDependLJ.requestPermission(activity, iBDXBridgeContext, str, new String[]{"android.permission.WRITE_CALENDAR"}, new OnPermissionCallback() { // from class: X.0pb7
                    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionCallback
                    public final void onResult(boolean z, Map<String, ? extends PermissionState> result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (z) {
                            hanlder.onPermissionGranted(new String[]{"android.permission.WRITE_CALENDAR"});
                        } else {
                            hanlder.onPermissionDenied();
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS59S1300000_31 aLambdaS59S1300000_31, Object obj) {
        Response resp = (Response) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (resp.isSucceed()) {
            MallElementResourceLoader mallElementResourceLoader = (MallElementResourceLoader) aLambdaS59S1300000_31.l3;
            String str = aLambdaS59S1300000_31.s0;
            mallElementResourceLoader.getClass();
            XResourceFrom xResourceFrom = null;
            try {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNull(uri);
                String filePath = resp.getFilePath();
                XResourceType xResourceType = XResourceType.DISK;
                ResourceFrom from = resp.getFrom();
                if (from != null) {
                    int i = C1528380plZ.LIZ[from.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                xResourceFrom = XResourceFrom.GECKO;
                            } else {
                                xResourceFrom = XResourceFrom.LOCAL_HOST;
                            }
                        } else {
                            xResourceFrom = XResourceFrom.BUILTIN;
                        }
                    } else {
                        xResourceFrom = XResourceFrom.CDN;
                    }
                }
                ((Function1) aLambdaS59S1300000_31.l2).invoke(new XResourceLoadInfo(uri, filePath, xResourceType, xResourceFrom));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.hy.op.mal39", "tloi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            Lazy lazy = ECMallLogUtil.LIZ;
            C592010N3s c592010N3s = C592010N3s.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("audio tt load failed resource url is : ");
            sb.append(aLambdaS59S1300000_31.s0);
            sb.append(" , error is ");
            sb.append(resp.getErrorInfo());
            ECMallLogUtil.LIZLLL(c592010N3s, StringBuilderCache.release(sb));
            Function2 function2 = (Function2) aLambdaS59S1300000_31.l1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("load resource failed ");
            sb2.append(resp.getErrorInfo());
            function2.invoke(new MallElementResourceLoader.Companion.MallElementResourceLoadException(StringBuilderCache.release(sb2)), Boolean.valueOf(((MallElementResourceLoader) aLambdaS59S1300000_31.l3).LIZ));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS59S1300000_31 aLambdaS59S1300000_31, Object obj) {
        InterfaceC1564370qhc init = (InterfaceC1564370qhc) obj;
        Intrinsics.checkNotNullParameter(init, "$this$init");
        Context context = (Context) aLambdaS59S1300000_31.l2;
        String accessKey = aLambdaS59S1300000_31.s0;
        Intrinsics.checkNotNullExpressionValue(accessKey, "accessKey");
        InterfaceC1564270qhS interfaceC1564270qhS = (InterfaceC1564270qhS) aLambdaS59S1300000_31.l1;
        InterfaceC1564260qhR interfaceC1564260qhR = (InterfaceC1564260qhR) aLambdaS59S1300000_31.l3;
        if (!TextUtils.isEmpty(interfaceC1564270qhS.getDeviceId()) && context != null) {
            try {
                GeckoConfig.Builder builder = new GeckoConfig.Builder(context);
                builder.host(interfaceC1564260qhR.getGeckoHost());
                builder.appVersion(interfaceC1564270qhS.getVersionName());
                String appID = interfaceC1564270qhS.getAppID();
                Intrinsics.checkNotNullExpressionValue(appID, "appInfo.appID");
                builder.appId(Long.parseLong(appID));
                builder.accessKey(accessKey);
                builder.allLocalAccessKeys(accessKey);
                builder.deviceId(interfaceC1564270qhS.getDeviceId());
                builder.resRootDir(interfaceC1564260qhR.getOfflineRootDir());
                GeckoClient geckoClientCreate = GeckoClient.create(builder.build());
                if (geckoClientCreate != null) {
                    String accessKey2 = aLambdaS59S1300000_31.s0;
                    Intrinsics.checkNotNullExpressionValue(accessKey2, "accessKey");
                    init.LIZLLL(accessKey2, geckoClientCreate);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.adinnovation.lok.AdInnovation", "ingecxcli", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS59S1300000_31 aLambdaS59S1300000_31, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getFirst()).intValue() != 1) {
            OpenPromoteRedPacketPopupWindowXBridge openPromoteRedPacketPopupWindowXBridge = (OpenPromoteRedPacketPopupWindowXBridge) aLambdaS59S1300000_31.l3;
            CompletionBlock completionBlock = (CompletionBlock) aLambdaS59S1300000_31.l1;
            openPromoteRedPacketPopupWindowXBridge.getClass();
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1497030ox0.class);
            ((InterfaceC1497030ox0) xBaseModelCreateXModel).setOpenSuccess(Boolean.FALSE);
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("go to red packet open page error, enter from = ");
            sb.append((Number) aLambdaS59S1300000_31.l2);
            sb.append(", token = ");
            sb.append(aLambdaS59S1300000_31.s0);
            sb.append(", msg = ");
            sb.append((String) it.getSecond());
            ALog.i("OpenPromoteRedPacketPopupWindowXBridge", StringBuilderCache.release(sb));
        } else {
            OpenPromoteRedPacketPopupWindowXBridge openPromoteRedPacketPopupWindowXBridge2 = (OpenPromoteRedPacketPopupWindowXBridge) aLambdaS59S1300000_31.l3;
            CompletionBlock completionBlock2 = (CompletionBlock) aLambdaS59S1300000_31.l1;
            openPromoteRedPacketPopupWindowXBridge2.getClass();
            XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1497030ox0.class);
            ((InterfaceC1497030ox0) xBaseModelCreateXModel2).setOpenSuccess(Boolean.TRUE);
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("go to red packet open page success, enter from = ");
            sb2.append((Number) aLambdaS59S1300000_31.l2);
            sb2.append(", token = ");
            sb2.append(aLambdaS59S1300000_31.s0);
            ALog.i("OpenPromoteRedPacketPopupWindowXBridge", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS59S1300000_31(IBDXBridgeContext iBDXBridgeContext, IBDXBridgeContext iBDXBridgeContext2, WeakReference<Context> weakReference, BDXHostCalendarDependImpl bDXHostCalendarDependImpl, String str) {
        super(1);
        this.$t = str;
        this.l1 = iBDXBridgeContext;
        this.l2 = iBDXBridgeContext2;
        this.l3 = weakReference;
        this.s0 = bDXHostCalendarDependImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S1300000_31(BulletSplashLandPage bulletSplashLandPage, FragmentManager fragmentManager, C1547710qGk c1547710qGk, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = bulletSplashLandPage;
        this.l1 = fragmentManager;
        this.l2 = c1547710qGk;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S1300000_31(Context context, String str, InterfaceC1564270qhS interfaceC1564270qhS, InterfaceC1564260qhR interfaceC1564260qhR, int i) {
        super(1);
        this.$t = i;
        this.l2 = context;
        this.s0 = str;
        this.l1 = interfaceC1564270qhS;
        this.l3 = interfaceC1564260qhR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS59S1300000_31(LynxResourceRequest.LynxResourceType lynxResourceType, LynxResourceRequest.LynxResourceType lynxResourceType2, String str, LynxResourceCallback<TemplateProviderResult> lynxResourceCallback, ForestTemplateResourceProvider forestTemplateResourceProvider) {
        super(1);
        this.$t = forestTemplateResourceProvider;
        this.l2 = lynxResourceType;
        this.s0 = lynxResourceType2;
        this.l1 = str;
        this.l3 = lynxResourceCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS59S1300000_31(OpenPromoteRedPacketPopupWindowXBridge openPromoteRedPacketPopupWindowXBridge, OpenPromoteRedPacketPopupWindowXBridge openPromoteRedPacketPopupWindowXBridge2, CompletionBlock<InterfaceC1497030ox0> completionBlock, Number number, String str) {
        super(1);
        this.$t = str;
        this.l3 = openPromoteRedPacketPopupWindowXBridge;
        this.l1 = openPromoteRedPacketPopupWindowXBridge2;
        this.l2 = completionBlock;
        this.s0 = number;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS59S1300000_31(MallElementResourceLoader mallElementResourceLoader, MallElementResourceLoader mallElementResourceLoader2, String str, Function2<? super Throwable, ? super Boolean, Unit> function2, Function1<? super XResourceLoadInfo, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = mallElementResourceLoader;
        this.s0 = mallElementResourceLoader2;
        this.l1 = str;
        this.l2 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS59S1300000_31(String str, String str2, Map<String, String> map, FragmentActivity fragmentActivity, Aweme aweme) {
        super(1);
        this.$t = aweme;
        this.s0 = str;
        this.l3 = str2;
        this.l1 = map;
        this.l2 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S1300000_31(Application application, C1561060qcH c1561060qcH, String str, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = application;
        this.l3 = c1561060qcH;
        this.s0 = str;
        this.l2 = intRef;
    }
}
