package com.bytedance.ies.hunter.ability;

import X.C1509930pHo;
import X.C1561920qdf;
import X.C2062407vn;
import X.C2322441Fol;
import X.C2322481Fop;
import X.C2322591Fp0;
import X.C2322611Fp2;
import X.C781210Udw;
import android.os.Bundle;
import android.util.LruCache;
import android.view.View;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.ClientDataProcessors;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterConfigCollection;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.lynx.tasm.TemplateBundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class HunterDecodeBundleAbility implements IHunterAbility {
    public static final Map<String, LruCache<C2062407vn, C781210Udw>> e;
    public String a;
    public TemplateBundle b;
    public HunterContext c;
    public HunterConfigCollection d;

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final IAnnieXLifeCycle getAnnieXLifecycle() {
        return null;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onLoadFail(Throwable th) {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onDestroy() {
        IHunterAbility.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onJSRuntimeReady() {
        IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final String getAbilityId() {
        return IHunterAbility.DefaultImpls.getAbilityId(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final IBulletLifeCycle getBulletLifecycle() {
        return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final IBulletPerfClient getBulletPerfClient() {
        return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final List<View> getChildViews() {
        return IHunterAbility.DefaultImpls.getChildViews(this);
    }

    static {
        new C2322441Fol();
        e = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("default_business_scope", new LruCache(10)));
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
        IHunterAbility.DefaultImpls.onHunterBindEnd(this, hunterBindParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBindStart(HunterBindParams hunterBindParams) {
        IHunterAbility.DefaultImpls.onHunterBindStart(this, hunterBindParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
        IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, hunterCreateViewParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
        IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
        IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadStart(HunterLoadParams hunterLoadParams) {
        IHunterAbility.DefaultImpls.onHunterLoadStart(this, hunterLoadParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
        IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onLoadSuccess(String str) {
        IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final void processRawSchema(IHunterUri iHunterUri) {
        IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
        TemplateBundle templateBundle = this.b;
        if (templateBundle != null && contextProviderFactory != null) {
            contextProviderFactory.registerHolder(TemplateBundle.class, templateBundle);
        }
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final boolean matchRules(HunterContext hunterContext) {
        String strLIZJ;
        IHunterUri iHunterUri;
        if (hunterContext != null && (iHunterUri = hunterContext.LJIIL) != null) {
            strLIZJ = iHunterUri.LIZJ("template_bundle_strategy");
        } else {
            strLIZJ = null;
        }
        this.a = strLIZJ;
        this.c = hunterContext;
        if (strLIZJ == null || StringsKt__StringsKt.isBlank(strLIZJ) || C1561920qdf.LJI.LIZIZ) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessStart(HunterProcessParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        TemplateBundle templateBundle = this.b;
        if (templateBundle != null) {
            try {
                this.d = (HunterConfigCollection) new Gson().fromJson(new Gson().toJson(templateBundle.getExtraInfo().get("hunter_config_collection_item")), HunterConfigCollection.class);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.hu.abi.HunterDecodeBundleAbility", "ohuprst", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
        ClientDataProcessors clientDataProcessors;
        JSONObject jSONObject;
        Map<String, Object> dataProxy;
        HunterConfigCollection hunterConfigCollection = this.d;
        if (hunterConfigCollection != null && (clientDataProcessors = hunterConfigCollection.getClientDataProcessors()) != null) {
            Object obj = null;
            if (lynxInitDataWrapper != null && (dataProxy = lynxInitDataWrapper.getDataProxy()) != null) {
                obj = dataProxy.get("__clientData");
            }
            if (!(obj instanceof JSONObject) || (jSONObject = (JSONObject) obj) == null) {
                jSONObject = new JSONObject();
            }
            C2322611Fp2.LIZ(jSONObject, this.c, clientDataProcessors);
        }
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void LLIZ(Bundle bundle) {
        HunterConfig hunterConfig;
        String str;
        HunterDynamicData hunterDynamicData;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        HunterContext hunterContext = this.c;
        if (hunterContext != null && (hunterConfig = hunterContext.LIZLLL) != null && hunterConfig.LJII == 2 && this.b != null && hunterContext != null && hunterContext.LJIIL != null) {
            BulletContextManager companion = BulletContextManager.Companion.getInstance();
            HunterContext hunterContext2 = this.c;
            if (hunterContext2 == null || (hunterDynamicData = hunterContext2.LJIILIIL) == null || (str = hunterDynamicData.LJIIIZ) == null) {
                str = "default_bid";
            }
            Intrinsics.checkNotNull(hunterContext2);
            IHunterUri iHunterUri = hunterContext2.LJIIL;
            Intrinsics.checkNotNull(iHunterUri);
            BulletContext orCreateContext = companion.getOrCreateContext(str, iHunterUri.getUri(), bundle, false, null);
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            contextProviderFactory.registerHolder(TemplateBundle.class, this.b);
            C1509930pHo.LIZIZ(contextProviderFactory, orCreateContext.getSessionId());
            bundle.putString("__x_session_id", orCreateContext.getSessionId());
        }
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessUri(IHunterUri iHunterUri) {
        HunterConfigCollection hunterConfigCollection = this.d;
        if (hunterConfigCollection != null) {
            ArrayList arrayList = new ArrayList();
            C2322591Fp0.LIZ(arrayList, this.c, hunterConfigCollection.getSchemaProcessors());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                SchemaOperation schemaOperation = (SchemaOperation) it.next();
                OperationEnum operation = schemaOperation.getOperation();
                if (operation != null) {
                    int i = C2322481Fop.LIZ[operation.ordinal()];
                    if (i != 1) {
                        if (i == 2 && iHunterUri != null) {
                            iHunterUri.LIZLLL(schemaOperation.getKey());
                        }
                    } else if (iHunterUri != null) {
                        iHunterUri.LJ(schemaOperation.getKey(), schemaOperation.getValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0036 A[PHI: r10
      0x0036: PHI (r10v3 java.lang.String) = (r10v0 java.lang.String), (r10v4 java.lang.String) binds: [B:21:0x0034, B:19:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0040 A[PHI: r10
      0x0040: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String), (r10v3 java.lang.String) binds: [B:21:0x0034, B:23:0x0038, B:25:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onHunterBind(com.bytedance.ies.hunter.base.HunterContext r17) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.hunter.ability.HunterDecodeBundleAbility.onHunterBind(com.bytedance.ies.hunter.base.HunterContext):void");
    }
}
