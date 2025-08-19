package com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.ui;

import X.C1654280t2d;
import X.C1679160tgl;
import X.C1679190tgo;
import X.InterfaceC1659530tB6;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.innerflow.fullproduct.IECInflowFullProductCard;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.util.FullProductFlowConstant;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class FullProductFlowCardViewHolder extends C1654280t2d {
    public IECInflowFullProductCard b;
    public C1679160tgl c;
    public Function1<? super Boolean, Unit> d;
    public int e;

    @Override // X.InterfaceC1653590t1W
    public final void unBind() {
        C1679160tgl c1679160tgl;
        FullProductFlowPanel fullProductFlowPanelSV;
        Function1<? super Boolean, Unit> function1 = this.d;
        if (function1 != null && (c1679160tgl = this.c) != null && (fullProductFlowPanelSV = c1679160tgl.SV()) != null) {
            ((ArrayList) fullProductFlowPanelSV.G3).remove(function1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullProductFlowCardViewHolder(ViewGroup itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.InterfaceC1653590t1W
    public final void LIZIZ(InterfaceC1659530tB6 context) {
        IECInflowFullProductCard iECInflowFullProductCard;
        Intrinsics.checkNotNullParameter(context, "context");
        IECInflowFullProductCard iECInflowFullProductCard2 = this.b;
        if (iECInflowFullProductCard2 != null) {
            iECInflowFullProductCard2.productCardUnSelected();
        }
        int i = this.e;
        if (i == 0) {
            IECInflowFullProductCard iECInflowFullProductCard3 = this.b;
            if (iECInflowFullProductCard3 != null) {
                Lazy lazy = FullProductFlowConstant.LIZ;
                iECInflowFullProductCard3.setProductCardHeightAndStatus(FullProductFlowConstant.LIZIZ(context.getActivityP()), true);
                return;
            }
            return;
        }
        if (i != 1 || (iECInflowFullProductCard = this.b) == null) {
            return;
        }
        Lazy lazy2 = FullProductFlowConstant.LIZ;
        iECInflowFullProductCard.setProductCardHeightAndStatus(FullProductFlowConstant.LIZ(context.getActivityP()), true);
    }

    @Override // X.InterfaceC1653590t1W
    public final void LIZ(InterfaceC1659530tB6 context) throws Resources.NotFoundException {
        boolean z;
        FullProductFlowPanel fullProductFlowPanelSV;
        Intrinsics.checkNotNullParameter(context, "context");
        IECInflowFullProductCard iECInflowFullProductCard = this.b;
        if (iECInflowFullProductCard != null) {
            iECInflowFullProductCard.productCardSelected();
        }
        if (this.e == 0) {
            IECInflowFullProductCard iECInflowFullProductCard2 = this.b;
            if (iECInflowFullProductCard2 != null) {
                Lazy lazy = FullProductFlowConstant.LIZ;
                int iLIZ = FullProductFlowConstant.LIZ(context.getActivityP());
                C1679160tgl c1679160tgl = this.c;
                if (c1679160tgl != null && (fullProductFlowPanelSV = c1679160tgl.SV()) != null) {
                    z = fullProductFlowPanelSV.C3;
                } else {
                    z = false;
                }
                iECInflowFullProductCard2.setProductCardHeightAndStatus(iLIZ, z);
            }
            IECInflowFullProductCard iECInflowFullProductCard3 = this.b;
            if (iECInflowFullProductCard3 != null) {
                iECInflowFullProductCard3.setCardTranslationY(0);
                return;
            }
            return;
        }
        IECInflowFullProductCard iECInflowFullProductCard4 = this.b;
        if (iECInflowFullProductCard4 != null) {
            Lazy lazy2 = FullProductFlowConstant.LIZ;
            iECInflowFullProductCard4.setProductCardHeightAndStatus(FullProductFlowConstant.LIZIZ(context.getActivityP()), true);
        }
        IECInflowFullProductCard iECInflowFullProductCard5 = this.b;
        if (iECInflowFullProductCard5 == null) {
            return;
        }
        iECInflowFullProductCard5.setCardTranslationY(22);
    }

    @Override // X.InterfaceC1653590t1W
    public final void LIZJ(InterfaceC1659530tB6 feedContext, Aweme aweme, VideoItemParams itemParams) throws Resources.NotFoundException {
        IECInflowFullProductCard iECInflowFullProductCard;
        Object parent;
        C1679160tgl c1679160tgl;
        int iHashCode;
        int iLIZIZ;
        String strOptString;
        String strOptString2;
        Fragment fragment;
        C1679160tgl c1679160tgl2;
        FullProductFlowPanel fullProductFlowPanelSV;
        FullProductFlowPanel fullProductFlowPanelSV2;
        FullProductFlowPanel fullProductFlowPanelSV3;
        JSONObject jsonObject;
        JSONObject jsonObject2;
        FullProductFlowPanel fullProductFlowPanelSV4;
        View view;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        ViewGroup productCard;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(itemParams, "itemParams");
        ViewParent viewParent = this.a;
        View view2 = null;
        if (viewParent instanceof IECInflowFullProductCard) {
            iECInflowFullProductCard = (IECInflowFullProductCard) viewParent;
        } else {
            iECInflowFullProductCard = null;
        }
        this.b = iECInflowFullProductCard;
        if (iECInflowFullProductCard != null && (productCard = iECInflowFullProductCard.getProductCard()) != null) {
            parent = productCard.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFEDEDED");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ful4.ui.ful12", "gpar4bacol", "java/lang/Exception", ProfileManager.VERSION);
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
            }
            view.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
        Fragment fragmentP = feedContext.getFragmentP();
        if (fragmentP instanceof C1679160tgl) {
            c1679160tgl = (C1679160tgl) fragmentP;
        } else {
            c1679160tgl = null;
        }
        this.c = c1679160tgl;
        if (c1679160tgl != null && (fullProductFlowPanelSV4 = c1679160tgl.SV()) != null) {
            fullProductFlowPanelSV4.LLLZZ();
        }
        this.e = itemParams.LJIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind: ");
        sb.append(itemParams.LJIJ());
        sb.append(" —— ");
        IECInflowFullProductCard iECInflowFullProductCard2 = this.b;
        boolean z = false;
        if (iECInflowFullProductCard2 != null) {
            iHashCode = iECInflowFullProductCard2.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        StringBuilderCache.release(sb);
        boolean z2 = true;
        if (this.e == 1) {
            Lazy lazy = FullProductFlowConstant.LIZ;
            iLIZIZ = FullProductFlowConstant.LIZ(feedContext.getActivityP());
        } else {
            Lazy lazy2 = FullProductFlowConstant.LIZ;
            iLIZIZ = FullProductFlowConstant.LIZIZ(feedContext.getActivityP());
        }
        String str = aweme.eComVideoProduct;
        if (str != null && (jsonObject2 = JsonUtilKt.toJsonObject(str)) != null) {
            strOptString = jsonObject2.optString("InnerFlowProduct");
        } else {
            strOptString = null;
        }
        String str2 = aweme.eComVideoProduct;
        if (str2 != null && (jsonObject = JsonUtilKt.toJsonObject(str2)) != null) {
            strOptString2 = jsonObject.optString("OldInnerFlowProduct");
        } else {
            strOptString2 = null;
        }
        C1679160tgl c1679160tgl3 = this.c;
        if (c1679160tgl3 != null) {
            fragment = c1679160tgl3.D;
        } else {
            fragment = null;
        }
        if (strOptString != null && strOptString2 != null && c1679160tgl3 != null && fragment != null) {
            IECInflowFullProductCard iECInflowFullProductCard3 = this.b;
            if (iECInflowFullProductCard3 != null) {
                int iLJIJ = itemParams.LJIJ();
                C1679160tgl c1679160tgl4 = this.c;
                Intrinsics.checkNotNull(c1679160tgl4);
                iECInflowFullProductCard3.bindProductCardData(iLJIJ, fragment, c1679160tgl4, strOptString, strOptString2, new LinkedHashMap());
            }
            IECInflowFullProductCard iECInflowFullProductCard4 = this.b;
            if (iECInflowFullProductCard4 != null) {
                C1679160tgl c1679160tgl5 = this.c;
                if (c1679160tgl5 != null && (fullProductFlowPanelSV3 = c1679160tgl5.SV()) != null) {
                    view2 = fullProductFlowPanelSV3.o3;
                }
                iECInflowFullProductCard4.setCartView(view2);
            }
            if (itemParams.LJIJ() == 0) {
                C1679160tgl c1679160tgl6 = this.c;
                Intrinsics.checkNotNull(c1679160tgl6);
                C1679190tgo c1679190tgo = (C1679190tgo) ViewModelProviders.of(c1679160tgl6).get(C1679190tgo.class);
                if (c1679190tgo.c) {
                    c1679190tgo.c = false;
                    c1679190tgo.b.postValue(Boolean.TRUE);
                }
            }
        }
        if (itemParams.LJIJ() <= 0) {
            C1679160tgl c1679160tgl7 = this.c;
            if (c1679160tgl7 != null && (fullProductFlowPanelSV2 = c1679160tgl7.SV()) != null) {
                z = fullProductFlowPanelSV2.C3;
            }
            z2 = z;
        }
        IECInflowFullProductCard iECInflowFullProductCard5 = this.b;
        if (iECInflowFullProductCard5 != null) {
            iECInflowFullProductCard5.setProductCardHeightAndStatus(iLIZIZ, z2);
        }
        if (itemParams.LJIJ() == 0 && (c1679160tgl2 = this.c) != null && (fullProductFlowPanelSV = c1679160tgl2.SV()) != null && itemParams.LJIJ() == 0) {
            ALambdaS506S0200000_33 aLambdaS506S0200000_33 = new ALambdaS506S0200000_33(this, feedContext, 12);
            this.d = aLambdaS506S0200000_33;
            ((ArrayList) fullProductFlowPanelSV.G3).add(aLambdaS506S0200000_33);
        }
    }
}
