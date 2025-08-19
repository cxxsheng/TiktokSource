package kotlin.jvm.internal;

import X.C428070Gji;
import X.InterfaceC428140Gjp;
import Y.AUListenerS195S0100000_9;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.materialscheck.MaterialsCheckComponent;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;

/* loaded from: classes2.dex */
public class ALambdaS72S0100100_9 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS72S0100100_9 aLambdaS72S0100100_9) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("length: ");
        sb.append(((JSONArray) aLambdaS72S0100100_9.l0).length());
        sb.append(", cost duration: ");
        sb.append(System.currentTimeMillis() - aLambdaS72S0100100_9.j1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS72S0100100_9 aLambdaS72S0100100_9) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("length: ");
        sb.append(((JSONArray) aLambdaS72S0100100_9.l0).length());
        sb.append(", cost duration: ");
        sb.append(System.currentTimeMillis() - aLambdaS72S0100100_9.j1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS72S0100100_9 aLambdaS72S0100100_9) {
        String str;
        MaterialsCheckComponent materialsCheckComponent = (MaterialsCheckComponent) aLambdaS72S0100100_9.l0;
        InterfaceC428140Gjp interfaceC428140Gjp = (InterfaceC428140Gjp) materialsCheckComponent.c.getValue(materialsCheckComponent, MaterialsCheckComponent.h[1]);
        if (interfaceC428140Gjp != null) {
            String[] strArr = new String[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("素材检查：");
            if (((MaterialsCheckComponent) aLambdaS72S0100100_9.l0).f instanceof C428070Gji) {
                str = "通过";
            } else {
                str = "失败";
            }
            sb.append(str);
            sb.append(' ');
            sb.append(aLambdaS72S0100100_9.j1);
            sb.append("ms");
            strArr[0] = StringBuilderCache.release(sb);
            interfaceC428140Gjp.z30(true, strArr);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS72S0100100_9 aLambdaS72S0100100_9) {
        float fFloatValue;
        InfiniAILivePhotoComponent infiniAILivePhotoComponent = (InfiniAILivePhotoComponent) aLambdaS72S0100100_9.l0;
        int i = (int) ((aLambdaS72S0100100_9.j1 / 1000) / 60);
        infiniAILivePhotoComponent.e.setValue(Integer.valueOf(i));
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(infiniAILivePhotoComponent.getCreationData());
        if (aigcLivePhotoInfoLJJIIJ != null) {
            aigcLivePhotoInfoLJJIIJ.setEstimatedMinutes(i);
        }
        ((InfiniAILivePhotoComponent) aLambdaS72S0100100_9.l0).t0(false);
        InfiniAILivePhotoComponent infiniAILivePhotoComponent2 = (InfiniAILivePhotoComponent) aLambdaS72S0100100_9.l0;
        float[] fArr = new float[2];
        Float value = infiniAILivePhotoComponent2.d.getValue();
        if (value != null) {
            fFloatValue = value.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        fArr[0] = fFloatValue;
        fArr[1] = 100.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        long j = aLambdaS72S0100100_9.j1;
        InfiniAILivePhotoComponent infiniAILivePhotoComponent3 = (InfiniAILivePhotoComponent) aLambdaS72S0100100_9.l0;
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS195S0100000_9(infiniAILivePhotoComponent3, 8));
        valueAnimatorOfFloat.start();
        infiniAILivePhotoComponent2.A = valueAnimatorOfFloat;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S0100100_9(MaterialsCheckComponent materialsCheckComponent, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = materialsCheckComponent;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S0100100_9(InfiniAILivePhotoComponent infiniAILivePhotoComponent, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniAILivePhotoComponent;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S0100100_9(JSONArray jSONArray, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONArray;
        this.j1 = j;
    }
}
