package com.ss.android.ugc.aweme.closefriends.service;

import X.C0LZO;
import X.C14GB;
import X.C500980Je1;
import X.InterfaceC1149720fup;
import X.InterfaceC1402580mUf;
import X.InterfaceC1403940mWr;
import X.InterfaceC1406370mam;
import X.InterfaceC1653120t0l;
import X.InterfaceC1683750toA;
import X.InterfaceC1774060w9p;
import X.InterfaceC1853260yDZ;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class MomentService implements IMomentService {
    public static final MomentService INSTANCE = new MomentService();
    public final /* synthetic */ IMomentService LIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final String LIZ(Aweme aweme) {
        return this.LIZ.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LIZIZ(Aweme aweme) {
        return this.LIZ.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final Activity LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJ(Aweme aweme) {
        return this.LIZ.LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final List<IInterceptor> LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final MomentFeedPageParam LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJIIIZ(Aweme aweme) {
        return this.LIZ.LJIIIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJIIJJI(QModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return this.LIZ.LJIIJJI(model);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final Observable<Integer> LJIILIIL(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return this.LIZ.LJIILIIL(bitmap);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final InterfaceC1774060w9p LJIILJJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIILJJIL(context);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final void LJIILL(Aweme aweme, String str, String str2, String str3, Long l, String str4) {
        this.LIZ.LJIILL(aweme, str, str2, str3, l, str4);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJIILLIIL(Aweme aweme) {
        return this.LIZ.LJIILLIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final Object LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJIJ() {
        return this.LIZ.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final List<Aweme> LJIJI(C500980Je1 param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return this.LIZ.LJIJI(param);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final InterfaceC1406370mam LJIJJ(FragmentManager fragmentManager, int i, List list, Function0 function0, List list2, String str, Function1 onPermissionSetListener, Function1 onPublishListener) {
        Intrinsics.checkNotNullParameter(onPermissionSetListener, "onPermissionSetListener");
        Intrinsics.checkNotNullParameter(onPublishListener, "onPublishListener");
        return this.LIZ.LJIJJ(fragmentManager, i, list, function0, list2, str, onPermissionSetListener, onPublishListener);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJIJJLI() {
        return this.LIZ.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final QUIModule LJIL() {
        return this.LIZ.LJIL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final InterfaceC1653120t0l LJJ() {
        return this.LIZ.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJI() {
        return this.LIZ.LJJI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJIFFI() {
        return this.LIZ.LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final InterfaceC1402580mUf LJJII() {
        return this.LIZ.LJJII();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJIII(Aweme aweme, String str) {
        return this.LIZ.LJJIII(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJIIJ(Aweme aweme) {
        return this.LIZ.LJJIIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final Aweme LJJIIJZLJL() {
        return this.LIZ.LJJIIJZLJL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final QUIModule LJJIIZ() {
        return this.LIZ.LJJIIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final IInterceptor LJJIIZI() {
        return this.LIZ.LJJIIZI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJIJ(Aweme aweme) {
        return this.LIZ.LJJIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final C0LZO LJJIJIIJI(Activity activity) {
        return this.LIZ.LJJIJIIJI(activity);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final float LJJIJIIJIL() {
        return this.LIZ.LJJIJIIJIL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final Pair<Integer, Integer> LJJIJIL(String str) {
        return this.LIZ.LJJIJIL(str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final QPresenter LJJIJL() {
        return this.LIZ.LJJIJL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJIJLIJ(Aweme aweme) {
        return this.LIZ.LJJIJLIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final String LJJIL() {
        return this.LIZ.LJJIL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final InterfaceC1403940mWr LJJIZ() {
        return this.LIZ.LJJIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final ImageUrlStruct LJJJ(Aweme aweme, Integer num, Boolean bool) {
        return this.LIZ.LJJJ(aweme, num, bool);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final InterfaceC1853260yDZ LJJJI() {
        return this.LIZ.LJJJI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final InterfaceC1683750toA LJJJIL(Fragment fragment, Fragment viewModelStoreOwner, String enterFrom) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZ.LJJJIL(fragment, viewModelStoreOwner, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJJJ(Aweme aweme) {
        return this.LIZ.LJJJJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJJJI(String str) {
        return this.LIZ.LJJJJI(str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJJJIZL() {
        return this.LIZ.LJJJJIZL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final String LJJJJJ() {
        return this.LIZ.LJJJJJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJJJJL(Aweme aweme, RemoteImageView remoteImageView, C14GB c14gb, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LJJJJJL(aweme, remoteImageView, c14gb, i);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final void LJJJJL(boolean z) {
        this.LIZ.LJJJJL(z);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJJJLI(Activity activity) {
        return this.LIZ.LJJJJLI(activity);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final InterfaceC1149720fup LJJJJLL() {
        return this.LIZ.LJJJJLL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJJJZ(Activity activity) {
        return this.LIZ.LJJJJZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final boolean LJJJJZI(Aweme aweme) {
        return this.LIZ.LJJJJZI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public String appendUrlParamForMomentMemory(String str, String str2, String shootWay) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        return this.LIZ.appendUrlParamForMomentMemory(str, str2, shootWay);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final Map<String, String> getDefaultMapForMoment() {
        return this.LIZ.getDefaultMapForMoment();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentService
    public final String replaceBrand(String str, Map<String, String> map) {
        return this.LIZ.replaceBrand(str, map);
    }

    public MomentService() {
        IMomentService iMomentServiceLJJJLIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMomentService.class, false);
        if (serviceFromMap != null) {
            iMomentServiceLJJJLIIL = (IMomentService) serviceFromMap;
        } else {
            iMomentServiceLJJJLIIL = MomentServiceImp.LJJJLIIL();
        }
        this.LIZ = iMomentServiceLJJJLIIL;
    }
}
