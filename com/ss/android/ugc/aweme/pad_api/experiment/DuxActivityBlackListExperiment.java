package com.ss.android.ugc.aweme.pad_api.experiment;

import X.C407380FrR;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("dux_activity_black_list")
/* loaded from: classes2.dex */
public final class DuxActivityBlackListExperiment {

    @Group(isDefault = true, value = "default")
    public static final C407380FrR LIZ = new C407380FrR(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.ss.android.ugc.aweme.contact.ui.ContactPermissionRouteActivity", "com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity"}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(334));
}
