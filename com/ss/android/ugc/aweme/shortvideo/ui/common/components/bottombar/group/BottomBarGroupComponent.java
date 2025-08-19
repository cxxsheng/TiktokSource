package com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.group;

import X.AbstractC1386380m4X;
import X.AbstractC1386510m4k;
import X.C0TC3;
import X.C1386400m4Z;
import X.C680170QfM;
import X.C718210Rzc;
import X.C763150Tpu;
import X.InterfaceC1386370m4W;
import X.InterfaceC1386410m4a;
import X.InterfaceC1882870yzK;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class BottomBarGroupComponent extends UIGroupLogicComponent<C0TC3> implements C0TC3, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final PublishData j;
    public AlsComponentBuilder k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final String f12595m;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.l;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f12595m;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // X.C0TC3
    public final void CY0() {
        E0(new C1386400m4Z());
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        D0("group_create");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BottomBarGroupComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        n = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C0TC3
    public final void G0() {
        FriendsDailyUtils.INSTANCE.getClass();
        if (!FriendsDailyUtils.LIZ()) {
            return;
        }
        E0(new AbstractC1386380m4X() { // from class: X.0m4Y
        });
        E0(new C1386400m4Z());
        E0(new AbstractC1386380m4X() { // from class: X.0m4b
        });
    }

    public final void D0(String str) {
        InterfaceC1386410m4a interfaceC1386410m4aLJ = C763150Tpu.LIZIZ.LJ();
        if (interfaceC1386410m4aLJ != null) {
            interfaceC1386410m4aLJ.LIZLLL("publish", str, C718210Rzc.LIZ(this.j).getEditReportModel().getShootWay());
        }
    }

    public final void E0(AbstractC1386380m4X event) {
        AbstractC1386510m4k abstractC1386510m4k;
        List<LogicComponent<?>> listLIZLLL;
        Intrinsics.checkNotNullParameter(event, "event");
        AlsComponentBuilder alsComponentBuilder = this.k;
        if (alsComponentBuilder != null && (abstractC1386510m4k = alsComponentBuilder.LIZ) != null && (listLIZLLL = abstractC1386510m4k.LIZLLL()) != null) {
            for (LifecycleOwner lifecycleOwner : listLIZLLL) {
                if (lifecycleOwner instanceof InterfaceC1386370m4W) {
                    ((InterfaceC1386370m4W) lifecycleOwner).onEvent(event);
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u0(X.AbstractC2274651Dts r6) {
        /*
            r5 = this;
            java.lang.String r0 = "childComponentsContainer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "group_bind_child"
            r5.D0(r0)
            r0 = 185(0xb9, float:2.59E-43)
            kotlin.jvm.internal.AFLambdaS387S0000000_29 r0 = kotlin.jvm.internal.AFLambdaS387S0000000_29.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS387S0000000_29 r0 = (kotlin.jvm.internal.AFLambdaS387S0000000_29) r0
            com.bytedance.als.ui.group.UIGroupLogicComponent.x0(r5, r0)
            kotlin.jvm.internal.ALambdaS502S0200000_29 r1 = new kotlin.jvm.internal.ALambdaS502S0200000_29
            r0 = 82
            r1.<init>(r5, r6, r0)
            com.bytedance.als.dsl.AlsComponentBuilder r0 = com.bytedance.als.ui.group.UIGroupLogicComponent.t0(r5, r1)
            r5.k = r0
            r4 = 16
            int r2 = X.C1775600wCJ.LIZIZ(r4)
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r5.j
            X.0T4E r0 = r0.getBusinessType()
            boolean r0 = r0.LIZIZ
            r1 = 0
            if (r0 == 0) goto L5d
            int r3 = X.C1775600wCJ.LIZIZ(r4)
        L37:
            boolean r0 = com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord.LIZ()
            if (r0 == 0) goto L56
            int r0 = X.C2276541Dwv.LIZ
            android.content.Context r0 = r6.getSceneContext()
            boolean r0 = X.C2276541Dwv.LIZLLL(r0)
            if (r0 != 0) goto L56
        L49:
            r0 = 2131397252(0x7f0a8a84, float:1.8415268E38)
            android.view.View r0 = r6.findViewById(r0)
            if (r0 == 0) goto L55
            r0.setPadding(r3, r2, r3, r1)
        L55:
            return
        L56:
            r0 = 11
            int r1 = X.C1775600wCJ.LIZIZ(r0)
            goto L49
        L5d:
            boolean r0 = com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishShootWayExp.LIZ()
            r3 = 1
            if (r0 == 0) goto L74
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r5.j
            boolean r0 = X.C0TEN.LIZLLL(r0)
            r3 = r3 ^ r0
            if (r3 == 0) goto L9b
        L6d:
            r0 = 8
            int r3 = X.C1775600wCJ.LIZIZ(r0)
            goto L37
        L74:
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r5.j
            boolean r0 = X.C0T54.LIZIZ(r0)
            if (r0 != 0) goto L9b
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r5.j
            boolean r0 = X.C0T54.LIZJ(r0)
            if (r0 != 0) goto L9b
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r5.j
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = X.C718210Rzc.LIZ(r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            java.lang.String r3 = r0.getShootWay()
            if (r3 == 0) goto L9b
            int r0 = r3.hashCode()
            switch(r0) {
                case -1731750228: goto Ld6;
                case -728228373: goto Lcd;
                case 3094784: goto Lc4;
                case 377239212: goto Lbb;
                case 598119234: goto Lb2;
                case 669986889: goto La9;
                case 1423060837: goto La0;
                default: goto L9b;
            }
        L9b:
            int r3 = X.C1775600wCJ.LIZIZ(r4)
            goto L37
        La0:
            java.lang.String r0 = "mv_page"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L6d
            goto L9b
        La9:
            java.lang.String r0 = "direct_shoot"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L6d
            goto L9b
        Lb2:
            java.lang.String r0 = "draft_again"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L6d
            goto L9b
        Lbb:
            java.lang.String r0 = "ai_anchor"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L6d
            goto L9b
        Lc4:
            java.lang.String r0 = "duet"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L9b
            goto L6d
        Lcd:
            java.lang.String r0 = "prop_page"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L6d
            goto L9b
        Ld6:
            java.lang.String r0 = "single_song"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L6d
            goto L9b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.group.BottomBarGroupComponent.u0(X.1Dts):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarGroupComponent(BasePublishRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene, diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = ((PublishPageParams) C680170QfM.LIZ(this.b, PublishPageParams.class).getValue(this, n[0])).a;
        this.l = R.layout.__res_0x7f0d2098;
        this.f12595m = "BottomBarGroupComponent";
    }
}
