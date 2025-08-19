package com.bytedance.android.ug.expore.lowmau.icon;

import X.C19591011e5;
import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FloatDesktopIconComponentFactory implements IBaseListFragmentComponentFactory {
    public static FloatDesktopIconComponentFactory LJJIIJ() {
        return new FloatDesktopIconComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DesktopFloatIconComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        String str3 = DesktopFloatIconHelper.LIZ;
        if (!DesktopFloatIconHelper.LJFF) {
            DesktopFloatIconHelper.LJFF = true;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (DesktopFloatIconHelper.LIZIZ()) {
                str = "on";
            } else {
                str = "off";
            }
            eventMapBuilderNewBuilder.appendParam("status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("float_window_permission_status", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.lowmau.icon.DesktopFloatIconHelper", "com.bytedance.android.ug.expore.lowmau.icon.DesktopFloatIconHelper", "permissionStatus", "()V", "0");
            if (!((Boolean) DesktopFloatIconHelper.LJ.getValue()).booleanValue()) {
                ((Keva) DesktopFloatIconHelper.LIZIZ.getValue()).storeBoolean("init_status_reported", true);
            } else if (((Boolean) DesktopFloatIconHelper.LIZLLL.getValue()).booleanValue() != DesktopFloatIconHelper.LIZIZ()) {
                ((Keva) DesktopFloatIconHelper.LIZIZ.getValue()).storeBoolean("last_overlay_permission", DesktopFloatIconHelper.LIZIZ());
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                if (DesktopFloatIconHelper.LIZIZ()) {
                    str2 = "off2on";
                } else {
                    str2 = "on2off";
                }
                eventMapBuilderNewBuilder2.appendParam("status", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("float_window_permission_change", eventMapBuilderNewBuilder2.builder(), "com.bytedance.android.ug.expore.lowmau.icon.DesktopFloatIconHelper", "com.bytedance.android.ug.expore.lowmau.icon.DesktopFloatIconHelper", "permissionStatus", "()V", "0");
            }
        }
        if (C19591011e5.LIZLLL(AppContextManager.INSTANCE.getApplicationContext()) && !TeenModeServiceProxy.INSTANCE.isTeenModeON()) {
            return true;
        }
        return false;
    }
}
