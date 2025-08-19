package com.ss.android.ugc.aweme.awemepaas_adapt;

import X.AbstractC21647719h2;
import X.C0LNW;
import X.C112J;
import X.C112K;
import X.C1BNM;
import X.C1BQH;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.list.SessionListPreloadTask;
import com.ss.android.ugc.aweme.im.service.popview.MessagePopViewTrigger;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DefaultIMDouyinOnlyFlavorService implements IIMDouyinOnlyFlavorService {
    public static volatile DefaultIMDouyinOnlyFlavorService LIZ;

    public static DefaultIMDouyinOnlyFlavorService LJII() {
        if (LIZ == null) {
            synchronized (DefaultIMDouyinOnlyFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultIMDouyinOnlyFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IIMDouyinOnlyFlavorService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IIMDouyinOnlyFlavorService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IIMDouyinOnlyFlavorService
    public final void LJ(C1BQH mTabChangeManager, AbstractC21647719h2 stateManager, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(mTabChangeManager, "mTabChangeManager");
        Intrinsics.checkNotNullParameter(stateManager, "stateManager");
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IIMDouyinOnlyFlavorService
    public final SessionListPreloadTask LIZLLL() {
        return new SessionListPreloadTask();
    }

    public static IIMDouyinOnlyFlavorService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMDouyinOnlyFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IIMDouyinOnlyFlavorService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IIMDouyinOnlyFlavorService
    public final String LIZJ(C1BNM tabContext) {
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        Context context = tabContext.LIZIZ;
        if (context != null) {
            return context.getString(R.string.__res_0x7f1163f7);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IIMDouyinOnlyFlavorService
    public final void LJFF(String str, AbstractC21647719h2 stateManager, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(stateManager, "stateManager");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Fragment fragmentYk1 = stateManager.Yk1();
        if (fragmentYk1 != null) {
            Bundle bundle = new Bundle();
            bundle.putString("fromTab", str);
            bundle.putString("toTab", "NOTIFICATION");
            bundle.putBoolean("isColdBoot", false);
            MessagePopViewTrigger messagePopViewTrigger = MessagePopViewTrigger.LIZ;
            messagePopViewTrigger.getClass();
            PopViewManager.LJIIIIZZ(fragmentYk1, new String[]{C0LNW.LIZ(messagePopViewTrigger)}, new ALambdaS877S0100000_46(bundle, 156));
            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, activity, fragmentYk1), messagePopViewTrigger);
        }
    }
}
