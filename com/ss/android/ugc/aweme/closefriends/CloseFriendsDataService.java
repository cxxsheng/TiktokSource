package com.ss.android.ugc.aweme.closefriends;

import X.AnonymousClass1175;
import X.AnonymousClass1178;
import X.C10W3;
import X.C382220Erx;
import X.C382270Es2;
import X.InterfaceC1402490mUW;
import X.InterfaceC194796112x;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendRelationStatus;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendsSyncConfig;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CloseFriendsDataService implements ICloseFriendsDataService {
    public static final CloseFriendsDataService INSTANCE = new CloseFriendsDataService();
    public final /* synthetic */ ICloseFriendsDataService LIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final int LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final int LIZIZ(String str) {
        return this.LIZ.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final Disposable LIZJ(C382220Erx c382220Erx, Function1<? super C382270Es2, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.LIZ.LIZJ(c382220Erx, listener);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final CloseFriendModel LIZLLL(String str) {
        return this.LIZ.LIZLLL(str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final Disposable LJ(AnonymousClass1175 config, AnonymousClass1178 listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.LIZ.LJ(config, listener);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final Map<String, CloseFriendModel> LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final InterfaceC194796112x LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final CloseFriendRelationStatus LJII(Integer num) {
        return this.LIZ.LJII(num);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final List<String> LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final boolean LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final void LJIIJ(String reason, List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ.LJIIJ(reason, items);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final Observable LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final Observable LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final InterfaceC1402490mUW LJIILIIL(C10W3 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return this.LIZ.LJIILIIL(config);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final CloseFriendRelationStatus LJIILJJIL(String str) {
        return this.LIZ.LJIILJJIL(str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public Observable<Boolean> ensureCacheLoaded() {
        return this.LIZ.ensureCacheLoaded();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public Observable<Boolean> ensureDataSyncReady(CloseFriendsSyncConfig syncConfig) {
        Intrinsics.checkNotNullParameter(syncConfig, "syncConfig");
        return this.LIZ.ensureDataSyncReady(syncConfig);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final int getMyCfCount() {
        return this.LIZ.getMyCfCount();
    }

    public CloseFriendsDataService() {
        ICloseFriendsDataService iCloseFriendsDataServiceLJIILL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICloseFriendsDataService.class, false);
        if (serviceFromMap != null) {
            iCloseFriendsDataServiceLJIILL = (ICloseFriendsDataService) serviceFromMap;
        } else {
            iCloseFriendsDataServiceLJIILL = CloseFriendsDataServiceImpl.LJIILL();
        }
        this.LIZ = iCloseFriendsDataServiceLJIILL;
    }
}
