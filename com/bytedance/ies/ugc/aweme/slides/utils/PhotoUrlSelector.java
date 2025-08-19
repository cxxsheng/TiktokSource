package com.bytedance.ies.ugc.aweme.slides.utils;

import Y.AConsumerS120S0100000_33;
import android.util.LruCache;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.PhotoModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;

@Deprecated(message = "计划废弃下线，推荐使用[HorizonPhotoUrlSelector]")
/* loaded from: classes28.dex */
public final class PhotoUrlSelector {
    public static final LruCache<String, String> LIZ = new LruCache<>(50);

    static {
        AppMonitor.INSTANCE.getAppQuitOb().subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(36), 17));
    }

    public static List LIZ(List list, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ImageUrlStruct imageUrlStruct = (ImageUrlStruct) it.next();
                PhotoModel photoModel = new PhotoModel();
                photoModel.setUrlStruct(imageUrlStruct);
                arrayList.add(photoModel);
            }
        }
        function1.invoke(arrayList);
        return arrayList;
    }
}
