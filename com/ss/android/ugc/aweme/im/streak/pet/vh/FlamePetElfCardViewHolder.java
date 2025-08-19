package com.ss.android.ugc.aweme.im.streak.pet.vh;

import X.C1703980uKn;
import X.C1723450uqC;
import X.C1747740vTN;
import X.C1748100vTx;
import X.C20433414qf;
import X.C555440Ljf;
import X.C967750bBK;
import Y.ACListenerS26S0200000_13;
import Y.ACListenerS6S0110000_2;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMChatMilestoneSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMPetElfPageCollectionSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPetElfFireConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

@Deprecated(message = "will not consumed!")
/* loaded from: classes29.dex */
public final class FlamePetElfCardViewHolder extends BaseNoticeCardViewHolder<C1703980uKn> {
    public Map<String, ? extends Object> T4;
    public final Long U4;

    @Override // com.ss.android.ugc.aweme.im.streak.pet.vh.BaseNoticeCardViewHolder
    public final void q4() {
        String conversationId;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        boolean zLIZLLL = C1747740vTN.LIZLLL(c20433414qfLIZ.LJII(conversationId), 3);
        if (zLIZLLL) {
            TextView textView = this.Q4;
            if (textView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS6S0110000_2(textView, zLIZLLL, 22));
                return;
            }
            return;
        }
        TextView textView2 = this.Q4;
        if (textView2 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS26S0200000_13(textView2, this, 65));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlamePetElfCardViewHolder(View itemView) {
        String conversationId;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        this.U4 = conversationLJII != null ? Long.valueOf(conversationLJII.getConversationShortId()) : null;
    }

    @Override // com.ss.android.ugc.aweme.im.streak.pet.vh.BaseNoticeCardViewHolder
    public final void r4(SystemContent content) {
        Map<String, ? extends Object> mapLJFF;
        Object obj;
        Object obj2;
        Object obj3;
        String str;
        String str2;
        TextView textView;
        String str3;
        TextView textView2;
        String str4;
        TextView textView3;
        Map map;
        Map map2;
        Intrinsics.checkNotNullParameter(content, "content");
        Object objLJ = IMChatMilestoneSetting.LJ();
        Object obj4 = null;
        if (TypeIntrinsics.isMutableMap(objLJ) && (map = (Map) objLJ) != null) {
            Object obj5 = map.get("pet_elf_invite_config");
            if (TypeIntrinsics.isMutableMap(obj5)) {
                map2 = (Map) obj5;
            } else {
                map2 = null;
            }
            mapLJFF = IMChatMilestoneSetting.LJFF(map2);
        } else {
            mapLJFF = null;
        }
        this.T4 = mapLJFF;
        if (mapLJFF != null) {
            obj = mapLJFF.get("pet_elf_notice_title");
        } else {
            obj = null;
        }
        if ((obj instanceof String) && (str4 = (String) obj) != null && (textView3 = this.O4) != null) {
            textView3.setText(str4);
        }
        Map<String, ? extends Object> map3 = this.T4;
        if (map3 != null) {
            obj2 = map3.get("pet_elf_notice_sub_title");
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof String) && (str3 = (String) obj2) != null && (textView2 = this.P4) != null) {
            textView2.setText(str3);
        }
        Map<String, ? extends Object> map4 = this.T4;
        if (map4 != null) {
            obj3 = map4.get("pet_elf_notice_button");
        } else {
            obj3 = null;
        }
        if ((obj3 instanceof String) && (str2 = (String) obj3) != null && (textView = this.Q4) != null) {
            textView.setText(str2);
        }
        Map<String, ? extends Object> map5 = this.T4;
        if (map5 != null) {
            obj4 = map5.get("pet_elf_notice_head_url");
        }
        if ((obj4 instanceof String) && (str = (String) obj4) != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(this.N4);
            c555440Ljf.LIZ("FlamePetElfCardViewHolder");
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = str;
            frescoLoadParams.LJJIIZ = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_pet_elf_invite_notice_default_head);
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.streak.pet.vh.BaseNoticeCardViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /* renamed from: s4, reason: merged with bridge method [inline-methods] */
    public final void r2(C1703980uKn item, int i, List<Object> payloads) {
        C967750bBK c967750bBKLJI;
        String strLIZ;
        String string;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        IMLog2.LJIIJ(IMModuleTag.STREAK, "FlamePetElfCardViewHolder show", null);
        if (IMPetElfPageCollectionSetting.LIZ().LJIIIIZZ() && (c967750bBKLJI = ImPetElfFireConfig.LIZ().LJI()) != null && (strLIZ = c967750bBKLJI.LIZ()) != null) {
            IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("schema");
            sb.append(strLIZ);
            String strRelease = StringBuilderCache.release(sb);
            Long l = this.U4;
            if (l != null) {
                string = l.toString();
            } else {
                string = null;
            }
            IMLog2.LJIIJ(iMModuleTag, C1748100vTx.LIZ(strRelease, "dara_fetch", string, null, "FlamePetElfCardViewHolder.kt", "preloadBulletResource", "预加载 schema 资源", 18), null);
            if (IMPetElfPageCollectionSetting.LIZ().LJI()) {
                PreloadV2.LIZ.getClass();
                PreloadV2.LJFF(strLIZ, "default_bid");
            }
            PlatformAbility.LIZIZ.getHunter().LIZJ(strLIZ, null, null);
        }
    }
}
