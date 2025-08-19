package com.ss.android.ugc.aweme.im.share.api.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_enable_share_mark_time_aweme_type")
/* loaded from: classes.dex */
public final class IMEnableMarkTimeShareAwemeTypeSettings {

    @Group(isDefault = true, value = "默认值")
    public static final ArrayList<Integer> LIZ = CollectionsKt__CollectionsKt.arrayListOf(0, 55, 128);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((IMEnableMarkTimeShareAwemeTypeSettings$value$2) new Function0<ArrayList<Integer>>() { // from class: com.ss.android.ugc.aweme.im.share.api.abtest.IMEnableMarkTimeShareAwemeTypeSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<Integer> invoke() {
            return (ArrayList) SettingsManager.getInstance().getValueSafely("im_enable_share_mark_time_aweme_type", ArrayList.class, IMEnableMarkTimeShareAwemeTypeSettings.LIZ);
        }
    });
}
