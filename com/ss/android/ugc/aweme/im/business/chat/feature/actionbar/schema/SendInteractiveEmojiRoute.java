package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C1735830vAA;
import X.C1735840vAB;
import X.C1737240vCR;
import X.C1754140vdh;
import X.C2348771Gq8;
import X.C835690Wjc;
import X.InterfaceC2348781Gq9;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.emoji.danmu.FireInteractiveEmojiSetting;
import com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSetting;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SendInteractiveEmojiRoute extends BaseActionbarRoute {
    public static final C1735840vAB Companion = new Object() { // from class: X.0vAB
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"conversation_id", "emoji_name"});
    }

    public final Emoji getBackupData() {
        if (DanmuEmojiSetting.LIZ().getSwitch() == 0 || !Intrinsics.areEqual(getParam("can_use_backup_data"), ProfileManager.VERSION)) {
            return null;
        }
        C1735830vAA c1735830vAA = (C1735830vAA) GsonUtil.LJII(C1735830vAA.class, getParam("backup_data"));
        if (c1735830vAA == null) {
            c1735830vAA = (C1735830vAA) FireInteractiveEmojiSetting.LIZIZ.getValue();
        }
        return convertResourceToInteractiveEmoji(c1735830vAA);
    }

    private final Emoji convertResourceToInteractiveEmoji(C1735830vAA c1735830vAA) {
        String str;
        Emoji emoji = new Emoji();
        emoji.setDisplayName(c1735830vAA.LIZJ());
        emoji.setAnimateType(c1735830vAA.LIZ());
        emoji.setStaticType(c1735830vAA.LJI());
        emoji.setWidth(c1735830vAA.LJIIJJI());
        emoji.setHeight(c1735830vAA.LJ());
        String str2 = null;
        emoji.setStaticUrl(C835690Wjc.LIZ(c1735830vAA.LJIIJJI(), c1735830vAA.LJ(), null, c1735830vAA.LJII()));
        emoji.setAnimateUrl(C835690Wjc.LIZ(c1735830vAA.LJIIJJI(), c1735830vAA.LJ(), null, c1735830vAA.LIZIZ()));
        emoji.setResourceType(c1735830vAA.LJFF());
        emoji.setStickerType(c1735830vAA.LJIIIZ());
        emoji.setVersion(String.valueOf(c1735830vAA.LJIIJ()));
        emoji.setStickerInfoSource(c1735830vAA.LJIIIIZZ());
        Map<String, String> mapLIZLLL = c1735830vAA.LIZLLL();
        if (mapLIZLLL != null) {
            str = mapLIZLLL.get("activity_scene");
        } else {
            str = null;
        }
        emoji.setActivityScene(str);
        Map<String, String> mapLIZLLL2 = c1735830vAA.LIZLLL();
        if (mapLIZLLL2 != null) {
            str2 = mapLIZLLL2.get("hint_content");
        }
        emoji.setHintContent(str2);
        return emoji;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (C1754140vdh.LIZJ(SecUidOfIMUserManager.LIZJ(getParam("conversation_id"), "SendInteractiveEmojiRoute-doIsSupport"))) {
            return false;
        }
        EmojiServiceProxy.get().LJJIL();
        if (C1737240vCR.LIZ.LJI(getParam("emoji_name"), false) == null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(final Context context, String url, final Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: X.0urC
            /* JADX WARN: Can't wrap try/catch for region: R(20:22|(1:24)|25|(1:29)|30|(2:36|(1:38)(1:70))|39|(12:66|(0)(1:69)|51|(1:53)(9:59|(0)|56|(1:58)|103|71|(2:73|(2:75|78))|79|(1:81)(9:82|(1:84)(1:102)|85|(1:87)|(1:91)|92|(3:96|(1:98)|99)|100|101))|(1:55)|56|(0)|103|71|(0)|79|(0)(0))(1:45)|46|(0)(1:50)|51|(0)(0)|(0)|56|(0)|103|71|(0)|79|(0)(0)) */
            /* JADX WARN: Code restructure failed: missing block: B:76:0x0186, code lost:
            
                r10 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:77:0x0187, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, "c.s.a.u.aw.i.bu.cha.fea.act2.sc.SendInteractiveEmojiRoute$doAction$1", "senms", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
             */
            /* JADX WARN: Removed duplicated region for block: B:53:0x0122  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0125  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x0136  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0158  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x0171 A[PHI: r15
              0x0171: PHI (r15v1 java.lang.String) = (r15v0 java.lang.String), (r15v3 java.lang.String), (r15v3 java.lang.String) binds: [B:67:0x016e, B:47:0x010e, B:49:0x0114] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0181 A[Catch: Exception -> 0x0186, TryCatch #0 {Exception -> 0x0186, blocks: (B:71:0x0175, B:73:0x0181), top: B:103:0x0175 }] */
            /* JADX WARN: Removed duplicated region for block: B:81:0x01a9 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:82:0x01aa  */
            @Override // X.InterfaceC2348781Gq9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void sendMsg() {
                /*
                    Method dump skipped, instructions count: 567
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1724070urC.sendMsg():void");
            }
        }).sendMsg();
        return Boolean.TRUE;
    }
}
