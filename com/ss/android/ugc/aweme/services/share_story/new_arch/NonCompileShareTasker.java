package com.ss.android.ugc.aweme.services.share_story.new_arch;

import com.ss.ugc.aweme.creation.base.TextExtra;
import java.util.List;

/* loaded from: classes5.dex */
public interface NonCompileShareTasker {

    public static final class DefaultImpls {
    }

    void cancel();

    void publish(String str, List<? extends TextExtra> list);

    void startPreWork();
}
