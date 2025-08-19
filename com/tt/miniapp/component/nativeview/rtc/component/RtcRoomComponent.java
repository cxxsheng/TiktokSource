package com.tt.miniapp.component.nativeview.rtc.component;

import android.content.Context;
import android.view.View;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.rtc.model.RtcRoomModel;
import com.tt.miniapp.component.nativeview.rtc.model.RtcRoomModelBuilder;
import com.tt.miniapp.component.nativeview.rtc.view.EmbedRtcRoom;
import com.tt.miniapp.component.nativeview.rtc.view.RtcRoom;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class RtcRoomComponent extends BaseAppComponent {
    public EmbedRtcRoom rtcRoom;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RtcRoomComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(WebEventCallback webEventCallback) {
        super.onDestroy(webEventCallback);
        EmbedRtcRoom embedRtcRoom = this.rtcRoom;
        if (embedRtcRoom != null) {
            embedRtcRoom.removeView();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        EmbedRtcRoom embedRtcRoom = this.rtcRoom;
        if (embedRtcRoom != null) {
            RtcRoomModel rtcRoomModelData = new RtcRoomModelBuilder(updateProperties.asJsonObj()).data();
            Intrinsics.checkNotNullExpressionValue(rtcRoomModelData, "RtcRoomModelBuilder(upda…rties.asJsonObj()).data()");
            RtcRoom.updateView$default(embedRtcRoom, rtcRoomModelData, false, 2, null);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public View onCreateView(Context context, AbsoluteLayout container, ParamsProvider properties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        RtcRoomModel rtcRoomModel = new RtcRoomModelBuilder(properties.asJsonObj()).data();
        EmbedRtcRoom embedRtcRoom = new EmbedRtcRoom(container, this);
        this.rtcRoom = embedRtcRoom;
        Intrinsics.checkNotNull(embedRtcRoom);
        Intrinsics.checkNotNullExpressionValue(rtcRoomModel, "rtcRoomModel");
        embedRtcRoom.addView(rtcRoomModel);
        EmbedRtcRoom embedRtcRoom2 = this.rtcRoom;
        Intrinsics.checkNotNull(embedRtcRoom2);
        return embedRtcRoom2;
    }
}
