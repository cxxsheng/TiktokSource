package com.ss.android.ugc.aweme.feed.recommend.postscript;

import X.AnonymousClass0110;
import X.C1733260v61;
import X.C1752380var;
import X.C1848030y58;
import X.C1D2F;
import X.C1D2H;
import X.C1D2J;
import X.C1D2K;
import X.C1D2O;
import X.C2253541D2f;
import X.C2253591D2k;
import X.InterfaceC1733310v66;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.recommend.list.model.FamiliarRecommendUserListResponse;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendLabelInfoUtils;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.FriendRecommendInfoStruct;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class FRPostscriptUtils {
    public static final Set<String> LIZ = new LinkedHashSet();

    public static FriendRecommendLabelUserStruct LIZ(FriendRecommendLabelUserStruct friendRecommendLabelUserStruct) {
        String str;
        long j;
        int i;
        RelationLabelUser relationLabelUser = C2253541D2f.LIZIZ();
        Intrinsics.checkNotNullParameter(relationLabelUser, "relationLabelUser");
        FriendRecommendLabelUserStruct friendRecommendLabelUserStruct2 = new FriendRecommendLabelUserStruct();
        friendRecommendLabelUserStruct2.user = relationLabelUser;
        if (friendRecommendLabelUserStruct != null) {
            str = friendRecommendLabelUserStruct.recommendPostscript;
        } else {
            str = null;
        }
        friendRecommendLabelUserStruct2.recommendPostscript = str;
        if (friendRecommendLabelUserStruct != null) {
            j = friendRecommendLabelUserStruct.recommendTime;
        } else {
            j = 0;
        }
        friendRecommendLabelUserStruct2.recommendTime = j;
        if (friendRecommendLabelUserStruct != null) {
            i = friendRecommendLabelUserStruct.recommendAppId;
        } else {
            i = 0;
        }
        friendRecommendLabelUserStruct2.recommendAppId = i;
        return friendRecommendLabelUserStruct2;
    }

    public static boolean LJI(Aweme aweme) {
        boolean z;
        FriendRecommendInfoStruct friendRecommendInfoStruct;
        List<FriendRecommendLabelUserStruct> list;
        if (C1D2O.LIZ() && ABManager.getInstance().getBooleanValue(true, "familiar_recommend_datasource_refactor_workaround", 31744, true) && (aweme == null || (friendRecommendInfoStruct = aweme.friendRecommendInfo) == null || (list = friendRecommendInfoStruct.labelUserList) == null || list.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (C1D2O.LIZ() && !z) {
            return true;
        }
        return false;
    }

    public static boolean LJII(FriendRecommendLabelUserStruct friendRecommendLabelUserStruct) {
        Long lValueOf;
        RelationLabelUser relationLabelUser;
        if (friendRecommendLabelUserStruct != null && (relationLabelUser = friendRecommendLabelUserStruct.user) != null) {
            lValueOf = Long.valueOf(relationLabelUser.getUid());
        } else {
            lValueOf = null;
        }
        return Intrinsics.areEqual(String.valueOf(lValueOf), AccountProxyService.userService().getCurUserId());
    }

    public static C1D2J LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1D2J c1d2jLIZ = C1D2K.LIZIZ.LIZ(context);
        c1d2jLIZ.LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c1d2jLIZ.LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c1d2jLIZ.LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c1d2jLIZ.LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return c1d2jLIZ;
    }

    public static boolean LIZLLL(Aweme aweme) {
        RelationDynamicLabel relationLabel;
        List<RelationLabelUser> userList;
        FriendRecommendInfoStruct friendRecommendInfoStruct;
        List<FriendRecommendLabelUserStruct> list;
        if (FamiliarRecommendLabelInfoUtils.LJIIIIZZ(aweme)) {
            return true;
        }
        if (LJI(aweme)) {
            if (aweme != null && (friendRecommendInfoStruct = aweme.friendRecommendInfo) != null && (list = friendRecommendInfoStruct.labelUserList) != null) {
                if ((list instanceof Collection) && list.isEmpty()) {
                    return false;
                }
                for (FriendRecommendLabelUserStruct friendRecommendLabelUserStruct : list) {
                    ConcurrentHashMap<String, FamiliarRecommendUserListResponse> concurrentHashMap = C2253591D2k.a;
                    if (C2253591D2k.LIZIZ(friendRecommendLabelUserStruct.user)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        if (aweme == null || (relationLabel = aweme.getRelationLabel()) == null || (userList = relationLabel.getUserList()) == null) {
            return false;
        }
        if ((userList instanceof Collection) && userList.isEmpty()) {
            return false;
        }
        Iterator<T> it = userList.iterator();
        while (it.hasNext()) {
            if (C2253591D2k.LIZIZ((RelationLabelUser) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static User LJFF(FriendRecommendLabelUserStruct friendRecommendLabelUserStruct) {
        RelationLabelUser relationLabelUser;
        if (friendRecommendLabelUserStruct != null && (relationLabelUser = friendRecommendLabelUserStruct.user) != null) {
            User user = new User();
            user.setUid(String.valueOf(relationLabelUser.getUid()));
            user.setSecUid(relationLabelUser.getSecUid());
            user.setNickname(relationLabelUser.getNickName());
            user.setRemarkName(relationLabelUser.getRemarkName());
            user.setAvatarLarger(relationLabelUser.getAvatarLarger());
            user.setAvatarThumb(relationLabelUser.getAvatarThumb());
            user.setFollowStatus(relationLabelUser.getFollowStatus());
            return user;
        }
        return null;
    }

    public static List LJ(Aweme aweme, boolean z) {
        RelationDynamicLabel relationLabel;
        List<RelationLabelUser> userList;
        Long lValueOf;
        FriendRecommendInfoStruct friendRecommendInfoStruct;
        List<FriendRecommendLabelUserStruct> list;
        FriendRecommendLabelUserStruct friendRecommendLabelUserStruct;
        FriendRecommendInfoStruct friendRecommendInfoStruct2;
        ArrayList arrayList = new ArrayList();
        if (z && FamiliarRecommendLabelInfoUtils.LJIIIIZZ(aweme)) {
            if (aweme != null && (friendRecommendInfoStruct2 = aweme.friendRecommendInfo) != null) {
                friendRecommendLabelUserStruct = friendRecommendInfoStruct2.primaryLabelUser;
            } else {
                friendRecommendLabelUserStruct = null;
            }
            arrayList.add(LIZ(friendRecommendLabelUserStruct));
        }
        if (LJI(aweme)) {
            if (aweme != null && (friendRecommendInfoStruct = aweme.friendRecommendInfo) != null && (list = friendRecommendInfoStruct.labelUserList) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    ConcurrentHashMap<String, FamiliarRecommendUserListResponse> concurrentHashMap = C2253591D2k.a;
                    if (C2253591D2k.LIZIZ(((FriendRecommendLabelUserStruct) obj).user)) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
        } else if (aweme != null && (relationLabel = aweme.getRelationLabel()) != null && (userList = relationLabel.getUserList()) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : userList) {
                RelationLabelUser relationLabelUser = (RelationLabelUser) obj2;
                if (C2253591D2k.LIZIZ(relationLabelUser) && (z || !Intrinsics.areEqual(String.valueOf(relationLabelUser.getUid()), AccountProxyService.userService().getCurUserId()))) {
                    arrayList3.add(obj2);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                RelationLabelUser relationLabelUser2 = (RelationLabelUser) it2.next();
                Intrinsics.checkNotNull(relationLabelUser2);
                Intrinsics.checkNotNullParameter(relationLabelUser2, "relationLabelUser");
                FriendRecommendLabelUserStruct friendRecommendLabelUserStruct2 = new FriendRecommendLabelUserStruct();
                friendRecommendLabelUserStruct2.user = relationLabelUser2;
                arrayList.add(friendRecommendLabelUserStruct2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            RelationLabelUser relationLabelUser3 = ((FriendRecommendLabelUserStruct) next).user;
            if (relationLabelUser3 != null) {
                lValueOf = Long.valueOf(relationLabelUser3.getUid());
            } else {
                lValueOf = null;
            }
            if (hashSet.add(lValueOf)) {
                arrayList4.add(next);
            }
        }
        return arrayList4;
    }

    public static void LJIIIZ(FragmentManager fragmentManager, Aweme aweme, C1D2F mobParams) {
        FREditPostscriptDialogFragment fREditPostscriptDialogFragment;
        FREditPostscriptDialogFragment fREditPostscriptDialogFragmentGridStyle;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        if (AnonymousClass0110.LIZ()) {
            FREditPostscriptDialogFragmentGridStyle.Companion.getClass();
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("FREditPostscriptDialogFragmentGridStyle");
            if (!(fragmentFindFragmentByTag instanceof FREditPostscriptDialogFragmentGridStyle) || (fREditPostscriptDialogFragmentGridStyle = (FREditPostscriptDialogFragment) fragmentFindFragmentByTag) == null) {
                fREditPostscriptDialogFragmentGridStyle = new FREditPostscriptDialogFragmentGridStyle();
            }
            fREditPostscriptDialogFragmentGridStyle.setAweme(aweme);
            fREditPostscriptDialogFragmentGridStyle.setMobParams(mobParams);
            if (!fREditPostscriptDialogFragmentGridStyle.isAdded()) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(fREditPostscriptDialogFragmentGridStyle, "FREditPostscriptDialogFragmentGridStyle");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return;
            }
            return;
        }
        FREditPostscriptDialogFragment.Companion.getClass();
        Fragment fragmentFindFragmentByTag2 = fragmentManager.findFragmentByTag("FREditPostscriptDialogFragment");
        if (!(fragmentFindFragmentByTag2 instanceof FREditPostscriptDialogFragment) || (fREditPostscriptDialogFragment = (FREditPostscriptDialogFragment) fragmentFindFragmentByTag2) == null) {
            fREditPostscriptDialogFragment = new FREditPostscriptDialogFragment();
        }
        fREditPostscriptDialogFragment.setAweme(aweme);
        fREditPostscriptDialogFragment.setMobParams(mobParams);
        if (fREditPostscriptDialogFragment.isAdded()) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction2.add(fREditPostscriptDialogFragment, "FREditPostscriptDialogFragment");
        fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
    }

    public static C1D2H LIZIZ(Context context, int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if ((i3 & 4) != 0) {
            i2 = UserPublishActiveness.INVALID_VALUE;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        C1D2H c1d2hLIZIZ = C1D2K.LIZIZ.LIZIZ(context);
        c1d2hLIZIZ.LJFF = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 195, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c1d2hLIZIZ.LJI = i2;
        c1d2hLIZIZ.LJII = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 96, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c1d2hLIZIZ.LJIIJJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c1d2hLIZIZ.LJIIIZ = false;
        c1d2hLIZIZ.LJIIIIZZ = false;
        float f = 20;
        c1d2hLIZIZ.LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c1d2hLIZIZ.LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f2 = 16;
        c1d2hLIZIZ.LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c1d2hLIZIZ.LJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c1d2hLIZIZ.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0607fb);
        c1d2hLIZIZ.LJIILJJIL = R.drawable.__res_0x7f080e74;
        c1d2hLIZIZ.LJIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 47, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c1d2hLIZIZ.LJIILIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c1d2hLIZIZ.LJIILL = i;
        return c1d2hLIZIZ;
    }

    public static void LJIIIIZZ(FragmentActivity context, Aweme aweme, User user, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("send_reason", "send_message");
        UrlModel awemeCover = ShareServiceImpl.LIZIZ().getAwemeCover(context, aweme);
        linkedHashMap.put("quote_reply", "share");
        linkedHashMap.put("previous_page", enterFrom);
        linkedHashMap.put("enter_method", enterMethod);
        linkedHashMap.put("enter_from", enterFrom);
        linkedHashMap.put("click_from", "quick_reply");
        linkedHashMap.put("quote_reply", "recommend");
        linkedHashMap.put("custom_hint_left", "私信回复");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(user.getUserDisplayName());
        sb.append(' ');
        C1848030y58 c1848030y58 = new C1848030y58(aweme, StringBuilderCache.release(sb), awemeCover, "私信回复", "");
        c1848030y58.LJFF = linkedHashMap;
        C1733260v61 c1733260v61 = new C1733260v61(0, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
        c1733260v61.LIZ = 2;
        c1733260v61.LJ = user.getUserDisplayName();
        c1848030y58.LIZLLL = c1733260v61;
        InterfaceC1733310v66 interfaceC1733310v66LJZL = IMProxy.get().getShareService().LJZL(1);
        Intrinsics.checkNotNull(interfaceC1733310v66LJZL);
        c1848030y58.LIZJ = new C1752380var(interfaceC1733310v66LJZL);
        Bundle bundle = new Bundle();
        bundle.putBoolean("authorized_sharing", true);
        c1848030y58.LJ = bundle;
        IMProxy.get().getShareService().LJJLIIIJILLIZJL(context, c1848030y58, IMUser.Companion.fromUser(user), new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptUtils$openIMPage$1
            @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
            public void onShareSuccess(SharePackage sharePackage, boolean z) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            }
        });
    }
}
