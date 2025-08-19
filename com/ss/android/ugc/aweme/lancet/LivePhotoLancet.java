package com.ss.android.ugc.aweme.lancet;

import com.ss.android.ugc.aweme.services.IExternalService;
import me.ele.lancet.base.Origin;

/* loaded from: classes30.dex */
public class LivePhotoLancet {
    public final boolean b() {
        if (IExternalService.Companion.getOrDefault().albumService().needSkipOppoIsDeviceSupportLivePhoto()) {
            return true;
        }
        return ((Boolean) Origin.call()).booleanValue();
    }
}
