package com.ss.android.ugc.aweme.pad_impl.device_connect;

import X.C20520415Bf;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlinx.coroutines.Job;

/* loaded from: classes38.dex */
public final class DeviceScannerHelper {
    public static boolean LIZ;
    public static final Lazy LIZIZ;
    public static Job LIZJ;
    public static boolean LIZLLL;
    public static int LJ;
    public static List<Long> LJFF;
    public static final MutableLiveData<C20520415Bf> LJI;
    public static final MutableLiveData LJII;
    public static boolean LJIIIIZZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(232));
        LIZIZ = lazy;
        LIZLLL = true;
        MutableLiveData<C20520415Bf> mutableLiveData = new MutableLiveData<>();
        LJI = mutableLiveData;
        LJII = mutableLiveData;
        String string = ((Keva) lazy.getValue()).getString("pad_continue_play_prompt_time_info", null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playPromptTimeInfo=");
        sb.append(string);
        ALog.i("PadContinuePlayToast", StringBuilderCache.release(sb));
        if (string != null && string.length() != 0) {
            LJFF = GsonUtil.toList(string, Long[].class);
        }
    }
}
