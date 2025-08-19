package com.ss.android.ugc.aweme.closefriends;

import X.AnonymousClass1175;
import X.AnonymousClass1178;
import X.C10W3;
import X.C382220Erx;
import X.C382270Es2;
import X.InterfaceC1402490mUW;
import X.InterfaceC194796112x;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendRelationStatus;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendsSyncConfig;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public interface ICloseFriendsDataService {
    int LIZ();

    int LIZIZ(String str);

    Disposable LIZJ(C382220Erx c382220Erx, Function1<? super C382270Es2, Unit> function1);

    CloseFriendModel LIZLLL(String str);

    Disposable LJ(AnonymousClass1175 anonymousClass1175, AnonymousClass1178 anonymousClass1178);

    Map<String, CloseFriendModel> LJFF();

    InterfaceC194796112x LJI();

    CloseFriendRelationStatus LJII(Integer num);

    List<String> LJIIIIZZ();

    boolean LJIIIZ();

    void LJIIJ(String str, List list);

    Observable LJIIJJI();

    Observable LJIIL();

    InterfaceC1402490mUW LJIILIIL(C10W3 c10w3);

    CloseFriendRelationStatus LJIILJJIL(String str);

    Observable<Boolean> ensureCacheLoaded();

    Observable<Boolean> ensureDataSyncReady(CloseFriendsSyncConfig closeFriendsSyncConfig);

    int getMyCfCount();
}
