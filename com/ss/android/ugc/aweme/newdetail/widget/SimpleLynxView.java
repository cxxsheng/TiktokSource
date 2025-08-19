package com.ss.android.ugc.aweme.newdetail.widget;

import X.C028L;
import X.C0XNL;
import X.C1914810zoq;
import X.C1915340zph;
import X.C1915370zpk;
import X.C1GFB;
import X.InterfaceC1915360zpj;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.newdetail.mob.PoiCommonPerfMobManager;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class SimpleLynxView extends FrameLayout {
    public IPoiLynxKitDelegate a;
    public InterfaceC1915360zpj b;
    public String c;
    public boolean d;
    public final C1915370zpk e;

    public void LIZIZ(Js2NativeEvent jsEvent) {
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
    }

    public void LIZJ(String lynxUrl) {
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
        InterfaceC1915360zpj interfaceC1915360zpj = this.b;
        if (interfaceC1915360zpj != null) {
            linkedHashMap.putAll(interfaceC1915360zpj.LIZ());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.w.sim36", "com_ss_android_ugc_aweme_newdetail_widget_SimpleLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0zpk] */
    public SimpleLynxView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.e = new JsEventSubscriber() { // from class: X.0zpk
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                this.a.LIZIZ(jsEvent);
            }
        };
    }

    public final void LIZ(String str, String str2, String str3, Map<String, String> map, InterfaceC1915360zpj interfaceC1915360zpj) {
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
        this.b = interfaceC1915360zpj;
        this.c = str2;
        View viewRealView3 = null;
        String strLIZ = C028L.LIZ(str, map, null, 12);
        if (strLIZ == null) {
            strLIZ = str;
        }
        C1GFB c1gfb = C1GFB.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1gfb.getClass();
        CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFB.LIZLLL(jCurrentTimeMillis, strLIZ);
        if (this.a == null) {
            try {
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                CubeConfig cubeConfigLIZ = C1915340zph.LIZ((Activity) context, str3, C1914810zoq.LIZIZ());
                IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL = Cube.LIZLLL(cubeConfigLIZ, cubeInternalSchemaModelLIZLLL, System.currentTimeMillis());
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
                                PoiCommonPerfMobManager.LIZ();
                                iPoiLynxKitDelegateLIZLLL2 = Cube.LIZLLL(cubeConfigLIZ, null, System.currentTimeMillis());
                            }
                        }
                    }
                }
                Result.m1866constructorimpl(iPoiLynxKitDelegateLIZLLL2);
                obj = iPoiLynxKitDelegateLIZLLL2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.w.sim36", "glykidel2", "java/lang/Throwable", ProfileManager.VERSION);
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
        LIZJ(str);
        if (!this.d) {
            IPoiLynxKitDelegate iPoiLynxKitDelegate = this.a;
            if (iPoiLynxKitDelegate != null) {
                iPoiLynxKitDelegate.addCubeListener(new ICubeListener.Base() { // from class: X.0zpi
                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onFirstLoadPerfReady(CubeContext context2, JSONObject jSONObject) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onFirstScreen(CubeContext context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onLoadSuccess(CubeContext context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        this.a.getClass();
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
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

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onReceivedError(CubeContext context2, CubeLynxError cubeLynxError) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        super.onReceivedError(context2, cubeLynxError);
                        this.a.getClass();
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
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
            InterfaceC1915360zpj interfaceC1915360zpj2 = this.b;
            if (interfaceC1915360zpj2 != null && (globalProps = interfaceC1915360zpj2.getGlobalProps()) != null) {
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
            C1GFB c1gfb2 = C1GFB.LIZ;
            IPoiLynxKitDelegate iPoiLynxKitDelegate4 = this.a;
            if (iPoiLynxKitDelegate4 != null) {
                cubeConfig = iPoiLynxKitDelegate4.getCubeConfig();
            } else {
                cubeConfig = null;
            }
            c1gfb2.getClass();
            lynxParams.put("queryItems", C1GFB.LJIIIZ(cubeInternalSchemaModelLIZLLL, cubeConfig));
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
                iPoiLynxKitDelegate7.load(cubeInternalSchemaModelLIZLLL, new ALambdaS921S0100000_37(this, 413));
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
