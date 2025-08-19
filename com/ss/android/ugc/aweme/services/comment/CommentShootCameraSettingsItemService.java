package com.ss.android.ugc.aweme.services.comment;

import X.C1FUT;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.services.composer.feature.settings.CameraSettingsPage;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ICameraSettingsItemService;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS464S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CommentShootCameraSettingsItemService implements ICameraSettingsItemService {
    public static volatile CommentShootCameraSettingsItemService singletonServiceImplInstanceOfSPI;

    public static CommentShootCameraSettingsItemService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (CommentShootCameraSettingsItemService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new CommentShootCameraSettingsItemService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ICameraSettingsItemService
    public String tag() {
        return "comment_shoot";
    }

    public static final class CommentShootCameraLivePhotoSettingsItem extends C1FUT {
        public final ISettingsStorage storage;

        @Override // X.C1FUT
        public void saveValue(boolean z, Unit unit) {
        }

        @Override // X.C1FUT, com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
        public ISettingsStorage getStorage() {
            return this.storage;
        }

        @Override // X.C1FUT, com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
        public CameraSettingsKey key() {
            return CameraSettingsKey.LivePhotoDefaultOpen;
        }

        @Override // X.C1FUT, com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
        public CameraSettingsPage page() {
            return CameraSettingsPage.RECORD;
        }

        @Override // X.C1FUT, com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
        public /* bridge */ /* synthetic */ Boolean getValue(Unit unit) {
            return getValue(unit);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CommentShootCameraLivePhotoSettingsItem(ISettingsStorage storage) {
            super(storage);
            Intrinsics.checkNotNullParameter(storage, "storage");
            this.storage = storage;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // X.C1FUT
        public Boolean getValue(Unit unit) {
            return Boolean.valueOf(getStorage().readBoolean(key().name(), true));
        }

        @Override // X.C1FUT, com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
        public /* bridge */ /* synthetic */ void saveValue(Boolean bool, Unit unit) {
            saveValue(bool.booleanValue(), unit);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ICameraSettingsItemService
    public Function2<List<ISettingsItem<? extends Object, ? extends Object>>, ISettingsStorage, Unit> items() {
        return AFLambdaS464S0000000_50.get$arr$(5);
    }

    public static ICameraSettingsItemService createICameraSettingsItemServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICameraSettingsItemService.class, z);
        if (serviceFromMap != null) {
            return (ICameraSettingsItemService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
