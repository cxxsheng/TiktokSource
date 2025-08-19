package com.tt.miniapp.titlemenu.item;

import android.content.Context;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.titlemenu.BdpMenuItem;

/* loaded from: classes4.dex */
public abstract class MenuItemAdapter<T extends BdpAppContext> implements BdpMenuItem<T> {
    public Context applicationContext;
    public T mAppContext;

    public abstract void dismissMenuDialog();

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public float getTransparency() {
        return 1.0f;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public boolean isInteractOperation() {
        return false;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onMenuDismiss() {
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public void onMenuShow() {
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public T getAppContext() {
        return this.mAppContext;
    }

    @Override // com.tt.miniapp.titlemenu.BdpMenuItem
    public int getLabelColor() {
        return ResUtils.getColor(this.applicationContext, R.color.__res_0x7f060e1a);
    }

    public MenuItemAdapter(T t2) {
        this.mAppContext = t2;
        this.applicationContext = t2.getApplicationContext();
    }
}
