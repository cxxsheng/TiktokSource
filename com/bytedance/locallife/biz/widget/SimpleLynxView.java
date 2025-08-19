package com.bytedance.locallife.biz.widget;

import X.C028M;
import X.C0XNL;
import X.C1539820q41;
import X.C1909630zgU;
import X.C1915320zpf;
import X.C1915410zpo;
import X.C1GFA;
import X.InterfaceC1915310zpe;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.CubeContext;
import com.bytedance.locallife.cube.api.config.CubeInitConfig;
import com.bytedance.locallife.cube.api.config.LynxInitConfig;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import com.bytedance.locallife.cube.api.i.ICubeListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.cube.api.model.CubeLynxError;
import com.bytedance.locallife.cube.api.model.DelegateStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.jsbridge.LynxModule;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS33S2000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class SimpleLynxView extends FrameLayout {
    public IPoiLynxKitDelegate a;
    public InterfaceC1915310zpe b;
    public String c;
    public boolean d;
    public final C1915320zpf e;

    public void LIZJ(Js2NativeEvent jsEvent) {
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
    }

    public void LIZLLL(String lynxUrl) {
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
    }

    public final IPoiLynxKitDelegate getDelegate() {
        return this.a;
    }

    public final JsEventSubscriber getJsEventSubscriber() {
        return this.e;
    }

    public Map<String, Object> getLynxParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.c;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("raw_data", str);
        InterfaceC1915310zpe interfaceC1915310zpe = this.b;
        if (interfaceC1915310zpe != null) {
            linkedHashMap.putAll(interfaceC1915310zpe.LIZ());
        }
        return linkedHashMap;
    }

    public final void setDelegate(IPoiLynxKitDelegate iPoiLynxKitDelegate) {
        this.a = iPoiLynxKitDelegate;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.biz.w.sim36", "com_bytedance_locallife_biz_widget_SimpleLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0zpf] */
    public SimpleLynxView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.e = new JsEventSubscriber() { // from class: X.0zpf
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                this.a.LIZJ(jsEvent);
            }
        };
    }

    public static CubeConfig LIZIZ(SimpleLynxView simpleLynxView, Activity activity, String str, Map map) {
        simpleLynxView.getClass();
        CubeConfig cubeConfig = new CubeConfig(activity, "cube_poi_detail", new CubeInitConfig(null, null), new LynxInitConfig(null, null, null, null, false, false, null, false, false, null, false, false, C1539820q41.LIZIZ(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
        C1915410zpo.LIZ(cubeConfig, new ALambdaS33S2000000_37("poi_detail_ng", str, 4));
        C1915410zpo.LIZIZ(cubeConfig, new ALambdaS921S0100000_37(map, (Map<String, Pair<Class<? extends LynxModule>, Object>>) 238));
        return cubeConfig;
    }

    public final void LIZ(String str, String str2, String str3, Map<String, String> map, InterfaceC1915310zpe interfaceC1915310zpe) {
        Object obj;
        DelegateStatus delegateStatusLIZ;
        DelegateStatus delegateStatusLIZ2;
        CubeContext cubeContext;
        CubeContext cubeContext2;
        DelegateStatus delegateStatusLIZ3;
        View viewRealView;
        CubeConfig cubeConfig;
        View viewRealView2;
        CubeContext cubeContext3;
        Map<String, Object> globalProps;
        if (str == null) {
            return;
        }
        this.b = interfaceC1915310zpe;
        this.c = str2;
        String strLIZ = C028M.LIZ(str, map);
        if (strLIZ == null) {
            strLIZ = str;
        }
        C1GFA c1gfa = C1GFA.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1gfa.getClass();
        CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFA.LIZLLL(jCurrentTimeMillis, strLIZ);
        View viewRealView3 = null;
        if (this.a == null) {
            try {
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                CubeConfig cubeConfigLIZIZ = LIZIZ(this, (Activity) context, str3, C1909630zgU.LIZIZ());
                IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL = Cube.LIZLLL(cubeConfigLIZIZ, cubeInternalSchemaModelLIZLLL, System.currentTimeMillis());
                String schema = cubeInternalSchemaModelLIZLLL.getSchema();
                IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL2 = iPoiLynxKitDelegateLIZLLL;
                if (schema != null) {
                    iPoiLynxKitDelegateLIZLLL2 = iPoiLynxKitDelegateLIZLLL;
                    if (!StringsKt__StringsKt.isBlank(schema)) {
                        if (iPoiLynxKitDelegateLIZLLL == null || (cubeContext2 = iPoiLynxKitDelegateLIZLLL.getCubeContext()) == null) {
                            delegateStatusLIZ = null;
                        } else {
                            delegateStatusLIZ = cubeContext2.LIZ();
                        }
                        iPoiLynxKitDelegateLIZLLL2 = iPoiLynxKitDelegateLIZLLL;
                        if (delegateStatusLIZ != DelegateStatus.SUCCESS) {
                            if (iPoiLynxKitDelegateLIZLLL != null && (cubeContext = iPoiLynxKitDelegateLIZLLL.getCubeContext()) != null) {
                                delegateStatusLIZ2 = cubeContext.LIZ();
                            } else {
                                delegateStatusLIZ2 = null;
                            }
                            iPoiLynxKitDelegateLIZLLL2 = iPoiLynxKitDelegateLIZLLL;
                            if (delegateStatusLIZ2 != DelegateStatus.INIT) {
                                iPoiLynxKitDelegateLIZLLL2 = Cube.LIZLLL(cubeConfigLIZIZ, null, System.currentTimeMillis());
                            }
                        }
                    }
                }
                Result.m1866constructorimpl(iPoiLynxKitDelegateLIZLLL2);
                obj = iPoiLynxKitDelegateLIZLLL2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.biz.w.sim36", "glykidel2", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            this.a = (IPoiLynxKitDelegate) obj2;
        }
        if (this.a == null) {
            return;
        }
        LIZLLL(str);
        if (!this.d) {
            IPoiLynxKitDelegate iPoiLynxKitDelegate = this.a;
            if (iPoiLynxKitDelegate != null) {
                iPoiLynxKitDelegate.addCubeListener(new ICubeListener.Base() { // from class: X.0zpd
                    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                    public final void onFirstLoadPerfReady(CubeContext context2, JSONObject jSONObject) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                    }

                    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                    public final void onFirstScreen(CubeContext context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                    }

                    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                    public final void onLoadSuccess(CubeContext context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        this.a.getClass();
                    }

                    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                    public final void onPageUpdate(CubeContext context2) {
                        IPoiLynxKitDelegate delegate;
                        View viewRealView4;
                        View viewRealView5;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        IPoiLynxKitDelegate delegate2 = this.a.getDelegate();
                        if ((delegate2 != null && (viewRealView5 = delegate2.realView()) != null && viewRealView5.getVisibility() == 0) || (delegate = this.a.getDelegate()) == null || (viewRealView4 = delegate.realView()) == null) {
                            return;
                        }
                        viewRealView4.setVisibility(0);
                    }

                    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                    public final void onReceivedError(CubeContext context2, CubeLynxError cubeLynxError) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        super.onReceivedError(context2, cubeLynxError);
                        this.a.getClass();
                    }

                    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                    public final void onLoadUriFailed(String uri, CubeContext context2, Throwable cause) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(cause, "cause");
                        super.onLoadUriFailed(uri, context2, cause);
                    }
                });
            }
            this.d = true;
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.a;
        if (iPoiLynxKitDelegate2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("appTheme", "light");
            InterfaceC1915310zpe interfaceC1915310zpe2 = this.b;
            if (interfaceC1915310zpe2 != null && (globalProps = interfaceC1915310zpe2.getGlobalProps()) != null) {
                linkedHashMap.putAll(globalProps);
            }
            iPoiLynxKitDelegate2.updateGlobalProps(linkedHashMap, cubeInternalSchemaModelLIZLLL);
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegate3 = this.a;
        if (iPoiLynxKitDelegate3 != null && (cubeContext3 = iPoiLynxKitDelegate3.getCubeContext()) != null) {
            delegateStatusLIZ3 = cubeContext3.LIZ();
        } else {
            delegateStatusLIZ3 = null;
        }
        if (delegateStatusLIZ3 == DelegateStatus.SUCCESS) {
            Map<String, Object> lynxParams = getLynxParams();
            C1GFA c1gfa2 = C1GFA.LIZ;
            IPoiLynxKitDelegate iPoiLynxKitDelegate4 = this.a;
            if (iPoiLynxKitDelegate4 != null) {
                cubeConfig = iPoiLynxKitDelegate4.getCubeConfig();
            } else {
                cubeConfig = null;
            }
            c1gfa2.getClass();
            lynxParams.put("queryItems", C1GFA.LJIIIZ(cubeInternalSchemaModelLIZLLL, cubeConfig));
            IPoiLynxKitDelegate iPoiLynxKitDelegate5 = this.a;
            if (iPoiLynxKitDelegate5 != null) {
                IPoiLynxKitDelegate.DefaultImpls.updateData$default(iPoiLynxKitDelegate5, cubeInternalSchemaModelLIZLLL, lynxParams, null, 4, null);
            }
            IPoiLynxKitDelegate iPoiLynxKitDelegate6 = this.a;
            if (iPoiLynxKitDelegate6 != null && (viewRealView2 = iPoiLynxKitDelegate6.realView()) != null) {
                viewRealView2.setVisibility(4);
            }
        } else {
            IPoiLynxKitDelegate iPoiLynxKitDelegate7 = this.a;
            if (iPoiLynxKitDelegate7 != null) {
                iPoiLynxKitDelegate7.load(cubeInternalSchemaModelLIZLLL, new ALambdaS921S0100000_37(this, 239));
            }
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegate8 = this.a;
        if (iPoiLynxKitDelegate8 == null || (viewRealView = iPoiLynxKitDelegate8.realView()) == null || viewRealView.getParent() == null) {
            IPoiLynxKitDelegate iPoiLynxKitDelegate9 = this.a;
            if (iPoiLynxKitDelegate9 != null) {
                viewRealView3 = iPoiLynxKitDelegate9.realView();
            }
            addView(viewRealView3);
        }
    }
}
