package com.bytedance.android.livesdkapi.room.controller;

import X.InterfaceC1447630nfK;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes25.dex */
public interface ILiveRoomControllerProvider {
    String businessType();

    ILiveRoomController getController(String str, String str2);

    InterfaceC1447630nfK getStartLivePreviewController();

    void substituteClearLiveRoomController(String str, String str2);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes34.dex */
    public static final class ProviderSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ProviderSource[] $VALUES;
        public static final ProviderSource DEFAULT;
        public static final ProviderSource PREVIEW;

        public static EnumEntries<ProviderSource> getEntries() {
            return $ENTRIES;
        }

        public static ProviderSource[] values() {
            return (ProviderSource[]) $VALUES.clone();
        }

        static {
            ProviderSource providerSource = new ProviderSource("PREVIEW", 0);
            PREVIEW = providerSource;
            ProviderSource providerSource2 = new ProviderSource("DEFAULT", 1);
            DEFAULT = providerSource2;
            ProviderSource[] providerSourceArr = {providerSource, providerSource2};
            $VALUES = providerSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(providerSourceArr);
        }

        public static ProviderSource valueOf(String str) {
            return (ProviderSource) Enum.valueOf(ProviderSource.class, str);
        }

        public ProviderSource(String str, int i) {
        }
    }
}
