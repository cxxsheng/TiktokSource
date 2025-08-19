package com.bytedance.ies.hunter.ability;

import X.C1561980qdl;
import X.C1683010tmy;
import X.C1AVL;
import X.C1AVN;
import X.C2322871FpS;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.ability.HunterLoadStateAbility;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.ability.TemplateBundleSourceEnum;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes47.dex */
public final class HunterLoadStateAbility implements IHunterAbility {
    public boolean a;
    public HunterContext b;
    public final C1AVN c;
    public C2322871FpS d;

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final IAnnieXLifeCycle getAnnieXLifecycle() {
        return null;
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

    public HunterLoadStateAbility() {
        System.currentTimeMillis();
        this.c = new C1AVN();
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onDestroy() {
        Integer num;
        IHunterAbility.DefaultImpls.onDestroy(this);
        HunterContext hunterContext = this.b;
        if (hunterContext != null && (num = hunterContext.LJI) != null) {
            int iIntValue = num.intValue();
            synchronized (C1683010tmy.LIZ) {
                SparseArray<C1AVL> sparseArray = C1683010tmy.LIZJ;
                if (sparseArray.get(iIntValue) != null) {
                    sparseArray.remove(iIntValue);
                }
            }
        }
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
    @Deprecated(message = "废弃，不建议使用")
    public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
        IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
        IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
        IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
        IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessUri(IHunterUri iHunterUri) {
        IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final void processRawSchema(IHunterUri iHunterUri) {
        IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    @Deprecated(message = "废弃，不建议使用")
    public final void LLIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final boolean matchRules(HunterContext hunterContext) {
        return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadEnd(HunterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C2322871FpS c2322871FpS = this.d;
        if (c2322871FpS != null) {
            c2322871FpS.LJ(null, "timestamp_end_hunter_load");
        }
        C2322871FpS c2322871FpS2 = this.d;
        if (c2322871FpS2 != null) {
            c2322871FpS2.LIZJ("duration_hunter_load");
        }
        C2322871FpS c2322871FpS3 = this.d;
        if (c2322871FpS3 != null) {
            c2322871FpS3.LIZ();
        }
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBind(final HunterContext hunterContext) {
        IHunterAbility.DefaultImpls.onHunterBind(this, hunterContext);
        if (hunterContext == null) {
            return;
        }
        this.b = hunterContext;
        this.d = hunterContext.LJFF;
        this.c.LIZJ = hunterContext;
        System.currentTimeMillis();
        final Lifecycle lifecycleLIZIZ = C1561980qdl.LIZIZ(hunterContext);
        if (lifecycleLIZIZ != null) {
            lifecycleLIZIZ.addObserver(new LifecycleEventObserver() { // from class: X.1FpT
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) throws JSONException {
                    String str;
                    TemplateBundleSourceEnum templateBundleSourceEnum;
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        HunterLoadStateAbility hunterLoadStateAbility = this.a;
                        if (!hunterLoadStateAbility.a) {
                            C1AVN c1avn = hunterLoadStateAbility.c;
                            c1avn.LIZIZ(hunterContext.LIZIZ);
                            c1avn.LIZJ("status_load", ProfileManager.VERSION);
                            c1avn.LIZJ("status", "cancel");
                            HunterContext hunterContext2 = hunterLoadStateAbility.b;
                            String value = null;
                            if (hunterContext2 != null) {
                                str = hunterContext2.LJIIIIZZ;
                            } else {
                                str = null;
                            }
                            c1avn.LIZJ("bullet_res_from", str);
                            HunterContext hunterContext3 = hunterLoadStateAbility.b;
                            if (hunterContext3 != null && (templateBundleSourceEnum = hunterContext3.LJIIIZ) != null) {
                                value = templateBundleSourceEnum.getValue();
                            }
                            c1avn.LIZJ("template_bundle_source", value);
                            c1avn.LIZ();
                        }
                        lifecycleLIZIZ.removeObserver(this);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadStart(HunterLoadParams params) throws JSONException {
        HunterDynamicData hunterDynamicData;
        Long l;
        Intrinsics.checkNotNullParameter(params, "params");
        C2322871FpS c2322871FpS = this.d;
        if (c2322871FpS != null) {
            c2322871FpS.LJ(null, "timestamp_start_hunter_load");
        }
        C2322871FpS c2322871FpS2 = this.d;
        if (c2322871FpS2 != null) {
            c2322871FpS2.LJI("from_type", params.LIZ.getType());
        }
        HunterContext hunterContext = this.b;
        if (hunterContext != null && (hunterDynamicData = hunterContext.LJIILIIL) != null && (l = hunterDynamicData.LJIIJ) != null && hunterDynamicData.LJIIJJI != null) {
            C2322871FpS c2322871FpS3 = this.d;
            if (c2322871FpS3 != null) {
                c2322871FpS3.LJ(l, "timestamp_open_time");
            }
            C2322871FpS c2322871FpS4 = this.d;
            if (c2322871FpS4 != null) {
                c2322871FpS4.LJ(hunterDynamicData.LJIIJJI, "timestamp_create_page");
            }
            C2322871FpS c2322871FpS5 = this.d;
            if (c2322871FpS5 != null) {
                c2322871FpS5.LIZJ("router_to_create");
            }
        }
        C2322871FpS c2322871FpS6 = this.d;
        if (c2322871FpS6 != null) {
            c2322871FpS6.LJ(null, "timestamp_start_bullet");
        }
        C2322871FpS c2322871FpS7 = this.d;
        if (c2322871FpS7 != null) {
            c2322871FpS7.LIZJ("create_to_load");
        }
        C2322871FpS c2322871FpS8 = this.d;
        if (c2322871FpS8 != null) {
            c2322871FpS8.LIZJ("duration_business");
        }
        C2322871FpS c2322871FpS9 = this.d;
        if (c2322871FpS9 != null) {
            c2322871FpS9.LIZLLL(this.b);
        }
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onLoadFail(Throwable th) throws JSONException {
        Uri uri;
        String message;
        String value;
        TemplateBundleSourceEnum templateBundleSourceEnum;
        C1AVN c1avn = this.c;
        HunterContext hunterContext = this.b;
        String str = null;
        if (hunterContext != null) {
            uri = hunterContext.LIZIZ;
        } else {
            uri = null;
        }
        c1avn.LIZIZ(uri);
        c1avn.LIZJ("status_load", ProfileManager.VERSION);
        c1avn.LIZJ("status", "fail");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        c1avn.LIZJ("error_desc", message);
        HunterContext hunterContext2 = this.b;
        if (hunterContext2 != null && (templateBundleSourceEnum = hunterContext2.LJIIIZ) != null) {
            value = templateBundleSourceEnum.getValue();
        } else {
            value = null;
        }
        c1avn.LIZJ("template_bundle_source", value);
        HunterContext hunterContext3 = this.b;
        if (hunterContext3 != null) {
            str = hunterContext3.LJIIIIZZ;
        }
        c1avn.LIZJ("bullet_res_from", str);
        c1avn.LIZ();
        this.a = true;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onLoadSuccess(String str) throws JSONException {
        Uri uri;
        String value;
        String str2;
        TemplateBundleSourceEnum templateBundleSourceEnum;
        IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
        C1AVN c1avn = this.c;
        HunterContext hunterContext = this.b;
        if (hunterContext != null) {
            uri = hunterContext.LIZIZ;
        } else {
            uri = null;
        }
        c1avn.LIZIZ(uri);
        c1avn.LIZJ("status_load", "0");
        c1avn.LIZJ("status", "success");
        HunterContext hunterContext2 = this.b;
        if (hunterContext2 != null && (templateBundleSourceEnum = hunterContext2.LJIIIZ) != null) {
            value = templateBundleSourceEnum.getValue();
        } else {
            value = null;
        }
        c1avn.LIZJ("template_bundle_source", value);
        HunterContext hunterContext3 = this.b;
        if (hunterContext3 != null) {
            str2 = hunterContext3.LJIIIIZZ;
        } else {
            str2 = null;
        }
        c1avn.LIZJ("bullet_res_from", str2);
        c1avn.LIZ();
        this.a = true;
        C2322871FpS c2322871FpS = this.d;
        if (c2322871FpS != null) {
            c2322871FpS.LJ(null, "timestamp_end_load");
        }
        C2322871FpS c2322871FpS2 = this.d;
        if (c2322871FpS2 != null) {
            c2322871FpS2.LIZJ("duration_load");
        }
        C2322871FpS c2322871FpS3 = this.d;
        if (c2322871FpS3 != null) {
            c2322871FpS3.LIZ();
        }
    }
}
