package kotlin.jvm.internal;

import X.AnonymousClass1164;
import X.C10VT;
import X.C10VU;
import X.C112U;
import X.C192188100p;
import X.C19262210Hh;
import X.C19448710wE;
import X.C194774112b;
import X.C2224708gs;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.favorites.ui.NovelCollectListFragment;
import com.ss.android.ugc.aweme.following.model.FollowerGroupListResponse;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.following.model.FollowingItemList;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationSearchState;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.friends.friendlist.RawFriendListPayload;
import com.ss.android.ugc.aweme.friends.model.FriendInfo;
import com.ss.android.ugc.aweme.friends.viewmodel.FriendsListMonitor;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.ProfileMoreFragmentV3;
import com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreBlockItSeeMeAction;
import com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreNotSeeHimAction;
import com.ss.android.ugc.aweme.socialnotice.fans.FansNoticeListModuleV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes33.dex */
public class ALambdaS137S0101000_38 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0101000_38(int i, SelfFollowingRelationViewModel selfFollowingRelationViewModel, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = selfFollowingRelationViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0101000_38(C19262210Hh c19262210Hh, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c19262210Hh;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0101000_38(SelfFollowerRelationViewModel selfFollowerRelationViewModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = selfFollowerRelationViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0101000_38(ProfileMoreBlockItSeeMeAction profileMoreBlockItSeeMeAction, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = profileMoreBlockItSeeMeAction;
        this.i1 = i;
    }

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
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS137S0101000_38 aLambdaS137S0101000_38, Object obj) {
        ((FansNoticeListModuleV2) aLambdaS137S0101000_38.l0).LJIILL(aLambdaS137S0101000_38.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS137S0101000_38 aLambdaS137S0101000_38, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C19262210Hh) aLambdaS137S0101000_38.l0).h.invoke(Integer.valueOf(aLambdaS137S0101000_38.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS137S0101000_38 aLambdaS137S0101000_38, Object obj) {
        SelfFollowingRelationSearchState setState = (SelfFollowingRelationSearchState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS137S0101000_38.i1, ((SelfFollowingRelationViewModel) aLambdaS137S0101000_38.l0).n);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS137S0101000_38 aLambdaS137S0101000_38, Object obj) {
        boolean z;
        FriendInfo friendInfo = (FriendInfo) obj;
        int i = friendInfo.status_code;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        FriendsListMonitor.LIZ(i, ((Ref.LongRef) aLambdaS137S0101000_38.l0).element, new ALambdaS137S0101000_38(friendInfo, aLambdaS137S0101000_38.i1, 7), z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS137S0101000_38 aLambdaS137S0101000_38, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C2224708gs c2224708gsVV = ((NovelCollectListFragment) aLambdaS137S0101000_38.l0).VV();
            int i = aLambdaS137S0101000_38.i1;
            if (i >= 0 && i < c2224708gsVV.getItemCount()) {
                c2224708gsVV.mItems.remove(i);
                c2224708gsVV.notifyDataSetChanged();
            } else {
                c2224708gsVV.getClass();
            }
            if (((NovelCollectListFragment) aLambdaS137S0101000_38.l0).VV().getItemCount() == 0) {
                ((NovelCollectListFragment) aLambdaS137S0101000_38.l0).showLoadEmpty();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS137S0101000_38 aLambdaS137S0101000_38, Object obj) {
        FollowerGroupListResponse followerGroupListResponse = (FollowerGroupListResponse) obj;
        Integer value = ((SelfFollowerRelationViewModel) aLambdaS137S0101000_38.l0).f10247t.getValue();
        int i = aLambdaS137S0101000_38.i1;
        if (value != null && value.intValue() == i) {
            FollowerItemList followerItemList = new FollowerItemList();
            followerItemList.setHasMore(followerGroupListResponse.getHasMore());
            followerItemList.setItems(followerGroupListResponse.getFollowers());
            followerItemList.setOffset(followerGroupListResponse.getOffset());
            ((SelfFollowerRelationViewModel) aLambdaS137S0101000_38.l0).jl1(followerItemList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS137S0101000_38 aLambdaS137S0101000_38, Object obj) {
        FollowerGroupListResponse followerGroupListResponse = (FollowerGroupListResponse) obj;
        Integer value = ((SelfFollowerRelationViewModel) aLambdaS137S0101000_38.l0).f10247t.getValue();
        int i = aLambdaS137S0101000_38.i1;
        if (value != null && value.intValue() == i) {
            FollowerItemList followerItemList = new FollowerItemList();
            followerItemList.setHasMore(followerGroupListResponse.getHasMore());
            followerItemList.setItems(followerGroupListResponse.getFollowers());
            followerItemList.setOffset(followerGroupListResponse.getOffset());
            ((SelfFollowerRelationViewModel) aLambdaS137S0101000_38.l0).kl1(followerItemList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS137S0101000_38 aLambdaS137S0101000_38, Object obj) {
        Object obj2;
        Object[] respList = (Object[]) obj;
        Intrinsics.checkNotNullParameter(respList, "respList");
        if (aLambdaS137S0101000_38.i1 == 0) {
            return ((SelfFollowingRelationViewModel) aLambdaS137S0101000_38.l0).yl1(respList);
        }
        int length = respList.length;
        int i = 0;
        while (true) {
            if (i < length) {
                obj2 = respList[i];
                if (obj2 instanceof FollowingItemList) {
                    break;
                }
                i++;
            } else {
                obj2 = null;
                break;
            }
        }
        if (!(obj2 instanceof FollowingItemList)) {
            return null;
        }
        return (FollowingItemList) obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS137S0101000_38 aLambdaS137S0101000_38, Object obj) {
        int size;
        EventMapBuilder mobFriendsInfoListLoad = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(mobFriendsInfoListLoad, "$this$mobFriendsInfoListLoad");
        List<User> users = ((FriendInfo) aLambdaS137S0101000_38.l0).getUsers();
        if (users != null) {
            size = users.size();
        } else {
            size = 0;
        }
        mobFriendsInfoListLoad.appendParam("count", size);
        mobFriendsInfoListLoad.appendParam("origin_count", aLambdaS137S0101000_38.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS137S0101000_38 aLambdaS137S0101000_38, Object obj) {
        int errorCode;
        ApiException apiException;
        Throwable th = (Throwable) obj;
        if ((th instanceof ApiServerException) && (apiException = (ApiException) th) != null) {
            errorCode = apiException.getErrorCode();
        } else {
            errorCode = -1;
        }
        FriendsListMonitor.LIZ(errorCode, ((Ref.LongRef) aLambdaS137S0101000_38.l0).element, new ALambdaS51S0001000_38(aLambdaS137S0101000_38.i1, 4), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS137S0101000_38 aLambdaS137S0101000_38, Object obj) {
        int i;
        Context context = ((C19448710wE) aLambdaS137S0101000_38.l0).b;
        if (aLambdaS137S0101000_38.i1 == 1) {
            i = R.string.__res_0x7f110948;
        } else {
            i = R.string.__res_0x7f11093b;
        }
        String string = context.getString(i, AnonymousClass1164.LIZIZ.LJIJI().LJIIZILJ(((C19448710wE) aLambdaS137S0101000_38.l0).a));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (aLambdaS137S0101000_38.i1 == 1) {
            User user = ((C19448710wE) aLambdaS137S0101000_38.l0).a;
            if (user != null) {
                C192188100p.LIZIZ(user, 1, 1);
            }
        } else {
            User user2 = ((C19448710wE) aLambdaS137S0101000_38.l0).a;
            if (user2 != null) {
                C192188100p.LIZIZ(user2, 1, 0);
            }
        }
        C19448710wE c19448710wE = (C19448710wE) aLambdaS137S0101000_38.l0;
        c19448710wE.g.LJI(R.id.bhk, c19448710wE.LJIIIZ(R.id.bhk), c19448710wE.LJI(R.id.bhk), c19448710wE.LJIIIIZZ());
        DmtToast.makeNeutralToast(((C19448710wE) aLambdaS137S0101000_38.l0).b, string).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS137S0101000_38 aLambdaS137S0101000_38, Object obj) {
        Pair pair;
        C112U setFamiliarFriendCount = (C112U) obj;
        Intrinsics.checkNotNullParameter(setFamiliarFriendCount, "$this$setFamiliarFriendCount");
        Pair<List<FriendList>, RawFriendListPayload> pair2 = setFamiliarFriendCount.LIZIZ;
        if (pair2 != null) {
            RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel = (RawFamiliarFriendsViewModel) aLambdaS137S0101000_38.l0;
            int i = aLambdaS137S0101000_38.i1;
            List<Object> list = rawFamiliarFriendsViewModel.Yk1().LIZ;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof FriendList) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!((FriendList) next).usedForRecent) {
                    arrayList2.add(next);
                }
            }
            if (arrayList2.isEmpty()) {
                rawFamiliarFriendsViewModel.l.LIZJ = 0L;
            } else {
                C194774112b c194774112b = rawFamiliarFriendsViewModel.l;
                if (c194774112b.LIZLLL) {
                    c194774112b.LIZJ = RangesKt___RangesKt.coerceAtLeast(c194774112b.LIZJ - i, 0L);
                }
            }
            pair = TuplesKt.to(arrayList2, pair2.getSecond());
        } else {
            pair = null;
        }
        return C112U.LIZ(setFamiliarFriendCount, null, pair, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS137S0101000_38 aLambdaS137S0101000_38, Object obj) {
        ProfileMoreBlockItSeeMeAction profileMoreBlockItSeeMeAction;
        String str;
        int iIntValue = ((Number) obj).intValue();
        String uid = null;
        if (iIntValue != 1) {
            if (iIntValue == 2 && (str = (profileMoreBlockItSeeMeAction = (ProfileMoreBlockItSeeMeAction) aLambdaS137S0101000_38.l0).f) != null) {
                int i = aLambdaS137S0101000_38.i1;
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                User user = profileMoreBlockItSeeMeAction.c;
                if (user != null) {
                    uid = user.getUid();
                }
                privacyPermissionService.LJJIJIIJI(i, str, "点击取消按钮:不让Ta看二次确认", uid);
            }
        } else {
            ((ProfileMoreBlockItSeeMeAction) aLambdaS137S0101000_38.l0).onMobEvent("confirm_exclude");
            ProfileMoreBlockItSeeMeAction profileMoreBlockItSeeMeAction2 = (ProfileMoreBlockItSeeMeAction) aLambdaS137S0101000_38.l0;
            String str2 = profileMoreBlockItSeeMeAction2.f;
            if (str2 != null) {
                int i2 = aLambdaS137S0101000_38.i1;
                PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
                User user2 = profileMoreBlockItSeeMeAction2.c;
                if (user2 != null) {
                    uid = user2.getUid();
                }
                privacyPermissionService2.LJJIJIIJI(i2, str2, "点击确认按钮:不让Ta看二次确认", uid);
            }
            if (((ProfileMoreBlockItSeeMeAction) aLambdaS137S0101000_38.l0).LIZJ().LJ(1, ((ProfileMoreBlockItSeeMeAction) aLambdaS137S0101000_38.l0).c)) {
                ProfileMoreBlockItSeeMeAction profileMoreBlockItSeeMeAction3 = (ProfileMoreBlockItSeeMeAction) aLambdaS137S0101000_38.l0;
                profileMoreBlockItSeeMeAction3.e = 1;
                profileMoreBlockItSeeMeAction3.b.Xl1(2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS137S0101000_38 aLambdaS137S0101000_38, Object obj) {
        DmtSettingSwitch dmtSettingSwitch;
        if (Result.m1873isSuccessimpl(((Result) obj).m1875unboximpl())) {
            View view = ((C10VU) aLambdaS137S0101000_38.l0).d;
            if (view != null && (dmtSettingSwitch = (DmtSettingSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.right_switch)) != null) {
                boolean z = true;
                if (aLambdaS137S0101000_38.i1 != 1) {
                    z = false;
                }
                dmtSettingSwitch.setChecked(z);
            }
            C10VU.LIZLLL(((C10VU) aLambdaS137S0101000_38.l0).d);
            if (((C10VU) aLambdaS137S0101000_38.l0).b.Bl1()) {
                ((C10VU) aLambdaS137S0101000_38.l0).b.Al1().setValue(Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS137S0101000_38 aLambdaS137S0101000_38, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        String uid = null;
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                ProfileMoreNotSeeHimAction profileMoreNotSeeHimAction = (ProfileMoreNotSeeHimAction) aLambdaS137S0101000_38.l0;
                C10VT c10vt = profileMoreNotSeeHimAction.a;
                if (c10vt instanceof ProfileMoreFragmentV3) {
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    int i = aLambdaS137S0101000_38.i1;
                    User user = profileMoreNotSeeHimAction.c;
                    if (user != null) {
                        uid = user.getUid();
                    }
                    privacyPermissionService.LJJJLIIL(i, "个人页右上角更多", "点击取消按钮：不看Ta二次确认", uid);
                } else if (c10vt.isProfileCancelFollowDialogFragment()) {
                    PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
                    int i2 = aLambdaS137S0101000_38.i1;
                    User user2 = ((ProfileMoreNotSeeHimAction) aLambdaS137S0101000_38.l0).c;
                    if (user2 != null) {
                        uid = user2.getUid();
                    }
                    privacyPermissionService2.LJJJLIIL(i2, "个人页已关注", "点击取消按钮：不看Ta二次确认", uid);
                }
            }
        } else {
            ((ProfileMoreNotSeeHimAction) aLambdaS137S0101000_38.l0).onMobEvent("confirm_mute");
            ProfileMoreNotSeeHimAction profileMoreNotSeeHimAction2 = (ProfileMoreNotSeeHimAction) aLambdaS137S0101000_38.l0;
            C10VT c10vt2 = profileMoreNotSeeHimAction2.a;
            if (c10vt2 instanceof ProfileMoreFragmentV3) {
                PrivacyPermissionService privacyPermissionService3 = PrivacyPermissionService.LIZIZ;
                int i3 = aLambdaS137S0101000_38.i1;
                User user3 = profileMoreNotSeeHimAction2.c;
                if (user3 != null) {
                    uid = user3.getUid();
                }
                privacyPermissionService3.LJJJLIIL(i3, "个人页右上角更多", "点击确认按钮：不看Ta二次确认", uid);
            } else if (c10vt2.isProfileCancelFollowDialogFragment()) {
                PrivacyPermissionService privacyPermissionService4 = PrivacyPermissionService.LIZIZ;
                int i4 = aLambdaS137S0101000_38.i1;
                User user4 = ((ProfileMoreNotSeeHimAction) aLambdaS137S0101000_38.l0).c;
                if (user4 != null) {
                    uid = user4.getUid();
                }
                privacyPermissionService4.LJJJLIIL(i4, "个人页已关注", "点击确认按钮：不看Ta二次确认", uid);
            }
            if (((ProfileMoreNotSeeHimAction) aLambdaS137S0101000_38.l0).LIZJ().LJ(1, ((ProfileMoreNotSeeHimAction) aLambdaS137S0101000_38.l0).c)) {
                ((ProfileMoreNotSeeHimAction) aLambdaS137S0101000_38.l0).b.Wl1(1);
                ((ProfileMoreNotSeeHimAction) aLambdaS137S0101000_38.l0).e = 0;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0101000_38(Ref.LongRef longRef, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = longRef;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0101000_38(C19448710wE c19448710wE, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c19448710wE;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0101000_38(NovelCollectListFragment novelCollectListFragment, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = novelCollectListFragment;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0101000_38(FansNoticeListModuleV2 fansNoticeListModuleV2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = fansNoticeListModuleV2;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0101000_38(C10VU c10vu, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c10vu;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0101000_38(ProfileMoreNotSeeHimAction profileMoreNotSeeHimAction, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = profileMoreNotSeeHimAction;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0101000_38(FriendInfo friendInfo, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = friendInfo;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0101000_38(RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = rawFamiliarFriendsViewModel;
        this.i1 = i;
    }
}
