package com.ss.android.ugc.aweme.usercenter.service;

import X.C378150ElO;
import X.C378450Els;
import X.C379200En5;
import X.C379460EnV;
import X.C379490EnY;
import X.C379590Eni;
import X.C379600Enj;
import X.C379610Enk;
import X.C379630Enm;
import X.InterfaceC378990Emk;
import X.InterfaceC380860Epl;
import X.InterfaceC381890ErQ;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarModel;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes54.dex */
public interface IUserCenterRequestService {
    Flow<C378450Els<Object>> LIZ(ApiTable apiTable, C378150ElO c378150ElO);

    InterfaceC378990Emk LIZIZ(ApiTable apiTable);

    InterfaceC378990Emk<UserCenterResponse<List<C379630Enm>>> LIZJ(ApiTable apiTable, C379460EnV c379460EnV);

    UserCenterResponse<C379630Enm> LIZLLL(ApiTable apiTable, String str);

    InterfaceC378990Emk<UserCenterResponse<List<ColorRingModel>>> LJ();

    Observable<Boolean> LJFF(C379600Enj c379600Enj);

    Map<String, FamiliarModel> LJI(String[] strArr);

    @Deprecated(message = "use getFamiliar")
    UserCenterResponse<Map<String, FamiliarModel>> LJII(C379490EnY c379490EnY);

    InterfaceC378990Emk<UserCenterResponse<C379630Enm>> LJIIIIZZ(ApiTable apiTable, C379460EnV c379460EnV);

    @Deprecated(message = "use IFriendsListDataLayer instead")
    InterfaceC381890ErQ LJIIIZ();

    boolean LJIIJ(String str);

    boolean LJIIJJI(ApiTable apiTable);

    List<String> LJIIL(ApiTable apiTable, List<String> list);

    UserCenterResponse<Integer> LJIILIIL();

    @Deprecated(message = "use observeDataChange")
    Observable<C379590Eni> LJIILJJIL();

    Observable<Boolean> LJIILL(ApiTable apiTable, RequestSource requestSource, long j);

    UserCenterResponse<List<C379630Enm>> LJIILLIIL(ApiTable apiTable, C379460EnV c379460EnV);

    Observable<Boolean> LJIIZILJ(ApiTable apiTable, long j);

    boolean LJIJ(ApiTable apiTable);

    void LJIJI(List list, Function1 function1);

    ApiTable LJIJJ(String str);

    UserCenterResponse<Integer> LJIJJLI(ApiTable apiTable);

    Observable<Unit> LJIL(ApiTable apiTable);

    UserCenterResponse<Map<String, CloseFriendModel>> LJJ();

    C379610Enk LJJI(ApiTable apiTable);

    boolean LJJIFFI(ApiTable apiTable);

    Observable<C379200En5> LJJII(ApiTable apiTable);

    InterfaceC380860Epl<UserCenterResponse<List<C379630Enm>>> LJJIII(ApiTable apiTable, List<String> list);
}
