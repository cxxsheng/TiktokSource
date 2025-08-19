package com.ss.android.ugc.aweme.feed.ui.masklayer2.action;

import X.C07L9;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes16.dex */
public final class LiveWatchLaterAction extends OptionAction {
    public final ActionsManager h;
    public int i;
    public final int j;
    public final int k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f10112m;
    public ImageView n;

    public final Map<String, String> LJ() {
        Room roomLIZ;
        String requestId;
        String idStr;
        String ownerUserIdString;
        Aweme aweme = this.h.b;
        if (aweme != null) {
            roomLIZ = AwemeUtilsKt.LIZ(aweme);
        } else {
            roomLIZ = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", "click");
        linkedHashMap.put("enter_from_merge", this.h.c);
        linkedHashMap.put("enter_method", "live_cell");
        linkedHashMap.put("event_page", "live");
        Aweme aweme2 = this.h.b;
        String str = "";
        if (aweme2 == null || (requestId = aweme2.getRequestId()) == null) {
            requestId = "";
        }
        linkedHashMap.put("request_id", requestId);
        if (roomLIZ == null || (idStr = roomLIZ.getIdStr()) == null) {
            idStr = "";
        }
        linkedHashMap.put("room_id", idStr);
        if (roomLIZ == null || (ownerUserIdString = roomLIZ.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        linkedHashMap.put("anchor_id", ownerUserIdString);
        linkedHashMap.put("from_panel", "long_press_panel");
        int i = this.i;
        if (i == this.j) {
            str = "watch_later";
        } else if (i == this.k) {
            str = "cancel_watch_later";
        }
        linkedHashMap.put("icon_status", str);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_watch_later_icon_click", LJ(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.LiveWatchLaterAction", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.LiveWatchLaterAction", "logItemClick", "()V", "0");
        LIZ(v);
    }

    public final void LJFF(C07L9 c07l9) {
        List<String> list;
        TextView textView = this.f10112m;
        if (textView != null) {
            textView.setText(c07l9.getDisplayText());
        }
        ImageModel icon = c07l9.getIcon();
        if (icon != null) {
            list = icon.mUrls;
        } else {
            list = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
        lightenImageRequestBuilderLoad.intoImageView(this.n);
        lightenImageRequestBuilderLoad.display();
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        Room roomLIZ;
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.f10112m == null) {
            this.f10112m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(v, R.id.desc);
        }
        if (this.n == null) {
            this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(v, R.id.icon);
        }
        Aweme aweme = this.h.b;
        if (aweme != null) {
            roomLIZ = AwemeUtilsKt.LIZ(aweme);
        } else {
            roomLIZ = null;
        }
        int i = this.i;
        int i2 = this.j;
        long roomId = 0;
        if (i == i2) {
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
            if (iLiveService != null) {
                if (roomLIZ != null) {
                    roomId = roomLIZ.getRoomId();
                }
                iLiveService.requestLiveAddWatchLater(roomId, "preview", (CompositeDisposable) this.g.getValue(), this.l, new ALambdaS906S0100000_22(this, 369));
                return;
            }
            return;
        }
        if (i != this.k) {
            return;
        }
        this.i = i2;
        ServiceManager serviceManager2 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
        ILiveService iLiveService2 = (ILiveService) ServiceManagerExt.getOrNull(serviceManager2, Reflection.getOrCreateKotlinClass(ILiveService.class));
        if (iLiveService2 == null) {
            return;
        }
        if (roomLIZ != null) {
            roomId = roomLIZ.getRoomId();
        }
        iLiveService2.requestLiveCancelWatchLater(roomId, "preview", (CompositeDisposable) this.g.getValue(), this.l, new ALambdaS906S0100000_22(this, 370));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveWatchLaterAction(ActionsManager actionsManager, int i) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.h = actionsManager;
        this.i = i;
        this.j = 1;
        this.k = 2;
        this.l = "LiveWatchLaterAction";
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_watch_later_icon_show", LJ(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.LiveWatchLaterAction", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.LiveWatchLaterAction", "logItemShow", "()V", "0");
    }
}
