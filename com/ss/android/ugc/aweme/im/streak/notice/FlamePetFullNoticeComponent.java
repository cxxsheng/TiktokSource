package com.ss.android.ugc.aweme.im.streak.notice;

import X.C1747390vSo;
import X.C581490Mka;
import X.InterfaceC1747450vSu;
import X.InterfaceC581770Ml2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemNoticeMobHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMChatMilestoneSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes29.dex */
public final class FlamePetFullNoticeComponent implements InterfaceC581770Ml2 {
    public String LIZ = "";
    public Map<String, ? extends Object> LIZIZ;
    public final String LIZJ;

    @Override // X.InterfaceC581770Ml2
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC581770Ml2
    public final String LIZ() {
        return this.LIZJ;
    }

    public FlamePetFullNoticeComponent() {
        String FULL_ACTION = SystemContent.StyleType.FULL_ACTION;
        Intrinsics.checkNotNullExpressionValue(FULL_ACTION, "FULL_ACTION");
        this.LIZJ = FULL_ACTION;
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZLLL(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZIZ(Message msg, SystemContent systemContent) {
        Map map;
        Map linkedHashMap;
        Object obj;
        Map map2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str = msg.getExt().get("a:pet_elf_id");
        if (str == null) {
            str = "";
        }
        this.LIZ = str;
        Object objLJ = IMChatMilestoneSetting.LJ();
        Map<String, ? extends Object> mapLJFF = null;
        if (TypeIntrinsics.isMutableMap(objLJ)) {
            map = (Map) objLJ;
        } else {
            map = null;
        }
        Object obj2 = IMChatMilestoneSetting.LIZ.get("card_config");
        if (!TypeIntrinsics.isMutableMap(obj2) || (linkedHashMap = (Map) obj2) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        if (map != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pet_elf_grow_up_config");
            sb.append("_simplified");
            Object obj3 = map.get(StringBuilderCache.release(sb));
            if (obj3 == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("pet_elf_grow_up_config");
                sb2.append("_simplified");
                obj3 = linkedHashMap.get(StringBuilderCache.release(sb2));
            }
            if (TypeIntrinsics.isMutableMap(obj3) && (map2 = (Map) obj3) != null) {
                obj = map2.get(str);
            } else {
                obj = null;
            }
            if (TypeIntrinsics.isMutableMap(obj)) {
                mapLJFF = (Map) obj;
            }
            mapLJFF = IMChatMilestoneSetting.LJFF(mapLJFF);
        }
        this.LIZIZ = mapLJFF;
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJIIIIZZ(SystemContent systemContent, RemoteImageView remoteImageView, int i) {
        C581490Mka.LIZ(systemContent, remoteImageView, i);
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJII(Message msg, SessionInfo sessionInfo, SystemContent systemContent) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        SystemNoticeMobHelper.LIZJ("streak_monster_mature", msg, systemContent, sessionInfo);
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJFF(SystemContent systemContent, final RemoteImageView iconIv, boolean z) {
        String string;
        Intrinsics.checkNotNullParameter(iconIv, "iconIv");
        if (systemContent == null || (string = systemContent.getLeftIconUrl()) == null) {
            Map<String, ? extends Object> map = this.LIZIZ;
            if (map != null) {
                string = FormatExtensionKtKt.getString(map, "pet_elf_notice_head_url");
            } else {
                string = null;
            }
        }
        C1747390vSo.LIZ(iconIv, string, new InterfaceC1747450vSu() { // from class: X.0vSq
            @Override // X.InterfaceC1747450vSu
            public final void onFail() {
                C1707880uR5.LJFF(iconIv);
                iconIv.setImageResource(R.drawable.im_ic_pet_elf_invite_notice_full_level_head_simplified);
            }

            @Override // X.InterfaceC1747450vSu
            public final void LIZ(Drawable drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                C1707880uR5.LJFF(iconIv);
                iconIv.setImageDrawable(drawable);
            }
        });
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJI(Message msg, SystemContent systemContent, Context context, SessionInfo sessionInfo) {
        String conversationId;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(context, "context");
        C581490Mka.LIZIZ(msg, context);
        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
        if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
            conversationId = "";
        }
        ALambdaS257S0300000_34 aLambdaS257S0300000_34 = new ALambdaS257S0300000_34(context, this, msg, 33);
        streakDataFinder.getClass();
        StreakDataFinder.LIZJ(conversationId, aLambdaS257S0300000_34, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    @Override // X.InterfaceC581770Ml2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.im.core.model.Message r4, com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r5, android.widget.TextView r6, boolean r7) {
        /*
            r3 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "textView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r3.LIZIZ
            r2 = 0
            if (r1 == 0) goto L43
            java.lang.String r0 = "pet_elf_notice_title"
            java.lang.Object r1 = r1.get(r0)
        L15:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L41
            java.lang.String r1 = (java.lang.String) r1
        L1b:
            if (r5 == 0) goto L3b
            if (r1 != 0) goto L2f
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131838493(0x7f11461d, float:1.931021E38)
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L2f:
            r5.setTips(r1)
            r5.setTemplate(r2)
            java.lang.String r0 = r5.getStyle()
            if (r0 != 0) goto L3d
        L3b:
            java.lang.String r0 = r3.LIZJ
        L3d:
            com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper.LJIIZILJ(r4, r5, r6, r0, r2)
            return
        L41:
            r1 = r2
            goto L1b
        L43:
            r1 = r2
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.notice.FlamePetFullNoticeComponent.LIZJ(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent, android.widget.TextView, boolean):void");
    }
}
