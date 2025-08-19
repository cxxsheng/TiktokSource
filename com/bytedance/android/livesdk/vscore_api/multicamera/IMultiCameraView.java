package com.bytedance.android.livesdk.vscore_api.multicamera;

import androidx.lifecycle.Lifecycle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes23.dex */
public interface IMultiCameraView {
    Lifecycle cameraViewLifeCycle();

    void hideWidget(boolean z, boolean z2, Source source);

    void reloadWidget(boolean z, boolean z2, Source source);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Source {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Source[] $VALUES;
        public static final Source CameraChange;
        public static final Source StyleAdapt;

        public static EnumEntries<Source> getEntries() {
            return $ENTRIES;
        }

        public static Source[] values() {
            return (Source[]) $VALUES.clone();
        }

        static {
            Source source = new Source("CameraChange", 0);
            CameraChange = source;
            Source source2 = new Source("StyleAdapt", 1);
            StyleAdapt = source2;
            Source[] sourceArr = {source, source2};
            $VALUES = sourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sourceArr);
        }

        public static Source valueOf(String str) {
            return (Source) Enum.valueOf(Source.class, str);
        }

        public Source(String str, int i) {
        }
    }
}
