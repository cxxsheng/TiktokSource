package com.bytedance.android.xr.group;

import X.C1819700xLR;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes31.dex */
public interface IVoipService {
    void LJ();

    void LJFF(Activity activity, Uri uri);

    void LJI(Context context, Uri uri, boolean z);

    void LJII(long j, Function1<? super Boolean, Unit> function1);

    void LJIILLIIL(Function0<Unit> function0);

    void LJIIZILJ(long j);

    void LJIJ(long j, String str, String str2, boolean z, boolean z2, String str3, Function2<? super Boolean, ? super String, Unit> function2, XrMobParams xrMobParams);

    void LJIJJ(Context context, Uri uri);

    void LJIL(long j, List<Pair<Long, String>> list, List<String> list2, String str, String str2, Function0<Unit> function0);

    List LJJ(Long l, String str);

    void LJJI();

    void LJJIFFI(Long l, List<Pair<Long, String>> list, Object obj, String str, Function1<? super Boolean, Unit> function1);

    void LJJII(Long l, List<Pair<Long, String>> list, Object obj, Function0<Unit> function0);

    void LJJIII(long j, Long l, Object obj, Function1 function1);

    void LJJIIJ(long j, C1819700xLR c1819700xLR);

    void LJJIIJZLJL(int i, VoipType voipType, Long l, Object obj, String str, Function0 function0);
}
