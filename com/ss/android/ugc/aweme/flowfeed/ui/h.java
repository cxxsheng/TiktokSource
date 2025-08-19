package com.ss.android.ugc.aweme.flowfeed.ui;

import X.C1074340dxF;
import X.InterfaceC2239708jI;
import android.content.Context;
import androidx.core.util.Pair;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes18.dex */
public interface h extends InterfaceC2239708jI {
    Context getContext();

    boolean isViewValid();

    void oZ(Exception exc, Aweme aweme);

    void onItemDiggSuccess(Pair<String, Integer> pair);

    void setPresenter(C1074340dxF c1074340dxF);
}
