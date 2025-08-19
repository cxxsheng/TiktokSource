package com.ss.android.ugc.aweme.live.dsl;

import X.InterfaceC2320891FmG;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.template.GXTemplate;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent;
import com.ss.android.ugc.aweme.poi.service.IGXDevTool;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class GXFastPreviewSource implements GXRegisterCenterApi.GXIExtensionTemplateSource, InterfaceC2320891FmG {
    public static final Lazy<GXFastPreviewSource> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(369));
    public final IGXDevTool LIZ = (IGXDevTool) ServiceManager.get().getService(IGXDevTool.class);
    public final Map<String, GXTemplate> LIZIZ = new LinkedHashMap();
    public final List<InterfaceC2320891FmG> LIZJ = new ArrayList();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(370));

    @Override // com.alibaba.gaiax.api.GXRegisterCenterApi.GXIExtensionTemplateSource
    public final GXTemplate getTemplate(GXTemplateItem gxTemplateItem) {
        Intrinsics.checkNotNullParameter(gxTemplateItem, "gxTemplateItem");
        return (GXTemplate) ((LinkedHashMap) this.LIZIZ).get(gxTemplateItem.getTemplateId());
    }

    @Subscribe
    public final void onEvent(MpCommonEvent event) {
        IGXDevTool iGXDevTool;
        JSONObject params;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GXFastPreviewSource onEvent ");
        sb.append(event);
        ALog.d("GXFastPreviewSource", StringBuilderCache.release(sb));
        String message = event.getMessage();
        if (message == null) {
            message = "empty message";
        }
        if (StringsKt__StringsJVMKt.startsWith$default(message, "gaiax-opensource", false, 2, null) && (iGXDevTool = this.LIZ) != null && (params = iGXDevTool.getParams(message)) != null) {
            this.LIZ.autoConnect(AppContextManager.INSTANCE.getApplicationContext(), params);
        }
    }
}
