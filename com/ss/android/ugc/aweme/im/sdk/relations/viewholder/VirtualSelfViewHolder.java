package com.ss.android.ugc.aweme.im.sdk.relations.viewholder;

import X.C0B7U;
import X.C0XNL;
import X.C1736950vBy;
import X.C1848000y55;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1849950y8E;
import X.C1850040y8N;
import X.C1850330y8q;
import X.C1850840y9f;
import X.C1851190yAE;
import X.C1851580yAr;
import X.C1853590yE6;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C568800MCl;
import X.C579310Mh4;
import X.InterfaceC1740150vH8;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.relations.OnlineListLongPressPopupWindow;
import com.ss.android.ugc.aweme.im.sdk.relations.TopOnlineUserListController;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.service.model.TopRecommendUserModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class VirtualSelfViewHolder extends C1850330y8q {
    public static final /* synthetic */ int P = 0;

    /* renamed from: O, reason: collision with root package name */
    public DmtDialog f10843O;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void D2(Integer num) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final View.OnLongClickListener x2() {
        return new View.OnLongClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.viewholder.VirtualSelfViewHolder$obtainLongClickListener$1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, VirtualSelfViewHolder$obtainLongClickListener$1.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(VirtualSelfViewHolder$obtainLongClickListener$1 virtualSelfViewHolder$obtainLongClickListener$1, View view) {
                int i;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(virtualSelfViewHolder$obtainLongClickListener$1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.vie.VirtualSelfViewHolder$obtainLongClickListener$1", "com_ss_android_ugc_aweme_im_sdk_relations_viewholder_VirtualSelfViewHolder$obtainLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                virtualSelfViewHolder$obtainLongClickListener$1.getClass();
                if (view.getContext() instanceof Activity) {
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    RecommendFriendsInfo recommendFriendsInfo = virtualSelfViewHolder$obtainLongClickListener$1.a.f10837t;
                    Intrinsics.checkNotNull(recommendFriendsInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo");
                    if (C1865790yXm.LJIILJJIL()) {
                        i = R.drawable.im_ic_close_friends_action_close_night;
                    } else {
                        i = R.drawable.im_ic_close_friends_action_close;
                    }
                    String string = view.getContext().getString(R.string.__res_0x7f114ce0);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    OnlineListLongPressPopupWindow onlineListLongPressPopupWindow = new OnlineListLongPressPopupWindow(context, CollectionsKt__CollectionsJVMKt.listOf(new C1853590yE6(recommendFriendsInfo, i, string, new ALambdaS509S0200000_36(virtualSelfViewHolder$obtainLongClickListener$1.a, view, 71))));
                    final VirtualSelfViewHolder virtualSelfViewHolder = virtualSelfViewHolder$obtainLongClickListener$1.a;
                    onlineListLongPressPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0y83
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            virtualSelfViewHolder.getClass();
                        }
                    });
                    onlineListLongPressPopupWindow.LIZLLL(view);
                    virtualSelfViewHolder.getClass();
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder, X.C1850630y9K
    public final void n() {
        super.n();
        String strLIZ = C1851580yAr.LIZ(this.f10837t);
        int adapterPosition = getAdapterPosition();
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLIZ = ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        C1848800y6N.LJJZZI(adapterPosition, "business", "avatar", strLIZ, C1736950vBy.LJIIIZ(activityLIZ));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final boolean k2() {
        String strLJIIL;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getProfile().LIZ()) {
            boolean z = C1848000y55.LIZ;
            if (C1848000y55.LIZ) {
                RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
                if (recommendFriendsInfo != null) {
                    strLJIIL = recommendFriendsInfo.LJIIL();
                } else {
                    strLJIIL = null;
                }
                if (Intrinsics.areEqual(strLJIIL, C568800MCl.LIZJ())) {
                    if (platformAbility.getProfile().LJJIJIIJIL()) {
                        RemoteImageView remoteImageView = this.o;
                        if (remoteImageView != null) {
                            remoteImageView.setVisibility(0);
                        }
                        AvatarImageView avatarImageView = this.d;
                        if (avatarImageView != null) {
                            avatarImageView.setVisibility(8);
                        }
                        RemoteImageView remoteImageView2 = this.o;
                        if (remoteImageView2 != null) {
                            remoteImageView2.setImageResource(R.drawable.im_legacy_profile_loading);
                            return true;
                        }
                        return true;
                    }
                    return super.k2();
                }
            }
        }
        return false;
    }

    @Override // X.C1850330y8q, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void u2() {
        String str;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        int i = 0;
        c1849320y7D.LJIL(0, "online_dot");
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        String str2 = "";
        if (recommendFriendsInfo == null || (str = recommendFriendsInfo.v) == null) {
            str = "";
        }
        c1849320y7D.LJJIFFI("request_id", str);
        RemoteImageView remoteImageView = this.o;
        if (remoteImageView != null && remoteImageView.getVisibility() == 0) {
            i = 1;
        }
        c1849320y7D.LJIL(i, "has_avatar");
        c1849320y7D.LJIL(G2(), "has_emotion");
        c1849320y7D.LJIL(getAdapterPosition() + 1, "index");
        c1849320y7D.LJJIFFI("click_type", "cell");
        String str3 = this.s;
        if (str3 != null) {
            str2 = str3;
        }
        c1849320y7D.LJJIFFI("to_user_id", str2);
        c1849320y7D.LJJIFFI("type", "business");
        c1849320y7D.LJJIFFI("awe_type", "avatar");
        c1849320y7D.LJJIFFI("content_type", C1851580yAr.LIZ(this.f10837t));
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
        C1866710yZG.LJFF("online_board_cell_click", c1849320y7D.builder());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVirtualAvatarEdit(C1851190yAE event) {
        Intrinsics.checkNotNullParameter(event, "event");
        k2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    @Override // X.C1850270y8k, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void z2(View v) {
        TopRecommendUserModel topRecommendUserModel;
        ?? EmptyList;
        List<RecommendFriendsInfo> friends;
        Intrinsics.checkNotNullParameter(v, "v");
        boolean z = C1848000y55.LIZ;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        if (recommendFriendsInfo != null) {
            topRecommendUserModel = recommendFriendsInfo.LJJIL();
        } else {
            topRecommendUserModel = null;
        }
        RecommendUserResponse recommendUserResponse = TopOnlineUserListController.c;
        if (recommendUserResponse != null && (friends = recommendUserResponse.getFriends()) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(friends, 10));
            Iterator it = friends.iterator();
            while (it.hasNext()) {
                EmptyList.add(((RecommendFriendsInfo) it.next()).LJJIL());
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(EmptyList);
        InterfaceC1740150vH8 interaction = PlatformAbility.LIZIZ.getInteraction();
        if (topRecommendUserModel == null) {
            topRecommendUserModel = new TopRecommendUserModel(null, null, "", null, false, false, null, null, null);
        }
        interaction.LIZIZ(context, arrayList, topRecommendUserModel, "online_board_personal_avatar");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VirtualSelfViewHolder(View itemView, C0B7U callback) {
        super(itemView, callback);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void j2(RecommendFriendsInfo info, int i) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (UserActiveStatusManager.LJIJJ()) {
            ImageView imageView = this.g;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        } else {
            ImageView imageView2 = this.g;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        C1849950y8E<?> c1849950y8ELIZ = C1850040y8N.LIZ(info, Integer.valueOf(i), this.y);
        if (c1849950y8ELIZ != null) {
            c1849950y8ELIZ.LIZ(this.L);
            RemoteImageView remoteImageView = this.L.LIZ.f10836m;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(8);
            }
        } else {
            c1849950y8ELIZ = null;
        }
        this.y = c1849950y8ELIZ;
    }
}
