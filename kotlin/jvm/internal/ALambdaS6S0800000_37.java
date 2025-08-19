package kotlin.jvm.internal;

import X.C0U83;
import X.C1876960ypn;
import X.C1876970ypo;
import X.C1876980ypp;
import X.C1879630yu6;
import X.C545170LJo;
import X.C754710TcI;
import android.content.Intent;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.social.creationrouter.InfiniMvDataRouter;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticPerformanceMob;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class ALambdaS6S0800000_37 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS6S0800000_37 r14) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS6S0800000_37.invoke$0(kotlin.jvm.internal.ALambdaS6S0800000_37):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0800000_37 aLambdaS6S0800000_37) {
        boolean z;
        String str;
        long j;
        int i = C1876960ypn.LIZ[((C1876970ypo) aLambdaS6S0800000_37.l1).LIZJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PixelPlasticAlbumChosenImpl download fail ");
                sb.append(((PixelPlasticModel) aLambdaS6S0800000_37.l3).getMvId());
                C545170LJo.LIZ(StringBuilderCache.release(sb));
                ((InfiniMvDataRouter) aLambdaS6S0800000_37.l7).LIZIZ();
                return Unit.INSTANCE;
            }
            ((PixelPlasticModel) aLambdaS6S0800000_37.l3).getContextModel().getPerformanceMob().setDownloadModelHitCache(true);
        } else {
            ((PixelPlasticModel) aLambdaS6S0800000_37.l3).getContextModel().getPerformanceMob().setDownloadModelDuration(((C1876970ypo) aLambdaS6S0800000_37.l1).LJII);
            Long l = ((C1876970ypo) aLambdaS6S0800000_37.l1).LJIIJ;
            if (l != null) {
                ((PixelPlasticModel) aLambdaS6S0800000_37.l3).getContextModel().getPerformanceMob().setDownloadStartTime(l.longValue());
            }
            Long l2 = ((C1876970ypo) aLambdaS6S0800000_37.l1).LJIIJJI;
            if (l2 != null) {
                ((PixelPlasticModel) aLambdaS6S0800000_37.l3).getContextModel().getPerformanceMob().setDownloadEndTime(l2.longValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        ((PixelPlasticModel) aLambdaS6S0800000_37.l3).getContextModel().getPerformanceMob().setMvAbility(C0U83.LJIIIIZZ((CKGenericTemplateModel) aLambdaS6S0800000_37.l2));
        boolean z2 = false;
        if (((C1876970ypo) aLambdaS6S0800000_37.l6).LIZLLL.size() != ((List) aLambdaS6S0800000_37.l5).size()) {
            List list = (List) aLambdaS6S0800000_37.l5;
            InfiniMvDataRouter infiniMvDataRouter = (InfiniMvDataRouter) aLambdaS6S0800000_37.l7;
            List list2 = (List) aLambdaS6S0800000_37.l4;
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                PixelRequireMaterial pixelRequireMaterial = (PixelRequireMaterial) list2.get(i2);
                infiniMvDataRouter.getClass();
                arrayList.add(InfiniMvDataRouter.LJ((C1879630yu6) obj, pixelRequireMaterial));
                i2 = i3;
            }
            ((PixelPlasticModel) aLambdaS6S0800000_37.l3).getContextModel().getPerformanceMob().setTarotPrepareSuccess(false);
        } else {
            PixelPlasticPerformanceMob performanceMob = ((PixelPlasticModel) aLambdaS6S0800000_37.l3).getContextModel().getPerformanceMob();
            C1876970ypo c1876970ypo = (C1876970ypo) aLambdaS6S0800000_37.l6;
            performanceMob.setTarotPrepareDuration(c1876970ypo.LJII);
            performanceMob.setTarotPrepareSuccess(c1876970ypo.LIZ);
            C1876980ypp c1876980ypp = c1876970ypo.LJIIIIZZ;
            if (c1876980ypp != null) {
                z = c1876980ypp.LIZ;
            } else {
                z = false;
            }
            performanceMob.setPrepareNeed(z);
            C1876980ypp c1876980ypp2 = c1876970ypo.LJIIIIZZ;
            if (c1876980ypp2 != null) {
                z2 = c1876980ypp2.LIZIZ;
            }
            performanceMob.setPrepareSuccess(z2);
            C1876980ypp c1876980ypp3 = c1876970ypo.LJIIIIZZ;
            if (c1876980ypp3 == null || (str = c1876980ypp3.LIZLLL) == null) {
                str = "default";
            }
            performanceMob.setPrepareErrorMsg(str);
            C1876980ypp c1876980ypp4 = c1876970ypo.LJIIIIZZ;
            if (c1876980ypp4 != null) {
                j = c1876980ypp4.LIZJ;
            } else {
                j = 0;
            }
            performanceMob.setPrepareForPresetDuration(j);
            arrayList.addAll(((C1876970ypo) aLambdaS6S0800000_37.l6).LIZLLL);
        }
        ((InfiniMvDataRouter) aLambdaS6S0800000_37.l7).LIZIZ();
        PixelPlasticModel pixelPlasticModel = (PixelPlasticModel) aLambdaS6S0800000_37.l3;
        List list3 = (List) aLambdaS6S0800000_37.l4;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list3) {
            if (((PixelRequireMaterial) obj2).isSelected()) {
                arrayList2.add(obj2);
            }
        }
        pixelPlasticModel.setPixelMaterialEditInfo(arrayList2);
        InfiniMvDataRouter infiniMvDataRouter2 = (InfiniMvDataRouter) aLambdaS6S0800000_37.l7;
        if (!infiniMvDataRouter2.LJII) {
            IntentExtKt.putComposerCreationData((Intent) aLambdaS6S0800000_37.l0, infiniMvDataRouter2.LIZJ);
            InfiniMvDataRouter infiniMvDataRouter3 = (InfiniMvDataRouter) aLambdaS6S0800000_37.l7;
            C754710TcI.LIZ(infiniMvDataRouter3.LIZ, (PixelPlasticModel) aLambdaS6S0800000_37.l3, arrayList, infiniMvDataRouter3.LIZJ, null, (Intent) aLambdaS6S0800000_37.l0, false, 16);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PixelPlasticAlbumChosenImpl next success ");
            sb2.append(((PixelPlasticModel) aLambdaS6S0800000_37.l3).getMvId());
            C545170LJo.LIZ(StringBuilderCache.release(sb2));
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("PixelPlasticAlbumChosenImpl next cancel ");
            sb3.append(((PixelPlasticModel) aLambdaS6S0800000_37.l3).getMvId());
            C545170LJo.LIZ(StringBuilderCache.release(sb3));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S0800000_37(C1876970ypo c1876970ypo, C1876970ypo c1876970ypo2, PixelPlasticModel pixelPlasticModel, InfiniMvDataRouter infiniMvDataRouter, CKGenericTemplateModel cKGenericTemplateModel, C1876970ypo c1876970ypo3, List<? extends C1879630yu6> list, List<PixelRequireMaterial> list2, Intent intent) {
        super(0);
        this.$t = intent;
        this.l1 = c1876970ypo;
        this.l3 = c1876970ypo2;
        this.l7 = pixelPlasticModel;
        this.l2 = infiniMvDataRouter;
        this.l6 = cKGenericTemplateModel;
        this.l5 = c1876970ypo3;
        this.l4 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S0800000_37(C1876970ypo c1876970ypo, C1876970ypo c1876970ypo2, PixelPlasticModel pixelPlasticModel, InfiniMvDataRouter infiniMvDataRouter, CKGenericTemplateModel cKGenericTemplateModel, C1876970ypo c1876970ypo3, List<? extends C1879630yu6> list, Intent intent, List<PixelRequireMaterial> list2) {
        super(0);
        this.$t = list2;
        this.l1 = c1876970ypo;
        this.l3 = c1876970ypo2;
        this.l7 = pixelPlasticModel;
        this.l2 = infiniMvDataRouter;
        this.l6 = cKGenericTemplateModel;
        this.l5 = c1876970ypo3;
        this.l0 = list;
        this.l4 = intent;
    }
}
