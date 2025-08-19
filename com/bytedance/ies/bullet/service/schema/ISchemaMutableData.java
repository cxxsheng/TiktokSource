package com.bytedance.ies.bullet.service.schema;

import android.net.Uri;
import android.os.Bundle;

/* loaded from: classes26.dex */
public interface ISchemaMutableData extends ISchemaData {
    void LIZ(Bundle bundle);

    void LIZIZ(Uri uri);

    void addParam(String str, IParam iParam, boolean z);

    void removeParam(String str);

    void setPath(String str);

    void setScheme(String str);
}
