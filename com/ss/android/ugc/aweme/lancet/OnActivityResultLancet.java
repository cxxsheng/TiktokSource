package com.ss.android.ugc.aweme.lancet;

import android.content.Intent;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes3.dex */
public class OnActivityResultLancet {
    public void onActivityResult(int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(This.get().getClass().getSimpleName());
        }
        Origin.callVoid();
    }

    public void onActivityResultForFragment(int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(This.get().getClass().getSimpleName());
        }
        Origin.callVoid();
    }
}
