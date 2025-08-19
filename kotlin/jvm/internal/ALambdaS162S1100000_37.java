package kotlin.jvm.internal;

import X.C15YZ;
import X.C1876390yos;
import X.C1895570zJo;
import X.C1896810zLo;
import X.C1912220zkf;
import X.C1915140zpN;
import X.C1915160zpP;
import X.C1915420zpp;
import X.C207526162n;
import android.graphics.Bitmap;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import cn.everphoto.onekey.CodeThrowable;
import cn.everphoto.onekey.ErrorState;
import cn.everphoto.onekey.OneKeySchedulerImpl;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplateLoadResult;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcTemplateLoadContext;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveFlashViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.view.TempoLottieView;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.player.ui.PoiInnerLynxView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public class ALambdaS162S1100000_37 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(C1895570zJo c1895570zJo, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1895570zJo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(C1915140zpN c1915140zpN, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1915140zpN;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(C1915160zpP c1915160zpP, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1915160zpP;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(C1915420zpp c1915420zpp, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1915420zpp;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(OneKeySchedulerImpl oneKeySchedulerImpl, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = oneKeySchedulerImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(LiveFlashViewModel liveFlashViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveFlashViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(Response response, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = response;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(PoiInnerLynxView poiInnerLynxView, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiInnerLynxView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(String str, ImageRequest imageRequest, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = imageRequest;
    }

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
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        ((ConcurrentHashMap) ((OneKeySchedulerImpl) aLambdaS162S1100000_37.l1).LJIIIZ).remove(aLambdaS162S1100000_37.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        ControllerListener withEach = (ControllerListener) obj;
        Intrinsics.checkNotNullParameter(withEach, "$this$withEach");
        withEach.onFailure(aLambdaS162S1100000_37.s0, (Throwable) aLambdaS162S1100000_37.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        LynxLoadConfig load = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        load.setInitData(((PoiInnerLynxView) aLambdaS162S1100000_37.l1).LIZIZ(aLambdaS162S1100000_37.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        ControllerListener withEach = (ControllerListener) obj;
        Intrinsics.checkNotNullParameter(withEach, "$this$withEach");
        withEach.onIntermediateImageFailed(aLambdaS162S1100000_37.s0, (Throwable) aLambdaS162S1100000_37.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        ControllerListener withEach = (ControllerListener) obj;
        Intrinsics.checkNotNullParameter(withEach, "$this$withEach");
        withEach.onIntermediateImageSet(aLambdaS162S1100000_37.s0, (ImageInfo) aLambdaS162S1100000_37.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        if (obj instanceof BaseControllerListener) {
            ((BaseControllerListener) obj).onRelease(aLambdaS162S1100000_37.s0, (ImageRequest) aLambdaS162S1100000_37.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        ControllerListener withEach = (ControllerListener) obj;
        Intrinsics.checkNotNullParameter(withEach, "$this$withEach");
        withEach.onSubmit(aLambdaS162S1100000_37.s0, aLambdaS162S1100000_37.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            SlcOsUtils.executeOnUIThread(new ALambdaS562S0200000_37(bitmap, aLambdaS162S1100000_37, 15));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取GeckoModel失败：");
        sb.append(aLambdaS162S1100000_37.s0);
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        slcLogBuilder.LIZJ = (Throwable) aLambdaS162S1100000_37.l1;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        SlcElement rootElement;
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doCreateTemplateViews url ");
        sb.append(aLambdaS162S1100000_37.s0);
        sb.append(" templates element:");
        SlcTemplateLoadResult slcTemplateLoadResult = (SlcTemplateLoadResult) ((Ref.ObjectRef) aLambdaS162S1100000_37.l1).element;
        if (slcTemplateLoadResult != null) {
            rootElement = slcTemplateLoadResult.getRootElement();
        } else {
            rootElement = null;
        }
        sb.append(rootElement);
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        C15YZ c15yz = (C15YZ) obj;
        if (c15yz != null && c15yz.statusCode == 0) {
            ((LiveData) ((LiveFlashViewModel) aLambdaS162S1100000_37.l1).F.getValue()).postValue(new Pair(aLambdaS162S1100000_37.s0, c15yz));
        } else {
            ((LiveData) ((LiveFlashViewModel) aLambdaS162S1100000_37.l1).F.getValue()).postValue(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        SlcLogBuilder e = (SlcLogBuilder) obj;
        Intrinsics.checkNotNullParameter(e, "$this$e");
        e.setTag("SlcWarmUpTemplateProvider");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取GeckoModel失败：");
        sb.append(aLambdaS162S1100000_37.s0);
        e.setMsg(StringBuilderCache.release(sb));
        e.LIZJ = (Throwable) aLambdaS162S1100000_37.l1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        String str;
        EventMapBuilder mob = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        mob.appendParam("click_area", aLambdaS162S1100000_37.s0);
        if (((C207526162n) aLambdaS162S1100000_37.l1).LJII()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mob.appendParam("is_highlight", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        Map<String, String> mapMapOf;
        LynxLoadConfig load = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        load.setInitData(((C1915140zpN) aLambdaS162S1100000_37.l1).LJJJJZI(aLambdaS162S1100000_37.s0));
        String strLJ = DitoExtUtilsKt.LJ(((C1915140zpN) aLambdaS162S1100000_37.l1).getDitoViewModel());
        if (strLJ != null) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", strLJ));
        } else {
            mapMapOf = null;
        }
        load.setMonitorContext(mapMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch template begin: url:");
        sb.append(aLambdaS162S1100000_37.s0);
        sb.append(",load config :");
        sb.append(((SlcTemplateLoadContext) aLambdaS162S1100000_37.l1).LJIJ);
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch template begin: url:");
        sb.append(aLambdaS162S1100000_37.s0);
        sb.append(",load config :");
        sb.append(((SlcTemplateLoadContext) aLambdaS162S1100000_37.l1).LJIJ);
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch gecko success, from ");
        sb.append(((Response) aLambdaS162S1100000_37.l1).getFrom());
        sb.append(", gecko version:");
        sb.append(((Response) aLambdaS162S1100000_37.l1).getVersion());
        sb.append(", fetcher:");
        sb.append(((Response) aLambdaS162S1100000_37.l1).LJIILLIIL.getFetcherSequence());
        sb.append(", url:");
        sb.append(aLambdaS162S1100000_37.s0);
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch gecko failed:");
        sb.append(((Response) aLambdaS162S1100000_37.l1).getErrorInfo());
        sb.append(", gecko version:");
        sb.append(((Response) aLambdaS162S1100000_37.l1).getVersion());
        sb.append(", fetcher:");
        sb.append(((Response) aLambdaS162S1100000_37.l1).LJIILLIIL.getFetcherSequence());
        sb.append(",url:");
        sb.append(aLambdaS162S1100000_37.s0);
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        TempoLottieView receiver = (TempoLottieView) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (aLambdaS162S1100000_37.s0 == null) {
            receiver.setSrc("");
        } else if (!(!StringsKt__StringsKt.isBlank(receiver.getLastLoadUrl())) || !(!StringsKt__StringsKt.isBlank(aLambdaS162S1100000_37.s0)) || !Intrinsics.areEqual(receiver.getLastLoadUrl(), aLambdaS162S1100000_37.s0) || ((NodeHolder) aLambdaS162S1100000_37.l1).LJFF().LIZIZ != Card.RefreshFrom.SET_STATE) {
            receiver.setSrc(aLambdaS162S1100000_37.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        Map<String, String> mapMapOf;
        com.bytedance.locallife.cube.api.config.LynxLoadConfig load = (com.bytedance.locallife.cube.api.config.LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        load.setInitData(((C1915420zpp) aLambdaS162S1100000_37.l1).LJJJJIZL(aLambdaS162S1100000_37.s0));
        String strLIZLLL = C1912220zkf.LIZLLL(((C1915420zpp) aLambdaS162S1100000_37.l1).getDitoViewModel());
        if (strLIZLLL != null) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("dito_biz_code", strLIZLLL));
        } else {
            mapMapOf = null;
        }
        load.setMonitorContext(mapMapOf);
        load.setCustomGlobalProps(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("appTheme", "light")));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        Map<String, String> mapMapOf;
        LynxLoadConfig load = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        load.setInitData(((C1915160zpP) aLambdaS162S1100000_37.l1).LJJJJZI(aLambdaS162S1100000_37.s0));
        String strLJ = DitoExtUtilsKt.LJ(((C1915160zpP) aLambdaS162S1100000_37.l1).getDitoViewModel());
        if (strLJ != null) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", strLJ));
        } else {
            mapMapOf = null;
        }
        load.setMonitorContext(mapMapOf);
        load.setCustomGlobalProps(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("appTheme", "light")));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        Pair pair;
        Throwable th = (Throwable) obj;
        ((ConcurrentHashMap) ((OneKeySchedulerImpl) aLambdaS162S1100000_37.l1).LJIIIZ).remove(aLambdaS162S1100000_37.s0);
        if (th instanceof CodeThrowable) {
            CodeThrowable codeThrowable = (CodeThrowable) th;
            pair = TuplesKt.to(Integer.valueOf(codeThrowable.getCode()), codeThrowable.getThrowable());
        } else {
            pair = TuplesKt.to(3, th);
        }
        final int iIntValue = ((Number) pair.getFirst()).intValue();
        final Throwable e = (Throwable) pair.getSecond();
        List<OneKeySchedulerImpl.OneKeyTemplateTaskImpl> list = ((OneKeySchedulerImpl) aLambdaS162S1100000_37.l1).LJIIIIZZ;
        final String path = aLambdaS162S1100000_37.s0;
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (it.hasNext()) {
            final OneKeySchedulerImpl.OneKeyTemplateTaskImpl oneKeyTemplateTaskImpl = (OneKeySchedulerImpl.OneKeyTemplateTaskImpl) it.next();
            Intrinsics.checkNotNull(path);
            oneKeyTemplateTaskImpl.getClass();
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(e, "e");
            OneKeySchedulerImpl oneKeySchedulerImpl = oneKeyTemplateTaskImpl.LJI;
            synchronized (oneKeySchedulerImpl.LJIIIIZZ) {
                if (((CopyOnWriteArrayList) oneKeyTemplateTaskImpl.LJ).contains(path)) {
                    ((CopyOnWriteArrayList) oneKeySchedulerImpl.LJIIIIZZ).remove(oneKeyTemplateTaskImpl);
                    C1876390yos.LIZIZ(ProfileManager.VERSION, "0", String.valueOf(System.currentTimeMillis() - oneKeyTemplateTaskImpl.LJFF), e.getMessage());
                    AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0ypD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1876590ypC interfaceC1876590ypC = oneKeyTemplateTaskImpl.LIZJ;
                            ErrorState errorState = ErrorState.RECOMMEND_BIM_ERROR;
                            int i = iIntValue;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(path);
                            sb.append(" BIM error: ");
                            sb.append(e.getMessage());
                            interfaceC1876590ypC.LIZLLL(errorState, i, StringBuilderCache.release(sb), null);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("error:");
                            sb2.append(path);
                            sb2.append(' ');
                            C1876530yp6.LIZ("OneKey", StringBuilderCache.release(sb2));
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 0, insn: 0x00ca: IGET (r3 I:java.lang.Object) = (r0 I:kotlin.jvm.internal.ALambdaS162S1100000_37) (LINE:33947850) kotlin.jvm.internal.ALambdaS162S1100000_37.l1 java.lang.Object, block:B:16:0x00ad */
    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.internal.ALambdaS162S1100000_37] */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS162S1100000_37 aLambdaS162S1100000_37, Object obj) {
        ?? r0;
        String str;
        Response response = (Response) obj;
        try {
            if (response.isSucceed()) {
                SlcLogUtil.INSTANCE.d(new ALambdaS510S0200000_37(aLambdaS162S1100000_37, response, 4));
                byte[] bArrProvideBytes = response.provideBytes();
                if (bArrProvideBytes != null) {
                    Charset charsetForName = Charset.forName("utf-8");
                    Intrinsics.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(\"utf-8\")");
                    str = new String(bArrProvideBytes, charsetForName);
                } else {
                    str = null;
                }
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    ((Function1) aLambdaS162S1100000_37.l1).invoke(new C1896810zLo(str, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, response, false, 46));
                } else {
                    Function1 function1 = (Function1) aLambdaS162S1100000_37.l1;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("读取内容失败:");
                    sb.append(aLambdaS162S1100000_37.s0);
                    sb.append(",jsonStr:");
                    sb.append(str);
                    function1.invoke(new C1896810zLo(null, StringBuilderCache.release(sb), 0 == true ? 1 : 0, "read_content", response, false, 37));
                }
            } else {
                SlcLogUtil.INSTANCE.e(new ALambdaS510S0200000_37(aLambdaS162S1100000_37, response, 5));
                Function1 function12 = (Function1) aLambdaS162S1100000_37.l1;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("response failed:");
                sb2.append(aLambdaS162S1100000_37.s0);
                function12.invoke(new C1896810zLo(null, StringBuilderCache.release(sb2), 0 == true ? 1 : 0, "response_err", response, false, 37));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.sl.ext2.tem.ge.loa.SlcGeckoLoaderHelper$doGetGeckoResourceAsync$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            SlcLogUtil.INSTANCE.e(new ALambdaS510S0200000_37(th, response, 6));
            SlcDebug.ensureNotReachHere(th, th.getMessage());
            Function1 function13 = (Function1) r0.l1;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("请求失败:");
            sb3.append(r0.s0);
            function13.invoke(new C1896810zLo(null, StringBuilderCache.release(sb3), th, "request_unknown_err", 0 == true ? 1 : 0, false, 49));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(String str, Throwable th, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(String str, Function1 function1, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(String str, SlcTemplateLoadContext slcTemplateLoadContext, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = slcTemplateLoadContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(String str, Object obj, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(String str, Ref.ObjectRef objectRef, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(String str, C207526162n c207526162n, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c207526162n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(String str, ImageInfo imageInfo, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = imageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1100000_37(String str, NodeHolder nodeHolder, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = nodeHolder;
    }
}
