package com.ss.android.ugc.aweme.social.camera.service;

import X.C0GW1;
import X.C0TC3;
import X.C1299104vy;
import X.C2269431DlS;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.Visibility;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.flow.service.BottomBarComponentFactory;
import com.ss.android.ugc.aweme.social.camera.flow.publish.component.FlowPublishComponent;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class SocialCameraPublishBottomBarFactory implements BottomBarComponentFactory {
    public static volatile SocialCameraPublishBottomBarFactory LIZ;

    public static SocialCameraPublishBottomBarFactory LIZ() {
        if (LIZ == null) {
            synchronized (SocialCameraPublishBottomBarFactory.class) {
                if (LIZ == null) {
                    LIZ = new SocialCameraPublishBottomBarFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.BottomBarComponentFactory
    public final String tag() {
        return "social_camera_custom_bottom_bar_publish";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.BottomBarComponentFactory
    public final boolean mount(AlsComponentBuilder builder, Object parentScene, int i) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Visibility visibility = Visibility.SHOW;
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register slotUIComponent ");
        sb.append(FlowPublishComponent.class.getName());
        sb.append(" api ");
        sb.append(C0TC3.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        builder.LIZ.LIZIZ(null, attachOption, null, C0TC3.class, FlowPublishComponent.class, C1299104vy.class, i, visibility, new ALambdaS252S0300000_29(new C0GW1(), builder, parentScene, 21));
        return true;
    }
}
