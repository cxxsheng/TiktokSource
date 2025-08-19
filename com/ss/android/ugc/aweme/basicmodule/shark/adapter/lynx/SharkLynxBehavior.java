package com.ss.android.ugc.aweme.basicmodule.shark.adapter.lynx;

import X.AbstractC992620bpR;
import X.C992540bpJ;
import X.InterfaceC992690bpY;
import X.InterfaceC992780bph;
import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Callback;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.ui.SharkContainerView;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "行业频道前端新页面已不使用该组件")
/* loaded from: classes17.dex */
public final class SharkLynxBehavior extends LynxUI<SharkContainerView> {
    public String a;
    public WeakReference<SharkContainerView> b;

    public SharkLynxBehavior(LynxContext lynxContext) {
        super(lynxContext);
        this.a = "default";
    }

    @LynxProp(name = "init-data")
    public final void setInitData(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set init data ");
        sb.append(str);
        StringBuilderCache.release(sb);
        if (str != null) {
            ((InterfaceC992780bph) this.mView).LIZIZ(this.a, str, null, null);
        }
    }

    @LynxProp(name = "scheme")
    public final void setScheme(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set scheme ");
        sb.append(str);
        StringBuilderCache.release(sb);
        if (str == null) {
            str = "";
        }
        this.a = str;
    }

    @LynxUIMethod
    public final void update(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call update ");
        sb.append(callback);
        StringBuilderCache.release(sb);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        final ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(this, 189);
        final AFLambdaS381S0000000_23 aFLambdaS381S0000000_23 = AFLambdaS381S0000000_23.get$arr$(117);
        LynxElementAdapter lynxElementAdapter = new LynxElementAdapter() { // from class: X.0bq7
            @Override // com.ss.android.ugc.aweme.basicmodule.shark.adapter.lynx.LynxElementAdapter
            public final void LJI(C993090bqC element, C996690bw0 c996690bw0) {
                SharkContainerView sharkContainerView;
                SharkContainerView sharkContainerView2;
                AbstractC992620bpR globalConfig;
                C992610bpQ c992610bpQ;
                View view;
                Intrinsics.checkNotNullParameter(element, "element");
                if (this.LIZ && this.LIZIZ) {
                    WeakReference<SharkContainerView> weakReference = this.LIZJ.b;
                    View view2 = null;
                    if (weakReference != null && (sharkContainerView2 = weakReference.get()) != null && (globalConfig = sharkContainerView2.getGlobalConfig()) != null && (c992610bpQ = globalConfig.LJII) != null) {
                        String strLIZ = C992610bpQ.LIZ(element);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("读取缓存 id=");
                        sb.append(strLIZ);
                        StringBuilderCache.release(sb);
                        WeakReference<View> weakReference2 = c992610bpQ.LIZJ.get(strLIZ);
                        if (weakReference2 != null) {
                            view = weakReference2.get();
                        } else {
                            view = null;
                        }
                        if (view instanceof C996690bw0) {
                            view2 = view;
                        }
                    }
                    final boolean z = !Intrinsics.areEqual(view2, c996690bw0);
                    WeakReference<SharkContainerView> weakReference3 = this.LIZJ.b;
                    if (weakReference3 != null && (sharkContainerView = weakReference3.get()) != null) {
                        sharkContainerView.LJFF(element.LJI(), new InterfaceC978770bT6(z) { // from class: X.0bqK
                            public final Object LIZ;

                            @Override // X.InterfaceC978770bT6
                            public final String getName() {
                                return "ls_shark_card_show";
                            }

                            @Override // X.InterfaceC978770bT6
                            public final Object getParams() {
                                return this.LIZ;
                            }

                            {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("is_cold_launch", z);
                                this.LIZ = jSONObject;
                            }
                        });
                    }
                    this.LIZIZ = false;
                }
            }
        };
        C992540bpJ c992540bpJ = new C992540bpJ();
        c992540bpJ.LJI.LIZ = false;
        c992540bpJ.LIZ = "shark_lynx";
        c992540bpJ.LJIIIIZZ = new InterfaceC992690bpY() { // from class: X.0bqE
            @Override // X.InterfaceC992740bpd
            public final Map<String, ? extends Object> LIZIZ(AbsElement card) {
                Intrinsics.checkNotNullParameter(card, "card");
                return aLambdaS907S0100000_23.invoke(card);
            }

            @Override // X.InterfaceC992690bpY
            public final boolean LIZ(AbsElement<?> card) {
                Intrinsics.checkNotNullParameter(card, "card");
                return aFLambdaS381S0000000_23.invoke(card).booleanValue();
            }
        };
        c992540bpJ.LIZIZ(lynxElementAdapter);
        AbstractC992620bpR abstractC992620bpR = new AbstractC992620bpR() { // from class: X.0bqZ
        };
        String str = c992540bpJ.LIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        abstractC992620bpR.LIZ = str;
        SharkContainerView sharkContainerViewLIZ = c992540bpJ.LIZ(context, abstractC992620bpR);
        this.b = new WeakReference<>(sharkContainerViewLIZ);
        return sharkContainerViewLIZ;
    }
}
