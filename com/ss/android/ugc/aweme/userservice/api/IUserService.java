package com.ss.android.ugc.aweme.userservice.api;

import X.C08CQ;
import X.C1024740cfF;
import X.C1050920dLT;
import X.C10W7;
import X.C1383900m0X;
import X.C19312810aJ;
import X.C19339210eZ;
import X.C19339510ec;
import X.C19339810ef;
import X.C19340010eh;
import X.C19340310ek;
import X.C2046607tF;
import X.C845903Cc;
import X.C953303hI;
import X.C960900b0H;
import X.C964150b5W;
import Y.AObjectS141S0100000_1;
import Y.AObjectS166S0100000_29;
import Y.AObjectS175S0100000_38;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.profile.model.CommitRemarkNameResponse;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.bean.FollowDetailInfo;
import io.reactivex.Observable;
import kotlin.Deprecated;

/* loaded from: classes33.dex */
public interface IUserService {
    void LIZ(Observer<User> observer);

    void LIZIZ(Observer<FollowStatus> observer);

    void LIZJ(Observer<C1050920dLT> observer);

    void LIZLLL(C1024740cfF c1024740cfF);

    void LJ(C08CQ c08cq, Observer<User> observer);

    void LJFF(C08CQ c08cq, Observer<C964150b5W> observer);

    void LJI(Observer<C1050920dLT> observer);

    void LJII(C08CQ c08cq, Observer<C1024740cfF> observer);

    void LJIIIIZZ(AObjectS141S0100000_1 aObjectS141S0100000_1);

    void LJIIIZ(Observer<C10W7> observer);

    void LJIIJ(C08CQ c08cq, Observer<C845903Cc> observer);

    Observable<RemoveFollowerModel> LJIIJJI(String str, String str2);

    void LJIIL(C953303hI c953303hI);

    BlockUserResponse LJIILIIL(C19339210eZ c19339210eZ);

    void LJIILJJIL(Observer<C10W7> observer);

    void LJIILL(Observer<C1024740cfF> observer);

    void LJIILLIIL(Observer<C964150b5W> observer);

    void LJIIZILJ(C08CQ c08cq, Observer<C19312810aJ> observer);

    @Deprecated(message = "EventBus 移除的过渡阶段使用，后续目标是直接干掉")
    void LJIJ(int i, User user);

    void LJIJI(C08CQ c08cq, Observer<C1050920dLT> observer);

    void LJIJJ(C19340010eh c19340010eh);

    void LJIJJLI(User user);

    void LJIL(AObjectS141S0100000_1 aObjectS141S0100000_1);

    void LJJ(C19312810aJ c19312810aJ);

    void LJJI(Observer<C953303hI> observer);

    void LJJIFFI(User user);

    void LJJII(FollowStatus followStatus);

    void LJJIII(Observer<FollowStatus> observer);

    void LJJIIJ(C08CQ c08cq, Observer<C10W7> observer);

    void LJJIIJZLJL(C1383900m0X c1383900m0X);

    void LJJIIZ(C845903Cc c845903Cc);

    FollowStatus LJJIIZI(C19339510ec c19339510ec);

    void LJJIJ(C964150b5W c964150b5W);

    void LJJIJIIJI(C960900b0H c960900b0H);

    void LJJIJIIJIL(AObjectS175S0100000_38 aObjectS175S0100000_38);

    FollowStatus LJJIJIL(int i, int i2, String str, String str2, String str3, int i3, int i4, String str4);

    FollowStatus LJJIJL(String str, String str2, int i, int i2, int i3, String str3, int i4, String str4, String str5, int i5, int i6, FollowDetailInfo followDetailInfo, int i7, int i8, boolean z, String str6);

    void LJJIJLIJ(Observer<User> observer);

    void LJJIL(C08CQ c08cq, Observer<C845903Cc> observer);

    void LJJIZ(C08CQ c08cq, Observer<User> observer);

    void LJJJ(C08CQ c08cq, Observer<FollowStatus> observer);

    void LJJJI(C08CQ c08cq, Observer<C953303hI> observer);

    void LJJJIL(Observer<User> observer);

    void LJJJJ(C2046607tF c2046607tF);

    void LJJJJI(C08CQ c08cq, Observer<User> observer);

    void LJJJJIZL(Observer<C953303hI> observer);

    void LJJJJJ();

    void LJJJJJL(C845903Cc c845903Cc);

    void LJJJJL(C10W7 c10w7);

    @Deprecated(message = "use IRemarkNameService.requestRemarkName()")
    Observable<CommitRemarkNameResponse> LJJJJLI(C19340310ek c19340310ek);

    void LJJJJLL();

    void LJJJJZ(C08CQ c08cq, AObjectS166S0100000_29 aObjectS166S0100000_29);

    void LJJJJZI(Observer<C19312810aJ> observer);

    void LJJJLIIL(User user);

    void LJJJLL(Observer<C19312810aJ> observer);

    @Deprecated(message = "EventBus 移除的过渡阶段使用，后续目标是直接干掉")
    void LJJJLZIJ(int i, User user);

    void LJJJZ(C1050920dLT c1050920dLT);

    void LJJL(C08CQ c08cq, Observer<C19340010eh> observer);

    C19339810ef LJJLI();

    Observable<RemoveFollowerModel> removeHtsFollower(String str, String str2);
}
