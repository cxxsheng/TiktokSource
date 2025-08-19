package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import X.C777460UUz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_top_floating_tip_type_to_priority_map")
/* loaded from: classes29.dex */
public final class ChatStickTopBarPrioritySetting {
    public static final ChatStickTopBarPrioritySetting LIZ = new ChatStickTopBarPrioritySetting();

    @Group(isDefault = true)
    public static final C777460UUz[] LIZIZ;
    public static final Lazy LIZJ;

    static {
        Integer numValueOf = Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
        Integer numValueOf2 = Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
        LIZIZ = new C777460UUz[]{new C777460UUz("2", "0", MapsKt__MapsKt.mapOf(TuplesKt.to("4", 300), TuplesKt.to("5", 400), TuplesKt.to(ProfileManager.VERSION, 700), TuplesKt.to("2", 900), TuplesKt.to("3", 1000), TuplesKt.to("6", 800), TuplesKt.to("104", 100), TuplesKt.to("109", numValueOf), TuplesKt.to("107", numValueOf2), TuplesKt.to("113", 600), TuplesKt.to("111", 1100), TuplesKt.to("112", 1200), TuplesKt.to("114", 1300))), new C777460UUz("2", ProfileManager.VERSION, MapsKt__MapsKt.mapOf(TuplesKt.to("4", 300), TuplesKt.to("5", 400), TuplesKt.to(ProfileManager.VERSION, 700), TuplesKt.to("2", 900), TuplesKt.to("3", 1000), TuplesKt.to("6", 800), TuplesKt.to("104", 100), TuplesKt.to("109", numValueOf), TuplesKt.to("107", numValueOf2), TuplesKt.to("113", 600), TuplesKt.to("111", 1100), TuplesKt.to("112", 1200), TuplesKt.to("114", 1300))), new C777460UUz("2", "2", MapsKt__MapsKt.mapOf(TuplesKt.to("4", 300), TuplesKt.to("5", 400), TuplesKt.to(ProfileManager.VERSION, 700), TuplesKt.to("2", 900), TuplesKt.to("3", 1000), TuplesKt.to("6", 800), TuplesKt.to("104", 100), TuplesKt.to("109", numValueOf), TuplesKt.to("107", numValueOf2), TuplesKt.to("113", 600), TuplesKt.to("111", 1100), TuplesKt.to("112", 1200), TuplesKt.to("114", 1300)))};
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(366));
    }
}
