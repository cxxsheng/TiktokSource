package com.ss.android.ugc.aweme.closefriends;

import X.AnonymousClass1175;
import X.AnonymousClass1178;
import X.AnonymousClass1179;
import X.C10W3;
import X.C117F;
import X.C117I;
import X.C381700Er7;
import X.C381730ErA;
import X.C381740ErB;
import X.C382220Erx;
import X.C382230Ery;
import X.C382270Es2;
import X.InterfaceC1402490mUW;
import X.InterfaceC194796112x;
import Y.AFunctionS442S0100000_8;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendRelationStatus;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendsSyncConfig;
import com.ss.android.ugc.aweme.closefriends.relation.event.CloseFriendsEventCenter;
import com.ss.android.ugc.aweme.closefriends.relation.logic.CloseFriendsChangeWidget;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS137S1200000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CloseFriendsDataServiceImpl implements ICloseFriendsDataService {
    public static volatile CloseFriendsDataServiceImpl LIZIZ;
    public final C381730ErA LIZ = C381730ErA.LIZ;

    public static CloseFriendsDataServiceImpl LJIILL() {
        if (LIZIZ == null) {
            synchronized (CloseFriendsDataServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CloseFriendsDataServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final InterfaceC194796112x LJI() {
        return new InterfaceC194796112x() { // from class: X.0ErE
            @Override // X.InterfaceC194796112x
            public final MutableLiveData LIZIZ() {
                if (!C381780ErF.LIZIZ) {
                    C381780ErF.LIZIZ = true;
                    C381780ErF.LIZ.postValue(CloseFriendsDataService.INSTANCE.LJIIIIZZ());
                }
                return C381780ErF.LIZ;
            }

            @Override // X.InterfaceC194796112x
            public final boolean LIZJ(int i) {
                return C117F.LIZ(i);
            }

            @Override // X.InterfaceC194796112x
            public final String LIZ(int i) {
                if (!CloseFriendsRelationService.LIZIZ.getTwoWayCloseFriendEnable()) {
                    return "";
                }
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                return "";
                            }
                            return "已移除密友";
                        }
                        return "已添加对方为密友";
                    }
                    return "已取消密友申请";
                }
                return "已发送密友申请";
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final Observable<Boolean> ensureCacheLoaded() {
        return C381700Er7.LIZIZ.LJIIZILJ(ApiTable.CloseFriend, PageSessionHandleDelay.DEFAULT);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final Map<String, CloseFriendModel> LJFF() {
        this.LIZ.getClass();
        Map<String, CloseFriendModel> result = C381700Er7.LIZIZ.LJJ().getResult();
        if (result == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return result;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final boolean LJIIIZ() {
        C381700Er7 c381700Er7 = C381700Er7.LIZIZ;
        ApiTable apiTable = ApiTable.CloseFriend;
        if (!c381700Er7.LJIJ(apiTable) || (c381700Er7.LJJIFFI(apiTable) && c381700Er7.LJIIJJI(apiTable))) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final int LIZ() {
        Map<String, CloseFriendModel> mapLJFF = LJFF();
        int i = 0;
        if (!mapLJFF.isEmpty()) {
            Iterator<Map.Entry<String, CloseFriendModel>> it = mapLJFF.entrySet().iterator();
            while (it.hasNext()) {
                if (C117F.LIZ(it.next().getValue().getCloseFriendType())) {
                    i++;
                }
            }
        }
        return i;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final List<String> LJIIIIZZ() {
        Map<String, CloseFriendModel> mapLJFF = LJFF();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, CloseFriendModel> entry : mapLJFF.entrySet()) {
            if (C117F.LIZ(entry.getValue().getCloseFriendType())) {
                String uid = entry.getValue().getUid();
                if (uid == null) {
                    uid = "";
                }
                arrayList.add(uid);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final Observable LJIIL() {
        Observable observableFlatMap = ensureDataSyncReady(new CloseFriendsSyncConfig("StoryFriends")).flatMap(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(167), 0)).flatMap(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(169), 0));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final Observable LJIIJJI() {
        Observable map = ensureDataSyncReady(new CloseFriendsSyncConfig("moment query")).flatMap(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(164), 0)).flatMap(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(165), 0)).map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(166), 0));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final int getMyCfCount() {
        boolean zLIZ;
        com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService closeFriendsRelationService = com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService.LIZIZ;
        boolean twoWayCloseFriendEnable = closeFriendsRelationService.getTwoWayCloseFriendEnable();
        boolean zLIZLLL = closeFriendsRelationService.LIZLLL();
        Map<String, CloseFriendModel> mapLJFF = LJFF();
        int i = 0;
        if (!mapLJFF.isEmpty()) {
            i = 0;
            for (Map.Entry<String, CloseFriendModel> entry : mapLJFF.entrySet()) {
                if (zLIZLLL) {
                    zLIZ = C117F.LIZ(entry.getValue().getCloseFriendType());
                } else if (twoWayCloseFriendEnable) {
                    if (entry.getValue().getCloseFriendType() == 3) {
                        i++;
                    }
                } else {
                    zLIZ = C117F.LIZ(entry.getValue().getCloseFriendType());
                }
                if (zLIZ) {
                    i++;
                }
            }
        }
        return i;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final CloseFriendModel LIZLLL(String str) {
        return this.LIZ.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final InterfaceC1402490mUW LJIILIIL(C10W3 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new CloseFriendsChangeWidget(config);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final int LIZIZ(String str) {
        CloseFriendModel closeFriendModelLIZ = this.LIZ.LIZ(str);
        if (closeFriendModelLIZ != null) {
            return closeFriendModelLIZ.getCloseFriendType();
        }
        return CloseFriendRelationStatus.None.getValue();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final CloseFriendRelationStatus LJII(Integer num) {
        if (num != null) {
            num.intValue();
            return C117F.LIZIZ(num.intValue());
        }
        return CloseFriendRelationStatus.None;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final CloseFriendRelationStatus LJIILJJIL(String str) {
        int value;
        CloseFriendModel closeFriendModelLIZ = this.LIZ.LIZ(str);
        if (closeFriendModelLIZ != null) {
            value = closeFriendModelLIZ.getCloseFriendType();
        } else {
            value = CloseFriendRelationStatus.None.getValue();
        }
        return C117F.LIZIZ(value);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final Observable<Boolean> ensureDataSyncReady(CloseFriendsSyncConfig syncConfig) {
        Intrinsics.checkNotNullParameter(syncConfig, "syncConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call ensureDataSyncReady, ");
        sb.append(syncConfig.LIZ);
        C117I.LIZ(StringBuilderCache.release(sb));
        return C381700Er7.LIZIZ.LJIILL(ApiTable.CloseFriend, RequestSource.CLOSE_FRIENDS, syncConfig.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final Disposable LIZJ(C382220Erx c382220Erx, Function1<? super C382270Es2, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (c382220Erx == null) {
            c382220Erx = C382230Ery.LIZ(AFLambdaS360S0000000_8.get$arr$(170));
        }
        return CloseFriendsEventCenter.LIZIZ(c382220Erx, listener);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final Disposable LJ(AnonymousClass1175 config, AnonymousClass1178 listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        AnonymousClass1179 anonymousClass1179 = new AnonymousClass1179(config, listener);
        anonymousClass1179.LIZIZ();
        return anonymousClass1179;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.ICloseFriendsDataService
    public final void LJIIJ(String reason, List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ.LIZJ(items, "updateRelationAndNotify", new ALambdaS137S1200000_8(items, (List<C381740ErB>) reason, (String) this, (CloseFriendsDataServiceImpl) 2));
    }
}
