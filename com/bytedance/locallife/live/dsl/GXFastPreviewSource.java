package com.bytedance.locallife.live.dsl;

import X.C16VP;
import X.InterfaceC20787516Fy;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.template.GXTemplate;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class GXFastPreviewSource implements GXRegisterCenterApi.GXIExtensionTemplateSource {
    public static final Lazy<GXFastPreviewSource> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(265));
    public final C16VP LIZ = HostServiceUtilsKt.LJJIIZ();
    public final Map<String, GXTemplate> LIZIZ = new LinkedHashMap();
    public final List<Object> LIZJ = new ArrayList();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(266));

    public GXFastPreviewSource() {
        new InterfaceC20787516Fy() { // from class: X.16VO
            @Override // X.InterfaceC20787516Fy
            public final void BJ() {
            }

            @Override // X.InterfaceC20787516Fy
            public final void L8() {
            }

            @Override // X.InterfaceC20787516Fy
            public final void kd() {
            }

            @Override // X.InterfaceC20787516Fy
            public void onImShareDialogEvent(boolean z) {
                C096R.onImShareDialogEvent(this, z);
            }

            @Override // X.InterfaceC20787516Fy
            public final void wn(C1001440c3f event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }

            @Override // X.InterfaceC20787516Fy
            public final void bK(String url) {
                C16VP c16vp;
                JSONObject params;
                Intrinsics.checkNotNullParameter(url, "url");
                if (StringsKt__StringsJVMKt.startsWith$default(url, "gaiax-opensource", false, 2, null) && (c16vp = this.a.LIZ) != null && (params = c16vp.getParams(url)) != null) {
                    this.a.LIZ.autoConnect(LiveLifeSaaSUtil.LIZ(), params);
                }
            }

            @Override // X.InterfaceC20787516Fy
            public void onJsEvent(String str, JSONObject jSONObject) {
                C096R.onJsEvent(this, str, jSONObject);
            }

            @Override // X.InterfaceC20787516Fy
            public void onPoiComboCollectEvent(String str, String str2) {
                C096R.onPoiComboCollectEvent(this, str, str2);
            }

            @Override // X.InterfaceC20787516Fy
            public void onAwemeVideoEvent(int i, String str, Object obj) {
                C096R.onAwemeVideoEvent(this, i, str, obj);
            }

            @Override // X.InterfaceC20787516Fy
            public void onCollectEvent(String str, int i, boolean z, boolean z2, String str2, int i2) {
                C096R.onCollectEvent(this, str, i, z, z2, str2, i2);
            }
        };
    }

    @Override // com.alibaba.gaiax.api.GXRegisterCenterApi.GXIExtensionTemplateSource
    public final GXTemplate getTemplate(GXTemplateItem gxTemplateItem) {
        Intrinsics.checkNotNullParameter(gxTemplateItem, "gxTemplateItem");
        return (GXTemplate) ((LinkedHashMap) this.LIZIZ).get(gxTemplateItem.getTemplateId());
    }
}
