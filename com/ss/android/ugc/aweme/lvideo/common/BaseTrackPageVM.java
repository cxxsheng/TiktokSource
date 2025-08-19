package com.ss.android.ugc.aweme.lvideo.common;

import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes45.dex */
public abstract class BaseTrackPageVM extends ViewModel {
    public String a = "lvideo";
    public String b = "";
    public String c = "";
    public String d = "";
    public String e = "";
    public final Map<String, String> f = new LinkedHashMap();

    public abstract void Yk1(Bundle bundle, Map<String, String> map);

    public final void Zk1(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BaseTrackPageVM$parseIntent$1(bundle, this, null), 3, null);
    }
}
