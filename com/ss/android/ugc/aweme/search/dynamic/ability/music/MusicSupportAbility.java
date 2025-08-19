package com.ss.android.ugc.aweme.search.dynamic.ability.music;

import X.AbstractC892640YtH;
import X.C889660YoT;
import X.C889670YoU;
import X.C893960YvP;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class MusicSupportAbility extends AbstractC892640YtH {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 968));

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "MusicSupportAbility";
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C893960YvP r5) {
        /*
            r4 = this;
            java.lang.String r0 = "cardData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r4.b = r5
            com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext r1 = r4.LJIIJJI()
            r0 = 0
            if (r1 == 0) goto L7d
            java.lang.String r2 = r1.d
        L10:
            java.lang.String r1 = "music"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 == 0) goto L71
            com.bytedance.android.anniex.model.AnnieXLynxModel r1 = r5.LIZ
            if (r1 == 0) goto L71
            com.lynx.tasm.TemplateData r2 = r1.getTemplateData()
            if (r2 == 0) goto L71
            kotlin.Lazy r1 = r4.c
            java.lang.Object r1 = r1.getValue()
            com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper r1 = (com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper) r1
            if (r1 == 0) goto L7b
            X.1Ao1 r1 = r1.cl1()
            if (r1 == 0) goto L7b
            java.lang.String r3 = r1.getId()
        L36:
            java.lang.String r1 = "cur_music_id"
            r2.put(r1, r3)
            kotlin.Lazy r1 = r4.c
            java.lang.Object r1 = r1.getValue()
            if (r1 == 0) goto L6c
            kotlin.Lazy r0 = r4.c
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper r0 = (com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper) r0
            if (r0 == 0) goto L78
            com.ss.android.ugc.aweme.player.player.PlaybackState r0 = r0.el1()
            if (r0 == 0) goto L78
            int[] r1 = X.C1216470heU.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L75
            r0 = 2
            if (r1 == r0) goto L75
            r0 = 3
            if (r1 == r0) goto L72
            r0 = 4
            if (r1 == r0) goto L78
            r0 = 5
            if (r1 != r0) goto L78
            java.lang.String r0 = "error"
        L6c:
            java.lang.String r1 = "cur_music_status"
            r2.put(r1, r0)
        L71:
            return
        L72:
            java.lang.String r0 = "paused"
            goto L6c
        L75:
            java.lang.String r0 = "playing"
            goto L6c
        L78:
            java.lang.String r0 = "stopped"
            goto L6c
        L7b:
            r3 = r0
            goto L36
        L7d:
            r2 = r0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.ability.music.MusicSupportAbility.LJ(X.0YvP):void");
    }

    @Override // X.AbstractC892640YtH, X.InterfaceC894050YvY
    public final void LIZLLL(String eventType, JSONObject value) throws JSONException {
        ItemMobParam itemMobParamLJ;
        LogPbBean logPbBean;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(value, "value");
        super.LIZLLL(eventType, value);
        if (Intrinsics.areEqual(eventType, "show")) {
            try {
                C893960YvP c893960YvP = this.b;
                JSONObject jSONObject = null;
                if (c893960YvP != null) {
                    itemMobParamLJ = C889660YoT.LJ(c893960YvP);
                } else {
                    itemMobParamLJ = null;
                }
                C893960YvP c893960YvP2 = this.b;
                if (c893960YvP2 == null) {
                    logPbBean = null;
                } else {
                    logPbBean = (LogPbBean) C889670YoU.LIZIZ(c893960YvP2, "logPbBean");
                }
                C893960YvP c893960YvP3 = this.b;
                if (c893960YvP3 != null) {
                    jSONObject = (JSONObject) C889670YoU.LIZIZ(c893960YvP3, "logData");
                }
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObject != null) {
                    jSONObject2.put("log_data", jSONObject);
                }
                if (itemMobParamLJ != null) {
                    jSONObject2.put("searchId", itemMobParamLJ.LJIIL);
                    jSONObject2.put("keyword", itemMobParamLJ.LJFF);
                }
                if (logPbBean != null) {
                    jSONObject2.put("logPb", FastJSONObject.anyToJSONObject(logPbBean));
                }
                value.put("logdict", jSONObject2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.dy.abi.mu.mus63", "hpagscr1d", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
