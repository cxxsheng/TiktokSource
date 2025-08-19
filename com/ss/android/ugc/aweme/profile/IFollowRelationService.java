package com.ss.android.ugc.aweme.profile;

import X.AbstractC1023460cdB;
import X.C08CQ;
import X.C0XL1;
import X.C10XQ;
import X.C851270XKw;
import X.InterfaceC1254860ieP;
import X.InterfaceC19319110bK;
import X.InterfaceC414660G7p;
import X.InterfaceC549780LaX;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.router.interceptor.IInterceptor;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.bean.FollowBellPushResp;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.framework.services.IFansManagerService;
import com.ss.android.ugc.aweme.framework.services.IFollowingListUnreadService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.view.adapter.NotificationAdapterV2;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes33.dex */
public interface IFollowRelationService {
    InterfaceC549780LaX LIZ();

    boolean LIZIZ();

    InterfaceC19319110bK LIZJ();

    void LIZLLL(BottomSheetDialogFragment bottomSheetDialogFragment, FragmentActivity fragmentActivity, String str, Function0 function0);

    void LJ(Context context, int i, List list);

    BaseComponent<ViewModel> LJFF();

    Object LJI();

    void LJII();

    void LJIIIIZZ(C851270XKw c851270XKw, Observer<C0XL1> observer);

    void LJIIIZ(C08CQ c08cq, NotificationAdapterV2.AnonymousClass2 anonymousClass2);

    List<Class<? extends IDLXBridgeMethod>> LJIIJ();

    void LJIIJJI(FragmentManager fragmentManager, User user, String str, String str2, int i);

    C10XQ LJIIL();

    Observable LJIILIIL(String str);

    InterfaceC1254860ieP LJIILJJIL();

    IInterceptor LJIILL();

    void LJIILLIIL(Integer num, String str, String str2);

    void LJIIZILJ(FragmentManager fragmentManager, User user, Function0<Unit> function0, Function0<Unit> function02);

    void LJIJ();

    IFollowingListUnreadService LJIJI();

    boolean LJIJJ();

    InterfaceC414660G7p LJIJJLI();

    Disposable LJIL(String str, String str2, int i, FragmentActivity fragmentActivity, String str3, Function0 function0);

    void LJJ(C0XL1 c0xl1);

    void LJJI(int i, Context context, User user, String str);

    IFansManagerService LJJIFFI();

    void LJJII();

    Observable LJJIII();

    void LJJIIJ(User user);

    void LJJIIJZLJL(int i, int i2, int i3, boolean z);

    void LJJIIZ(FragmentActivity fragmentActivity, String str, String str2);

    void LJJIIZI();

    AbstractC1023460cdB<User, FollowerItemList> createFollowerFetchModel(String str, String str2);

    Observable<FollowBellPushResp> getBellPushStatus(String str);
}
