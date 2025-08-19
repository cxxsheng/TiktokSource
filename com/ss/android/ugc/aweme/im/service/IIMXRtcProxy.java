package com.ss.android.ugc.aweme.im.service;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.im.core.model.Message;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.im.service.model.StartIMGroupCallParams;
import com.ss.android.ugc.aweme.im.service.model.StartIMGroupFeedShareParams;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;

/* loaded from: classes31.dex */
public interface IIMXRtcProxy {
    boolean LIZ();

    int LIZIZ();

    boolean LIZJ(Activity activity);

    boolean LIZLLL();

    void LJ();

    void LJFF(DialogFragment dialogFragment);

    Boolean LJI();

    void LJII(long j, Function1<? super Boolean, Unit> function1);

    boolean LJIIIIZZ();

    boolean LJIIIZ(long j);

    long LJIIJ();

    boolean LJIIJJI();

    void LJIIL();

    void LJIILIIL();

    boolean LJIILJJIL(long j);

    void LJIILL(int i, boolean z);

    void LJIILLIIL(Function0<Unit> function0);

    String LJIIZILJ(long j);

    boolean LJIJ(long j, Long l, String str);

    void LJIJI(long j, Function6<? super Long, ? super Integer, ? super String, ? super List<Long>, ? super List<String>, ? super Integer, Unit> function6);

    void LJIJJ(Long l, Long l2, String str);

    void LJIJJLI(String str, Function0<Unit> function0, Function0<Unit> function02);

    void LJIL(DialogFragment dialogFragment, ViewGroup viewGroup);

    boolean LJJ(Long l, Long l2, String str);

    boolean LJJI();

    Pair<List<String>, List<String>> LJJIFFI();

    Integer LJJII(String str);

    Map<String, String> LJJIII(String str);

    String LJJIIJ();

    boolean LJJIIJZLJL();

    void LJJIIZ(String str, Function0<Unit> function0);

    void LJJIIZI(Long l, long j, StartIMGroupFeedShareParams startIMGroupFeedShareParams, String str, Function1<? super Integer, Unit> function1);

    boolean LJJIJ();

    boolean LJJIJIIJI();

    void LJJIJIIJIL(String str, Long l, Function1<? super List<Pair<Long, String>>, Unit> function1);

    boolean LJJIJIL(long j, Long l);

    void LJJIJL(Long l, List list, String str, String str2, String str3, String str4, XrMobParams xrMobParams);

    void LJJIJLIJ(Message message);

    void LJJIL(Message message);

    void LJJIZ(long j);

    void LJJJ(String str);

    boolean LJJJI();

    void LJJJIL(Long l);

    void LJJJJ(Context context, long j, List<Pair<Long, String>> list, List<String> list2, String str, String str2, Function0<Unit> function0);

    void LJJJJI(int i, String str, Function1<? super Boolean, Unit> function1);

    void LJJJJIZL(Context context, StartIMSingleCallParams startIMSingleCallParams);

    Integer LJJJJJ();

    boolean LJJJJJL();

    Boolean LJJJJL();

    void LJJJJLI(Context context, long j, XrMobParams xrMobParams, String str, String str2, boolean z, boolean z2, Function2<? super Boolean, ? super String, Unit> function2);

    boolean LJJJJLL();

    void LJJJJZ(FragmentActivity fragmentActivity);

    Bundle LJJJJZI();

    void LJJJLIIL(Context context, StartIMGroupCallParams startIMGroupCallParams, Function0<Unit> function0);

    void handleVoipCmd(long j, long j2, long j3, long j4, int i, boolean z, long j5, JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3);

    boolean isOnTheCall();
}
