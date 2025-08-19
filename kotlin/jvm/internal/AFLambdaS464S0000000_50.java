package kotlin.jvm.internal;

import X.C1349390l6s;
import X.C1FUI;
import X.C1FUT;
import X.C1FUW;
import X.C2311741FUb;
import X.C2311751FUc;
import X.C2311761FUd;
import X.C2311771FUe;
import X.C2311781FUf;
import androidx.core.view.MotionEventCompat;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.cache.LocalUrlModel;
import com.ss.android.ugc.aweme.services.comment.CommentShootCameraSettingsItemService;
import com.ss.android.ugc.aweme.services.composer.feature.settings.CameraSettingsPage;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage;
import com.ss.android.ugc.aweme.setting.item.edit.EditStickerTextColorItem;
import com.ss.android.ugc.aweme.shortvideo.performance.entity.AVPerfInfo;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerfMonitorUtils;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.reporter.AVPerfReporter;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.TakePhotoMode;
import com.ss.android.ugc.aweme.social.camera.exp.SocialDefaultRatioSettings;
import com.ss.android.ugc.aweme.utils.RecordSettingPanelOption;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public class AFLambdaS464S0000000_50 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(18);
    public final int $t;

    public static AFLambdaS464S0000000_50 get$arr$(int i) {
        AFLambdaS464S0000000_50 aFLambdaS464S0000000_50 = (AFLambdaS464S0000000_50) arr$.get(i);
        if (aFLambdaS464S0000000_50 != null) {
            return aFLambdaS464S0000000_50;
        }
        arr$.compareAndSet(i, null, new AFLambdaS464S0000000_50(i));
        return (AFLambdaS464S0000000_50) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS464S0000000_50(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((Flow) obj, "$this$null");
        Intrinsics.checkNotNull(null);
        throw new KotlinNothingValueException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        return Integer.valueOf((int) (((LocalUrlModel) obj).getCreateTime() - ((LocalUrlModel) obj2).getCreateTime()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        List initPublishSettingsProvider = (List) obj;
        final ISettingsStorage it = (ISettingsStorage) obj2;
        Intrinsics.checkNotNullParameter(initPublishSettingsProvider, "$this$initPublishSettingsProvider");
        Intrinsics.checkNotNullParameter(it, "it");
        initPublishSettingsProvider.add(new ISettingsItem<Boolean, Boolean>(it) { // from class: X.1FUK
            public final ISettingsStorage LIZ;

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final ISettingsStorage getStorage() {
                return this.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsKey key() {
                return CameraSettingsKey.PublishDemo;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsPage page() {
                return CameraSettingsPage.PUBLISH;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final Boolean getValue(Boolean bool) {
                return Boolean.FALSE;
            }

            {
                Intrinsics.checkNotNullParameter(it, "storage");
                this.LIZ = it;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final /* bridge */ /* synthetic */ void saveValue(Boolean bool, Boolean bool2) {
                bool.booleanValue();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        List initRecordSettingsProvider = (List) obj;
        ISettingsStorage it = (ISettingsStorage) obj2;
        Intrinsics.checkNotNullParameter(initRecordSettingsProvider, "$this$initRecordSettingsProvider");
        Intrinsics.checkNotNullParameter(it, "it");
        initRecordSettingsProvider.add(new C1FUW(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        List initEditSettingsProvider = (List) obj;
        ISettingsStorage it = (ISettingsStorage) obj2;
        Intrinsics.checkNotNullParameter(initEditSettingsProvider, "$this$initEditSettingsProvider");
        Intrinsics.checkNotNullParameter(it, "it");
        initEditSettingsProvider.add(new EditStickerTextColorItem(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        List initRecordSettingsProvider = (List) obj;
        ISettingsStorage it = (ISettingsStorage) obj2;
        Intrinsics.checkNotNullParameter(initRecordSettingsProvider, "$this$initRecordSettingsProvider");
        Intrinsics.checkNotNullParameter(it, "it");
        initRecordSettingsProvider.add(new C1FUW(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        List list = (List) obj;
        List uiData = (List) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        list.addAll(0, uiData);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        List initRecordSettingsProvider = (List) obj;
        ISettingsStorage it = (ISettingsStorage) obj2;
        Intrinsics.checkNotNullParameter(initRecordSettingsProvider, "$this$initRecordSettingsProvider");
        Intrinsics.checkNotNullParameter(it, "it");
        initRecordSettingsProvider.add(new C1FUW(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        List initRecordSettingsProvider = (List) obj;
        ISettingsStorage it = (ISettingsStorage) obj2;
        Intrinsics.checkNotNullParameter(initRecordSettingsProvider, "$this$initRecordSettingsProvider");
        Intrinsics.checkNotNullParameter(it, "it");
        initRecordSettingsProvider.add(new C1FUW(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        List list = (List) obj;
        ISettingsStorage it = (ISettingsStorage) obj2;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(it, "it");
        list.add(new CommentShootCameraSettingsItemService.CommentShootCameraLivePhotoSettingsItem(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        List initRecordSettingsProvider = (List) obj;
        ISettingsStorage it = (ISettingsStorage) obj2;
        Intrinsics.checkNotNullParameter(initRecordSettingsProvider, "$this$initRecordSettingsProvider");
        Intrinsics.checkNotNullParameter(it, "it");
        initRecordSettingsProvider.add(new C1FUW(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        AVPerfInfo info = (AVPerfInfo) obj2;
        Intrinsics.checkNotNullParameter((C1349390l6s) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(info, "info");
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.h.getValue().getClass();
        AVPerfReporter.LIZLLL(info);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        C1349390l6s scene = (C1349390l6s) obj;
        AVPerfInfo info = (AVPerfInfo) obj2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(info, "info");
        HashMap<String, AVPerfInfo> map = AVPerformanceMonitor.i;
        Lazy lazy = AVPerfMonitorUtils.LIZ;
        map.put(AVPerfMonitorUtils.LIZ(scene.LIZ, scene.LIZIZ), info);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        List list = (List) obj;
        final ISettingsStorage it = (ISettingsStorage) obj2;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(it, "it");
        list.add(new ISettingsItem<Integer, Unit>(it) { // from class: X.1FUO
            public final ISettingsStorage LIZ;

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final ISettingsStorage getStorage() {
                return this.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsKey key() {
                return CameraSettingsKey.RecordCameraPosition;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsPage page() {
                return CameraSettingsPage.RECORD;
            }

            {
                Intrinsics.checkNotNullParameter(it, "storage");
                this.LIZ = it;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final Integer getValue(Unit unit) {
                return Integer.valueOf(this.LIZ.readInt(CameraSettingsKey.RecordCameraPosition.name(), 0));
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final void saveValue(Integer num, Unit unit) {
                this.LIZ.saveInt(CameraSettingsKey.RecordCameraPosition.name(), num.intValue());
            }
        });
        list.add(new C1FUT(it) { // from class: X.1FUS
            public final ISettingsStorage LIZ;

            @Override // X.C1FUT, com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final ISettingsStorage getStorage() {
                return this.LIZ;
            }

            @Override // X.C1FUT, com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsKey key() {
                return CameraSettingsKey.LivePhotoDefaultOpen;
            }

            @Override // X.C1FUT, com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsPage page() {
                return CameraSettingsPage.RECORD;
            }

            @Override // X.C1FUT, com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final /* bridge */ /* synthetic */ Boolean getValue(Unit unit) {
                return getValue(unit);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "storage");
                this.LIZ = it;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // X.C1FUT
            public final Boolean getValue(Unit unit) {
                return Boolean.valueOf(this.LIZ.readBoolean(CameraSettingsKey.LivePhotoDefaultOpen.name(), false));
            }

            @Override // X.C1FUT, com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final /* bridge */ /* synthetic */ void saveValue(Boolean bool, Unit unit) {
                saveValue(bool.booleanValue(), unit);
            }

            @Override // X.C1FUT
            public final void saveValue(boolean z, Unit unit) {
                this.LIZ.saveBoolean(CameraSettingsKey.LivePhotoDefaultOpen.name(), z);
            }
        });
        list.add(new ISettingsItem<String, String>(it) { // from class: X.1FUM
            public final ISettingsStorage LIZ;

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final ISettingsStorage getStorage() {
                return this.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsKey key() {
                return CameraSettingsKey.RecordRatio;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsPage page() {
                return CameraSettingsPage.RECORD;
            }

            {
                Intrinsics.checkNotNullParameter(it, "storage");
                this.LIZ = it;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final String getValue(String str) {
                String str2;
                List listSplit$default;
                String str3 = str;
                int iIntValue = ((Number) SocialDefaultRatioSettings.LIZ.getValue()).intValue();
                if (iIntValue < 0 || iIntValue >= Ratio.values().length) {
                    iIntValue = 0;
                }
                if (str3 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && !listSplit$default.isEmpty() && listSplit$default.size() >= 2) {
                    str2 = (String) listSplit$default.get(0);
                } else {
                    str2 = "";
                }
                ISettingsStorage iSettingsStorage = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(CameraSettingsKey.RecordRatio.name());
                sb.append(str2);
                int i = iSettingsStorage.readInt(StringBuilderCache.release(sb), iIntValue);
                Ratio[] ratioArrValues = Ratio.values();
                if (i >= 0 && i < Ratio.values().length) {
                    iIntValue = i;
                }
                return ratioArrValues[iIntValue].toString();
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final void saveValue(String str, String str2) {
                String ratio = str;
                Intrinsics.checkNotNullParameter(ratio, "ratio");
                int iIndexOf = ArraysKt___ArraysKt.indexOf(Ratio.values(), Ratio.valueOf(ratio));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(CameraSettingsKey.RecordRatio.name());
                sb.append(str2);
                this.LIZ.saveInt(StringBuilderCache.release(sb), iIndexOf);
            }
        });
        list.add(new ISettingsItem<Integer, Integer>(it) { // from class: X.1FUP
            public final ISettingsStorage LIZ;

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final ISettingsStorage getStorage() {
                return this.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsKey key() {
                return CameraSettingsKey.RecordMaxDuration;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsPage page() {
                return CameraSettingsPage.RECORD;
            }

            {
                Intrinsics.checkNotNullParameter(it, "storage");
                this.LIZ = it;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final Integer getValue(Integer num) {
                return Integer.valueOf(this.LIZ.readInt(CameraSettingsKey.RecordMaxDuration.name(), 15));
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final void saveValue(Integer num, Integer num2) {
                this.LIZ.saveInt(CameraSettingsKey.RecordMaxDuration.name(), num.intValue());
            }
        });
        list.add(new ISettingsItem<Integer, Integer>(it) { // from class: X.1FUL
            public final ISettingsStorage LIZ;

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final ISettingsStorage getStorage() {
                return this.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsKey key() {
                return CameraSettingsKey.TextStickerColor;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsPage page() {
                return CameraSettingsPage.EDIT;
            }

            {
                Intrinsics.checkNotNullParameter(it, "storage");
                this.LIZ = it;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final Integer getValue(Integer num) {
                return Integer.valueOf(this.LIZ.readInt(CameraSettingsKey.TextStickerColor.name(), -1));
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final void saveValue(Integer num, Integer num2) {
                this.LIZ.saveInt(CameraSettingsKey.TextStickerColor.name(), num.intValue());
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        List list = (List) obj;
        final ISettingsStorage it = (ISettingsStorage) obj2;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(it, "it");
        list.add(new ISettingsItem<Boolean, Boolean>(it) { // from class: X.1FUY
            public final ISettingsStorage LIZ;

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final ISettingsStorage getStorage() {
                return this.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsKey key() {
                return CameraSettingsKey.RecordMultiCameraZoom;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsPage page() {
                return CameraSettingsPage.RECORD;
            }

            {
                Intrinsics.checkNotNullParameter(it, "storage");
                this.LIZ = it;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final Boolean getValue(Boolean bool) {
                boolean zBooleanValue;
                Boolean bool2 = bool;
                if (bool2 != null) {
                    zBooleanValue = bool2.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return Boolean.valueOf(this.LIZ.readBoolean(RecordSettingPanelOption.MultiCamZoom.toString(), zBooleanValue));
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final void saveValue(Boolean bool, Boolean bool2) {
                this.LIZ.saveBoolean(RecordSettingPanelOption.MultiCamZoom.toString(), bool.booleanValue());
            }
        });
        list.add(new ISettingsItem<Boolean, Boolean>(it) { // from class: X.1FUa
            public final ISettingsStorage LIZ;

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final ISettingsStorage getStorage() {
                return this.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsKey key() {
                return CameraSettingsKey.RecordNetSetting;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsPage page() {
                return CameraSettingsPage.RECORD;
            }

            {
                Intrinsics.checkNotNullParameter(it, "storage");
                this.LIZ = it;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final Boolean getValue(Boolean bool) {
                boolean zBooleanValue;
                Boolean bool2 = bool;
                if (bool2 != null) {
                    zBooleanValue = bool2.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return Boolean.valueOf(this.LIZ.readBoolean(RecordSettingPanelOption.Net.toString(), zBooleanValue));
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final void saveValue(Boolean bool, Boolean bool2) {
                this.LIZ.saveBoolean(RecordSettingPanelOption.Net.toString(), bool.booleanValue());
            }
        });
        list.add(new ISettingsItem<String, String>(it) { // from class: X.1FUN
            public final ISettingsStorage LIZ;

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final ISettingsStorage getStorage() {
                return this.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsKey key() {
                return CameraSettingsKey.RecordRatio;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsPage page() {
                return CameraSettingsPage.RECORD;
            }

            {
                Intrinsics.checkNotNullParameter(it, "storage");
                this.LIZ = it;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final String getValue(String str) {
                int iOrdinal = Ratio.RATIO_9_TO_16.ordinal();
                if (iOrdinal < 0 || iOrdinal >= Ratio.values().length) {
                    iOrdinal = 0;
                }
                int i = this.LIZ.readInt(CameraSettingsKey.RecordRatio.name(), iOrdinal);
                Ratio[] ratioArrValues = Ratio.values();
                if (i >= 0 && i < Ratio.values().length) {
                    iOrdinal = i;
                }
                return ratioArrValues[iOrdinal].toString();
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final void saveValue(String str, String str2) {
                String ratio = str;
                Intrinsics.checkNotNullParameter(ratio, "ratio");
                this.LIZ.saveInt(CameraSettingsKey.RecordRatio.name(), ArraysKt___ArraysKt.indexOf(Ratio.values(), Ratio.valueOf(ratio)));
            }
        });
        list.add(new ISettingsItem<Integer, Integer>(it) { // from class: X.1FUR
            public final ISettingsStorage LIZ;

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final ISettingsStorage getStorage() {
                return this.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsKey key() {
                return CameraSettingsKey.RecordMaxDuration;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsPage page() {
                return CameraSettingsPage.RECORD;
            }

            {
                Intrinsics.checkNotNullParameter(it, "storage");
                this.LIZ = it;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final Integer getValue(Integer num) {
                return Integer.valueOf(this.LIZ.readInt(CameraSettingsKey.RecordMaxDuration.name(), 15));
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final void saveValue(Integer num, Integer num2) {
                this.LIZ.saveInt(CameraSettingsKey.RecordMaxDuration.name(), num.intValue());
            }
        });
        list.add(new ISettingsItem<Boolean, Boolean>(it) { // from class: X.1FUZ
            public final ISettingsStorage LIZ;

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final ISettingsStorage getStorage() {
                return this.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsKey key() {
                return CameraSettingsKey.RecordVolumeKeyRecord;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsPage page() {
                return CameraSettingsPage.RECORD;
            }

            {
                Intrinsics.checkNotNullParameter(it, "storage");
                this.LIZ = it;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final Boolean getValue(Boolean bool) {
                boolean zBooleanValue;
                Boolean bool2 = bool;
                if (bool2 != null) {
                    zBooleanValue = bool2.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return Boolean.valueOf(this.LIZ.readBoolean(RecordSettingPanelOption.VolumeKeyRecord.toString(), zBooleanValue));
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final void saveValue(Boolean bool, Boolean bool2) {
                this.LIZ.saveBoolean(RecordSettingPanelOption.VolumeKeyRecord.toString(), bool.booleanValue());
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        C1349390l6s scene = (C1349390l6s) obj;
        AVPerfInfo info = (AVPerfInfo) obj2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(info, "info");
        Lazy lazy = AVPerfMonitorUtils.LIZ;
        String strLIZ = AVPerfMonitorUtils.LIZ(scene.LIZ, scene.LIZIZ);
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        ((HashMap) AVPerformanceMonitor.j.getValue()).remove(strLIZ);
        AVPerfInfo aVPerfInfoRemove = AVPerformanceMonitor.i.remove(strLIZ);
        if (aVPerfInfoRemove != null) {
            AVPerformanceMonitor.h.getValue().getClass();
            AVPerfReporter.LIZJ(aVPerfInfoRemove, info);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        List initRecordSettingsProvider = (List) obj;
        final ISettingsStorage it = (ISettingsStorage) obj2;
        Intrinsics.checkNotNullParameter(initRecordSettingsProvider, "$this$initRecordSettingsProvider");
        Intrinsics.checkNotNullParameter(it, "it");
        initRecordSettingsProvider.add(new C1FUW(it));
        initRecordSettingsProvider.add(new C1FUT(it));
        initRecordSettingsProvider.add(new C1FUI(it));
        initRecordSettingsProvider.add(new C2311751FUc(it));
        initRecordSettingsProvider.add(new ISettingsItem<String, String>(it) { // from class: X.1FUF
            public static final String LIZJ = TakePhotoMode.TAKE_PHOTO_FAST.toString();
            public final ISettingsStorage LIZ;
            public final Keva LIZIZ;

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final ISettingsStorage getStorage() {
                return this.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsKey key() {
                return CameraSettingsKey.RecordTakePhotoMode;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final CameraSettingsPage page() {
                return CameraSettingsPage.RECORD;
            }

            {
                Intrinsics.checkNotNullParameter(it, "storage");
                this.LIZ = it;
                this.LIZIZ = Keva.getRepo("take_photo_mode_keva");
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final String getValue(String str) {
                String str2 = str;
                if (str2 == null) {
                    str2 = LIZJ;
                }
                String string = this.LIZIZ.getString(RecordSettingPanelOption.TakePhotoMode.toString(), str2);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
            public final void saveValue(String str, String str2) {
                String value = str;
                Intrinsics.checkNotNullParameter(value, "value");
                this.LIZIZ.storeString(RecordSettingPanelOption.TakePhotoMode.toString(), value);
            }
        });
        initRecordSettingsProvider.add(new C2311781FUf(it));
        initRecordSettingsProvider.add(new C2311761FUd(it));
        initRecordSettingsProvider.add(new C2311741FUb(it));
        initRecordSettingsProvider.add(new C2311771FUe(it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS464S0000000_50 aFLambdaS464S0000000_50, Object obj, Object obj2) {
        List initRecordSettingsProvider = (List) obj;
        ISettingsStorage it = (ISettingsStorage) obj2;
        Intrinsics.checkNotNullParameter(initRecordSettingsProvider, "$this$initRecordSettingsProvider");
        Intrinsics.checkNotNullParameter(it, "it");
        initRecordSettingsProvider.add(new C1FUW(it));
        initRecordSettingsProvider.add(new C1FUI(it));
        initRecordSettingsProvider.add(new C2311751FUc(it));
        initRecordSettingsProvider.add(new C2311781FUf(it));
        initRecordSettingsProvider.add(new C2311761FUd(it));
        initRecordSettingsProvider.add(new C2311741FUb(it));
        initRecordSettingsProvider.add(new C2311771FUe(it));
        return Unit.INSTANCE;
    }
}
