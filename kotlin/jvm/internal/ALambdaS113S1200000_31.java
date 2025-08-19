package kotlin.jvm.internal;

import X.AbstractC1523690pe0;
import X.C1523420pdZ;
import X.C1523840peF;
import X.C1524000peV;
import X.C1528700pm5;
import X.C1531470pqY;
import X.C1532030prS;
import X.C1532250pro;
import X.C1532260prp;
import X.C1532270prq;
import X.C1532280prr;
import X.C1532290prs;
import X.C1537910q0w;
import X.C1556020qU9;
import X.C1575310qzG;
import X.InterfaceC1537990q14;
import X.InterfaceC1538200q1P;
import Y.ACallableS125S0200000_31;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.net.Uri;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.android.ad.sheo.JSBResult;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.lynx.resource.LynxTemplateProvider;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.btm.bridge.ActivityHelperKt;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.ResourceType;
import com.bytedance.ies.ugc.aweme.tempo.api.IResLoaderDelegate;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xelement.api.XResourceFrom;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.ies.xelement.api.XResourceType;
import com.bytedance.locallife.host.share.pdp.bulletservcie.LifeImShareInfoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.lynx.audio.LuckyCatXResourceLoader;
import com.bytedance.ug.sdk.luckycat.lynx.behavior.LuckyCatCommonResourceLoader;
import com.lynx.tasm.component.DynamicComponentFetcher;
import com.lynx.tasm.provider.AbsTemplateProvider;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.template.TemplateProviderResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.share.bulletservcie.CardType;
import com.ss.android.ugc.aweme.poi.share.bulletservcie.LifeImShareInfoModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import m.l.lynx.svs.svsimpl.initialize.DefaultXResourceLoader;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS113S1200000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1200000_31(AbstractC1523690pe0 abstractC1523690pe0, String str, C1524000peV c1524000peV, int i) {
        super(1);
        this.$t = i;
        this.l2 = abstractC1523690pe0;
        this.s0 = str;
        this.l1 = c1524000peV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1200000_31(C1537910q0w c1537910q0w, String str, DynamicComponentFetcher.LoadedHandler loadedHandler, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1537910q0w;
        this.s0 = str;
        this.l1 = loadedHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1200000_31(C1575310qzG c1575310qzG, String str, JSBResult jSBResult, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1575310qzG;
        this.s0 = str;
        this.l1 = jSBResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1200000_31(LynxTemplateProvider lynxTemplateProvider, String str, AbsTemplateProvider.Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l2 = lynxTemplateProvider;
        this.s0 = str;
        this.l1 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1200000_31(IResLoaderDelegate iResLoaderDelegate, String str, C1523420pdZ c1523420pdZ, int i) {
        super(1);
        this.$t = i;
        this.l2 = iResLoaderDelegate;
        this.s0 = str;
        this.l1 = c1523420pdZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1200000_31(String str, XCoreBridgeMethod xCoreBridgeMethod, Ref.ObjectRef objectRef, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = xCoreBridgeMethod;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS113S1200000_31(String str, String str2, LynxResourceRequest.LynxResourceType lynxResourceType, LynxResourceCallback<TemplateProviderResult> lynxResourceCallback) {
        super(1);
        this.$t = lynxResourceCallback;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = lynxResourceType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1200000_31(String str, Aweme aweme, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = aweme;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS113S1200000_31(Function1 function1, Function1<? super XResourceLoadInfo, Unit> function12, String str, DefaultXResourceLoader defaultXResourceLoader) {
        super(1);
        this.$t = defaultXResourceLoader;
        this.l1 = function1;
        this.s0 = function12;
        this.l2 = str;
    }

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
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        Function3 function3 = (Function3) aLambdaS113S1200000_31.l1;
        if (function3 != null) {
            function3.invoke(Integer.valueOf(((CardType) aLambdaS113S1200000_31.l2).getValue()), aLambdaS113S1200000_31.s0, "");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        IAnnieXLifeCycle it = (IAnnieXLifeCycle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onTimingUpdate((Map) aLambdaS113S1200000_31.l1, (Map) aLambdaS113S1200000_31.l2, aLambdaS113S1200000_31.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        Function3 function3 = (Function3) aLambdaS113S1200000_31.l1;
        if (function3 != null) {
            function3.invoke(Integer.valueOf(((com.bytedance.locallife.host.share.pdp.bulletservcie.CardType) aLambdaS113S1200000_31.l2).getValue()), aLambdaS113S1200000_31.s0, "");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        C1556020qU9 fill = (C1556020qU9) obj;
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        fill.LIZ(aLambdaS113S1200000_31.s0);
        fill.LIZJ = (Aweme) aLambdaS113S1200000_31.l2;
        ComponentCallbacks2 componentCallbacks2 = (Activity) aLambdaS113S1200000_31.l1;
        Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        fill.LIZIZ = (LifecycleOwner) componentCallbacks2;
        fill.LJI = 8;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        LifeImShareInfoModel.LifeShareInfoStruct lifeShareInfoStruct = (LifeImShareInfoModel.LifeShareInfoStruct) obj;
        Function3 function3 = (Function3) aLambdaS113S1200000_31.l1;
        if (function3 != null) {
            Integer numValueOf = Integer.valueOf(((CardType) aLambdaS113S1200000_31.l2).getValue());
            String str = aLambdaS113S1200000_31.s0;
            String strLJJLIIIJLJLI = lifeShareInfoStruct.LJJLIIIJLJLI();
            if (strLJJLIIIJLJLI == null) {
                strLJJLIIIJLJLI = "";
            }
            function3.invoke(numValueOf, str, strLJJLIIIJLJLI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        String strRelease;
        String strLJ = ((C1523840peF) aLambdaS113S1200000_31.l1).LJ();
        if (strLJ != null) {
            String str = aLambdaS113S1200000_31.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJ);
            sb.append("?targetUrl=");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = null;
        }
        AbstractC1523690pe0 abstractC1523690pe0 = (AbstractC1523690pe0) aLambdaS113S1200000_31.l2;
        if (strRelease != null) {
            abstractC1523690pe0.LIZ.put("url", strRelease);
        } else {
            abstractC1523690pe0.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        AbstractC1523690pe0 abstractC1523690pe0 = (AbstractC1523690pe0) aLambdaS113S1200000_31.l2;
        String str = aLambdaS113S1200000_31.s0;
        if (str != null) {
            abstractC1523690pe0.LIZ.put("sec_link_scene", str);
        } else {
            abstractC1523690pe0.getClass();
        }
        AbstractC1523690pe0 abstractC1523690pe02 = (AbstractC1523690pe0) aLambdaS113S1200000_31.l2;
        ((C1524000peV) aLambdaS113S1200000_31.l1).getClass();
        abstractC1523690pe02.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ACallableS125S0200000_31 aCallableS125S0200000_31 = new ACallableS125S0200000_31(it, (LynxResourceCallback) aLambdaS113S1200000_31.l1, 5);
        if (Intrinsics.areEqual(aLambdaS113S1200000_31.s0, ProfileManager.VERSION) && ((LynxResourceRequest.LynxResourceType) aLambdaS113S1200000_31.l2) == LynxResourceRequest.LynxResourceType.LynxResourceTypeDynamicComponent) {
            aCallableS125S0200000_31.call();
        } else {
            Task.call(aCallableS125S0200000_31, Task.BACKGROUND_EXECUTOR);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        LifeImShareInfoModel.LifeShareInfoStruct lifeShareInfoStruct = (LifeImShareInfoModel.LifeShareInfoStruct) obj;
        Function3 function3 = (Function3) aLambdaS113S1200000_31.l1;
        if (function3 != null) {
            Integer numValueOf = Integer.valueOf(((com.bytedance.locallife.host.share.pdp.bulletservcie.CardType) aLambdaS113S1200000_31.l2).getValue());
            String str = aLambdaS113S1200000_31.s0;
            String strLJJLIIIJLJLI = lifeShareInfoStruct.LJJLIIIJLJLI();
            if (strLJJLIIIJLJLI == null) {
                strLJJLIIIJLJLI = "";
            }
            function3.invoke(numValueOf, str, strLJJLIIIJLJLI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        C1531470pqY it = (C1531470pqY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1537910q0w) aLambdaS113S1200000_31.l2).d.remove(aLambdaS113S1200000_31.s0);
        if (!((C1537910q0w) aLambdaS113S1200000_31.l2).b) {
            byte[] bArrLIZ = it.LIZ();
            InterfaceC1537990q14 interfaceC1537990q14 = ((C1537910q0w) aLambdaS113S1200000_31.l2).e;
            if (interfaceC1537990q14 != null) {
                interfaceC1537990q14.LIZ(aLambdaS113S1200000_31.s0, AnnieResType.LYNX_CHILD_RESOURCE, IHybridComponent.HybridType.LYNX, it.LIZLLL());
            }
            if (bArrLIZ != null) {
                DynamicComponentFetcher.LoadedHandler loadedHandler = (DynamicComponentFetcher.LoadedHandler) aLambdaS113S1200000_31.l1;
                if (loadedHandler != null) {
                    loadedHandler.onComponentLoaded(bArrLIZ, null);
                }
            } else {
                DynamicComponentFetcher.LoadedHandler loadedHandler2 = (DynamicComponentFetcher.LoadedHandler) aLambdaS113S1200000_31.l1;
                if (loadedHandler2 != null) {
                    loadedHandler2.onComponentLoaded(null, new Throwable(it.LIZIZ));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        boolean z;
        final C1531470pqY it = (C1531470pqY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LynxTemplateProvider) aLambdaS113S1200000_31.l2).c.remove(aLambdaS113S1200000_31.s0);
        if (!((LynxTemplateProvider) aLambdaS113S1200000_31.l2).b) {
            final byte[] bArrLIZ = it.LIZ();
            InterfaceC1537990q14 interfaceC1537990q14 = ((LynxTemplateProvider) aLambdaS113S1200000_31.l2).f;
            if (interfaceC1537990q14 != null) {
                interfaceC1537990q14.LIZ(aLambdaS113S1200000_31.s0, AnnieResType.LYNX_TEMPLATE, IHybridComponent.HybridType.LYNX, it.LIZLLL());
            }
            InterfaceC1538200q1P interfaceC1538200q1P = ((LynxTemplateProvider) aLambdaS113S1200000_31.l2).e;
            if (interfaceC1538200q1P != null) {
                if (it.LIZLLL == "gecko") {
                    z = true;
                } else {
                    z = false;
                }
                interfaceC1538200q1P.LIZIZ(new C1532030prS(z, it.LIZJ, it.LJFF, true));
            }
            if (bArrLIZ != null) {
                final AbsTemplateProvider.Callback callback = (AbsTemplateProvider.Callback) aLambdaS113S1200000_31.l1;
                ThreadUtils.LIZJ(new Runnable() { // from class: X.0q1K
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbsTemplateProvider.Callback callback2 = callback;
                        if (callback2 != null) {
                            callback2.onSuccess(bArrLIZ);
                        }
                    }
                });
            } else {
                final AbsTemplateProvider.Callback callback2 = (AbsTemplateProvider.Callback) aLambdaS113S1200000_31.l1;
                ThreadUtils.LIZJ(new Runnable() { // from class: X.0q18
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbsTemplateProvider.Callback callback3 = callback2;
                        if (callback3 != null) {
                            callback3.onFailed(it.LIZIZ);
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        ResourceInfo resourceInfo = (ResourceInfo) obj;
        Function1 function1 = (Function1) aLambdaS113S1200000_31.l1;
        Uri uri = Uri.parse(aLambdaS113S1200000_31.s0);
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(resUrl)");
        XResourceType xResourceType = null;
        XResourceLoadInfo xResourceLoadInfo = new XResourceLoadInfo(uri, null, null, null);
        xResourceLoadInfo.setResourcePath(resourceInfo.getFilePath());
        LuckyCatXResourceLoader luckyCatXResourceLoader = (LuckyCatXResourceLoader) aLambdaS113S1200000_31.l2;
        ResourceType type = resourceInfo.getType();
        luckyCatXResourceLoader.getClass();
        XResourceFrom xResourceFrom = null;
        if (type != null) {
            int i = C1532250pro.LIZIZ[type.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    xResourceType = XResourceType.DISK;
                }
            } else {
                xResourceType = XResourceType.ASSET;
            }
        }
        xResourceLoadInfo.setResourceType(xResourceType);
        LuckyCatXResourceLoader luckyCatXResourceLoader2 = (LuckyCatXResourceLoader) aLambdaS113S1200000_31.l2;
        ResourceFrom from = resourceInfo.getFrom();
        luckyCatXResourceLoader2.getClass();
        if (from != null) {
            int i2 = C1532250pro.LIZ[from.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            xResourceFrom = XResourceFrom.BUILTIN;
                        }
                    } else {
                        xResourceFrom = XResourceFrom.CDN;
                    }
                } else {
                    xResourceFrom = XResourceFrom.BUILTIN;
                }
            } else {
                xResourceFrom = XResourceFrom.GECKO;
            }
        }
        xResourceLoadInfo.setResourceFrom(xResourceFrom);
        function1.invoke(xResourceLoadInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        ResourceInfo resourceInfo = (ResourceInfo) obj;
        Function1 function1 = (Function1) aLambdaS113S1200000_31.l1;
        Uri uri = Uri.parse(aLambdaS113S1200000_31.s0);
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(resUrl)");
        XResourceType xResourceType = null;
        XResourceLoadInfo xResourceLoadInfo = new XResourceLoadInfo(uri, null, null, null);
        xResourceLoadInfo.setResourcePath(resourceInfo.getFilePath());
        LuckyCatCommonResourceLoader luckyCatCommonResourceLoader = (LuckyCatCommonResourceLoader) aLambdaS113S1200000_31.l2;
        ResourceType type = resourceInfo.getType();
        luckyCatCommonResourceLoader.getClass();
        XResourceFrom xResourceFrom = null;
        if (type != null) {
            int i = C1532260prp.LIZIZ[type.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    xResourceType = XResourceType.DISK;
                }
            } else {
                xResourceType = XResourceType.ASSET;
            }
        }
        xResourceLoadInfo.setResourceType(xResourceType);
        LuckyCatCommonResourceLoader luckyCatCommonResourceLoader2 = (LuckyCatCommonResourceLoader) aLambdaS113S1200000_31.l2;
        ResourceFrom from = resourceInfo.getFrom();
        luckyCatCommonResourceLoader2.getClass();
        if (from != null) {
            int i2 = C1532260prp.LIZ[from.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            xResourceFrom = XResourceFrom.BUILTIN;
                        }
                    } else {
                        xResourceFrom = XResourceFrom.CDN;
                    }
                } else {
                    xResourceFrom = XResourceFrom.BUILTIN;
                }
            } else {
                xResourceFrom = XResourceFrom.GECKO;
            }
        }
        xResourceLoadInfo.setResourceFrom(xResourceFrom);
        function1.invoke(xResourceLoadInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        ResourceInfo resourceInfo = (ResourceInfo) obj;
        Function1 function1 = (Function1) aLambdaS113S1200000_31.l1;
        Uri uri = Uri.parse(aLambdaS113S1200000_31.s0);
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(resUrl)");
        XResourceType xResourceType = null;
        XResourceLoadInfo xResourceLoadInfo = new XResourceLoadInfo(uri, null, null, null);
        xResourceLoadInfo.setResourcePath(resourceInfo.getFilePath());
        com.bytedance.ug.sdk.luckycat.lynx.behavior.LuckyCatXResourceLoader luckyCatXResourceLoader = (com.bytedance.ug.sdk.luckycat.lynx.behavior.LuckyCatXResourceLoader) aLambdaS113S1200000_31.l2;
        ResourceType type = resourceInfo.getType();
        luckyCatXResourceLoader.getClass();
        XResourceFrom xResourceFrom = null;
        if (type != null) {
            int i = C1532270prq.LIZIZ[type.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    xResourceType = XResourceType.DISK;
                }
            } else {
                xResourceType = XResourceType.ASSET;
            }
        }
        xResourceLoadInfo.setResourceType(xResourceType);
        com.bytedance.ug.sdk.luckycat.lynx.behavior.LuckyCatXResourceLoader luckyCatXResourceLoader2 = (com.bytedance.ug.sdk.luckycat.lynx.behavior.LuckyCatXResourceLoader) aLambdaS113S1200000_31.l2;
        ResourceFrom from = resourceInfo.getFrom();
        luckyCatXResourceLoader2.getClass();
        if (from != null) {
            int i2 = C1532270prq.LIZ[from.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            xResourceFrom = XResourceFrom.BUILTIN;
                        }
                    } else {
                        xResourceFrom = XResourceFrom.CDN;
                    }
                } else {
                    xResourceFrom = XResourceFrom.BUILTIN;
                }
            } else {
                xResourceFrom = XResourceFrom.GECKO;
            }
        }
        xResourceLoadInfo.setResourceFrom(xResourceFrom);
        function1.invoke(xResourceLoadInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        ResourceInfo resourceInfo = (ResourceInfo) obj;
        Function1 function1 = (Function1) aLambdaS113S1200000_31.l1;
        Uri uri = Uri.parse(aLambdaS113S1200000_31.s0);
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(resUrl)");
        XResourceType xResourceType = null;
        XResourceLoadInfo xResourceLoadInfo = new XResourceLoadInfo(uri, null, null, null);
        xResourceLoadInfo.setResourcePath(resourceInfo.getFilePath());
        com.bytedance.ug.sdk.luckycat.lynx.video.LuckyCatXResourceLoader luckyCatXResourceLoader = (com.bytedance.ug.sdk.luckycat.lynx.video.LuckyCatXResourceLoader) aLambdaS113S1200000_31.l2;
        ResourceType type = resourceInfo.getType();
        luckyCatXResourceLoader.getClass();
        XResourceFrom xResourceFrom = null;
        if (type != null) {
            int i = C1532290prs.LIZIZ[type.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    xResourceType = XResourceType.DISK;
                }
            } else {
                xResourceType = XResourceType.ASSET;
            }
        }
        xResourceLoadInfo.setResourceType(xResourceType);
        com.bytedance.ug.sdk.luckycat.lynx.video.LuckyCatXResourceLoader luckyCatXResourceLoader2 = (com.bytedance.ug.sdk.luckycat.lynx.video.LuckyCatXResourceLoader) aLambdaS113S1200000_31.l2;
        ResourceFrom from = resourceInfo.getFrom();
        luckyCatXResourceLoader2.getClass();
        if (from != null) {
            int i2 = C1532290prs.LIZ[from.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            xResourceFrom = XResourceFrom.BUILTIN;
                        }
                    } else {
                        xResourceFrom = XResourceFrom.CDN;
                    }
                } else {
                    xResourceFrom = XResourceFrom.BUILTIN;
                }
            } else {
                xResourceFrom = XResourceFrom.GECKO;
            }
        }
        xResourceLoadInfo.setResourceFrom(xResourceFrom);
        function1.invoke(xResourceLoadInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        byte[] bArrProvideBytes;
        Object obj2;
        long length;
        String strName;
        Response it = (Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IResLoaderDelegate iResLoaderDelegate = (IResLoaderDelegate) aLambdaS113S1200000_31.l2;
        if (iResLoaderDelegate != null) {
            String str = aLambdaS113S1200000_31.s0;
            C1528700pm5 c1528700pm5 = new C1528700pm5(it.getErrorInfo().toString(), it.isSucceed(), String.valueOf(it.getVersion()), it.provideBytes());
            String str2 = aLambdaS113S1200000_31.s0;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c1528700pm5.LJFF = str2;
            String filePath = it.getFilePath();
            String str3 = "";
            if (filePath == null) {
                filePath = "";
            }
            c1528700pm5.LJI = filePath;
            byte[] bArr = c1528700pm5.LIZ;
            if (bArr != null) {
                length = bArr.length;
            } else {
                length = -1;
            }
            c1528700pm5.LJII = length;
            com.bytedance.forest.model.ResourceFrom from = it.getFrom();
            if (from != null && (strName = from.name()) != null) {
                str3 = strName;
            }
            c1528700pm5.LJIIIIZZ = str3;
            c1528700pm5.LJIIIZ = it.LIZJ;
            iResLoaderDelegate.LIZ(str, c1528700pm5);
        }
        C1523420pdZ c1523420pdZ = (C1523420pdZ) aLambdaS113S1200000_31.l1;
        if (c1523420pdZ != null && (bArrProvideBytes = it.provideBytes()) != null && (obj2 = c1523420pdZ.LIZJ) != null) {
            c1523420pdZ.LIZIZ.LIZIZ(obj2, bArrProvideBytes);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) throws JSONException {
        String name;
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("btm", aLambdaS113S1200000_31.s0);
        jSONObject.put("jsb_name", "registerBtmPage");
        String pageUrl = HybridContainerContextManager.INSTANCE.getPageUrl(((XCoreBridgeMethod) aLambdaS113S1200000_31.l1).getContextProviderFactory());
        if (pageUrl != null) {
            jSONObject.put("url", pageUrl);
        }
        Activity activity = ActivityHelperKt.getActivity((View) ((Ref.ObjectRef) aLambdaS113S1200000_31.l2).element);
        if (activity != null) {
            name = activity.getClass().getName();
        } else {
            name = null;
        }
        jSONObject.put("activity_name", name);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) throws JSONException {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = LokiLogger.LIZ;
        LokiLogger.LIZIZ("DefaultSheoJSBHandler", "LokiBridge.call reject", it);
        C1575310qzG.LIZ(((C1575310qzG) aLambdaS113S1200000_31.l2).LIZ, aLambdaS113S1200000_31.s0, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("call_from", "sheo"), TuplesKt.to("msg", "LokiBridge call reject")));
        JSBResult jSBResult = (JSBResult) aLambdaS113S1200000_31.l1;
        ((C1575310qzG) aLambdaS113S1200000_31.l2).getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg", "can't handle");
        jSBResult.onResult(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        byte[] bArrProvideBytes;
        Object obj2;
        long length;
        String strName;
        Response it = (Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IResLoaderDelegate iResLoaderDelegate = (IResLoaderDelegate) aLambdaS113S1200000_31.l2;
        if (iResLoaderDelegate != null) {
            String str = aLambdaS113S1200000_31.s0;
            C1528700pm5 c1528700pm5 = new C1528700pm5(it.getErrorInfo().toString(), it.isSucceed(), String.valueOf(it.getVersion()), it.provideBytes());
            String str2 = aLambdaS113S1200000_31.s0;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c1528700pm5.LJFF = str2;
            String filePath = it.getFilePath();
            String str3 = "";
            if (filePath == null) {
                filePath = "";
            }
            c1528700pm5.LJI = filePath;
            byte[] bArr = c1528700pm5.LIZ;
            if (bArr != null) {
                length = bArr.length;
            } else {
                length = -1;
            }
            c1528700pm5.LJII = length;
            com.bytedance.forest.model.ResourceFrom from = it.getFrom();
            if (from != null && (strName = from.name()) != null) {
                str3 = strName;
            }
            c1528700pm5.LJIIIIZZ = str3;
            c1528700pm5.LJIIIZ = it.LIZJ;
            iResLoaderDelegate.LIZ(str, c1528700pm5);
        }
        C1523420pdZ c1523420pdZ = (C1523420pdZ) aLambdaS113S1200000_31.l1;
        if (c1523420pdZ != null && (bArrProvideBytes = it.provideBytes()) != null && (obj2 = c1523420pdZ.LIZJ) != null) {
            c1523420pdZ.LIZIZ.LIZIZ(obj2, bArrProvideBytes);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS113S1200000_31 aLambdaS113S1200000_31, Object obj) {
        int i;
        int i2;
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS113S1200000_31.l1;
        Uri uri = Uri.parse(aLambdaS113S1200000_31.s0);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        XResourceType xResourceType = null;
        XResourceLoadInfo xResourceLoadInfo = new XResourceLoadInfo(uri, null, null, null);
        DefaultXResourceLoader defaultXResourceLoader = (DefaultXResourceLoader) aLambdaS113S1200000_31.l2;
        xResourceLoadInfo.setResourcePath(it.getFilePath());
        ResourceType type = it.getType();
        defaultXResourceLoader.getClass();
        if (type == null) {
            i = -1;
        } else {
            i = C1532280prr.LIZIZ[type.ordinal()];
        }
        XResourceFrom xResourceFrom = null;
        if (i != 1) {
            if (i == 2) {
                xResourceType = XResourceType.DISK;
            }
        } else {
            xResourceType = XResourceType.ASSET;
        }
        xResourceLoadInfo.setResourceType(xResourceType);
        ResourceFrom from = it.getFrom();
        if (from != null && (i2 = C1532280prr.LIZ[from.ordinal()]) != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4 || i2 == 5) {
                            xResourceFrom = XResourceFrom.BUILTIN;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        xResourceFrom = XResourceFrom.CDN;
                    }
                } else {
                    xResourceFrom = XResourceFrom.BUILTIN;
                }
            } else {
                xResourceFrom = XResourceFrom.GECKO;
            }
        }
        xResourceLoadInfo.setResourceFrom(xResourceFrom);
        function1.invoke(xResourceLoadInfo);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1200000_31(com.bytedance.ug.sdk.luckycat.lynx.behavior.LuckyCatXResourceLoader luckyCatXResourceLoader, Function1 function1, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = luckyCatXResourceLoader;
        this.l1 = function1;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1200000_31(com.bytedance.ug.sdk.luckycat.lynx.video.LuckyCatXResourceLoader luckyCatXResourceLoader, Function1 function1, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = luckyCatXResourceLoader;
        this.l1 = function1;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1200000_31(LuckyCatCommonResourceLoader luckyCatCommonResourceLoader, Function1 function1, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = luckyCatCommonResourceLoader;
        this.l1 = function1;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1200000_31(LuckyCatXResourceLoader luckyCatXResourceLoader, Function1 function1, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = luckyCatXResourceLoader;
        this.l1 = function1;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS113S1200000_31(C1523840peF c1523840peF, AbstractC1523690pe0 abstractC1523690pe0, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1523840peF;
        this.l2 = abstractC1523690pe0;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS113S1200000_31(Map map, Map<String, Object> map2, Map<String, Long> map3, String str) {
        super(1);
        this.$t = str;
        this.l1 = map;
        this.l2 = map2;
        this.s0 = map3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS113S1200000_31(Function3 function3, Function3<? super Integer, ? super String, ? super String, Unit> function32, CardType cardType, String str) {
        super(1);
        this.$t = str;
        this.l1 = function3;
        this.l2 = function32;
        this.s0 = cardType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS113S1200000_31(Function3 function3, Function3<? super Integer, ? super String, ? super String, Unit> function32, com.bytedance.locallife.host.share.pdp.bulletservcie.CardType cardType, String str) {
        super(1);
        this.$t = str;
        this.l1 = function3;
        this.l2 = function32;
        this.s0 = cardType;
    }
}
