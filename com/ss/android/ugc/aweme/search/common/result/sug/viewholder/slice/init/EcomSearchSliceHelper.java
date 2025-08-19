package com.ss.android.ugc.aweme.search.common.result.sug.viewholder.slice.init;

import X.AbstractC621880OKp;
import X.C1166320gLb;
import X.C1166330gLc;
import X.C1166400gLj;
import X.C1565580qjZ;
import X.C399680Ff1;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoChannelPreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo;
import com.bytedance.android.slice.api.ISliceInitService;
import com.bytedance.forest.Forest;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes20.dex */
public final class EcomSearchSliceHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(358));
    public static final SlcGeckoChannelPreloadInfo LIZIZ = new SlcGeckoChannelPreloadInfo(LIZIZ(), null, false);

    public static String LIZ() {
        C1166320gLb.LIZ.getClass();
        String strLIZ = C1166320gLb.LIZIZ().LIZ();
        if (strLIZ.length() == 0) {
            return "ec_search_slice_sug";
        }
        return strLIZ;
    }

    public static ArrayList LIZIZ() {
        ArrayList arrayList = new ArrayList();
        C1166320gLb.LIZ.getClass();
        Iterator it = C1166320gLb.LIZ().iterator();
        while (it.hasNext()) {
            C1166330gLc c1166330gLc = (C1166330gLc) it.next();
            arrayList.add(new SlcTemplatePreloadInfo(c1166330gLc.LIZ(), c1166330gLc.LIZJ(), c1166330gLc.LIZIZ()));
        }
        return arrayList;
    }

    public static void LIZJ() {
        boolean z;
        ISliceInitService iSliceInitService = (ISliceInitService) ECSdk.INSTANCE.getService(ISliceInitService.class);
        if (iSliceInitService != null) {
            iSliceInitService.initSlice();
        }
        SlcGeckoTemplateMgr slcGeckoTemplateMgr = SlcGeckoTemplateMgr.INSTANCE;
        String strLIZ = LIZ();
        C1166320gLb c1166320gLb = C1166320gLb.LIZ;
        c1166320gLb.getClass();
        String strLIZIZ = C1166320gLb.LIZIZ().LIZIZ();
        if (strLIZIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str = "ec_search_slice_sug";
        if (z) {
            strLIZIZ = "ec_search_slice_sug";
        }
        SlcGeckoTemplateMgr.initBiz$default(slcGeckoTemplateMgr, strLIZ, strLIZIZ, (Forest) LIZ.getValue(), AFLambdaS324S0000000_26.get$arr$(685), null, 16, null);
        AbstractC621880OKp<C1166400gLj> abstractC621880OKp = new AbstractC621880OKp<C1166400gLj>() { // from class: X.0gLj
        };
        abstractC621880OKp.LIZJ("biz", LIZ());
        c1166320gLb.getClass();
        String strLIZIZ2 = C1166320gLb.LIZIZ().LIZIZ();
        if (strLIZIZ2.length() != 0) {
            str = strLIZIZ2;
        }
        abstractC621880OKp.LIZJ("channel", str);
        abstractC621880OKp.LIZJ("access_key", C1565580qjZ.LIZ);
        abstractC621880OKp.LIZJ("preload_list", C399680Ff1.LIZIZ(LIZIZ()));
        abstractC621880OKp.LIZLLL();
    }
}
