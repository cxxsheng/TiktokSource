package com.ss.android.ugc.aweme.miniluna.share.sync;

import X.AbstractC2193511AmI;
import X.C2198171Ato;
import X.InterfaceC411250Fxg;
import Y.AFunctionS443S0100000_9;
import com.ss.android.ugc.aweme.miniluna.api.ShareApi;
import com.ss.android.ugc.aweme.miniluna.idl.share.ShareCountRequest;
import com.ss.android.ugc.aweme.miniluna.idl.share.ShareItem;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public abstract class ShareCountService extends AbstractC2193511AmI<Integer, List<? extends String>> {
    public static final /* synthetic */ int LJ = 0;
    public String LIZLLL;

    public abstract String LJIIJ();

    public ShareCountService() {
        super(0);
        this.LIZLLL = "";
    }

    @Override // X.AbstractC2193511AmI
    public final Observable<List<? extends String>> LJIIIZ(List<? extends Pair<? extends InterfaceC411250Fxg, ? extends Integer>> states) {
        Intrinsics.checkNotNullParameter(states, "states");
        ShareApi.LIZ.getClass();
        ShareApi shareApi = C2198171Ato.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(states, 10));
        Iterator<? extends Pair<? extends InterfaceC411250Fxg, ? extends Integer>> it = states.iterator();
        while (it.hasNext()) {
            arrayList.add(new ShareItem(LJIIJ(), it.next().getFirst().getId()));
        }
        Observable map = shareApi.reportShareCount(new ShareCountRequest(arrayList, this.LIZLLL)).map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(158), 5));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
