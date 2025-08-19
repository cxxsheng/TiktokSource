package com.ss.android.ugc.aweme.socialnotice;

import X.AbstractC1861480yQp;
import X.AbstractC19343310fE;
import X.AnonymousClass1593;
import X.AnonymousClass1594;
import X.C158F;
import X.C159P;
import X.C19437410uP;
import X.InterfaceC1078110e3K;
import X.InterfaceC1255000ied;
import X.InterfaceC19335310dw;
import X.InterfaceC20462214vJ;
import X.InterfaceC205114157t;
import X.InterfaceC205124158d;
import X.InterfaceC205125158e;
import X.InterfaceC2241121Cgt;
import X.InterfaceC2241981CiH;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public interface ISocialNoticeService {
    void LIZ();

    C158F LIZIZ();

    String LIZJ(int i);

    AbstractC1861480yQp LIZLLL(int i, BaseNotice baseNotice, String str);

    C159P LJ(Context context, LifecycleOwner lifecycleOwner);

    String LJFF(String str);

    InterfaceC205114157t LJI();

    void LJII(InterfaceC20462214vJ interfaceC20462214vJ);

    InterfaceC205125158e LJIIIIZZ();

    void LJIIIZ(String str);

    void LJIIJ(MultiNoticeResponse multiNoticeResponse);

    AnonymousClass1594 LJIIJJI(int i, BaseNotice baseNotice, Context context, int i2);

    Fragment LJIIL(Bundle bundle);

    void LJIILIIL(Context context, int i, int i2, String str, Intent intent);

    void LJIILJJIL(FragmentActivity fragmentActivity);

    void LJIILL(Message message, NoticeList noticeList);

    INoticeMobParams LJIILLIIL();

    boolean LJIIZILJ(int i);

    Set<Integer> LJIJ();

    AbstractC19343310fE LJIJI();

    String LJIJJ();

    InterfaceC205124158d LJIJJLI();

    Fragment LJIL(String str, String str2, String str3, String str4, INoticeMobParams iNoticeMobParams, boolean z, Function0 function0);

    InterfaceC1255000ied LJJ();

    void LJJI(TextView textView);

    InterfaceC2241121Cgt LJJIFFI();

    boolean LJJII();

    AnonymousClass1593 LJJIII();

    AbstractC1861480yQp LJJIIJ(int i);

    InterfaceC19335310dw LJJIIJZLJL(FragmentActivity fragmentActivity);

    InterfaceC2241981CiH LJJIIZ(C19437410uP c19437410uP);

    Fragment LJJIIZI(Bundle bundle);

    void LJJIJ();

    InterfaceC1078110e3K LJJIJIIJI();

    AbstractC1861480yQp LJJIJIIJIL(int i);

    void LJJIJIL(int i, String str, String str2);

    void LJJIJL(int i, String str, String str2, String str3, String str4, INoticeMobParams iNoticeMobParams, Function0<Unit> function0);

    boolean isBlockIncentiveSendEntrance();

    boolean removeReadAwemeId(int i, String str);

    void setCouldReduceUnreadDotCountAwemeIds(int i, Set<String> set);
}
