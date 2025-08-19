package kotlin.jvm.internal;

import X.C1637570sbg;
import X.C910250Zga;
import X.C925950a5u;
import X.C925980a5x;
import X.C925990a5y;
import X.C945080aal;
import X.InterfaceC910260Zgb;
import X.InterfaceC956000asN;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.ai.impl.recognition.vision.reporter.UploadImageFeatureException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.profile.ui.component.descriptioncomponent.mylive.ProfileTabsComponent;
import com.bytedance.android.live.profile.ui.component.descriptioncomponent.mylive.TabAdapter;
import com.bytedance.android.livesdk.chatroom.previewcard.PreviewCardConditionMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.stream.IStreamMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS125S0101000_22 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS125S0101000_22 aLambdaS125S0101000_22, Object obj) {
        Throwable th = (Throwable) obj;
        InterfaceC910260Zgb interfaceC910260Zgb = (InterfaceC910260Zgb) aLambdaS125S0101000_22.l0;
        Intrinsics.checkNotNull(th);
        interfaceC910260Zgb.LJIIJJI(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS125S0101000_22 aLambdaS125S0101000_22, Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("trace_mask", it.optLong("trace_mask", 0L) | (1 << aLambdaS125S0101000_22.i1));
        Function1 function1 = (Function1) aLambdaS125S0101000_22.l0;
        if (function1 != null) {
            function1.invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS125S0101000_22 aLambdaS125S0101000_22, Object obj) {
        C910250Zga c910250Zga = (C910250Zga) obj;
        if (c910250Zga.LIZLLL()) {
            InterfaceC910260Zgb interfaceC910260Zgb = (InterfaceC910260Zgb) aLambdaS125S0101000_22.l0;
            Intrinsics.checkNotNull(c910250Zga);
            interfaceC910260Zgb.LIZJ(c910250Zga);
        } else {
            InterfaceC910260Zgb interfaceC910260Zgb2 = (InterfaceC910260Zgb) aLambdaS125S0101000_22.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("upload image feature failed, message= ");
            sb.append(c910250Zga.LIZIZ());
            interfaceC910260Zgb2.LJIIJJI(new UploadImageFeatureException(StringBuilderCache.release(sb), c910250Zga.LIZ()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS125S0101000_22 aLambdaS125S0101000_22, Object obj) {
        final Function0 handler = (Function0) obj;
        Intrinsics.checkNotNullParameter(handler, "handler");
        ProfileTabsComponent profileTabsComponent = ((TabAdapter) aLambdaS125S0101000_22.l0).c;
        final int i = aLambdaS125S0101000_22.i1;
        InterfaceC956000asN interfaceC956000asN = new InterfaceC956000asN() { // from class: X.0asP
            @Override // X.InterfaceC956000asN
            public final void LIZ(int i2, boolean z) {
                if (i == i2 && !z) {
                    handler.invoke();
                }
            }
        };
        profileTabsComponent.getClass();
        if (profileTabsComponent.LIZJ == null) {
            profileTabsComponent.LIZJ = new ArrayList();
        }
        List<InterfaceC956000asN> list = profileTabsComponent.LIZJ;
        if (list != null) {
            ((ArrayList) list).add(interfaceC956000asN);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS125S0101000_22 aLambdaS125S0101000_22, Object obj) {
        boolean z;
        C925950a5u it = (C925950a5u) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Integer.valueOf(it.LIZ).equals(Integer.valueOf(aLambdaS125S0101000_22.i1)) && Intrinsics.areEqual(it.LIZIZ, (OnMessageListener) aLambdaS125S0101000_22.l0)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS125S0101000_22 aLambdaS125S0101000_22, Object obj) {
        boolean z;
        C925980a5x it = (C925980a5x) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZIZ, (OnMessageListener) aLambdaS125S0101000_22.l0) && it.LIZ == aLambdaS125S0101000_22.i1) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS125S0101000_22 aLambdaS125S0101000_22, Object obj) {
        boolean z;
        C925990a5y it = (C925990a5y) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZIZ, (IStreamMessageListener) aLambdaS125S0101000_22.l0) && Integer.valueOf(it.LIZ).equals(Integer.valueOf(aLambdaS125S0101000_22.i1))) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS125S0101000_22 aLambdaS125S0101000_22, Object obj) {
        Room room = (Room) obj;
        int i = PreviewCardConditionMonitor.h;
        if (i >= aLambdaS125S0101000_22.i1) {
            Disposable disposable = ((PreviewCardConditionMonitor) aLambdaS125S0101000_22.l0).c;
            if (disposable != null) {
                disposable.dispose();
            }
        } else {
            PreviewCardConditionMonitor.h = i + 1;
            Disposable disposable2 = ((PreviewCardConditionMonitor) aLambdaS125S0101000_22.l0).c;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            PreviewCardConditionMonitor previewCardConditionMonitor = (PreviewCardConditionMonitor) aLambdaS125S0101000_22.l0;
            Observable observableDelay = Observable.just(previewCardConditionMonitor).delay(PreviewCardConditionMonitor.g, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            previewCardConditionMonitor.c = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(room, 157), 58));
            ALogger.d("PreviewCardConditionMonitorWidget", "onEnter");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0101000_22(InterfaceC910260Zgb interfaceC910260Zgb, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = interfaceC910260Zgb;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0101000_22(IStreamMessageListener iStreamMessageListener, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = iStreamMessageListener;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0101000_22(TabAdapter tabAdapter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = tabAdapter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0101000_22(OnMessageListener onMessageListener, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = onMessageListener;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0101000_22(int i, PreviewCardConditionMonitor previewCardConditionMonitor, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = previewCardConditionMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0101000_22(int i, Function1 function1, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS125S0101000_22(int i, OnMessageListener onMessageListener, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = onMessageListener;
    }
}
