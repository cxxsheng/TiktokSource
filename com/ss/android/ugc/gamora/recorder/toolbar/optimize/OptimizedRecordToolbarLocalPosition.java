package com.ss.android.ugc.gamora.recorder.toolbar.optimize;

import X.C0RDW;
import X.C0RE1;
import X.C682890Qjk;
import X.C686320QpH;
import X.C690440Qvv;
import X.C696500RDp;
import X.C696540RDt;
import X.C696560RDv;
import X.C696570RDw;
import X.C696580RDx;
import X.C696590RDy;
import X.C696600RDz;
import X.InterfaceC696350RDa;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.toolbar.ToolbarSection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class OptimizedRecordToolbarLocalPosition implements C0RDW {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OptimizedRecordToolbarLocalPosition[] $VALUES;
    public static final OptimizedRecordToolbarLocalPosition AI_AUGMENTATION_POSITION;
    public static final OptimizedRecordToolbarLocalPosition BEAUTY_POSITION;
    public static final OptimizedRecordToolbarLocalPosition CHANGE_RATIO;
    public static final OptimizedRecordToolbarLocalPosition COUNT_DOWN_POSITION;
    public static final OptimizedRecordToolbarLocalPosition DUET_LAYOUT_POSITION;
    public static final OptimizedRecordToolbarLocalPosition EAR_BACK_POSITION;
    public static final OptimizedRecordToolbarLocalPosition FILTER_POSITION;
    public static final OptimizedRecordToolbarLocalPosition FLASH_MOB_POSITION;
    public static final OptimizedRecordToolbarLocalPosition FLASH_POSITION;
    public static final OptimizedRecordToolbarLocalPosition LIVE_PHOTO;
    public static final OptimizedRecordToolbarLocalPosition MAIN_TO_DUET_POSITION;
    public static final OptimizedRecordToolbarLocalPosition MICROPHONE_POSITION;
    public static final OptimizedRecordToolbarLocalPosition RESOLUTION_POSITION;
    public static final OptimizedRecordToolbarLocalPosition REVERSE_POSITION;
    public static final OptimizedRecordToolbarLocalPosition SETTING_POSITION;
    public static final OptimizedRecordToolbarLocalPosition SHAKE_FREE_POSITION;
    public static final OptimizedRecordToolbarLocalPosition SMART_SCAN;
    public static final OptimizedRecordToolbarLocalPosition SPEED_POSITION;
    public static final OptimizedRecordToolbarLocalPosition SPLIT_SHOOT_DURATION;
    public static final OptimizedRecordToolbarLocalPosition WIDE_CAMERA;
    public final String confName;
    public final InterfaceC696350RDa experiment;
    public final ToolbarSection section;

    public static EnumEntries<OptimizedRecordToolbarLocalPosition> getEntries() {
        return $ENTRIES;
    }

    @Override // X.C0RDW
    public String getConfName() {
        return this.confName;
    }

    @Override // X.C0RDW
    public InterfaceC696350RDa getExperiment() {
        return this.experiment;
    }

    @Override // X.C0RDW
    public ToolbarSection getSection() {
        return this.section;
    }

    @Override // X.C0RDW
    public /* bridge */ /* synthetic */ int getOrdinal() {
        return ordinal();
    }

    public static OptimizedRecordToolbarLocalPosition[] values() {
        return (OptimizedRecordToolbarLocalPosition[]) $VALUES.clone();
    }

    static {
        ToolbarSection toolbarSection = ToolbarSection.SECTION_PERMANENT;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition = new OptimizedRecordToolbarLocalPosition("SETTING_POSITION", 0, "record_settings", toolbarSection, C696600RDz.LIZ);
        SETTING_POSITION = optimizedRecordToolbarLocalPosition;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition2 = new OptimizedRecordToolbarLocalPosition("REVERSE_POSITION", 1, "switching", toolbarSection, C696580RDx.LIZ);
        REVERSE_POSITION = optimizedRecordToolbarLocalPosition2;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition3 = new OptimizedRecordToolbarLocalPosition("SPEED_POSITION", 2, "speed", ToolbarSection.SECTION_NORMAL, C682890Qjk.LIZ);
        SPEED_POSITION = optimizedRecordToolbarLocalPosition3;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition4 = new OptimizedRecordToolbarLocalPosition("FLASH_MOB_POSITION", 3, "flash_mob", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0RDu
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "flash_mob_record_toolbar_experiment", 31744, false);
            }
        });
        FLASH_MOB_POSITION = optimizedRecordToolbarLocalPosition4;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition5 = new OptimizedRecordToolbarLocalPosition("FILTER_POSITION", 4, "filter", ToolbarSection.SECTION_NORMAL, C696540RDt.LIZ);
        FILTER_POSITION = optimizedRecordToolbarLocalPosition5;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition6 = new OptimizedRecordToolbarLocalPosition("BEAUTY_POSITION", 5, "beauty", ToolbarSection.SECTION_NORMAL, C686320QpH.LIZ);
        BEAUTY_POSITION = optimizedRecordToolbarLocalPosition6;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition7 = new OptimizedRecordToolbarLocalPosition("COUNT_DOWN_POSITION", 6, "countdown", ToolbarSection.SECTION_NORMAL, C696590RDy.LIZ);
        COUNT_DOWN_POSITION = optimizedRecordToolbarLocalPosition7;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition8 = new OptimizedRecordToolbarLocalPosition("DUET_LAYOUT_POSITION", 7, "duet", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0RDn
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "duet_record_toolbar_experiment", 31744, true);
            }
        });
        DUET_LAYOUT_POSITION = optimizedRecordToolbarLocalPosition8;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition9 = new OptimizedRecordToolbarLocalPosition("MICROPHONE_POSITION", 8, "microphone", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0RDs
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "microphone_record_toolbar_experiment", 31744, true);
            }
        });
        MICROPHONE_POSITION = optimizedRecordToolbarLocalPosition9;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition10 = new OptimizedRecordToolbarLocalPosition("EAR_BACK_POSITION", 9, "earback", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0RDo
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "earback_record_toolbar_experiment", 31744, true);
            }
        });
        EAR_BACK_POSITION = optimizedRecordToolbarLocalPosition10;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition11 = new OptimizedRecordToolbarLocalPosition("AI_AUGMENTATION_POSITION", 10, "aiargument", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0RDm
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "aiargument_record_toolbar_experiment", 31744, true);
            }
        });
        AI_AUGMENTATION_POSITION = optimizedRecordToolbarLocalPosition11;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition12 = new OptimizedRecordToolbarLocalPosition("WIDE_CAMERA", 11, "wide_angle", ToolbarSection.SECTION_NORMAL, C0RE1.LIZ);
        WIDE_CAMERA = optimizedRecordToolbarLocalPosition12;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition13 = new OptimizedRecordToolbarLocalPosition("FLASH_POSITION", 12, "flash", toolbarSection, C696560RDv.LIZ);
        FLASH_POSITION = optimizedRecordToolbarLocalPosition13;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition14 = new OptimizedRecordToolbarLocalPosition("SHAKE_FREE_POSITION", 13, "anti_shake", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0RE0
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "anti_shake_record_toolbar_experiment", 31744, true);
            }
        });
        SHAKE_FREE_POSITION = optimizedRecordToolbarLocalPosition14;
        ToolbarSection toolbarSection2 = ToolbarSection.SECTION_NORMAL;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition15 = new OptimizedRecordToolbarLocalPosition("SMART_SCAN", 14, "smart_scan", toolbarSection2, C690440Qvv.LIZ);
        SMART_SCAN = optimizedRecordToolbarLocalPosition15;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition16 = new OptimizedRecordToolbarLocalPosition("LIVE_PHOTO", 15, "live_photo", toolbarSection2, C696500RDp.LIZ);
        LIVE_PHOTO = optimizedRecordToolbarLocalPosition16;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition17 = new OptimizedRecordToolbarLocalPosition("SPLIT_SHOOT_DURATION", 16, "split_shoot_duration", toolbarSection2, new InterfaceC696350RDa() { // from class: com.ss.android.ugc.aweme.toolbar.SplitShootDurationRecordToolbarExperiment
            public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(753));

            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ((Boolean) LIZIZ.getValue()).booleanValue();
            }
        });
        SPLIT_SHOOT_DURATION = optimizedRecordToolbarLocalPosition17;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition18 = new OptimizedRecordToolbarLocalPosition("RESOLUTION_POSITION", 17, "resolution", ToolbarSection.SECTION_TOOLBAR_RIGHT_DOWN, C696570RDw.LIZ);
        RESOLUTION_POSITION = optimizedRecordToolbarLocalPosition18;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition19 = new OptimizedRecordToolbarLocalPosition("MAIN_TO_DUET_POSITION", 18, "main_to_duet", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0RDr
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "main_to_duet_record_toolbar_experiment", 31744, true);
            }
        });
        MAIN_TO_DUET_POSITION = optimizedRecordToolbarLocalPosition19;
        OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition20 = new OptimizedRecordToolbarLocalPosition("CHANGE_RATIO", 19, "change_ratio", ToolbarSection.SECTION_NORMAL, new InterfaceC696350RDa() { // from class: X.0RDq
            @Override // X.InterfaceC696350RDa
            public final boolean LIZ() {
                return ABManager.getInstance().getBooleanValue(true, "main_record_change_ratio_toolbar_experiment", 31744, true);
            }
        });
        CHANGE_RATIO = optimizedRecordToolbarLocalPosition20;
        OptimizedRecordToolbarLocalPosition[] optimizedRecordToolbarLocalPositionArr = {optimizedRecordToolbarLocalPosition, optimizedRecordToolbarLocalPosition2, optimizedRecordToolbarLocalPosition3, optimizedRecordToolbarLocalPosition4, optimizedRecordToolbarLocalPosition5, optimizedRecordToolbarLocalPosition6, optimizedRecordToolbarLocalPosition7, optimizedRecordToolbarLocalPosition8, optimizedRecordToolbarLocalPosition9, optimizedRecordToolbarLocalPosition10, optimizedRecordToolbarLocalPosition11, optimizedRecordToolbarLocalPosition12, optimizedRecordToolbarLocalPosition13, optimizedRecordToolbarLocalPosition14, optimizedRecordToolbarLocalPosition15, optimizedRecordToolbarLocalPosition16, optimizedRecordToolbarLocalPosition17, optimizedRecordToolbarLocalPosition18, optimizedRecordToolbarLocalPosition19, optimizedRecordToolbarLocalPosition20};
        $VALUES = optimizedRecordToolbarLocalPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(optimizedRecordToolbarLocalPositionArr);
    }

    public static OptimizedRecordToolbarLocalPosition valueOf(String str) {
        return (OptimizedRecordToolbarLocalPosition) Enum.valueOf(OptimizedRecordToolbarLocalPosition.class, str);
    }

    public OptimizedRecordToolbarLocalPosition(String str, int i, String str2, ToolbarSection toolbarSection, InterfaceC696350RDa interfaceC696350RDa) {
        this.confName = str2;
        this.section = toolbarSection;
        this.experiment = interfaceC696350RDa;
    }
}
