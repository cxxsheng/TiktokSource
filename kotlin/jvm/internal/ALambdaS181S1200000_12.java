package kotlin.jvm.internal;

import X.AbstractC543180LBx;
import X.C0KK3;
import X.C0LC0;
import X.C0LC1;
import X.C0LC2;
import X.C0LC5;
import X.C0LC6;
import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import X.C543190LBy;
import X.InterfaceC543170LBw;
import com.aweme.im.platform.host.business.creativetools.publish.IMPublishVideoEditHelper;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IComposerToolsService;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public class ALambdaS181S1200000_12 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS181S1200000_12 aLambdaS181S1200000_12, Object obj, Object obj2) {
        EndResult result = (EndResult) obj;
        PublishModel model = (PublishModel) obj2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        ((IComposerService) aLambdaS181S1200000_12.l1).callbackService().removeCallback(aLambdaS181S1200000_12.s0);
        if (result instanceof C502410JgK) {
            ((C0KK3) aLambdaS181S1200000_12.l2).LJIIJJI.LIZ(0);
        } else if (result instanceof C520050KKy) {
            ((C0KK3) aLambdaS181S1200000_12.l2).LJIIJJI.LIZ(1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS181S1200000_12 aLambdaS181S1200000_12, Object obj, Object obj2) {
        AbstractC543180LBx c0lc0;
        InterfaceC543170LBw interfaceC543170LBw;
        EndResult result = (EndResult) obj;
        PublishModel model = (PublishModel) obj2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.getPrePublishType() == 0) {
            ((IComposerService) aLambdaS181S1200000_12.l1).callbackService().removeCallback(aLambdaS181S1200000_12.s0);
            if (result instanceof C502410JgK) {
                c0lc0 = new C543190LBy(((C502410JgK) result).LIZ);
            } else if (result instanceof C519560KJb) {
                c0lc0 = C0LC1.LIZ;
            } else if (result instanceof C520050KKy) {
                C0LC6 c0lc6 = ((C520050KKy) result).LIZ;
                c0lc0 = new C0LC0(new C0LC5(c0lc6.LIZ, c0lc6.LIZIZ, c0lc6.LIZJ));
            } else {
                throw new NoWhenBranchMatchedException();
            }
            IMPublishVideoEditHelper iMPublishVideoEditHelper = (IMPublishVideoEditHelper) aLambdaS181S1200000_12.l2;
            C0LC2 c0lc2 = iMPublishVideoEditHelper.LIZIZ.LJFF;
            if (c0lc2 != null && (interfaceC543170LBw = c0lc2.LIZ) != null) {
                interfaceC543170LBw.LIZ(c0lc0, new ALambdaS485S0200000_12((IComposerService) aLambdaS181S1200000_12.l1, iMPublishVideoEditHelper, 3));
            }
            IComposerToolsService iComposerToolsService = ((IComposerService) aLambdaS181S1200000_12.l1).toolsService();
            IMPublishVideoEditHelper iMPublishVideoEditHelper2 = (IMPublishVideoEditHelper) aLambdaS181S1200000_12.l2;
            iComposerToolsService.deleteCachedVideoPath(iMPublishVideoEditHelper2.LIZ, iMPublishVideoEditHelper2.LIZIZ.LIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS181S1200000_12(IComposerService iComposerService, String str, IMPublishVideoEditHelper iMPublishVideoEditHelper, int i) {
        super(2);
        this.$t = i;
        this.l1 = iComposerService;
        this.s0 = str;
        this.l2 = iMPublishVideoEditHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS181S1200000_12(IComposerService iComposerService, String str, C0KK3 c0kk3, int i) {
        super(2);
        this.$t = i;
        this.l1 = iComposerService;
        this.s0 = str;
        this.l2 = c0kk3;
    }
}
