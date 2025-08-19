package kotlin.jvm.internal;

import X.AbstractC325240CiF;
import X.AbstractC335230CyM;
import X.C0D0T;
import X.C0D4A;
import X.C0D7C;
import X.C0E5Z;
import X.C0E62;
import X.C0E66;
import X.C0E67;
import X.C325280CiJ;
import X.C335050Cy4;
import X.C335120CyB;
import X.C335130CyC;
import X.C335400Cyd;
import X.C335970CzY;
import X.C337620D5h;
import X.C354910Dp0;
import X.C362020E1d;
import X.C362310E2g;
import X.InterfaceC325270CiI;
import X.InterfaceC355780DqP;
import X.InterfaceC362300E2f;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.yata.common.protocol.data.Facade;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.event.ability.uplink.response.HandleUplinkResponseHandler;
import com.bytedance.android.shopping.anchorv4.bottom.AddCartComponent;
import com.bytedance.android.shopping.anchorv4.bottom.AddCartMeta;
import com.bytedance.android.shopping.anchorv4.bottom.CollectComponentAbility;
import com.bytedance.android.shopping.anchorv4.bottom.SkuComponentComponent;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.LocalImage;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaProcessor;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpStarter;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.TagsScrollBoxComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.android.shopping.hybrid.bridges.ECSaveQRCodeMethod;
import com.bytedance.android.shopping.new_cart.container.CartDialogFragment;
import com.bytedance.android.shopping.new_cart.container.CartFragment;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.arch.ext.list.ListViewModel;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS583S0200000_7 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS583S0200000_7(C325280CiJ c325280CiJ, TextWithOneIconElementView textWithOneIconElementView, int i) {
        super(2);
        this.$t = i;
        this.l1 = c325280CiJ;
        this.l0 = textWithOneIconElementView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS583S0200000_7(C0E62 c0e62, Function2 function2, int i) {
        super(2);
        this.$t = i;
        this.l1 = c0e62;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS583S0200000_7(HandleUplinkResponseHandler handleUplinkResponseHandler, Function2 function2, int i) {
        super(2);
        this.$t = i;
        this.l1 = handleUplinkResponseHandler;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS583S0200000_7(CartFragment cartFragment, View view, int i) {
        super(2);
        this.$t = i;
        this.l1 = cartFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS583S0200000_7(ReceiverHolder receiverHolder, ReceiverHolder<? extends RECEIVER> receiverHolder2, Function3<? super RECEIVER, ? super A, ? super B, Unit> function3) {
        super(2);
        this.$t = function3;
        this.l0 = receiverHolder;
        this.l1 = receiverHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS583S0200000_7(DiffableAdapter diffableAdapter, DiffableAdapter<T> diffableAdapter2, Function1<? super RECEIVER, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = diffableAdapter;
        this.l0 = diffableAdapter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS583S0200000_7(ListViewModel listViewModel, ListViewModel<T, P, S> listViewModel2, Function2<? super List<? extends T>, ? super List<? extends T>, ? extends List<? extends T>> function2) {
        super(2);
        this.$t = function2;
        this.l1 = listViewModel;
        this.l0 = listViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS583S0200000_7(List list, List<Integer> list2, InterfaceC355780DqP interfaceC355780DqP) {
        super(2);
        this.$t = interfaceC355780DqP;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS583S0200000_7(List list, List<Integer> list2, Function1<? super C0E66, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS583S0200000_7(Function2 function2, Function2<? super List<? extends T>, ? super List<? extends T>, ? extends List<? extends T>> function22, ListViewModel<T, P, S> listViewModel) {
        super(2);
        this.$t = listViewModel;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS583S0200000_7(Ref.ObjectRef objectRef, Ref.ObjectRef<FragmentActivity> objectRef2, AbstractC335230CyM abstractC335230CyM) {
        super(2);
        this.$t = abstractC335230CyM;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS583S0200000_7(Ref.ObjectRef objectRef, Ref.ObjectRef<Disposable> objectRef2, CollectComponentAbility collectComponentAbility) {
        super(2);
        this.$t = collectComponentAbility;
        this.l0 = objectRef;
        this.l1 = objectRef2;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS583S0200000_7(C362310E2g c362310E2g, InterfaceC362300E2f interfaceC362300E2f, int i) {
        super(2);
        this.$t = i;
        this.l1 = c362310E2g;
        this.l0 = interfaceC362300E2f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS583S0200000_7(SkuComponentComponent skuComponentComponent, View view, int i) {
        super(2);
        this.$t = i;
        this.l1 = skuComponentComponent;
        this.l0 = view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        IReceiver receiver = ((ReceiverHolder) aLambdaS583S0200000_7.l0).getReceiver();
        if (receiver != null) {
            ((Function3) aLambdaS583S0200000_7.l1).invoke(receiver, obj, obj2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        IReceiver receiver = ((ReceiverHolder) aLambdaS583S0200000_7.l0).getReceiver();
        if (receiver != null) {
            ((Function3) aLambdaS583S0200000_7.l1).invoke(receiver, obj, obj2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        String str = (String) obj2;
        if (obj != null) {
            ((C0E62) aLambdaS583S0200000_7.l1).LIZJ(obj, "confirm");
        }
        ((Function2) aLambdaS583S0200000_7.l0).invoke(obj, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, io.reactivex.disposables.Disposable] */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((Ref.ObjectRef) aLambdaS583S0200000_7.l0).element = ((CollectComponentAbility) aLambdaS583S0200000_7.l1).LIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS583S0200000_7(AddCartComponent addCartComponent, AddCartComponent addCartComponent2, Function1<? super Integer, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = addCartComponent;
        this.l0 = addCartComponent2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        NodeData nodeData;
        String str = (String) obj2;
        Map<String, NodeData> data = ((C362310E2g) aLambdaS583S0200000_7.l1).LIZ.getData();
        if (data != null && (nodeData = data.get(str)) != null) {
            ((Map) aLambdaS583S0200000_7.l0).put(str, nodeData);
        }
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        Activity activity = (Activity) obj;
        String extraMessage = (String) obj2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(extraMessage, "extraMessage");
        PdpStarter pdpStarter = (PdpStarter) aLambdaS583S0200000_7.l1;
        pdpStarter.LIZLLL = activity;
        C335120CyB c335120CyBLIZIZ = pdpStarter.LIZIZ();
        Pair pair = TuplesKt.to("status_message", extraMessage);
        c335120CyBLIZIZ.getClass();
        C335120CyB.LIZ(pair);
        ((AbstractC335230CyM) aLambdaS583S0200000_7.l0).LIZIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String path = (String) obj2;
        Intrinsics.checkNotNullParameter(path, "path");
        ECSaveQRCodeMethod eCSaveQRCodeMethod = (ECSaveQRCodeMethod) aLambdaS583S0200000_7.l1;
        ECBaseBridgeMethod.IReturn iReturn = (ECBaseBridgeMethod.IReturn) aLambdaS583S0200000_7.l0;
        eCSaveQRCodeMethod.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", zBooleanValue);
        iReturn.onRawSuccess(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        Function3<JSONObject, String, Boolean, Unit> function3;
        String str = (String) obj;
        String str2 = (String) obj2;
        if (str != null) {
            ((ECBaseBridgeMethod.IReturn) aLambdaS583S0200000_7.l1).onSuccess(new JSONObject().put("containerID", str));
            WeakReference<Function3<JSONObject, String, Boolean, Unit>> weakReference = C0D7C.LIZ;
            if (weakReference != null && (function3 = weakReference.get()) != null) {
                function3.invoke((JSONObject) aLambdaS583S0200000_7.l0, str, Boolean.TRUE);
            }
        } else {
            ((ECBaseBridgeMethod.IReturn) aLambdaS583S0200000_7.l1).onFailed(0, str2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((CartDialogFragment) aLambdaS583S0200000_7.l1).getCartVM(), new ALambdaS112S0101000_7(iIntValue, (View) aLambdaS583S0200000_7.l0, 7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((CartFragment) aLambdaS583S0200000_7.l1).getCartVM(), new ALambdaS112S0101000_7(iIntValue, (View) aLambdaS583S0200000_7.l0, 8));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        ALambdaS532S0200000_7 aLambdaS532S0200000_7;
        IReceiver selectSubscribe = (IReceiver) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        DiffableAdapter diffableAdapter = (DiffableAdapter) aLambdaS583S0200000_7.l1;
        Function1 function1 = (Function1) aLambdaS583S0200000_7.l0;
        if (function1 != null) {
            aLambdaS532S0200000_7 = new ALambdaS532S0200000_7(function1, (Function1<? super int, Unit>) selectSubscribe, 207);
        } else {
            aLambdaS532S0200000_7 = null;
        }
        diffableAdapter.submitList(it, aLambdaS532S0200000_7);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        ALambdaS532S0200000_7 aLambdaS532S0200000_7;
        IReceiver selectSubscribe = (IReceiver) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        DiffableAdapter diffableAdapter = (DiffableAdapter) aLambdaS583S0200000_7.l1;
        Function1 function1 = (Function1) aLambdaS583S0200000_7.l0;
        if (function1 != null) {
            aLambdaS532S0200000_7 = new ALambdaS532S0200000_7(function1, (Function1<? super int, Unit>) selectSubscribe, 208);
        } else {
            aLambdaS532S0200000_7 = null;
        }
        diffableAdapter.submitList(it, aLambdaS532S0200000_7);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        String str = (String) obj2;
        if (obj != null) {
            ((HandleUplinkResponseHandler) aLambdaS583S0200000_7.l1).LIZJ.LIZJ(obj, "exchange-standard-uplink");
        }
        HandleUplinkResponseHandler handleUplinkResponseHandler = (HandleUplinkResponseHandler) aLambdaS583S0200000_7.l1;
        handleUplinkResponseHandler.LIZLLL(handleUplinkResponseHandler.LIZJ);
        ((Function2) aLambdaS583S0200000_7.l0).invoke(obj, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        List list = (List) aLambdaS583S0200000_7.l1;
        if (list != null && CollectionsKt___CollectionsKt.contains(list, num)) {
            ((InterfaceC355780DqP) aLambdaS583S0200000_7.l0).LIZIZ(new C354910Dp0(30, null, null, true, false));
        } else {
            ((InterfaceC355780DqP) aLambdaS583S0200000_7.l0).LIZIZ(new C354910Dp0(20, "ttpay failed", null, false, true));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            AddCartComponent addCartComponent = (AddCartComponent) aLambdaS583S0200000_7.l1;
            AddCartMeta addCartMeta = addCartComponent.LIZJ;
            Context context = addCartComponent.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            addCartComponent.LIZ(addCartMeta, context, (Function1) aLambdaS583S0200000_7.l0);
        } else {
            ECProcessMonitor.LIZ.getClass();
            C0D0T.LJIIIZ(ECProcessMonitor.LIZJ("ec_product_detail"), -3, null, null, null, 14);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS583S0200000_7(PdpStarter pdpStarter, AbstractC335230CyM abstractC335230CyM, int i) {
        super(2);
        this.$t = i;
        this.l1 = pdpStarter;
        this.l0 = abstractC335230CyM;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        NodeData nodeData;
        boolean z;
        Map<String, List<String>> mapLJIIJ;
        Map<String, List<String>> mapLJIIJ2;
        List<String> list;
        C0E5Z c0e5zLJIIIIZZ;
        String str = (String) obj;
        String str2 = (String) obj2;
        Map<String, NodeData> data = ((C362310E2g) aLambdaS583S0200000_7.l1).LIZIZ.getData();
        String strLJFF = null;
        if (data != null) {
            nodeData = data.get(str2);
        } else {
            nodeData = null;
        }
        InterfaceC362300E2f interfaceC362300E2f = (InterfaceC362300E2f) aLambdaS583S0200000_7.l0;
        if (nodeData != null && (c0e5zLJIIIIZZ = nodeData.LJIIIIZZ()) != null) {
            strLJFF = c0e5zLJIIIIZZ.LJFF();
        }
        C362020E1d c362020E1dLIZIZ = interfaceC362300E2f.LIZIZ(str2, strLJFF, nodeData);
        if (c362020E1dLIZIZ.LIZ) {
            if (c362020E1dLIZIZ.LIZIZ) {
                z = false;
            } else {
                z = true;
            }
        } else {
            Facade facadeLJIIJ = ((C362310E2g) aLambdaS583S0200000_7.l1).LIZ.LJIIJ();
            if (facadeLJIIJ != null && (mapLJIIJ2 = facadeLJIIJ.LJIIJ()) != null && (list = mapLJIIJ2.get(str)) != null) {
                list.remove(str2);
            }
            Facade facadeLJIIJ2 = ((C362310E2g) aLambdaS583S0200000_7.l1).LIZ.LJIIJ();
            if (facadeLJIIJ2 != null && (mapLJIIJ = facadeLJIIJ2.LJIIJ()) != null) {
                mapLJIIJ.remove(str2);
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        String errorMessage = (String) obj;
        String extraMessage = (String) obj2;
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(extraMessage, "extraMessage");
        C335050Cy4 c335050Cy4 = new C335050Cy4();
        c335050Cy4.a = "anchor_v3";
        c335050Cy4.post(null, null);
        C335120CyB c335120CyBLIZIZ = ((PdpStarter) aLambdaS583S0200000_7.l1).LIZIZ();
        Pair pair = TuplesKt.to("status_message", extraMessage);
        c335120CyBLIZIZ.getClass();
        C335120CyB.LIZ(pair);
        C335120CyB c335120CyBLIZIZ2 = ((PdpStarter) aLambdaS583S0200000_7.l1).LIZIZ();
        PdpSchemaProcessor schema = ((PdpStarter) aLambdaS583S0200000_7.l1).LJ;
        if (schema == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            schema = null;
        }
        c335120CyBLIZIZ2.getClass();
        Intrinsics.checkNotNullParameter(schema, "schema");
        C335120CyB.LIZIZ().LJIIIIZZ(-3, errorMessage);
        C335120CyB.LIZJ(schema);
        C335400Cyd c335400Cyd = C335400Cyd.LIZ;
        Context context = c335120CyBLIZIZ2.LIZ;
        c335400Cyd.getClass();
        C335130CyC c335130CyC = new C335130CyC();
        c335130CyC.a = null;
        c335130CyC.b = errorMessage;
        c335130CyC.c = schema;
        C335970CzY.LIZLLL(c335130CyC, context);
        ((AbstractC335230CyM) aLambdaS583S0200000_7.l0).LIZIZ(false);
        C0D4A.LIZIZ("PdpStarter action activity fail", null, 6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        Boolean boolValueOf;
        int iIntValue = ((Number) obj).intValue();
        List list = (List) aLambdaS583S0200000_7.l1;
        if (list != null) {
            boolValueOf = Boolean.valueOf(list.contains(Integer.valueOf(iIntValue)));
        } else {
            boolValueOf = null;
        }
        if (C337620D5h.LJIIIIZZ(boolValueOf)) {
            ((Function1) aLambdaS583S0200000_7.l0).invoke(C0E67.LIZJ(false, null, null, 7));
        } else {
            ((Function1) aLambdaS583S0200000_7.l0).invoke(C0E67.LIZ(false, true, "ttpay failed", null, null, 57));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        NodeData nodeData;
        String str = (String) obj2;
        Map<String, NodeData> data = ((C362310E2g) aLambdaS583S0200000_7.l1).LIZIZ.getData();
        if (data != null) {
            nodeData = data.get(str);
        } else {
            nodeData = null;
        }
        InterfaceC362300E2f interfaceC362300E2f = (InterfaceC362300E2f) aLambdaS583S0200000_7.l0;
        if (nodeData != null) {
            nodeData.LJIIIIZZ();
        }
        NodeData nodeDataLIZ = interfaceC362300E2f.LIZ(str, nodeData);
        if (nodeDataLIZ == null) {
            Map<String, NodeData> data2 = ((C362310E2g) aLambdaS583S0200000_7.l1).LIZ.getData();
            if (data2 != null) {
                data2.remove(str);
            }
        } else {
            Map<String, NodeData> data3 = ((C362310E2g) aLambdaS583S0200000_7.l1).LIZ.getData();
            if (data3 != null) {
                data3.put(str, nodeDataLIZ);
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, android.app.Activity, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        ?? activity = (Activity) obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        if (activity instanceof FragmentActivity) {
            ((Ref.ObjectRef) aLambdaS583S0200000_7.l1).element = activity;
            ((AbstractC335230CyM) aLambdaS583S0200000_7.l0).LIZIZ(true);
            ECLogService.INSTANCE.tag("SkuPanelHelperForSchema").i("tryWaitValidActivityCreated is success ");
        } else {
            ((AbstractC335230CyM) aLambdaS583S0200000_7.l0).LIZIZ(false);
            ECLogService.INSTANCE.tag("SkuPanelHelperForSchema").i("tryWaitValidActivityCreated is false ");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            if (!((SkuComponentComponent) aLambdaS583S0200000_7.l1).LJI((View) aLambdaS583S0200000_7.l0)) {
                ((SkuComponentComponent) aLambdaS583S0200000_7.l1).LJIIIZ();
                SkuComponentComponent skuComponentComponent = (SkuComponentComponent) aLambdaS583S0200000_7.l1;
                skuComponentComponent.LIZIZ(skuComponentComponent.LIZLLL, skuComponentComponent.LIZIZ, (View) aLambdaS583S0200000_7.l0);
            }
        } else {
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LJIILJJIL().LJIIIIZZ(-3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS583S0200000_7(C362310E2g c362310E2g, Map map, int i) {
        super(2);
        this.$t = i;
        this.l1 = c362310E2g;
        this.l0 = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0068 A[PHI: r7 r10
      0x0068: PHI (r7v2 java.util.List) = (r7v1 java.util.List), (r7v3 java.util.List) binds: [B:5:0x004d, B:7:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0068: PHI (r10v1 com.bytedance.jedi.arch.ext.list.DistinctBoolean) = (r10v0 com.bytedance.jedi.arch.ext.list.DistinctBoolean), (r10v2 com.bytedance.jedi.arch.ext.list.DistinctBoolean) binds: [B:5:0x004d, B:7:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$21(kotlin.jvm.internal.ALambdaS583S0200000_7 r11, java.lang.Object r12, java.lang.Object r13) {
        /*
            r0 = r13
            com.bytedance.jedi.arch.ext.list.IListState r12 = (com.bytedance.jedi.arch.ext.list.IListState) r12
            com.bytedance.jedi.arch.Async r0 = (com.bytedance.jedi.arch.Async) r0
            java.lang.String r1 = "$this$execute"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
            java.lang.String r1 = "loadMore"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.Object r1 = r0.invoke()
            kotlin.Pair r1 = (kotlin.Pair) r1
            if (r1 == 0) goto L88
            java.lang.Object r5 = r11.l1
            com.bytedance.jedi.arch.ext.list.ListViewModel r5 = (com.bytedance.jedi.arch.ext.list.ListViewModel) r5
            java.lang.Object r4 = r11.l0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            java.lang.Object r2 = r1.getFirst()
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r6 = r1.getSecond()
            com.bytedance.jedi.arch.ext.list.Payload r6 = (com.bytedance.jedi.arch.ext.list.Payload) r6
            int r3 = r2.size()
            r1 = 0
            r5.doOnLoadNextResult(r3, r1)
            com.bytedance.jedi.arch.State r1 = r12.getSubstate()
            com.bytedance.jedi.arch.ext.list.ListState r1 = (com.bytedance.jedi.arch.ext.list.ListState) r1
            java.util.List r1 = r1.getList()
            java.lang.Object r7 = r4.invoke(r1, r2)
            java.util.List r7 = (java.util.List) r7
            com.bytedance.jedi.arch.State r1 = r12.getSubstate()
            com.bytedance.jedi.arch.ext.list.ListState r1 = (com.bytedance.jedi.arch.ext.list.ListState) r1
            com.bytedance.jedi.arch.ext.list.DistinctBoolean r10 = r5.createEmpty(r1, r7)
            if (r6 == 0) goto L68
            com.bytedance.jedi.arch.State r5 = r12.getSubstate()
            com.bytedance.jedi.arch.ext.list.ListState r5 = (com.bytedance.jedi.arch.ext.list.ListState) r5
            X.0DWP r9 = new X.0DWP
            r9.<init>(r2)
            r7 = r7
            com.bytedance.jedi.arch.Async<java.util.List<T>> r8 = r5.refresh
            r10 = r10
            com.bytedance.jedi.arch.ext.list.ListState r1 = r5.copy(r6, r7, r8, r9, r10)
            com.bytedance.jedi.arch.NestedState r1 = r12.newSubstate(r1)
            if (r1 != 0) goto L7f
        L68:
            com.bytedance.jedi.arch.State r5 = r12.getSubstate()
            com.bytedance.jedi.arch.ext.list.ListState r5 = (com.bytedance.jedi.arch.ext.list.ListState) r5
            X.0DWP r9 = new X.0DWP
            r9.<init>(r2)
            P extends com.bytedance.jedi.arch.ext.list.Payload r6 = r5.payload
            com.bytedance.jedi.arch.Async<java.util.List<T>> r8 = r5.refresh
            com.bytedance.jedi.arch.ext.list.ListState r1 = r5.copy(r6, r7, r8, r9, r10)
            com.bytedance.jedi.arch.NestedState r1 = r12.newSubstate(r1)
        L7f:
            java.lang.String r2 = "null cannot be cast to non-null type S of com.bytedance.jedi.arch.ext.list.ListViewModel.manualLoadMore.<no name provided>.invoke.<no name provided>.invoke$lambda$1"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            com.bytedance.jedi.arch.ext.list.IListState r1 = (com.bytedance.jedi.arch.ext.list.IListState) r1
            if (r1 != 0) goto Lbc
        L88:
            java.lang.Object r3 = r11.l1
            com.bytedance.jedi.arch.ext.list.ListViewModel r3 = (com.bytedance.jedi.arch.ext.list.ListViewModel) r3
            boolean r1 = r0 instanceof X.C0DWN
            if (r1 == 0) goto Lbd
            X.0DWN r0 = (X.C0DWN) r0
            java.lang.Throwable r2 = r0.LIZ
            r1 = 0
            r3.doOnLoadNextResult(r1, r2)
            com.bytedance.jedi.arch.State r1 = r12.getSubstate()
            com.bytedance.jedi.arch.ext.list.ListState r1 = (com.bytedance.jedi.arch.ext.list.ListState) r1
            X.0DWN r5 = new X.0DWN
            java.lang.Throwable r0 = r0.LIZ
            r5.<init>(r0)
            P extends com.bytedance.jedi.arch.ext.list.Payload r2 = r1.payload
            java.util.List<T> r3 = r1.list
            com.bytedance.jedi.arch.Async<java.util.List<T>> r4 = r1.refresh
            com.bytedance.jedi.arch.ext.list.DistinctBoolean r6 = r1.isEmpty
            com.bytedance.jedi.arch.ext.list.ListState r0 = r1.copy(r2, r3, r4, r5, r6)
            com.bytedance.jedi.arch.NestedState r1 = r12.newSubstate(r0)
        Lb5:
            java.lang.String r0 = "null cannot be cast to non-null type S of com.bytedance.jedi.arch.ext.list.ListViewModel.manualLoadMore.<no name provided>.invoke.<no name provided>.invoke$lambda$2"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.bytedance.jedi.arch.ext.list.IListState r1 = (com.bytedance.jedi.arch.ext.list.IListState) r1
        Lbc:
            return r1
        Lbd:
            com.bytedance.jedi.arch.State r0 = r12.getSubstate()
            com.bytedance.jedi.arch.ext.list.ListState r0 = (com.bytedance.jedi.arch.ext.list.ListState) r0
            X.0DWO r4 = new X.0DWO
            r4.<init>()
            P extends com.bytedance.jedi.arch.ext.list.Payload r1 = r0.payload
            java.util.List<T> r2 = r0.list
            com.bytedance.jedi.arch.Async<java.util.List<T>> r3 = r0.refresh
            com.bytedance.jedi.arch.ext.list.DistinctBoolean r5 = r0.isEmpty
            com.bytedance.jedi.arch.ext.list.ListState r0 = r0.copy(r1, r2, r3, r4, r5)
            com.bytedance.jedi.arch.NestedState r1 = r12.newSubstate(r0)
            goto Lb5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS583S0200000_7.invoke$21(kotlin.jvm.internal.ALambdaS583S0200000_7, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$22(kotlin.jvm.internal.ALambdaS583S0200000_7 r12, java.lang.Object r13, java.lang.Object r14) {
        /*
            com.bytedance.jedi.arch.ext.list.IListState r13 = (com.bytedance.jedi.arch.ext.list.IListState) r13
            com.bytedance.jedi.arch.Async r14 = (com.bytedance.jedi.arch.Async) r14
            java.lang.String r0 = "$this$execute"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "refresh"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.Object r0 = r14.invoke()
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto L7d
            java.lang.Object r3 = r12.l0
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            java.lang.Object r1 = r12.l1
            com.bytedance.jedi.arch.ext.list.ListViewModel r1 = (com.bytedance.jedi.arch.ext.list.ListViewModel) r1
            java.lang.Object r2 = r0.getFirst()
            java.lang.Object r4 = r0.getSecond()
            com.bytedance.jedi.arch.ext.list.Payload r4 = (com.bytedance.jedi.arch.ext.list.Payload) r4
            com.bytedance.jedi.arch.State r0 = r13.getSubstate()
            com.bytedance.jedi.arch.ext.list.ListState r0 = (com.bytedance.jedi.arch.ext.list.ListState) r0
            java.util.List r0 = r0.getList()
            java.lang.Object r9 = r3.invoke(r0, r2)
            java.util.List r9 = (java.util.List) r9
            com.bytedance.jedi.arch.State r0 = r13.getSubstate()
            com.bytedance.jedi.arch.ext.list.ListState r0 = (com.bytedance.jedi.arch.ext.list.ListState) r0
            com.bytedance.jedi.arch.ext.list.DistinctBoolean r12 = r1.createEmpty(r0, r9)
            if (r4 == 0) goto L5d
            com.bytedance.jedi.arch.State r3 = r13.getSubstate()
            com.bytedance.jedi.arch.ext.list.ListState r3 = (com.bytedance.jedi.arch.ext.list.ListState) r3
            X.0DWP r6 = new X.0DWP
            r6.<init>(r2)
            r5 = r9
            com.bytedance.jedi.arch.Async<java.util.List<T>> r7 = r3.loadMore
            r8 = r12
            com.bytedance.jedi.arch.ext.list.ListState r0 = r3.copy(r4, r5, r6, r7, r8)
            com.bytedance.jedi.arch.NestedState r1 = r13.newSubstate(r0)
            if (r1 != 0) goto L74
        L5d:
            com.bytedance.jedi.arch.State r7 = r13.getSubstate()
            com.bytedance.jedi.arch.ext.list.ListState r7 = (com.bytedance.jedi.arch.ext.list.ListState) r7
            X.0DWP r10 = new X.0DWP
            r10.<init>(r2)
            P extends com.bytedance.jedi.arch.ext.list.Payload r8 = r7.payload
            com.bytedance.jedi.arch.Async<java.util.List<T>> r11 = r7.loadMore
            com.bytedance.jedi.arch.ext.list.ListState r0 = r7.copy(r8, r9, r10, r11, r12)
            com.bytedance.jedi.arch.NestedState r1 = r13.newSubstate(r0)
        L74:
            java.lang.String r0 = "null cannot be cast to non-null type S of com.bytedance.jedi.arch.ext.list.ListViewModel.manualRefresh.<no name provided>.invoke.<no name provided>.invoke$lambda$1"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.bytedance.jedi.arch.ext.list.IListState r1 = (com.bytedance.jedi.arch.ext.list.IListState) r1
            if (r1 != 0) goto La7
        L7d:
            boolean r0 = r14 instanceof X.C0DWN
            if (r0 == 0) goto La8
            com.bytedance.jedi.arch.State r1 = r13.getSubstate()
            com.bytedance.jedi.arch.ext.list.ListState r1 = (com.bytedance.jedi.arch.ext.list.ListState) r1
            X.0DWN r4 = new X.0DWN
            X.0DWN r14 = (X.C0DWN) r14
            java.lang.Throwable r0 = r14.LIZ
            r4.<init>(r0)
            P extends com.bytedance.jedi.arch.ext.list.Payload r2 = r1.payload
            java.util.List<T> r3 = r1.list
            com.bytedance.jedi.arch.Async<java.util.List<T>> r5 = r1.loadMore
            com.bytedance.jedi.arch.ext.list.DistinctBoolean r6 = r1.isEmpty
            com.bytedance.jedi.arch.ext.list.ListState r0 = r1.copy(r2, r3, r4, r5, r6)
            com.bytedance.jedi.arch.NestedState r1 = r13.newSubstate(r0)
        La0:
            java.lang.String r0 = "null cannot be cast to non-null type S of com.bytedance.jedi.arch.ext.list.ListViewModel.manualRefresh.<no name provided>.invoke.<no name provided>.invoke$lambda$2"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.bytedance.jedi.arch.ext.list.IListState r1 = (com.bytedance.jedi.arch.ext.list.IListState) r1
        La7:
            return r1
        La8:
            com.bytedance.jedi.arch.State r0 = r13.getSubstate()
            com.bytedance.jedi.arch.ext.list.ListState r0 = (com.bytedance.jedi.arch.ext.list.ListState) r0
            X.0DWO r3 = new X.0DWO
            r3.<init>()
            P extends com.bytedance.jedi.arch.ext.list.Payload r1 = r0.payload
            java.util.List<T> r2 = r0.list
            com.bytedance.jedi.arch.Async<java.util.List<T>> r4 = r0.loadMore
            com.bytedance.jedi.arch.ext.list.DistinctBoolean r5 = r0.isEmpty
            com.bytedance.jedi.arch.ext.list.ListState r0 = r0.copy(r1, r2, r3, r4, r5)
            com.bytedance.jedi.arch.NestedState r1 = r13.newSubstate(r0)
            goto La0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS583S0200000_7.invoke$22(kotlin.jvm.internal.ALambdaS583S0200000_7, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS583S0200000_7(ECSaveQRCodeMethod eCSaveQRCodeMethod, ECBaseBridgeMethod.IReturn iReturn, int i) {
        super(2);
        this.$t = i;
        this.l1 = eCSaveQRCodeMethod;
        this.l0 = iReturn;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS583S0200000_7 aLambdaS583S0200000_7, Object obj, Object obj2) {
        Context context;
        int width;
        List<TextWithOneIconElement> buttonList;
        Object next;
        ImageModel icon;
        String id;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String friendAvatarUrl = (String) obj2;
        Intrinsics.checkNotNullParameter(friendAvatarUrl, "friendAvatarUrl");
        if (zBooleanValue && friendAvatarUrl.length() != 0) {
            final C325280CiJ c325280CiJ = (C325280CiJ) aLambdaS583S0200000_7.l1;
            TextWithOneIconElementView textWithOneIconElementView = (TextWithOneIconElementView) aLambdaS583S0200000_7.l0;
            TagsScrollBoxComponent tagsScrollBoxComponent = c325280CiJ.c;
            LocalImage local = null;
            if (tagsScrollBoxComponent != null && (buttonList = tagsScrollBoxComponent.getButtonList()) != null) {
                Iterator<T> it = buttonList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        Action action = ((TextWithOneIconElement) next).getAction();
                        if (action != null) {
                            id = action.getId();
                        } else {
                            id = null;
                        }
                        if (Intrinsics.areEqual(id, "action_share")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                TextWithOneIconElement textWithOneIconElement = (TextWithOneIconElement) next;
                if (textWithOneIconElement != null && (icon = textWithOneIconElement.getIcon()) != null) {
                    local = icon.getLocal();
                }
            }
            TagsScrollBoxComponentView tagsScrollBoxComponentView = c325280CiJ.b;
            if (tagsScrollBoxComponentView != null && (context = tagsScrollBoxComponentView.getContext()) != null) {
                final SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
                ECUrlModel eCUrlModel = new ECUrlModel();
                eCUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(friendAvatarUrl));
                int height = 20;
                if (local != null) {
                    width = local.getWidth();
                } else {
                    width = 20;
                }
                eCUrlModel.setWidth(width);
                if (local != null) {
                    height = local.getHeight();
                }
                eCUrlModel.setHeight(height);
                ECLiveImageUtils.bindImageToTargetSize(simpleDraweeView, eCUrlModel, true);
                simpleDraweeView.getHierarchy().setRoundingParams(RoundingParams.asCircle());
                simpleDraweeView.setAlpha(0.0f);
                simpleDraweeView.setScaleX(0.0f);
                simpleDraweeView.setScaleY(0.0f);
                simpleDraweeView.setVisibility(4);
                textWithOneIconElementView.addView(simpleDraweeView);
                c325280CiJ.l = simpleDraweeView;
                final ViewPropertyAnimator listener = simpleDraweeView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(800L).setListener(new AbstractC325240CiF() { // from class: X.0CiG
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        InterfaceC325270CiI interfaceC325270CiI = c325280CiJ.f;
                        if (interfaceC325270CiI != null) {
                            interfaceC325270CiI.LIZIZ();
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(listener, "setListener(...)");
                final View iconView = textWithOneIconElementView.getIconView();
                if (iconView != null) {
                    c325280CiJ.f1464m = iconView;
                    iconView.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(500L).setListener(new AbstractC325240CiF() { // from class: X.0CiH
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            iconView.setVisibility(4);
                            simpleDraweeView.setVisibility(0);
                            listener.start();
                        }
                    }).start();
                }
            }
            InterfaceC325270CiI interfaceC325270CiI = ((C325280CiJ) aLambdaS583S0200000_7.l1).f;
            if (interfaceC325270CiI != null) {
                interfaceC325270CiI.LIZ(true);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS583S0200000_7(ECBaseBridgeMethod.IReturn iReturn, JSONObject jSONObject, int i) {
        super(2);
        this.$t = i;
        this.l1 = iReturn;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS583S0200000_7(CartDialogFragment cartDialogFragment, View view, int i) {
        super(2);
        this.$t = i;
        this.l1 = cartDialogFragment;
        this.l0 = view;
    }
}
