package com.ss.android.ugc.aweme.bullet.transcode.video.player.module;

import X.C1682540tmD;
import X.C1682550tmE;
import X.C405790Fos;
import X.C871350Y0c;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.oseekbar.model.FramePreviewConfig;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class BottomControlModule extends QUIModule {
    public final C405790Fos a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "BottomControlModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C871350Y0c();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        QUIModule[] qUIModuleArr = new QUIModule[4];
        qUIModuleArr[0] = new PlayModule();
        qUIModuleArr[1] = new PlaySpeedModule();
        qUIModuleArr[2] = new MuteModule();
        C1682540tmD c1682540tmD = new C1682540tmD("landscape_bottom");
        c1682540tmD.LIZJ = R.id.ti5;
        int i = C1682550tmE.LIZIZ;
        c1682540tmD.LJIJJ(i);
        c1682540tmD.LJJII(520093695);
        int i2 = C1682550tmE.LIZLLL;
        c1682540tmD.LJJIIZ(i2, i2);
        c1682540tmD.LJJIIJZLJL(i);
        c1682540tmD.LJJIIJ(-1);
        FramePreviewConfig framePreviewConfig = c1682540tmD.LIZIZ.getFramePreviewConfig();
        if (framePreviewConfig != null) {
            framePreviewConfig.h = true;
        }
        c1682540tmD.LJJI(NitaOptAB.OPEN_ALL);
        c1682540tmD.LJIJI(872415231);
        c1682540tmD.LIZJ(i);
        c1682540tmD.LJII();
        c1682540tmD.LJIIJJI(i2, i2);
        c1682540tmD.LJIIJ(i);
        c1682540tmD.LJIIIZ(-1);
        c1682540tmD.LJFF(NitaOptAB.OPEN_ALL);
        c1682540tmD.LIZIZ(872415231);
        int i3 = C1682550tmE.LIZJ;
        c1682540tmD.LJJIJ(i3);
        c1682540tmD.LJJIZ();
        int i4 = C1682550tmE.LJFF;
        c1682540tmD.LJJJIL(i4, i4);
        c1682540tmD.LJJJI(i3);
        c1682540tmD.LJJJ(-1);
        c1682540tmD.LJJIIZI(872415231);
        c1682540tmD.LJJIJLIJ(NitaOptAB.OPEN_ALL);
        c1682540tmD.LIZIZ.getSeekbarConfig().LJII = true;
        c1682540tmD.LJJJJ(false);
        qUIModuleArr[3] = C1682540tmD.LJIILJJIL(c1682540tmD);
        List<QUIModule> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(qUIModuleArr);
        if (this.a.LIZ) {
            listMutableListOf.add(new FullScreenUIModule());
        }
        return listMutableListOf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomControlModule(C405790Fos config) {
        super(R.id.sms);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d321a, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
