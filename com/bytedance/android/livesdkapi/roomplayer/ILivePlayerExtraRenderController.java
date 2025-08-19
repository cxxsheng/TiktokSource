package com.bytedance.android.livesdkapi.roomplayer;

import X.C0ZOB;
import X.C0ZQ9;
import X.C1926707Zu;
import X.C903570ZQa;
import X.C903580ZQb;
import X.C905480ZXj;
import X.C907040ZbP;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.model.PlayerExtraRenderInfo;
import com.bytedance.android.livesdkapi.model.PlayerMainApplyConfig;
import com.bytedance.android.livesdkapi.model.PlayerMainRenderLayoutConfig;
import java.util.Map;

/* loaded from: classes16.dex */
public interface ILivePlayerExtraRenderController {

    public interface EventHub {
        MutableLiveData<Boolean> LIZ();

        MutableLiveData<Boolean> LIZIZ();

        C907040ZbP LIZJ();

        MutableLiveData<Integer> LIZLLL();

        MutableLiveData<Boolean> LJ();

        MutableLiveData<Integer> getExtraViewBottom();
    }

    void LIZ();

    PlayerExtraRenderInfo LIZIZ();

    View LIZJ();

    EventHub LIZLLL();

    void LJ(PlayerMainRenderLayoutConfig playerMainRenderLayoutConfig, C0ZQ9 c0zq9);

    View LJFF(Context context, C1926707Zu c1926707Zu);

    void LJI(boolean z);

    PlayerMainApplyConfig LJII(PlayerMainRenderLayoutConfig playerMainRenderLayoutConfig);

    void LJIIIIZZ();

    int LJIIIZ();

    void LJIIJ(View view);

    void LJIIJJI();

    void LJIIL();

    void LJIILIIL();

    void LJIILJJIL(C903570ZQa c903570ZQa);

    void LJIILL(PlayerExtraRenderInfo playerExtraRenderInfo);

    void LJIILLIIL(C0ZOB c0zob);

    void LJIIZILJ(Map<String, String> map);

    String LJIJ();

    void LJIJI(C903580ZQb c903580ZQb);

    boolean LJIJJ();

    int LJIJJLI();

    boolean LJIL();

    void LJJ(String str, boolean z);

    C905480ZXj LJJI();

    void LJJIFFI();

    boolean isEnable();

    boolean isGameRoom();
}
