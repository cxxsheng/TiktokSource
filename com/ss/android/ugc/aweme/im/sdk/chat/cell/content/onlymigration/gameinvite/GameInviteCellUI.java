package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.gameinvite;

import X.C05I4;
import X.C0MFH;
import X.C0MMB;
import X.C0MZ8;
import X.C1746200vQt;
import X.C1B0S;
import X.C2234501CQz;
import X.C555440Ljf;
import X.C575670MbC;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.gameinvite.GameInviteCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.gameinvite.GameInviteState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.game.IMGameViewModel;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GameInviteCellUI extends AbsCellUI<GameInviteState> {
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public IMGameViewModel gameViewModel;
    public RemoteImageView rivCover;
    public TextView tvStatus;
    public TextView tvTitle;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    private final void updateContentBg(Message message) {
        getMMyView().setBackgroundResource(MessageCellStyleHelper.LIZ(message.isSelf()).LJIIJ);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._2bw_res_0x7f0ab855);
        this.tvStatus = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._2bs_res_0x7f0ab851);
        this.rivCover = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.v_y_res_0x7f0a921c);
        if (getItemView().getContext() instanceof FragmentActivity) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.gameViewModel = C0MMB.LIZ((FragmentActivity) context);
        }
        this.alphaAnimTouchHandle.LJIIJ(getMMyView());
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0MbA
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                IMGameInviteContent content;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                GameInviteState mState = this.a.getMState();
                if (mState != null && (content = mState.getContent()) != null) {
                    GameInviteCellUI gameInviteCellUI = this.a;
                    if (content.getScheme() != null) {
                        MiniAppServiceProxy.inst().getService().openMiniApp(gameInviteCellUI.getItemView().getContext(), content.getScheme(), (ExtraParams) null);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_game");
                        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "024001");
                        eventMapBuilderNewBuilder.appendParam("mp_id", content.getGameId());
                        eventMapBuilderNewBuilder.appendParam("location", "chat_game_card");
                        eventMapBuilderNewBuilder.appendParam("launch_from", "chat");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.gameinvite.GameInviteCellUI", "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.gameinvite.GameInviteCellUI$onViewCreated$1", "onContentViewClick", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/im/sdk/chat/SessionInfo;)V", "0");
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d195c, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((GameInviteState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(GameInviteState state, int i, List<? extends Object> payloads) {
        C1746200vQt c1746200vQt;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message message = state.getMessage();
        if (message == null) {
            return;
        }
        updateContentBg(message);
        IMGameInviteContent content = state.getContent();
        if (content == null) {
            return;
        }
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(content.getTitle());
        }
        TextView textView2 = this.tvStatus;
        if (textView2 != null) {
            textView2.setText(C575670MbC.LIZ(content.getStatus()));
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView2.setTextColor(C575670MbC.LIZIZ(content.getStatus(), context));
        }
        List<C1746200vQt> preloadPicRealData = state.getPreloadPicRealData();
        if (preloadPicRealData != null) {
            c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) preloadPicRealData);
        } else {
            c1746200vQt = null;
        }
        if (c1746200vQt != null) {
            ImFrescoHelper.LJIIIZ(c1746200vQt, this.rivCover, null, ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_ic_img_signin_defaultavatar), null, false);
        } else if (!TextUtils.isEmpty(content.getCoverImg())) {
            C555440Ljf c555440Ljf = new C555440Ljf(this.rivCover);
            String coverImg = content.getCoverImg();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = coverImg;
            frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf.LIZ("cause_GameInviteViewHolder");
            Drawable drawable = ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_ic_img_signin_defaultavatar);
            FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
            frescoLoadParams2.LJJIIZ = drawable;
            ImFrescoHelper.loadFresco(frescoLoadParams2);
        }
        if (content.needUpdateStatus()) {
            C1B0S c1b0s = C1B0S.LIZ;
            String conversationId = message.getConversationId();
            String uuid = message.getUuid();
            String gameId = content.getGameId();
            String roomInfo = content.getRoomInfo();
            c1b0s.getClass();
            C1B0S.LIZIZ(conversationId, uuid, gameId, roomInfo);
        }
        IMGameViewModel iMGameViewModel = this.gameViewModel;
        if (iMGameViewModel != null) {
            iMGameViewModel.Yk1(content.getGameId(), content.getRoomInfo());
        }
    }
}
