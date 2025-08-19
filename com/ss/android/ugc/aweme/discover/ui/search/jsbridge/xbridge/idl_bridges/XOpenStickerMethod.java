package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.AbstractC1215700hdF;
import X.C1166420gLl;
import X.InterfaceC1215710hdG;
import X.InterfaceC1215720hdH;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class XOpenStickerMethod extends AbstractC1215700hdF implements StatefulMethod {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 211));

    public static Emoji LIZJ(InterfaceC1215710hdG interfaceC1215710hdG) {
        Emoji emoji = new Emoji();
        emoji.setId(interfaceC1215710hdG.getId().longValue());
        Map<String, Object> static_url = interfaceC1215710hdG.getStatic_url();
        UrlModel urlModel = new UrlModel();
        Object obj = static_url.get("uri");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        urlModel.setUri((String) obj);
        Object obj2 = static_url.get("url_list");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        urlModel.setUrlList((List) obj2);
        Object obj3 = static_url.get("width");
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
        urlModel.setWidth((Integer) obj3);
        Object obj4 = static_url.get("height");
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
        urlModel.setHeight((Integer) obj4);
        emoji.setStaticUrl(urlModel);
        Map<String, Object> animate_url = interfaceC1215710hdG.getAnimate_url();
        UrlModel urlModel2 = new UrlModel();
        Object obj5 = animate_url.get("uri");
        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
        urlModel2.setUri((String) obj5);
        Object obj6 = animate_url.get("url_list");
        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        urlModel2.setUrlList((List) obj6);
        Object obj7 = animate_url.get("width");
        Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Int");
        urlModel2.setWidth((Integer) obj7);
        Object obj8 = animate_url.get("height");
        Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Int");
        urlModel2.setHeight((Integer) obj8);
        emoji.setAnimateUrl(urlModel2);
        emoji.setStickerType(interfaceC1215710hdG.getSticker_type().intValue());
        return emoji;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC1215720hdH params = (InterfaceC1215720hdH) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            InterfaceC1215710hdG sticker = params.getSticker();
            if (AppContextManager.INSTANCE.getApplicationContext() != null) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Context) this.d.getValue(), "//gif_emoji");
                smartRouteBuildRoute.withParam("gif_emoji", (Serializable) LIZJ(sticker));
                smartRouteBuildRoute.withParam("enter_from", "general_search");
                smartRouteBuildRoute.open();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xop12", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "XTextExtractionMethod");
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
            e.getMessage();
        }
    }
}
