package kotlin.jvm.internal;

import X.C0ZOR;
import X.C0ZOS;
import X.C1573505z8;
import X.C902110ZKk;
import X.C949970aie;
import X.InterfaceC905600ZXv;
import android.widget.ImageView;
import com.bytedance.ad.common.trace.impl.common.CommonTraceImpl;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.PlayerEventHub;
import com.bytedance.android.livesdk.player.vr.BaseVrStateManager;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.RelaxInstance;
import com.relax.relaxframework.RxCustomElementImpl;
import com.relax.runtime.gen.GlobalEventCallback;
import com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel;
import com.ss.videoarch.liveplayer.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS151S1200000_22;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS151S1200000_22 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S1200000_22(LivePlayerClient livePlayerClient, String str, w wVar, int i) {
        super(0);
        this.$t = i;
        this.l2 = livePlayerClient;
        this.s0 = str;
        this.l1 = wVar;
    }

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS151S1200000_22 aLambdaS151S1200000_22) {
        CommonTraceImpl commonTraceImpl = (CommonTraceImpl) aLambdaS151S1200000_22.l2;
        String str = aLambdaS151S1200000_22.s0;
        JSONObject jSONObject = (JSONObject) aLambdaS151S1200000_22.l1;
        commonTraceImpl.LIZIZ();
        if (!commonTraceImpl.LJI.containsKey(str)) {
            commonTraceImpl.LJI.put(str, jSONObject);
            commonTraceImpl.LJIIIIZZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS151S1200000_22 aLambdaS151S1200000_22) {
        String str = aLambdaS151S1200000_22.s0;
        final Function1 function1 = (Function1) aLambdaS151S1200000_22.l1;
        GlobalEventCallback globalEventCallback = new GlobalEventCallback() { // from class: X.0ai4
            @Override // com.relax.runtime.gen.GlobalEventCallback
            public final void invoke(Object obj) {
                ALambdaS151S1200000_22.lambda$semisugar$invoke$lambda$0$0$0(function1, obj);
            }
        };
        Object obj = aLambdaS151S1200000_22.l2;
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getGlobalEventEmitter().LIZ(str, globalEventCallback, obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS151S1200000_22 aLambdaS151S1200000_22) {
        RelaxFrameworkKt.LJJIIZ((RelaxInstance) aLambdaS151S1200000_22.l1, new ALambdaS198S1100000_22(aLambdaS151S1200000_22.s0, (String) aLambdaS151S1200000_22.l2, (Function1<Object, Unit>) 9));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS151S1200000_22 aLambdaS151S1200000_22) {
        ((C949970aie) aLambdaS151S1200000_22.l2).LIZIZ.getGlobalEventEmitter().LIZIZ(aLambdaS151S1200000_22.s0, (GlobalEventCallback) aLambdaS151S1200000_22.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS151S1200000_22 aLambdaS151S1200000_22) {
        JSONObject jSONObjectRemove = ((CommonTraceImpl) aLambdaS151S1200000_22.l2).LJI.remove(aLambdaS151S1200000_22.s0);
        if (jSONObjectRemove != null) {
            Function1 function1 = (Function1) aLambdaS151S1200000_22.l1;
            if (function1 != null) {
                function1.invoke(jSONObjectRemove);
            }
            CommonTraceImpl commonTraceImpl = (CommonTraceImpl) aLambdaS151S1200000_22.l2;
            commonTraceImpl.LJIIIZ.sendAppLog(commonTraceImpl.LJIIIIZZ, jSONObjectRemove);
        }
        ((CommonTraceImpl) aLambdaS151S1200000_22.l2).LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS151S1200000_22 aLambdaS151S1200000_22) {
        Function1 function1;
        JSONObject jSONObjectRemove = ((CommonTraceImpl) aLambdaS151S1200000_22.l2).LJI.remove(aLambdaS151S1200000_22.s0);
        if (jSONObjectRemove != null && (function1 = (Function1) aLambdaS151S1200000_22.l1) != null) {
            function1.invoke(jSONObjectRemove);
        }
        ((CommonTraceImpl) aLambdaS151S1200000_22.l2).LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS151S1200000_22 aLambdaS151S1200000_22) {
        JSONObject jSONObject;
        CommonTraceImpl commonTraceImpl = (CommonTraceImpl) aLambdaS151S1200000_22.l2;
        String str = aLambdaS151S1200000_22.s0;
        Function1 function1 = (Function1) aLambdaS151S1200000_22.l1;
        commonTraceImpl.LIZIZ();
        if (commonTraceImpl.LJI.containsKey(str) && (jSONObject = commonTraceImpl.LJI.get(str)) != null) {
            function1.invoke(jSONObject);
            commonTraceImpl.LJIIIIZZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS151S1200000_22 aLambdaS151S1200000_22) {
        String str = (String) ((Function0) aLambdaS151S1200000_22.l1).invoke();
        long j = ((RxCustomElementImpl) aLambdaS151S1200000_22.l2).LIZ;
        String str2 = aLambdaS151S1200000_22.s0;
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getRendererFunction().LJJLIIIJL(j, str2, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS151S1200000_22 aLambdaS151S1200000_22) {
        PlayerEventHub playerEventHub = ((LivePlayerClient) aLambdaS151S1200000_22.l2).getPlayerContext().f;
        LivePlayerClient livePlayerClient = (LivePlayerClient) aLambdaS151S1200000_22.l2;
        String str = aLambdaS151S1200000_22.s0;
        w wVar = (w) aLambdaS151S1200000_22.l1;
        InterfaceC905600ZXv spmLogger = livePlayerClient.getSpmLogger();
        if (spmLogger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onError() error : ");
            sb.append(str);
            spmLogger.logPlayerClient(StringBuilderCache.release(sb), null, true, "");
        }
        if (wVar.LIZ != -4) {
            playerEventHub.LJIILIIL.LIZ(Boolean.TRUE, "LivePlayerClient onError()");
            if (Intrinsics.areEqual(playerEventHub.LJIIJ.getValue(), Boolean.FALSE)) {
                playerEventHub.LJIIIZ.setValue(str);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS151S1200000_22 r6) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.FeedSearchComponentFontModeV3Exp.LIZ()
            r5 = 1
            if (r0 == 0) goto L79
            X.19cc r1 = X.C21620319cc.LIZIZ
            boolean r0 = r1.LJ()
            if (r0 == 0) goto L79
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel r0 = (com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel) r0
            java.lang.Object r4 = r6.l2
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r0.getClass()
            X.0bgk r1 = r1.LJFF()
            com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode.SCALE_130
            if (r1 != r0) goto L58
            r3 = 18
            if (r4 == 0) goto L58
            android.view.ViewGroup$LayoutParams r2 = r4.getLayoutParams()
            if (r2 == 0) goto L3f
            float r1 = (float) r3
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r5, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r2.height = r0
        L3f:
            android.view.ViewGroup$LayoutParams r2 = r4.getLayoutParams()
            if (r2 == 0) goto L58
            float r1 = (float) r3
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r5, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r2.width = r0
        L58:
            com.bytedance.lighten.core.converter.BaseImageUrlModel r3 = new com.bytedance.lighten.core.converter.BaseImageUrlModel
            java.lang.String[] r2 = new java.lang.String[r5]
            r1 = 0
            java.lang.String r0 = r6.s0
            r2[r1] = r0
            java.util.ArrayList r0 = kotlin.collections.CollectionsKt.arrayListOf(r2)
            r3.<init>(r0)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r3)
            java.lang.Object r0 = r6.l2
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r1.intoImageView(r0)
            r1.display()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L79:
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel r0 = (com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel) r0
            int r4 = r0.LJIIJJI()
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel r0 = (com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel) r0
            int r3 = r0.LJIILIIL()
            r2 = -1
            if (r4 == r2) goto L9e
            java.lang.Object r1 = r6.l2
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            boolean r0 = r1 instanceof android.widget.ImageView
            if (r0 == 0) goto L9e
            if (r1 == 0) goto L9e
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            if (r0 == 0) goto L9e
            r0.height = r4
        L9e:
            if (r3 == r2) goto L58
            java.lang.Object r1 = r6.l2
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            boolean r0 = r1 instanceof android.widget.ImageView
            if (r0 == 0) goto L58
            if (r1 == 0) goto L58
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            if (r0 == 0) goto L58
            r0.width = r3
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS151S1200000_22.invoke$10(kotlin.jvm.internal.ALambdaS151S1200000_22):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS151S1200000_22 aLambdaS151S1200000_22) {
        JSONObject jSONObject;
        String str;
        String str2;
        InterfaceC905600ZXv spmLogger;
        ILivePlayerHostService iLivePlayerHostServiceHostService;
        String str3 = aLambdaS151S1200000_22.s0;
        if (str3 != null) {
            LivePlayerClient livePlayerClient = (LivePlayerClient) aLambdaS151S1200000_22.l2;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS151S1200000_22.l1;
            Boolean bool = livePlayerClient.seiJsonOptimizeEnable;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2) && !Intrinsics.areEqual(livePlayerClient.seiCacheOptimizeEnable, bool2) && objectRef.element != 0 && (iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService()) != null) {
                iLivePlayerHostServiceHostService.writeToSeiJsonCache(str3, (JSONObject) objectRef.element);
            }
        }
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        if (((PlayerMonitorConfig) livePlayerService.getConfig(PlayerMonitorConfig.class)).getEnableSeiLogger() && (spmLogger = ((LivePlayerClient) aLambdaS151S1200000_22.l2).getSpmLogger()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSeiUpdate: ");
            sb.append(aLambdaS151S1200000_22.s0);
            spmLogger.logPlayerClient(StringBuilderCache.release(sb), null, true, "sei");
        }
        if (((LivePlayerClient) aLambdaS151S1200000_22.l2).isVrLive() && (str2 = aLambdaS151S1200000_22.s0) != null) {
            C0ZOR mVrStreamManager = ((LivePlayerClient) aLambdaS151S1200000_22.l2).getMVrStreamManager();
            mVrStreamManager.getClass();
            if (mVrStreamManager.LIZJ(str2)) {
                boolean zLIZ = BaseVrStateManager.LIZ(mVrStreamManager.LIZIZ(str2));
                if (!Intrinsics.areEqual(Boolean.valueOf(zLIZ), mVrStreamManager.LIZLLL)) {
                    mVrStreamManager.LIZLLL = Boolean.valueOf(zLIZ);
                    mVrStreamManager.LJ = 0L;
                } else if (mVrStreamManager.LJ < 3) {
                }
                mVrStreamManager.LJ++;
                if (zLIZ && !mVrStreamManager.LJFF) {
                    C0ZOS c0zos = mVrStreamManager.LIZJ;
                    if (c0zos != null) {
                        c0zos.onVrStreamEnable(true);
                    }
                } else {
                    C0ZOS c0zos2 = mVrStreamManager.LIZJ;
                    if (c0zos2 != null) {
                        c0zos2.onVrStreamEnable(false);
                    }
                }
            }
        }
        LivePlayerClient livePlayerClient2 = (LivePlayerClient) aLambdaS151S1200000_22.l2;
        if (livePlayerClient2.is6DofVrStream && (str = aLambdaS151S1200000_22.s0) != null) {
            livePlayerClient2.getMVrEffectManager().LJFF(str);
        }
        if (((LivePlayerClient) aLambdaS151S1200000_22.l2).getOuterPlayerContext().LJI == null) {
            ((LivePlayerClient) aLambdaS151S1200000_22.l2).getOuterPlayerContext().LJI = new C902110ZKk(aLambdaS151S1200000_22.s0);
        }
        Boolean bool3 = ((LivePlayerClient) aLambdaS151S1200000_22.l2).seiJsonOptimizeEnable;
        Boolean bool4 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool3, bool4)) {
            ((LivePlayerClient) aLambdaS151S1200000_22.l2).getOuterPlayerContext().LJII = new C1573505z8((JSONObject) ((Ref.ObjectRef) aLambdaS151S1200000_22.l1).element);
            ((LivePlayerClient) aLambdaS151S1200000_22.l2).getPlayerContext().f.LJII.setValue(((LivePlayerClient) aLambdaS151S1200000_22.l2).getOuterPlayerContext().LJII);
        }
        ((LivePlayerClient) aLambdaS151S1200000_22.l2).getPlayerContext().f.LJ.setValue(aLambdaS151S1200000_22.s0);
        if (((LivePlayerClient) aLambdaS151S1200000_22.l2).getPlayerContext().A == 0) {
            if (Intrinsics.areEqual(((LivePlayerClient) aLambdaS151S1200000_22.l2).seiJsonOptimizeEnable, bool4)) {
                JSONObject jSONObject2 = (JSONObject) ((Ref.ObjectRef) aLambdaS151S1200000_22.l1).element;
                if (jSONObject2 != null) {
                    LivePlayerClient livePlayerClient3 = (LivePlayerClient) aLambdaS151S1200000_22.l2;
                    livePlayerClient3.getPlayerContext().A = System.currentTimeMillis() - jSONObject2.optLong("ts");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("stream end to end : ");
                    sb2.append(livePlayerClient3.getPlayerContext().A);
                    LivePlayerClient.log$default(livePlayerClient3, StringBuilderCache.release(sb2), null, false, 6, null);
                }
            } else {
                String str4 = aLambdaS151S1200000_22.s0;
                if (str4 != null) {
                    LivePlayerClient livePlayerClient4 = (LivePlayerClient) aLambdaS151S1200000_22.l2;
                    try {
                        ILivePlayerHostService iLivePlayerHostServiceHostService2 = livePlayerService.hostService();
                        if (iLivePlayerHostServiceHostService2 == null || (jSONObject = iLivePlayerHostServiceHostService2.readSeiJsonCache(str4)) == null) {
                            jSONObject = new JSONObject(str4);
                        }
                        try {
                            livePlayerClient4.getPlayerContext().A = System.currentTimeMillis() - jSONObject.optLong("ts");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("stream end to end : ");
                            sb3.append(livePlayerClient4.getPlayerContext().A);
                            LivePlayerClient.log$default(livePlayerClient4, StringBuilderCache.release(sb3), null, false, 6, null);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.LivePlayerClient$onSeiUpdate$3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            LivePlayerClient.log$default(livePlayerClient4, e.toString(), null, false, 6, null);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.pl.LivePlayerClient$onSeiUpdate$3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static void lambda$semisugar$invoke$lambda$0$0$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS151S1200000_22(Function0 function0, Function0<String> function02, RxCustomElementImpl rxCustomElementImpl, String str) {
        super(0);
        this.$t = str;
        this.l1 = function0;
        this.l2 = function02;
        this.s0 = rxCustomElementImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS151S1200000_22(RelaxInstance relaxInstance, RelaxInstance relaxInstance2, String str, Function1<Object, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = relaxInstance;
        this.s0 = relaxInstance2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S1200000_22(SearchBarModel searchBarModel, ImageView imageView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchBarModel;
        this.l2 = imageView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS151S1200000_22(String str, String str2, Function1<Object, Unit> function1, Object obj) {
        super(0);
        this.$t = obj;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS151S1200000_22(String str, String str2, LivePlayerClient livePlayerClient, Ref.ObjectRef<JSONObject> objectRef) {
        super(0);
        this.$t = objectRef;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = livePlayerClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S1200000_22(CommonTraceImpl commonTraceImpl, String str, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l2 = commonTraceImpl;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S1200000_22(CommonTraceImpl commonTraceImpl, String str, Function1 function1, int i) {
        super(0);
        this.$t = i;
        this.l2 = commonTraceImpl;
        this.s0 = str;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S1200000_22(C949970aie c949970aie, String str, GlobalEventCallback globalEventCallback, int i) {
        super(0);
        this.$t = i;
        this.l2 = c949970aie;
        this.s0 = str;
        this.l1 = globalEventCallback;
    }
}
