package kotlin.jvm.internal;

import X.AbstractC767230TwU;
import X.C0TF3;
import X.C0TGO;
import X.C1373030lj0;
import X.C1G59;
import X.C503050JhM;
import X.C759160TjT;
import X.C760850TmC;
import X.C766840Tvr;
import X.C767150TwM;
import X.InterfaceC741680SwN;
import Y.AConsumerS105S0100000_18;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.FixInfiniPlayerOnStartGetPreviewFrameFail;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentChargePermissionResponse;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag.HorizontalHashTagScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.child.StableFloatChild;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniPreviewPlayStatusFix;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsDealerView;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public class ALambdaS110S0201000_18 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS110S0201000_18 aLambdaS110S0201000_18) throws Throwable {
        LayoutInflater layoutInflater = (LayoutInflater) aLambdaS110S0201000_18.l1;
        ViewGroup viewGroup = (ViewGroup) aLambdaS110S0201000_18.l0;
        int i = aLambdaS110S0201000_18.i2;
        KProperty<Object>[] kPropertyArr = HorizontalHashTagScene.g;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS110S0201000_18 aLambdaS110S0201000_18) throws Throwable {
        LayoutInflater layoutInflater = (LayoutInflater) aLambdaS110S0201000_18.l1;
        ViewGroup viewGroup = (ViewGroup) aLambdaS110S0201000_18.l0;
        int i = aLambdaS110S0201000_18.i2;
        KProperty<Object>[] kPropertyArr = TitleEditorScene.w;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS110S0201000_18 aLambdaS110S0201000_18) throws Throwable {
        Context context = (Context) aLambdaS110S0201000_18.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), aLambdaS110S0201000_18.i2, (StableFloatChild) aLambdaS110S0201000_18.l1, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS110S0201000_18 aLambdaS110S0201000_18) {
        CreativeStyleToastFactory.LIZLLL(((C0TGO) aLambdaS110S0201000_18.l1).LIZ, "网络错误，请重试", CreativeStyleToastFactory.ToastScene.PUBLISH);
        C0TF3 c0tf3 = ((C0TGO) aLambdaS110S0201000_18.l1).LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPermissionInfo videoType =");
        sb.append(aLambdaS110S0201000_18.i2);
        sb.append(", net_error fail, status_code=");
        sb.append(((PaymentChargePermissionResponse) aLambdaS110S0201000_18.l0).status_code);
        c0tf3.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS110S0201000_18 aLambdaS110S0201000_18) {
        InterfaceC741680SwN interfaceC741680SwN;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        PackEditorRuntime editor;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ2;
        Disposable disposable;
        InterfaceC741680SwN interfaceC741680SwN2;
        PackEditorRuntime editor2;
        InterfaceC741680SwN interfaceC741680SwN3;
        if (!InfiniPreviewPlayStatusFix.LIZ()) {
            InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = (InfiniWindowsPreviewComponent) aLambdaS110S0201000_18.l1;
            infiniWindowsPreviewComponent.V.setValue(TuplesKt.to(infiniWindowsPreviewComponent.T, Boolean.TRUE));
        }
        if (((InfiniWindowsDealerView) aLambdaS110S0201000_18.l0).LJJIIJ(aLambdaS110S0201000_18.i2, false)) {
            ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("windowOffsetByLivePos[");
            sb.append(aLambdaS110S0201000_18.i2);
            sb.append("] : onPlayerStart ");
            C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
            AbstractC767230TwU activeWindow = ((InfiniWindowsDealerView) aLambdaS110S0201000_18.l0).getActiveWindow();
            if (activeWindow != null && (interfaceC741680SwN3 = activeWindow.k) != null) {
                ((InfiniWindowsPreviewComponent) aLambdaS110S0201000_18.l1).I0(interfaceC741680SwN3, InfiniWindowsPreviewApi.PackFrom.PLAYER_START);
            }
        }
        AbstractC767230TwU activeWindow2 = ((InfiniWindowsDealerView) aLambdaS110S0201000_18.l0).getActiveWindow();
        Disposable disposableSubscribe = null;
        if (activeWindow2 != null) {
            interfaceC741680SwN = activeWindow2.k;
        } else {
            interfaceC741680SwN = null;
        }
        AbstractC767230TwU activeWindow3 = ((InfiniWindowsDealerView) aLambdaS110S0201000_18.l0).getActiveWindow();
        if (activeWindow3 != null && (interfaceC741680SwN2 = activeWindow3.k) != null && (editor2 = interfaceC741680SwN2.getEditor()) != null) {
            iNLEMainTrackEditorRuntimeLJIIJ = editor2.LJIIJ();
        } else {
            iNLEMainTrackEditorRuntimeLJIIJ = null;
        }
        ((InfiniWindowsPreviewComponent) aLambdaS110S0201000_18.l1).T = C1373030lj0.LIZIZ;
        if (!FixInfiniPlayerOnStartGetPreviewFrameFail.LIZ()) {
            ToolsLogBusiness.InfiniFramework infiniFramework2 = ToolsLogBusiness.InfiniFramework.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("InfiniPreviewBitmap: get bitmap when onPlayerStart valid ");
            if (iNLEMainTrackEditorRuntimeLJIIJ != null) {
                boolValueOf = Boolean.valueOf(iNLEMainTrackEditorRuntimeLJIIJ.LLIFFJFJJ());
            } else {
                boolValueOf = null;
            }
            sb2.append(boolValueOf);
            C1G59.LIZJ(infiniFramework2, StringBuilderCache.release(sb2));
            if (iNLEMainTrackEditorRuntimeLJIIJ != null) {
                boolValueOf2 = Boolean.valueOf(iNLEMainTrackEditorRuntimeLJIIJ.LLIFFJFJJ());
            } else {
                boolValueOf2 = null;
            }
            if (C759160TjT.LIZJ(boolValueOf2)) {
                Disposable disposable2 = ((InfiniWindowsPreviewComponent) aLambdaS110S0201000_18.l1).p;
                if (disposable2 != null && C759160TjT.LIZJ(Boolean.valueOf(disposable2.isDisposed())) && (disposable = ((InfiniWindowsPreviewComponent) aLambdaS110S0201000_18.l1).p) != null) {
                    disposable.dispose();
                }
                InfiniWindowsPreviewComponent infiniWindowsPreviewComponent2 = (InfiniWindowsPreviewComponent) aLambdaS110S0201000_18.l1;
                if (interfaceC741680SwN != null && (editor = interfaceC741680SwN.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ2 = editor.LJIIJ()) != null) {
                    FragmentActivity activity = ((InfiniWindowsPreviewComponent) aLambdaS110S0201000_18.l1).getActivity();
                    int i = aLambdaS110S0201000_18.i2;
                    C760850TmC.LIZIZ.LIZ.getClass();
                    Observable<C503050JhM> observableLLIIII = iNLEMainTrackEditorRuntimeLJIIJ2.LLIIII(activity, C766840Tvr.LIZ(i, 1.0f, 0, TuplesKt.to(Integer.valueOf(((InfiniWindowsPreviewComponent) aLambdaS110S0201000_18.l1).k20().width()), Integer.valueOf(((InfiniWindowsPreviewComponent) aLambdaS110S0201000_18.l1).k20().height())), PreviewFrameConfig.TaskFrom.ON_PLAYER_START, C767150TwM.LIZ(((InfiniWindowsPreviewComponent) aLambdaS110S0201000_18.l1).getCreationData()), 4));
                    if (observableLLIIII != null) {
                        disposableSubscribe = observableLLIIII.subscribe(new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(198), 50), new AConsumerS105S0100000_18((Function1) AFLambdaS371S0000000_16.get$arr$(422), 50));
                    }
                }
                infiniWindowsPreviewComponent2.p = disposableSubscribe;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0201000_18(int i, LayoutInflater layoutInflater, ViewGroup viewGroup, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l1 = layoutInflater;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0201000_18(InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, InfiniWindowsDealerView infiniWindowsDealerView, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = infiniWindowsPreviewComponent;
        this.l0 = infiniWindowsDealerView;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0201000_18(C0TGO c0tgo, int i, PaymentChargePermissionResponse paymentChargePermissionResponse, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c0tgo;
        this.i2 = i;
        this.l0 = paymentChargePermissionResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0201000_18(Context context, int i, StableFloatChild stableFloatChild, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = context;
        this.i2 = i;
        this.l1 = stableFloatChild;
    }
}
