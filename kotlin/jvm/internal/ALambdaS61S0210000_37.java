package kotlin.jvm.internal;

import X.C1876970ypo;
import X.C1906430zbK;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoDebugPlugin;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.poi.service.IPoiDebugService;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl;
import com.ss.android.ugc.aweme.social.creationrouter.InfiniMvDataRouter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes32.dex */
public class ALambdaS61S0210000_37 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS61S0210000_37 aLambdaS61S0210000_37, Object obj) {
        CancellableContinuation<? super C1876970ypo> it = (CancellableContinuation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((PixelPlasticAlbumChosenImpl) aLambdaS61S0210000_37.l1).LJIIJJI(it, (CKGenericTemplateModel) aLambdaS61S0210000_37.l0, new ALambdaS68S0010000_37(aLambdaS61S0210000_37.z2, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS61S0210000_37 aLambdaS61S0210000_37, Object obj) {
        CancellableContinuation<? super C1876970ypo> it = (CancellableContinuation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InfiniMvDataRouter) aLambdaS61S0210000_37.l1).LIZJ(it, (CKGenericTemplateModel) aLambdaS61S0210000_37.l0, new ALambdaS68S0010000_37(aLambdaS61S0210000_37.z2, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS61S0210000_37 aLambdaS61S0210000_37, Object obj) {
        IPoiDebugService iPoiDebugService;
        C1906430zbK it = (C1906430zbK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IPoiDebugService iPoiDebugService2 = (IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class);
        if (iPoiDebugService2 != null) {
            iPoiDebugService2.updateDitoFragmentDestroy(((DitoDebugPlugin) aLambdaS61S0210000_37.l1).LIZIZ());
        }
        if (((Ref.BooleanRef) aLambdaS61S0210000_37.l0).element && (iPoiDebugService = (IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class)) != null) {
            iPoiDebugService.setCheckMobEnable(aLambdaS61S0210000_37.z2, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0210000_37(InfiniMvDataRouter infiniMvDataRouter, CKGenericTemplateModel cKGenericTemplateModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniMvDataRouter;
        this.l0 = cKGenericTemplateModel;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0210000_37(DitoDebugPlugin ditoDebugPlugin, Ref.BooleanRef booleanRef, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = ditoDebugPlugin;
        this.l0 = booleanRef;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0210000_37(PixelPlasticAlbumChosenImpl pixelPlasticAlbumChosenImpl, CKGenericTemplateModel cKGenericTemplateModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = pixelPlasticAlbumChosenImpl;
        this.l0 = cKGenericTemplateModel;
        this.z2 = z;
    }
}
