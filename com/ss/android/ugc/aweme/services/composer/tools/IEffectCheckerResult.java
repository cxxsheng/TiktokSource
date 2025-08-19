package com.ss.android.ugc.aweme.services.composer.tools;

import java.util.List;

/* loaded from: classes2.dex */
public interface IEffectCheckerResult {
    void onError(Exception exc, Integer num);

    void onResult(List<Integer> list, List<Integer> list2, List<? extends CheckResult> list3);

    void onStart();
}
