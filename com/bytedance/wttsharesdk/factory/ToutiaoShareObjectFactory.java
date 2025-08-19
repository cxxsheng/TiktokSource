package com.bytedance.wttsharesdk.factory;

import android.net.Uri;
import com.bytedance.wttsharesdk.ToutiaoShareObject;
import com.bytedance.wttsharesdk.entity.MultiImageEntity;
import com.bytedance.wttsharesdk.entity.RepostEntity;
import com.bytedance.wttsharesdk.entity.TextEntity;
import java.util.ArrayList;

/* loaded from: classes38.dex */
public class ToutiaoShareObjectFactory {
    public static ToutiaoShareObject newRepostObject(String str, ArrayList<Uri> arrayList) {
        ToutiaoShareObject toutiaoShareObject = new ToutiaoShareObject();
        TextEntity textEntity = new TextEntity();
        textEntity.a = str;
        MultiImageEntity multiImageEntity = new MultiImageEntity();
        multiImageEntity.setImageList(arrayList);
        toutiaoShareObject.withTextEntity(textEntity);
        toutiaoShareObject.withMultiImageEntity(multiImageEntity);
        return toutiaoShareObject;
    }

    public static ToutiaoShareObject newImageTextObject(String str, String str2, String str3, boolean z, String str4) {
        ToutiaoShareObject toutiaoShareObject = new ToutiaoShareObject();
        RepostEntity repostEntity = new RepostEntity();
        repostEntity.title = str;
        repostEntity.cover_url = str2;
        repostEntity.schema = str3;
        repostEntity.is_video = z;
        repostEntity.url = str4;
        toutiaoShareObject.withRepostEntity(repostEntity);
        return toutiaoShareObject;
    }
}
