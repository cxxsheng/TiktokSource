package com.ss.android.ugc.aweme.pad_impl.fold.common;

import X.C01E2;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService;
import com.ss.android.ugc.aweme.pad_impl.experiment.FoldInitTaskOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils;
import com.ss.android.ugc.aweme.pad_impl.init.FoldInitTask;
import com.ss.android.ugc.aweme.pad_impl.init.FoldInitTaskV2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FoldCommonServiceImpl implements IFoldCommonService {
    public static volatile FoldCommonServiceImpl LIZ;

    public static FoldCommonServiceImpl LJI() {
        if (LIZ == null) {
            synchronized (FoldCommonServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FoldCommonServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    public final int[] LIZLLL() {
        return FoldUtils.LJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    public final boolean LJ() {
        return FoldUtils.LJI();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    @Deprecated(message = "接口并不能确保设备判断准确，请使用断点框架，监听屏幕尺寸变化更新UI。建议使用V3", replaceWith = @ReplaceWith(expression = "addBreakPointChangeListener", imports = {"com.bytedance.dux.window.DuxWindowAdaptManager"}))
    public final int getFoldStatusV2() {
        return FoldUtils.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    @Deprecated(message = "接口并不能确保设备判断准确，推荐使用断点框架，监听屏幕尺寸变化更新UI。", replaceWith = @ReplaceWith(expression = "addBreakPointChangeListener", imports = {"com.bytedance.dux.window.DuxWindowAdaptManager"}))
    public final int getFoldType() {
        return FoldUtils.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    public final boolean isFoldDevice() {
        return FoldUtils.LJI();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    @Deprecated(message = "接口并不能确保设备判断准确，请使用断点框架，监听屏幕尺寸变化更新UI。 建议使用V3", replaceWith = @ReplaceWith(expression = "addBreakPointChangeListener", imports = {"com.bytedance.dux.window.DuxWindowAdaptManager"}))
    public final int getFoldStatus() {
        int iLIZ = FoldUtils.LIZ();
        if (iLIZ == 4) {
            return 3;
        }
        return iLIZ;
    }

    public static IFoldCommonService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFoldCommonService.class, false);
        if (serviceFromMap != null) {
            return (IFoldCommonService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    public final LegoTask LIZ() {
        Lazy lazy = FoldInitTaskOptExperiment.LIZ;
        if (((Boolean) FoldInitTaskOptExperiment.LIZ.getValue()).booleanValue()) {
            return new FoldInitTaskV2();
        }
        return new FoldInitTask();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    public final void LIZJ() {
        int i;
        int[] iArrLJFF = FoldUtils.LJFF();
        int i2 = iArrLJFF[0];
        if (i2 > 0 && (i = iArrLJFF[1]) > 0) {
            Integer num = FoldUtils.LIZLLL;
            if (num == null || num.intValue() != i2) {
                FoldUtils.LIZLLL = Integer.valueOf(i2);
                FoldUtils.LIZ.storeInt("fold_out_screen_width", i2);
                if (!((Boolean) C01E2.LIZ.getValue()).booleanValue()) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("outside_screen_width", i2);
                    AppLog.setCustomerHeader(bundle);
                }
            }
            Integer num2 = FoldUtils.LJ;
            if (num2 == null || num2.intValue() != i) {
                FoldUtils.LJ = Integer.valueOf(i);
                FoldUtils.LIZ.storeInt("fold_out_screen_height", i);
                if (!((Boolean) C01E2.LIZ.getValue()).booleanValue()) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putFloat("outside_screen_height", i);
                    AppLog.setCustomerHeader(bundle2);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService
    public final int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return FoldUtils.LIZJ(context);
    }
}
