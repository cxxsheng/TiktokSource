package com.bytedance.bdp.bdpbase.event;

import X.C2227741C0z;
import X.C483700IrF;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class PreloadFinishType {
    public static final Companion Companion = new Companion();
    public final String name;

    public static final class CTRScoreReject extends PreloadFinishType {
        public static final CTRScoreReject INSTANCE = new CTRScoreReject();

        public CTRScoreReject() {
            super("CTRScore_reject");
        }
    }

    public static final class DelayFinish extends PreloadFinishType {
        public static final DelayFinish INSTANCE = new DelayFinish();

        public DelayFinish() {
            super("delay_finish");
        }
    }

    public static final class PitayaReject extends PreloadFinishType {
        public static final PitayaReject INSTANCE = new PitayaReject();

        public PitayaReject() {
            super("pitaya_reject");
        }
    }

    /* loaded from: classes4.dex */
    public static final class SdkInitFailed extends PreloadFinishType {
        public static final SdkInitFailed INSTANCE = new SdkInitFailed();

        public SdkInitFailed() {
            super("sdk_init_failed");
        }
    }

    public PreloadFinishType(String str) {
        this.name = str;
    }

    public static final class Companion {
        @JvmStatic
        public final PreloadFinishType from(String typeString) {
            Intrinsics.checkNotNullParameter(typeString, "typeString");
            C2227741C0z c2227741C0z = new PreloadFinishType() { // from class: X.1C0z
            };
            if (!Intrinsics.areEqual(typeString, c2227741C0z.name)) {
                DelayFinish delayFinish = DelayFinish.INSTANCE;
                if (!Intrinsics.areEqual(typeString, delayFinish.name)) {
                    C483700IrF c483700IrF = C483700IrF.LIZ;
                    if (!Intrinsics.areEqual(typeString, c483700IrF.name)) {
                        PitayaReject pitayaReject = PitayaReject.INSTANCE;
                        if (!Intrinsics.areEqual(typeString, pitayaReject.name)) {
                            CTRScoreReject cTRScoreReject = CTRScoreReject.INSTANCE;
                            if (!Intrinsics.areEqual(typeString, cTRScoreReject.name)) {
                                SdkInitFailed sdkInitFailed = SdkInitFailed.INSTANCE;
                                if (!Intrinsics.areEqual(typeString, sdkInitFailed.name)) {
                                    return new PreloadFinishType() { // from class: X.0IrE
                                    };
                                }
                                return sdkInitFailed;
                            }
                            return cTRScoreReject;
                        }
                        return pitayaReject;
                    }
                    return c483700IrF;
                }
                return delayFinish;
            }
            return c2227741C0z;
        }
    }
}
