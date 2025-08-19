package com.ss.android.ugc.aweme.commercialize.service;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import java.util.List;

/* loaded from: classes12.dex */
public interface IAdViewPreloadService {
    void LIZ(Activity activity, List<Integer> list);

    void LIZIZ(Activity activity, int[] iArr, String str, int i);

    View LIZJ(Activity activity, ViewStub viewStub);

    View LIZLLL(Activity activity, int i, String str, ViewGroup viewGroup, boolean z, int i2);

    void release(Context context);
}
