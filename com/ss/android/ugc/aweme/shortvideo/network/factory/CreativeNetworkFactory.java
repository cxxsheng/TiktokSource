package com.ss.android.ugc.aweme.shortvideo.network.factory;

import X.C0GH8;
import X.C0GH9;
import X.C1257840ijD;
import X.InterfaceC2318561FiV;
import X.InterfaceC2318581FiX;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.google.gson.Gson;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class CreativeNetworkFactory {
    public static final CreativeNetworkFactory LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1257840ijD LIZJ;

    public final InterfaceC2318561FiV LJ() {
        return (InterfaceC2318561FiV) LIZJ.getValue(this, LIZIZ[0]);
    }

    @JvmStatic
    public static final String LIZJ() {
        String strLIZIZ;
        InterfaceC2318561FiV interfaceC2318561FiVLJ = LIZ.LJ();
        if (interfaceC2318561FiVLJ == null || (strLIZIZ = interfaceC2318561FiVLJ.LIZIZ()) == null) {
            String API_URL_PREFIX_API = CommonConstants.API_URL_PREFIX_API;
            Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_API, "API_URL_PREFIX_API");
            return API_URL_PREFIX_API;
        }
        return strLIZIZ;
    }

    @JvmStatic
    public static final Gson LIZLLL() {
        Gson gson;
        InterfaceC2318561FiV interfaceC2318561FiVLJ = LIZ.LJ();
        if (interfaceC2318561FiVLJ == null || (gson = interfaceC2318561FiVLJ.getGson()) == null) {
            Gson gson2 = GsonProvider.CC.get().getGson();
            Intrinsics.checkNotNullExpressionValue(gson2, "getGson(...)");
            return gson2;
        }
        return gson;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CreativeNetworkFactory.class, "networkService", "getNetworkService()Lcom/ss/android/ugc/aweme/shortvideo/network/ICreativeNetworkService;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new CreativeNetworkFactory();
        LIZJ = new C1257840ijD(AFLambdaS335S0000000_37.get$arr$(667));
    }

    @JvmStatic
    public static final C0GH9 LIZIZ(int i, C0GH9 c0gh9) {
        C0GH9 c0gh9LIZJ;
        C0GH9 c0gh92 = new C0GH9();
        String str = c0gh9.LIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c0gh92.LIZ = str;
        c0gh92.LIZIZ = c0gh9.LIZIZ;
        List<? extends InterfaceC2318581FiX> arrayList = c0gh9.LJIIJ;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        c0gh92.LJIIJ = arrayList;
        c0gh92.LIZJ = c0gh9.LIZJ;
        c0gh92.LJI = c0gh9.LJI;
        long j = c0gh9.LJI;
        c0gh92.LJII = j;
        c0gh92.LJIIIIZZ = j;
        InterfaceC2318561FiV interfaceC2318561FiVLJ = LIZ.LJ();
        if (interfaceC2318561FiVLJ != null && (c0gh9LIZJ = interfaceC2318561FiVLJ.LIZJ(i, c0gh9)) != null) {
            return c0gh9LIZJ;
        }
        return c0gh92;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final <T> T LIZ(String baseUrl, Class<T> api, int i, C0GH8 c0gh8) {
        T t2;
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(api, "api");
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(baseUrl);
        if (c0gh8 != null) {
            iBuilderCreateBuilder.needCommonParams(c0gh8.LIZ);
            List arrayList = c0gh8.LIZIZ;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            iBuilderCreateBuilder.addInterceptors(arrayList);
            Object obj = c0gh8.LIZJ;
            if (obj != null) {
                iBuilderCreateBuilder.setCommonExtraInfo(obj);
            }
        }
        InterfaceC2318561FiV interfaceC2318561FiVLJ = LIZ.LJ();
        if (interfaceC2318561FiVLJ == null || (t2 = (T) interfaceC2318561FiVLJ.LIZ(baseUrl, api, i, c0gh8)) == null) {
            return (T) iBuilderCreateBuilder.build().create(api);
        }
        return t2;
    }
}
