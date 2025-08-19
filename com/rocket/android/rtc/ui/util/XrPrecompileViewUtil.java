package com.rocket.android.rtc.ui.util;

import X.C1CR0;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class XrPrecompileViewUtil implements C1CR0 {
    public static final XrPrecompileViewUtil LIZ = new XrPrecompileViewUtil();
    public static SceneType LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SceneType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SceneType[] $VALUES;
        public static final SceneType PERSONAL_CALL_ROOT_LAYOUT;
        public final int VALUE = 1;

        public static EnumEntries<SceneType> getEntries() {
            return $ENTRIES;
        }

        public final int getVALUE() {
            return this.VALUE;
        }

        public static SceneType[] values() {
            return (SceneType[]) $VALUES.clone();
        }

        static {
            SceneType sceneType = new SceneType();
            PERSONAL_CALL_ROOT_LAYOUT = sceneType;
            SceneType[] sceneTypeArr = {sceneType};
            $VALUES = sceneTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneTypeArr);
        }

        public static SceneType valueOf(String str) {
            return (SceneType) Enum.valueOf(SceneType.class, str);
        }
    }

    @Override // X.C1CR0
    public final void LIZ(String str) throws JSONException {
        Integer numValueOf;
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        SceneType sceneType = LIZIZ;
        if (sceneType != null) {
            numValueOf = Integer.valueOf(sceneType.getVALUE());
        } else {
            numValueOf = null;
        }
        XrRtcMonitorHelper.LJJJJ(str, 3, numValueOf);
    }

    @Override // X.C1CR0
    public final void LIZIZ(String str) throws JSONException {
        Integer numValueOf;
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        SceneType sceneType = LIZIZ;
        if (sceneType != null) {
            numValueOf = Integer.valueOf(sceneType.getVALUE());
        } else {
            numValueOf = null;
        }
        XrRtcMonitorHelper.LJJJJ(str, 1, numValueOf);
    }

    @Override // X.C1CR0
    public final void LIZJ(String str) throws JSONException {
        Integer numValueOf;
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        SceneType sceneType = LIZIZ;
        if (sceneType != null) {
            numValueOf = Integer.valueOf(sceneType.getVALUE());
        } else {
            numValueOf = null;
        }
        XrRtcMonitorHelper.LJJJJ(str, 2, numValueOf);
    }
}
