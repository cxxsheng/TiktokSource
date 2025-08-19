package com.ss.android.ugc.campaign.api.coin;

import X.C1107550eoo;
import X.C1107600eot;
import X.InterfaceC1107320eoR;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.specact.f2.KproActivityResponse;
import com.ss.android.ugc.campaign.coin.task.CoinShareTaskResponse;
import com.ss.android.ugc.campaign.host.net.CampaignVersionHandler;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public interface ICoinService {
    void LIZ(C1107550eoo c1107550eoo);

    void LIZIZ(KproActivityResponse kproActivityResponse);

    List<IBridgeMethod> LIZJ(ContextProviderFactory contextProviderFactory);

    CampaignVersionHandler LIZLLL();

    String LJ();

    void LJFF(C1107600eot c1107600eot);

    void LJI(FragmentActivity fragmentActivity);

    void LJII(InterfaceC1107320eoR interfaceC1107320eoR);

    List<Class<? extends IDLXBridgeMethod>> LJIIIIZZ();

    void addColdStartListener(Function1<? super CoinShareTaskResponse, Unit> function1);

    String getCoinVersion();

    JsonObject getGoldFeature();

    void requestInStart(Function1<? super CoinShareTaskResponse, Unit> function1);
}
