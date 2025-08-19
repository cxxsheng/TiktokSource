package com.bytedance.android.livesdk.mergecomponents.context;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.locallife.LiveLocalLifeDataViewModel;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.arch.IInjectBusinessContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveLocalLifeInjectContext implements IInjectBusinessContext {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(322));

    @Override // com.bytedance.android.livesdkapi.feed.arch.IInjectBusinessContext
    public final void injectPreviewBusinessDataCenter(DataCenter dataCenter, Room room) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IInjectBusinessContext
    public final void injectPreviewRoomController(DataCenter dataCenter, Room room) {
        IInjectBusinessContext.DefaultImpls.injectPreviewRoomController(this, dataCenter, room);
    }

    @Override // com.bytedance.android.livesdkapi.feed.arch.IInjectBusinessContext
    public final void injectPreviewBusinessRoomContext(Context context, CommonRoomContext commonRoomContext, DataCenter dataCenter) {
        Long lValueOf;
        String ownerUserIdString;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(context, "context");
        if (dataCenter != null && (context instanceof FragmentActivity)) {
            IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) this.LIZ.getValue();
            String strIsLifeCart = null;
            if (iHostLiveLocalLife != null) {
                iHostLiveLocalLife.setLiveActivity((FragmentActivity) context, DataCenterExtensionsKt.LIZ(null, dataCenter), true);
            }
            LiveLocalLifeDataViewModel liveLocalLifeDataViewModel = (LiveLocalLifeDataViewModel) ViewModelProviders.of((FragmentActivity) context).get(LiveLocalLifeDataViewModel.class);
            String uniqueKey = DataCenterExtensionsKt.LIZ(null, dataCenter);
            liveLocalLifeDataViewModel.getClass();
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            Room room = DataCenterExtensionsKt.room(dataCenter);
            ((Map) liveLocalLifeDataViewModel.f.getValue()).put(uniqueKey, room);
            liveLocalLifeDataViewModel.d = room;
            Bundle bundle = new Bundle();
            Room room2 = liveLocalLifeDataViewModel.d;
            if (room2 != null) {
                lValueOf = Long.valueOf(room2.getRoomId());
            } else {
                lValueOf = null;
            }
            bundle.putString("room_id", String.valueOf(lValueOf));
            Room room3 = liveLocalLifeDataViewModel.d;
            if (room3 != null) {
                ownerUserIdString = room3.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            bundle.putString("anchor_id", String.valueOf(ownerUserIdString));
            Boolean bool = Boolean.TRUE;
            bundle.putBoolean("is_portrait", Intrinsics.areEqual(dataCenter.get("data_is_portrait", (String) bool), bool));
            Room room4 = liveLocalLifeDataViewModel.d;
            if (room4 != null) {
                strIsLifeCart = room4.isLifeCart();
            }
            bundle.putString("is_life", strIsLifeCart);
            Boolean bool2 = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
            if (bool2 != null) {
                zBooleanValue = bool2.booleanValue();
            } else {
                zBooleanValue = false;
            }
            bundle.putBoolean("is_anchor", zBooleanValue);
            BaseBundle baseBundle = (BaseBundle) dataCenter.get("data_preview_outer_merge_data", (String) new Bundle());
            bundle.putString("enter_method", baseBundle.getString("enter_method"));
            bundle.putString("action_type", baseBundle.getString("action_type"));
            bundle.putString("video_id", baseBundle.getString("video_id"));
            bundle.putString("request_id", baseBundle.getString("request_id"));
            bundle.putString("enter_from_merge", baseBundle.getString("enter_from_merge"));
            ((Map) liveLocalLifeDataViewModel.b.getValue()).put(uniqueKey, bundle);
        }
    }
}
