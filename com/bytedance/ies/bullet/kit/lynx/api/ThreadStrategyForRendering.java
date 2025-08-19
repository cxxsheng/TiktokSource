package com.bytedance.ies.bullet.kit.lynx.api;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes50.dex */
public enum ThreadStrategyForRendering {
    ALL_ON_UI { // from class: com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering.ALL_ON_UI
        @Override // com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering
        public int id() {
            return 0;
        }
    },
    MOST_ON_TASM { // from class: com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering.MOST_ON_TASM
        @Override // com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering
        public int id() {
            return 1;
        }
    },
    PART_ON_LAYOUT { // from class: com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering.PART_ON_LAYOUT
        @Override // com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering
        public int id() {
            return 2;
        }
    },
    MULTI_THREADS { // from class: com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering.MULTI_THREADS
        @Override // com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering
        public int id() {
            return 3;
        }
    };

    public int mId;

    ThreadStrategyForRendering() {
        throw null;
    }

    public int id() {
        return this.mId;
    }

    public void ThreadStrategyForRendering(int i) {
        this.mId = i;
    }

    ThreadStrategyForRendering(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
