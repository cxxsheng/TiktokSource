package com.ss.android.ugc.aweme.tools.infini.sticker.panel;

import X.C1378960lsZ;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerListResponse;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes24.dex */
public final class InfiniStickerPanelMobHelper {
    public final CreationData LIZ;
    public final Map<String, C1378960lsZ> LIZIZ;

    public InfiniStickerPanelMobHelper(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = creationData;
        this.LIZIZ = new LinkedHashMap();
    }

    public final void LIZJ(String sessionKey) {
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        C1378960lsZ c1378960lsZRemove = this.LIZIZ.remove(sessionKey);
        if (c1378960lsZRemove == null) {
            return;
        }
        c1378960lsZRemove.LIZJ = System.currentTimeMillis() - c1378960lsZRemove.LIZJ;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniStickerPanelMobHelper$onLoadPanelSuccess$1(c1378960lsZRemove, null), 3, null);
    }

    public final void LIZIZ(String sessionKey, InfoStickerListResponse infoStickerListResponse, ExceptionResult exception) {
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        Intrinsics.checkNotNullParameter(exception, "exception");
        C1378960lsZ c1378960lsZRemove = this.LIZIZ.remove(sessionKey);
        if (c1378960lsZRemove == null) {
            return;
        }
        c1378960lsZRemove.LIZJ = System.currentTimeMillis() - c1378960lsZRemove.LIZJ;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniStickerPanelMobHelper$onLoadPanelFail$1(c1378960lsZRemove, infoStickerListResponse, null), 3, null);
    }

    public static String LIZ(InfiniStickerPanelMobHelper infiniStickerPanelMobHelper, String tabName, String from, String keyWord, int i) {
        String str = "";
        if ((i & 1) != 0) {
            tabName = "";
        }
        if ((i & 2) != 0) {
            from = "";
        }
        if ((i & 4) != 0) {
            keyWord = "";
        }
        infiniStickerPanelMobHelper.getClass();
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1378960lsZ c1378960lsZ = new C1378960lsZ();
        String creationId = infiniStickerPanelMobHelper.LIZ.getEditContextModel().getCreationId();
        if (creationId != null) {
            str = creationId;
        }
        c1378960lsZ.LJI = str;
        c1378960lsZ.LIZIZ = tabName;
        c1378960lsZ.LIZ = from;
        c1378960lsZ.LJII = keyWord;
        c1378960lsZ.LIZJ = jCurrentTimeMillis;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        infiniStickerPanelMobHelper.LIZIZ.put(string, c1378960lsZ);
        return string;
    }
}
