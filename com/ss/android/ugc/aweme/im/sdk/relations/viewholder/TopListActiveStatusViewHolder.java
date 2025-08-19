package com.ss.android.ugc.aweme.im.sdk.relations.viewholder;

import X.AbstractC1859050yMu;
import X.C0B7U;
import X.C1435805cv;
import X.C1723450uqC;
import X.C1736950vBy;
import X.C1740710vI2;
import X.C1849320y7D;
import X.C1850360y8t;
import X.C1850840y9f;
import X.C1851580yAr;
import X.C1866710yZG;
import X.C504990JkU;
import X.C579310Mh4;
import X.InterfaceC559030LpS;
import Y.ACallableS0S1211000_36;
import Y.AObjectS173S0100000_36;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.ActiveStatusInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Deprecated(message = "重构实验SkylightViewHolder需要同步")
/* loaded from: classes31.dex */
public class TopListActiveStatusViewHolder extends BaseUserViewHolder {
    public static final /* synthetic */ int K = 0;
    public final Lazy F;
    public final SessionListUserActiveViewModel G;
    public final AObjectS173S0100000_36 H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public String f10840J;

    public int G2() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public String t2() {
        return this.f10840J;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder, X.C1850630y9K
    public final void detachView() {
        super.detachView();
        this.G.Zk1().removeObserver(this.H);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder, X.C1850630y9K
    public void n() {
        super.n();
        if (this.itemView.getContext() instanceof FragmentActivity) {
            NextLiveData<Integer> nextLiveDataZk1 = this.G.Zk1();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            nextLiveDataZk1.observe((ComponentActivity) context, this.H);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void A2(IMUser imUser) {
        Intrinsics.checkNotNullParameter(imUser, "imUser");
        H2(imUser.getFollowStatus());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final Pair<Boolean, String> m2(RecommendFriendsInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return super.m2(info);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void C2(AbstractC1859050yMu session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (session.LJIIIIZZ() == null) {
            session.LJJJIL(new HashMap<>());
        }
        HashMap<String, String> mapLJIIIIZZ = session.LJIIIIZZ();
        if (mapLJIIIIZZ != null) {
            mapLJIIIIZZ.put("is_online", String.valueOf(r2()));
            mapLJIIIIZZ.put("enter_from", "message");
            mapLJIIIIZZ.put("enter_chat_enter_from", "message");
        }
    }

    public final void H2(int i) {
        long jLongValue = 0;
        if (i != 2) {
            RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
            if (recommendFriendsInfo != null) {
                recommendFriendsInfo.LJJII(0L);
            }
        } else {
            RecommendFriendsInfo recommendFriendsInfo2 = this.f10837t;
            if (recommendFriendsInfo2 != null) {
                UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                String strLJIIL = recommendFriendsInfo2.LJIIL();
                if (strLJIIL == null) {
                    strLJIIL = "";
                }
                Long lLJIIJ = UserActiveStatusManager.LJIIJ(strLJIIL);
                if (lLJIIJ != null) {
                    jLongValue = lLJIIJ.longValue();
                }
                recommendFriendsInfo2.LJJII(jLongValue);
            }
        }
        F2(1);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public String o2(Boolean bool) {
        if (this.f10837t == null || !((Boolean) LazyKt__LazyJVMKt.lazy(new ALambdaS561S0200000_36(bool, this, 145)).getValue()).booleanValue()) {
            return "recommend";
        }
        return "online";
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onForbidUpdateStatusView(C1850360y8t forbidUpdateActiveStatusEvent) {
        String strLJIIL;
        Intrinsics.checkNotNullParameter(forbidUpdateActiveStatusEvent, "forbidUpdateActiveStatusEvent");
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("this is ");
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        if (recommendFriendsInfo != null) {
            strLJIIL = recommendFriendsInfo.LJIIL();
        } else {
            strLJIIL = null;
        }
        sb.append(strLJIIL);
        sb.append(", and receive ");
        sb.append(forbidUpdateActiveStatusEvent);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public void F2(Integer num) {
        String strLJIIL;
        if (!l2(this.f10837t)) {
            RemoteImageView remoteImageView = this.i;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(8);
                return;
            }
            return;
        }
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        Intrinsics.checkNotNull(recommendFriendsInfo);
        Pair<Boolean, String> pairM2 = m2(recommendFriendsInfo);
        AppCompatTextView appCompatTextView = this.k;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(8);
        }
        Object value = this.F.getValue();
        RecommendFriendsInfo recommendFriendsInfo2 = this.f10837t;
        if (recommendFriendsInfo2 != null) {
            strLJIIL = recommendFriendsInfo2.LJIIL();
        } else {
            strLJIIL = null;
        }
        if (Intrinsics.areEqual(value, strLJIIL)) {
            RemoteImageView remoteImageView2 = this.i;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(8);
                return;
            }
            return;
        }
        if (!pairM2.getFirst().booleanValue() && Intrinsics.areEqual("active_on", t2())) {
            RemoteImageView remoteImageView3 = this.i;
            if (remoteImageView3 == null) {
                return;
            }
            remoteImageView3.setVisibility(8);
            return;
        }
        super.F2(num);
    }

    @Subscribe
    public final void onFollowSuccess(FollowStatus event) {
        String strLJIIL;
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.isEmpty(this.s) || !TextUtils.equals(this.s, event.getUserId())) {
            RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
            String strLJIIL2 = null;
            if (recommendFriendsInfo != null) {
                strLJIIL = recommendFriendsInfo.LJIIL();
            } else {
                strLJIIL = null;
            }
            if (!TextUtils.isEmpty(strLJIIL)) {
                RecommendFriendsInfo recommendFriendsInfo2 = this.f10837t;
                if (recommendFriendsInfo2 != null) {
                    strLJIIL2 = recommendFriendsInfo2.LJIIL();
                }
                if (!TextUtils.equals(strLJIIL2, event.getSecUserId())) {
                    return;
                }
            } else {
                return;
            }
        }
        H2(event.getFollowStatus());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public void D2(Integer num) {
        String strLJIIL;
        if (!l2(this.f10837t)) {
            ImageView imageView = this.g;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        Intrinsics.checkNotNull(recommendFriendsInfo);
        Pair<Boolean, String> pairM2 = m2(recommendFriendsInfo);
        AppCompatTextView appCompatTextView = this.k;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(8);
        }
        Object value = this.F.getValue();
        RecommendFriendsInfo recommendFriendsInfo2 = this.f10837t;
        if (recommendFriendsInfo2 != null) {
            strLJIIL = recommendFriendsInfo2.LJIIL();
        } else {
            strLJIIL = null;
        }
        if (Intrinsics.areEqual(value, strLJIIL)) {
            ImageView imageView2 = this.g;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        } else if (pairM2.getFirst().booleanValue()) {
            ImageView imageView3 = this.g;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
        } else if (!TextUtils.isEmpty(pairM2.getSecond()) && ((Boolean) this.I.getValue()).booleanValue()) {
            ImageView imageView4 = this.g;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
        } else {
            ImageView imageView5 = this.g;
            if (imageView5 != null) {
                imageView5.setVisibility(8);
            }
        }
        RecommendFriendsInfo recommendFriendsInfo3 = this.f10837t;
        if (recommendFriendsInfo3 != null) {
            j2(recommendFriendsInfo3, getAdapterPosition());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopListActiveStatusViewHolder(View itemView, C0B7U c0b7u) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(680));
        this.I = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(672));
        this.f10840J = "active_on";
        this.v = c0b7u;
        Context context = itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.G = C504990JkU.LIZ((FragmentActivity) context);
        this.H = new AObjectS173S0100000_36(this, 59);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void i2(BaseInfo baseInfo, int i) {
        CharSequence text;
        RemoteImageView remoteImageView;
        int iLJIJI;
        HashMap<String, Pair<Boolean, String>> map;
        boolean z;
        super.i2(baseInfo, i);
        if (!(baseInfo instanceof ActiveStatusInfo)) {
            return;
        }
        RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) baseInfo;
        this.f10837t = recommendFriendsInfo;
        Intrinsics.checkNotNull(recommendFriendsInfo);
        if (recommendFriendsInfo.f10812t) {
            return;
        }
        RecommendFriendsInfo recommendFriendsInfo2 = (RecommendFriendsInfo) baseInfo;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(recommendFriendsInfo2.LJII());
        if (conversationLJII == null) {
            C1723450uqC.LIZ().LJIIIIZZ(recommendFriendsInfo2.LJII(), null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        AppCompatTextView appCompatTextView = this.e;
        if (appCompatTextView != null) {
            text = appCompatTextView.getText();
        } else {
            text = null;
        }
        spannableStringBuilder.append(text);
        ImageView imageView = this.g;
        if (((imageView != null && imageView.getVisibility() == 0) || ((remoteImageView = this.i) != null && remoteImageView.getVisibility() == 0)) && conversationLJII != null) {
            if (conversationLJII.isSingleChat()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113aa4));
                sb.append(',');
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
            } else if (conversationLJII != null && conversationLJII.isGroupChat()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113aa5));
                sb2.append(',');
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
            }
        }
        C1435805cv.LIZJ(this.itemView, spannableStringBuilder.toString());
        RecommendFriendsInfo recommendFriendsInfo3 = this.f10837t;
        if (recommendFriendsInfo3 != null && l2(recommendFriendsInfo3)) {
            Pair<Boolean, String> pairM2 = super.m2(recommendFriendsInfo3);
            HashMap<String, Pair<Boolean, String>> map2 = BaseUserViewHolder.E;
            String str = "";
            if (map2 != null) {
                String strLJIIL = recommendFriendsInfo3.LJIIL();
                if (strLJIIL == null) {
                    strLJIIL = "";
                }
                Pair<Boolean, String> pair = map2.get(strLJIIL);
                if (pair != null && pairM2.getFirst().booleanValue() == pair.getFirst().booleanValue() && TextUtils.isEmpty(pair.getSecond()) == TextUtils.isEmpty(pairM2.getSecond())) {
                    return;
                }
            }
            String strLJIIL2 = recommendFriendsInfo3.LJIIL();
            if (strLJIIL2 != null && (map = BaseUserViewHolder.E) != null) {
                map.put(strLJIIL2, pairM2);
            }
            if (recommendFriendsInfo3.LJJIFFI()) {
                iLJIJI = UserActiveStatusManager.LJIJI(recommendFriendsInfo3.LJIIL(), null, false);
            } else {
                iLJIJI = UserActiveStatusManager.LJIJI(recommendFriendsInfo3.LJII(), null, true);
            }
            boolean z2 = !TextUtils.isEmpty(pairM2.getSecond());
            String second = pairM2.getSecond();
            if (second != null) {
                str = second;
            }
            ImTask.callInBackground("TopListActiveStatusViewHolder_logCellNew", new ACallableS0S1211000_36(iLJIJI, str, this, recommendFriendsInfo3, z2, 2));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public void v2(int i, String text, String str, Integer num, boolean z) {
        boolean z2;
        boolean z3;
        String str2;
        String strLJII;
        String str3;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        int i2 = 0;
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        String strO2 = o2(Boolean.valueOf(z2));
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        if (recommendFriendsInfo != null && recommendFriendsInfo.LJJIFFI()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            str2 = "private";
        } else {
            RecommendFriendsInfo recommendFriendsInfo2 = this.f10837t;
            if (recommendFriendsInfo2 == null || !recommendFriendsInfo2.LJIJJLI()) {
                str2 = "";
            } else {
                str2 = "group";
            }
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIL(i, "online_dot");
        c1849320y7D.LJJIFFI("chat_type", str2);
        RecommendFriendsInfo recommendFriendsInfo3 = this.f10837t;
        if (recommendFriendsInfo3 != null) {
            strLJII = recommendFriendsInfo3.LJII();
        } else {
            strLJII = null;
        }
        c1849320y7D.LJJIFFI("to_conversation_id", strLJII);
        RecommendFriendsInfo recommendFriendsInfo4 = this.f10837t;
        if (recommendFriendsInfo4 == null || (str3 = recommendFriendsInfo4.v) == null) {
            str3 = "";
        }
        c1849320y7D.LJJIFFI("request_id", str3);
        RemoteImageView remoteImageView = this.o;
        if (remoteImageView != null && remoteImageView.getVisibility() == 0) {
            i2 = 1;
        }
        c1849320y7D.LJIL(i2, "has_avatar");
        c1849320y7D.LJIL(G2(), "has_emotion");
        if (!((Boolean) this.I.getValue()).booleanValue()) {
            text = "";
        }
        c1849320y7D.LJJIFFI("online_status", text);
        if (str == null) {
            str = "";
        }
        c1849320y7D.LJJIFFI("to_user_id", str);
        c1849320y7D.LJIL(getAdapterPosition() + 1, "index");
        c1849320y7D.LJJIFFI("type", "friend");
        c1849320y7D.LJJIFFI("awe_type", strO2);
        c1849320y7D.LJJIFFI("content_type", C1851580yAr.LIZ(this.f10837t));
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
        C1866710yZG.LJFF("online_board_cell_show", c1849320y7D.builder());
    }
}
