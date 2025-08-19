package com.bytedance.android.livesdk.livecommerce.utils;

import X.C09S1;
import X.C09S5;
import X.C09S9;
import X.C09TE;
import X.C09TG;
import X.C09TI;
import X.C09TK;
import X.C09TM;
import X.C09TO;
import X.C09TQ;
import X.C09TS;
import X.C09UI;
import X.C09UP;
import X.C0A3B;
import X.C0A51;
import X.C0AEM;
import X.C1486060ofJ;
import X.C21194417q7;
import X.C2421809Uf;
import X.C2574909wG;
import X.C2575009wH;
import X.C2575209wJ;
import X.C2587109yE;
import X.C260180A1l;
import X.C262410AAa;
import X.C264340AHl;
import com.bytedance.android.ec.core.message.ECProtobufService;
import com.bytedance.android.livesdk.livecommerce.model.AuctionUpdateMessage;
import com.bytedance.android.livesdk.livecommerce.model.CategoryRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.LiveCommonMessage;
import com.bytedance.android.livesdk.livecommerce.model.LiveHighHeatMessage;
import com.bytedance.android.livesdk.livecommerce.model.LiveInteractionMessage;
import com.bytedance.android.livesdk.livecommerce.model.LiveMarketingMessage;
import com.bytedance.android.livesdk.livecommerce.model.LivePopMessage;
import com.bytedance.android.livesdk.livecommerce.model.LiveSellerMessage;
import com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.ProductUpdateMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveCommerceMessageProvider implements C09UP {
    public static final LiveCommerceMessageProvider LIZ = new LiveCommerceMessageProvider();

    @Override // X.C09UP
    public final Map<Class<?>, IProtoDecoder<?>> LIZ() {
        return new HashMap();
    }

    public final void LIZLLL() {
        synchronized (C1486060ofJ.LIZ) {
            Intrinsics.checkNotNullParameter(this, "provider");
            if (!C1486060ofJ.LIZJ) {
                ((ArrayList) C1486060ofJ.LIZIZ).add(this);
            }
        }
        AFLambdaS301S0000000_5 provider = AFLambdaS301S0000000_5.get$arr$(1242);
        Intrinsics.checkNotNullParameter(provider, "provider");
        ((ArrayList) ECProtobufService.LIZIZ).add(provider);
    }

    public static void LIZJ() {
        if (Intrinsics.areEqual("modelx", "modelx")) {
            C21194417q7.LJ.LIZIZ();
            C2587109yE.LJ.LIZIZ();
            C09TE.LJ.LIZIZ();
            C260180A1l.LJ.LIZIZ();
            C09S5.LJ.LIZIZ();
            C09UI.LJ.LIZIZ();
            C09TM.LJ.LIZIZ();
            C09TI.LJ.LIZIZ();
            C09TG.LJ.LIZIZ();
            C262410AAa.LJ.LIZIZ();
            C09S9.LJ.LIZIZ();
            C0AEM.LJ.LIZIZ();
            C09TS.LJ.LIZIZ();
            C09S1.LJ.LIZIZ();
            C2421809Uf.LJ.LIZIZ();
            C09TO.LJ.LIZIZ();
            C09TK.LJ.LIZIZ();
            C264340AHl.LJ.LIZIZ();
            C0A51.LJ.LIZIZ();
            C09TQ.LJ.LIZIZ();
        }
        C0A3B.LJ.LIZIZ();
    }

    @Override // X.C09UP
    public final Map<String, Class<?>> LIZIZ() {
        LIZJ();
        HashMap map = new HashMap();
        map.put("LivePopMessage", LivePopMessage.class);
        map.put("LiveCommonMessage", LiveCommonMessage.class);
        map.put("LiveMarketingMessage", LiveMarketingMessage.class);
        map.put("ProductUpdateMessage", ProductUpdateMessage.class);
        map.put("LiveInteractionMessage", LiveInteractionMessage.class);
        map.put("LiveSellerMessage", LiveSellerMessage.class);
        map.put("ProductListRefreshMessage", C2575209wJ.class);
        map.put("CategoryRefreshMessage", CategoryRefreshMessage.class);
        map.put("ProductRefreshMessage", ProductRefreshMessage.class);
        map.put("AuthorConnectMessage", C2575009wH.class);
        map.put("LiveHighHeatMessage", LiveHighHeatMessage.class);
        map.put("LiveTargetFlashMessage", C2574909wG.class);
        map.put("AuctionUpdateMessage", AuctionUpdateMessage.class);
        return map;
    }
}
