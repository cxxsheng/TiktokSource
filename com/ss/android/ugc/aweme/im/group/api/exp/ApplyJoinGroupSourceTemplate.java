package com.ss.android.ugc.aweme.im.group.api.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_group_entry_approval_source_template")
/* loaded from: classes6.dex */
public final class ApplyJoinGroupSourceTemplate {

    @Group(isDefault = true)
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("5", "通过 %s 添加申请进群"), TuplesKt.to("7", "通过 %s 的直播间申请进群"), TuplesKt.to("11", "通过搜索群号申请进群"), TuplesKt.to("14", "通过 %s 的个人主页申请进群"), TuplesKt.to("20", "通过 %s 分享的二维码申请进群"), TuplesKt.to("35", "通过 %s 分享申请进群"), TuplesKt.to("50", "通过 %s 的个人主页申请进群"), TuplesKt.to("63", "通过 %s 分享申请进群"), TuplesKt.to("65", "通过 %s 的个人主页申请进群"), TuplesKt.to("70", "通过 %s 的个人主页申请进群"), TuplesKt.to("72", "通过 %s 的作品申请进群"), TuplesKt.to("73", "通过 %s 的直播间申请进群"), TuplesKt.to("74", "通过 %s 的直播间申请进群"), TuplesKt.to("default", "通过分享申请进群"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(269));
}
