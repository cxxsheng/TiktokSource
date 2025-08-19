package com.ss.android.ugc.aweme.ml.video.channel.api;

import X.C1268960j19;
import X.C2078607yP;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelFragment;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.C2PreloadConfigExp;
import com.ss.android.ugc.aweme.ml.video.channel.pad.MPFMLVideoTabLandingComponent;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v2.fragments.PadLongVideoFullScreenFragment;
import com.ss.android.ugc.aweme.ml.video.channel.tab.MLSchemaLandingComponent;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public interface IMLVideoChannelService {
    public static final C1268960j19 LIZ = C1268960j19.LIZ;

    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static IMLVideoChannelService get() {
            IMLVideoChannelService.LIZ.getClass();
            return C1268960j19.LIZ();
        }
    }

    void LIZ();

    String LIZIZ();

    boolean LIZJ();

    boolean LIZLLL();

    void LJ(int i);

    PadLongVideoFullScreenFragment LJFF();

    C2078607yP LJI();

    LegoTask LJII();

    int LJIIIIZZ();

    String LJIIIZ();

    void LJIIJ();

    int LJIIJJI();

    void LJIIL();

    void LJIILIIL(Context context, RouteIntent routeIntent, Bundle bundle);

    void LJIILJJIL(Context context);

    void LJIILL();

    List<IInterceptor> LJIILLIIL();

    Fragment LJIIZILJ();

    boolean LJIJ(Fragment fragment);

    boolean LJIJI();

    boolean LJIJJ();

    MLVideoChannelFragment LJIJJLI(MLVideoChannelType mLVideoChannelType);

    boolean LJIL();

    boolean LJJ(String str);

    MPFMLVideoTabLandingComponent LJJI();

    void LJJIFFI(Function0<String> function0, Function1<? super Uri, Unit> function1);

    Map LJJII(Aweme aweme);

    void LJJIII();

    void LJJIIJ(Uri uri);

    void LJJIIJZLJL(Lego.Transaction transaction);

    AbsGlobalNitaView LJJIIZ();

    boolean LJJIIZI(Context context);

    boolean LJJIJ();

    boolean LJJIJIIJI();

    void LJJIJIIJIL();

    void LJJIJIL();

    void LJJIJL(Aweme aweme, SessionPlayState sessionPlayState, SessionPlayScene sessionPlayScene);

    boolean LJJIJLIJ();

    MLSchemaLandingComponent getLandingComponent();

    C2PreloadConfigExp getPreloadConfig();

    void preloadNitaView();

    void setTabEnterTime(long j);
}
