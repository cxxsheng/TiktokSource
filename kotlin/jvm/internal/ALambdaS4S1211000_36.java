package kotlin.jvm.internal;

import X.C1851030y9y;
import Y.AConsumerS123S0100000_36;
import Y.AFunctionS468S0100000_36;
import Y.AOSubscribeS763S0100000_12;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.relations.TopOnlineUserListController;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS4S1211000_36 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1211000_36 aLambdaS4S1211000_36) {
        List<RecommendFriendsInfo> arrayList;
        C1851030y9y userActiveStatusController;
        List<RecommendFriendsInfo> friends;
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh ttt ");
        sb.append(aLambdaS4S1211000_36.z3);
        sb.append(", ");
        sb.append(aLambdaS4S1211000_36.s0);
        sb.append(", ");
        sb.append(aLambdaS4S1211000_36.i4);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        RecommendUserResponse recommendUserResponse = (RecommendUserResponse) aLambdaS4S1211000_36.l1;
        if (recommendUserResponse == null || (friends = recommendUserResponse.getFriends()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) friends)) == null) {
            arrayList = new ArrayList<>();
        }
        if (aLambdaS4S1211000_36.z3 && (userActiveStatusController = ((TopOnlineLogic) aLambdaS4S1211000_36.l2).getUserActiveStatusController()) != null) {
            userActiveStatusController.LIZIZ((RecommendUserResponse) aLambdaS4S1211000_36.l1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ((TopOnlineLogic) aLambdaS4S1211000_36.l2).mSortDisposable = Observable.create(new AOSubscribeS763S0100000_12(arrayList, 16)).subscribeOn(Schedulers.computation()).doOnNext(new AConsumerS123S0100000_36((Function1) new ALambdaS509S0200000_36((TopOnlineLogic) aLambdaS4S1211000_36.l2, (TopOnlineLogic) linkedHashSet, (Set<String>) 83), 80)).map(new AFunctionS468S0100000_36(new ALambdaS920S0100000_36((TopOnlineLogic) aLambdaS4S1211000_36.l2, 456), 11)).doOnNext(new AConsumerS123S0100000_36((Function1) new ALambdaS509S0200000_36((TopOnlineLogic) aLambdaS4S1211000_36.l2, (TopOnlineLogic) linkedHashSet, (Set<String>) 84), 80)).map(new AFunctionS468S0100000_36(new ALambdaS509S0200000_36((RecommendUserResponse) aLambdaS4S1211000_36.l1, (TopOnlineLogic) aLambdaS4S1211000_36.l2, 85), 11)).map(new AFunctionS468S0100000_36(AFLambdaS387S0000000_29.get$arr$(144), 11)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS25S1101000_36(aLambdaS4S1211000_36.s0, (TopOnlineLogic) aLambdaS4S1211000_36.l2, aLambdaS4S1211000_36.i4, 3), 80), new AConsumerS123S0100000_36((Function1) AFLambdaS365S0000000_12.get$arr$(509), 80));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS4S1211000_36 r17) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS4S1211000_36.invoke$0(kotlin.jvm.internal.ALambdaS4S1211000_36):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1211000_36(boolean z, String str, int i, RecommendUserResponse recommendUserResponse, TopOnlineLogic topOnlineLogic, int i2) {
        super(0);
        this.$t = i2;
        this.z3 = z;
        this.s0 = str;
        this.i4 = i;
        this.l1 = recommendUserResponse;
        this.l2 = topOnlineLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1211000_36(boolean z, String str, int i, RecommendUserResponse recommendUserResponse, TopOnlineUserListController topOnlineUserListController, int i2) {
        super(0);
        this.$t = i2;
        this.z3 = z;
        this.s0 = str;
        this.i4 = i;
        this.l1 = recommendUserResponse;
        this.l2 = topOnlineUserListController;
    }
}
