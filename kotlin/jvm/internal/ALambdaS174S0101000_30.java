package kotlin.jvm.internal;

import X.C1441490nVQ;
import X.C1456350ntO;
import X.C1458270nwU;
import X.C1458280nwV;
import X.InterfaceC1458260nwT;
import Y.AConsumerS117S0100000_30;
import Y.AUListenerS29S0101000_30;
import android.animation.ValueAnimator;
import com.bytedance.android.live.broadcast.api.model.StartLiveVisibilityRange;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType;
import com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerDialog;
import com.bytedance.android.live.broadcast.preview.externalframework.placeholder.SimpleWidgetPlaceHolder;
import com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog;
import com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.broadcast.widget.GameOrientationWidget;
import com.bytedance.android.live.broadcast.widget.PreviewDouPlusWidget;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public class ALambdaS174S0101000_30 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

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
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS174S0101000_30 aLambdaS174S0101000_30) {
        ((SimpleWidgetPlaceHolder) aLambdaS174S0101000_30.l0).zh(aLambdaS174S0101000_30.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS174S0101000_30 aLambdaS174S0101000_30) {
        ((GameOrientationWidget) aLambdaS174S0101000_30.l0).zh(aLambdaS174S0101000_30.i1);
        C1441490nVQ c1441490nVQ = ((GameOrientationWidget) aLambdaS174S0101000_30.l0).h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIIZILJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS174S0101000_30 aLambdaS174S0101000_30) {
        C1441490nVQ c1441490nVQ = ((PreviewDouPlusWidget) aLambdaS174S0101000_30.l0).h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIIL(null, aLambdaS174S0101000_30.i1, null, false);
        }
        ((PreviewDouPlusWidget) aLambdaS174S0101000_30.l0).Ih();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS174S0101000_30 aLambdaS174S0101000_30) {
        StartLiveVisibilityContext visibilityContext = ((AbsStreamAllowlistDialog) aLambdaS174S0101000_30.l0).getVisibilityContext();
        if (visibilityContext != null) {
            AbsStreamAllowlistDialog absStreamAllowlistDialog = (AbsStreamAllowlistDialog) aLambdaS174S0101000_30.l0;
            int i = aLambdaS174S0101000_30.i1;
            Disposable disposable = absStreamAllowlistDialog.showLimitFragmentDisposable;
            if (disposable != null) {
                disposable.dispose();
            }
            absStreamAllowlistDialog.showLimitFragmentDisposable = null;
            absStreamAllowlistDialog.showLimitFragmentDisposable = visibilityContext.ml1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS131S0101000_30(absStreamAllowlistDialog, i, 15), 123));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS174S0101000_30 aLambdaS174S0101000_30) {
        PreviewVisibilityContainerDialog previewVisibilityContainerDialog = (PreviewVisibilityContainerDialog) aLambdaS174S0101000_30.l0;
        StartLiveVisibilityContext startLiveVisibilityContext = previewVisibilityContainerDialog.visibilityContext;
        if (startLiveVisibilityContext != null) {
            int i = aLambdaS174S0101000_30.i1;
            Disposable disposable = previewVisibilityContainerDialog.showLimitFragmentDisposable;
            if (disposable != null) {
                disposable.dispose();
            }
            previewVisibilityContainerDialog.showLimitFragmentDisposable = null;
            previewVisibilityContainerDialog.showLimitFragmentDisposable = startLiveVisibilityContext.ml1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS131S0101000_30(previewVisibilityContainerDialog, i, 9), 116));
        }
        ((PreviewVisibilityContainerDialog) aLambdaS174S0101000_30.l0).logVisibilityRangeClick(aLambdaS174S0101000_30.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS174S0101000_30 aLambdaS174S0101000_30) {
        PreviewVisibilityContainerDialog previewVisibilityContainerDialog = (PreviewVisibilityContainerDialog) aLambdaS174S0101000_30.l0;
        StartLiveVisibilityContext startLiveVisibilityContext = previewVisibilityContainerDialog.visibilityContext;
        if (startLiveVisibilityContext != null) {
            int i = aLambdaS174S0101000_30.i1;
            Disposable disposable = previewVisibilityContainerDialog.showLimitFragmentDisposable;
            if (disposable != null) {
                disposable.dispose();
            }
            previewVisibilityContainerDialog.showLimitFragmentDisposable = null;
            previewVisibilityContainerDialog.showLimitFragmentDisposable = startLiveVisibilityContext.ml1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS131S0101000_30(previewVisibilityContainerDialog, i, 10), 116));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS174S0101000_30 aLambdaS174S0101000_30) {
        StartLiveVisibilityContext visibilityContext = ((AbsLiveVisibilityDialog) aLambdaS174S0101000_30.l0).getVisibilityContext();
        if (visibilityContext != null) {
            AbsLiveVisibilityDialog absLiveVisibilityDialog = (AbsLiveVisibilityDialog) aLambdaS174S0101000_30.l0;
            int i = aLambdaS174S0101000_30.i1;
            Disposable disposable = absLiveVisibilityDialog.showLimitFragmentDisposable;
            if (disposable != null) {
                disposable.dispose();
            }
            absLiveVisibilityDialog.showLimitFragmentDisposable = null;
            absLiveVisibilityDialog.showLimitFragmentDisposable = visibilityContext.ml1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS131S0101000_30(absLiveVisibilityDialog, i, 13), 122));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS174S0101000_30 aLambdaS174S0101000_30) {
        StartLiveVisibilityContext visibilityContext = ((AbsStreamAllowlistDialog) aLambdaS174S0101000_30.l0).getVisibilityContext();
        if (visibilityContext != null) {
            AbsStreamAllowlistDialog absStreamAllowlistDialog = (AbsStreamAllowlistDialog) aLambdaS174S0101000_30.l0;
            int i = aLambdaS174S0101000_30.i1;
            Disposable disposable = absStreamAllowlistDialog.showLimitFragmentDisposable;
            if (disposable != null) {
                disposable.dispose();
            }
            absStreamAllowlistDialog.showLimitFragmentDisposable = null;
            absStreamAllowlistDialog.showLimitFragmentDisposable = visibilityContext.ml1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS131S0101000_30(absStreamAllowlistDialog, i, 14), 123));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS174S0101000_30 aLambdaS174S0101000_30) {
        PreviewVisibilityContainerDialog previewVisibilityContainerDialog = (PreviewVisibilityContainerDialog) aLambdaS174S0101000_30.l0;
        StartLiveVisibilityContext startLiveVisibilityContext = previewVisibilityContainerDialog.visibilityContext;
        if (startLiveVisibilityContext != null) {
            int i = aLambdaS174S0101000_30.i1;
            Disposable disposable = previewVisibilityContainerDialog.showLimitFragmentDisposable;
            if (disposable != null) {
                disposable.dispose();
            }
            previewVisibilityContainerDialog.showLimitFragmentDisposable = null;
            previewVisibilityContainerDialog.showLimitFragmentDisposable = startLiveVisibilityContext.ml1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS131S0101000_30(i, previewVisibilityContainerDialog, 7), 116));
        }
        ((PreviewVisibilityContainerDialog) aLambdaS174S0101000_30.l0).logVisibilityRangeClick(aLambdaS174S0101000_30.i1);
        ((PreviewVisibilityContainerDialog) aLambdaS174S0101000_30.l0).logVisibilityListGet(aLambdaS174S0101000_30.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS174S0101000_30 aLambdaS174S0101000_30) {
        PreviewVisibilityContainerDialog previewVisibilityContainerDialog = (PreviewVisibilityContainerDialog) aLambdaS174S0101000_30.l0;
        StartLiveVisibilityContext startLiveVisibilityContext = previewVisibilityContainerDialog.visibilityContext;
        if (startLiveVisibilityContext != null) {
            int i = aLambdaS174S0101000_30.i1;
            Disposable disposable = previewVisibilityContainerDialog.showLimitFragmentDisposable;
            if (disposable != null) {
                disposable.dispose();
            }
            previewVisibilityContainerDialog.showLimitFragmentDisposable = null;
            previewVisibilityContainerDialog.showLimitFragmentDisposable = startLiveVisibilityContext.ml1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS131S0101000_30(i, previewVisibilityContainerDialog, 8), 116));
        }
        ((PreviewVisibilityContainerDialog) aLambdaS174S0101000_30.l0).logVisibilityRangeClick(aLambdaS174S0101000_30.i1);
        ((PreviewVisibilityContainerDialog) aLambdaS174S0101000_30.l0).logVisibilityListGet(aLambdaS174S0101000_30.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS174S0101000_30 aLambdaS174S0101000_30) {
        StartLiveVisibilityContext visibilityContext = ((AbsLiveVisibilityDialog) aLambdaS174S0101000_30.l0).getVisibilityContext();
        if (visibilityContext != null) {
            AbsLiveVisibilityDialog absLiveVisibilityDialog = (AbsLiveVisibilityDialog) aLambdaS174S0101000_30.l0;
            int i = aLambdaS174S0101000_30.i1;
            Disposable disposable = absLiveVisibilityDialog.showLimitFragmentDisposable;
            if (disposable != null) {
                disposable.dispose();
            }
            absLiveVisibilityDialog.showLimitFragmentDisposable = null;
            absLiveVisibilityDialog.showLimitFragmentDisposable = visibilityContext.ml1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS131S0101000_30(absLiveVisibilityDialog, i, 12), 122));
        }
        String strLIZIZ = StartLiveVisibilityRange.LIZIZ(Integer.valueOf(aLambdaS174S0101000_30.i1), ((AbsLiveVisibilityDialog) aLambdaS174S0101000_30.l0).getMIsSecretUser());
        AbsLiveVisibilityDialog absLiveVisibilityDialog2 = (AbsLiveVisibilityDialog) aLambdaS174S0101000_30.l0;
        String mCurrentUserId = absLiveVisibilityDialog2.getMCurrentUserId();
        Intrinsics.checkNotNullExpressionValue(mCurrentUserId, "access$getMCurrentUserId(...)");
        absLiveVisibilityDialog2.sendVisibleRangeSettingClickLog(strLIZIZ, mCurrentUserId);
        if (-2 == aLambdaS174S0101000_30.i1) {
            ((AbsLiveVisibilityDialog) aLambdaS174S0101000_30.l0).dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS174S0101000_30 aLambdaS174S0101000_30) {
        ((C1458270nwU) aLambdaS174S0101000_30.l0).b.get(aLambdaS174S0101000_30.i1).getRootView().setAlpha(0.0f);
        ((C1458270nwU) aLambdaS174S0101000_30.l0).b.get(aLambdaS174S0101000_30.i1).getRootView().setVisibility(0);
        ((C1458270nwU) aLambdaS174S0101000_30.l0).b.get(aLambdaS174S0101000_30.i1).onShow();
        C1458270nwU c1458270nwU = (C1458270nwU) aLambdaS174S0101000_30.l0;
        c1458270nwU.c = c1458270nwU.b.get(aLambdaS174S0101000_30.i1).getType();
        C1458270nwU c1458270nwU2 = (C1458270nwU) aLambdaS174S0101000_30.l0;
        Function1<? super MenuType, Unit> function1 = c1458270nwU2.d;
        if (function1 != null) {
            function1.invoke(c1458270nwU2.c);
        }
        C1456350ntO.LJIILIIL(((C1458270nwU) aLambdaS174S0101000_30.l0).b.get(aLambdaS174S0101000_30.i1).getType());
        C1458270nwU c1458270nwU3 = (C1458270nwU) aLambdaS174S0101000_30.l0;
        List<InterfaceC1458260nwT> list = c1458270nwU3.b;
        int i = aLambdaS174S0101000_30.i1;
        for (InterfaceC1458260nwT interfaceC1458260nwT : list) {
            if (c1458270nwU3.b.get(i).getType() != interfaceC1458260nwT.getType()) {
                interfaceC1458260nwT.onHide();
                interfaceC1458260nwT.getRootView().setAlpha(1.0f);
            }
        }
        C1458270nwU c1458270nwU4 = (C1458270nwU) aLambdaS174S0101000_30.l0;
        int i2 = aLambdaS174S0101000_30.i1;
        c1458270nwU4.getClass();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS29S0101000_30(i2, c1458270nwU4, 1));
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS174S0101000_30 aLambdaS174S0101000_30) {
        ((C1458280nwV) aLambdaS174S0101000_30.l0).c.get(aLambdaS174S0101000_30.i1).getRootView().setAlpha(0.0f);
        ((C1458280nwV) aLambdaS174S0101000_30.l0).a.setCurrentItem(aLambdaS174S0101000_30.i1, false);
        ((C1458280nwV) aLambdaS174S0101000_30.l0).c.get(aLambdaS174S0101000_30.i1).onShow();
        C1458280nwV c1458280nwV = (C1458280nwV) aLambdaS174S0101000_30.l0;
        c1458280nwV.f = c1458280nwV.c.get(aLambdaS174S0101000_30.i1).getType();
        C1458280nwV c1458280nwV2 = (C1458280nwV) aLambdaS174S0101000_30.l0;
        Function1<? super MenuType, Unit> function1 = c1458280nwV2.g;
        if (function1 != null) {
            function1.invoke(c1458280nwV2.f);
        }
        C1456350ntO.LJIILIIL(((C1458280nwV) aLambdaS174S0101000_30.l0).c.get(aLambdaS174S0101000_30.i1).getType());
        C1458280nwV c1458280nwV3 = (C1458280nwV) aLambdaS174S0101000_30.l0;
        List<InterfaceC1458260nwT> list = c1458280nwV3.c;
        int i = aLambdaS174S0101000_30.i1;
        for (InterfaceC1458260nwT interfaceC1458260nwT : list) {
            if (c1458280nwV3.c.get(i).getType() != interfaceC1458260nwT.getType()) {
                interfaceC1458260nwT.onHide();
                interfaceC1458260nwT.getRootView().setAlpha(1.0f);
            }
        }
        C1458280nwV c1458280nwV4 = (C1458280nwV) aLambdaS174S0101000_30.l0;
        int i2 = aLambdaS174S0101000_30.i1;
        c1458280nwV4.getClass();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS29S0101000_30(i2, c1458280nwV4, 3));
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.start();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S0101000_30(C1458270nwU c1458270nwU, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c1458270nwU;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S0101000_30(AbsStreamAllowlistDialog absStreamAllowlistDialog, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = absStreamAllowlistDialog;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S0101000_30(AbsLiveVisibilityDialog absLiveVisibilityDialog, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = absLiveVisibilityDialog;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S0101000_30(SimpleWidgetPlaceHolder simpleWidgetPlaceHolder, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = simpleWidgetPlaceHolder;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S0101000_30(GameOrientationWidget gameOrientationWidget, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = gameOrientationWidget;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S0101000_30(PreviewVisibilityContainerDialog previewVisibilityContainerDialog, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = previewVisibilityContainerDialog;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S0101000_30(PreviewDouPlusWidget previewDouPlusWidget, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = previewDouPlusWidget;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS174S0101000_30(C1458280nwV c1458280nwV, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c1458280nwV;
        this.i1 = i;
    }
}
