package com.ss.android.ugc.aweme.shortvideo.util;

import X.C698090RJs;
import X.C699980RQz;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.asve.constant.AS_CAMERA_OPTION_FLAG;
import com.ss.android.ugc.asve.context.PreviewSize;
import com.ss.android.ugc.aweme.property.RecordVideoSizeManager;
import com.ss.android.ugc.aweme.property.ToolsRecordRatioChangeSurfaceSize;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordHdPhotoPreviewISO;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHd;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHdPlan;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VESize;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class CameraInitEntrance {
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0RJs] */
    public static C698090RJs LIZ(final Function1 function1, final Function1 function12, final Integer num) {
        final byte option = AS_CAMERA_OPTION_FLAG.AS_OPTION_FLAG_PICTURE_SIZE.getOption();
        return new C699980RQz() { // from class: X.0RJs
            public final /* synthetic */ int LIZLLL = 0;

            @Override // X.C705430Rf0, com.ss.android.ugc.asve.context.IASCameraContext
            public final byte LIZIZ() {
                return option;
            }

            @Override // X.C705430Rf0, com.ss.android.ugc.asve.context.IASCameraContext
            public final boolean LJI() {
                if (this.LIZLLL == 1) {
                    return true;
                }
                return false;
            }

            @Override // X.C705430Rf0, com.ss.android.ugc.asve.context.IASCameraContext
            public final boolean LIZ() {
                return SettingsManager.getInstance().getBooleanValue("enable_release_capture_result", true);
            }

            @Override // X.C705430Rf0, com.ss.android.ugc.asve.context.IASCameraContext
            public final VEDisplaySettings LJ() {
                VESize vESizeLIZJ = C696330RCy.LIZJ(C0RD4.LIZIZ());
                VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder();
                builder.setRenderSize(vESizeLIZJ);
                return builder.build();
            }

            @Override // X.C705430Rf0, com.ss.android.ugc.asve.context.IASCameraContext
            public final Boolean LJIIL() {
                return Boolean.valueOf(((Boolean) ToolsRecordHdPhotoPreviewISO.LIZ.getValue()).booleanValue());
            }

            @Override // X.C705430Rf0, com.ss.android.ugc.asve.context.IASCameraContext
            public final Boolean LJIIJ() {
                Function1 function13;
                boolean z = false;
                if (ToolsRecordTakePhotoHd.LIZ() && ((Number) ToolsRecordTakePhotoHdPlan.LIZ.getValue()).intValue() == 1 && ((function13 = function12) == null || ((Boolean) function13.invoke(Unit.INSTANCE)).booleanValue())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }

            @Override // X.C705430Rf0, com.ss.android.ugc.asve.context.IASCameraContext
            public final Boolean LJIILJJIL() {
                Function1 function13;
                boolean z = false;
                if (ToolsRecordTakePhotoHd.LIZ() && ((Number) ToolsRecordTakePhotoHdPlan.LIZ.getValue()).intValue() != 0 && ((function13 = function12) == null || ((Boolean) function13.invoke(Unit.INSTANCE)).booleanValue())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }

            @Override // X.C705430Rf0, com.ss.android.ugc.asve.context.IASCameraContext
            public final Boolean LJIILLIIL() {
                boolean z;
                Function1 function13;
                if (ToolsRecordTakePhotoHd.LIZ() && ToolsRecordTakePhotoHdPlan.LIZ() && ((function13 = function12) == null || ((Boolean) function13.invoke(Unit.INSTANCE)).booleanValue())) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
            
                if (r6 != null) goto L18;
             */
            @Override // X.C705430Rf0, com.ss.android.ugc.asve.context.IASCameraContext
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final int[] getCameraRenderSize() {
                /*
                    r7 = this;
                    int[] r6 = X.C704590Rde.LJIIJJI()
                    boolean r0 = com.ss.android.ugc.aweme.property.ToolsRecordRatioChangeSurfaceSize.LIZ()
                    r5 = 2
                    if (r0 == 0) goto L4c
                    kotlin.jvm.functions.Function1 r1 = r3
                    if (r1 == 0) goto L4c
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    java.lang.Object r0 = r1.invoke(r0)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto L4c
                    java.lang.Integer r0 = r4
                    r4 = 1061158912(0x3f400000, float:0.75)
                    r3 = 1
                    r2 = 0
                    if (r0 == 0) goto L39
                    int[] r1 = new int[r5]
                    int r0 = r0.intValue()
                    r1[r2] = r0
                    java.lang.Integer r0 = r4
                    int r0 = r0.intValue()
                    float r0 = (float) r0
                    float r0 = r0 / r4
                    int r0 = (int) r0
                    r1[r3] = r0
                    return r1
                L39:
                    if (r6 == 0) goto L4f
                    int r0 = r6.length
                    if (r0 != r5) goto L4e
                    int[] r1 = new int[r5]
                    r0 = r6[r2]
                    r1[r2] = r0
                    r0 = r6[r2]
                    float r0 = (float) r0
                    float r0 = r0 / r4
                    int r0 = (int) r0
                    r1[r3] = r0
                    return r1
                L4c:
                    if (r6 == 0) goto L4f
                L4e:
                    return r6
                L4f:
                    int[] r0 = new int[r5]
                    r0 = {x0056: FILL_ARRAY_DATA , data: [720, 1280} // fill-array
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C698090RJs.getCameraRenderSize():int[]");
            }

            @Override // X.C705430Rf0, com.ss.android.ugc.asve.context.IASCameraContext
            public final int[] LIZJ() {
                Function1 function13;
                if (ToolsRecordRatioChangeSurfaceSize.LIZ() && (function13 = function1) != null && ((Boolean) function13.invoke(Unit.INSTANCE)).booleanValue()) {
                    Integer num2 = num;
                    if (num2 != null) {
                        return new int[]{num2.intValue(), (int) (num.intValue() / 0.75f)};
                    }
                    String str = RecordVideoSizeManager.LIZ;
                    PreviewSize previewSizeLIZLLL = RecordVideoSizeManager.LIZLLL(GsonUtil.getGson());
                    if (previewSizeLIZLLL != null) {
                        return new int[]{previewSizeLIZLLL.getWidth(), (int) (previewSizeLIZLLL.getWidth() / 0.75f)};
                    }
                }
                if (C01AB.LIZ) {
                    Function1 function14 = function1;
                    if (function14 != null && ((Boolean) function14.invoke(Unit.INSTANCE)).booleanValue()) {
                        Integer num3 = num;
                        if (num3 != null) {
                            return new int[]{num3.intValue(), (int) (num.intValue() / 0.75f)};
                        }
                    } else {
                        Integer num4 = num;
                        if (num4 != null) {
                            return new int[]{num4.intValue(), (int) (num.intValue() / 0.5625f)};
                        }
                    }
                }
                return new int[0];
            }
        };
    }
}
