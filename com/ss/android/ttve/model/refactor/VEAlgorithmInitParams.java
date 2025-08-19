package com.ss.android.ttve.model.refactor;

import java.io.Serializable;

/* loaded from: classes32.dex */
public class VEAlgorithmInitParams implements Serializable {
    public VE_ALGORITHM_INIT_TYPE initType;
    public String momentConfigPath;
    public int serviceCount;
    public String tempRecPath;

    public enum VE_ALGORITHM_INIT_TYPE {
        TYPE_UNKNOWN(-1),
        TYPE_MOMENT(0),
        TYPE_AI_TEMPLATE(1),
        TYPE_MUSIC(2),
        TYPE_GENERAL(3);

        public int mValue;

        public int getValue() {
            return this.mValue;
        }

        VE_ALGORITHM_INIT_TYPE(int i) {
            this.mValue = i;
        }
    }
}
