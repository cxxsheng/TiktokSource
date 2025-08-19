package com.ss.android.ugc.aweme.services.composer.feature.settings;

import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;

/* loaded from: classes47.dex */
public interface ISettingsItem<T, R> {
    ISettingsStorage getStorage();

    T getValue(R r);

    CameraSettingsKey key();

    CameraSettingsPage page();

    void saveValue(T t2, R r);

    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object getValue$default(ISettingsItem iSettingsItem, Object obj, int i, Object obj2) {
            if (obj2 == null) {
                if ((i & 1) != 0) {
                    obj = null;
                }
                return iSettingsItem.getValue(obj);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getValue");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void saveValue$default(ISettingsItem iSettingsItem, Object obj, Object obj2, int i, Object obj3) {
            if (obj3 == null) {
                if ((i & 2) != 0) {
                    obj2 = null;
                }
                iSettingsItem.saveValue(obj, obj2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveValue");
        }
    }
}
