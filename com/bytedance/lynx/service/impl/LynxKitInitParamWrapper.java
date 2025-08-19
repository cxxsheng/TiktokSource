package com.bytedance.lynx.service.impl;

import X.AbstractC1559250qZM;
import X.C1559240qZL;
import X.C1562610qem;
import X.C595800NIh;
import X.C595820NIj;
import X.C617190O2o;
import X.C617200O2p;
import X.C617440O3n;
import X.InterfaceC595830NIk;
import X.InterfaceC831960Wdb;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.base.HybridKitType;
import com.bytedance.lynx.hybrid.param.HybridSchemaParam;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.lynx.service.model.ILynxKitInitParam;
import com.bytedance.lynx.service.model.ILynxViewClient;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.Behavior;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LynxKitInitParamWrapper implements ILynxKitInitParam {
    public Map<String, List<Object>> LIZ;
    public final boolean LIZIZ;
    public HybridKitType LIZJ;
    public final C1562610qem LIZLLL;

    public LynxKitInitParamWrapper() {
        this(0);
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final boolean LIZJ() {
        return false;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final HybridSchemaParam LIZLLL() {
        return null;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final HybridKitType getType() {
        return this.LIZJ;
    }

    @Override // com.bytedance.lynx.service.model.ILynxKitInitParam
    public final InterfaceC831960Wdb LIZ() {
        return this.LIZLLL.LJIIIZ;
    }

    @Override // com.bytedance.lynx.service.model.ILynxKitInitParam
    public final HybridSchemaParam LJIIIIZZ() {
        return this.LIZLLL.LJIIJ;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final Uri getLoadUri() {
        return this.LIZLLL.LJJ;
    }

    @Override // com.bytedance.lynx.service.model.ILynxKitInitParam
    public final Map<String, Object> LJIIJ() {
        Map<String, Object> globalProps = this.LIZLLL.LJIILLIIL;
        Intrinsics.checkExpressionValueIsNotNull(globalProps, "globalProps");
        return globalProps;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final Map<String, Object> LJIIL() {
        Map<String, Object> globalProps = this.LIZLLL.LJIILLIIL;
        Intrinsics.checkExpressionValueIsNotNull(globalProps, "globalProps");
        return globalProps;
    }

    @Override // com.bytedance.lynx.service.model.ILynxKitInitParam
    public final void LJIILJJIL() {
        TemplateData templateData;
        C617200O2p c617200O2p = this.LIZLLL.LJIJJ;
        if (c617200O2p != null && (templateData = c617200O2p.LIZ) != null) {
            templateData.markReadOnly();
        }
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final void LJIIJJI(HybridKitType hybridKitType) {
        this.LIZJ = hybridKitType;
    }

    @Override // com.bytedance.lynx.service.model.ILynxKitInitParam
    public final void LJI(Integer num) {
        this.LIZLLL.LJFF = num;
    }

    @Override // com.bytedance.lynx.service.model.ILynxKitInitParam
    public final void LJII(Integer num) {
        this.LIZLLL.LJI = num;
    }

    @Override // com.bytedance.lynx.service.model.ILynxKitInitParam
    public final void setCacheScreenSize(boolean z) {
        this.LIZLLL.LJIILJJIL = z;
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final void setGlobalProps(Map<String, ? extends Object> map) {
        this.LIZLLL.setGlobalProps(map);
    }

    @Override // com.bytedance.lynx.hybrid.IKitInitParam
    public final void setLoadUri(Uri uri) {
        this.LIZLLL.LJJ = uri;
    }

    @Override // com.bytedance.lynx.service.model.ILynxKitInitParam
    public final void addLynxClientDelegate(final ILynxViewClient iLynxViewClient) {
        C1562610qem c1562610qem = this.LIZLLL;
        ((ArrayList) c1562610qem.LJIIZILJ).add(new LynxViewClient() { // from class: X.1GET
            @Override // com.lynx.tasm.LynxViewClient
            public final void onDestroy() {
                iLynxViewClient.onDestroy();
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onFirstScreen() {
                iLynxViewClient.onFirstScreen();
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onLoadSuccess() {
                iLynxViewClient.onLoadSuccess();
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onPageUpdate() {
                iLynxViewClient.onPageUpdate();
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onRuntimeReady() {
                iLynxViewClient.onRuntimeReady();
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onFirstLoadPerfReady(LynxPerfMetric lynxPerfMetric) {
                iLynxViewClient.onFirstLoadPerfReady();
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onLoadFailed(String str) {
                iLynxViewClient.onLoadFailed(str);
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onPageStart(String str) {
                iLynxViewClient.onPageStart(str);
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onReceivedError(String str) {
                iLynxViewClient.onReceivedError(str);
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onTimingSetup(Map<String, Object> map) {
                iLynxViewClient.onTimingSetup(map);
            }

            @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
            public final void onReceivedError(LynxError lynxError) {
                LynxServiceError lynxServiceError;
                if (lynxError == null) {
                    lynxServiceError = null;
                } else {
                    int errorCode = lynxError.getErrorCode();
                    String msg = lynxError.getMsg();
                    Intrinsics.checkExpressionValueIsNotNull(msg, "error.msg");
                    lynxServiceError = new LynxServiceError(errorCode, msg);
                }
                iLynxViewClient.onReceivedError(lynxServiceError);
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onTimingUpdate(Map<String, ? extends Object> map, Map<String, Long> map2, String str) {
                iLynxViewClient.onTimingUpdate(map, map2, str);
            }
        });
    }

    public LynxKitInitParamWrapper(int i) {
        C1562610qem c1562610qem = new C1562610qem();
        this.LIZLLL = c1562610qem;
        this.LIZIZ = true;
        this.LIZJ = c1562610qem.LIZ;
    }

    @Override // com.bytedance.lynx.service.model.ILynxKitInitParam
    public final void LIZIZ(final Map<String, List<Object>> map) {
        this.LIZ = map;
        if (!map.isEmpty()) {
            this.LIZLLL.LJIIIIZZ = new Function1<LynxViewBuilder, Unit>() { // from class: com.bytedance.lynx.service.impl.LynxKitInitParamWrapper$addCustomInitAction$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LynxViewBuilder lynxViewBuilder) throws SecurityException {
                    LynxViewBuilder lynxViewBuilder2 = lynxViewBuilder;
                    HashMap map2 = new HashMap(map);
                    Method[] declaredMethods = LynxViewBuilder.class.getDeclaredMethods();
                    Intrinsics.checkExpressionValueIsNotNull(declaredMethods, "clz.declaredMethods");
                    for (Method it : declaredMethods) {
                        if (map2.isEmpty()) {
                            break;
                        }
                        Intrinsics.checkExpressionValueIsNotNull(it, "it");
                        String name = it.getName();
                        if (map2.containsKey(name)) {
                            try {
                                Collection collection = (Collection) map2.get(name);
                                if (collection != null && !collection.isEmpty()) {
                                    Object obj = map2.get(name);
                                    if (obj == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(obj, "tmpActionList[methodName]!!");
                                    Object[] array = ((List) obj).toArray(new Object[0]);
                                    if (array != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(it, lynxViewBuilder2, Arrays.copyOf(array, array.length));
                                    } else {
                                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                                    }
                                } else {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(it, lynxViewBuilder2, new Object[0]);
                                }
                                map2.remove(name);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ly.se.im.LynxKitInitParamWrapper$addCustomInitAction$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                C595820NIj.LIZJ(th, "CustomInitAction exception", 4);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
        } else {
            this.LIZLLL.LJIIIIZZ = null;
        }
    }

    @Override // com.bytedance.lynx.service.model.ILynxKitInitParam
    public final void LJ(Integer num) {
        C1562610qem c1562610qem = this.LIZLLL;
        if (c1562610qem.LJIJJLI == null) {
            c1562610qem.LJIJJLI = new C617440O3n();
        }
        C617440O3n c617440O3n = this.LIZLLL.LJIJJLI;
        if (c617440O3n != null) {
            c617440O3n.LIZIZ = num;
        }
    }

    @Override // com.bytedance.lynx.service.model.ILynxKitInitParam
    public final void LJFF(String str) {
        TemplateData templateData;
        TemplateData templateDataFromString = TemplateData.fromString(str);
        Intrinsics.checkExpressionValueIsNotNull(templateDataFromString, "TemplateData.fromString(json)");
        C617200O2p c617200O2p = this.LIZLLL.LJIJJ;
        if (c617200O2p != null && (templateData = c617200O2p.LIZ) != null) {
            templateData.updateWithTemplateData(templateDataFromString);
        }
    }

    @Override // com.bytedance.lynx.service.model.ILynxKitInitParam
    public final void setInitDataFromString(String str) {
        C1562610qem c1562610qem = this.LIZLLL;
        C617200O2p c617200O2p = new C617200O2p();
        TemplateData templateDataFromString = TemplateData.fromString(str);
        Intrinsics.checkExpressionValueIsNotNull(templateDataFromString, "TemplateData.fromString(json)");
        c617200O2p.LIZ = templateDataFromString;
        c1562610qem.LJIJJ = c617200O2p;
    }

    @Override // com.bytedance.lynx.service.model.ILynxKitInitParam
    public final void updateInitDataFromMap(Map<String, ? extends Object> map) {
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                C617200O2p c617200O2p = this.LIZLLL.LJIJJ;
                if (c617200O2p != null) {
                    c617200O2p.LIZ.put((String) entry.getKey(), C617190O2o.LIZ(entry.getValue()));
                }
            }
        }
    }

    @Override // com.bytedance.lynx.service.model.ILynxKitInitParam
    public final void LJIILIIL(List<Object> list) {
        if (list.isEmpty()) {
            return;
        }
        C1562610qem c1562610qem = this.LIZLLL;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            try {
                if (obj instanceof Behavior) {
                    arrayList.add(obj);
                } else if (obj instanceof AbstractC1559250qZM) {
                    C1559240qZL.LIZ.getClass();
                    arrayList.add(C1559240qZL.LIZ((AbstractC1559250qZM) obj));
                } else {
                    InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                    C595820NIj.LIZIZ("invalid behavior type", LogLevel.W, null, 4);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.se.im.LynxKitInitParamWrapper", "addBehaviors", "java/lang/Throwable", ProfileManager.VERSION);
                C595820NIj.LIZJ(th, "addBehaviors", 4);
                C595820NIj.LIZIZ("invalid behavior type", LogLevel.W, null, 4);
            }
        }
        if (c1562610qem.LJIJI == null) {
            c1562610qem.LJIJI = new ArrayList();
        }
        List<Behavior> list2 = c1562610qem.LJIJI;
        if (list2 != null) {
            list2.addAll(arrayList);
        }
    }

    @Override // com.bytedance.lynx.service.model.ILynxKitInitParam
    public final void LJIIIZ(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        C1562610qem c1562610qem = this.LIZLLL;
        Boolean boolValueOf = Boolean.valueOf(z4);
        c1562610qem.LIZJ = str;
        c1562610qem.LIZIZ = C595800NIh.LIZIZ(boolValueOf, str, z, z2, z3);
    }
}
