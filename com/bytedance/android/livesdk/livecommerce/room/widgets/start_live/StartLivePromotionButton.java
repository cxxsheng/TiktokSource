package com.bytedance.android.livesdk.livecommerce.room.widgets.start_live;

import X.C0OY9;
import X.C0OYD;
import X.C15ZS;
import X.C20596615bt;
import X.C20600915ca;
import X.C20601015cb;
import X.C2346551GmY;
import X.C622400OMp;
import X.InterfaceC1902420zUr;
import X.InterfaceC19884712kM;
import X.InterfaceC20600715cY;
import X.InterfaceC20601115cc;
import X.InterfaceC2344371Gj2;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECExternalViewGroupAction;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECRect;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalViewGroup;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECStartLivePreviewButton;
import com.bytedance.android.ec.adapter.api.state.ECUserState;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.live.api.commerce.event.ModifiedPromotionEvent;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionCountResponse;
import com.bytedance.android.livesdk.livecommerce.room.widgets.start_live.StartLivePromotionButton;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS1026S0100000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes38.dex */
public final class StartLivePromotionButton extends C15ZS {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final Context a;
    public final InterfaceC2344371Gj2 b;
    public final Function0<ECUserState> c;
    public final Lazy d;
    public InterfaceC20601115cc e;
    public final Lazy f;
    public final C20600915ca g;
    public final C20601015cb h;
    public final Function3<IECExternalViewGroup, IECExternalView, ECExternalViewGroupAction, Unit> i;

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final View getView() {
        return LJIIZILJ();
    }

    public final View LJIIZILJ() {
        return (View) this.d.getValue();
    }

    public final CompositeDisposable LJIJ() {
        return (CompositeDisposable) this.f.getValue();
    }

    public final int LJIJI() {
        return getValue(this, j[0]).intValue();
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onUnload() {
        super.onUnload();
        if (!LJIJ().isDisposed()) {
            LJIJ().clear();
        }
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewDetached() {
        super.onViewDetached();
        InterfaceC20601115cc interfaceC20601115cc = this.e;
        if (interfaceC20601115cc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewGroup");
            interfaceC20601115cc = null;
        }
        interfaceC20601115cc.LIZ(this.i);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(StartLivePromotionButton.class, "selectedCount", "getSelectedCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(StartLivePromotionButton.class, "ban", "getBan()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        j = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
    }

    public final void LJIJJ() {
        Function1 function1;
        if (LJIJI() > 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._1z5_res_0x7f0ab5dc);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._1z5_res_0x7f0ab5dc);
            if (textView != null) {
                textView.setText(String.valueOf(LJIJI()));
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id._1z5_res_0x7f0ab5dc);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        }
        if (getValue(this, j[1]).booleanValue()) {
            LJIIZILJ().setAlpha(0.5f);
        } else {
            LJIIZILJ().setAlpha(1.0f);
        }
        Object tag = LJIIZILJ().getTag();
        if (TypeIntrinsics.isFunctionOfArity(tag, 1) && (function1 = (Function1) tag) != null) {
            function1.invoke(Integer.valueOf(LJIJI()));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.15cZ] */
    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onLoad() {
        super.onLoad();
        this.e = this.b.LJFF(ECStartLivePreviewButton.INSTANCE);
        if (!LJIJ().isDisposed()) {
            LJIJ().clear();
        }
        final ?? r1 = new InterfaceC20600715cY() { // from class: X.15cZ
            @Override // X.InterfaceC20600715cY
            public final void LIZ(int i) {
                StartLivePromotionButton startLivePromotionButton = this.LIZ;
                startLivePromotionButton.g.setValue(startLivePromotionButton, StartLivePromotionButton.j[0], Integer.valueOf(i));
            }
        };
        if (this.c.invoke() != null) {
            InterfaceC1902420zUr<ECPromotionCountResponse> interfaceC1902420zUr = new InterfaceC1902420zUr<ECPromotionCountResponse>() { // from class: X.15cX
                @Override // X.InterfaceC1902420zUr
                public final void onError(Throwable th) {
                    String message;
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    ECExceptionMonitor.ensureNotReachHere(String.valueOf(message));
                }

                @Override // X.InterfaceC1902420zUr
                public final void onSuccess(ECPromotionCountResponse eCPromotionCountResponse) {
                    int count;
                    ECPromotionCountResponse eCPromotionCountResponse2 = eCPromotionCountResponse;
                    InterfaceC20600715cY interfaceC20600715cY = r1;
                    if (interfaceC20600715cY != null) {
                        if (eCPromotionCountResponse2 != null) {
                            count = (int) eCPromotionCountResponse2.getCount();
                        } else {
                            count = 0;
                        }
                        interfaceC20600715cY.LIZ(count);
                    }
                }
            };
            String str = C0OY9.LIZ;
            final String str2 = C0OYD.LJIIIIZZ;
            LJIJ().add(C0OY9.LIZIZ(str2, new InterfaceC19884712kM() { // from class: X.12kq
                @Override // X.InterfaceC19884712kM
                public final C21386718g2 execute() {
                    String str3 = str2;
                    FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                    Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList);
                    SsResponse<String> ssResponseLJ = C0OY9.LJ(str3, filterNullArrayList);
                    return C0OY9.LIZJ((ECApiData) C0OY9.LJII(ssResponseLJ, ECPromotionCountResponse.class), mapLIZ, ssResponseLJ);
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(interfaceC1902420zUr, (InterfaceC1902420zUr<C20596615bt>) 13), 7), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(interfaceC1902420zUr, (InterfaceC1902420zUr<C20596615bt>) 14), 7)));
        }
        LJIJ().add(C622400OMp.LIZ().LIZ.ofType(ModifiedPromotionEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 12), 7), new AConsumerS129S0100000_42((Function1) AFLambdaS377S0000000_19.get$arr$(90), 7)));
    }

    @Override // X.C15ZS, X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        InterfaceC20601115cc interfaceC20601115cc = this.e;
        if (interfaceC20601115cc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewGroup");
            interfaceC20601115cc = null;
        }
        interfaceC20601115cc.LIZIZ(this.i);
    }

    @Override // X.C15ZS, X.InterfaceC1447650nfM
    public final void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        super.onViewAttached(viewContainerLayoutParam);
        ViewGroup.LayoutParams layoutParams = LJIIZILJ().getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIIZILJ(), layoutParams);
        LJIIZILJ().requestLayout();
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewWillAttach(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        InterfaceC20601115cc interfaceC20601115cc = this.e;
        if (interfaceC20601115cc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewGroup");
            interfaceC20601115cc = null;
        }
        interfaceC20601115cc.LIZIZ(this.i);
    }

    @Override // X.C15ZS, com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewAttached(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        super.onViewAttached(viewContainerLayoutParam);
        ViewGroup.LayoutParams layoutParams = LJIIZILJ().getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIIZILJ(), layoutParams);
        LJIIZILJ().requestLayout();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.15ca] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.15cb] */
    public StartLivePromotionButton(Context context, InterfaceC2344371Gj2 handler, Function0<ECUserState> param) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = context;
        this.b = handler;
        this.c = param;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 8));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(5));
        C2346551GmY.LIZ(null, false);
        final int i = 0;
        this.g = new ObservableProperty<Integer>(i) { // from class: X.15ca
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                int iIntValue = num2.intValue();
                num.intValue();
                this.LJIJJ();
                InterfaceC20601115cc interfaceC20601115cc = null;
                if (iIntValue > 0) {
                    InterfaceC20601115cc interfaceC20601115cc2 = this.e;
                    if (interfaceC20601115cc2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewGroup");
                    } else {
                        interfaceC20601115cc = interfaceC20601115cc2;
                    }
                    interfaceC20601115cc.LIZJ(this);
                    return;
                }
                try {
                    InterfaceC20601115cc interfaceC20601115cc3 = this.e;
                    if (interfaceC20601115cc3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewGroup");
                    } else {
                        interfaceC20601115cc = interfaceC20601115cc3;
                    }
                    interfaceC20601115cc.LIZLLL(this);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.wid.start_live.StartLivePromotionButton$special$$inlined$observable$1", "afterChange", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        };
        final Boolean bool = Boolean.FALSE;
        this.h = new ObservableProperty<Boolean>(bool) { // from class: X.15cb
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                Intrinsics.checkNotNullParameter(property, "property");
                bool3.booleanValue();
                bool2.booleanValue();
                this.LJIJJ();
            }
        };
        this.i = new ALambdaS1026S0100000_42(this, 1);
    }
}
