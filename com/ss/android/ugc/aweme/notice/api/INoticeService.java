package com.ss.android.ugc.aweme.notice.api;

import X.AbstractC1859050yMu;
import X.AbstractC205074156f;
import X.C0G0G;
import X.C157B;
import X.C157S;
import X.C470240IPj;
import X.InterfaceC1857280yK3;
import android.content.Context;
import android.os.Message;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeDetailResponse;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes37.dex */
public interface INoticeService {
    AbstractC1859050yMu LIZ(String str);

    void LIZIZ();

    boolean LIZJ();

    void LIZLLL();

    boolean LJ(AbstractC1859050yMu abstractC1859050yMu);

    boolean LJFF(int i);

    void LJI(Message message);

    boolean LJII(C157B c157b);

    boolean LJIIIIZZ(SessionInteract sessionInteract);

    InterfaceC1857280yK3 LJIIIZ(String str);

    List<InterfaceC1857280yK3> LJIIJ(String str);

    List<AbstractC1859050yMu> LJIIJJI(String str);

    int LJIIL(InterfaceC1857280yK3 interfaceC1857280yK3);

    boolean LJIILIIL(int i);

    int LJIILJJIL();

    C470240IPj LJIILL();

    void LJIILLIIL(int i, BaseNotice baseNotice);

    void LJIIZILJ(NotificationIndicator notificationIndicator);

    void LJIJ(int i);

    Fragment LJIJI();

    void LJIJJ();

    String LJIJJLI(int i);

    void LJIL(ImageView imageView);

    Pair<Integer, Boolean> LJJ();

    void LJJI(long j);

    void LJJIFFI();

    void LJJII(SessionInteract sessionInteract);

    String LJJIII(int i);

    void LJJIIJ(String str);

    void LJJIIJZLJL(AbstractC1859050yMu abstractC1859050yMu);

    int LJJIIZ(String str);

    void LJJIIZI();

    void LJJIJ(Context context, String str, String str2);

    Observable<NoticeDetailResponse> LJJIJIIJI(List<C0G0G> list);

    void LJJIJIIJIL(AbstractC205074156f abstractC205074156f);

    List<BaseNotice> LJJIJIL(int i, List<? extends BaseNotice> list, boolean z);

    C157S LJJIJL(int i);

    boolean LLJZIJLIL(NoticeCount noticeCount);
}
