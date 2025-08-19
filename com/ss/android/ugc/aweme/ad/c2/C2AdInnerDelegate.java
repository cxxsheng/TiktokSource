package com.ss.android.ugc.aweme.ad.c2;

import X.AbstractC1572370quW;
import X.C0YSZ;
import X.C1074950dyE;
import X.C1554520qRj;
import X.C1572360quV;
import X.C1572380quX;
import X.C21400218iD;
import X.InterfaceC1072330du0;
import X.InterfaceC1572410qua;
import Y.ACListenerS6S0300000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class C2AdInnerDelegate implements InterfaceC1072330du0 {
    public C1572360quV LIZ;
    public C1572380quX LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(60));

    @Override // X.InterfaceC1072330du0
    public final void LIZ(C1074950dyE dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
    }

    @Override // X.InterfaceC1072330du0
    public final void LIZJ(C1074950dyE dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        if (!CommonAdDataBaseUtils.LJJLIIIJ(dataProvider.getAweme())) {
            View viewLJI = dataProvider.LJI();
            if (viewLJI != null) {
                viewLJI.setVisibility(8);
            }
            View viewLJII = dataProvider.LJII();
            if (viewLJII != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJII, new ACListenerS6S0300000_4(viewLJII, this, dataProvider, 16));
            }
            View viewLJ = dataProvider.LJ();
            if (viewLJ != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJ, new ACListenerS6S0300000_4(viewLJ, this, dataProvider, 17));
                return;
            }
            return;
        }
        View viewLJI2 = dataProvider.LJI();
        if (viewLJI2 == null) {
            return;
        }
        viewLJI2.setVisibility(0);
    }

    @Override // X.InterfaceC1072330du0
    public final void LIZIZ(C1074950dyE dataProvider) {
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Aweme aweme = dataProvider.getAweme();
        if (aweme == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap<String, String> mobParams = aweme.getMobParams();
        if (mobParams == null || (comparable = mobParams.get("ad_rank")) == null) {
            comparable = 0;
        }
        linkedHashMap.put("ad_rank", comparable);
        HashMap<String, String> mobParams2 = aweme.getMobParams();
        if (mobParams2 == null || (comparable2 = mobParams2.get("from_cid")) == null) {
            comparable2 = 0;
        }
        linkedHashMap.put("from_cid", comparable2);
        HashMap<String, String> mobParams3 = aweme.getMobParams();
        if (mobParams3 == null || (comparable3 = mobParams3.get("voice_type")) == null) {
            comparable3 = 0;
        }
        linkedHashMap.put("voice_type", comparable3);
        if (dataProvider.LJFF() == 0) {
            C0YSZ.LIZ(aweme, "othershow", "", linkedHashMap);
        } else {
            C0YSZ.LIZ(aweme, "show", "", linkedHashMap);
        }
        C1572360quV c1572360quV = this.LIZ;
        if (c1572360quV != null && c1572360quV.LIZJ) {
            c1572360quV.LIZIZ = System.currentTimeMillis();
            c1572360quV.LJIIIIZZ(aweme);
        }
        C1572380quX c1572380quX = this.LIZIZ;
        if (c1572380quX != null && c1572380quX.LIZJ) {
            c1572380quX.LIZIZ = System.currentTimeMillis();
            c1572380quX.LJIIIIZZ(aweme);
        }
    }

    @Override // X.InterfaceC1072330du0
    public final void LIZLLL(final C1074950dyE dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Aweme aweme = dataProvider.getAweme();
        if (aweme != null && aweme.isAd()) {
            ((AbstractC1572370quW) this.LIZJ.getValue()).LIZ(dataProvider.LIZLLL(), aweme, null);
            ViewGroup viewGroupLIZ = dataProvider.LIZ();
            if (viewGroupLIZ != null) {
                viewGroupLIZ.setVisibility(8);
            }
            ViewGroup viewGroupLIZIZ = dataProvider.LIZIZ();
            if (viewGroupLIZIZ != null) {
                viewGroupLIZIZ.setVisibility(8);
            }
            ViewGroup viewGroupLIZJ = dataProvider.LIZJ();
            if (viewGroupLIZJ != null) {
                viewGroupLIZJ.setVisibility(8);
            }
            JSONObject jSONObjectLJI = CommonAdUtilsKt.LJI(aweme, "3345");
            if (jSONObjectLJI != null) {
                InterfaceC1572410qua interfaceC1572410qua = new InterfaceC1572410qua() { // from class: X.08QY
                    @Override // X.InterfaceC1572410qua
                    public final int getImageIndex() {
                        return dataProvider.getImageIndex();
                    }
                };
                JSONObject jSONObjectOptJSONObject = jSONObjectLJI.optJSONObject("extra_config");
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("position_type");
                    if (iOptInt != 1) {
                        if (iOptInt != 2) {
                            if (iOptInt == 3) {
                                if (this.LIZ == null) {
                                    this.LIZ = new C1572360quV(false);
                                }
                                C1572360quV c1572360quV = this.LIZ;
                                if (c1572360quV != null) {
                                    c1572360quV.LIZ(dataProvider.LIZJ(), dataProvider.getAweme(), null);
                                }
                                C1572360quV c1572360quV2 = this.LIZ;
                                if (c1572360quV2 != null) {
                                    c1572360quV2.LIZLLL = interfaceC1572410qua;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (this.LIZ == null) {
                            this.LIZ = new C1572360quV(true);
                        }
                        C1572360quV c1572360quV3 = this.LIZ;
                        if (c1572360quV3 != null) {
                            c1572360quV3.LIZ(dataProvider.LIZIZ(), dataProvider.getAweme(), null);
                        }
                        C1572360quV c1572360quV4 = this.LIZ;
                        if (c1572360quV4 == null) {
                            return;
                        }
                        c1572360quV4.LIZLLL = interfaceC1572410qua;
                        return;
                    }
                    if (this.LIZIZ == null) {
                        this.LIZIZ = new C1572380quX();
                    }
                    C1572380quX c1572380quX = this.LIZIZ;
                    if (c1572380quX != null) {
                        c1572380quX.LIZ(dataProvider.LIZ(), dataProvider.getAweme(), null);
                    }
                    C1572380quX c1572380quX2 = this.LIZIZ;
                    if (c1572380quX2 == null) {
                        return;
                    }
                    c1572380quX2.LIZLLL = interfaceC1572410qua;
                }
            }
        }
    }

    public static void LJ(Context context, Aweme aweme, String refer) {
        AdRouterTaskFactoryServiceImpl adRouterTaskFactoryServiceImpl = (AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL();
        C1554520qRj c1554520qRjLJIIIIZZ = adRouterTaskFactoryServiceImpl.LJIIIIZZ(aweme, "draw_ad");
        c1554520qRjLJIIIIZZ.LIZIZ.LJIILJJIL = true;
        adRouterTaskFactoryServiceImpl.LJ(c1554520qRjLJIIIIZZ, context).execute();
        Intrinsics.checkNotNullParameter(refer, "refer");
        C0YSZ.LIZ(aweme, "realtime_click", refer, null);
    }
}
