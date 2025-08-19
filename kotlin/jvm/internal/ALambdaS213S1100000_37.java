package kotlin.jvm.internal;

import X.C0URO;
import X.C1098190eZi;
import X.C1293620jev;
import X.C1293640jex;
import X.C1293770jfA;
import X.C1900580zRt;
import X.C1903020zVp;
import X.C1903370zWO;
import X.C1903540zWf;
import X.C1905200zZL;
import X.C1912680zlP;
import X.InterfaceC1007190cCw;
import X.InterfaceC1900590zRu;
import X.InterfaceC1908420zeX;
import android.os.SystemClock;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.event.performance.SlcRenderErrorEvent;
import com.bytedance.locallife.biz.common.request.CustomHeaderRequestInterceptor;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.poi.dito.container.api.DitoPoiApi;
import com.bytedance.locallife.poi.dito.mob.DitoPoiApiMonitorHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImImageLoaderMonitorVM;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.data.GenericTemplateRepo;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class ALambdaS213S1100000_37 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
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
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS213S1100000_37 aLambdaS213S1100000_37) {
        SlcRenderErrorEvent slcRenderErrorEvent = new SlcRenderErrorEvent();
        slcRenderErrorEvent.setErrorCode("content_view_null");
        slcRenderErrorEvent.setErrorMsg(aLambdaS213S1100000_37.s0);
        return slcRenderErrorEvent.buildParam(((SlcRenderContext) aLambdaS213S1100000_37.l1).getEmptyTemplateContext$slice_render_release());
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS213S1100000_37 aLambdaS213S1100000_37) {
        ToolsLogUtil.e(C1098190eZi.LIZIZ, "GenericTemplateRepo", "tarot feature extracted timeout! and then fetchRecommendPanel with old func");
        ((GenericTemplateRepo) aLambdaS213S1100000_37.l1).LJIIIIZZ(aLambdaS213S1100000_37.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS213S1100000_37 aLambdaS213S1100000_37) {
        SlcRenderErrorEvent slcRenderErrorEvent = new SlcRenderErrorEvent();
        slcRenderErrorEvent.setErrorCode("action_type_empty");
        slcRenderErrorEvent.setErrorMsg(aLambdaS213S1100000_37.s0);
        return slcRenderErrorEvent.buildParam((SlcTemplateContext) aLambdaS213S1100000_37.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS213S1100000_37 aLambdaS213S1100000_37) {
        Throwable exc;
        DataSource dataSource = (DataSource) aLambdaS213S1100000_37.l1;
        if (dataSource == null || (exc = dataSource.getFailureCause()) == null) {
            exc = new Exception();
        }
        IMLog.LIZLLL("ChatWallpaperHelper", "bitmap is null", exc);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS213S1100000_37 aLambdaS213S1100000_37) {
        Throwable exc;
        DataSource dataSource = (DataSource) aLambdaS213S1100000_37.l1;
        if (dataSource == null || (exc = dataSource.getFailureCause()) == null) {
            exc = new Exception();
        }
        IMLog.LIZLLL("ChatWallpaperHelper", "bitmap is null", exc);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS213S1100000_37 aLambdaS213S1100000_37) {
        Throwable exc;
        DataSource dataSource = (DataSource) aLambdaS213S1100000_37.l1;
        if (dataSource == null || (exc = dataSource.getFailureCause()) == null) {
            exc = new Exception();
        }
        IMLog.LIZLLL("ChatWallpaperHelper", "onFailureImpl: dataSource load fail", exc);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS213S1100000_37 aLambdaS213S1100000_37) {
        SlcRenderErrorEvent slcRenderErrorEvent = new SlcRenderErrorEvent();
        slcRenderErrorEvent.setErrorCode("action_eval_null");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("actionDatatype:");
        sb.append(aLambdaS213S1100000_37.s0);
        slcRenderErrorEvent.setErrorMsg(StringBuilderCache.release(sb));
        return slcRenderErrorEvent.buildParam((SlcTemplateContext) aLambdaS213S1100000_37.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS213S1100000_37 aLambdaS213S1100000_37) {
        C1900580zRt c1900580zRt = (C1900580zRt) aLambdaS213S1100000_37.l1;
        if (!c1900580zRt.LJIILLIIL && !c1900580zRt.LJIIJ.LIZIZ()) {
            C1900580zRt c1900580zRt2 = (C1900580zRt) aLambdaS213S1100000_37.l1;
            c1900580zRt2.LJIILLIIL = true;
            InterfaceC1900590zRu interfaceC1900590zRu = c1900580zRt2.LJ;
            if (interfaceC1900590zRu == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSynthesisCallback");
                interfaceC1900590zRu = null;
            }
            interfaceC1900590zRu.onError(aLambdaS213S1100000_37.s0);
            ThreadExtensionKt.LIZIZ(new ALambdaS868S0100000_37((C1900580zRt) aLambdaS213S1100000_37.l1, 75));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS213S1100000_37 aLambdaS213S1100000_37) {
        if (aLambdaS213S1100000_37.s0 != null) {
            ImImageLoaderMonitorVM imImageLoaderMonitorVM = (ImImageLoaderMonitorVM) aLambdaS213S1100000_37.l1;
            if (imImageLoaderMonitorVM.a) {
                imImageLoaderMonitorVM.Yk1().put(aLambdaS213S1100000_37.s0, new C0URO(SystemClock.uptimeMillis()));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS213S1100000_37 aLambdaS213S1100000_37) {
        C1903020zVp c1903020zVp = DitoPoiApi.DitoPoiRequestApi.LIZ;
        String uuid = aLambdaS213S1100000_37.s0;
        DitoPoiApi ditoPoiApi = (DitoPoiApi) aLambdaS213S1100000_37.l1;
        boolean z = ditoPoiApi.LIZ;
        Map<String, String> map = ditoPoiApi.LIZIZ;
        c1903020zVp.getClass();
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return (DitoPoiApi.DitoPoiRequestApi) HostServiceUtilsKt.LJJIJLIJ().LJIIIIZZ(HostServiceUtilsKt.LJJIJLIJ().LIZIZ(), z, DitoPoiApi.DitoPoiRequestApi.class, CollectionsKt__CollectionsKt.listOf((Object[]) new Interceptor[]{new C1903370zWO(uuid), new C1903540zWf(new DitoPoiApiMonitorHandler()), new CustomHeaderRequestInterceptor(map)}), "poi_detail", null, uuid);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS213S1100000_37 aLambdaS213S1100000_37) {
        C1903020zVp c1903020zVp = DitoPoiApi.DitoPoiRequestApi.LIZ;
        String uuid = aLambdaS213S1100000_37.s0;
        DitoPoiApi ditoPoiApi = (DitoPoiApi) aLambdaS213S1100000_37.l1;
        boolean z = ditoPoiApi.LIZ;
        Map<String, String> map = ditoPoiApi.LIZIZ;
        DitoViewModel ditoViewModel = ditoPoiApi.LIZJ;
        c1903020zVp.getClass();
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        InterfaceC1908420zeX interfaceC1908420zeXLJJIJLIJ = HostServiceUtilsKt.LJJIJLIJ();
        String strLIZIZ = HostServiceUtilsKt.LJJIJLIJ().LIZIZ();
        Interceptor[] interceptorArr = new Interceptor[5];
        boolean z2 = false;
        interceptorArr[0] = new C1903370zWO(uuid);
        interceptorArr[1] = new C1903540zWf(new DitoPoiApiMonitorHandler());
        interceptorArr[2] = new CustomHeaderRequestInterceptor(map);
        Dito dito = Dito.LIZ;
        InterfaceC1007190cCw interfaceC1007190cCwLIZ = C1912680zlP.LIZ();
        if (interfaceC1007190cCwLIZ != null) {
            Integer num = (Integer) ((C1905200zZL) interfaceC1007190cCwLIZ).LIZ(Integer.TYPE, 0, "dito_compress_data_poi");
            if (num != null && num.intValue() == 1) {
                z2 = true;
            }
        }
        interceptorArr[3] = new C1293770jfA(z2);
        interceptorArr[4] = new C1293640jex(new ALambdaS921S0100000_37(ditoViewModel, 265));
        return (DitoPoiApi.DitoPoiRequestApi) interfaceC1908420zeXLJJIJLIJ.LJIIIIZZ(strLIZIZ, z, DitoPoiApi.DitoPoiRequestApi.class, CollectionsKt__CollectionsKt.listOf((Object[]) interceptorArr), "poi_detail", new C1293620jev(), uuid);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS213S1100000_37(C1900580zRt c1900580zRt, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1900580zRt;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS213S1100000_37(DataSource dataSource, DataSource<CloseableReference<CloseableImage>> dataSource2, String str) {
        super(0);
        this.$t = str;
        this.l1 = dataSource;
        this.s0 = dataSource2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS213S1100000_37(String str, ImImageLoaderMonitorVM imImageLoaderMonitorVM, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = imImageLoaderMonitorVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS213S1100000_37(String str, DitoPoiApi ditoPoiApi, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = ditoPoiApi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS213S1100000_37(SlcTemplateContext slcTemplateContext, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcTemplateContext;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS213S1100000_37(GenericTemplateRepo genericTemplateRepo, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = genericTemplateRepo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS213S1100000_37(SlcRenderContext slcRenderContext, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcRenderContext;
        this.s0 = str;
    }
}
