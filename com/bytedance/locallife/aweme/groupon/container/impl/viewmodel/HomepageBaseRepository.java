package com.bytedance.locallife.aweme.groupon.container.impl.viewmodel;

import X.AnonymousClass0145;
import X.C021S;
import X.C973690bKu;
import X.C973750bL0;
import X.C973800bL5;
import X.C973960bLL;
import X.C973970bLM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.locallife.aweme.groupon.bizmodule.homepage.NearbyHomepageApi;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2GrouponDataAdapter;
import com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol.GrouponNode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2DitoDataDeserializerOptExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class HomepageBaseRepository {
    public final NearbyPageType LIZ;
    public final Lazy LIZIZ;
    public final NearbyConnectMonitorInterceptor LIZJ;
    public final NearbyHomepageApi LIZLLL;
    public C973690bKu LJ;
    public long LJFF;
    public final C973800bL5 LJI;
    public final NearbyC2GrouponDataAdapter LJII;

    public static Map LIZIZ() {
        Map<String, Object> map = AnonymousClass0145.LIZ;
        if (map != null && (!map.isEmpty())) {
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("gateway_traffic_experiment_opt", C021S.LJIIIIZZ(map)));
        }
        return null;
    }

    public final void LIZLLL() {
        try {
            Result.m1866constructorimpl((C973750bL0) ((Gson) this.LIZIZ.getValue()).fromJson("{}", C973750bL0.class));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.con.im.vie1.HomepageBaseRepository", "preloadBoundField", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJ(List<String> list) {
        C973690bKu c973690bKu;
        Map<String, GrouponNode> mapLIZ;
        GrouponNode grouponNode;
        if (list != null && !list.isEmpty() && (c973690bKu = this.LJ) != null && (mapLIZ = c973690bKu.LIZ()) != null && (grouponNode = mapLIZ.get("feed_tabs")) != null) {
            grouponNode.LJIIJ(list);
        }
    }

    public final void LIZ(String str) {
        C973690bKu c973690bKu;
        Map<String, GrouponNode> mapLIZ;
        GrouponNode grouponNode;
        List<String> listLJ;
        List<String> mutableList;
        Map<String, GrouponNode> mapLIZ2;
        GrouponNode grouponNode2;
        if (str != null && str.length() != 0 && (c973690bKu = this.LJ) != null && (mapLIZ = c973690bKu.LIZ()) != null && (grouponNode = mapLIZ.get("feed_tabs")) != null && (listLJ = grouponNode.LJ()) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJ)) != null && mutableList.contains(str)) {
            mutableList.remove(str);
            C973690bKu c973690bKu2 = this.LJ;
            if (c973690bKu2 != null && (mapLIZ2 = c973690bKu2.LIZ()) != null && (grouponNode2 = mapLIZ2.get("feed_tabs")) != null) {
                grouponNode2.LJIIJ(mutableList);
            }
        }
    }

    public HomepageBaseRepository(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 131));
        this.LIZIZ = lazy;
        NearbyConnectMonitorInterceptor nearbyConnectMonitorInterceptor = new NearbyConnectMonitorInterceptor();
        this.LIZJ = nearbyConnectMonitorInterceptor;
        IBuilder iBuilderAddInterceptors = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptors(CollectionsKt__CollectionsJVMKt.listOf(nearbyConnectMonitorInterceptor));
        C973970bLM c973970bLM = C973960bLL.LIZ;
        if (!NearbyC2DitoDataDeserializerOptExp.LIZ(pageType)) {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(GrouponNode.class, new GrouponNodeDeserializer(pageType));
            iBuilderAddInterceptors = iBuilderAddInterceptors.addConverterFactory(GsonConverterFactory.create(gsonBuilder.create()));
        } else if (NearbyC2DitoDataDeserializerOptExp.LIZ(pageType)) {
            iBuilderAddInterceptors = iBuilderAddInterceptors.addConverterFactory(GsonConverterFactory.create((Gson) lazy.getValue()));
        }
        this.LIZLLL = (NearbyHomepageApi) iBuilderAddInterceptors.build().create(NearbyHomepageApi.class);
        this.LJI = new C973800bL5();
        this.LJII = new NearbyC2GrouponDataAdapter();
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C975700bO9 r9, X.C976460bPN r10) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.HomepageBaseRepository.LIZJ(X.0bO9, X.0bPN):void");
    }
}
