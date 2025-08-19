package com.ss.android.ugc.aweme.teen.edit.sticker.infosticker;

import X.InterfaceC726840SWh;
import android.graphics.Rect;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS419S0000000_6;
import kotlin.jvm.internal.AFLambdaS430S0000000_17;

/* loaded from: classes10.dex */
public final class EditInfoStickerConfigure {
    public static final /* synthetic */ int LJIIL = 0;
    public final String LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final Function0<Boolean> LIZLLL;
    public final Function0<Long> LJ;
    public Function0<Boolean> LJFF;
    public final Function2<? super FragmentActivity, ? super int[], Rect> LJI;
    public final Function1<? super String, ? extends EffectCategoryModel> LJII;
    public Function2<? super String[], ? super InterfaceC726840SWh, Unit> LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Function0<Boolean> LJIIJ;
    public final Function0<Boolean> LJIIJJI;

    public EditInfoStickerConfigure() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(UiExtKt.LJI()).getAbsolutePath());
        sb.append(File.separator);
        sb.append("pin");
        this.LIZ = StringBuilderCache.release(sb);
        this.LIZIZ = AFLambdaS315S0000000_17.get$arr$(192);
        this.LIZJ = AFLambdaS315S0000000_17.get$arr$(193);
        this.LIZLLL = AFLambdaS315S0000000_17.get$arr$(191);
        this.LJ = AFLambdaS315S0000000_17.get$arr$(188);
        this.LJFF = AFLambdaS315S0000000_17.get$arr$(BuildConfig.VERSION_CODE);
        this.LJI = AFLambdaS419S0000000_6.get$arr$(15);
        this.LJII = AFLambdaS362S0000000_9.get$arr$(444);
        this.LJIIIIZZ = AFLambdaS430S0000000_17.get$arr$(7);
        this.LJIIIZ = true;
        this.LJIIJ = AFLambdaS315S0000000_17.get$arr$(187);
        AFLambdaS305S0000000_9.get$arr$(636);
        this.LJIIJJI = AFLambdaS315S0000000_17.get$arr$(189);
    }
}
