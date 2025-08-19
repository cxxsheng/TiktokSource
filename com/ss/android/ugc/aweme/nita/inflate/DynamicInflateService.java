package com.ss.android.ugc.aweme.nita.inflate;

import android.app.Activity;
import android.view.View;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DynamicInflateService implements IDynamicInflate {
    public static final DynamicInflateService INSTANCE = new DynamicInflateService();
    public final /* synthetic */ IDynamicInflate $$delegate_0;

    @Override // com.ss.android.ugc.aweme.nita.inflate.IDynamicInflate
    public int findLayoutIdByName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.$$delegate_0.findLayoutIdByName(name);
    }

    @Override // com.ss.android.ugc.aweme.nita.inflate.IDynamicInflate
    public View getView(int i, Activity replaceActivity) {
        Intrinsics.checkNotNullParameter(replaceActivity, "replaceActivity");
        return this.$$delegate_0.getView(i, replaceActivity);
    }

    @Override // com.ss.android.ugc.aweme.nita.inflate.IDynamicInflate
    public void inflateForName(List<String> nameList) {
        Intrinsics.checkNotNullParameter(nameList, "nameList");
        this.$$delegate_0.inflateForName(nameList);
    }

    public DynamicInflateService() {
        IDynamicInflate iDynamicInflateLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDynamicInflate.class, false);
        if (serviceFromMap != null) {
            iDynamicInflateLIZ = (IDynamicInflate) serviceFromMap;
        } else {
            iDynamicInflateLIZ = DynamicInflateImpl.LIZ();
        }
        this.$$delegate_0 = iDynamicInflateLIZ;
    }
}
