package com.bytedance.android.livesdk.uiconfig;

import X.C1634230sWI;
import X.C1713006gX;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livehostapi.business.depend.share.ConversationCoreInfo;
import com.bytedance.android.livesdk.pluggableinterface.IShareGuideService;
import com.bytedance.android.livesdk.record.admin.AdminRecordApiService;
import com.bytedance.android.livesdk.share.AutoRecordNoticeDialog;
import com.bytedance.android.livesdk.share.FansGroupDialog;
import com.bytedance.android.livesdk.share.ShareGuideWidget;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ShareGuideService implements IShareGuideService {
    public List<? extends ConversationCoreInfo> LIZ;
    public int LIZIZ;

    @Override // com.bytedance.android.livesdk.pluggableinterface.IShareGuideService
    public final List<ConversationCoreInfo> returnSortedFansGroup() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdk.pluggableinterface.IShareGuideService
    public final boolean canShowGuide() {
        if (this.LIZIZ <= 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.pluggableinterface.IShareGuideService
    public final LiveWidget getShareGuideWidget() {
        return new ShareGuideWidget();
    }

    @Override // com.bytedance.android.livesdk.pluggableinterface.IShareGuideService
    public final Dialog getAutoRecordNoticeDialog(Context context) {
        if (context == null) {
            return null;
        }
        AutoRecordNoticeDialog autoRecordNoticeDialog = new AutoRecordNoticeDialog(context);
        autoRecordNoticeDialog.setCancelable(true);
        autoRecordNoticeDialog.setCanceledOnTouchOutside(false);
        return autoRecordNoticeDialog;
    }

    @Override // com.bytedance.android.livesdk.pluggableinterface.IShareGuideService
    public final void markShow(boolean z) {
        if (z) {
            this.LIZIZ++;
            return;
        }
        int i = this.LIZIZ - 1;
        this.LIZIZ = i;
        if (i >= 0) {
            return;
        }
        this.LIZIZ = 0;
    }

    @Override // com.bytedance.android.livesdk.pluggableinterface.IShareGuideService
    public final Dialog getFansGroupDialog(Context context, String videoPath, String text) {
        IShareGuideService iShareGuideService;
        List<ConversationCoreInfo> listReturnSortedFansGroup;
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(text, "text");
        if (context == null || (iShareGuideService = (IShareGuideService) C1713006gX.LIZLLL().LIZIZ().LIZ(IShareGuideService.class)) == null || (listReturnSortedFansGroup = iShareGuideService.returnSortedFansGroup()) == null || listReturnSortedFansGroup.isEmpty()) {
            return null;
        }
        FansGroupDialog fansGroupDialog = new FansGroupDialog(context, listReturnSortedFansGroup, videoPath, text);
        fansGroupDialog.setCancelable(true);
        fansGroupDialog.setCanceledOnTouchOutside(true);
        return fansGroupDialog;
    }

    @Override // com.bytedance.android.livesdk.pluggableinterface.IShareGuideService
    public final void fetchSortedFansGroupFromServer(String anchorId, long j, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        if (lifecycleOwner == null) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("anchor_id", anchorId);
        map.put("room_id", String.valueOf(j));
        C1713006gX.LIZLLL().getClass();
        ((InterfaceC918970Zue) ((AdminRecordApiService) LiveClient.get().getService(AdminRecordApiService.class)).getAllSortedFansGroup(map).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).as(C1634230sWI.LJFF(lifecycleOwner))).LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 852), 551), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(515), 551));
    }

    @Override // com.bytedance.android.livesdk.pluggableinterface.IShareGuideService
    public final void notifyEffect(String anchorId, long j, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        if (lifecycleOwner == null) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("anchor_id", anchorId);
        map.put("room_id", String.valueOf(j));
        map.put("type", ProfileManager.VERSION);
        C1713006gX.LIZLLL().getClass();
        ((InterfaceC918970Zue) ((AdminRecordApiService) LiveClient.get().getService(AdminRecordApiService.class)).notifyEffect(map).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).as(C1634230sWI.LJFF(lifecycleOwner))).LIZJ(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(516), 551), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(517), 551));
    }
}
