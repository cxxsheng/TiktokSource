package kotlin.jvm.internal;

import X.C1869800yeF;
import X.C20318914Vs;
import X.InterfaceC1869760yeB;
import android.graphics.Rect;
import com.bytedance.android.monitorV2.lynx.impl.blank.BlankViewDetector;
import com.bytedance.locallife.tempo2.pipeline.task.ProtoTreeTaskKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.ss.android.ugc.gamora.editor.image.extract.ConcurrentImageGroupUploader;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes32.dex */
public class ALambdaS352S0300000_37 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS352S0300000_37 aLambdaS352S0300000_37, Object obj, Object obj2) {
        boolean z;
        String key = (String) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && C1869800yeF.LIZLLL(key)) {
            ((Map) aLambdaS352S0300000_37.l1).put(C1869800yeF.LIZJ(key), str);
            ProtoTreeTaskKt.LIZ((InterfaceC1869760yeB) aLambdaS352S0300000_37.l2, str, (Function1) aLambdaS352S0300000_37.l0);
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS352S0300000_37 aLambdaS352S0300000_37, Object obj, Object obj2) {
        boolean z;
        String key = (String) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && C1869800yeF.LIZLLL(key)) {
            ((Map) aLambdaS352S0300000_37.l1).put(C1869800yeF.LIZJ(key), str);
            ProtoTreeTaskKt.LIZ((InterfaceC1869760yeB) aLambdaS352S0300000_37.l2, str, (Function1) aLambdaS352S0300000_37.l0);
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS352S0300000_37 aLambdaS352S0300000_37, Object obj, Object obj2) {
        boolean z;
        String key = (String) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && C1869800yeF.LIZLLL(key)) {
            ((Map) aLambdaS352S0300000_37.l1).put(C1869800yeF.LIZJ(key), str);
            ProtoTreeTaskKt.LIZ((InterfaceC1869760yeB) aLambdaS352S0300000_37.l2, str, (Function1) aLambdaS352S0300000_37.l0);
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS352S0300000_37 aLambdaS352S0300000_37, Object obj, Object obj2) {
        boolean z;
        String key = (String) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && C1869800yeF.LIZLLL(key)) {
            ((Map) aLambdaS352S0300000_37.l1).put(C1869800yeF.LIZJ(key), str);
            ProtoTreeTaskKt.LIZ((InterfaceC1869760yeB) aLambdaS352S0300000_37.l2, str, (Function1) aLambdaS352S0300000_37.l0);
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS352S0300000_37 aLambdaS352S0300000_37, Object obj, Object obj2) {
        boolean z;
        String key = (String) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && C1869800yeF.LIZLLL(key)) {
            ((Map) aLambdaS352S0300000_37.l1).put(C1869800yeF.LIZJ(key), str);
            ProtoTreeTaskKt.LIZ((InterfaceC1869760yeB) aLambdaS352S0300000_37.l2, str, (Function1) aLambdaS352S0300000_37.l0);
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS352S0300000_37 aLambdaS352S0300000_37, Object obj, Object obj2) {
        LynxView v = (LynxView) obj;
        Rect bound = (Rect) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(bound, "bound");
        int i = bound.left;
        Rect rect = (Rect) aLambdaS352S0300000_37.l2;
        int i2 = i - rect.left;
        int i3 = bound.top - rect.top;
        BlankViewDetector blankViewDetector = (BlankViewDetector) aLambdaS352S0300000_37.l1;
        C20318914Vs c20318914Vs = (C20318914Vs) aLambdaS352S0300000_37.l0;
        UIGroup<UIBody.UIBodyView> lynxUIRoot = v.getLynxUIRoot();
        Intrinsics.checkNotNullExpressionValue(lynxUIRoot, "v.lynxUIRoot");
        int width = v.getWidth() + i2;
        int height = i3 + v.getHeight();
        blankViewDetector.getClass();
        BlankViewDetector.LIZIZ(c20318914Vs, lynxUIRoot, 0, 0, i2, i3, width, height);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS352S0300000_37 aLambdaS352S0300000_37, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        BDImageInfo infoNotNull = (BDImageInfo) obj2;
        Intrinsics.checkNotNullParameter(infoNotNull, "infoNotNull");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ConcurrentImageGroupUploader) aLambdaS352S0300000_37.l2).LIZLLL);
        sb.append(" index:");
        sb.append(iIntValue);
        sb.append(" failed");
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((BDImageUploader) aLambdaS352S0300000_37.l1).close();
        ConcurrentImageGroupUploader concurrentImageGroupUploader = (ConcurrentImageGroupUploader) aLambdaS352S0300000_37.l2;
        ConcurrentImageGroupUploader.LIZJ(concurrentImageGroupUploader, (BDImageInfo) aLambdaS352S0300000_37.l0, concurrentImageGroupUploader.LIZLLL);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS352S0300000_37(Rect rect, BlankViewDetector blankViewDetector, C20318914Vs c20318914Vs, int i) {
        super(2);
        this.$t = i;
        this.l2 = rect;
        this.l1 = blankViewDetector;
        this.l0 = c20318914Vs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS352S0300000_37(Map map, Map<String, String> map2, InterfaceC1869760yeB interfaceC1869760yeB, Function1<? super Long, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = map;
        this.l2 = map2;
        this.l0 = interfaceC1869760yeB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS352S0300000_37(ConcurrentImageGroupUploader concurrentImageGroupUploader, BDImageUploader bDImageUploader, BDImageInfo bDImageInfo, int i) {
        super(2);
        this.$t = i;
        this.l2 = concurrentImageGroupUploader;
        this.l1 = bDImageUploader;
        this.l0 = bDImageInfo;
    }
}
