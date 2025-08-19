package com.ss.android.ugc.aweme.backflow.invitefriends;

import X.C1350610l8q;
import X.C1350790l98;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.widget.Button;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class InviteFeedShareResponseDialog extends BaseInviteFriendsResponseDialog {
    public static final C1350790l98 Companion = new Object() { // from class: X.0l98
    };
    public final C1350610l8q mParams;
    public final Handler mainHandler;

    @Override // com.ss.android.ugc.aweme.backflow.invitefriends.BaseInviteFriendsResponseDialog
    public boolean enableEnterProfilePageByAvatar() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.backflow.invitefriends.BaseInviteFriendsResponseDialog
    public int getResId() {
        return R.layout.__res_0x7f0d336f;
    }

    @Override // com.ss.android.ugc.aweme.backflow.invitefriends.BaseInviteFriendsResponseDialog
    public void setDescText() {
        int i;
        DmtTextView mDescTv = getMDescTv();
        if (mDescTv != null) {
            mDescTv.setText(R.string.__res_0x7f1180c9);
        }
        Button mConfirmButton = getMConfirmButton();
        if (mConfirmButton != null) {
            if (isFollowed()) {
                i = R.string.__res_0x7f1180c7;
            } else {
                i = R.string.__res_0x7f1180c8;
            }
            mConfirmButton.setText(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.backflow.invitefriends.BaseInviteFriendsResponseDialog
    public void onConfirmButtonClick() {
        final String schema;
        final String shareUserId;
        Schema schema2 = this.mParams.LIZ;
        if (schema2 != null && (schema = schema2.getSchema()) != null) {
            Schema schema3 = this.mParams.LIZ;
            if (schema3 != null) {
                shareUserId = schema3.getShareUserId();
            } else {
                shareUserId = null;
            }
            final Uri uri = Uri.parse(schema);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_inflow_popup_click", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("invite_type", "token"), TuplesKt.to("room_id", uri.getQueryParameter("room_id")), TuplesKt.to("from_user_id", shareUserId)), "com.ss.android.ugc.aweme.backflow.invitefriends.InviteFeedShareResponseDialog", "com.ss.android.ugc.aweme.backflow.invitefriends.InviteFeedShareResponseDialog", "onConfirmButtonClick", "()V", "0");
            dismiss();
            this.mainHandler.post(new Runnable() { // from class: X.0l96
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String string;
                    Context context = this.a.getContext();
                    if (this.a.isFollowed()) {
                        string = schema;
                    } else {
                        string = uri.buildUpon().appendQueryParameter("invitor_uid", shareUserId).build().toString();
                        Intrinsics.checkNotNull(string);
                    }
                    SmartRouter.buildRoute(context, string).open();
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InviteFeedShareResponseDialog(Context context, C1350610l8q mParams, boolean z) {
        super(context, mParams, z, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mParams, "mParams");
        this.mParams = mParams;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InviteFeedShareResponseDialog_<init>_mainHandler");
        this.mainHandler = transmitHandler;
    }
}
