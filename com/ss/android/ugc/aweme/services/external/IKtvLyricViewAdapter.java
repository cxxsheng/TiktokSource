package com.ss.android.ugc.aweme.services.external;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.music.model.KtvMusic;

/* loaded from: classes5.dex */
public interface IKtvLyricViewAdapter {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    public static final class DefaultImpls {
    }

    public interface IProgressAwareWrapper {
        View getView();

        void onProgress(long j);

        void resetLyric(String str, KtvMusic ktvMusic, int i, int i2);
    }

    IProgressAwareWrapper createProgressAwareWrapper(Context context, String str, KtvMusic ktvMusic, int i, int i2, int i3);
}
