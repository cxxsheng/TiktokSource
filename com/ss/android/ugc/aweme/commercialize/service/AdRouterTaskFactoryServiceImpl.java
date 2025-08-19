package com.ss.android.ugc.aweme.commercialize.service;

import X.C1554340qRR;
import X.C1554520qRj;
import X.C1555220qSr;
import X.C1557610qWi;
import X.C1557640qWl;
import X.C1564800qiJ;
import X.C1564850qiO;
import X.C1564920qiV;
import X.C1566380qkr;
import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterHandlerDepend;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterTask;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.refactor.wechat.RefactorWeChatAppUrlHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdRouterTaskFactoryServiceImpl implements IAdRouterTaskFactoryService {
    public static volatile AdRouterTaskFactoryServiceImpl LIZ;

    public static AdRouterTaskFactoryServiceImpl LJIILJJIL() {
        if (LIZ == null) {
            synchronized (AdRouterTaskFactoryServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdRouterTaskFactoryServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAdRouterTaskFactoryService LJIILIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdRouterTaskFactoryService.class, false);
        if (serviceFromMap != null) {
            return (IAdRouterTaskFactoryService) serviceFromMap;
        }
        return LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService
    public final C1554520qRj LJIIL(Aweme aweme) {
        return C1554340qRR.LIZ(aweme, null, null, "splash_ad", 7);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService
    public final C1554520qRj LJIIIIZZ(Aweme aweme, String str) {
        return C1554340qRR.LIZ(aweme, null, null, str, 1);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService
    public final AdRouterTask LIZ(C1554520qRj params, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return C1564800qiJ.LIZJ(params, context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService
    public final AdRouterTask LJ(C1554520qRj params, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return C1564800qiJ.LIZJ(params, context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService
    public final AdRouterTask LJIIJJI(C1554520qRj params, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return C1564800qiJ.LIZJ(params, context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService
    public final boolean LIZJ(Context context, Aweme aweme) {
        if (aweme != null && context != null) {
            IAdRouterTaskFactoryService iAdRouterTaskFactoryService = C1555220qSr.LIZ;
            return iAdRouterTaskFactoryService.LJ(iAdRouterTaskFactoryService.LJIIIIZZ(aweme, "draw_ad"), context).execute();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService
    public final AdRouterTask LJIIIZ(C1554520qRj params, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        params.LIZIZ.LJIIZILJ = true;
        return C1564800qiJ.LIZJ(params, context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService
    public final boolean LJIIJ(Context context, Aweme aweme) {
        if (aweme != null && context != null) {
            IAdRouterTaskFactoryService iAdRouterTaskFactoryService = C1555220qSr.LIZ;
            return iAdRouterTaskFactoryService.LJ(iAdRouterTaskFactoryService.LJIIIIZZ(aweme, "result_ad"), context).execute();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService
    public final AdRouterTask LIZIZ(C1554520qRj params, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        String string = context.getString(R.string.__res_0x7f11543e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C1564920qiV.LIZ(context, string);
        C1564850qiO c1564850qiO = new C1564850qiO();
        c1564850qiO.LIZJ(params);
        c1564850qiO.LIZIZ(context);
        c1564850qiO.LIZ(new C1557640qWl());
        c1564850qiO.LIZ(new C1557610qWi());
        c1564850qiO.LIZ(new C1566380qkr());
        c1564850qiO.LIZ(new RefactorWeChatAppUrlHandler());
        c1564850qiO.LIZ(AdRouterHandlerDepend.INSTANCE.LJJIFFI());
        return c1564850qiO.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService
    public final AdRouterTask LJI(C1554520qRj params, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        C1564850qiO c1564850qiO = new C1564850qiO();
        c1564850qiO.LIZJ(params);
        c1564850qiO.LIZIZ(context);
        c1564850qiO.LIZ(new C1566380qkr());
        c1564850qiO.LIZ(new C1557640qWl());
        c1564850qiO.LIZ(new C1557610qWi());
        c1564850qiO.LIZ(new RefactorWeChatAppUrlHandler());
        AdRouterHandlerDepend adRouterHandlerDepend = AdRouterHandlerDepend.INSTANCE;
        c1564850qiO.LIZ(adRouterHandlerDepend.LJJIIZ());
        c1564850qiO.LIZ(adRouterHandlerDepend.LJJIFFI());
        return c1564850qiO.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService
    public final AdRouterTask LJII(C1554520qRj params, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        C1564850qiO c1564850qiO = new C1564850qiO();
        c1564850qiO.LIZJ(params);
        c1564850qiO.LIZIZ(context);
        c1564850qiO.LIZ(new C1566380qkr());
        c1564850qiO.LIZ(new C1557640qWl());
        c1564850qiO.LIZ(new C1557610qWi());
        c1564850qiO.LIZ(new RefactorWeChatAppUrlHandler());
        c1564850qiO.LIZ(AdRouterHandlerDepend.INSTANCE.LJJIFFI());
        return c1564850qiO.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService
    public final boolean LJFF(Context context, Aweme aweme, int i) {
        return C1564800qiJ.LJ(context, aweme, null, i);
    }

    public final AdRouterTask LJIILLIIL(Context context, C1554520qRj params, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return C1564800qiJ.LIZLLL(context, params, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService
    public final boolean LIZLLL(Context context, Aweme aweme, String str, int i) {
        return C1564800qiJ.LJ(context, aweme, str, i);
    }

    public final AdRouterTask LJIILL(Context context, C1554520qRj params, final Function0 openUrlHandleCallback, final Function0 downloadCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(openUrlHandleCallback, "openUrlHandleCallback");
        Intrinsics.checkNotNullParameter(downloadCallback, "downloadCallback");
        C1564850qiO c1564850qiO = new C1564850qiO();
        c1564850qiO.LIZJ(params);
        c1564850qiO.LIZIZ(context);
        c1564850qiO.LIZ(new C1557610qWi() { // from class: X.0qiS
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final void LJIIJ(boolean z, C1554520qRj params2) {
                Intrinsics.checkNotNullParameter(params2, "params");
                if (z) {
                    openUrlHandleCallback.invoke();
                }
            }
        });
        c1564850qiO.LIZ(new AbsAdRouterHandler() { // from class: X.0qiU
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return "download_callback";
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                return true;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                downloadCallback.invoke();
                return true;
            }
        });
        return c1564850qiO.LIZ;
    }
}
