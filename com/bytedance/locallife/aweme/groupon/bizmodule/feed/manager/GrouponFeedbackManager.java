package com.bytedance.locallife.aweme.groupon.bizmodule.feed.manager;

import X.C507000Jnj;
import X.C976610bPc;
import X.C982680bZP;
import X.C982910bZm;
import X.C983130ba8;
import X.C985910bec;
import X.C994020brh;
import X.RunnableC994080brn;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.viewmodel.NearbyC2BridgeViewModel;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponFeedbackManager {
    public final C985910bec LIZ;
    public final Fragment LIZIZ;
    public final LifecycleOwner LIZJ;
    public NearbyC2BridgeViewModel LIZLLL;
    public final HashMap<String, C994020brh> LJ;
    public final HashMap<String, C994020brh> LJFF;
    public final Stack<C994020brh> LJI;
    public final TransmitHandler LJII;
    public final long LJIIIIZZ;
    public final int LJIIIZ;
    public C976610bPc LJIIJ;
    public final Lazy LJIIJJI;

    public final void LIZJ() {
        MutableLiveData<C982910bZm> mutableLiveData;
        MutableLiveData<Pair<Integer, Integer>> mutableLiveData2;
        this.LIZLLL = C982680bZP.LIZ(this.LIZIZ, this.LIZ.LIZ.getPageType());
        ((C983130ba8) this.LJIIJJI.getValue()).h.observe(this.LIZ.LJI, new C507000Jnj(new ALambdaS907S0100000_23(this, 47)));
        C983130ba8 c983130ba8 = (C983130ba8) this.LIZ.LIZ.LIZJ(C983130ba8.class);
        if (c983130ba8 != null && (mutableLiveData2 = c983130ba8.f) != null) {
            mutableLiveData2.observe(this.LIZIZ, new C507000Jnj(new ALambdaS907S0100000_23(this, 48)));
        }
        NearbyC2BridgeViewModel nearbyC2BridgeViewModel = this.LIZLLL;
        if (nearbyC2BridgeViewModel != null && (mutableLiveData = nearbyC2BridgeViewModel.g) != null) {
            mutableLiveData.observe(this.LIZJ, new C507000Jnj(new ALambdaS907S0100000_23(this, 49)));
        }
    }

    public final void LIZIZ(NearbyC2CardData nearbyC2CardData) {
        String uniqueId;
        if (nearbyC2CardData != null && (uniqueId = nearbyC2CardData.getUniqueId()) != null && uniqueId.length() != 0 && this.LJ.containsKey(uniqueId)) {
            C994020brh c994020brh = this.LJ.get(uniqueId);
            this.LJ.remove(uniqueId);
            if (c994020brh != null) {
                c994020brh.LIZ(false);
                this.LJFF.put(uniqueId, c994020brh);
            }
        }
    }

    public GrouponFeedbackManager(C985910bec context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = context.LJFF;
        this.LIZJ = context.LJI;
        this.LJ = new HashMap<>();
        this.LJFF = new HashMap<>();
        this.LJI = new Stack<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GrouponFeedbackManager_<init>_mainHandler");
        this.LJII = transmitHandler;
        this.LJIIIIZZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.LJIIIZ = 2;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 44));
    }

    public static void LIZ(GrouponFeedbackManager grouponFeedbackManager) {
        for (Map.Entry<String, C994020brh> entry : grouponFeedbackManager.LJ.entrySet()) {
            entry.getValue().LIZ(true);
            String id = entry.getKey();
            Intrinsics.checkNotNullParameter(id, "id");
            grouponFeedbackManager.LJII.postDelayed(new RunnableC994080brn(grouponFeedbackManager, id), grouponFeedbackManager.LJIIIIZZ);
        }
        grouponFeedbackManager.LJFF.putAll(grouponFeedbackManager.LJ);
        grouponFeedbackManager.LJ.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0395 A[PHI: r2
      0x0395: PHI (r2v8 com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard) = 
      (r2v10 com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard)
      (r2v10 com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard)
      (r2v11 com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard)
     binds: [B:192:0x0319, B:194:0x031f, B:231:0x0394] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData r21, android.view.ViewGroup r22, boolean r23, int r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1107
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.feed.manager.GrouponFeedbackManager.LIZLLL(com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData, android.view.ViewGroup, boolean, int):void");
    }
}
