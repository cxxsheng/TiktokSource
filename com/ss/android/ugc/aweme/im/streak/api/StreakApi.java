package com.ss.android.ugc.aweme.im.streak.api;

import X.C15NS;
import X.C1705700uNZ;
import X.C964840b6d;
import X.InterfaceC1726040uuN;
import X.InterfaceC1730110v0w;
import X.InterfaceC1754980vf3;
import X.InterfaceC1755010vf6;
import X.InterfaceC1860930yPw;
import X.InterfaceC1861020yQ5;
import X.InterfaceC1862970yTE;
import X.InterfaceC555310LjS;
import X.InterfaceC581370MkO;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes38.dex */
public interface StreakApi {
    void LIZ();

    void LIZIZ();

    String LIZJ(String str);

    StreakUIConfigParams LIZLLL(Context context, String str);

    List<Conversation> LJ();

    void LJFF(Long l, String str);

    String LJI(Conversation conversation);

    void LJII(String str, StreakUIConfigParams streakUIConfigParams, Context context, Function3<? super String, ? super SpannableStringBuilder, ? super Integer, Unit> function3);

    int LJIIIIZZ(String str);

    InterfaceC581370MkO LJIIIZ();

    String LJIIJ(Conversation conversation);

    InterfaceC1860930yPw LJIIJJI();

    void LJIIL(Activity activity, Conversation conversation, String str);

    InterfaceC1730110v0w LJIILIIL();

    boolean LJIILJJIL(String str);

    void LJIILL(String str, Function1<? super C964840b6d, Unit> function1);

    InterfaceC1861020yQ5 LJIILLIIL();

    List<String> LJIIZILJ(String str);

    void LJIJ(String str, Function1<? super Boolean, Unit> function1);

    Pair<Integer, Integer> LJIJI(String str);

    StreakState LJIJJ(String str);

    InterfaceC1726040uuN LJIJJLI();

    InterfaceC1754980vf3 LJIL();

    String LJJ(String str, StreakState streakState);

    void LJJI(String str, Function3<? super Boolean, ? super Integer, ? super String, Unit> function3);

    Object LJJIFFI(String str, Continuation<? super Integer> continuation);

    LiveData<C1705700uNZ> LJJII();

    InterfaceC555310LjS LJJIII();

    void LJJIIJ(String str);

    InterfaceC1755010vf6 LJJIIJZLJL();

    InterfaceC1862970yTE LJJIIZ();

    void LJJIIZI(String str);

    void LJJIJ(C15NS c15ns);

    void LJJIJIIJI(StreakUIConfigParams streakUIConfigParams, String str, Context context, Function3 function3);

    List<Conversation> LJJIJIIJIL();

    void LJJIJIL(Context context, Conversation conversation, IMUser iMUser, Message message, Boolean bool, Boolean bool2, String str, Map<String, ? extends Object> map);

    void LJJIJL(String str, Function1<? super Boolean, Unit> function1);

    void LJJIJLIJ(String str, Function1<? super Boolean, Unit> function1);

    void LJJIL(String str, List list);

    void preload(List<? extends Conversation> list);
}
