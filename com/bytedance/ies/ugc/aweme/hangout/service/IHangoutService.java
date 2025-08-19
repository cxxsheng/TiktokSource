package com.bytedance.ies.ugc.aweme.hangout.service;

import X.C1351490lAG;
import X.C1BKT;
import X.C1BSK;
import X.C1DYZ;
import X.C20293614Lz;
import X.InterfaceC1667310tNe;
import X.InterfaceC2180751AGg;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.lego.Lego;
import java.util.Map;

/* loaded from: classes42.dex */
public interface IHangoutService {
    C1DYZ LIZ();

    boolean LJII(Fragment fragment);

    Object LJIIIIZZ();

    Map<String, String> LJIIIZ();

    String LJIIJ(String str, String str2, String str3, String str4);

    boolean LJIIJJI();

    void LJIIL(Lego.Transaction transaction);

    String LJIILIIL();

    void LJIILJJIL(C20293614Lz c20293614Lz);

    Fragment LJIILL();

    boolean LJIILLIIL(Object obj, String str);

    boolean LJIIZILJ(Aweme aweme);

    AbsGlobalNitaView LJIJ();

    SmartRoute LJIJI(SmartRoute smartRoute, C1351490lAG c1351490lAG);

    void LJIJJ(EventMapBuilder eventMapBuilder, boolean z);

    void LJIJJLI();

    Map<String, String> LJIL(String str, String str2);

    void LJJ(String str, EventMapBuilder eventMapBuilder);

    C1BKT LJJI();

    Intent LJJIFFI(Context context, Uri uri, String str);

    boolean LJJII(FeedParam feedParam);

    boolean LJJIII(FeedParam feedParam);

    InterfaceC1667310tNe LJJIIJ();

    C1BSK LJJIIJZLJL();

    String getEventType();

    InterfaceC2180751AGg getFeedService();

    void init();
}
