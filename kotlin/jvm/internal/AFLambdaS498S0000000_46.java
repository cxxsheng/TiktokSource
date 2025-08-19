package kotlin.jvm.internal;

import X.C0ME3;
import X.C1231650i2y;
import X.C552270LeY;
import X.C555760LkB;
import X.C555770LkC;
import X.InterfaceC2205021BBp;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.c2feed.exp.C2ChunkRequestExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecFeedListFpsOpt;
import com.ss.android.ugc.aweme.c2feed.flow.C2RecommendOuterFlow;
import com.ss.android.ugc.aweme.c2feed.helper.C2GlobalVariable;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryEasyQuitExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryRoundQuitExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecFastRefreshOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.ui.HomePageTabUiConfigManagerInnerProxy;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class AFLambdaS498S0000000_46 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(3);
    public final int $t;

    public static AFLambdaS498S0000000_46 get$arr$(int i) {
        AFLambdaS498S0000000_46 aFLambdaS498S0000000_46 = (AFLambdaS498S0000000_46) arr$.get(i);
        if (aFLambdaS498S0000000_46 != null) {
            return aFLambdaS498S0000000_46;
        }
        arr$.compareAndSet(i, null, new AFLambdaS498S0000000_46(i));
        return (AFLambdaS498S0000000_46) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS498S0000000_46(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS498S0000000_46 aFLambdaS498S0000000_46, Object obj, Object obj2, Object obj3) {
        List noName_0 = (List) obj;
        ((Number) obj2).intValue();
        List items = (List) obj3;
        Intrinsics.checkNotNullParameter(noName_0, "$noName_0");
        Intrinsics.checkNotNullParameter(items, "items");
        return items;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS498S0000000_46 aFLambdaS498S0000000_46, Object obj, Object obj2, Object obj3) {
        View view = (View) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(view, "view");
        view.setAlpha(HomePageTabUiConfigManagerInnerProxy.LIZ.LJI(zBooleanValue, zBooleanValue2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS498S0000000_46 aFLambdaS498S0000000_46, Object obj, Object obj2, Object obj3) {
        C2FeedArguments.Builder assembleC2FeedForHomeTab = (C2FeedArguments.Builder) obj;
        Intrinsics.checkNotNullParameter(assembleC2FeedForHomeTab, "$this$assembleC2FeedForHomeTab");
        Intrinsics.checkNotNullParameter((C0ME3) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((InterfaceC2205021BBp) obj3, "<unused var>");
        AFLambdaS405S0000000_46 pageConfigBuilder = AFLambdaS405S0000000_46.get$arr$(96);
        assembleC2FeedForHomeTab.getClass();
        Intrinsics.checkNotNullParameter(pageConfigBuilder, "pageConfigBuilder");
        assembleC2FeedForHomeTab.LIZ = pageConfigBuilder;
        assembleC2FeedForHomeTab.LIZJ = new C1231650i2y() { // from class: X.14MX
            {
                MapsKt__MapsKt.mapOf(TuplesKt.to(C2MobEventName.DUAL_SCENE_SLIDE, new AbstractC20294214Mf() { // from class: X.1BHY
                    {
                        C2MobEventName c2MobEventName = C2MobEventName.DUAL_SCENE_SLIDE;
                    }

                    @Override // X.AbstractC20294114Me
                    public final Map<String, String> LIZIZ(Object obj4) {
                        if (C2EntryEasyQuitExp.LIZ() || C2EntryRoundQuitExp.LIZ()) {
                            Keva keva = C2207491BLc.LIZ;
                            C2207661BLt.LIZIZ.getClass();
                            C2207491BLc.LIZLLL(C2207661BLt.LIZJ, null);
                        }
                        return MapsKt__MapsKt.emptyMap();
                    }
                }), TuplesKt.to(C2MobEventName.STAY_TIME, new AbstractC20294514Mi<C2204891BBc>() { // from class: X.1BHX
                    {
                        C2MobEventName c2MobEventName = C2MobEventName.STAY_TIME;
                    }

                    @Override // X.AbstractC20294414Mh
                    public final Map LIZJ(C1B8Z c1b8z) {
                        C2204891BBc extras = (C2204891BBc) c1b8z;
                        Intrinsics.checkNotNullParameter(extras, "extras");
                        if (C2EntryEasyQuitExp.LIZ() || C2EntryRoundQuitExp.LIZ()) {
                            Keva keva = C2207491BLc.LIZ;
                            C2207641BLr.LIZIZ.getClass();
                            C2207491BLc.LIZLLL(C2207641BLr.LIZJ, Long.valueOf(extras.LIZ));
                        }
                        return MapsKt__MapsKt.emptyMap();
                    }
                }));
            }

            @Override // X.C1231650i2y
            public final Map<String, String> LIZ(C1BBI cardMobInfo) {
                Intrinsics.checkNotNullParameter(cardMobInfo, "cardMobInfo");
                String strLJFF = C1671410tUG.LJFF(cardMobInfo.LIZ);
                String strLJI = C1671410tUG.LJI(cardMobInfo.LIZ);
                String strLJ = C1671410tUG.LJ(cardMobInfo.LIZ);
                String strLIZ = C1671410tUG.LIZ(cardMobInfo.LIZ);
                HashMap map = new HashMap();
                if (StringExtKt.isNotNullOrEmpty(strLJFF)) {
                    Intrinsics.checkNotNull(strLJFF);
                    map.put("search_query_all", strLJFF);
                }
                if (StringExtKt.isNotNullOrEmpty(strLJI)) {
                    Intrinsics.checkNotNull(strLJI);
                    map.put("sim_score", strLJI);
                }
                if (StringExtKt.isNotNullOrEmpty(strLJ)) {
                    Intrinsics.checkNotNull(strLJ);
                    map.put("keyphrase_recall_type", strLJ);
                }
                if (StringExtKt.isNotNullOrEmpty(strLIZ)) {
                    Intrinsics.checkNotNull(strLIZ);
                    map.put("content_understand_info", strLIZ);
                }
                return map;
            }

            @Override // X.C1231650i2y
            public final Map<String, String> LIZJ(C2CardContext cardContext) {
                Aweme aweme;
                Intrinsics.checkNotNullParameter(cardContext, "cardContext");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Aweme aweme2 = cardContext.l;
                if (aweme2 != null && C1BCM.LJI(aweme2) && (aweme = cardContext.l) != null && C1BCM.LJII(aweme)) {
                    linkedHashMap.put("is_auto_play", ProfileManager.VERSION);
                }
                linkedHashMap.put("process_id", C2VariableStore.INSTANCE.getProcessId("homepage_square"));
                String strLJFF = C1671410tUG.LJFF(cardContext.l);
                if (strLJFF != null && StringExtKt.isNotNullOrEmpty(strLJFF)) {
                    linkedHashMap.put("search_query_all", strLJFF);
                }
                String strLJI = C1671410tUG.LJI(cardContext.l);
                if (strLJI != null && StringExtKt.isNotNullOrEmpty(strLJI)) {
                    linkedHashMap.put("sim_score", strLJI);
                }
                String strLJ = C1671410tUG.LJ(cardContext.l);
                if (strLJ != null && StringExtKt.isNotNullOrEmpty(strLJ)) {
                    linkedHashMap.put("keyphrase_recall_type", strLJ);
                }
                String strLIZ = C1671410tUG.LIZ(cardContext.l);
                if (strLIZ != null && StringExtKt.isNotNullOrEmpty(strLIZ)) {
                    linkedHashMap.put("content_understand_info", strLIZ);
                }
                return linkedHashMap;
            }
        };
        AFLambdaS405S0000000_46 cardConfigBuilder = AFLambdaS405S0000000_46.get$arr$(101);
        Intrinsics.checkNotNullParameter(cardConfigBuilder, "cardConfigBuilder");
        assembleC2FeedForHomeTab.LIZIZ = cardConfigBuilder;
        C2RecommendOuterFlow c2RecommendOuterFlow = C2GlobalVariable.LIZJ;
        boolean z = true;
        if (c2RecommendOuterFlow == null) {
            z = true;
            c2RecommendOuterFlow = new C2RecommendOuterFlow(new C555760LkB(null, new C552270LeY(true, 0, 0L, ((Boolean) C2RecFastRefreshOpt.LIZ.getValue()).booleanValue(), 6), new C555770LkC(true), true, ((Boolean) C2ChunkRequestExp.LIZIZ.getValue()).booleanValue(), 1), 3);
            C2GlobalVariable.LIZJ = c2RecommendOuterFlow;
        }
        assembleC2FeedForHomeTab.LJ = c2RecommendOuterFlow;
        C1231650i2y c1231650i2y = assembleC2FeedForHomeTab.LIZJ;
        if (!C2RecFeedListFpsOpt.LIZ().LIZ() || !C2RecFeedListFpsOpt.LIZ().LIZIZ()) {
            z = false;
        }
        c1231650i2y.b = z;
        return Unit.INSTANCE;
    }
}
