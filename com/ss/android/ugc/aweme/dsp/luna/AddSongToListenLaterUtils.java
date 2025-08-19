package com.ss.android.ugc.aweme.dsp.luna;

import X.C14KG;
import Y.AConsumerS127S0100000_40;
import android.app.Activity;
import com.ss.android.ugc.aweme.miniluna.LunaApiService;
import com.ss.android.ugc.aweme.miniluna.idl.listenlater.AppendLaterListenDisplayInfo;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS263S0300000_40;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class AddSongToListenLaterUtils {
    public static final AddSongToListenLaterUtils LIZ = new AddSongToListenLaterUtils();

    public static void LIZ(Activity activity, List trackIdList, C14KG params, Function2 callback) {
        Intrinsics.checkNotNullParameter(trackIdList, "trackIdList");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LunaApiService.LIZLLL().LIZ(trackIdList).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS263S0300000_40(activity, (Activity) params, (C14KG) callback, (Function2<? super C14KG, ? super AppendLaterListenDisplayInfo, Unit>) 0), 18), new AConsumerS127S0100000_40((Function1) new ALambdaS513S0200000_40(activity, (Activity) callback, (Function2<? super C14KG, ? super AppendLaterListenDisplayInfo, Unit>) 7), 18));
    }
}
