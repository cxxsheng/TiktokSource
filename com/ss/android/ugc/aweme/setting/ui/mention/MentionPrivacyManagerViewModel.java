package com.ss.android.ugc.aweme.setting.ui.mention;

import X.C19270310Kk;
import X.C2397761Imx;
import android.text.TextUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.utils.BaseViewModel;
import com.ss.android.ugc.aweme.utils.base.NormalRequestAction;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes13.dex */
public final class MentionPrivacyManagerViewModel extends BaseViewModel implements NormalRequestAction<Pair<? extends String, ? extends Integer>> {
    public final Lazy e;
    public final MutableSharedFlow f;

    @Override // com.ss.android.ugc.aweme.utils.base.NormalRequestAction
    public final Unit Hr() {
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请重试");
        return Unit.INSTANCE;
    }

    public MentionPrivacyManagerViewModel() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(399));
        this.e = lazy;
        this.f = (MutableSharedFlow) lazy.getValue();
    }

    @Override // com.ss.android.ugc.aweme.utils.base.NormalRequestAction
    public final Object pv(Object obj, Continuation<? super Unit> continuation) {
        return NormalRequestAction.DefaultImpls.LIZ(this, obj, continuation);
    }

    @Override // com.ss.android.ugc.aweme.utils.base.NormalRequestAction
    public final Object Qr0(Pair<? extends String, ? extends Integer> pair, Continuation continuation) {
        String str;
        Pair<? extends String, ? extends Integer> pair2 = pair;
        BaseResponse pushSettingItem = C2397761Imx.LIZIZ.setPushSettingItem(pair2.getFirst(), pair2.getSecond().intValue());
        if (pushSettingItem != null && pushSettingItem.status_code == 0) {
            int iIntValue = pair2.getSecond().intValue();
            C19270310Kk c19270310Kk = C19270310Kk.LIZIZ;
            String str2 = "public";
            if (c19270310Kk.LJJ().LIZIZ()) {
                str = "public";
            } else {
                str = "private";
            }
            if (iIntValue != 1) {
                str2 = "private";
            }
            if (!TextUtils.equals(str, str2)) {
                c19270310Kk.LJIJJLI().LIZIZ(str, str2);
            }
            c19270310Kk.LJJ().LIZ(pair2.getSecond().intValue());
        }
        Object objEmit = ((MutableSharedFlow) this.e.getValue()).emit(Boxing.boxInt(0), continuation);
        if (objEmit != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        return objEmit;
    }
}
