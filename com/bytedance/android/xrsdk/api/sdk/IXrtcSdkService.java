package com.bytedance.android.xrsdk.api.sdk;

import X.C1302200jsl;
import X.C1822760xQN;
import X.InterfaceC1813140xAr;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrsdk.api.model.InitScene;
import com.bytedance.push.PushBody;
import com.google.gson.JsonElement;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;

/* loaded from: classes22.dex */
public interface IXrtcSdkService {
    boolean LIZIZ();

    void LJ();

    void LJFF(Activity activity, Uri uri);

    void LJI(Context context, Uri uri, boolean z);

    void LJII(long j, Function1<? super Boolean, Unit> function1);

    boolean LJIIIIZZ();

    void LJIIIZ();

    void LJIIJ(HashMap<String, String> map, Function1<Object, Unit> function1);

    void LJIIJJI(Long l, String str, Boolean bool);

    boolean LJIIL();

    void LJIILLIIL(Function0<Unit> function0);

    void LJIIZILJ(long j);

    void LJIJ(long j, String str, String str2, boolean z, boolean z2, String str3, Function2<? super Boolean, ? super String, Unit> function2, XrMobParams xrMobParams);

    void LJIJI(long j, Function6<? super Long, ? super Integer, ? super String, ? super List<Long>, ? super List<String>, ? super Integer, Unit> function6);

    void LJIJJ(Context context, Uri uri);

    void LJIJJLI(String str, Function0<Unit> function0, Function0<Unit> function02);

    void LJIL(long j, List<Pair<Long, String>> list, List<String> list2, String str, String str2, Function0<Unit> function0);

    List LJJ(Long l, String str);

    void LJJI();

    Pair<List<String>, List<String>> LJJIFFI();

    Integer LJJII(String str);

    Map<String, String> LJJIII(String str);

    boolean LJJIIJZLJL();

    boolean LJJIJ();

    boolean LJJIJIIJI(PushBody pushBody);

    void LJJIJIIJIL();

    void LJJIJIL(C1822760xQN c1822760xQN);

    void LJJIJL(Function0 function0, Function1 function1);

    void LJJIJLIJ(Long l, List list, AwemeCallExtraParam awemeCallExtraParam, String str, Function1 function1);

    void LJJIL(long j, Long l, AwemeCallExtraParam awemeCallExtraParam, Function1 function1);

    void LJJIZ(InitScene initScene, C1302200jsl c1302200jsl);

    void LJJJ(Long l, List list, AwemeCallExtraParam awemeCallExtraParam, Function0 function0);

    void LJJJI(String str, boolean z);

    void LJJJIL();

    void LJJJJ(Long l, String str, int i, int i2, Object obj, Function0<Unit> function0);

    boolean LJJJJI();

    void LJJJJIZL(int i, String str);

    void LJJJJJ(String str, String str2);

    void LJJJJJL(int i, String str);

    void handleVoipCmd(long j, long j2, long j3, long j4, int i, boolean z, long j5, JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3);

    void inject(InterfaceC1813140xAr interfaceC1813140xAr);

    boolean isInit();
}
