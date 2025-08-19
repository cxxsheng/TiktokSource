package com.ss.android.ugc.aweme.social.camera.service;

import X.AbstractC2274651Dts;
import X.C015Y;
import X.C0GKD;
import X.C0GW1;
import X.C0T4D;
import X.C0TD2;
import X.C0TSH;
import X.C1386210m4G;
import X.C1386260m4L;
import X.C1386570m4q;
import X.C2269431DlS;
import X.InterfaceC1386410m4a;
import X.InterfaceC763140Tpt;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.Visibility;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.social.camera.component.InfiniBottomBarPublishQuickStoryComponent;
import com.ss.android.ugc.aweme.social.camera.component.PublishQuickStoryComponent;
import com.ss.android.ugc.aweme.social.camera.publish.QuickStoryPublishComponent;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SocialCameraComponentRuntimeService implements InterfaceC1386410m4a {
    public static final SocialCameraComponentRuntimeService LIZ = new SocialCameraComponentRuntimeService();

    @Override // X.InterfaceC1386410m4a
    public final void LIZ(AlsComponentBuilder builder, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        if (parentScene instanceof AbstractC2274651Dts) {
            LIZLLL("publish", "child_bind", null);
            Visibility visibility = Visibility.SHOW;
            AttachOption attachOption = AttachOption.IMMEDIATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register slotUIComponent ");
            sb.append(PublishQuickStoryComponent.class.getName());
            sb.append(" api ");
            sb.append(InterfaceC763140Tpt.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb));
            builder.LIZ.LIZIZ(null, attachOption, null, InterfaceC763140Tpt.class, PublishQuickStoryComponent.class, C1386260m4L.class, R.id.u6a, visibility, new ALambdaS239S0300000_16(new C0GW1(), builder, parentScene, 245));
        }
    }

    @Override // X.InterfaceC1386410m4a
    public final void LIZJ(AlsComponentBuilder builder, int i) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (i == 2) {
            if (!C0T4D.LIZ()) {
                return;
            }
        } else if (i != 1 || !C0GKD.LIZ()) {
            return;
        }
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(QuickStoryPublishComponent.class.getName());
        sb.append(" api ");
        sb.append(C0TD2.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        builder.LIZ.LIZ(null, attachOption, null, C0TD2.class, QuickStoryPublishComponent.class, new ALambdaS491S0200000_18(new C0GW1(), builder, 107));
    }

    @Override // X.InterfaceC1386410m4a
    public final void LJ(AlsComponentBuilder builder, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        if (parentScene instanceof AbstractC2274651Dts) {
            LIZLLL("edit", "child_bind", null);
            Visibility visibility = Visibility.SHOW;
            AttachOption attachOption = AttachOption.IMMEDIATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register slotUIComponent ");
            sb.append(InfiniBottomBarPublishQuickStoryComponent.class.getName());
            sb.append(" api ");
            sb.append(C0TSH.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb));
            builder.LIZ.LIZIZ(null, attachOption, null, C0TSH.class, InfiniBottomBarPublishQuickStoryComponent.class, C1386570m4q.class, R.id.koz, visibility, new ALambdaS241S0300000_18(new C0GW1(), builder, parentScene, 55));
        }
    }

    @Override // X.InterfaceC1386410m4a
    public final void LIZIZ(Activity activity, Context context, View view) throws Resources.NotFoundException {
        C1386210m4G.LIZ(activity, context, view);
    }

    @Override // X.InterfaceC1386410m4a
    public final void LIZLLL(String scene, String action, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!C015Y.LIZ()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
        eventMapBuilderNewBuilder.appendParam("action", action);
        eventMapBuilderNewBuilder.appendParam("shoot_way", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_bar_refactor_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.camera.service.SocialCameraComponentRuntimeService", "com.ss.android.ugc.aweme.social.camera.service.SocialCameraComponentRuntimeService", "mobRefactor", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
