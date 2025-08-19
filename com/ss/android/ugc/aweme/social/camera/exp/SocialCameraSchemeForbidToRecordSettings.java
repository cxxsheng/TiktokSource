package com.ss.android.ugc.aweme.social.camera.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.ugc.aweme.creation.InitialScene;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

@SettingsKey("social_camera_scheme_forbid_to_record_initial_scene_list")
/* loaded from: classes5.dex */
public final class SocialCameraSchemeForbidToRecordSettings {

    @Group(isDefault = true, value = "名单")
    public static final ArrayList<Integer> LIZ = CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(InitialScene.INITIALSCENE_EDITOR.getValue()));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(448));
}
