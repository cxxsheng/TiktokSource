package com.bytedance.ies.bullet.core.container;

import android.app.Activity;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import java.util.List;

/* loaded from: classes26.dex */
public interface IBulletActivityWrapper extends IBulletActivityDelegate {
    void LIZ(int i, Intent intent);

    List<IBulletActivityDelegate> LIZIZ();

    void LIZJ();

    void LIZLLL(BaseBulletActivityDelegate baseBulletActivityDelegate);

    void LJ(IBulletActivityDelegate iBulletActivityDelegate);

    void LJFF(LifecycleOwner lifecycleOwner);

    void LJI(IBulletActivityDelegate iBulletActivityDelegate);

    void finish();

    Activity getActivity();
}
