package com.ss.android.ugc.aweme.feed.widget.desktopguide;

import X.AbstractC925730a5Y;
import X.C460350Hug;
import X.C556160Lkp;
import X.C916570Zqm;
import X.C916790Zr8;
import X.C925080a4V;
import X.C925390a50;
import X.InterfaceC916960ZrP;
import Y.AConsumerS112S0100000_25;
import Y.AObjectS163S0100000_25;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.livesdk.preview.base.PreviewDialogPriority;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.live.settings.LiveFollowWidgetGuideExperiment;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TabliveFollowDesktopGuideWidget extends AbstractC925730a5Y implements InterfaceC916960ZrP {
    public Room o;
    public Boolean p;
    public AObjectS163S0100000_25 q;

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC916960ZrP
    public final void c0() {
        DesktopAppServiceImpl.LJIIZILJ().LIZLLL("live_follow_desktop", "back_homepage_tablive");
    }

    @Override // X.InterfaceC916960ZrP
    public final C916570Zqm Y4() {
        PreviewDialogPriority previewDialogPriority = PreviewDialogPriority.TABLIVE_FOLLOW_DESKTOP_WIDGET_GUIDE;
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        C916790Zr8 c916790Zr8 = C925080a4V.LIZ;
        return new C916570Zqm(previewDialogPriority, listEmptyList, C925080a4V.LIZIZ, C925080a4V.LIZ);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        this.o = null;
        this.p = null;
        AObjectS163S0100000_25 aObjectS163S0100000_25 = this.q;
        if (aObjectS163S0100000_25 != null) {
            C556160Lkp.LIZ.LIZIZ(aObjectS163S0100000_25);
        }
        this.q = null;
        C925390a50.LIZ(this);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        this.o = null;
        this.p = null;
        AObjectS163S0100000_25 aObjectS163S0100000_25 = this.q;
        if (aObjectS163S0100000_25 != null) {
            C556160Lkp.LIZ.LIZIZ(aObjectS163S0100000_25);
        }
        this.q = null;
        C925390a50.LIZ(this);
    }

    @Override // X.InterfaceC916960ZrP
    public final void P2() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData("live_follow_desktop", "back_homepage_tablive", "media_half_screen", LiveAudienceAvatarConfig.DEFAULT, "0", StringBuilderCache.release(sb), null);
        DesktopAppManager.INSTANCE.getClass();
        DesktopAppManager.LJIIZILJ(true, desktopRequestData);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        super.Wh();
        Eh().cl1().onEvent().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 83), 46));
        Eh().Zk1().onEvent().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 84), 46));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        Boolean boolValueOf;
        User owner;
        this.o = room;
        if (room != null && (owner = room.getOwner()) != null) {
            boolValueOf = Boolean.valueOf(owner.isFollowing());
        } else {
            boolValueOf = null;
        }
        this.p = boolValueOf;
        this.q = new AObjectS163S0100000_25(this, 7);
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        String str;
        if (((Boolean) LiveFollowWidgetGuideExperiment.LIZ.getValue()).booleanValue()) {
            if (vHPreviewContext != null) {
                str = vHPreviewContext.j;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "homepage_tablive") && !C460350Hug.LIZ(AppContextManager.INSTANCE.getApplicationContext())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
