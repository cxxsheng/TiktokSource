package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class bullet_Creator_adDownloadForNonAd {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0qR9
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "adDownloadForNonAd";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
                Context context = (Context) getContextProviderFactory().provideInstance(Context.class);
                if (context == null) {
                    iReturn.onFailed(-1, "context is null");
                    return;
                }
                String strOptString = params.optString("open_url");
                String strOptString2 = params.optString("web_url");
                String strOptString3 = params.optString("task_id");
                String strOptString4 = params.optString("group_id");
                String strOptString5 = params.optString("token");
                String strOptString6 = params.optString("web_title");
                String strOptString7 = params.optString("compliance_data");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() == 0) {
                    Intrinsics.checkNotNull(strOptString2);
                    if (strOptString2.length() == 0) {
                        iReturn.onFailed(-1, "openUrl or webUrl is empty");
                        return;
                    }
                }
                Intrinsics.checkNotNull(strOptString7);
                if (strOptString7.length() == 0) {
                    iReturn.onFailed(-1, "complianceData is empty");
                    return;
                }
                C1554270qRK c1554270qRK = new C1554270qRK();
                c1554270qRK.LJJIFFI(strOptString2);
                c1554270qRK.LJIJ(strOptString);
                c1554270qRK.LJJI(strOptString6);
                C1554520qRj c1554520qRj = c1554270qRK.LIZ;
                c1554520qRj.LIZIZ.LIZJ = false;
                C1554360qRT c1554360qRT = c1554520qRj.LJFF;
                c1554360qRT.LJIILL = strOptString3;
                c1554360qRT.LJIIZILJ = strOptString4;
                c1554360qRT.LJIJ = strOptString5;
                c1554360qRT.LJIILIIL = strOptString7;
                c1554360qRT.LJIILLIIL = "non_ad";
                AdRouterTaskFactoryServiceImpl.LJIILIIL().LIZIZ(c1554270qRK.LIZ, context).execute();
                iReturn.onSuccess(null);
            }
        };
    }
}
