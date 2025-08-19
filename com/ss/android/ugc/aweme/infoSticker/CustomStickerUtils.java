package com.ss.android.ugc.aweme.infoSticker;

import X.C0RK2;
import X.C2268221DjV;
import X.C420420GTt;
import X.C430240GnD;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import com.ss.android.ugc.aweme.property.bytebench.SaliencyCutoutConfigHelper;
import com.ss.android.ugc.aweme.property.bytebench.SaliencyMattingModelFetcher;
import com.ss.android.ugc.aweme.shortvideo.model.ShortVideoCommonParams;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CustomStickerUtils {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LIZ(Activity activity, Effect effect, boolean z, ShortVideoCommonParams shortVideoCommonParams, Function0<Unit> function0) {
        boolean zIsLogin;
        T t2;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (activity != null) {
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            } else {
                zIsLogin = false;
            }
            C420420GTt c420420GTt = new C420420GTt(zIsLogin);
            T t3 = 0;
            if (!zIsLogin) {
                CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(activity, "video_edit_page", (String) null, 12)), new ALambdaS847S0100000_16(function0, (Function0<Unit>) 313));
                t2 = Unit.INSTANCE;
            } else {
                t2 = 0;
            }
            c420420GTt.LIZJ = t2;
            if (zIsLogin) {
                C0RK2 c0rk2 = C0RK2.LIZ;
                AddCustomStickerEnterAlbumAction addCustomStickerEnterAlbumAction = new AddCustomStickerEnterAlbumAction(activity, effect, z, shortVideoCommonParams);
                c0rk2.getClass();
                addCustomStickerEnterAlbumAction.LIZ();
                if (SaliencyCutoutConfigHelper.LIZ()) {
                    new SaliencyMattingModelFetcher(AFLambdaS371S0000000_16.get$arr$(104)).run();
                }
                t3 = Unit.INSTANCE;
            }
            c420420GTt.LIZIZ = t3;
            c420420GTt.LIZ();
        }
    }
}
