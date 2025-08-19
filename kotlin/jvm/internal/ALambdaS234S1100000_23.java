package kotlin.jvm.internal;

import X.C979800bUl;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2FragmentV2;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2FragmentV2$sendUserDataCollect$1;
import com.ss.android.ugc.aweme.basic.experiment.manage.GrouponContainerOptExperiment;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment$sendUserDataCollect$1;
import com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes17.dex */
public class ALambdaS234S1100000_23 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS234S1100000_23(NearbyContainerFragment nearbyContainerFragment, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = nearbyContainerFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS234S1100000_23(NearbyC2FragmentV2 nearbyC2FragmentV2, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = nearbyC2FragmentV2;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS234S1100000_23 aLambdaS234S1100000_23, Object obj, Object obj2) {
        String str = (String) obj;
        NearbyPageType nearbyPageType = ((NearbyC2FragmentV2) aLambdaS234S1100000_23.l1).f7938m;
        if (str == null && (str = aLambdaS234S1100000_23.s0) == null) {
            str = "";
        }
        if (GrouponContainerOptExperiment.LIZ() && nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new NearbyC2FragmentV2$sendUserDataCollect$1(str, nearbyPageType, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0bsQ, X.1B2O] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS234S1100000_23 aLambdaS234S1100000_23, Object obj, Object obj2) {
        NearbyFeedStyle nearbyFeedStyleLIZ;
        C979800bUl feedConfig;
        String str = (String) obj;
        String str2 = (String) obj2;
        ((NearbyContainerFragment) aLambdaS234S1100000_23.l1).B = new Pair<>(str, str2);
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = NewNearbyUndertakeManager.instanceHelper.LIZ(((NearbyContainerFragment) aLambdaS234S1100000_23.l1).getPageType(), true);
        if (newNearbyUndertakeManagerLIZ != null && (feedConfig = newNearbyUndertakeManagerLIZ.getFeedConfig()) != null) {
            nearbyFeedStyleLIZ = feedConfig.LIZ();
        } else {
            nearbyFeedStyleLIZ = null;
        }
        if (nearbyFeedStyleLIZ != ((NearbyContainerFragment) aLambdaS234S1100000_23.l1).GV() && nearbyFeedStyleLIZ != null) {
            NearbyContainerFragment nearbyContainerFragment = (NearbyContainerFragment) aLambdaS234S1100000_23.l1;
            if (nearbyFeedStyleLIZ.isDual()) {
                NearbyC2BaseFragment nearbyC2BaseFragment = nearbyContainerFragment.x;
                if (nearbyC2BaseFragment != null) {
                    nearbyC2BaseFragment.s(str, str2);
                }
            } else {
                NearByFullScreenFragment nearByFullScreenFragment = nearbyContainerFragment.y;
                if (nearByFullScreenFragment != null) {
                    nearByFullScreenFragment.s(str, str2);
                }
            }
        }
        ?? r0 = ((NearbyContainerFragment) aLambdaS234S1100000_23.l1).z;
        if (r0 != 0) {
            r0.s(str, str2);
        }
        NearbyPageType pageType = ((NearbyContainerFragment) aLambdaS234S1100000_23.l1).getPageType();
        if (str == null && (str = aLambdaS234S1100000_23.s0) == null) {
            str = "";
        }
        if (pageType == NearbyPageType.TAB_GROUP_BUY) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new NearbyContainerFragment$sendUserDataCollect$1(str, pageType, null), 3, null);
        }
        return Unit.INSTANCE;
    }
}
