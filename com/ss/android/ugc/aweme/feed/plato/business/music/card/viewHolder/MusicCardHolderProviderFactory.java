package com.ss.android.ugc.aweme.feed.plato.business.music.card.viewHolder;

import X.C1677140tdV;
import X.C1677340tdp;
import X.InterfaceC1653600t1X;
import X.InterfaceC1659530tB6;
import X.InterfaceC1677110tdS;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.MusicCardOptExperiment;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.plato.business.music.card.viewHolder.MusicCardHolderProviderFactory;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.ugc.aweme.MusicCardInfo;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class MusicCardHolderProviderFactory implements IBulletHolderProviderFactory {
    public static MusicCardHolderProviderFactory LJIILLIIL() {
        return new MusicCardHolderProviderFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final int LIZJ(Aweme aweme) {
        return 3;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LJFF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJII() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final HunterCachePool LJIIIZ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Map LJIIJ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LJIIL(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Bundle LJIILL(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final int getAwemeType() {
        return 155;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void getScene() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final C1677340tdp LIZ() {
        return C1677340tdp.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final InterfaceC1677110tdS LJIILIIL() {
        return new InterfaceC1677110tdS() { // from class: X.12na
            @Override // X.InterfaceC1677110tdS
            public final String LIZIZ(Context context) {
                return "";
            }

            @Override // X.InterfaceC1677110tdS
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1677110tdS
            public final String LIZLLL(Context context) {
                return "";
            }

            @Override // X.InterfaceC1677110tdS
            public final String LJFF(Context context) {
                return "";
            }

            @Override // X.InterfaceC1677110tdS
            public final void LJI() {
            }

            @Override // X.InterfaceC1677110tdS
            public final boolean LIZ() {
                if (((Number) MusicCardOptExperiment.LIZ.getValue()).longValue() > 0) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1677110tdS
            public final void LJ(int i, int i2, int i3, String str, String str2) {
                String str3 = str2;
                String str4 = str;
                Pair[] pairArr = new Pair[4];
                if (str4 == null) {
                    str4 = "";
                }
                boolean z = false;
                pairArr[0] = TuplesKt.to("awemeId", str4);
                if (i == i2) {
                    z = true;
                }
                pairArr[1] = TuplesKt.to("is_selected", C427220GiL.LIZ(z));
                pairArr[2] = TuplesKt.to("error_code", String.valueOf(i3));
                if (str3 == null) {
                    str3 = "";
                }
                pairArr[3] = TuplesKt.to("error_msg", str3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("music_card_deletion_on_load_failed", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.plato.business.music.card.viewHolder.MusicCardHolderProviderFactory", "com.ss.android.ugc.aweme.feed.plato.business.music.card.viewHolder.MusicCardHolderProviderFactory$getLoadFailBackupConfig$1", "onAwemeDeletedWhenLoadFail", "(IILjava/lang/String;ILjava/lang/String;)V", "0");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final InterfaceC1653600t1X getCallback() {
        return new InterfaceC1653600t1X() { // from class: X.0kfm
            public Aweme a;
            public Long b;

            @Override // X.InterfaceC1653600t1X
            public final void unBind() {
            }

            @Override // X.InterfaceC1653600t1X
            public final void LIZ(InterfaceC1659530tB6 context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LIZIZ(InterfaceC1659530tB6 context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LIZJ(InterfaceC1659530tB6 context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LIZLLL(FeedPlayProgressParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LJFF(InterfaceC1659530tB6 context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1653600t1X
            public void onJsBroadCastEvent(String str, JSONObject jSONObject) {
                C1146800fq7.onJsBroadCastEvent(this, str, jSONObject);
            }

            @Override // X.InterfaceC1653600t1X
            public final void LJIIIIZZ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            }

            @Override // X.InterfaceC1653600t1X
            public final void LJII(InterfaceC1659530tB6 context, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(context, "context");
                LJIIJ(null, true);
            }

            @Override // X.InterfaceC1653600t1X
            public final void LJIIIZ(InterfaceC1659530tB6 context, Throwable th) {
                Intrinsics.checkNotNullParameter(context, "context");
                LJIIJ(th, false);
            }

            @Override // X.InterfaceC1653600t1X
            public final void LJ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                this.a = aweme;
                this.b = Long.valueOf(System.currentTimeMillis());
            }

            public final void LJIIJ(Throwable th, boolean z) {
                String aid;
                String str;
                String str2;
                MusicCardInfo musicCardInfo;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                MusicCardHolderProviderFactory musicCardHolderProviderFactory = this.c;
                Aweme aweme = this.a;
                Long lValueOf = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("item_id", aid);
                Aweme aweme2 = this.a;
                if (aweme2 != null && (musicCardInfo = aweme2.musicCardInfo) != null) {
                    str = musicCardInfo.songId;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("song_id", str);
                Long l = this.b;
                if (l != null) {
                    lValueOf = Long.valueOf(System.currentTimeMillis() - l.longValue());
                }
                eventMapBuilderNewBuilder.appendParam("load_time", lValueOf);
                Aweme aweme3 = this.a;
                musicCardHolderProviderFactory.getClass();
                eventMapBuilderNewBuilder.appendParam("url", MusicCardHolderProviderFactory.LJIIZILJ(aweme3));
                if (z) {
                    str2 = "success";
                } else {
                    str2 = "fail";
                }
                eventMapBuilderNewBuilder.appendParam("status", str2);
                if (th != null) {
                    eventMapBuilderNewBuilder.appendParam("error_code", 1);
                    eventMapBuilderNewBuilder.appendParam("error_info", th.getMessage());
                } else if (!z) {
                    eventMapBuilderNewBuilder.appendParam("error_code", 2);
                    eventMapBuilderNewBuilder.appendParam("error_info", "callback without specific exception");
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("music_card_lynx_load_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.music.card.viewHolder.MusicCardHolderProviderFactory", "com.ss.android.ugc.aweme.feed.plato.business.music.card.viewHolder.MusicCardHolderProviderFactory$getCallback$1", "assembleLoadResult", "(ZLjava/lang/Throwable;)V", "0");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJIIIIZZ(Aweme aweme) {
        if (aweme == null || !MusicCardExtKt.LIZIZ(aweme)) {
            return false;
        }
        return true;
    }

    public static String LJIIZILJ(Aweme aweme) {
        MusicCardInfo musicCardInfo;
        String str;
        Object objCreateFailure;
        Object obj = null;
        if (aweme == null || (musicCardInfo = aweme.musicCardInfo) == null || (str = musicCardInfo.extra) == null) {
            return null;
        }
        try {
            objCreateFailure = (String) ((HashMap) JsonParseUtils.LIZJ(str, new HashMap().getClass())).get("card_style");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mu.car.vie6.mus73", "pamucarsc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Boolean LJI(HunterContext hunterContext, HunterContext hunterContext2) {
        C1677140tdV.LIZ(hunterContext, hunterContext2);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LIZLLL(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        String strLJIIZILJ = LJIIZILJ(aweme);
        if (strLJIIZILJ == null) {
            String strLJIIIZ = JsonObjectExtensionKt.LJIIIZ((JsonObject) MusicCardConfig.LIZIZ.getValue(), "music_card_schema");
            if (strLJIIIZ == null) {
                return "aweme://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fluna_mini_qishui%2Ffeed-music%2Ftemplate.js&channel=luna_mini_qishui&bundle=feed-music%2Ftemplate.js";
            }
            return strLJIIIZ;
        }
        return strLJIIZILJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ae  */
    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r18, X.InterfaceC1659530tB6 r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.music.card.viewHolder.MusicCardHolderProviderFactory.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, X.0tB6):java.util.Map");
    }
}
