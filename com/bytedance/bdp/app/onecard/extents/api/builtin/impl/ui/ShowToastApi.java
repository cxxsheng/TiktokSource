package com.bytedance.bdp.app.onecard.extents.api.builtin.impl.ui;

import X.C1517130pTQ;
import X.C1809540x53;
import X.C1809630x5C;
import X.C1C36;
import X.C1C39;
import X.InterfaceC1809530x52;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ShowToastApi extends C1C39 {
    public boolean LIZJ;
    public final int LIZLLL;

    @Override // X.C1C39
    public final String LIZ(String str) {
        this.LIZJ = TextUtils.equals(str, "showToast");
        return "async";
    }

    public ShowToastApi(C1C36 c1c36) {
        super(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"showToast", "showLoading"}), c1c36);
        this.LIZJ = true;
        this.LIZLLL = 86400000;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
    @Override // X.C1C39
    public final void LIZJ(Map<String, ? extends Object> map, final InterfaceC1809530x52 interfaceC1809530x52) throws JSONException {
        final String str;
        int iIntValue;
        if (this.LIZJ) {
            str = "showToast";
        } else {
            str = "showLoading";
        }
        final JSONObject jSONObject = new JSONObject();
        if (map == null) {
            C1C39.LIZIZ(20000, str, "params is invalid", jSONObject);
            if (interfaceC1809530x52 != null) {
                interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return;
            }
            return;
        }
        C1517130pTQ c1517130pTQ = new C1517130pTQ(map);
        final Ref.IntRef intRef = new Ref.IntRef();
        Object obj = map.get("duration");
        if (!(obj instanceof Integer)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1500;
        }
        intRef.element = iIntValue;
        final String strLIZLLL = c1517130pTQ.LIZLLL(MiPushMessage.KEY_TITLE);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = c1517130pTQ.LIZLLL("icon");
        if (strLIZLLL.length() == 0) {
            C1C39.LIZIZ(20000, str, "title is empty", jSONObject);
            if (interfaceC1809530x52 != null) {
                interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return;
            }
            return;
        }
        if (!this.LIZJ) {
            intRef.element = this.LIZLLL;
            objectRef.element = "loading";
        }
        final Context contextLIZ = ((C1809540x53) this.LIZIZ.LIZIZ(C1809540x53.class)).LIZ;
        if (contextLIZ == null) {
            contextLIZ = this.LIZIZ.LIZ();
        }
        BdpPool.runOnMain(new Function0<Unit>() { // from class: com.bytedance.bdp.app.onecard.extents.api.builtin.impl.ui.ShowToastApi$invokeAsync$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                ((C1809630x5C) this.this$0.LIZIZ.LIZIZ(C1809630x5C.class)).LIZ.showToast(contextLIZ, strLIZLLL, intRef.element, (String) objectRef.element);
                ShowToastApi showToastApi = this.this$0;
                JSONObject jSONObject2 = jSONObject;
                String str2 = str;
                showToastApi.getClass();
                C1C39.LJ(str2, jSONObject2);
                InterfaceC1809530x52 interfaceC1809530x522 = interfaceC1809530x52;
                if (interfaceC1809530x522 != null) {
                    interfaceC1809530x522.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                return Unit.INSTANCE;
            }
        });
    }
}
