package kotlin.jvm.internal;

import X.C501180JeL;
import X.C528780Khl;
import X.C535150Ks2;
import cn.ever.cloud.sdk.entity.EcTaskItem;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.dynamic.ui.DynamicVideoRecordActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public class ALambdaS61S0301000_12 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS61S0301000_12 aLambdaS61S0301000_12) {
        EcTaskItem ecTaskItemCopy;
        C501180JeL.LIZ("EcAssetUploadComponent [retry] success");
        EcTaskItem ecTaskItem = new EcTaskItem(String.valueOf(((EcAssetUploadComponent) aLambdaS61S0301000_12.l2).t0().LIZIZ), ((C528780Khl) aLambdaS61S0301000_12.l0).LIZIZ, 1, null, null, null);
        EcTaskItem ecTaskItem2 = (EcTaskItem) aLambdaS61S0301000_12.l1;
        if (ecTaskItem2 != null && (ecTaskItemCopy = ecTaskItem2.copy(ecTaskItem2.taskKey, ecTaskItem2.assetId, 1, ecTaskItem2.errCode, ecTaskItem2.errMsg, ecTaskItem2.completePath)) != null) {
            ecTaskItem = ecTaskItemCopy;
        }
        ((EcAssetUploadComponent) aLambdaS61S0301000_12.l2).r.LJI(new Triple<>(Integer.valueOf(aLambdaS61S0301000_12.i3), (C528780Khl) aLambdaS61S0301000_12.l0, ecTaskItem));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS61S0301000_12 aLambdaS61S0301000_12) {
        DynamicVideoRecordActivity dynamicVideoRecordActivity = (DynamicVideoRecordActivity) aLambdaS61S0301000_12.l2;
        if (CreativePermissionManager.LJIJI(dynamicVideoRecordActivity, (String[]) ((ArrayList) C535150Ks2.LIZIZ(dynamicVideoRecordActivity, (List) aLambdaS61S0301000_12.l0)).toArray(new String[0]))) {
            CreativePermissionManager.LJJ((DynamicVideoRecordActivity) aLambdaS61S0301000_12.l2, null);
            ((DynamicVideoRecordActivity) aLambdaS61S0301000_12.l2).finish();
        } else {
            C535150Ks2.LIZ(new ALambdaS843S0100000_12((Function0) aLambdaS61S0301000_12.l1, (Function0<Unit>) 368), (DynamicVideoRecordActivity) aLambdaS61S0301000_12.l2, (List) aLambdaS61S0301000_12.l0, aLambdaS61S0301000_12.i3, new ALambdaS843S0100000_12((DynamicVideoRecordActivity) aLambdaS61S0301000_12.l2, 369));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS61S0301000_12(DynamicVideoRecordActivity dynamicVideoRecordActivity, DynamicVideoRecordActivity dynamicVideoRecordActivity2, List<String> list, int i, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = dynamicVideoRecordActivity;
        this.l0 = dynamicVideoRecordActivity2;
        this.i3 = list;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0301000_12(EcAssetUploadComponent ecAssetUploadComponent, C528780Khl c528780Khl, EcTaskItem ecTaskItem, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = ecAssetUploadComponent;
        this.l0 = c528780Khl;
        this.l1 = ecTaskItem;
        this.i3 = i;
    }
}
