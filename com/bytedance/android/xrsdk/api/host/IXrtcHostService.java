package com.bytedance.android.xrsdk.api.host;

import X.C1824700xTV;
import X.C1827480xXz;
import X.C1827550xY6;
import X.C1837760xoZ;
import X.C2080907ym;
import X.InterfaceC1302190jsk;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xrsdk.api.model.InitScene;
import com.bytedance.android.xrtc.host.XrFeedShareServiceImpl;
import com.bytedance.android.xrtc.host.XrtcImProxyImpl;
import com.bytedance.android.xrtc.widget.XrStickerLoadingDialog;
import com.bytedance.android.xrtc.widget.XrtcLoadingDialog;
import com.bytedance.android.xrtc.widget.XrtcSecurityDialog;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public interface IXrtcHostService {
    boolean LIZ(Activity activity);

    boolean LIZIZ();

    void LIZJ(int i);

    C1837760xoZ LIZLLL();

    boolean LJ(Activity activity);

    void LJFF(Context context, String str, long j, long j2, String str2);

    void LJI(Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03);

    JsonObject LJII();

    boolean LJIIIIZZ();

    XrtcImProxyImpl LJIIIZ();

    XrStickerLoadingDialog LJIIJ(XrAvCallActivity xrAvCallActivity, Function0 function0);

    XrtcSecurityDialog LJIIJJI(C1827480xXz c1827480xXz);

    JsonObject LJIIL();

    void LJIILIIL(Activity activity, AvatarImageView avatarImageView, String str, Function0 function0);

    void LJIILJJIL(C1824700xTV c1824700xTV, Function1<? super C2080907ym, Unit> function1);

    XrFeedShareServiceImpl LJIILL();

    C1827550xY6 LJIILLIIL();

    boolean LJIIZILJ(Activity activity);

    void LJIJ();

    XrtcLoadingDialog LJIJI(Activity activity);

    void LJIJJ(InitScene initScene, InterfaceC1302190jsk interfaceC1302190jsk);

    void endWatchLiveForCall(boolean z, Function0<Unit> function0);

    boolean isAudienceLinkEngineOn();
}
