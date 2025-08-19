package com.bytedance.xbridge.cn.gen;

import X.AbstractC1565830qjy;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class bullet_Creator_getGroupConversationStatus {
    public static final bullet_Creator_getGroupConversationStatus INSTANCE = new bullet_Creator_getGroupConversationStatus();

    @JvmStatic
    public static final BridgeMethod create(final ContextProviderFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new AbstractC1565830qjy(factory) { // from class: X.0xoG
            public final String a;
            public long b;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(factory);
                Intrinsics.checkNotNullParameter(factory, "contextProviderFactory");
                this.a = "getGroupConversationStatus";
            }

            @Override // X.AbstractC1565830qjy
            public final void LIZIZ(JSONObject params, C1565820qjx iReturn) {
                int i;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                this.b = System.currentTimeMillis();
                String string = JSONObjectProtectorUtils.getString(params, "cid");
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(string);
                if (conversationLJII == null) {
                    iReturn.onFailed(1, string);
                    String str = this.a;
                    String strValueOf = String.valueOf(params);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("conversation == null,cid=");
                    sb.append(string);
                    C553401yz.LIZ(1, str, System.currentTimeMillis() - this.b, strValueOf, StringBuilderCache.release(sb), null);
                    return;
                }
                if (!conversationLJII.isMember()) {
                    i = 2;
                } else {
                    i = 0;
                }
                if (conversationLJII.isDissolved()) {
                    i |= 4;
                }
                if (C1838840xqJ.LIZIZ.LIZJ().LJII(conversationLJII)) {
                    i |= 8;
                }
                if (i == 0) {
                    iReturn.LIZ(0);
                    C553401yz.LIZ(0, this.a, System.currentTimeMillis() - this.b, String.valueOf(params), null, null);
                    return;
                }
                iReturn.onFailed(i, string);
                String str2 = this.a;
                String strValueOf2 = String.valueOf(params);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("status: ");
                sb2.append(i);
                sb2.append(", cid=");
                sb2.append(string);
                C553401yz.LIZ(1, str2, System.currentTimeMillis() - this.b, strValueOf2, StringBuilderCache.release(sb2), null);
            }
        };
    }
}
