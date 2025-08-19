package com.ss.android.ugc.aweme.o.oplayer.config;

import X.C1682610tmK;
import X.C1682790tmc;
import X.C1683120tn9;
import X.C1683850toK;
import X.C1683860toL;
import X.C1683890toO;
import X.C1683920toR;
import X.C1683940toT;
import X.C1683950toU;
import X.C1683960toV;
import X.C1683980toX;
import X.C1689520txT;
import X.C1689580txZ;
import X.C1690690tzM;
import X.C2293108ru;
import X.C909210Zeu;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DClientConfig {
    public static final /* synthetic */ int LJJ = 0;
    public final DPlayerScene LIZ;
    public String LIZIZ;
    public final Map<Class<? extends QUIModule>, List<QUIModule>> LIZJ;
    public final Map<Class<? extends QUIModule>, List<QIPresenter>> LIZLLL;
    public int LJ;
    public ViewGroup.LayoutParams LJFF;
    public Integer LJI;
    public Function2<? super Context, ? super ViewGroup, ? extends View> LJII;
    public ISimPlayer LJIIIIZZ;
    public RenderType LJIIIZ;
    public final C1682790tmc LJIIJ;
    public C1683980toX LJIIJJI;
    public C2293108ru LJIIL;
    public C1683920toR LJIILIIL;
    public C1683860toL LJIILJJIL;
    public C1683940toT LJIILL;
    public C1683890toO LJIILLIIL;
    public C909210Zeu LJIIZILJ;
    public C1683950toU LJIJ;
    public C1683960toV LJIJI;
    public C1689520txT LJIJJ;
    public final C1689580txZ LJIJJLI;
    public C1683850toK LJIL;

    public final ISimPlayer LIZ() {
        if (this.LJIIIIZZ == null) {
            C1690690tzM.LIZJ().getClass();
            this.LJIIIIZZ = DPlayerFeedUtilsKt.LJI();
        }
        ISimPlayer iSimPlayer = this.LJIIIIZZ;
        Intrinsics.checkNotNull(iSimPlayer);
        return iSimPlayer;
    }

    public static final class BuilderDSL {
        public final DClientConfig LIZ;
        public Function2<? super C1689520txT, ? super DClientConfig, Unit> LIZIZ;

        public final DClientConfig LIZJ() {
            Function2<? super C1689520txT, ? super DClientConfig, Unit> function2 = this.LIZIZ;
            if (function2 != null) {
                DClientConfig dClientConfig = this.LIZ;
                C1689520txT c1689520txT = new C1689520txT();
                function2.invoke(c1689520txT, this.LIZ);
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(c1689520txT.LIZIZ, "_", null, null, 0, null, AFLambdaS391S0000000_33.get$arr$(203), 30, null);
                Intrinsics.checkNotNullParameter(strJoinToString$default, "<set-?>");
                c1689520txT.LIZJ = strJoinToString$default;
                dClientConfig.LJIJJ = c1689520txT;
            }
            return this.LIZ;
        }

        public final void LJII(Function2<? super C1689520txT, ? super DClientConfig, Unit> providerConfig) {
            Intrinsics.checkNotNullParameter(providerConfig, "providerConfig");
            this.LIZIZ = providerConfig;
        }

        public BuilderDSL(DPlayerScene scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            this.LIZ = new DClientConfig(scene);
        }

        public final void LJ(Function1 coverParams) {
            Intrinsics.checkNotNullParameter(coverParams, "coverParams");
            coverParams.invoke(this.LIZ.LJIILL);
        }

        public final void LJI(Function1<? super C1689580txZ, Unit> innerDefaultConfig) {
            Intrinsics.checkNotNullParameter(innerDefaultConfig, "innerDefaultConfig");
            innerDefaultConfig.invoke(this.LIZ.LJIJJLI);
        }

        public final void LJIIIIZZ(Function1 renderParams) {
            Intrinsics.checkNotNullParameter(renderParams, "renderParams");
            renderParams.invoke(this.LIZ.LJIILJJIL);
        }

        public final void LIZLLL(Function1 clientExperiments) {
            Intrinsics.checkNotNullParameter(clientExperiments, "clientExperiments");
            DClientConfig dClientConfig = this.LIZ;
            C1683850toK c1683850toK = new C1683850toK();
            clientExperiments.invoke(c1683850toK);
            dClientConfig.LJIL = c1683850toK;
        }

        public final void LIZ(Function1<? super C1682610tmK, Unit> addPresenter) {
            Intrinsics.checkNotNullParameter(addPresenter, "addPresenter");
            C1682610tmK c1682610tmK = new C1682610tmK();
            addPresenter.invoke(c1682610tmK);
            QIPresenter qIPresenter = c1682610tmK.LIZIZ;
            if (qIPresenter != null) {
                List list = (List) ((LinkedHashMap) this.LIZ.LIZLLL).get(c1682610tmK.LIZ);
                if (list == null) {
                    this.LIZ.LIZLLL.put(c1682610tmK.LIZ, CollectionsKt__CollectionsKt.mutableListOf(qIPresenter));
                } else {
                    list.add(qIPresenter);
                }
            }
        }

        public final void LIZIZ(Function1<? super C1683120tn9, Unit> addSubModule) {
            Intrinsics.checkNotNullParameter(addSubModule, "addSubModule");
            C1683120tn9 c1683120tn9 = new C1683120tn9();
            addSubModule.invoke(c1683120tn9);
            QUIModule qUIModule = c1683120tn9.LIZIZ;
            if (qUIModule != null) {
                List list = (List) ((LinkedHashMap) this.LIZ.LIZJ).get(c1683120tn9.LIZ);
                if (list == null) {
                    this.LIZ.LIZJ.put(c1683120tn9.LIZ, CollectionsKt__CollectionsKt.mutableListOf(qUIModule));
                } else {
                    list.add(qUIModule);
                }
            }
        }

        public final void LJFF(Function1<? super C1682790tmc, Unit> generalConfig) {
            Intrinsics.checkNotNullParameter(generalConfig, "generalConfig");
            C1682790tmc c1682790tmc = this.LIZ.LJIIJ;
            generalConfig.invoke(c1682790tmc);
            if (StringExtKt.isNotNullOrEmpty(c1682790tmc.LIZ)) {
                DClientConfig dClientConfig = this.LIZ;
                String str = c1682790tmc.LIZ;
                dClientConfig.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
            }
            int i = c1682790tmc.LIZIZ;
            if (i != -1) {
                this.LIZ.LJ = i;
            }
            ViewGroup.LayoutParams layoutParams = c1682790tmc.LIZJ;
            if (layoutParams != null) {
                this.LIZ.LJFF = layoutParams;
            }
            Integer num = c1682790tmc.LIZLLL;
            if (num != null) {
                int iIntValue = num.intValue();
                this.LIZ.LJI = Integer.valueOf(iIntValue);
            }
            Function2<? super Context, ? super ViewGroup, ? extends View> function2 = c1682790tmc.LJ;
            if (function2 != null) {
                this.LIZ.LJII = function2;
            }
            ISimPlayer iSimPlayer = c1682790tmc.LJFF;
            if (iSimPlayer != null) {
                DClientConfig dClientConfig2 = this.LIZ;
                dClientConfig2.getClass();
                dClientConfig2.LJIIIIZZ = iSimPlayer;
            }
            RenderType renderType = c1682790tmc.LJI;
            if (renderType != null) {
                DClientConfig dClientConfig3 = this.LIZ;
                dClientConfig3.getClass();
                dClientConfig3.LJIIIZ = renderType;
            }
        }
    }

    public final String LIZIZ() {
        String str;
        String str2;
        C1689520txT c1689520txT = this.LJIJJ;
        if (c1689520txT != null && (str = c1689520txT.LIZJ) != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ability: ");
            String str3 = "";
            sb.append("");
            sb.append(" , provider: ");
            C1689520txT c1689520txT2 = this.LJIJJ;
            if (c1689520txT2 != null && (str2 = c1689520txT2.LIZJ) != null) {
                str3 = str2;
            }
            sb.append(str3);
            return StringBuilderCache.release(sb);
        }
        return "client_config_default";
    }

    public final void LIZJ() {
        ((LinkedHashMap) this.LIZJ).clear();
        ((LinkedHashMap) this.LIZLLL).clear();
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIJI = null;
        this.LJIILLIIL = null;
        this.LJIJ = null;
        this.LJIIZILJ = null;
        this.LJIJJ = null;
        this.LJIL = null;
        C1682790tmc c1682790tmc = this.LJIIJ;
        c1682790tmc.LIZIZ = -1;
        c1682790tmc.LIZJ = null;
        c1682790tmc.LIZLLL = null;
        c1682790tmc.LJ = null;
        c1682790tmc.LJFF = null;
        c1682790tmc.LJI = null;
        c1682790tmc.LJII = null;
        c1682790tmc.LJIIIIZZ = null;
        c1682790tmc.LJIIIZ = "";
    }

    public DClientConfig(DPlayerScene dPlayerScene) {
        this.LIZ = dPlayerScene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dPlayerScene.getValue());
        sb.append('_');
        sb.append(System.identityHashCode(this));
        StringBuilderCache.release(sb);
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = -1;
        this.LJIIIZ = RenderType.FIT_INSIDE;
        this.LJIIJ = new C1682790tmc();
        this.LJIILJJIL = new C1683860toL();
        this.LJIILL = new C1683940toT();
        this.LJIJJLI = new C1689580txZ();
        this.LJIL = new C1683850toK();
    }
}
