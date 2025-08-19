package com.ss.android.ugc.aweme.compliance.api.services.antiaddiction;

import X.C0UY2;
import X.C1316710kGA;
import X.C1318380kIr;
import X.C932603dx;
import X.InterfaceC1277160jEN;
import android.content.Context;
import androidx.core.util.Predicate;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.NoticeType;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy;
import com.ss.ugc.aweme.ChimeVideoInfo;
import java.util.List;
import java.util.Map;
import kotlin.ranges.LongRange;

/* loaded from: classes50.dex */
public interface IAntiAddictionService {
    boolean LIZ();

    void LIZJ(int i, Context context, String str);

    void LIZLLL();

    void LJ(int i, Context context, String str);

    LongRange LJFF();

    C1316710kGA LJI(RemindEvent remindEvent);

    boolean LJII();

    void LJIIIIZZ();

    void LJIIIZ(String str, String str2);

    void LJIIJ(RemindEvent remindEvent, Aweme aweme);

    C0UY2 LJIIJJI();

    void LJIIL(String str);

    boolean LJIILIIL();

    Aweme LJIILJJIL(RemindEvent remindEvent);

    long LJIILL();

    void LJIILLIIL(int i, Context context, String str);

    boolean LJIIZILJ();

    void LJIJ();

    C1318380kIr LJIJI();

    void LJIJJ(String str);

    Map<String, IJavaMethod> LJIJJLI();

    boolean LJIL();

    Class<?> LJJ();

    String LJJI();

    void LJJIFFI();

    Integer LJJII();

    boolean LJJIII(Aweme aweme);

    boolean LJJIIJ();

    boolean LJJIIJZLJL();

    LiveData<RemindEvent> LJJIIZ();

    boolean LJJIIZI();

    void LJJIJ(String str, String str2, NoticeType noticeType, RemindEvent remindEvent);

    void LJJIJIIJI(String str);

    void LJJIJIIJIL(RemindEvent remindEvent, C1316710kGA c1316710kGA);

    void LJJIJIL();

    boolean LJJIJL();

    long LJJIJLIJ();

    String LJJIL();

    long LJJIZ();

    InterfaceC1277160jEN LJJJ();

    void LJJJI(long j, TimingCloseType timingCloseType);

    boolean LJJJIL();

    void LJJJJ(IESSettingsProxy iESSettingsProxy);

    LiveData<C932603dx> LJJJJI();

    void LJJJJIZL(Context context, String str);

    void LJJJJJ(String str);

    boolean LJJJJJL();

    boolean LJJJJL();

    Predicate<Aweme> LJJJJLI();

    void LJJJJLL(String str);

    String LJJJJZ();

    boolean LJJJJZI();

    void LJJJLIIL(List<ChimeVideoInfo> list);

    String getTimingCloseActivityName();

    long getTimingCloseTotalTime();

    List<Class<? extends XBridgeMethod>> registerXBridge();
}
