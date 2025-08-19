package com.ss.android.ugc.aweme.im.sdk.relations.viewholder;

import X.C0XNL;
import X.C16ET;
import X.C1726060uuP;
import X.C1736950vBy;
import X.C1754050vdY;
import X.C1848800y6N;
import X.C1849860y85;
import X.C1851580yAr;
import X.C1853590yE6;
import X.C1865790yXm;
import X.C579310Mh4;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSkylightSubtitleSettings;
import com.ss.android.ugc.aweme.im.sdk.relations.OnlineListLongPressPopupWindow;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.ShareFeed;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ShareFeedViewHolder extends BaseUserViewHolder {
    public static final /* synthetic */ int H = 0;
    public final ImageView F;
    public final String G;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final String o2(Boolean bool) {
        return "co_play_watch";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final String t2() {
        return this.G;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final View.OnLongClickListener x2() {
        return new View.OnLongClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.viewholder.ShareFeedViewHolder$obtainLongClickListener$1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ShareFeedViewHolder$obtainLongClickListener$1.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ShareFeedViewHolder$obtainLongClickListener$1 shareFeedViewHolder$obtainLongClickListener$1, View view) {
                int i;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(shareFeedViewHolder$obtainLongClickListener$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.vie.ShareFeedViewHolder$obtainLongClickListener$1", "com_ss_android_ugc_aweme_im_sdk_relations_viewholder_ShareFeedViewHolder$obtainLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                shareFeedViewHolder$obtainLongClickListener$1.getClass();
                if (view.getContext() instanceof Activity) {
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    RecommendFriendsInfo recommendFriendsInfo = shareFeedViewHolder$obtainLongClickListener$1.a.f10837t;
                    Intrinsics.checkNotNull(recommendFriendsInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo");
                    if (C1865790yXm.LJIILJJIL()) {
                        i = R.drawable.im_ic_close_friends_action_close_night;
                    } else {
                        i = R.drawable.im_ic_close_friends_action_close;
                    }
                    String string = view.getContext().getString(R.string.__res_0x7f113d28);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    OnlineListLongPressPopupWindow onlineListLongPressPopupWindow = new OnlineListLongPressPopupWindow(context, CollectionsKt__CollectionsJVMKt.listOf(new C1853590yE6(recommendFriendsInfo, i, string, new ALambdaS920S0100000_36(shareFeedViewHolder$obtainLongClickListener$1.a, 405))));
                    final ShareFeedViewHolder shareFeedViewHolder = shareFeedViewHolder$obtainLongClickListener$1.a;
                    onlineListLongPressPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0y84
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            shareFeedViewHolder.getClass();
                        }
                    });
                    onlineListLongPressPopupWindow.LIZLLL(view);
                    shareFeedViewHolder.getClass();
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final String s2() {
        String strLIZ = ImSkylightSubtitleSettings.LIZ("share_feed");
        if (strLIZ == null) {
            return "一起看";
        }
        return strLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareFeedViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.G = "distribution_together";
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nlg);
        this.F = imageView;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.im_bg_im_online_list_cell_red_dot_large);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void D2(Integer num) {
        Pair<Boolean, String> pair;
        String strLJIIL;
        if (!l2(this.f10837t)) {
            ImageView imageView = this.g;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
            if (recommendFriendsInfo != null) {
                j2(recommendFriendsInfo, getAdapterPosition());
                return;
            }
            return;
        }
        RecommendFriendsInfo recommendFriendsInfo2 = this.f10837t;
        Intrinsics.checkNotNull(recommendFriendsInfo2);
        Pair<Boolean, String> pairM2 = m2(recommendFriendsInfo2);
        HashMap<String, Pair<Boolean, String>> map = BaseUserViewHolder.E;
        if (map != null) {
            RecommendFriendsInfo recommendFriendsInfo3 = this.f10837t;
            if (recommendFriendsInfo3 == null || (strLJIIL = recommendFriendsInfo3.LJIIL()) == null) {
                strLJIIL = "";
            }
            pair = map.get(strLJIIL);
        } else {
            pair = null;
        }
        w2(pairM2, pair, num);
        ImageView imageView2 = this.F;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        RecommendFriendsInfo recommendFriendsInfo4 = this.f10837t;
        if (recommendFriendsInfo4 != null) {
            j2(recommendFriendsInfo4, getAdapterPosition());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void z2(View v) {
        String strLJIIL;
        String strLJIIL2;
        String strLIZ;
        ShareFeed shareFeedLJIILIIL;
        ShareFeed shareFeedLJIILIIL2;
        Intrinsics.checkNotNullParameter(v, "v");
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        String strLIZIZ = null;
        if (recommendFriendsInfo != null) {
            strLJIIL = recommendFriendsInfo.LJIIL();
        } else {
            strLJIIL = null;
        }
        EventBusWrapper.post(new C1849860y85(strLJIIL));
        RecommendFriendsInfo recommendFriendsInfo2 = this.f10837t;
        if (recommendFriendsInfo2 != null) {
            strLJIIL2 = recommendFriendsInfo2.LJIIL();
        } else {
            strLJIIL2 = null;
        }
        RecommendFriendsInfo recommendFriendsInfo3 = this.f10837t;
        if (recommendFriendsInfo3 != null && (shareFeedLJIILIIL2 = recommendFriendsInfo3.LJIILIIL()) != null) {
            strLIZ = shareFeedLJIILIIL2.LIZ();
        } else {
            strLIZ = null;
        }
        if (strLJIIL2 != null && strLIZ != null) {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            c1754050vdYLJ.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJIIL2);
            sb.append("key_pre_share_feed_room_id");
            c1754050vdYLJ.LIZ.storeString(StringBuilderCache.release(sb), strLIZ);
        }
        RecommendFriendsInfo recommendFriendsInfo4 = this.f10837t;
        if (recommendFriendsInfo4 != null && (shareFeedLJIILIIL = recommendFriendsInfo4.LJIILIIL()) != null) {
            strLIZIZ = shareFeedLJIILIIL.LIZIZ();
        }
        C16ET c16etLIZ = C1726060uuP.LIZ(strLIZIZ, "top_window");
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void v2(int i, String text, String str, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        String strLIZ = C1851580yAr.LIZ(this.f10837t);
        int adapterPosition = getAdapterPosition();
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLIZ = ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        C1848800y6N.LJJZZI(adapterPosition, "friend", "co_play_watch", strLIZ, C1736950vBy.LJIIIZ(activityLIZ));
    }
}
