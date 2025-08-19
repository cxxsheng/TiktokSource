package com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.views;

import X.AbstractC2247781Crd;
import X.C1726060uuP;
import X.C1754050vdY;
import X.C1854550yFe;
import X.C19888112ku;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.DynamicAreaUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DynamicAreaInfoResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class NewWorkAreaView extends AbstractC2247781Crd {
    public final List<String> LJIIJJI;
    public View LJIIL;
    public boolean LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;

    @Override // X.AbstractC1722650uou
    public final int LIZIZ() {
        return R.layout.__res_0x7f0d1b5f;
    }

    public final LinkedList<String> LJIILJJIL() {
        return (LinkedList) this.LJIILJJIL.getValue();
    }

    public final List<String> LJIILL() {
        return (List) this.LJIILL.getValue();
    }

    @Override // X.AbstractC2247781Crd
    public final void LJII() {
        RemoteImageView remoteImageView;
        DmtTextView dmtTextView;
        View view = this.LIZJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (view != null) {
            remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m4m);
        } else {
            remoteImageView = null;
        }
        this.LJFF = remoteImageView;
        View view2 = this.LIZJ;
        if (view2 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vz6);
        } else {
            dmtTextView = null;
        }
        this.LJ = dmtTextView;
        View view3 = this.LIZJ;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.gax);
        }
        this.LJIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC2247781Crd
    public final View LJ(DynamicAreaUI titleBar) {
        Intrinsics.checkNotNullParameter(titleBar, "titleBar");
        return titleBar.addCustomView(R.layout.__res_0x7f0d1b5f, -2, 24, 0, 0);
    }

    @Override // X.AbstractC2247781Crd
    public final void LJIIL(DynamicAreaInfoResponse dynamicInfo) {
        String string;
        Context context;
        Intrinsics.checkNotNullParameter(dynamicInfo, "dynamicInfo");
        DmtTextView dmtTextView = this.LJ;
        if (dmtTextView != null) {
            View view = this.LIZJ;
            if (view != null && (context = view.getContext()) != null) {
                string = context.getString(R.string.__res_0x7f11453b, Integer.valueOf(this.LJIIJJI.size()));
            } else {
                string = null;
            }
            dmtTextView.setText(string);
        }
    }

    @Override // X.AbstractC2247781Crd
    public final void LJIIJJI(DynamicAreaInfoResponse dynamicInfo) {
        String string;
        Intrinsics.checkNotNullParameter(dynamicInfo, "dynamicInfo");
        if (!this.LJIIJJI.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://aweme/detaillist/");
            sb.append((String) CollectionsKt___CollectionsKt.last((List) this.LJIIJJI));
            C19888112ku c19888112ku = new C19888112ku(StringBuilderCache.release(sb));
            c19888112ku.LIZ("ids", CollectionsKt___CollectionsKt.joinToString$default(this.LJIIJJI, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            c19888112ku.LIZ("enter_from", "click_group_top_function");
            c19888112ku.LIZ("extra_key_im_chat_type", C1854550yFe.LJJ(this.LIZIZ));
            c19888112ku.LIZ("extra_key_im_group_type", ConversationExtKt.LJJJLZIJ(this.LIZ));
            c19888112ku.LIZ("extra_key_im_private_type", C1854550yFe.LJJIIJZLJL(this.LIZIZ));
            c19888112ku.LIZ("extra_key_im_group_owner_id_type", C1854550yFe.LJJII(this.LIZIZ));
            String strLIZIZ = c19888112ku.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("the content is ");
            sb2.append(strLIZIZ);
            IMLog.i(StringBuilderCache.release(sb2));
            C1726060uuP.LIZIZ(strLIZIZ, "NewWorkAreaView");
            if (this.LJIILIIL) {
                if (LJIILJJIL().size() + LJIILL().size() > 20) {
                    int iMin = Math.min(LJIILJJIL().size(), LJIILL().size());
                    for (int i = 0; i < iMin; i++) {
                        LJIILJJIL().pop();
                    }
                }
                LJIILJJIL().addAll(LJIILL());
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(LJIILJJIL(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("the ids to store is ");
                sb3.append(strJoinToString$default);
                IMLog.i(StringBuilderCache.release(sb3));
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                ConversationCoreInfo coreInfo = this.LIZ.getCoreInfo();
                if (coreInfo != null) {
                    string = Long.valueOf(coreInfo.getOwner()).toString();
                } else {
                    string = null;
                }
                c1754050vdYLJ.getClass();
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(strJoinToString$default)) {
                    Keva keva = c1754050vdYLJ.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("key_unread_work_group_owner_");
                    sb4.append(string);
                    keva.storeString(StringBuilderCache.release(sb4), strJoinToString$default);
                }
                View view = this.LJIIL;
                if (view != null) {
                    view.setVisibility(8);
                }
                this.LJIILIIL = false;
                return;
            }
            return;
        }
        IMLog.LIZJ("the aids is empty");
    }

    @Override // X.AbstractC2247781Crd, X.AbstractC1722650uou
    public final void LIZ(DynamicAreaUI dynamicAreaUI, DynamicAreaInfoResponse dynamicAreaInfoResponse) {
        String string;
        super.LIZ(dynamicAreaUI, dynamicAreaInfoResponse);
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        ConversationCoreInfo coreInfo = this.LIZ.getCoreInfo();
        String string2 = "";
        if (coreInfo == null || (string = Long.valueOf(coreInfo.getOwner()).toString()) == null) {
            string = "";
        }
        c1754050vdYLJ.getClass();
        if (!TextUtils.isEmpty(string)) {
            Keva keva = c1754050vdYLJ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_unread_work_group_owner_");
            sb.append(string);
            string2 = keva.getString(StringBuilderCache.release(sb), "");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("the hasReadIds  ");
        sb2.append(string2);
        IMLog.i(StringBuilderCache.release(sb2));
        if (TextUtils.isEmpty(string2)) {
            this.LJIILIIL = true;
            View view = this.LJIIL;
            if (view != null) {
                view.setVisibility(0);
            }
            LJIILL().addAll(this.LJIIJJI);
            return;
        }
        Intrinsics.checkNotNull(string2);
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        if (listSplit$default.isEmpty()) {
            this.LJIILIIL = true;
            View view2 = this.LJIIL;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            LJIILL().addAll(this.LJIIJJI);
            return;
        }
        LJIILJJIL().addAll(listSplit$default);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<String> it = LJIILJJIL().iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        int size = this.LJIIJJI.size();
        for (int i = 0; i < size; i++) {
            if (!linkedHashSet.contains(this.LJIIJJI.get(i))) {
                this.LJIILIIL = true;
                LJIILL().add(this.LJIIJJI.get(i));
            }
        }
        if (this.LJIILIIL) {
            View view3 = this.LJIIL;
            if (view3 == null) {
                return;
            }
            view3.setVisibility(0);
            return;
        }
        View view4 = this.LJIIL;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewWorkAreaView(Conversation conversation, List<String> aids, SessionInfo sessionInfo) {
        super(conversation, sessionInfo);
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(aids, "aids");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LJIIJJI = aids;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(415));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    }
}
