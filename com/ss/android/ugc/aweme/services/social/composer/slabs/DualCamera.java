package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;

/* loaded from: classes5.dex */
public final class DualCamera implements Slab, Serializable {
    public boolean isDualCamera;
    public Integer nowPostType;

    public final Integer getNowPostType() {
        return this.nowPostType;
    }

    public final boolean isDualCamera() {
        return this.isDualCamera;
    }

    public final void setDualCamera(boolean z) {
        this.isDualCamera = z;
    }

    public final void setNowPostType(Integer num) {
        this.nowPostType = num;
    }
}
