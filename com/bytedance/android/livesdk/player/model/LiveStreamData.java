package com.bytedance.android.livesdk.player.model;

import X.C0ZXR;
import X.C0ZXU;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.setting.SettingKeyUtils;
import com.bytedance.android.livesdkapi.model.PlayerVrConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.liveplayer.model.c;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class LiveStreamData {
    public String LIZ;
    public c LIZIZ;
    public final String LIZJ;
    public C0ZXR LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public String LJIIIZ;

    public final String LIZ() {
        c cVar = this.LIZIZ;
        if (cVar != null && cVar.LJIILIIL("hd")) {
            return "hd";
        }
        c cVar2 = this.LIZIZ;
        if (cVar2 != null && cVar2.LJIILIIL("sd")) {
            return "sd";
        }
        return "origin";
    }

    public final int LIZLLL() {
        C0ZXU c0zxuLIZJ;
        C0ZXR c0zxr = this.LIZLLL;
        if (c0zxr != null && (c0zxuLIZJ = c0zxr.LIZJ()) != null) {
            return c0zxuLIZJ.LIZJ();
        }
        return -1;
    }

    public final Pair<Integer, Integer> LIZIZ() {
        String strLIZIZ;
        Pair<Integer, Integer> pair = new Pair<>(0, 0);
        C0ZXR c0zxr = this.LIZLLL;
        if (c0zxr != null && (strLIZIZ = c0zxr.LIZIZ()) != null && strLIZIZ.length() > 0) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZIZ, new String[]{"x"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() < 2) {
                return pair;
            }
            try {
                return new Pair<>(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(0))), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1))));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.mo.liv200", "gvisi", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        return pair;
    }

    public final boolean LIZJ() {
        boolean zLJFF;
        Object value = SettingKeyUtils.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((Boolean) value).booleanValue()) {
            zLJFF = ((Boolean) this.LJII.getValue()).booleanValue();
        } else {
            zLJFF = ((PlayerVrConfig) LivePlayerService.INSTANCE.getConfig(PlayerVrConfig.class)).LJFF();
        }
        if (!zLJFF || this.LJFF) {
            return false;
        }
        C0ZXR c0zxr = this.LIZLLL;
        if (c0zxr != null && c0zxr.LIZJ() != null) {
            return true;
        }
        return this.LJ;
    }

    public /* synthetic */ LiveStreamData(String str) {
        this(str, "origin");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8 A[Catch: JSONException -> 0x0133, TryCatch #0 {JSONException -> 0x0133, blocks: (B:3:0x003d, B:5:0x0043, B:8:0x004e, B:14:0x0066, B:16:0x006c, B:24:0x0088, B:17:0x0074, B:19:0x0079, B:20:0x007f, B:29:0x0093, B:47:0x00d3, B:49:0x00ee, B:53:0x00f7, B:58:0x0107, B:61:0x0121, B:63:0x0125, B:65:0x012b, B:67:0x012f, B:60:0x0113, B:31:0x0099, B:33:0x00a5, B:35:0x00a9, B:38:0x00b2, B:40:0x00b8, B:41:0x00c0, B:43:0x00c4, B:44:0x00cb, B:7:0x0049), top: B:72:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c4 A[Catch: JSONException -> 0x0133, TryCatch #0 {JSONException -> 0x0133, blocks: (B:3:0x003d, B:5:0x0043, B:8:0x004e, B:14:0x0066, B:16:0x006c, B:24:0x0088, B:17:0x0074, B:19:0x0079, B:20:0x007f, B:29:0x0093, B:47:0x00d3, B:49:0x00ee, B:53:0x00f7, B:58:0x0107, B:61:0x0121, B:63:0x0125, B:65:0x012b, B:67:0x012f, B:60:0x0113, B:31:0x0099, B:33:0x00a5, B:35:0x00a9, B:38:0x00b2, B:40:0x00b8, B:41:0x00c0, B:43:0x00c4, B:44:0x00cb, B:7:0x0049), top: B:72:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cb A[Catch: JSONException -> 0x0133, TryCatch #0 {JSONException -> 0x0133, blocks: (B:3:0x003d, B:5:0x0043, B:8:0x004e, B:14:0x0066, B:16:0x006c, B:24:0x0088, B:17:0x0074, B:19:0x0079, B:20:0x007f, B:29:0x0093, B:47:0x00d3, B:49:0x00ee, B:53:0x00f7, B:58:0x0107, B:61:0x0121, B:63:0x0125, B:65:0x012b, B:67:0x012f, B:60:0x0113, B:31:0x0099, B:33:0x00a5, B:35:0x00a9, B:38:0x00b2, B:40:0x00b8, B:41:0x00c0, B:43:0x00c4, B:44:0x00cb, B:7:0x0049), top: B:72:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveStreamData(java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.model.LiveStreamData.<init>(java.lang.String, java.lang.String):void");
    }
}
