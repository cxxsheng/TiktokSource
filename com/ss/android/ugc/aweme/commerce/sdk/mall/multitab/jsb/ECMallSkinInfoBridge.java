package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.jsb;

import X.C0N0J;
import X.C0NHX;
import X.C592500N5p;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.api.mall.model.SkinInfoData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class ECMallSkinInfoBridge extends C0N0J {
    public final C592500N5p d;
    public String e;
    public final Lazy f;

    static {
        Reflection.getOrCreateKotlinClass(ECMallSkinInfoBridge.class).getSimpleName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallSkinInfoBridge(C592500N5p viewModel) {
        super("ec.mallSkinInfo");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.d = viewModel;
        this.e = "";
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 897));
    }

    @Override // X.C0N0J
    public final Pair<Boolean, String> LIZIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
        String string;
        String string2;
        Object obj;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        Object obj2 = params.get("configHashVal");
        if (obj2 != null) {
            string = obj2.toString();
        } else {
            string = null;
        }
        if (!Intrinsics.areEqual(string, "") && (obj = params.get("configHashVal")) != null) {
            string2 = obj.toString();
        } else {
            string2 = null;
        }
        String str = this.e;
        if (str != null && string2 == null) {
            this.e = null;
            this.d.y.postValue(null);
            String str2 = (String) this.f.getValue();
            C0NHX c0nhx = C0NHX.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("skinInfoCacheData.");
            sb.append(str2);
            c0nhx.putString(StringBuilderCache.release(sb), "");
            return TuplesKt.to(Boolean.TRUE, "the configHashVal is nil, delete skin data.");
        }
        if (str != null && str.length() != 0 && Intrinsics.areEqual(this.e, string2)) {
            return TuplesKt.to(Boolean.TRUE, "the configHashVal is equal to lastConfigHashVal, return directly.");
        }
        if (string2 != null && string2.length() != 0 && !Intrinsics.areEqual(this.e, string2)) {
            this.e = string2;
            String skinInfoData = ECHybridGsonUtilKt.toJSONString(params);
            try {
                String str3 = (String) this.f.getValue();
                Intrinsics.checkNotNullParameter(skinInfoData, "skinInfoData");
                C0NHX c0nhx2 = C0NHX.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("skinInfoCacheData.");
                sb2.append(str3);
                c0nhx2.putString(StringBuilderCache.release(sb2), skinInfoData);
                this.d.y.postValue((SkinInfoData) new Gson().fromJson(skinInfoData, SkinInfoData.class));
                return TuplesKt.to(Boolean.TRUE, "successfully updated");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mul.js.ecm44", "hcal", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "jsb ec.mallSkinInfo error, " + e.getMessage());
                return TuplesKt.to(Boolean.FALSE, String.valueOf(e.getMessage()));
            }
        }
        return TuplesKt.to(Boolean.TRUE, "do nothing.");
    }
}
