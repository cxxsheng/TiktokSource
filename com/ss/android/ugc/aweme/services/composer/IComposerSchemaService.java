package com.ss.android.ugc.aweme.services.composer;

import android.app.Activity;
import android.net.Uri;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.external.ui.DuetConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.ugc.aweme.creation.CommonData;
import kotlin.Pair;

/* loaded from: classes5.dex */
public interface IComposerSchemaService {
    Uri creationAppendToUri(Uri uri, Creation creation, CommonData commonData);

    void editFirstFrameRender();

    void schemaParser(Activity activity, Uri uri, Creation creation, CommonData commonData);

    void schemaParser(Activity activity, String str, String str2, boolean z, String str3, String str4, SchemaCallback schemaCallback);

    void startCamera(Activity activity, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, RecordConfig recordConfig, DuetConfig duetConfig);

    Pair<Creation, CommonData> uriToCreation(Uri uri);
}
