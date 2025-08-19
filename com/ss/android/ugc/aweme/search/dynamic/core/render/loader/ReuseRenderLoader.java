package com.ss.android.ugc.aweme.search.dynamic.core.render.loader;

import X.AbstractC894190Yvm;
import X.C1186340grt;
import X.C893570Yum;
import X.C893950YvO;
import X.C894120Yvf;
import X.C894160Yvj;
import X.C894280Yvv;
import X.InterfaceC894070Yva;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.service.base.IGlobalPropsInjectService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.search.dynamic.ab.SearchLynxRecycledSimplifySwitch;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class ReuseRenderLoader implements InterfaceC894070Yva {
    public final C894160Yvj a;
    public boolean b;
    public String c;
    public ReuseMethod d;

    @Override // X.InterfaceC894070Yva
    public final void AR() {
    }

    @Override // X.InterfaceC894070Yva
    public final void onViewDetached() {
    }

    @Override // X.InterfaceC894070Yva
    public final String Pt() {
        return this.c;
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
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
    public final void onTimingSetup(Map<String, Object> map) {
        IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
        this.b = false;
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
        this.b = false;
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final String shouldRedirectImageUrl(String str) {
        return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
    }

    public ReuseRenderLoader(C894160Yvj renderOwner) {
        Intrinsics.checkNotNullParameter(renderOwner, "renderOwner");
        this.a = renderOwner;
        this.c = "";
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateBundleReady(TemplateBundle templateBundle) {
        Intrinsics.checkNotNullParameter(templateBundle, "templateBundle");
        IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
    }

    @Override // X.InterfaceC894070Yva
    public final void Uk(C893950YvO data) {
        int iIntValue;
        C893950YvO c893950YvO;
        List<String> listSplit$default;
        Intrinsics.checkNotNullParameter(data, "data");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "ReuseRenderLoader:renderTemplate");
        }
        try {
            AbstractC894190Yvm abstractC894190YvmLIZIZ = this.a.j.LIZIZ();
            if (abstractC894190YvmLIZIZ != null) {
                abstractC894190YvmLIZIZ.LJJII();
            }
            if (DynamicTool.LIZIZ()) {
                TraceEvent.enableTrace();
            }
            AnnieXLynxView annieXLynxView = data.LIZ;
            TemplateData templateData = data.LIZIZ.getTemplateData();
            if (templateData != null) {
                templateData.put("is_from_reload", Boolean.TRUE);
            }
            String string = data.LIZIZ.getOriginalUri().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Uri originalUri = data.LIZIZ.getOriginalUri();
            Map<String, Object> userDomainStorageValues = null;
            if (SearchLynxRecycledSimplifySwitch.LIZ()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "next_to_rs", false, 2, (Object) null)) {
                    linkedHashMap.put("next_to_rs", originalUri.getQueryParameter("next_to_rs"));
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "recycle_params", false, 2, (Object) null)) {
                    String queryParameter = originalUri.getQueryParameter("recycle_params");
                    if (queryParameter != null) {
                        listSplit$default = StringsKt__StringsKt.split$default((CharSequence) queryParameter, new char[]{','}, false, 0, 6, (Object) null);
                        if (listSplit$default != null) {
                            for (String str : listSplit$default) {
                                linkedHashMap.put(str, originalUri.getQueryParameter(str));
                            }
                        }
                    } else {
                        listSplit$default = null;
                    }
                    if (listSplit$default != null && listSplit$default.contains("isLogin")) {
                        linkedHashMap.put("isLogin", Boolean.valueOf(AccountProxyService.userService().isLogin()));
                    }
                }
                TemplateData templateData2 = data.LIZIZ.getTemplateData();
                if (templateData2 != null) {
                    templateData2.put("recycleParams", linkedHashMap);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ReuseRenderLoader renderTemplate ");
                sb.append(originalUri);
                sb.append(" recycleParams: ");
                sb.append(linkedHashMap);
                StringBuilderCache.release(sb);
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "user_domain_storage_keys", false, 2, (Object) null)) {
                IGlobalPropsInjectService iGlobalPropsInjectService = (IGlobalPropsInjectService) StandardServiceManager.INSTANCE.get(IGlobalPropsInjectService.class);
                if (iGlobalPropsInjectService != null) {
                    userDomainStorageValues = iGlobalPropsInjectService.getUserDomainStorageValues(data.LIZIZ.getOriginalUri(), BulletEnv.Companion.getInstance().getApplication());
                }
                TemplateData templateData3 = data.LIZIZ.getTemplateData();
                if (templateData3 != null) {
                    templateData3.put("userDomainStorageValues", userDomainStorageValues);
                }
            }
            if (data.LIZLLL.LJIJJLI) {
                C894280Yvv.LIZ(annieXLynxView, new ALambdaS852S0100000_21(this, 975));
            }
            C893570Yum c893570Yum = data.LIZLLL;
            Integer num = c893570Yum.LJIIJ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = c893570Yum.LJIIIZ;
            }
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue != 2 && iIntValue == 3) {
                        this.d = ReuseMethod.reloadTemplate;
                        this.c = "fromReloadWithGP";
                        annieXLynxView.LJJII(data.LIZIZ, this.a.b.LIZJ(), data.LIZJ, data.LIZLLL.LJIJI);
                    } else {
                        this.d = ReuseMethod.reloadTemplate;
                        this.c = "fromReload";
                        annieXLynxView.LJJII(data.LIZIZ, this.a.b.LIZJ(), data.LIZJ, data.LIZLLL.LJIJI);
                    }
                } else {
                    this.d = ReuseMethod.resetData;
                    this.c = "fromReset";
                    this.b = true;
                    annieXLynxView.resetData(data.LIZIZ, this.a.b.LIZJ(), data.LIZJ);
                }
            } else {
                this.d = ReuseMethod.updateData;
                this.c = "fromUpdate";
                this.b = true;
                annieXLynxView.updateData(data.LIZIZ, this.a.b.LIZJ(), data.LIZJ);
            }
            annieXLynxView.onShow();
            if (DynamicTool.LIZIZ()) {
                TraceEvent.enableTrace();
            }
            if (!data.LIZLLL.LJII) {
                C894160Yvj c894160Yvj = this.a;
                c894160Yvj.getClass();
                if (DynamicTool.LIZ() && (c893950YvO = c894160Yvj.f) != null && c893950YvO.LIZLLL.LIZ && c894160Yvj.k) {
                    C1186340grt.LIZIZ("RenderChoreographer.startLynxRuntime");
                    c894160Yvj.k = false;
                    c893950YvO.LIZ.startLynxRuntime();
                }
                if (this.a.LJIILLIIL() == ThreadStrategyForRendering.MULTI_THREADS || data.LIZLLL.LIZJ) {
                    this.a.LJIJ();
                }
            }
            AbstractC894190Yvm abstractC894190YvmLIZIZ2 = this.a.j.LIZIZ();
            if (abstractC894190YvmLIZIZ2 != null) {
                abstractC894190YvmLIZIZ2.LJJIFFI();
            }
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "ReuseRenderLoader:renderTemplate");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFail(Uri uri, Throwable th) {
        C894120Yvf.LIZIZ(this, uri, th);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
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
    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateReady(String resFrom, boolean z) {
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, resFrom, z);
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
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
        C894120Yvf.LIZ(this, context, str, str2, f, f2, transformer, completionHandler);
    }
}
