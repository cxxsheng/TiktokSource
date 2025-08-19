package com.ss.android.ugc.aweme.tag.datasource;

import X.C1385200m2d;
import X.C2318551FiU;
import X.InterfaceC742720Sy3;
import Y.AContinuationS313S0200000_29;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.friends.api.SummonFriendApi;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tag.api.TagDataApi;
import com.ss.android.ugc.aweme.tag.datasource.TagPanelDataCenter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TagPanelDataCenter implements InterfaceC742720Sy3 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(177));
    public long LIZIZ;

    @Override // X.InterfaceC742720Sy3
    public final Observable<C1385200m2d> LIZ(boolean z) {
        final boolean z2 = !z;
        Observable<C1385200m2d> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0T0P
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C1385200m2d> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                ((C0T0Q) this.LIZ.LIZ.getValue()).LIZ(z2, true).continueWith(new AContinuationS313S0200000_29(emitter, this.LIZ, 1), Task.UI_THREAD_EXECUTOR);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // X.InterfaceC742720Sy3
    public final Observable<C1385200m2d> LIZJ(final String keyword, boolean z) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (!z) {
            this.LIZIZ = 0L;
        }
        Observable<C1385200m2d> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0m2e
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C1385200m2d> emitter) {
                long size;
                boolean zIsHasMore;
                List<SummonFriendItem> items;
                UrlModel avatarThumb;
                Integer numValueOf;
                String nickname;
                String enterpriseVerifyReason;
                String secUid;
                String uid;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                try {
                    InterfaceC758920Tj5 summonFriendService = C2268221DjV.LIZ().getSummonFriendService();
                    String str = keyword;
                    long j = this.LIZIZ;
                    ((C1279710jIU) summonFriendService).getClass();
                    SummonFriendList summonFriendListBody = SummonFriendApi.LIZ.searchFriends(str, 20L, j, 1, "at_user", 1).execute().body();
                    ArrayList arrayList = null;
                    arrayList = null;
                    if (summonFriendListBody != null && (items = summonFriendListBody.getItems()) != null) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
                        for (SummonFriendItem summonFriendItem : items) {
                            User user = summonFriendItem.getUser();
                            if (user != null) {
                                avatarThumb = user.getAvatarThumb();
                            } else {
                                avatarThumb = null;
                            }
                            User user2 = summonFriendItem.getUser();
                            if (user2 != null) {
                                numValueOf = Integer.valueOf(user2.getFollowStatus());
                            } else {
                                numValueOf = null;
                            }
                            int iLJI = C0G0D.LJI(numValueOf);
                            User user3 = summonFriendItem.getUser();
                            if (user3 != null) {
                                nickname = user3.getNickname();
                            } else {
                                nickname = null;
                            }
                            User user4 = summonFriendItem.getUser();
                            if (user4 != null) {
                                enterpriseVerifyReason = user4.getEnterpriseVerifyReason();
                            } else {
                                enterpriseVerifyReason = null;
                            }
                            User user5 = summonFriendItem.getUser();
                            if (user5 != null) {
                                secUid = user5.getSecUid();
                            } else {
                                secUid = null;
                            }
                            User user6 = summonFriendItem.getUser();
                            if (user6 != null) {
                                uid = user6.getUid();
                            } else {
                                uid = null;
                            }
                            arrayList2.add(new C1396660mL7(avatarThumb, iLJI, nickname, enterpriseVerifyReason, secUid, 0, uid));
                        }
                        arrayList = arrayList2;
                    }
                    TagPanelDataCenter tagPanelDataCenter = this;
                    long j2 = tagPanelDataCenter.LIZIZ;
                    if (arrayList != null) {
                        size = arrayList.size();
                    } else {
                        size = 0;
                    }
                    tagPanelDataCenter.LIZIZ = j2 + size;
                    ArrayList arrayListEmptyList = arrayList;
                    if (arrayList == null) {
                        arrayListEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (summonFriendListBody == null) {
                        zIsHasMore = false;
                    } else {
                        zIsHasMore = summonFriendListBody.isHasMore();
                    }
                    emitter.onNext(new C1385200m2d(arrayListEmptyList, zIsHasMore));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tag.dat3.TagPanelDataCenter$searchUserInfo$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // X.InterfaceC742720Sy3
    public final Observable<C2318551FiU> LIZIZ(String keyword, String recommendStrategy, String currentFrameUri) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(recommendStrategy, "recommendStrategy");
        Intrinsics.checkNotNullParameter(currentFrameUri, "currentFrameUri");
        return ((TagDataApi.Api) TagDataApi.LIZ.getValue()).getProductTagList(keyword, recommendStrategy, 1, 20, 0, currentFrameUri);
    }
}
