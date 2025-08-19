package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("create_image_album_note_feed_icon")
/* loaded from: classes.dex */
public final class CreateImageAlbumNoteFeedExperiment {

    @Group("实验组")
    public static final boolean GROUP = true;

    @Group(isDefault = true, value = "对照组")
    public static final boolean ONLINE = false;
    public static final CreateImageAlbumNoteFeedExperiment INSTANCE = new CreateImageAlbumNoteFeedExperiment();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((CreateImageAlbumNoteFeedExperiment$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.CreateImageAlbumNoteFeedExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "create_image_album_note_feed_icon", 31744, false));
        }
    });

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    public static final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
