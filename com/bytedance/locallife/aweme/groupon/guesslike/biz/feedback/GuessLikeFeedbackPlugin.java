package com.bytedance.locallife.aweme.groupon.guesslike.biz.feedback;

import X.AbstractC991100bmz;
import X.C507260Jo9;
import X.C976610bPc;
import X.C991430bnW;
import X.C994030bri;
import X.C995960bup;
import X.RunnableC994090bro;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Stack;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikeFeedbackPlugin extends AbstractC991100bmz {
    public final HashMap<String, C994030bri> LIZJ;
    public final HashMap<String, C994030bri> LIZLLL;
    public final Stack<C994030bri> LJ;
    public final TransmitHandler LJFF;
    public final long LJI;
    public final int LJII;
    public C976610bPc LJIIIIZZ;

    @Override // X.AbstractC991100bmz, X.InterfaceC991220bnB
    public final void onInit() {
        MutableLiveData<C976610bPc> mutableLiveData;
        MutableLiveData<C976610bPc> mutableLiveData2;
        C976610bPc value;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<String> mutableLiveData4;
        C995960bup c995960bup = this.LIZ.f;
        if (c995960bup != null && (mutableLiveData4 = c995960bup.d) != null) {
            mutableLiveData4.observe(this.LIZIZ, new C507260Jo9(new ALambdaS907S0100000_23(this, 157)));
        }
        C995960bup c995960bup2 = this.LIZ.f;
        if (c995960bup2 != null && (mutableLiveData3 = c995960bup2.e) != null) {
            mutableLiveData3.observe(this.LIZIZ, new C507260Jo9(new ALambdaS907S0100000_23(this, 158)));
        }
        C995960bup c995960bup3 = this.LIZ.f;
        if (c995960bup3 != null && (mutableLiveData2 = c995960bup3.f) != null && (value = mutableLiveData2.getValue()) != null) {
            this.LJIIIIZZ = value;
        }
        C995960bup c995960bup4 = this.LIZ.f;
        if (c995960bup4 != null && (mutableLiveData = c995960bup4.f) != null) {
            mutableLiveData.observe(this.LIZIZ, new C507260Jo9(new ALambdaS907S0100000_23(this, 159)));
        }
    }

    public static void LJ(GuessLikeFeedbackPlugin guessLikeFeedbackPlugin) {
        HashSet<String> hashSet;
        for (Map.Entry<String, C994030bri> entry : guessLikeFeedbackPlugin.LIZJ.entrySet()) {
            entry.getValue().LIZ(true);
            String id = entry.getKey();
            Intrinsics.checkNotNullParameter(id, "id");
            guessLikeFeedbackPlugin.LJFF.postDelayed(new RunnableC994090bro(guessLikeFeedbackPlugin, id), guessLikeFeedbackPlugin.LJI);
        }
        guessLikeFeedbackPlugin.LIZLLL.putAll(guessLikeFeedbackPlugin.LIZJ);
        guessLikeFeedbackPlugin.LIZJ.clear();
        C995960bup c995960bup = guessLikeFeedbackPlugin.LIZ.f;
        if (c995960bup != null && (hashSet = c995960bup.g) != null) {
            hashSet.clear();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikeFeedbackPlugin(GuessLikeRecyclerView recyclerView, C991430bnW guessLikeContext) {
        super(guessLikeContext);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        this.LIZJ = new HashMap<>();
        this.LIZLLL = new HashMap<>();
        this.LJ = new Stack<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GuessLikeFeedbackPlugin_<init>_mainHandler");
        this.LJFF = transmitHandler;
        this.LJI = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.LJII = 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0222 A[LOOP:2: B:143:0x021c->B:145:0x0222, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0137  */
    @Override // X.AbstractC991100bmz, X.InterfaceC991220bnB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(X.C992170boi r20, android.view.ViewGroup r21, boolean r22, int r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 981
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.biz.feedback.GuessLikeFeedbackPlugin.LIZJ(X.0boi, android.view.ViewGroup, boolean, int):boolean");
    }
}
