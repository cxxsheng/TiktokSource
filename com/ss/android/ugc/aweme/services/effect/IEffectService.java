package com.ss.android.ugc.aweme.services.effect;

import X.C0GU1;
import android.content.Context;
import android.graphics.Bitmap;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IEffectService {

    /* loaded from: classes11.dex */
    public interface OnVideoCoverCallback {
        void onGetVideoCoverFailed(int i);

        void onGetVideoCoverSuccess(Bitmap bitmap);
    }

    C0GU1 createEffectPlatform(Context context, String str);

    C0GU1 createFontEffectPlatform(Context context);

    C0GU1 createMvEffectPlatform(Context context);

    C0GU1 createMvEffectPlatform(Context context, String str);

    void downloadEffectWithMusicBind(Effect effect, C0GU1 c0gu1, IFetchEffectListener iFetchEffectListener);

    void fetchEffectWithMusicBind(C0GU1 c0gu1, String str, String str2, IFetchEffectListener iFetchEffectListener);

    void fetchEffectWithMusicBind(C0GU1 c0gu1, String str, Map<String, String> map, IFetchEffectListener iFetchEffectListener);

    String getCacheDir();

    ArrayList<String> getDraftEffectList();

    String getLiveStickerPannel();

    String getModelCacheDir();

    Map<String, String> getPoiLastMap();

    void setPoiLastSP();
}
