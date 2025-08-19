package com.ss.android.ugc.aweme.c2feed.helper;

import X.C1BH4;
import X.C1BHC;
import X.C1BHE;
import X.C1BHL;
import X.C1BHM;
import X.C1BHO;
import X.C569030MDi;
import X.C788130Up6;
import X.InterfaceC1665400tKZ;
import X.InterfaceC1682730tmW;
import android.app.Activity;
import android.text.TextUtils;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.c2feed.api.C2RecommendApi;
import com.ss.android.ugc.aweme.c2feed.exp.C2ChunkRequestExp;
import com.ss.android.ugc.aweme.c2feed.flow.C2RecommendOuterFlow;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2CommonParamExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2PrefetchHelper {
    public static final Set<String> LIZ = new LinkedHashSet();
    public static final Map<String, String> LIZIZ = new LinkedHashMap();
    public static final Map<String, C1BHE> LIZJ = new LinkedHashMap();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(101));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes6.dex */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status ERROR;
        public static final Status SUCCESS;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("SUCCESS", 0);
            SUCCESS = status;
            Status status2 = new Status("ERROR", 1);
            ERROR = status2;
            Status[] statusArr = {status, status2};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i) {
        }
    }

    public static String LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2_CLICK_PREFETCH_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void LIZLLL(C1BHC params) {
        ComponentActivity componentActivity;
        Aweme currentItem;
        String aid;
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(params, "params");
        if (TextUtils.isEmpty(params.LIZ)) {
            return;
        }
        Set<String> set = LIZ;
        if (set.contains(params.LIZ)) {
            return;
        }
        set.add(params.LIZ);
        LIZIZ.put(params.LIZ, params.LIZJ);
        C1BHE c1bhe = params.LIZLLL;
        if (c1bhe != null) {
            LIZJ.put(params.LIZ, c1bhe);
        }
        if (C2CommonParamExp.LIZ()) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null && (strCurrentShowTab = topTabAbility.currentShowTab(true)) != null) {
                C2VariableStore.INSTANCE.getClass();
                C2VariableStore.LJIJJLI("homepage_square", strCurrentShowTab);
            }
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) currentActivity) != null) {
                C788130Up6.LIZ.getClass();
                InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) C788130Up6.LJFF(InterfaceC1665400tKZ.class, componentActivity);
                if (interfaceC1682730tmW != null && (currentItem = interfaceC1682730tmW.getCurrentItem()) != null && (aid = currentItem.getAid()) != null) {
                    C2VariableStore.INSTANCE.getClass();
                    C2VariableStore.LJIL("homepage_square", aid);
                }
            }
        }
        C1BHO c1bho = (C1BHO) LIZLLL.getValue();
        final Function0<FeedItemList> function0 = params.LIZIZ;
        c1bho.LIZ(new C1BHM<FeedItemList>() { // from class: X.1BHG
            @Override // X.C1BHM
            public final FeedItemList LIZ() {
                return function0.invoke();
            }
        }, LIZIZ(params.LIZ));
    }

    public static C1BHC LIZ(C2PreloadType prefetchType, boolean z) {
        boolean z2;
        C1BHE c1bhe;
        Intrinsics.checkNotNullParameter(prefetchType, "prefetchType");
        if (((Number) C2ChunkRequestExp.LIZ.getValue()).intValue() == 2) {
            z2 = true;
            c1bhe = new C1BHE(0);
        } else {
            z2 = false;
            c1bhe = null;
        }
        Lazy<C2RecommendApi> lazy = C2RecommendOuterFlow.W;
        return new C1BHC(C1BH4.LIZ(false, z, z2, c1bhe, 1), prefetchType.getType(), c1bhe);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C569030MDi LIZJ(long j, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C1BHL c1bhlLIZJ = ((C1BHO) LIZLLL.getValue()).LIZJ(j, LIZIZ(eventType));
        if (c1bhlLIZJ.LIZIZ == 0) {
            return new C569030MDi(Status.SUCCESS, (FeedItemList) c1bhlLIZJ.LIZ);
        }
        return new C569030MDi(Status.ERROR, null);
    }
}
