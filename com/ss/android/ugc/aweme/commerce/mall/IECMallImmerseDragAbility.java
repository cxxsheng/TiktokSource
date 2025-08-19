package com.ss.android.ugc.aweme.commerce.mall;

import X.InterfaceC283560AxD;
import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;

/* loaded from: classes20.dex */
public interface IECMallImmerseDragAbility extends InterfaceC283560AxD {
    public static final Companion Companion = Companion.LIZ;

    void adjustMallTheme();

    int getTopOffsetDirectly();

    void initAnimationReverseUIRevert();

    void initAnimationReverseUIStart();

    void notifyABAnimationReverseState(int i);

    void onDragFinish(boolean z);

    void updateMainPanelLayout(int i);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        /* JADX WARN: Multi-variable type inference failed */
        public final IECMallImmerseDragAbility get(Activity activity) {
            IECMallImmerseService iECMallImmerseService;
            if (!(activity instanceof LifecycleOwner) || activity == 0 || (iECMallImmerseService = (IECMallImmerseService) ServiceManager.get().getService(IECMallImmerseService.class)) == null) {
                return null;
            }
            return (IECMallImmerseDragAbility) iECMallImmerseService.get(IECMallImmerseDragAbility.class, (LifecycleOwner) activity);
        }
    }
}
