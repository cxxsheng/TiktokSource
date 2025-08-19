package com.ss.android.ugc.aweme.goldbooster.feed;

import X.C1143210fkK;
import Y.AConsumerS112S0100000_25;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.ugc.aweme.RapidRedPacketStruct;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class GoldBoosterVideoDelegate {
    public final View LIZ;
    public final IFeedViewHolder LIZIZ;
    public Aweme LIZJ;
    public final List<Disposable> LIZLLL = new ArrayList();
    public boolean LJ;
    public final IGoldBoosterService LJFF;

    public final void LIZ() {
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            Disposable disposable = (Disposable) it.next();
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        ((ArrayList) this.LIZLLL).clear();
    }

    public final void LIZIZ() {
        RapidRedPacketStruct rapidRedPacketStruct;
        String str;
        RapidRedPacketStruct rapidRedPacketStruct2;
        this.LJ = true;
        Aweme aweme = this.LIZJ;
        if (aweme != null && (rapidRedPacketStruct = aweme.rapidRedPacket) != null && rapidRedPacketStruct.videoType == 1) {
            IGoldBoosterService iGoldBoosterService = this.LJFF;
            if (aweme != null && (rapidRedPacketStruct2 = aweme.rapidRedPacket) != null) {
                str = rapidRedPacketStruct2.popUpSource;
            } else {
                str = null;
            }
            Observable<C1143210fkK> observableRequestActivityPopup = iGoldBoosterService.requestActivityPopup(str, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.goldbooster.feed.GoldBoosterVideoDelegate$onViewHolderSelected$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            });
            final ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(this, 107);
            Disposable disposableSubscribe = observableRequestActivityPopup.filter(new Predicate(aLambdaS909S0100000_25) { // from class: X.0fnV
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS909S0100000_25, "function");
                    this.a = aLambdaS909S0100000_25;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 108), 61), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(379), 61));
            if (disposableSubscribe != null) {
                ((ArrayList) this.LIZLLL).add(disposableSubscribe);
            }
        }
    }

    public GoldBoosterVideoDelegate(View view, Fragment fragment, IFeedViewHolder iFeedViewHolder) {
        this.LIZ = view;
        this.LIZIZ = iFeedViewHolder;
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        Intrinsics.checkNotNullExpressionValue(iGoldBoosterServiceLIZ, "getService(...)");
        this.LJFF = iGoldBoosterServiceLIZ;
    }
}
