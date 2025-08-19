package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes5.dex */
public final class ImageBizData implements Slab, Serializable {
    public List<String> mentionUser;

    public final List<String> getMentionUser() {
        return this.mentionUser;
    }

    public final void setMentionUser(List<String> list) {
        this.mentionUser = list;
    }
}
