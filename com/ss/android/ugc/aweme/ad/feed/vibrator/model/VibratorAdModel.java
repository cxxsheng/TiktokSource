package com.ss.android.ugc.aweme.ad.feed.vibrator.model;

import X.C0G0D;
import X.C320180Ca5;
import Y.ACallableS7S2100000_27;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import retrofit2.http.GET;
import retrofit2.http.Url;

/* loaded from: classes21.dex */
public final class VibratorAdModel {
    public static final RetrofitApi LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    public interface RetrofitApi {
        @GET
        Task<C320180Ca5> fetchVibrationData(@Url String str);
    }

    static {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = (RetrofitApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.create(StringBuilderCache.release(sb)).create(RetrofitApi.class);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(410));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(411));
    }

    public static void LIZ(UrlModel urlModel, String str, Function2 function2) {
        Object next;
        if (urlModel != null) {
            List<String> listLIZ = C0G0D.LIZ(urlModel.getUrlList());
            if ((listLIZ instanceof Collection) && listLIZ.isEmpty()) {
                return;
            }
            for (String str2 : listLIZ) {
                if (str2 != null && str2.length() != 0) {
                    List<String> urlList = urlModel.getUrlList();
                    if (urlList == null) {
                        return;
                    }
                    Iterator<T> it = urlList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            String str3 = (String) next;
                            if (str3 != null && str3.length() != 0) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    String str4 = (String) next;
                    if (str4 == null) {
                        return;
                    }
                    Task.callInBackground(new ACallableS7S2100000_27(function2, str, str4, 0));
                    return;
                }
            }
        }
    }
}
