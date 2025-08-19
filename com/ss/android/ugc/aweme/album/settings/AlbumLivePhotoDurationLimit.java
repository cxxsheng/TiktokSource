package com.ss.android.ugc.aweme.album.settings;

import X.C749550TLq;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("studio_album_livephoto_duration_limit")
/* loaded from: classes11.dex */
public final class AlbumLivePhotoDurationLimit {

    @Group(isDefault = true, value = "DEFAULT 4s")
    public static final C749550TLq LIZ = new C749550TLq(UserPublishActiveness.INVALID_VALUE, ReportExperiment.REPORT_RANDOM_MAX);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(20));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(19));
}
