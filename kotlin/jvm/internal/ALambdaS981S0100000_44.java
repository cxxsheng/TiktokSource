package kotlin.jvm.internal;

import X.AnonymousClass1919;
import X.C0UGP;
import X.C1075280dyl;
import X.C146D;
import X.C18DD;
import X.C18MI;
import X.C18NE;
import X.C18TJ;
import X.C18UK;
import X.C18UY;
import X.C18YD;
import X.C191A;
import X.C191O;
import X.C191P;
import X.C193P;
import X.C193Z;
import X.C194O;
import X.C21286518Bw;
import X.C21330518Su;
import X.C21333018Tt;
import X.C21339218Wd;
import X.C21340918Wu;
import X.C21341018Wv;
import X.C21420418lT;
import X.C21504918z6;
import X.C215362199x;
import X.C21588019Tv;
import X.C21588119Tw;
import X.C2196101AqT;
import X.C2227308hI;
import X.C400320Fg3;
import X.C557801zh;
import X.C565940M1l;
import X.InterfaceC1681770tky;
import X.InterfaceC1892800zFL;
import X.InterfaceC21293718Eq;
import X.InterfaceC21350518aC;
import X.InterfaceC21506818zP;
import X.InterfaceC21510018zv;
import X.InterfaceC21589019Uf;
import Y.ACListenerS42S0100000_4;
import Y.ARunnableS380S0100000_44;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.ShowState;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.salamander.anniex.UriQueryView;
import com.ss.android.ad.splash.core.realtime.SplashAdRealtimeManager;
import com.ss.android.ad.splash.core.realtime.SplashRealtimeState;
import com.ss.android.ad.splash.core.ui.interact.SplashAdInteractView;
import com.ss.android.mannor.component.ugen.MannorUgenDelegate;
import com.ss.android.mannor_data.route.AdRouterParams;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationLinkComponent;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationStateContext;
import com.ss.android.ugc.aweme.ad.similaradvert.multimaterialadvert.AdMultiMaterialComponent;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.redpacket.panel.RedPacketDetailPanel;
import com.ss.android.ugc.aweme.base.redpacket.panel.RedPacketDialogPanel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.button.AdNewNativeButtonComponent;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.componentutils.NewConvertAreaUtils;
import com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent;
import com.ss.android.ugc.aweme.commercialize.playfun.AdPlayFunComponent;
import com.ss.android.ugc.aweme.commercialize.playfun.AdPlayFunView;
import com.ss.android.ugc.aweme.commercialize.views.AdProgressButton;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemePlayFunModel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.profile.widget.cornermanager.ProfileHolderCornerManager;
import com.ss.android.ugc.aweme.search.vision.result.lynx.LynxPhotoSearchResult;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.ChapterInfo;
import com.tt.miniapphost.ad.ipc.AdIpcActivity;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes40.dex */
public class ALambdaS981S0100000_44 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(C21286518Bw c21286518Bw, int i) {
        super(2);
        this.$t = i;
        this.l0 = c21286518Bw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(C18DD c18dd, int i) {
        super(2);
        this.$t = i;
        this.l0 = c18dd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(ShowState showState, int i) {
        super(2);
        this.$t = i;
        this.l0 = showState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(SplashAdInteractView splashAdInteractView, int i) {
        super(2);
        this.$t = i;
        this.l0 = splashAdInteractView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(MannorUgenDelegate mannorUgenDelegate, int i) {
        super(2);
        this.$t = i;
        this.l0 = mannorUgenDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(RedPacketDetailPanel redPacketDetailPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = redPacketDetailPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(RedPacketDialogPanel redPacketDialogPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = redPacketDialogPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(AbsLynxAdButtonViewComponent absLynxAdButtonViewComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = absLynxAdButtonViewComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS981S0100000_44(ProfileHolderCornerManager profileHolderCornerManager, ProfileHolderCornerManager<ProtocolContext> profileHolderCornerManager2) {
        super(2);
        this.$t = profileHolderCornerManager2;
        this.l0 = profileHolderCornerManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(LynxPhotoSearchResult lynxPhotoSearchResult, int i) {
        super(2);
        this.$t = i;
        this.l0 = lynxPhotoSearchResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(AtomicInteger atomicInteger, int i) {
        super(2);
        this.$t = i;
        this.l0 = atomicInteger;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS981S0100000_44(Function2 function2, Function2<? super C21330518Su, ? super Boolean, Unit> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            default:
                return null;
        }
    }

    public static void lambda$semisugar$invoke$lambda$0$0$0(AtomicInteger atomicInteger) {
        C18YD c18ydLIZIZ;
        if (!Intrinsics.areEqual(atomicInteger, SplashAdRealtimeManager.LJ)) {
            C21340918Wu.LIZ("SplashAdRealtimeTask切回主线程后状态机被重置");
            return;
        }
        if (SplashAdRealtimeManager.LIZIZ == null || !atomicInteger.compareAndSet(SplashRealtimeState.PENDING.getValue(), SplashRealtimeState.ACTION.getValue())) {
            return;
        }
        if (SplashAdRealtimeManager.LIZLLL) {
            c18ydLIZIZ = SplashAdRealtimeManager.LIZIZ(SplashAdRealtimeManager.LIZJ);
            C21339218Wd c21339218WdLIZ = C21341018Wv.LIZ();
            boolean z = true;
            if (c21339218WdLIZ != null) {
                c21339218WdLIZ.LJIIL = 1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("实时结束场景一：在挑选后，N毫秒前实时返回，广告是否为空");
            if (c18ydLIZIZ != null) {
                z = false;
            }
            sb.append(z);
            C21340918Wu.LIZ(StringBuilderCache.release(sb));
        } else {
            c18ydLIZIZ = SplashAdRealtimeManager.LJFF;
        }
        SplashAdRealtimeManager.LJI(c18ydLIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(AdIndicationLinkComponent adIndicationLinkComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = adIndicationLinkComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(AdPlayFunComponent adPlayFunComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = adPlayFunComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(AdMultiMaterialComponent adMultiMaterialComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = adMultiMaterialComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(InterfaceC21350518aC interfaceC21350518aC, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC21350518aC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(AdNewNativeButtonComponent adNewNativeButtonComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = adNewNativeButtonComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(C146D c146d, int i) {
        super(2);
        this.$t = i;
        this.l0 = c146d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(ChapterListDialogFragment chapterListDialogFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = chapterListDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS981S0100000_44(InterfaceC21506818zP interfaceC21506818zP, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC21506818zP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        ((InterfaceC21350518aC) aLambdaS981S0100000_44.l0).LIZIZ(((Number) obj).floatValue(), ((Number) obj2).floatValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        ((Number) obj2).longValue();
        C215362199x.LIZ.getClass();
        C215362199x.LIZIZ.remove("scroll_to_next_video");
        ((AdMultiMaterialComponent) aLambdaS981S0100000_44.l0).LJJLIIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        Drawable drawable = (Drawable) obj2;
        DuxImageView duxImageView = ((RedPacketDetailPanel) aLambdaS981S0100000_44.l0).LJI;
        if (duxImageView != null) {
            duxImageView.setBackground(drawable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        Drawable drawable = (Drawable) obj2;
        DuxAvatar duxAvatar = ((RedPacketDetailPanel) aLambdaS981S0100000_44.l0).LJIIIIZZ;
        if (duxAvatar != null) {
            duxAvatar.setAvatar(drawable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        Drawable drawable = (Drawable) obj2;
        DuxImageView duxImageView = ((RedPacketDialogPanel) aLambdaS981S0100000_44.l0).LJI;
        if (duxImageView != null) {
            duxImageView.setBackground(drawable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        AdProgressButton adProgressButton;
        ((Number) obj2).longValue();
        AdNewNativeButtonComponent adNewNativeButtonComponent = (AdNewNativeButtonComponent) aLambdaS981S0100000_44.l0;
        if (adNewNativeButtonComponent.f && (adProgressButton = adNewNativeButtonComponent.E) != null) {
            adProgressButton.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        String str = (String) obj2;
        if (!((Boolean) obj).booleanValue()) {
            if (str == null) {
                str = "组件加载失败";
            }
            NewConvertAreaUtils.LIZIZ((C146D) aLambdaS981S0100000_44.l0, str);
            C21420418lT.LIZ((C146D) aLambdaS981S0100000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        String str = (String) obj2;
        if (!((Boolean) obj).booleanValue()) {
            MannorVideoComponent.V0--;
            C146D c146d = (C146D) aLambdaS981S0100000_44.l0;
            if (str == null) {
                str = "组件加载失败";
            }
            C191P.LJIIIIZZ(c146d, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        C21330518Su model = (C21330518Su) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(model, "model");
        ((Function2) aLambdaS981S0100000_44.l0).invoke(model, Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        String str = (String) obj2;
        if (!((Boolean) obj).booleanValue()) {
            MannorVideoComponent.V0--;
            C146D c146d = (C146D) aLambdaS981S0100000_44.l0;
            if (str == null) {
                str = "组件加载失败";
            }
            C191O.LJ(c146d, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        String str = (String) obj2;
        if (!((Boolean) obj).booleanValue()) {
            C146D c146d = (C146D) aLambdaS981S0100000_44.l0;
            if (str == null) {
                str = "组件加载失败";
            }
            AnonymousClass1919.LIZ(c146d, str);
            C21420418lT.LIZ((C146D) aLambdaS981S0100000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        String str = (String) obj2;
        if (!((Boolean) obj).booleanValue()) {
            C146D c146d = (C146D) aLambdaS981S0100000_44.l0;
            if (str == null) {
                str = "组件加载失败";
            }
            AnonymousClass1919.LIZ(c146d, str);
            C21420418lT.LIZ((C146D) aLambdaS981S0100000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        String str = (String) obj2;
        if (!((Boolean) obj).booleanValue()) {
            C146D c146d = (C146D) aLambdaS981S0100000_44.l0;
            if (str == null) {
                str = "组件加载失败";
            }
            C191A.LIZ(c146d, str, "review_card");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        ((Number) obj2).longValue();
        C194O c194o = ((AbsLynxAdButtonViewComponent) aLambdaS981S0100000_44.l0).F;
        if (c194o != null) {
            c194o.run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Function2) aLambdaS981S0100000_44.l0).invoke(Boolean.valueOf(zBooleanValue), (C2196101AqT) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((Context) obj2, "<unused var>");
        AdIpcActivity.openMannorSchemaWithSnapshot((BdpAppContext) aLambdaS981S0100000_44.l0, (AdRouterParams) obj);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        ((LynxPhotoSearchResult) aLambdaS981S0100000_44.l0).sendScrollEvent(((Number) obj).floatValue(), ((Number) obj2).floatValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        ((C18DD) aLambdaS981S0100000_44.l0).LJIIIIZZ(((Number) obj).floatValue(), ((Number) obj2).floatValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        ImageView setImageAsync = (ImageView) obj;
        Drawable drawable = (Drawable) obj2;
        Intrinsics.checkNotNullParameter(setImageAsync, "$this$setImageAsync");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        ((SplashAdInteractView) aLambdaS981S0100000_44.l0).l.setImageDrawable(drawable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        AdIndicationStateContext stateContext;
        C193Z c193z;
        ((Number) obj2).longValue();
        C193P c193p = ((AdIndicationLinkComponent) aLambdaS981S0100000_44.l0).A;
        if (c193p != null && (stateContext = c193p.getStateContext()) != null && (c193z = stateContext.LJJIJ.get(stateContext.LJ)) != null) {
            c193z.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        String str = (String) obj2;
        if (!((Boolean) obj).booleanValue()) {
            C146D c146d = (C146D) aLambdaS981S0100000_44.l0;
            if (str == null) {
                str = "组件加载失败";
            }
            C191A.LIZ(c146d, str, "feed");
            C21420418lT.LIZ((C146D) aLambdaS981S0100000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        String str = (String) obj2;
        if (!((Boolean) obj).booleanValue()) {
            C146D c146d = (C146D) aLambdaS981S0100000_44.l0;
            if (str == null) {
                str = "组件加载失败";
            }
            C191A.LIZ(c146d, str, "feed");
            C21420418lT.LIZ((C146D) aLambdaS981S0100000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        String str = (String) obj2;
        if (!((Boolean) obj).booleanValue()) {
            C146D c146d = (C146D) aLambdaS981S0100000_44.l0;
            if (str == null) {
                str = "组件加载失败";
            }
            C191A.LIZ(c146d, str, "support_area");
            C21420418lT.LIZ((C146D) aLambdaS981S0100000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        C21330518Su model = (C21330518Su) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(model, "model");
        if (!zBooleanValue) {
            C18TJ.LJFF(model.LIZLLL, true);
            C18NE.LIZ(new C18MI("ENTRY", model.LIZIZ));
        }
        ((Function2) aLambdaS981S0100000_44.l0).invoke(model, Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        int iIndexOf = ((ProfileHolderCornerManager) aLambdaS981S0100000_44.l0).LIZIZ.indexOf(((InterfaceC21293718Eq) obj).getToken());
        int iIndexOf2 = ((ProfileHolderCornerManager) aLambdaS981S0100000_44.l0).LIZIZ.indexOf(((InterfaceC21293718Eq) obj2).getToken());
        if (iIndexOf < 0) {
            return 1;
        }
        if (iIndexOf2 < 0) {
            return -1;
        }
        return Integer.valueOf(iIndexOf - iIndexOf2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object value, Object obj) {
        String strValueOf;
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(key, "key");
        if (value instanceof UriQueryView) {
            strValueOf = ((UriQueryView) value).LIZJ().LIZLLL();
        } else {
            strValueOf = String.valueOf(value);
        }
        C21286518Bw c21286518Bw = (C21286518Bw) aLambdaS981S0100000_44.l0;
        Intrinsics.checkNotNull(strValueOf);
        c21286518Bw.LJ(key, strValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        IComponentView iComponentViewLJIIJ;
        float fFloatValue;
        String text = (String) obj;
        Float f = (Float) obj2;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC21510018zv interfaceC21510018zv = ((MannorUgenDelegate) aLambdaS981S0100000_44.l0).LIZLLL;
        if (interfaceC21510018zv != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null) {
            if (f == null) {
                fFloatValue = 0.0f;
            } else {
                fFloatValue = f.floatValue();
            }
            iComponentViewLJIIJ.changeUGProgressBarText("action_button_type0", Float.valueOf(fFloatValue), text);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        InterfaceC1681770tky interfaceC1681770tky;
        IBaseListFragmentPanel iBaseListFragmentPanelLl;
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        ShowState showState = (ShowState) aLambdaS981S0100000_44.l0;
        C18UK c18uk = showState.LIZJ.LIZIZ;
        c18uk.LJIIIIZZ = fFloatValue;
        c18uk.LJIIIZ = fFloatValue2;
        ShowState.LJIJJ(showState, "fast_transit", null, "slide_skip", 2);
        showState.LIZJ.LIZIZ(5, showState.LJJI);
        ActivityResultCaller activityResultCallerLIZIZ = showState.LIZLLL.LIZIZ();
        if ((activityResultCallerLIZIZ instanceof InterfaceC1681770tky) && (interfaceC1681770tky = (InterfaceC1681770tky) activityResultCallerLIZIZ) != null && (iBaseListFragmentPanelLl = interfaceC1681770tky.Ll()) != null && iBaseListFragmentPanelLl.getItemCount() > 1) {
            EventBusWrapper.post(new C0UGP());
            C18UY.LJII("slideup_skip", showState.LIZJ.LIZIZ, showState.LJJI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        List<C21333018Tt> list = (List) obj2;
        Lazy lazy = SplashAdRealtimeManager.LIZ;
        if (!Intrinsics.areEqual((AtomicInteger) aLambdaS981S0100000_44.l0, SplashAdRealtimeManager.LJ)) {
            C21340918Wu.LIZ("SplashAdRealtimeTask返回后状态机被重置");
        } else {
            SplashAdRealtimeManager.LIZLLL = zBooleanValue;
            C21339218Wd c21339218WdLIZ = C21341018Wv.LIZ();
            if (c21339218WdLIZ != null) {
                c21339218WdLIZ.LJFF = zBooleanValue;
            }
            if (zBooleanValue) {
                if (list != null && !list.isEmpty()) {
                    C21339218Wd c21339218WdLIZ2 = C21341018Wv.LIZ();
                    if (c21339218WdLIZ2 != null) {
                        c21339218WdLIZ2.LJIJJ = 1;
                    }
                } else {
                    C21339218Wd c21339218WdLIZ3 = C21341018Wv.LIZ();
                    if (c21339218WdLIZ3 != null) {
                        c21339218WdLIZ3.LJIJJ = 0;
                    }
                }
            } else {
                C21339218Wd c21339218WdLIZ4 = C21341018Wv.LIZ();
                if (c21339218WdLIZ4 != null) {
                    c21339218WdLIZ4.LJIJI = 1;
                }
            }
            SplashAdRealtimeManager.LIZJ = list;
            if (((AtomicInteger) aLambdaS981S0100000_44.l0).compareAndSet(SplashRealtimeState.ASYNC_RESPONSE.getValue(), SplashRealtimeState.PENDING.getValue())) {
                C565940M1l.LIZIZ(new ARunnableS380S0100000_44((AtomicInteger) aLambdaS981S0100000_44.l0, 12));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        if (zBooleanValue && ((InterfaceC21506818zP) aLambdaS981S0100000_44.l0).LJIIIIZZ() && !((InterfaceC21506818zP) aLambdaS981S0100000_44.l0).LJII()) {
            ((InterfaceC21506818zP) aLambdaS981S0100000_44.l0).render();
            C21504918z6.LIZLLL("Mannor_SDK_Mannor_Manager", Intrinsics.stringPlus("prerender component id is ", ((InterfaceC21506818zP) aLambdaS981S0100000_44.l0).getType()));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prerender pre-create component view result: ");
        sb.append(zBooleanValue);
        sb.append(", reason: ");
        sb.append((Object) str);
        C557801zh.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        ((Number) obj2).longValue();
        AdIndicationLinkComponent adIndicationLinkComponent = (AdIndicationLinkComponent) aLambdaS981S0100000_44.l0;
        C193P c193p = adIndicationLinkComponent.A;
        if (c193p != null) {
            AdIndicationStateContext adIndicationStateContext = c193p.h;
            Collection<C193Z> collectionValues = adIndicationStateContext.LJJIJ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                ((C193Z) it.next()).LJ();
            }
            adIndicationStateContext.LJIIL.setVisibility(8);
            adIndicationStateContext.LJIILIIL.setVisibility(8);
            adIndicationStateContext.LJIILJJIL.setVisibility(8);
            adIndicationStateContext.LJIILLIIL.setVisibility(8);
            adIndicationStateContext.LJIIZILJ.setVisibility(8);
            adIndicationStateContext.LJIJJ.setVisibility(8);
            adIndicationStateContext.LJIJJLI.setVisibility(8);
            adIndicationStateContext.LJIJ.setVisibility(8);
            adIndicationStateContext.LJJI.setVisibility(8);
            adIndicationStateContext.LJJII.setVisibility(8);
            adIndicationStateContext.LJJIFFI.setVisibility(8);
            adIndicationStateContext.LJJIIJ.setVisibility(8);
            adIndicationStateContext.LJ = "IdleState";
            C193Z c193z = adIndicationStateContext.LJJIJ.get("IdleState");
            if (c193z != null) {
                c193z.LIZIZ();
            }
        }
        adIndicationLinkComponent.LJJLIIIJLJLI("instruction");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        View view;
        String eventType;
        String str;
        int size;
        boolean zHK;
        List<ChapterInfo> moreChapterList;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1075280dyl bean = (C1075280dyl) obj2;
        Intrinsics.checkNotNullParameter(bean, "bean");
        ChapterListDialogFragment chapterListDialogFragment = (ChapterListDialogFragment) aLambdaS981S0100000_44.l0;
        chapterListDialogFragment.chapterDialogDismissBean.LIZ = bean.LIZ;
        boolean zZH = false;
        if (zBooleanValue) {
            if (bean.LIZ == 1) {
                chapterListDialogFragment.updateDialogShowStatus("4");
            } else {
                chapterListDialogFragment.updateDialogShowStatus("5");
            }
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            VideoItemParams videoItemParams = ((ChapterListDialogFragment) aLambdaS981S0100000_44.l0).videoItemParams;
            String aid = null;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            Aweme aweme = ((ChapterListDialogFragment) aLambdaS981S0100000_44.l0).aweme;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            ChapterListDialogFragment chapterListDialogFragment2 = (ChapterListDialogFragment) aLambdaS981S0100000_44.l0;
            String str2 = chapterListDialogFragment2.dialogShowStatus;
            C21588119Tw c21588119Tw = chapterListDialogFragment2.chapterListDialogParams;
            if (c21588119Tw == null || (str = c21588119Tw.LJII) == null) {
                str = "";
            }
            Aweme aweme2 = chapterListDialogFragment2.aweme;
            if (aweme2 != null && (moreChapterList = aweme2.getMoreChapterList()) != null) {
                size = ((ArrayList) C400320Fg3.LIZ(moreChapterList)).size();
            } else {
                size = 0;
            }
            InterfaceC21589019Uf interfaceC21589019Uf = ((ChapterListDialogFragment) aLambdaS981S0100000_44.l0).chapterListFragment;
            if (interfaceC21589019Uf != null) {
                zHK = interfaceC21589019Uf.hK();
            } else {
                zHK = false;
            }
            InterfaceC21589019Uf interfaceC21589019Uf2 = ((ChapterListDialogFragment) aLambdaS981S0100000_44.l0).chapterListFragment;
            if (interfaceC21589019Uf2 != null) {
                zZH = interfaceC21589019Uf2.zH();
            }
            int currentHeightType = ((ChapterListDialogFragment) aLambdaS981S0100000_44.l0).getCurrentHeightType();
            Aweme aweme3 = ((ChapterListDialogFragment) aLambdaS981S0100000_44.l0).aweme;
            c21588019Tv.getClass();
            C21588019Tv.LJIIIIZZ(eventType, aid, str2, str, size, zHK, zZH, currentHeightType, aweme3);
            ((ChapterListDialogFragment) aLambdaS981S0100000_44.l0).updateChapterView();
        } else {
            Dialog dialog = chapterListDialogFragment.getDialog();
            if (dialog != null && dialog.isShowing() && (view = ((ChapterListDialogFragment) aLambdaS981S0100000_44.l0).clRecommendChapter) != null) {
                view.setVisibility(8);
            }
        }
        ChapterListDialogFragment chapterListDialogFragment3 = (ChapterListDialogFragment) aLambdaS981S0100000_44.l0;
        Aweme aweme4 = chapterListDialogFragment3.aweme;
        if (aweme4 != null) {
            Disposable disposable = ChapterUtil.LIZ;
            ChapterUtil.LJI(2, chapterListDialogFragment3.chapterDialogDismissBean.LIZ, aweme4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS981S0100000_44 r12, java.lang.Object r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS981S0100000_44.invoke$17(kotlin.jvm.internal.ALambdaS981S0100000_44, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS981S0100000_44 aLambdaS981S0100000_44, Object obj, Object obj2) {
        ((Number) obj2).longValue();
        AdPlayFunComponent adPlayFunComponent = (AdPlayFunComponent) aLambdaS981S0100000_44.l0;
        adPlayFunComponent.D = true;
        final AdPlayFunView adPlayFunView = adPlayFunComponent.C;
        if (adPlayFunView != null) {
            AwemePlayFunModel awemePlayFunModel = adPlayFunView.k;
            if (awemePlayFunModel != null) {
                SmartImageView smartImageView = adPlayFunView.b;
                SmartImageView smartImageView2 = null;
                if (smartImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eggImageView");
                    smartImageView = null;
                }
                smartImageView.setAlpha(1.0f);
                SmartImageView smartImageView3 = adPlayFunView.c;
                if (smartImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eggSecondImageView");
                    smartImageView3 = null;
                }
                smartImageView3.setAlpha(0.0f);
                String tips = awemePlayFunModel.getTips();
                if (tips != null) {
                    DmtTextView dmtTextView = adPlayFunView.d;
                    if (dmtTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("eggTitleView");
                        dmtTextView = null;
                    }
                    dmtTextView.setText(tips);
                }
                adPlayFunView.getStateContext().LJ.setClickable(adPlayFunView.getStateContext().LJFF());
                if (adPlayFunView.getStateContext().LJFF()) {
                    adPlayFunView.n = false;
                    adPlayFunView.o = false;
                    SmartImageView smartImageView4 = adPlayFunView.b;
                    if (smartImageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("eggImageView");
                        smartImageView4 = null;
                    }
                    smartImageView4.setAlpha(1.0f);
                    SmartImageView smartImageView5 = adPlayFunView.c;
                    if (smartImageView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("eggSecondImageView");
                        smartImageView5 = null;
                    }
                    smartImageView5.setAlpha(0.0f);
                    View view = adPlayFunView.e;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
                        view = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(adPlayFunView, CameraPositionSearchWaitTime.DEFAULT));
                    UrlModel startImage = awemePlayFunModel.getStartImage();
                    if (startImage != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(startImage));
                        lightenImageRequestBuilderLoad.callerId("AdPlayFunView");
                        SmartImageView smartImageView6 = adPlayFunView.b;
                        if (smartImageView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("eggImageView");
                            smartImageView6 = null;
                        }
                        lightenImageRequestBuilderLoad.into(smartImageView6);
                        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.1943
                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onFailed(Uri uri, View view2, Throwable th) {
                                if (view2 == null) {
                                    return;
                                }
                                AdPlayFunView adPlayFunView2 = adPlayFunView;
                                if (!adPlayFunView2.o) {
                                    adPlayFunView2.o = true;
                                    ThreadUtils.runOnUiThread(new C194C(adPlayFunView2));
                                }
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                                if (view2 == null) {
                                    return;
                                }
                                AdPlayFunView adPlayFunView2 = adPlayFunView;
                                if (adPlayFunView2.n) {
                                    adPlayFunView2.LIZIZ();
                                } else {
                                    adPlayFunView2.n = true;
                                }
                            }
                        });
                    }
                    UrlModel endImage = awemePlayFunModel.getEndImage();
                    if (endImage != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(endImage));
                        lightenImageRequestBuilderLoad2.callerId("AdPlayFunSecondView");
                        SmartImageView smartImageView7 = adPlayFunView.c;
                        if (smartImageView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("eggSecondImageView");
                        } else {
                            smartImageView2 = smartImageView7;
                        }
                        lightenImageRequestBuilderLoad2.into(smartImageView2);
                        lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
                        lightenImageRequestBuilderLoad2.LJJJJJ = new InterfaceC1892800zFL() { // from class: X.1944
                            public boolean LIZ;

                            @Override // X.InterfaceC1892800zFL
                            public final void onRequestCancellation(String str) {
                            }

                            @Override // X.InterfaceC1892800zFL
                            public final void onRequestStart(Uri uri, C1892360zEd c1892360zEd, Object obj3, String str, boolean z) {
                            }

                            @Override // X.InterfaceC1892800zFL
                            public final void onUltimateProducerReached(String str, String str2, boolean z) {
                            }

                            @Override // X.InterfaceC1892800zFL
                            public final void onRequestSuccess(Uri uri, C1892360zEd c1892360zEd, String str, boolean z) {
                                if (!this.LIZ) {
                                    this.LIZ = true;
                                    AdPlayFunView adPlayFunView2 = adPlayFunView;
                                    if (adPlayFunView2.n) {
                                        adPlayFunView2.LIZIZ();
                                    } else {
                                        adPlayFunView2.n = true;
                                    }
                                }
                            }

                            @Override // X.InterfaceC1892800zFL
                            public final void onRequestFailure(Uri uri, C1892360zEd c1892360zEd, String str, Throwable th, boolean z) {
                                AdPlayFunView adPlayFunView2 = adPlayFunView;
                                if (!adPlayFunView2.o) {
                                    adPlayFunView2.o = true;
                                    ThreadUtils.runOnUiThread(new C194C(adPlayFunView2));
                                }
                            }
                        };
                        lightenImageRequestBuilderLoad2.display();
                    }
                } else {
                    UrlModel imageInfo = awemePlayFunModel.getImageInfo();
                    if (imageInfo != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(C2227308hI.LIZ(imageInfo));
                        lightenImageRequestBuilderLoad3.callerId("AdPlayFunView");
                        SmartImageView smartImageView8 = adPlayFunView.b;
                        if (smartImageView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("eggImageView");
                        } else {
                            smartImageView2 = smartImageView8;
                        }
                        lightenImageRequestBuilderLoad3.into(smartImageView2);
                        lightenImageRequestBuilderLoad3.display(adPlayFunView.q);
                    }
                }
            }
            adPlayFunView.setVisibility(0);
        }
        return Unit.INSTANCE;
    }
}
