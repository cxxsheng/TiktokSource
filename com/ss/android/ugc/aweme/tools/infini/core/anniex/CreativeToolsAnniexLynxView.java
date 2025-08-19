package com.ss.android.ugc.aweme.tools.infini.core.anniex;

import X.AbstractC764190Tra;
import X.C0XNL;
import X.C1013500cN7;
import X.C765500Tth;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.BugfixLynxContainerBackupInitSwitch;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.core.anniex.CreativeToolsAnniexLynxView;
import defpackage.v2;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS23S2000000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class CreativeToolsAnniexLynxView extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public boolean a;
    public boolean b;
    public boolean c;
    public AnnieXLynxView d;
    public final List<Pair<String, JSONObject>> e;

    public final AnnieXLynxView getLynxView() {
        return this.d;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.ann1.CreativeToolsAnniexLynxView", "com_ss_android_ugc_aweme_tools_infini_core_anniex_CreativeToolsAnniexLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeToolsAnniexLynxView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new ArrayList();
    }

    public final void LIZIZ(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (this.c) {
            C1013500cN7 c1013500cN7 = C1013500cN7.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendEvent: send event eventName=");
            sb.append(eventName);
            sb.append(", params=");
            sb.append(jSONObject);
            ToolsLogUtil.i(c1013500cN7, StringBuilderCache.release(sb));
            AnnieXLynxView annieXLynxView = this.d;
            if (annieXLynxView != null) {
                annieXLynxView.sendEvent(eventName, jSONObject, true);
                return;
            }
            return;
        }
        C1013500cN7 c1013500cN72 = C1013500cN7.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sendEvent: pending event eventName=");
        sb2.append(eventName);
        sb2.append(", params=");
        sb2.append(jSONObject);
        ToolsLogUtil.i(c1013500cN72, StringBuilderCache.release(sb2));
        ((ArrayList) this.e).add(new Pair(eventName, jSONObject));
    }

    public final void LIZ(final String url, final AbstractC764190Tra enterFromScene, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(enterFromScene, "enterFromScene");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C1013500cN7 c1013500cN7 = C1013500cN7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load: url=");
        sb.append(url);
        sb.append(", enterFromScene=");
        sb.append(enterFromScene);
        ToolsLogUtil.i(c1013500cN7, StringBuilderCache.release(sb));
        if (!this.a && !this.b) {
            if (url.length() == 0) {
                ToolsLogUtil.i(c1013500cN7, "load: url is empty");
                return;
            }
            ToolsLogUtil.i(c1013500cN7, "load: start");
            if (((Boolean) BugfixLynxContainerBackupInitSwitch.LIZ.getValue()).booleanValue()) {
                AnnieX.INSTANCE.ensureLynxInitialized(C765500Tth.LIZIZ());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LynxViewBuilderParams.Companion companion = LynxViewBuilderParams.Companion;
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("default_bid", linkedHashMap, companion.parseUri(uri), false);
            String strEncode = URLEncoder.encode(url, "UTF-8");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aweme://lynxview/?surl=");
            sb2.append(strEncode);
            Uri uri2 = Uri.parse(StringBuilderCache.release(sb2));
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
            AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uri2, true, null, null, enterFromScene.LIZ);
            AnnieX annieX = AnnieX.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(annieX, context, annieXLynxModelBuild);
            IAnnieXLifeCycle iAnnieXLifeCycle = new IAnnieXLifeCycle() { // from class: X.0cN6
                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                    IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                    IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                    IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                    IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                    IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                    IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onTimingSetup(Map<String, Object> map) {
                    IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final String shouldRedirectImageUrl(String str) {
                    return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                    C1013500cN7 c1013500cN72 = C1013500cN7.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onRuntimeReady: ");
                    sb3.append(annieXLynxView);
                    ToolsLogUtil.i(c1013500cN72, StringBuilderCache.release(sb3));
                    this.a.c = true;
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(this.a.e);
                    ((ArrayList) this.a.e).clear();
                    CreativeToolsAnniexLynxView creativeToolsAnniexLynxView = this.a;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        C1013500cN7 c1013500cN73 = C1013500cN7.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("sendPendingEvents: ");
                        sb4.append(pair);
                        ToolsLogUtil.i(c1013500cN73, StringBuilderCache.release(sb4));
                        creativeToolsAnniexLynxView.LIZIZ((String) pair.getFirst(), (JSONObject) pair.getSecond());
                    }
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                    IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadStart(Uri uri3, AnnieXLynxView annieXLynxView) {
                    IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri3, annieXLynxView);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                    IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
                    IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                    IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                    IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onTemplateReady(final String resFrom, final boolean z) {
                    Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                    IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, resFrom, z);
                    CreativeMonitorExperiment.LJII("tool_performance_studio_lynx_perf", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.core.anniex.AnniexLynxMobUtils$mobLynxPerf$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                            EventMapBuilder creativeMobEvent = eventMapBuilder;
                            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                            creativeMobEvent.appendParam("resFrom", resFrom);
                            creativeMobEvent.appendParam("isFromMemory", Boolean.valueOf(z));
                            return Unit.INSTANCE;
                        }
                    });
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadFail(Uri uri3, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri3, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    C1013500cN7 c1013500cN72 = C1013500cN7.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onLoadFail: ");
                    sb3.append(uri3);
                    sb3.append(", e");
                    ToolsLogUtil.e(c1013500cN72, StringBuilderCache.release(sb3));
                    CreativeToolsAnniexLynxView creativeToolsAnniexLynxView = this.a;
                    creativeToolsAnniexLynxView.a = false;
                    creativeToolsAnniexLynxView.b = false;
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                    C1013500cN7 c1013500cN72 = C1013500cN7.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onLoadFailed: ");
                    sb3.append(annieXLynxView);
                    sb3.append(' ');
                    sb3.append(str);
                    ToolsLogUtil.e(c1013500cN72, StringBuilderCache.release(sb3));
                    CreativeToolsAnniexLynxView creativeToolsAnniexLynxView = this.a;
                    creativeToolsAnniexLynxView.a = false;
                    creativeToolsAnniexLynxView.b = false;
                    String url2 = url;
                    String errorMsg = String.valueOf(str);
                    Intrinsics.checkNotNullParameter(url2, "url");
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    CreativeMonitorExperiment.LJII("tool_performance_studio_lynx_load_fail", new ALambdaS23S2000000_16(url2, errorMsg, 12));
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadUriSuccess(Uri uri3, AnnieXLynxView annieXLynxView) {
                    C1013500cN7 c1013500cN72 = C1013500cN7.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onLoadUriSuccess: ");
                    sb3.append(uri3);
                    sb3.append(' ');
                    sb3.append(annieXLynxView);
                    ToolsLogUtil.i(c1013500cN72, StringBuilderCache.release(sb3));
                    CreativeToolsAnniexLynxView creativeToolsAnniexLynxView = this.a;
                    creativeToolsAnniexLynxView.a = false;
                    creativeToolsAnniexLynxView.b = true;
                    final String url2 = url;
                    final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    final String bid = enterFromScene.LIZIZ;
                    Intrinsics.checkNotNullParameter(url2, "url");
                    Intrinsics.checkNotNullParameter(bid, "bid");
                    CreativeMonitorExperiment.LJII("tool_performance_studio_lynx_load_duration", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.core.anniex.AnniexLynxMobUtils$mobLoadLynxDuration$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                            EventMapBuilder creativeMobEvent = eventMapBuilder;
                            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                            creativeMobEvent.appendParam("url", url2);
                            creativeMobEvent.appendParam("duration", jCurrentTimeMillis2);
                            creativeMobEvent.appendParam("bid", bid);
                            return Unit.INSTANCE;
                        }
                    });
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onModuleMethodInvoked(String str, String str2, int i) {
                    IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                    IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void loadImage(Context context2, String str, String str2, float f2, float f3, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                    IAnnieXLifeCycle.DefaultImpls.loadImage(this, context2, str, str2, f2, f3, transformer, completionHandler);
                }
            };
            this.a = true;
            this.b = false;
            annieXLynxViewCreateLynxView.load(annieXLynxModelBuild, null, iAnnieXLifeCycle);
            addView(annieXLynxViewCreateLynxView, new FrameLayout.LayoutParams(-1, -1));
            this.d = annieXLynxViewCreateLynxView;
            ToolsLogUtil.i(c1013500cN7, "load: finish");
            return;
        }
        ToolsLogUtil.i(c1013500cN7, "load: already loading or succcess");
    }
}
