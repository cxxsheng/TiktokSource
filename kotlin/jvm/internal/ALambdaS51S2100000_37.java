package kotlin.jvm.internal;

import X.C1559170qZE;
import X.C1909070zfa;
import X.C1909080zfb;
import X.C1909820zgn;
import X.C1911990zkI;
import X.C1G59;
import X.C428640Gkd;
import android.util.JsonReader;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr$logError$1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.INPDynamicTemplateResultCallback;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoActionModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.xelement.LynxLottieView;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.ies.xelement.api.XResourceType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.listener.RequestListener;
import com.lynx.tasm.base.LLog;
import com.ss.android.ugc.aweme.newdetail.component.PoiFloatTagDitoView;
import com.ss.android.ugc.aweme.newdetail.component.PoiUgcCommentHeaderView;
import com.ss.android.ugc.aweme.poi.preview.uilayer.LynxUILayer;
import java.io.FileReader;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS51S2100000_37 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS51S2100000_37 aLambdaS51S2100000_37, Object obj) {
        RequestListener withEach = (RequestListener) obj;
        Intrinsics.checkNotNullParameter(withEach, "$this$withEach");
        withEach.onProducerFinishWithCancellation(aLambdaS51S2100000_37.s1, aLambdaS51S2100000_37.s0, (Map) aLambdaS51S2100000_37.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS51S2100000_37 aLambdaS51S2100000_37, Object obj) {
        RequestListener withEach = (RequestListener) obj;
        Intrinsics.checkNotNullParameter(withEach, "$this$withEach");
        withEach.onProducerFinishWithSuccess(aLambdaS51S2100000_37.s1, aLambdaS51S2100000_37.s0, (Map) aLambdaS51S2100000_37.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS51S2100000_37 aLambdaS51S2100000_37, Object obj) {
        NPError error = (NPError) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        C1G59.LIZJ(C428640Gkd.LIZIZ, "requestMusicBeatsInfo downloadMusicInfoWithLocal onFailed  ");
        ((INPDynamicTemplateResultCallback) aLambdaS51S2100000_37.l2).onFailure(aLambdaS51S2100000_37.s0, aLambdaS51S2100000_37.s1, error);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS51S2100000_37 aLambdaS51S2100000_37, Object obj) {
        LynxLoadConfig load = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        load.setInitData(((LynxUILayer) aLambdaS51S2100000_37.l2).LIZIZ(aLambdaS51S2100000_37.s1, aLambdaS51S2100000_37.s0));
        ((LynxUILayer) aLambdaS51S2100000_37.l2).getClass();
        load.setCustomGlobalProps(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("appTheme", "light")));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS51S2100000_37 aLambdaS51S2100000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url:");
        sb.append(((SlcGeckoTemplateMgr$logError$1) aLambdaS51S2100000_37.l2).a.LJIILL);
        sb.append(",error code:");
        sb.append(((SlcGeckoTemplateMgr$logError$1) aLambdaS51S2100000_37.l2).b);
        sb.append(",response:");
        sb.append(aLambdaS51S2100000_37.s1);
        sb.append(",byte array:");
        sb.append(aLambdaS51S2100000_37.s0);
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        slcLogBuilder.LIZJ = ((SlcGeckoTemplateMgr$logError$1) aLambdaS51S2100000_37.l2).c;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS51S2100000_37 aLambdaS51S2100000_37, Object obj) {
        int i;
        String resourcePath;
        XResourceLoadInfo it = (XResourceLoadInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LynxLottieView) aLambdaS51S2100000_37.l2).setSrcUrl(aLambdaS51S2100000_37.s0);
        LynxLottieView lynxLottieView = (LynxLottieView) aLambdaS51S2100000_37.l2;
        lynxLottieView.useResourceImg = true;
        lynxLottieView.resourceType = it.getResourceType();
        XResourceType resourceType = it.getResourceType();
        if (resourceType == null) {
            i = -1;
        } else {
            i = C1559170qZE.LIZ[resourceType.ordinal()];
        }
        if (i != 1) {
            if (i == 2 && (resourcePath = it.getResourcePath()) != null) {
                LynxLottieView lynxLottieView2 = (LynxLottieView) aLambdaS51S2100000_37.l2;
                String str = aLambdaS51S2100000_37.s1;
                lynxLottieView2.setSrcUrl(resourcePath);
                try {
                    ((LottieAnimationView) lynxLottieView2.mView).setAnimation(new JsonReader(new FileReader(resourcePath)), str);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.xe.LynxLottieView$setSrc$1$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error: ");
                    sb.append(e.getMessage());
                    LLog.e("x-lottie", StringBuilderCache.release(sb));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        } else {
            String resourcePath2 = it.getResourcePath();
            if (resourcePath2 != null) {
                LynxLottieView lynxLottieView3 = (LynxLottieView) aLambdaS51S2100000_37.l2;
                lynxLottieView3.setSrcUrl(resourcePath2);
                try {
                    ((LottieAnimationView) lynxLottieView3.mView).setAnimation(resourcePath2);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.xe.LynxLottieView$setSrc$1$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("error: ");
                    sb2.append(e2.getMessage());
                    LLog.e("x-lottie", StringBuilderCache.release(sb2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS51S2100000_37 aLambdaS51S2100000_37, Object obj) {
        List<DitoActionModel> actions;
        DitoNode ditoNode;
        DitoPage ditoPage = (DitoPage) obj;
        Pair<String, Integer> value = ((PoiFloatTagDitoView) aLambdaS51S2100000_37.l2).getDataCenter().LJZ().getValue();
        if (value == null || value.getSecond().intValue() != 2) {
            ((PoiFloatTagDitoView) aLambdaS51S2100000_37.l2).getDataCenter().LJI().setValue(new C1909820zgn(((PoiFloatTagDitoView) aLambdaS51S2100000_37.l2).y, aLambdaS51S2100000_37.s0));
        }
        if (ditoPage == null) {
            DitoViewModel ditoViewModel = ((PoiFloatTagDitoView) aLambdaS51S2100000_37.l2).getDitoViewModel();
            C1909070zfa model = ((PoiFloatTagDitoView) aLambdaS51S2100000_37.l2).getModel();
            if (model != null && (ditoNode = model.LIZIZ.LIZ) != null) {
                actions = ditoNode.getActions("refresh");
            } else {
                actions = null;
            }
            DitoViewModel.LIZJ(ditoViewModel, actions, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("search_options", aLambdaS51S2100000_37.s1)), null, null, null, 28);
        } else {
            DitoViewModel.LJIJ(((PoiFloatTagDitoView) aLambdaS51S2100000_37.l2).getDitoViewModel(), null, null, C1911990zkI.LIZIZ(((PoiFloatTagDitoView) aLambdaS51S2100000_37.l2).getModel()), ditoPage, null, 19);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS51S2100000_37 aLambdaS51S2100000_37, Object obj) {
        List<DitoActionModel> actions;
        DitoNode ditoNode;
        DitoPage ditoPage = (DitoPage) obj;
        Pair<String, Integer> value = ((PoiUgcCommentHeaderView) aLambdaS51S2100000_37.l2).getDataCenter().LJZ().getValue();
        if (value == null || value.getSecond().intValue() != 2) {
            ((PoiUgcCommentHeaderView) aLambdaS51S2100000_37.l2).getDataCenter().LJI().setValue(new C1909820zgn(((PoiUgcCommentHeaderView) aLambdaS51S2100000_37.l2).E, aLambdaS51S2100000_37.s0));
        }
        if (ditoPage == null) {
            DitoViewModel ditoViewModel = ((PoiUgcCommentHeaderView) aLambdaS51S2100000_37.l2).getDitoViewModel();
            C1909080zfb model = ((PoiUgcCommentHeaderView) aLambdaS51S2100000_37.l2).getModel();
            if (model != null && (ditoNode = model.LIZIZ.LIZ) != null) {
                actions = ditoNode.getActions("refresh");
            } else {
                actions = null;
            }
            DitoViewModel.LIZJ(ditoViewModel, actions, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("search_options", aLambdaS51S2100000_37.s1)), null, null, null, 28);
        } else {
            DitoViewModel.LJIJ(((PoiUgcCommentHeaderView) aLambdaS51S2100000_37.l2).getDitoViewModel(), null, null, C1911990zkI.LIZIZ(((PoiUgcCommentHeaderView) aLambdaS51S2100000_37.l2).getModel()), ditoPage, null, 19);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S2100000_37(LynxUILayer lynxUILayer, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = lynxUILayer;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S2100000_37(PoiFloatTagDitoView poiFloatTagDitoView, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = poiFloatTagDitoView;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S2100000_37(PoiUgcCommentHeaderView poiUgcCommentHeaderView, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = poiUgcCommentHeaderView;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S2100000_37(SlcGeckoTemplateMgr$logError$1 slcGeckoTemplateMgr$logError$1, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = slcGeckoTemplateMgr$logError$1;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S2100000_37(INPDynamicTemplateResultCallback iNPDynamicTemplateResultCallback, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = iNPDynamicTemplateResultCallback;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S2100000_37(LynxLottieView lynxLottieView, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = lynxLottieView;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS51S2100000_37(String str, String str2, String str3, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = str3;
    }
}
