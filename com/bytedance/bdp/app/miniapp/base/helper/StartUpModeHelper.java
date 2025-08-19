package com.bytedance.bdp.app.miniapp.base.helper;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.bdpservice.StartModeConfig;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapphost.entity.OatVerifyEntity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class StartUpModeHelper {
    public static final StartUpModeHelper INSTANCE = new StartUpModeHelper();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(42));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(46));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(44));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(45));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(43));

    public final SchemaInfo.LaunchMode getStartUpLaunchMode(SchemaInfo schemaInfo) {
        SchemaInfo.LaunchMode launchMode;
        if (schemaInfo != null && (launchMode = schemaInfo.getLaunchMode()) != null) {
            return launchMode;
        }
        return LIZ(schemaInfo, 4).launchMode;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x024e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.bdp.app.miniapp.bdpservice.StartModeConfig LIZ(com.bytedance.bdp.bdpbase.schema.SchemaInfo r18, int r19) {
        /*
            Method dump skipped, instructions count: 945
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.base.helper.StartUpModeHelper.LIZ(com.bytedance.bdp.bdpbase.schema.SchemaInfo, int):com.bytedance.bdp.app.miniapp.bdpservice.StartModeConfig");
    }

    public static String LIZIZ(BdpStartUpParam bdpStartUpParam, SchemaInfo schemaInfo, int i) {
        String startMode;
        if (bdpStartUpParam != null) {
            startMode = bdpStartUpParam.getStartMode();
        } else {
            startMode = null;
        }
        if (!TextUtils.isEmpty(startMode)) {
            Intrinsics.checkNotNull(startMode);
            return startMode;
        }
        StartModeConfig startModeConfigLIZ = LIZ(schemaInfo, i);
        OatVerifyEntity oatVerifyEntity = startModeConfigLIZ.LIZJ;
        if (oatVerifyEntity != null && bdpStartUpParam != null) {
            bdpStartUpParam.setOatVerifyResult(oatVerifyEntity);
        }
        String str = startModeConfigLIZ.processMode;
        Intrinsics.checkNotNullExpressionValue(str, "{\n            val config…fig.processMode\n        }");
        return str;
    }
}
