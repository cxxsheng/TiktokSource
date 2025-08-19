package com.ss.android.ugc.aweme.search.dynamic.core.lifecycle;

import X.C894320Yvz;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.forest.model.Response;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.xml.transform.Transformer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS113S1200000_31;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS6S2001000_50;
import kotlin.jvm.internal.ALambdaS82S1000000_31;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class RenderEngineLifecycle extends C894320Yvz {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(437));

    @Override // X.C894320Yvz
    public final void LIZIZ(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        LJIIL(new ALambdaS905S0100000_21(response, BuildConfig.VERSION_CODE));
    }

    public final void LJIILJJIL(IAnnieXLifeCycle iAnnieXLifeCycle) {
        ((CopyOnWriteArrayList) this.a.getValue()).remove(iAnnieXLifeCycle);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
        LJIIL(new ALambdaS934S0100000_50(annieXLynxView, BuildConfig.VERSION_CODE));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
        LJIIL(new ALambdaS934S0100000_50(annieXLynxView, 191));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
        LJIIL(new ALambdaS934S0100000_50(annieXLynxView, 192));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
        LJIIL(new ALambdaS934S0100000_50(annieXLynxView, 193));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
        LJIIL(new ALambdaS934S0100000_50(scrollInfo, 194));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
        LJIIL(new ALambdaS934S0100000_50(scrollInfo, 195));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateBundleReady(TemplateBundle templateBundle) {
        Intrinsics.checkNotNullParameter(templateBundle, "templateBundle");
        LJIIL(new ALambdaS915S0100000_31(templateBundle, 199));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingSetup(Map<String, Object> map) {
        LJIIL(new ALambdaS915S0100000_31(map, (Map<String, Object>) CameraPositionSearchWaitTime.DEFAULT));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final String shouldRedirectImageUrl(String str) {
        LJIIL(new ALambdaS82S1000000_31(str, 15));
        return null;
    }

    public final void LJI(IAnnieXLifeCycle iAnnieXLifeCycle) {
        if (iAnnieXLifeCycle != null && !((CopyOnWriteArrayList) this.a.getValue()).contains(iAnnieXLifeCycle)) {
            ((CopyOnWriteArrayList) this.a.getValue()).add(iAnnieXLifeCycle);
        }
    }

    public final void LJIIL(Function1<? super IAnnieXLifeCycle, ? extends Object> function1) {
        Iterator it = ((CopyOnWriteArrayList) this.a.getValue()).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNull(next);
            function1.invoke(next);
        }
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        LJIIL(new ALambdaS522S0200000_50(annieXLynxView, jSONObject, 43));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        LJIIL(new ALambdaS174S1100000_50(annieXLynxView, str, 19));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        LJIIL(new ALambdaS522S0200000_50(uri, annieXLynxView, 45));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        LJIIL(new ALambdaS522S0200000_50(uri, annieXLynxView, 46));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
        LJIIL(new ALambdaS174S1100000_50(annieXLynxView, str, 20));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
        LJIIL(new ALambdaS522S0200000_50(annieXLynxView, lynxError, 47));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        LJIIL(new ALambdaS522S0200000_50(annieXLynxView, jSONObject, 48));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        LJIIL(new ALambdaS522S0200000_50(uri, e, 44));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
        LJIIL(new ALambdaS174S1100000_50(annieXLynxView, str, 21));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onModuleMethodInvoked(String str, String str2, int i) {
        LJIIL(new ALambdaS6S2001000_50(str, str2, i, 0));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        LJIIL(new ALambdaS113S1200000_31((Map) map, (Map<String, Object>) map2, (Map<String, Long>) str, (String) 18));
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void loadImage(final Context context, final String str, final String str2, final float f, final float f2, final Transformer transformer, final ImageInterceptor.CompletionHandler handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        LJIIL(new Function1<IAnnieXLifeCycle, Unit>() { // from class: com.ss.android.ugc.aweme.search.dynamic.core.lifecycle.RenderEngineLifecycle.loadImage.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IAnnieXLifeCycle iAnnieXLifeCycle) {
                IAnnieXLifeCycle it = iAnnieXLifeCycle;
                Intrinsics.checkNotNullParameter(it, "it");
                it.loadImage(context, str, str2, f, f2, transformer, handler);
                return Unit.INSTANCE;
            }
        });
    }
}
