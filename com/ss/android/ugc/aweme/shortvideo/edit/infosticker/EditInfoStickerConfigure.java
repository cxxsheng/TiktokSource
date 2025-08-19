package com.ss.android.ugc.aweme.shortvideo.edit.infosticker;

import X.InterfaceC744660T2v;
import android.graphics.Rect;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.CukaieManifest;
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
    public int LJ;
    public String LJI;
    public String LJII;
    public Function0<Boolean> LJIIIIZZ;
    public Function0<Boolean> LJIIIZ;
    public Function0<Long> LJIIJ;
    public Function0<Boolean> LJIIJJI;
    public Function2<? super FragmentActivity, ? super int[], Rect> LJIIL;
    public Function1<? super String, ? extends EffectCategoryModel> LJIILIIL;
    public Function2<? super String[], ? super InterfaceC744660T2v, Unit> LJIILJJIL;
    public Function0<Boolean> LJIILL;
    public boolean LJIILLIIL;
    public Function0<Boolean> LJIIZILJ;
    public boolean LJIJ;
    public float LJIJI;
    public boolean LJIJJ;
    public String LIZ = "";
    public Integer LIZIZ = 0;
    public String LIZJ = "";
    public String LIZLLL = UGCMonitor.TYPE_VIDEO;
    public String LJFF = "shoot";

    public EditInfoStickerConfigure() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(CukaieManifest.LIZ()).getAbsolutePath());
        sb.append(File.separator);
        sb.append("pin");
        this.LJI = StringBuilderCache.release(sb);
        this.LJII = "";
        AFLambdaS315S0000000_17.get$arr$(129);
        this.LJIIIIZZ = AFLambdaS315S0000000_17.get$arr$(130);
        this.LJIIIZ = AFLambdaS315S0000000_17.get$arr$(128);
        this.LJIIJ = AFLambdaS315S0000000_17.get$arr$(125);
        this.LJIIJJI = AFLambdaS315S0000000_17.get$arr$(NitaOptAB.OPEN_ALL);
        this.LJIIL = AFLambdaS419S0000000_6.get$arr$(14);
        this.LJIILIIL = AFLambdaS362S0000000_9.get$arr$(350);
        this.LJIILJJIL = AFLambdaS430S0000000_17.get$arr$(1);
        this.LJIILL = AFLambdaS315S0000000_17.get$arr$(124);
        AFLambdaS305S0000000_9.get$arr$(568);
        this.LJIIZILJ = AFLambdaS315S0000000_17.get$arr$(126);
        this.LJIJI = 0.75f;
    }
}
