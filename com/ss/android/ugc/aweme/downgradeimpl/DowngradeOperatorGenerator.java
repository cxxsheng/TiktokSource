package com.ss.android.ugc.aweme.downgradeimpl;

import android.view.View;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.EntranceComponents;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IData;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperatorGenerator;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.OperateLevel;

/* loaded from: classes19.dex */
public final class DowngradeOperatorGenerator implements IOperatorGenerator {
    @Override // com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperatorGenerator
    public final IOperator LIZ(OperateLevel operateLevel) {
        return new IOperator() { // from class: X.0flD
            @Override // com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator
            public final void LIZ(boolean z, View.OnClickListener onClickListener) {
            }

            @Override // com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator
            public final boolean LIZIZ(EntranceComponents entranceComponents) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator
            public final void LIZJ(C1143750flC c1143750flC) {
            }

            @Override // com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator
            public final <T extends IData> boolean operate(T t2) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator
            public final boolean recoverDefault(EntranceComponents entranceComponents) {
                return false;
            }
        };
    }
}
