package kotlin.jvm.internal;

import X.C0GKE;
import X.C1041510d6I;
import X.C1G59;
import X.C417920GKd;
import X.C418110GKw;
import X.C421070GWg;
import X.C425030Geo;
import X.C676260QXt;
import X.C677850Qbc;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditMainComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes2.dex */
public class ALambdaS79S1300000_9 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS79S1300000_9 aLambdaS79S1300000_9) {
        ((Function3) aLambdaS79S1300000_9.l2).invoke((Activity) aLambdaS79S1300000_9.l1, aLambdaS79S1300000_9.s0, ((C1041510d6I) aLambdaS79S1300000_9.l3).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS79S1300000_9 aLambdaS79S1300000_9) {
        ((InfiniAICreationNewComponent) aLambdaS79S1300000_9.l3).h1(aLambdaS79S1300000_9.s0, CollectionsKt__CollectionsJVMKt.listOf((AIGenerationLivePhotoInfo) aLambdaS79S1300000_9.l2), (List) aLambdaS79S1300000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS79S1300000_9 aLambdaS79S1300000_9) {
        List list = (List) aLambdaS79S1300000_9.l3;
        String str = (String) ((Pair) aLambdaS79S1300000_9.l1).getFirst();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS79S1300000_9.s0);
        sb.append((String) ((Pair) aLambdaS79S1300000_9.l1).getFirst());
        sb.append(".png");
        C425030Geo.LJFF(str, StringBuilderCache.release(sb), list);
        ((CountDownLatch) aLambdaS79S1300000_9.l2).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS79S1300000_9 aLambdaS79S1300000_9) {
        UnifyAIGCEditMainComponent unifyAIGCEditMainComponent = (UnifyAIGCEditMainComponent) aLambdaS79S1300000_9.l3;
        C0GKE c0gke = (C0GKE) unifyAIGCEditMainComponent.s.getValue(unifyAIGCEditMainComponent, UnifyAIGCEditMainComponent.G[13]);
        if (c0gke != null) {
            c0gke.bn((Effect) aLambdaS79S1300000_9.l1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchEffect success ");
        sb.append(aLambdaS79S1300000_9.s0);
        C417920GKd.LIZ(StringBuilderCache.release(sb));
        ((Function1) aLambdaS79S1300000_9.l2).invoke((Effect) aLambdaS79S1300000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS79S1300000_9 aLambdaS79S1300000_9) {
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        String str = aLambdaS79S1300000_9.s0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLocalCheck: real check, e = ");
        sb.append((Exception) aLambdaS79S1300000_9.l2);
        sb.append(", errorCode = ");
        sb.append((Integer) aLambdaS79S1300000_9.l3);
        C1G59.LJII(c418110GKw, str, StringBuilderCache.release(sb));
        Activity activity = (Activity) aLambdaS79S1300000_9.l1;
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = ((Activity) aLambdaS79S1300000_9.l1).getString(R.string.__res_0x7f110425);
        c677850Qbc.LIZ.LIZJ = new C676260QXt(48, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS79S1300000_9 aLambdaS79S1300000_9) {
        int i;
        ShareService shareService = ShareProxyService.shareService();
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS79S1300000_9.l1;
        TemplateResponseItem template = ((TmpMaterialDetail) aLambdaS79S1300000_9.l2).getTemplate();
        String str = aLambdaS79S1300000_9.s0;
        int type = ((TmpMaterialDetail) aLambdaS79S1300000_9.l2).getType();
        boolean z = true;
        if (type != InspirationMaterialType.VideoTemplatePixel.getType() && type != InspirationMaterialType.ImageTemplate.getType()) {
            if (type != InspirationMaterialType.VideoTemplateXingTu.getType() && type != InspirationMaterialType.VideoTemplateVimo.getType() && type != InspirationMaterialType.UlikeTemplate.getType() && type != InspirationMaterialType.UlikeVimoTemplate.getType()) {
                i = 1;
            } else {
                i = 2;
            }
        } else {
            i = 14;
        }
        String awemeId = ((TmpMaterialDetail) aLambdaS79S1300000_9.l2).getAwemeId();
        if (((TmpMaterialDetail) aLambdaS79S1300000_9.l2).getType() != InspirationMaterialType.ImageTemplate.getType()) {
            z = false;
        }
        shareService.shareTemplate(fragmentActivity, template, str, i, awemeId, Boolean.valueOf(z), "inspiration_card");
        C421070GWg c421070GWg = (C421070GWg) aLambdaS79S1300000_9.l3;
        TmpMaterialDetail tmpMaterialDetail = (TmpMaterialDetail) aLambdaS79S1300000_9.l2;
        c421070GWg.getClass();
        CreativeMonitorExperiment.LJII("click_more_button", new ALambdaS482S0200000_9(tmpMaterialDetail, c421070GWg, 39));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S1300000_9(String str, Exception exc, Integer num, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = exc;
        this.l3 = num;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS79S1300000_9(InfiniAICreationNewComponent infiniAICreationNewComponent, InfiniAICreationNewComponent infiniAICreationNewComponent2, AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo, List<String> list, String str) {
        super(0);
        this.$t = str;
        this.l3 = infiniAICreationNewComponent;
        this.l2 = infiniAICreationNewComponent2;
        this.l1 = aIGenerationLivePhotoInfo;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS79S1300000_9(List list, List<AigcSlotParams> list2, Pair<String, String> pair, String str, CountDownLatch countDownLatch) {
        super(0);
        this.$t = countDownLatch;
        this.l3 = list;
        this.l1 = list2;
        this.s0 = pair;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS79S1300000_9(Function3 function3, Function3<? super Activity, ? super String, ? super Context, Unit> function32, Activity activity, String str, C1041510d6I c1041510d6I) {
        super(0);
        this.$t = c1041510d6I;
        this.l2 = function3;
        this.l1 = function32;
        this.s0 = activity;
        this.l3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S1300000_9(FragmentActivity fragmentActivity, TmpMaterialDetail tmpMaterialDetail, String str, C421070GWg c421070GWg, int i) {
        super(0);
        this.$t = i;
        this.l1 = fragmentActivity;
        this.l2 = tmpMaterialDetail;
        this.s0 = str;
        this.l3 = c421070GWg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS79S1300000_9(UnifyAIGCEditMainComponent unifyAIGCEditMainComponent, UnifyAIGCEditMainComponent unifyAIGCEditMainComponent2, Effect effect, String str, Function1<? super Effect, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l3 = unifyAIGCEditMainComponent;
        this.l1 = unifyAIGCEditMainComponent2;
        this.s0 = effect;
        this.l2 = str;
    }
}
