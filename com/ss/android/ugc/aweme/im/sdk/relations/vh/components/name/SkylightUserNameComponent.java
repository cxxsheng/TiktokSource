package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.name;

import X.AbstractC1851880yBL;
import X.C0BII;
import X.C0FF8;
import X.C1435805cv;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1850920y9n;
import X.C1851970yBU;
import X.C1852870yCw;
import X.InterfaceC1851850yBI;
import android.text.SpannableStringBuilder;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMFixFetchUserANRSetting;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendSubIcon;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SkylightUserNameComponent extends AbstractC1851880yBL {
    @Override // X.AbstractC1852350yC6
    public final boolean LJJLL(C0BII c0bii) {
        C1852870yCw c1852870yCw;
        Object obj = null;
        if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
            obj = c1852870yCw.LIZJ;
        }
        return obj instanceof RecommendFriendsInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.CharSequence] */
    @Override // X.AbstractC1851870yBK, com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
    /* renamed from: LJL, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void LJJZZIII(C1851970yBU state, UpdateStateFrom from) {
        RecommendFriendsInfo recommendFriendsInfo;
        boolean z;
        String strLIZIZ;
        ?? text;
        UserRequestParam.Scene scene;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(from, "from");
        super.LJJZZIII(state, from);
        if (!this.LJIIIIZZ || (recommendFriendsInfo = state.LIZ) == null) {
            return;
        }
        String str = "";
        if (recommendFriendsInfo.f10812t) {
            DuxTextView duxTextView = this.LJIIJJI;
            if (duxTextView != null) {
                duxTextView.setText("");
            }
            DuxTextView duxTextView2 = this.LJIIJJI;
            if (duxTextView2 != null) {
                duxTextView2.setBackgroundResource(R.drawable.im_bg_im_online_list_cell_name);
            }
            z = true;
        } else {
            z = false;
        }
        Pair<Boolean, String> pairLJJIJLIJ = null;
        if (z) {
            IMLog2.LJIIJ(IMModuleTag.TOP_ONLINE, "bindFakeData username", null);
        } else {
            String strLIZJ = C1850920y9n.LIZJ(recommendFriendsInfo);
            DuxTextView duxTextView3 = this.LJIIJJI;
            if (duxTextView3 != null) {
                duxTextView3.setText(strLIZJ);
            }
            DuxTextView duxTextView4 = this.LJIIJJI;
            if (duxTextView4 != null) {
                duxTextView4.setBackgroundDrawable(null);
            }
            String strLJII = recommendFriendsInfo.LJII();
            if (C1723450uqC.LIZ().LJII(strLJII) == null) {
                C1723450uqC.LIZ().LJIIIIZZ(strLJII, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            DuxTextView duxTextView5 = this.LJIIJJI;
            if (duxTextView5 != null && (text = duxTextView5.getText()) != 0) {
                str = text;
            }
            spannableStringBuilder.append((CharSequence) str).append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
            InterfaceC1851850yBI interfaceC1851850yBI = (InterfaceC1851850yBI) LJJJZ(InterfaceC1851850yBI.class);
            if (interfaceC1851850yBI != null) {
                pairLJJIJLIJ = interfaceC1851850yBI.LJJIJLIJ(recommendFriendsInfo);
            }
            RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL = recommendFriendsInfo.LJIILJJIL();
            if (recommendFriendSubIconLJIILJJIL != null && (strLIZIZ = recommendFriendSubIconLJIILJJIL.LIZIZ()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZIZ);
                sb.append(',');
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
            }
            if (pairLJJIJLIJ != null && pairLJJIJLIJ.getFirst().booleanValue()) {
                if (recommendFriendsInfo.LJJIFFI()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113aa4));
                    sb2.append(',');
                    spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
                } else if (recommendFriendsInfo.LJIJJLI()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113aa5));
                    sb3.append(',');
                    spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb3));
                }
            }
            C1435805cv.LIZJ(LJJLIIIIJ(), spannableStringBuilder.toString());
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = recommendFriendsInfo.LJIIL();
        if (IMFixFetchUserANRSetting.LIZ()) {
            scene = UserRequestParam.Scene.CACHE;
        } else {
            scene = UserRequestParam.Scene.CACHE_DB;
        }
        c0ff8.LIZIZ(scene);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "TopRecommendOnlineUserListViewHolder-bind";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS509S0200000_36(this, recommendFriendsInfo, 69));
    }
}
