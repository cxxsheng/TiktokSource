package com.ss.android.ugc.aweme.nita.inflate;

import android.app.Activity;
import android.view.View;
import java.util.List;

/* loaded from: classes16.dex */
public interface IDynamicInflate {
    int findLayoutIdByName(String str);

    View getView(int i, Activity activity);

    void inflateForName(List<String> list);
}
