package com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp;

import android.content.Context;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes30.dex */
public class DefaultAppbrandDisablePageHandler implements IAppbrandDisablePageHandler {
    public static final Set<String> LIZ = new HashSet();

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.IAppbrandDisablePageHandler
    public boolean LIZ(BdpAppContext bdpAppContext, Context context, String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.miniapp.IAppbrandDisablePageHandler
    public boolean canHandle(String str) {
        return false;
    }

    public boolean LIZIZ(BdpAppContext bdpAppContext) {
        if (bdpAppContext == null) {
            return false;
        }
        Set<String> set = LIZ;
        synchronized (set) {
            if (!((HashSet) set).contains(bdpAppContext.getUniqueId())) {
                ((HashSet) set).add(bdpAppContext.getUniqueId());
                return false;
            }
            return true;
        }
    }
}
