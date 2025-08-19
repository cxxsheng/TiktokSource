package com.ss.android.ugc.aweme.compliance.protection.teenmode.utils;

import android.app.Activity;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.main.MainPageServiceImpl;

/* loaded from: classes24.dex */
public class ShowTeenDialogInflate extends X2CBaseInflate {
    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return "ShowTeenDialogInflate";
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public final int[] layoutResId() {
        return new int[0];
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate, com.ss.android.ugc.aweme.lego.LegoInflate
    public final Class<? extends Activity> activity() {
        return MainPageServiceImpl.LIZJ().getMainActivityClass();
    }
}
