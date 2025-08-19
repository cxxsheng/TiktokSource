package com.ixigua.xgmediachooser.other;

import X.C0LWE;
import android.app.Activity;
import android.content.Intent;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import com.ixigua.create.publish.video.coverpick.other.entity.VideoAttachment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class GalleryRequest {
    public C0LWE<List<VideoAttachment>, Activity> LIZ;
    public C0LWE<List<AlbumInfoSet$MediaInfo>, Activity> LIZIZ;
    public boolean LIZLLL;
    public BucketType LIZJ = BucketType.IMAGE;
    public final Function4<? super Activity, ? super Integer, ? super Integer, ? super Intent, Unit> LJ = (GalleryRequest$mActivityResultCallback$1) new Function4<Activity, Integer, Integer, Intent, Unit>() { // from class: com.ixigua.xgmediachooser.other.GalleryRequest$mActivityResultCallback$1
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Activity activity, Integer num, Integer num2, Intent intent) {
            num.intValue();
            num2.intValue();
            Intrinsics.checkNotNullParameter(activity, "<unused var>");
            return Unit.INSTANCE;
        }
    };
    public int LJFF = 99;
    public final BucketType LJI = BucketType.VIDEO;
}
