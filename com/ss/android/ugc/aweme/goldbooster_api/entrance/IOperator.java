package com.ss.android.ugc.aweme.goldbooster_api.entrance;

import X.C1143750flC;
import android.view.View;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.jvm.JvmStatic;

/* loaded from: classes19.dex */
public interface IOperator {
    public static final Companion Companion = Companion.LIZ;

    void LIZ(boolean z, View.OnClickListener onClickListener);

    boolean LIZIZ(EntranceComponents entranceComponents);

    void LIZJ(C1143750flC c1143750flC);

    <T extends IData> boolean operate(T t2);

    boolean recoverDefault(EntranceComponents entranceComponents);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        @JvmStatic
        public final IOperator from(OperateLevel operateLevel) {
            return ((IOperatorGenerator) ServiceManager.get().getService(IOperatorGenerator.class)).LIZ(operateLevel);
        }
    }

    public static final class DefaultImpls {
        public static /* synthetic */ void setClickAction$default(IOperator iOperator, View.OnClickListener onClickListener, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                iOperator.LIZ(z, onClickListener);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setClickAction");
        }
    }
}
