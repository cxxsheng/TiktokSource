package kotlin.jvm.internal;

import X.C1005530cAG;
import X.C1023310ccw;
import X.C1023900cdt;
import X.C20741315zE;
import X.C2401111IsM;
import X.C976390bPG;
import X.C979750bUg;
import X.C980180bVN;
import X.C989900bl3;
import X.C993790brK;
import X.C993910brW;
import X.InterfaceC1006670cC6;
import X.InterfaceC1020390cYE;
import X.InterfaceC994440bsN;
import X.InterfaceC995530bu8;
import android.net.Uri;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.ui.NearbyC2DiamondBulletCard;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.LynxLoadMeta;
import com.lynx.tasm.LynxLoadMode;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingApi;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFeedPreloadManager;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.processor.FTFeedAwemeRepetitionProcessor;
import com.ss.android.ugc.aweme.homepage.api.constant.TabConstant$ShowBadgeResult;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.notmaintenance.bottomtab.NearbyDotManager;
import java.util.Set;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes17.dex */
public class ALambdaS49S0210000_23 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS49S0210000_23 aLambdaS49S0210000_23, Object obj) {
        String str;
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS49S0210000_23.z2) {
            C1023900cdt.LIZIZ(((FamiliarFeed) aLambdaS49S0210000_23.l0).getSource(), ((FamiliarFeed) aLambdaS49S0210000_23.l0).getAweme());
            Set<String> setLJJJJI = ((BaseFamiliarModel) aLambdaS49S0210000_23.l1).LJJJJI();
            Aweme aweme = ((FamiliarFeed) aLambdaS49S0210000_23.l0).getAweme();
            if (aweme != null) {
                str = aweme.aid;
            } else {
                str = null;
            }
            setLJJJJI.add(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS49S0210000_23 aLambdaS49S0210000_23, Object obj) {
        LynxLoadMode lynxLoadMode;
        Uri uri = (Uri) obj;
        Intrinsics.checkNotNullParameter(uri, "uri");
        ContextProviderFactory contextProviderFactory = ((NearbyC2DiamondBulletCard) aLambdaS49S0210000_23.l1).c;
        if (contextProviderFactory != null) {
            LynxLoadMeta.Builder builder = new LynxLoadMeta.Builder();
            boolean z = aLambdaS49S0210000_23.z2;
            builder.setUrl(uri.toString());
            if (z) {
                lynxLoadMode = LynxLoadMode.PRE_PAINTING_DRAW;
            } else {
                lynxLoadMode = LynxLoadMode.PRE_PAINTING;
            }
            builder.setLoadMode(lynxLoadMode);
            contextProviderFactory.registerHolder(LynxLoadMeta.Builder.class, builder);
        }
        NearbyC2DiamondBulletCard nearbyC2DiamondBulletCard = (NearbyC2DiamondBulletCard) aLambdaS49S0210000_23.l1;
        InterfaceC995530bu8<T> interfaceC995530bu8 = nearbyC2DiamondBulletCard.a;
        if (interfaceC995530bu8 != 0) {
            interfaceC995530bu8.LJFF(((C980180bVN) aLambdaS49S0210000_23.l0).LIZJ, uri, nearbyC2DiamondBulletCard.c, null, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS49S0210000_23 r4, java.lang.Object r5) {
        /*
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeed r5 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeed) r5
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils r0 = com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils.INSTANCE
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils.LJII(r5)
            r3 = 0
            if (r0 == 0) goto L49
            java.lang.Object r2 = r4.l1
            com.ss.android.ugc.aweme.feed.model.processor.FTFeedAwemeRepetitionProcessor r2 = (com.ss.android.ugc.aweme.feed.model.processor.FTFeedAwemeRepetitionProcessor) r2
            java.lang.Object r0 = r4.l0
            X.0ccw r0 = (X.C1023310ccw) r0
            java.util.List<java.lang.String> r1 = r0.LIZJ
            r2.getClass()
            if (r1 == 0) goto L32
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            if (r0 == 0) goto L50
            java.lang.String r0 = r0.getAid()
        L2c:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 != 0) goto L49
        L32:
            boolean r0 = r4.z2
            if (r0 == 0) goto L4e
            com.ss.android.ugc.aweme.familiar.repetition.FamiliarRepetitionFeedDeteriorationBeat r0 = com.ss.android.ugc.aweme.familiar.repetition.FamiliarRepetitionFeedDeteriorationBeat.LJ
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L4e
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.familiar.repetition.FamiliarRepetitionFeedDeteriorationBeat.LJFF
            java.lang.Object r0 = r0.getValue()
            X.1D5L r0 = (X.C1D5L) r0
            r0.trigger()
        L49:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            return r0
        L4e:
            r3 = 1
            goto L49
        L50:
            r0 = 0
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS49S0210000_23.invoke$3(kotlin.jvm.internal.ALambdaS49S0210000_23, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS49S0210000_23 aLambdaS49S0210000_23, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Continuation continuation = (Continuation) aLambdaS49S0210000_23.l0;
        Integer numValueOf = Integer.valueOf(iIntValue);
        Result.m1866constructorimpl(numValueOf);
        continuation.resumeWith(numValueOf);
        C1005530cAG c1005530cAG = TabConstant$ShowBadgeResult.Companion;
        Integer numValueOf2 = Integer.valueOf(iIntValue);
        c1005530cAG.getClass();
        if (C1005530cAG.LIZ(numValueOf2)) {
            QmiHandler.removeCallbacksAndMessages2(((NearbyDotManager) aLambdaS49S0210000_23.l1).LIZLLL, null);
            if (aLambdaS49S0210000_23.z2) {
                InterfaceC1006670cC6 interfaceC1006670cC6LLLLLILLIL = C2401111IsM.LIZIZ.LLLLLILLIL();
                NearbyDotManager nearbyDotManager = (NearbyDotManager) aLambdaS49S0210000_23.l1;
                interfaceC1006670cC6LLLLLILLIL.LJIIJJI(true, nearbyDotManager.LIZJ, nearbyDotManager.LIZIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS49S0210000_23 aLambdaS49S0210000_23, Object obj) {
        int i;
        String strDiamondTransParam;
        C993910brW build = (C993910brW) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LJI(NearbyFeedPreloadManager.B);
        build.LJJIIJ(NearbySettingApi.LIZIZ((NearbyPageType) aLambdaS49S0210000_23.l1));
        if (C20741315zE.LIZ((NearbyPageType) aLambdaS49S0210000_23.l1)) {
            i = 3;
        } else {
            i = 0;
        }
        build.LJIIJ(i);
        build.LJIJJLI(NearbyUtils.LIZIZ());
        build.LJII(true);
        build.LJJI(0);
        build.LJIJJ(NearbyFeedStyle.FULL.ordinal());
        build.LJIIL(((InterfaceC994440bsN) aLambdaS49S0210000_23.l0).LJ());
        build.LJIL(C979750bUg.LJI((NearbyPageType) aLambdaS49S0210000_23.l1));
        C976390bPG c976390bPG = NearbyPageConfig.Companion;
        NearbyPageType nearbyPageType = (NearbyPageType) aLambdaS49S0210000_23.l1;
        c976390bPG.getClass();
        NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType);
        String str = null;
        if (nearbyPageConfigLIZ != null) {
            strDiamondTransParam = nearbyPageConfigLIZ.diamondTransParam();
        } else {
            strDiamondTransParam = null;
        }
        if (strDiamondTransParam == null) {
            strDiamondTransParam = "";
        }
        build.LJJIJ(strDiamondTransParam);
        build.LJIILLIIL(aLambdaS49S0210000_23.z2 ? 1 : 0);
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL((NearbyPageType) aLambdaS49S0210000_23.l1);
        if (c993790brKLJIIL != null) {
            str = c993790brKLJIIL.LIZLLL;
        }
        build.LJIIIIZZ(str);
        build.LJIIJJI(NearbyFeedPreloadManager.C);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0210000_23(NearbyPageType nearbyPageType, InterfaceC994440bsN interfaceC994440bsN, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = nearbyPageType;
        this.l0 = interfaceC994440bsN;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0210000_23(FTFeedAwemeRepetitionProcessor fTFeedAwemeRepetitionProcessor, C1023310ccw c1023310ccw, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = fTFeedAwemeRepetitionProcessor;
        this.l0 = c1023310ccw;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S0210000_23(NearbyC2DiamondBulletCard nearbyC2DiamondBulletCard, C980180bVN c980180bVN, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = nearbyC2DiamondBulletCard;
        this.l0 = c980180bVN;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS49S0210000_23(Continuation continuation, Continuation<? super Integer> continuation2, NearbyDotManager nearbyDotManager, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = continuation;
        this.l1 = continuation2;
        this.z2 = nearbyDotManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS49S0210000_23(boolean z, boolean z2, FamiliarFeed familiarFeed, BaseFamiliarModel<InterfaceC1020390cYE> baseFamiliarModel) {
        super(1);
        this.$t = baseFamiliarModel;
        this.z2 = z;
        this.l0 = z2;
        this.l1 = familiarFeed;
    }
}
