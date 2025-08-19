package com.xiaomi;

import X.C0HCH;
import X.C0HKJ;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.push.settings.IDataChangedListener;

/* loaded from: classes3.dex */
public class MiPushSettings$$SettingImpl implements MiPushSettings {
    public Context mContext;
    public final C0HKJ mInstanceCreator = new C0HKJ() { // from class: com.xiaomi.MiPushSettings$$SettingImpl.1
        @Override // X.C0HKJ
        public <T> T create(Class<T> cls) {
            return null;
        }
    };
    public C0HCH mStorage;

    @Override // com.xiaomi.MiPushSettings
    public boolean hasUpgradeTo3616() {
        C0HCH c0hch = this.mStorage;
        if (c0hch != null && c0hch.contains("mipush_upgrade_3616")) {
            return this.mStorage.getBoolean("mipush_upgrade_3616");
        }
        return false;
    }

    @Override // com.bytedance.push.settings.ILocalSettings
    public void unregisterValChanged(IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.mStorage;
        if (c0hch != null) {
            c0hch.unregisterValChanged(iDataChangedListener);
        }
    }

    @Override // com.xiaomi.MiPushSettings
    public void setUpgradeTo3616(boolean z) {
        C0HCH c0hch = this.mStorage;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("mipush_upgrade_3616", z);
            editorEdit.apply();
        }
    }

    public MiPushSettings$$SettingImpl(Context context, C0HCH c0hch) {
        this.mContext = context;
        this.mStorage = c0hch;
    }

    @Override // com.bytedance.push.settings.ILocalSettings
    public void registerValChanged(Context context, String str, String str2, IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.mStorage;
        if (c0hch != null) {
            c0hch.registerValChanged(context, str, str2, iDataChangedListener);
        }
    }
}
