package com.ss.android.ugc.aweme.profile.presenter;

import X.AnonymousClass1164;
import X.C10VL;
import X.C192188100p;
import X.C19294910Tw;
import X.C19346110fg;
import X.C19347110fq;
import X.C19362310iI;
import X.C1DCZ;
import X.C404860FnN;
import X.C960260azF;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.settings.RelationReasonFakeRefreshSetting;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;

/* loaded from: classes33.dex */
public final class RelationReasonPresenter extends C19347110fq {
    public final List<C404860FnN> c;

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        String uid;
        int recommendIconType;
        UserResponse userResponse;
        User user;
        String strLJFF;
        UserResponse userResponse2;
        User user2;
        UserResponse userResponse3;
        User user3;
        T t2 = this.mModel;
        String str = "";
        if (t2 == 0 || (userResponse3 = (UserResponse) t2.getData()) == null || (user3 = userResponse3.getUser()) == null || (uid = user3.getUid()) == null) {
            uid = "";
        }
        T t3 = this.mModel;
        if (t3 != 0 && (userResponse2 = (UserResponse) t3.getData()) != null && (user2 = userResponse2.getUser()) != null) {
            recommendIconType = user2.getRecommendIconType();
        } else {
            recommendIconType = 0;
        }
        T t4 = this.mModel;
        if (t4 != 0 && (userResponse = (UserResponse) t4.getData()) != null && (user = userResponse.getUser()) != null && (strLJFF = C19294910Tw.LJFF(user)) != null) {
            str = strLJFF;
        }
        if (TextUtils.isEmpty(uid)) {
            return;
        }
        EventBusWrapper.post(new C10VL(uid, str, recommendIconType));
    }

    public RelationReasonPresenter() {
        C404860FnN c404860FnN;
        List listListOf;
        C404860FnN[] c404860FnNArr = new C404860FnN[4];
        c404860FnNArr[0] = new C404860FnN("show_not_show", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{4, 6}), new RelationReasonPresenter$ruleList$1(this));
        c404860FnNArr[1] = new C404860FnN("show_not_see", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{5, 7}), new RelationReasonPresenter$ruleList$2(this));
        C19362310iI c19362310iI = C19362310iI.LIZIZ;
        if (c19362310iI.LJIIIIZZ()) {
            c404860FnN = new C404860FnN("show_follower", CollectionsKt__CollectionsJVMKt.listOf(8), new RelationReasonPresenter$friendsRelationRule$1(this));
        } else {
            c404860FnN = new C404860FnN("show_mark_friend", CollectionsKt__CollectionsJVMKt.listOf(1), new RelationReasonPresenter$friendsRelationRule$2(this));
        }
        c404860FnNArr[2] = c404860FnN;
        if (c19362310iI.LJIIIIZZ()) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(0);
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 2, 0});
        }
        c404860FnNArr[3] = new C404860FnN("show_nothing", listListOf, AFLambdaS353S0000000_1.get$arr$(357));
        this.c = CollectionsKt__CollectionsKt.listOf((Object[]) c404860FnNArr);
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        CrashlyticsWrapper.logException(exc);
    }

    public static boolean LJJJJZ(User user) {
        if (!C19362310iI.LIZIZ.LJJII()) {
            return false;
        }
        if ((!PrivacyPermissionService.LIZIZ.LJJ() && !C1DCZ.LIZIZ.LIZ().LJI(user, "relation_reason")) || C192188100p.LIZ(2, user) != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJJJJZI(User user) {
        if (!C19362310iI.LIZIZ.LJJII()) {
            return false;
        }
        if ((!PrivacyPermissionService.LIZIZ.LJJ() && !C1DCZ.LIZIZ.LIZ().LJI(user, "relation_reason")) || C192188100p.LIZ(1, user) != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJJJLIIL(User user) {
        if (TextUtils.isEmpty(user.getCustomVerify()) && TextUtils.isEmpty(user.getEnterpriseVerifyReason()) && TextUtils.isEmpty(user.getWeiboVerify()) && !C19294910Tw.LJI(user)) {
            return false;
        }
        return true;
    }

    public final void LJJJLZIJ(User user, String str) {
        if (user != null && !LJJJLIIL(user)) {
            sendRequest(new C19346110fg(user.getUid(), user.getSecUid(), str, 0));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LJJJLL(User user, String str) {
        String uid;
        String strLIZIZ;
        if (user != null && (uid = user.getUid()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uid is ");
            sb.append(uid);
            sb.append(", gender is ");
            sb.append(user.getGender());
            sb.append(", refresh type is ");
            sb.append(str);
            ALog.i("RelationReasonPresenter", StringBuilderCache.release(sb));
            String strRelease = "";
            switch (str.hashCode()) {
                case -978249749:
                    if (str.equals("show_not_show")) {
                        if (user.getUserNotShow() == 2 && LJJJJZI(user)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("已设置");
                            sb2.append(AnonymousClass1164.LIZIZ.LJIJI().LJIILIIL(user));
                            strRelease = StringBuilderCache.release(sb2);
                        } else if (user.getUserNotShow() == 2) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("已设置");
                            sb3.append(AnonymousClass1164.LIZIZ.LJIJI().LIZIZ(user));
                            strRelease = StringBuilderCache.release(sb3);
                        } else if (LJJJJZI(user)) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("已设置");
                            sb4.append(AnonymousClass1164.LIZIZ.LJIJI().LJIIZILJ(user));
                            strRelease = StringBuilderCache.release(sb4);
                        }
                        EventBusWrapper.post(new C10VL(uid, strRelease, 2));
                        break;
                    }
                    break;
                case -724293211:
                    if (str.equals("show_not_see")) {
                        if (user.getUserNotSee() == 1 && LJJJJZ(user)) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("已设置");
                            sb5.append(AnonymousClass1164.LIZIZ.LJIJI().LJIIJ(user));
                            strRelease = StringBuilderCache.release(sb5);
                        } else if (user.getUserNotSee() == 1) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("已设置");
                            sb6.append(AnonymousClass1164.LIZIZ.LJIJI().LJFF(user));
                            strRelease = StringBuilderCache.release(sb6);
                        } else if (LJJJJZ(user)) {
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("已设置");
                            sb7.append(AnonymousClass1164.LIZIZ.LJIJI().LIZJ(user));
                            strRelease = StringBuilderCache.release(sb7);
                        }
                        EventBusWrapper.post(new C10VL(uid, strRelease, 3));
                        break;
                    }
                    break;
                case -724034421:
                    if (str.equals("show_nothing")) {
                        EventBusWrapper.post(new C10VL(uid, "", 0));
                        break;
                    }
                    break;
                case 996791822:
                    if (str.equals("show_mark_friend")) {
                        C960260azF c960260azF = (C960260azF) RelationReasonFakeRefreshSetting.LIZIZ.getValue();
                        if (c960260azF == null || (strLIZIZ = c960260azF.LIZIZ()) == null) {
                            strLIZIZ = "Ta 是你的朋友";
                        }
                        EventBusWrapper.post(new C10VL(uid, C19294910Tw.LJII(user, strLIZIZ), 1));
                        break;
                    }
                    break;
                case 2042004256:
                    if (str.equals("show_follower")) {
                        EventBusWrapper.post(new C10VL(uid, C19294910Tw.LJII(user, C19294910Tw.LJII(user, "Ta关注了你")), 4));
                        break;
                    }
                    break;
            }
        }
    }

    public final void LJJJJLL(int i, User user, boolean z) {
        if (user != null && !LJJJLIIL(user)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refresh action = ");
            sb.append(i);
            sb.append(", isOn = ");
            sb.append(z);
            ALog.i("RelationReasonPresenter", StringBuilderCache.release(sb));
            Iterator<C404860FnN> it = this.c.iterator();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (it.hasNext()) {
                    if (it.next().LIZ.contains(Integer.valueOf(i))) {
                        break;
                    } else {
                        i3++;
                    }
                } else {
                    i3 = -1;
                    break;
                }
            }
            if (C19362310iI.LIZIZ.LJIIIIZZ() && i3 < 0) {
                return;
            }
            for (C404860FnN c404860FnN : this.c) {
                int i4 = i2 + 1;
                if (c404860FnN.LIZ.contains(Integer.valueOf(i)) && z) {
                    LJJJLL(user, c404860FnN.LIZIZ);
                    return;
                } else {
                    if (c404860FnN.LIZJ.invoke(user).booleanValue()) {
                        if (i2 >= i3) {
                            LJJJLL(user, c404860FnN.LIZIZ);
                            return;
                        }
                        return;
                    }
                    i2 = i4;
                }
            }
            LJJJLL(user, "show_nothing");
        }
    }
}
