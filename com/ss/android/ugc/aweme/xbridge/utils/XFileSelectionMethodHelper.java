package com.ss.android.ugc.aweme.xbridge.utils;

import X.C0KW9;
import X.C0KWS;
import X.C523090KWq;
import X.InterfaceC502180Jfx;
import X.InterfaceC523110KWs;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import java.lang.ref.WeakReference;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public abstract class XFileSelectionMethodHelper implements InterfaceC502180Jfx, ActivityResultListener {
    public final WeakReference<Context> a;
    public InterfaceC523110KWs b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FeatureType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FeatureType[] $VALUES;
        public static final C523090KWq Companion;
        public static final FeatureType PICK_PHOTO_FROM_ALBUM;
        public static final FeatureType PICK_VIDEO_FROM_ALBUM;
        public static final FeatureType TAKE_PHOTO;
        public static final FeatureType TAKE_VIDEO;
        public static final FeatureType UNSUPPORTED;

        public static EnumEntries<FeatureType> getEntries() {
            return $ENTRIES;
        }

        public static FeatureType[] values() {
            return (FeatureType[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v8, types: [X.0KWq] */
        static {
            FeatureType featureType = new FeatureType("TAKE_PHOTO", 0);
            TAKE_PHOTO = featureType;
            FeatureType featureType2 = new FeatureType("PICK_PHOTO_FROM_ALBUM", 1);
            PICK_PHOTO_FROM_ALBUM = featureType2;
            FeatureType featureType3 = new FeatureType("TAKE_VIDEO", 2);
            TAKE_VIDEO = featureType3;
            FeatureType featureType4 = new FeatureType("PICK_VIDEO_FROM_ALBUM", 3);
            PICK_VIDEO_FROM_ALBUM = featureType4;
            FeatureType featureType5 = new FeatureType("UNSUPPORTED", 4);
            UNSUPPORTED = featureType5;
            FeatureType[] featureTypeArr = {featureType, featureType2, featureType3, featureType4, featureType5};
            $VALUES = featureTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(featureTypeArr);
            Companion = new Object() { // from class: X.0KWq
            };
        }

        public static FeatureType valueOf(String str) {
            return (FeatureType) Enum.valueOf(FeatureType.class, str);
        }

        public FeatureType(String str, int i) {
        }
    }

    public XFileSelectionMethodHelper(WeakReference<Context> context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        if (i != 1 && i != 800 && i != 700 && i != C0KW9.LJIIIZ) {
            ((C0KWS) this).onFailed(0, "Unrecognized request code");
            return true;
        }
        InterfaceC523110KWs interfaceC523110KWs = this.b;
        if (interfaceC523110KWs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIFileMediaFeature");
            interfaceC523110KWs = null;
        }
        interfaceC523110KWs.onActivityResult(i, i2, intent);
        return true;
    }
}
