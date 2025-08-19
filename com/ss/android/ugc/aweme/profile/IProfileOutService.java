package com.ss.android.ugc.aweme.profile;

import X.C0GBV;
import X.C0W0E;
import X.C108C;
import X.C10GZ;
import X.C10WS;
import X.C10WV;
import X.C10WW;
import X.C1341180ktd;
import X.C19252810Dr;
import X.InterfaceC1340080krr;
import X.InterfaceC1340780ksz;
import X.InterfaceC19398010o3;
import X.InterfaceC2252091Cya;
import X.InterfaceC414170G5s;
import X.InterfaceC809000Vhf;
import X.InterfaceC819940VzJ;
import X.InterfaceC821610W4u;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.LongTouchListener;
import com.ss.android.ugc.aweme.profile.api.ICollectOpenChildTabStatusHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.IUserPresenter;
import com.ss.android.ugc.aweme.setting.ui.BlackListActivity;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes33.dex */
public interface IProfileOutService {
    InterfaceC414170G5s LIZJ();

    Boolean LIZLLL();

    boolean LJ();

    Observable LJFF(int i, long j, long j2);

    void LJI(WeakHandler.IHandler iHandler, User user, String str, Activity activity);

    void LJII(String str);

    InterfaceC2252091Cya LJIIIIZZ();

    void LJIIIZ();

    void LJIIJ(String str);

    void LJIIJJI(BlackListActivity blackListActivity, User user, WeakHandler weakHandler, C10WV c10wv, C10WW c10ww, C10WS c10ws);

    void LJIIL();

    C0GBV LJIILIIL();

    C10GZ LJIILJJIL();

    InterfaceC821610W4u LJIILL();

    int LJIILLIIL(float f);

    Observable<C19252810Dr> LJIIZILJ(int i, long j, Long l, Long l2, String str);

    boolean LJIJ(String str, String str2, String str3, boolean z);

    String LJIJI();

    ICollectOpenChildTabStatusHelper LJIJJ();

    InterfaceC819940VzJ LJIJJLI();

    InterfaceC809000Vhf LJIL();

    C0W0E LJJ();

    ViewStub LJJI(View view);

    void LJJIFFI(C1341180ktd c1341180ktd);

    Fragment LJJII();

    IUserPresenter LJJIII();

    InterfaceC19398010o3 LJJIIJ();

    Fragment LJJIIJZLJL();

    Integer LJJIIZ(Throwable th);

    void LJJIIZI(Aweme aweme, String str, View view, LongTouchListener longTouchListener);

    void LJJIJ(String str);

    void LJJIJIIJI(Boolean bool);

    void LJJIJIIJIL(Function0<Unit> function0);

    C108C LJJIJIL();

    RecyclerView.ItemDecoration LJJIJL(int i);

    Fragment LJJIJLIJ();

    String LJJIL();

    InterfaceC1340080krr LJJIZ();

    boolean LJJJ(int i, int i2, Aweme aweme, String str, String str2, boolean z, String str3, InterfaceC1340780ksz interfaceC1340780ksz, Bundle bundle);

    void LJJJI(Context context);
}
