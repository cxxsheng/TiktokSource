package com.ss.android.ugc.aweme.services.external;

import X.C0RYG;
import android.content.Context;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.List;

/* loaded from: classes5.dex */
public interface IAVLocalMediaService {

    public static final class DefaultImpls {
    }

    List<MediaModel> getMusicList(Context context, int i, int i2, C0RYG c0ryg, String str);
}
