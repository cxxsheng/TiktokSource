package com.ss.android.ugc.aweme.xbridge.utils;

import X.C0KW9;
import X.C523080KWp;
import X.InterfaceC502160Jfv;
import X.InterfaceC523100KWr;
import android.content.Context;
import android.content.Intent;
import com.bytedance.android.anniex.ability.service.IAnnieXActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import java.lang.ref.WeakReference;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public abstract class BDXFileSelectionMethodHelper implements InterfaceC502160Jfv, ActivityResultListener, IAnnieXActivityResultListener {
    public final WeakReference<Context> a;
    public InterfaceC523100KWr b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FeatureType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FeatureType[] $VALUES;
        public static final C523080KWp Companion;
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

        /* JADX WARN: Type inference failed for: r0v8, types: [X.0KWp] */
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
            Companion = new Object() { // from class: X.0KWp
            };
        }

        public static FeatureType valueOf(String str) {
            return (FeatureType) Enum.valueOf(FeatureType.class, str);
        }

        public FeatureType(String str, int i) {
        }
    }

    public BDXFileSelectionMethodHelper(WeakReference<Context> context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0110  */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0KWM, X.0KWr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaParams r10, com.bytedance.android.anniex.ability.service.IAnnieXActivityResult r11) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xbridge.utils.BDXFileSelectionMethodHelper.LIZIZ(com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaParams, com.bytedance.android.anniex.ability.service.IAnnieXActivityResult):void");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        if (i != 1 && i != 800 && i != 700 && i != C0KW9.LJIIIZ) {
            onFailed(0, "Unrecognized request code");
            return true;
        }
        InterfaceC523100KWr interfaceC523100KWr = this.b;
        if (interfaceC523100KWr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIFileMediaFeature");
            interfaceC523100KWr = null;
        }
        interfaceC523100KWr.onActivityResult(i, i2, intent);
        return true;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXActivityResultListener
    public final boolean onAnnieXActivityResult(int i, int i2, Intent intent) {
        if (i != 1 && i != 800 && i != 700 && i != C0KW9.LJIIIZ) {
            onFailed(0, "Unrecognized request code");
            return true;
        }
        InterfaceC523100KWr interfaceC523100KWr = this.b;
        if (interfaceC523100KWr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIFileMediaFeature");
            interfaceC523100KWr = null;
        }
        interfaceC523100KWr.onActivityResult(i, i2, intent);
        return true;
    }
}
