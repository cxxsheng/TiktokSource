package com.bytedance.ies.ugc.aweme.cube.api.i;

import android.net.Uri;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;

/* loaded from: classes47.dex */
public interface ICubeCustomizeInterceptor {
    String appendCacheUniqueKey(CubeInternalSchemaModel cubeInternalSchemaModel, Uri uri);

    Float getFontScale(CubeConfig cubeConfig);

    Uri interceptSchema(Uri uri);
}
