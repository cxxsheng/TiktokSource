package com.bytedance.xbridge.cn.gen;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.annie.xbridge.mix.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.ott.common.gson.GsonUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class bullet_Creator_midvideo_GetAwemeStructureByAid {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new BaseBridgeMethod(contextProviderFactory) { // from class: X.0hfm
            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return "midvideo.GetAwemeStructureByAid";
            }

            @Override // com.bytedance.android.annie.xbridge.mix.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
            }

            @Override // com.bytedance.android.annie.xbridge.mix.BaseBridgeMethod
            public final void handle(JSONObject params, InterfaceC1217260hfl iReturn) {
                Aweme awemeById;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String string = JSONObjectProtectorUtils.getString(params, "aid");
                if (string == null) {
                    string = "";
                }
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                if (iAwemeServiceLJIJI != null && (awemeById = iAwemeServiceLJIJI.getAwemeById(string)) != null) {
                    iReturn.onSuccess(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("aweme", GsonProtectorUtils.toJson(GsonUtils.INSTANCE.getInstance(), awemeById)))));
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("The current ");
                sb.append(string);
                sb.append(" fetch data is empty");
                iReturn.onFailed(StringBuilderCache.release(sb));
            }
        };
    }
}
