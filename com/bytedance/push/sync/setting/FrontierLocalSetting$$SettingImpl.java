package com.bytedance.push.sync.setting;

import X.C0HCH;
import android.content.Context;
import com.bytedance.push.settings.IDataChangedListener;

/* loaded from: classes3.dex */
public class FrontierLocalSetting$$SettingImpl implements FrontierLocalSetting {
    public final C0HCH LIZ;

    @Override // com.bytedance.push.settings.ILocalSettings
    public final void unregisterValChanged(IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            c0hch.unregisterValChanged(iDataChangedListener);
        }
    }

    public FrontierLocalSetting$$SettingImpl(Context context, C0HCH c0hch) {
        this.LIZ = c0hch;
    }

    @Override // com.bytedance.push.settings.ILocalSettings
    public final void registerValChanged(Context context, String str, String str2, IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            c0hch.registerValChanged(context, str, str2, iDataChangedListener);
        }
    }
}
