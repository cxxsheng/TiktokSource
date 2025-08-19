package com.ss.android.ugc.aweme.ad_xplayer_impl.viewmodel;

import X.C12EX;
import X.C19718511ye;
import X.C19766412Ff;
import X.C19768312Fy;
import X.C678820QdB;
import X.C908180ZdF;
import X.InterfaceC1881260ywj;
import Y.ACallableS132S0200000_39;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerEvent;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdXPlayerViewModel extends ViewModel implements InterfaceC1881260ywj {
    public static final /* synthetic */ int k = 0;
    public final C908180ZdF<Boolean> a = new C908180ZdF<>();
    public final C908180ZdF<PlayerEvent> b = new C908180ZdF<>();
    public final C908180ZdF<PlayerEvent> c = new C908180ZdF<>();
    public final C908180ZdF<PlayerEvent> d = new C908180ZdF<>();
    public final C908180ZdF<String> e = new C908180ZdF<>();
    public final C908180ZdF<Integer> f = new C908180ZdF<>();
    public final C908180ZdF<Boolean> g = new C908180ZdF<>();
    public XGroundPlayer h;
    public final Lazy i;
    public long j;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        XGroundPlayer xGroundPlayer = this.h;
        if (xGroundPlayer != null) {
            C678820QdB.LIZIZ(xGroundPlayer.getView());
            Task.callInBackground(new ACallableS132S0200000_39(xGroundPlayer, this, 4));
        }
    }

    public AdXPlayerViewModel() {
        new C908180ZdF();
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(348));
    }

    @Override // X.InterfaceC1881260ywj
    public void onXPlayerEvent(PlayerEvent playerEvent) throws JSONException {
        long jOptLong;
        if (playerEvent != null) {
            int i = playerEvent.LIZ;
            if (i != 2) {
                if (i != 8) {
                    if (i != 11) {
                        if (i != 13) {
                            if (i != 15) {
                                if (i != 17) {
                                    switch (i) {
                                        case 286261249:
                                            this.e.setValue("RES_FULL");
                                            C19768312Fy.LJI("", "2007", C12EX.LJ(this.h));
                                            C19718511ye.onV1Event((C19766412Ff) this.i.getValue(), "draw_ad", "quota_full", "xplay", 0L);
                                            AdALogHelper.LIZJ("Fallback", "reason: RES_FULL");
                                            break;
                                        case 286261250:
                                            this.e.setValue("HIT_SHARK");
                                            C19768312Fy.LJI("", "2010", C12EX.LJ(this.h));
                                            AdALogHelper.LIZJ("Fallback", "reason: HIT_SHARK");
                                            break;
                                        case 286261251:
                                            this.f.setValue(286261251);
                                            break;
                                        case 286261253:
                                            this.g.setValue(Boolean.FALSE);
                                            break;
                                        case 286261254:
                                            this.f.setValue(286261254);
                                            break;
                                    }
                                    return;
                                }
                            } else {
                                this.b.setValue(playerEvent);
                                return;
                            }
                        } else {
                            JSONObject jSONObject = playerEvent.LIZIZ;
                            int iOptInt = 0;
                            if (jSONObject != null) {
                                iOptInt = jSONObject.optInt("blockCount", 0);
                            }
                            JSONObject jSONObject2 = playerEvent.LIZIZ;
                            if (jSONObject2 != null) {
                                jOptLong = jSONObject2.optLong("blockStatisticDuration", 0L);
                            } else {
                                jOptLong = 0;
                            }
                            long j = this.j + jOptLong;
                            this.j = j;
                            if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                                return;
                            }
                            if (iOptInt >= 3) {
                                this.d.setValue(playerEvent);
                            }
                            this.j = 0L;
                            return;
                        }
                    }
                    this.c.setValue(playerEvent);
                    if (playerEvent.LIZ != 11) {
                        return;
                    }
                    C19768312Fy.LJIIIZ();
                    return;
                }
                this.a.setValue(Boolean.TRUE);
                return;
            }
            this.g.setValue(Boolean.TRUE);
        }
    }
}
