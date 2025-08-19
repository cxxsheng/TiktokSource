package com.ss.android.ugc.aweme.net.partner;

import X.C1211550hWY;
import X.C1217470hg6;
import X.InterfaceC1217480hg7;
import X.InterfaceC1292290jcm;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.experiment.FeedInterestedProvider;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class RigPathBystander implements InterfaceC1292290jcm, AttachUserData {
    public static final RigPathBystander LIZ;
    public static final LinkedHashMap<String, Long> LIZIZ;
    public static final C1217470hg6 LIZJ;
    public static final String[] LIZLLL;
    public static volatile C1211550hWY LJ;
    public static volatile int LJFF;
    public static final CopyOnWriteArrayList<String> LJI;
    public static volatile int LJII;
    public static final CopyOnWriteArrayList<String> LJIIIIZZ;

    static {
        RigPathBystander rigPathBystander = new RigPathBystander();
        LIZ = rigPathBystander;
        LIZIZ = new LinkedHashMap<>();
        LIZLLL = new String[]{"tlb", "personal_item", "sati_stand_by", "personal_id", "aweme_strcuts", "hottest_item", "hottest_id", "file", "hottest_structs"};
        Npth.setAttachUserData(rigPathBystander, CrashType.ALL);
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1217470hg6 rigPathConfig = InterfaceC1217480hg7.LIZ;
        C1217470hg6 c1217470hg6 = (C1217470hg6) settingsManager.getValueSafely("rig_path_config", C1217470hg6.class, rigPathConfig);
        if (c1217470hg6 == null) {
            Intrinsics.checkNotNullExpressionValue(rigPathConfig, "rigPathConfig");
        } else {
            rigPathConfig = c1217470hg6;
        }
        LIZJ = rigPathConfig;
        Lazy lazy = FeedInterestedProvider.LIZ;
        String str = (String) FeedInterestedProvider.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(str, "<get-InterestedProviders>(...)");
        LIZLLL = (String[]) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{";"}, false, 0, 6, (Object) null).toArray(new String[0]);
        LJ = new C1211550hWY(rigPathConfig.LIZJ, rigPathConfig.LIZLLL);
        LJI = new CopyOnWriteArrayList<>(Collections.nCopies(3, ""));
        LJIIIIZZ = new CopyOnWriteArrayList<>(Collections.nCopies(3, ""));
    }

    @Override // X.InterfaceC1292290jcm
    public final void LIZIZ(SsResponse<?> response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC1292290jcm
    public final void LJII(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // X.InterfaceC1292290jcm
    public final void LJIIIZ(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // X.InterfaceC1292290jcm
    public final void onException(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // com.bytedance.crash.AttachUserData
    public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("paths_in_crash_ext2", LJ.toString()), TuplesKt.to("paths_in_crash_feed", LJI.toString()), TuplesKt.to("paths_in_crash_detail", LJIIIIZZ.toString()));
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0171 A[Catch: Exception -> 0x01a0, TRY_LEAVE, TryCatch #0 {Exception -> 0x01a0, blocks: (B:51:0x014f, B:53:0x015b, B:55:0x0171), top: B:65:0x014f }] */
    @Override // X.InterfaceC1292290jcm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.retrofit2.client.Request r26, com.bytedance.retrofit2.SsResponse<?> r27, java.lang.Throwable r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.net.partner.RigPathBystander.LIZLLL(com.bytedance.retrofit2.client.Request, com.bytedance.retrofit2.SsResponse, java.lang.Throwable):void");
    }
}
