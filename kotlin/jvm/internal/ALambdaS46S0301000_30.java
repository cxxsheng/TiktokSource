package kotlin.jvm.internal;

import X.C12M5;
import X.C1428350nAE;
import X.C1441220nUz;
import X.C1441270nV4;
import X.C2552809sh;
import X.C260910A4g;
import X.C268930AZc;
import X.C941030aUE;
import X.C953180anp;
import X.InterfaceC1441250nV2;
import X.InterfaceC1441280nV5;
import com.bytedance.android.live.base.model.user.LiveGroupData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.model.GetGroupListResponse;
import com.bytedance.android.live.broadcast.api.model.UserFollowList;
import com.bytedance.android.live.broadcast.api.model.UserFriendsList;
import com.bytedance.android.live.broadcast.preview.viewmodel.FollowerRepository;
import com.bytedance.android.live.broadcast.preview.viewmodel.FollowingRepository;
import com.bytedance.android.live.broadcast.preview.viewmodel.FriendsRepository;
import com.bytedance.android.live.broadcast.preview.viewmodel.GroupRepository;
import com.bytedance.android.live.openplatform.impl.miniappanchor.coupon.AnchorCouponContextService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public class ALambdaS46S0301000_30 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS46S0301000_30 aLambdaS46S0301000_30, Object obj) {
        int iLIZ;
        Throwable th = (Throwable) obj;
        InterfaceC1441280nV5 interfaceC1441280nV5 = ((FollowerRepository) aLambdaS46S0301000_30.l2).LIZ;
        if (interfaceC1441280nV5 != null) {
            if (th != null) {
                iLIZ = C1428350nAE.LIZ(th);
            } else {
                iLIZ = -1;
            }
            interfaceC1441280nV5.LIZ(iLIZ, aLambdaS46S0301000_30.i3, -1, "fans");
        }
        C1441270nV4.LIZ(aLambdaS46S0301000_30.i3, th, (InterfaceC1441250nV2) aLambdaS46S0301000_30.l1, (InterfaceC1441250nV2) aLambdaS46S0301000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS46S0301000_30 aLambdaS46S0301000_30, Object obj) {
        int iLIZ;
        Throwable th = (Throwable) obj;
        InterfaceC1441280nV5 interfaceC1441280nV5 = ((FollowingRepository) aLambdaS46S0301000_30.l2).LIZ;
        if (interfaceC1441280nV5 != null) {
            if (th != null) {
                iLIZ = C1428350nAE.LIZ(th);
            } else {
                iLIZ = -1;
            }
            interfaceC1441280nV5.LIZ(iLIZ, aLambdaS46S0301000_30.i3, -1, "following");
        }
        C1441270nV4.LIZ(aLambdaS46S0301000_30.i3, th, (InterfaceC1441250nV2) aLambdaS46S0301000_30.l1, (InterfaceC1441250nV2) aLambdaS46S0301000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS46S0301000_30 aLambdaS46S0301000_30, Object obj) {
        int iLIZ;
        Throwable th = (Throwable) obj;
        InterfaceC1441280nV5 interfaceC1441280nV5 = ((FriendsRepository) aLambdaS46S0301000_30.l2).LIZ;
        if (interfaceC1441280nV5 != null) {
            if (th != null) {
                iLIZ = C1428350nAE.LIZ(th);
            } else {
                iLIZ = -1;
            }
            interfaceC1441280nV5.LIZ(iLIZ, aLambdaS46S0301000_30.i3, -1, "friend");
        }
        C1441270nV4.LIZ(aLambdaS46S0301000_30.i3, th, (InterfaceC1441250nV2) aLambdaS46S0301000_30.l1, (InterfaceC1441250nV2) aLambdaS46S0301000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS46S0301000_30 aLambdaS46S0301000_30, Object obj) {
        int iLIZ;
        Throwable th = (Throwable) obj;
        InterfaceC1441280nV5 interfaceC1441280nV5 = ((GroupRepository) aLambdaS46S0301000_30.l2).LIZ;
        if (interfaceC1441280nV5 != null) {
            if (th != null) {
                iLIZ = C1428350nAE.LIZ(th);
            } else {
                iLIZ = -1;
            }
            interfaceC1441280nV5.LIZ(iLIZ, aLambdaS46S0301000_30.i3, -1, "chat_group");
        }
        C1441270nV4.LIZ(aLambdaS46S0301000_30.i3, th, (InterfaceC1441250nV2) aLambdaS46S0301000_30.l1, (InterfaceC1441250nV2) aLambdaS46S0301000_30.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS46S0301000_30 aLambdaS46S0301000_30, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        if (((C260910A4g) c12m5.LIZJ).getStatusCode() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get coupon entrance info success, data: ");
            sb.append(c12m5.LIZJ);
            C268930AZc.LIZJ("AnchorCouponContextService", StringBuilderCache.release(sb));
            ((AnchorCouponContextService) aLambdaS46S0301000_30.l2).a.put(Integer.valueOf(aLambdaS46S0301000_30.i3), c12m5.LIZJ);
            ((Function1) aLambdaS46S0301000_30.l1).invoke(c12m5.LIZJ);
        } else {
            C268930AZc.LIZIZ("AnchorCouponContextService", "get coupon entrance info fail, data is null", null);
            ((Function1) aLambdaS46S0301000_30.l0).invoke(new Throwable("entrance info is null"));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS46S0301000_30 aLambdaS46S0301000_30, Object obj) {
        boolean zBooleanValue;
        C941030aUE c941030aUE = (C941030aUE) obj;
        int i = c941030aUE.statusCode;
        if (i == 0) {
            T t2 = c941030aUE.data;
            int i2 = aLambdaS46S0301000_30.i3;
            FollowerRepository followerRepository = (FollowerRepository) aLambdaS46S0301000_30.l2;
            InterfaceC1441250nV2 interfaceC1441250nV2 = (InterfaceC1441250nV2) aLambdaS46S0301000_30.l1;
            InterfaceC1441250nV2 interfaceC1441250nV22 = (InterfaceC1441250nV2) aLambdaS46S0301000_30.l0;
            UserFollowList userFollowList = (UserFollowList) t2;
            List<User> list = userFollowList.a;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1441220nUz((User) it.next()));
            }
            Boolean bool = userFollowList.b;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (i2 == 0) {
                followerRepository.LIZLLL = arrayList.isEmpty();
            }
            followerRepository.LIZ(i2, arrayList);
            followerRepository.LIZJ = zBooleanValue;
            followerRepository.LIZIZ = userFollowList.c;
            followerRepository.LJ = Integer.valueOf(userFollowList.d);
            InterfaceC1441280nV5 interfaceC1441280nV5 = followerRepository.LIZ;
            if (interfaceC1441280nV5 != null) {
                interfaceC1441280nV5.LIZ(0, i2, arrayList.size(), "fans");
            }
            C1441270nV4.LIZJ(i2, arrayList, zBooleanValue, interfaceC1441250nV2, interfaceC1441250nV22);
        } else {
            InterfaceC1441280nV5 interfaceC1441280nV52 = ((FollowerRepository) aLambdaS46S0301000_30.l2).LIZ;
            if (interfaceC1441280nV52 != null) {
                interfaceC1441280nV52.LIZ(i, aLambdaS46S0301000_30.i3, -1, "fans");
            }
            C1441270nV4.LIZ(aLambdaS46S0301000_30.i3, new Throwable(c941030aUE.error.message), (InterfaceC1441250nV2) aLambdaS46S0301000_30.l1, (InterfaceC1441250nV2) aLambdaS46S0301000_30.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS46S0301000_30 aLambdaS46S0301000_30, Object obj) {
        boolean zBooleanValue;
        C941030aUE c941030aUE = (C941030aUE) obj;
        int i = c941030aUE.statusCode;
        if (i == 0) {
            T t2 = c941030aUE.data;
            int i2 = aLambdaS46S0301000_30.i3;
            FollowingRepository followingRepository = (FollowingRepository) aLambdaS46S0301000_30.l2;
            InterfaceC1441250nV2 interfaceC1441250nV2 = (InterfaceC1441250nV2) aLambdaS46S0301000_30.l1;
            InterfaceC1441250nV2 interfaceC1441250nV22 = (InterfaceC1441250nV2) aLambdaS46S0301000_30.l0;
            UserFollowList userFollowList = (UserFollowList) t2;
            List<User> list = userFollowList.a;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1441220nUz((User) it.next()));
            }
            Boolean bool = userFollowList.b;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (i2 == 0) {
                followingRepository.LIZLLL = arrayList.isEmpty();
            }
            followingRepository.LIZ(i2, arrayList);
            followingRepository.LIZJ = zBooleanValue;
            followingRepository.LIZIZ = userFollowList.c;
            followingRepository.LJ = Integer.valueOf(userFollowList.d);
            InterfaceC1441280nV5 interfaceC1441280nV5 = followingRepository.LIZ;
            if (interfaceC1441280nV5 != null) {
                interfaceC1441280nV5.LIZ(0, i2, -1, "following");
            }
            C1441270nV4.LIZJ(i2, arrayList, zBooleanValue, interfaceC1441250nV2, interfaceC1441250nV22);
        } else {
            InterfaceC1441280nV5 interfaceC1441280nV52 = ((FollowingRepository) aLambdaS46S0301000_30.l2).LIZ;
            if (interfaceC1441280nV52 != null) {
                interfaceC1441280nV52.LIZ(i, aLambdaS46S0301000_30.i3, -1, "following");
            }
            C1441270nV4.LIZ(aLambdaS46S0301000_30.i3, new Throwable(c941030aUE.error.message), (InterfaceC1441250nV2) aLambdaS46S0301000_30.l1, (InterfaceC1441250nV2) aLambdaS46S0301000_30.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS46S0301000_30 aLambdaS46S0301000_30, Object obj) {
        boolean zBooleanValue;
        C941030aUE c941030aUE = (C941030aUE) obj;
        int i = c941030aUE.statusCode;
        if (i == 0) {
            T t2 = c941030aUE.data;
            int i2 = aLambdaS46S0301000_30.i3;
            FriendsRepository friendsRepository = (FriendsRepository) aLambdaS46S0301000_30.l2;
            InterfaceC1441250nV2 interfaceC1441250nV2 = (InterfaceC1441250nV2) aLambdaS46S0301000_30.l1;
            InterfaceC1441250nV2 interfaceC1441250nV22 = (InterfaceC1441250nV2) aLambdaS46S0301000_30.l0;
            UserFriendsList userFriendsList = (UserFriendsList) t2;
            List<User> list = userFriendsList.a;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1441220nUz((User) it.next()));
            }
            Boolean bool = userFriendsList.b;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (i2 == 0) {
                friendsRepository.LIZLLL = arrayList.isEmpty();
            }
            friendsRepository.LIZ(i2, arrayList);
            friendsRepository.LIZJ = zBooleanValue;
            friendsRepository.LIZIZ = userFriendsList.c;
            friendsRepository.LJ = Integer.valueOf(userFriendsList.d);
            InterfaceC1441280nV5 interfaceC1441280nV5 = friendsRepository.LIZ;
            if (interfaceC1441280nV5 != null) {
                interfaceC1441280nV5.LIZ(0, i2, -1, "friend");
            }
            C1441270nV4.LIZJ(i2, arrayList, zBooleanValue, interfaceC1441250nV2, interfaceC1441250nV22);
        } else {
            InterfaceC1441280nV5 interfaceC1441280nV52 = ((FriendsRepository) aLambdaS46S0301000_30.l2).LIZ;
            if (interfaceC1441280nV52 != null) {
                interfaceC1441280nV52.LIZ(i, aLambdaS46S0301000_30.i3, -1, "friend");
            }
            C1441270nV4.LIZ(aLambdaS46S0301000_30.i3, new Throwable(c941030aUE.error.message), (InterfaceC1441250nV2) aLambdaS46S0301000_30.l1, (InterfaceC1441250nV2) aLambdaS46S0301000_30.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS46S0301000_30 aLambdaS46S0301000_30, Object obj) {
        boolean zBooleanValue;
        long jLongValue;
        C941030aUE c941030aUE = (C941030aUE) obj;
        int i = c941030aUE.statusCode;
        if (i == 0) {
            T t2 = c941030aUE.data;
            int i2 = aLambdaS46S0301000_30.i3;
            GroupRepository groupRepository = (GroupRepository) aLambdaS46S0301000_30.l2;
            InterfaceC1441250nV2 interfaceC1441250nV2 = (InterfaceC1441250nV2) aLambdaS46S0301000_30.l1;
            InterfaceC1441250nV2 interfaceC1441250nV22 = (InterfaceC1441250nV2) aLambdaS46S0301000_30.l0;
            GetGroupListResponse getGroupListResponse = (GetGroupListResponse) t2;
            List<C2552809sh> list = getGroupListResponse.a;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C2552809sh c2552809sh : list) {
                c2552809sh.getClass();
                String str = c2552809sh.a;
                if (str == null) {
                    str = "";
                }
                Long l = c2552809sh.b;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                String str2 = c2552809sh.c;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = c2552809sh.d;
                if (str3 == null) {
                    str3 = "";
                }
                arrayList.add(new C953180anp(new LiveGroupData(str, jLongValue, str2, str3)));
            }
            Boolean bool = getGroupListResponse.b;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (i2 == 0) {
                groupRepository.LIZLLL = arrayList.isEmpty();
            }
            groupRepository.LIZ(i2, arrayList);
            groupRepository.LIZJ = zBooleanValue;
            groupRepository.LIZIZ = getGroupListResponse.c;
            InterfaceC1441280nV5 interfaceC1441280nV5 = groupRepository.LIZ;
            if (interfaceC1441280nV5 != null) {
                interfaceC1441280nV5.LIZ(0, i2, arrayList.size(), "chat_group");
            }
            C1441270nV4.LIZJ(i2, arrayList, zBooleanValue, interfaceC1441250nV2, interfaceC1441250nV22);
        } else {
            InterfaceC1441280nV5 interfaceC1441280nV52 = ((GroupRepository) aLambdaS46S0301000_30.l2).LIZ;
            if (interfaceC1441280nV52 != null) {
                interfaceC1441280nV52.LIZ(i, aLambdaS46S0301000_30.i3, -1, "chat_group");
            }
            C1441270nV4.LIZ(aLambdaS46S0301000_30.i3, new Throwable(c941030aUE.error.message), (InterfaceC1441250nV2) aLambdaS46S0301000_30.l1, (InterfaceC1441250nV2) aLambdaS46S0301000_30.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS46S0301000_30(FriendsRepository friendsRepository, FriendsRepository friendsRepository2, int i, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV2, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV22) {
        super(1);
        this.$t = interfaceC1441250nV22;
        this.l2 = friendsRepository;
        this.i3 = friendsRepository2;
        this.l1 = i;
        this.l0 = interfaceC1441250nV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS46S0301000_30(GroupRepository groupRepository, GroupRepository groupRepository2, int i, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV2, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV22) {
        super(1);
        this.$t = interfaceC1441250nV22;
        this.l2 = groupRepository;
        this.i3 = groupRepository2;
        this.l1 = i;
        this.l0 = interfaceC1441250nV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS46S0301000_30(AnchorCouponContextService anchorCouponContextService, AnchorCouponContextService anchorCouponContextService2, int i, Function1<? super C260910A4g, Unit> function1, Function1<? super Throwable, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l2 = anchorCouponContextService;
        this.i3 = anchorCouponContextService2;
        this.l1 = i;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS46S0301000_30(FollowerRepository followerRepository, FollowerRepository followerRepository2, int i, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV2, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV22) {
        super(1);
        this.$t = interfaceC1441250nV22;
        this.l2 = followerRepository;
        this.i3 = followerRepository2;
        this.l1 = i;
        this.l0 = interfaceC1441250nV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS46S0301000_30(FollowingRepository followingRepository, FollowingRepository followingRepository2, int i, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV2, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV22) {
        super(1);
        this.$t = interfaceC1441250nV22;
        this.l2 = followingRepository;
        this.i3 = followingRepository2;
        this.l1 = i;
        this.l0 = interfaceC1441250nV2;
    }
}
