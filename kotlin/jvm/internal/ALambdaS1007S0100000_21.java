package kotlin.jvm.internal;

import X.C1350030l7u;
import X.C20139813kP;
import X.C427220GiL;
import X.C891160Yqt;
import X.C892570YtA;
import X.C895480Yxr;
import X.C898510Z6o;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityAdapter;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.ugc.android.cachalot.core.async.Mode;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes15.dex */
public class ALambdaS1007S0100000_21 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1007S0100000_21(SearchGridCommodityAdapter searchGridCommodityAdapter, int i) {
        super(3);
        this.$t = i;
        this.l0 = searchGridCommodityAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1007S0100000_21(C891160Yqt c891160Yqt, int i) {
        super(3);
        this.$t = i;
        this.l0 = c891160Yqt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1007S0100000_21(C895480Yxr c895480Yxr, int i) {
        super(3);
        this.$t = i;
        this.l0 = c895480Yxr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1007S0100000_21(C1350030l7u c1350030l7u, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1350030l7u;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1007S0100000_21 aLambdaS1007S0100000_21, Object obj, Object obj2, Object obj3) {
        Integer resultType;
        ((Number) obj2).intValue();
        SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) obj3;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        boolean z = false;
        if (searchAggregateCommodity != null && (resultType = searchAggregateCommodity.getResultType()) != null && resultType.intValue() == 99) {
            z = true;
        }
        Integer resultType2 = null;
        if (!z) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cardPreloadConfigs data?.resultType ");
        if (searchAggregateCommodity != null) {
            resultType2 = searchAggregateCommodity.getResultType();
        }
        sb.append(resultType2);
        StringBuilderCache.release(sb);
        Mode mode = Mode.ON_ASYNC_THREAD;
        return new C892570YtA(mode, mode);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS1007S0100000_21 r3, java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r6 = (com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity) r6
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r6 == 0) goto L70
            java.lang.Integer r0 = r6.getResultType()
            if (r0 == 0) goto L70
            int r1 = r0.intValue()
            r0 = 99
            if (r1 != r0) goto L70
            r0 = 1
        L1f:
            r2 = 0
            if (r0 == 0) goto L62
            boolean r0 = X.C015L.LIZ()
            if (r0 == 0) goto L62
            boolean r0 = X.C882280YcZ.LIZIZ(r6)
            if (r0 != 0) goto L62
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "cardPreloadConfigs data?.resultType "
            r1.append(r0)
            java.lang.Integer r0 = r6.getResultType()
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityAdapter r0 = (com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityAdapter) r0
            boolean r0 = r0.LLZLLIL()
            if (r0 == 0) goto L63
            com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch r0 = r6.getDynamicPatch()
            if (r0 == 0) goto L6e
            java.lang.String r0 = r0.getSchema()
        L55:
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchCommodityLynxViewAsyncCardListSettings.LIZ(r0)
            if (r0 != 0) goto L62
            X.0YtA r2 = new X.0YtA
            com.ss.ugc.android.cachalot.core.async.Mode r0 = com.ss.ugc.android.cachalot.core.async.Mode.ON_ASYNC_THREAD
            r2.<init>(r0, r0)
        L62:
            return r2
        L63:
            com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch r0 = r6.getDynamicPatch()
            if (r0 == 0) goto L6e
            java.lang.String r0 = r0.getWaterfallLayoutSchema()
            goto L55
        L6e:
            r0 = r2
            goto L55
        L70:
            r0 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1007S0100000_21.invoke$0(kotlin.jvm.internal.ALambdaS1007S0100000_21, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1007S0100000_21 aLambdaS1007S0100000_21, Object obj, Object obj2, Object obj3) {
        String str;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        ListenAwemeFragmentVM listenAwemeFragmentVMU = ((C1350030l7u) aLambdaS1007S0100000_21.l0).U();
        if (listenAwemeFragmentVMU != null) {
            String str2 = "off";
            if (iIntValue <= 0) {
                str = "off";
            } else {
                str = iIntValue + "min";
            }
            EventMapBuilder eventMapBuilderLJIIIZ = C20139813kP.LJIIIZ(listenAwemeFragmentVMU, null);
            eventMapBuilderLJIIIZ.appendParam("to_status", str);
            if (zBooleanValue) {
                str2 = "on";
            }
            eventMapBuilderLJIIIZ.appendParam("current_video_timing", str2);
            eventMapBuilderLJIIIZ.appendParam("is_current_video_over", C427220GiL.LIZ(zBooleanValue2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("select_timing_mode", eventMapBuilderLJIIIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "selectTimingModeEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;IZZ)V", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1007S0100000_21 aLambdaS1007S0100000_21, Object obj, Object obj2, Object obj3) {
        String strLIZJ;
        boolean zEquals;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        C898510Z6o dataList = (C898510Z6o) obj;
        List<String> urlList = (List) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        if (iIntValue == 5 || iIntValue == 900) {
            ((C895480Yxr) aLambdaS1007S0100000_21.l0).getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeLynxFeedItem: urlList: ");
            sb.append(urlList);
            CachalotALog.LIZIZ("DynamicDocumentConfig", StringBuilderCache.release(sb));
            List<FeedStructModel> listLJI = FlatFeedModelToListHelperKt.LJIIIIZZ(dataList).LJI();
            for (String str : urlList) {
                for (FeedStructModel feedStructModel : listLJI) {
                    RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
                    String asString = null;
                    if (renderInfoItem != null) {
                        strLIZJ = renderInfoItem.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    if (Intrinsics.areEqual(strLIZJ, ProfileManager.VERSION)) {
                        RenderInfoItem renderInfoItem2 = feedStructModel.getRenderInfoItem();
                        if (renderInfoItem2 != null && (jsonObjectLIZ = renderInfoItem2.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("schema")) != null && (asString = jsonElement.getAsString()) != null) {
                            zEquals = asString.equals(str);
                        } else {
                            zEquals = false;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(" find feed struct,need remove: ");
                        sb2.append(zEquals);
                        sb2.append(" schema: ");
                        sb2.append(asString);
                        sb2.append(" itemUrl: ");
                        sb2.append(str);
                        CachalotALog.LJ("DynamicDocumentConfig", StringBuilderCache.release(sb2));
                        if (zEquals) {
                            boolean zRemove = FlatFeedModelToListHelperKt.LJIIIIZZ(dataList).LIZ(feedStructModel).remove();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(" removeLynxFeedItem status:");
                            sb3.append(zRemove);
                            sb3.append(" itemUrl:");
                            sb3.append(str);
                            CachalotALog.LJ("DynamicDocumentConfig", StringBuilderCache.release(sb3));
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
