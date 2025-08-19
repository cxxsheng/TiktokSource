package com.bytedance.bdp.app.miniapp.se.game;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppEntity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.game.CallMGNavToResult;
import com.tt.miniapp.game.MoreGameNavigationService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class MoreGameNavigationServiceImpl extends MoreGameNavigationService {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreGameNavigationServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.tt.miniapp.game.MoreGameNavigationService
    public CallMGNavToResult callMGNavTo(BdpAppContext appContext, NavigateToMiniAppEntity navigateToMiniAppEntity) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(navigateToMiniAppEntity, "navigateToMiniAppEntity");
        if (navigateToMiniAppEntity.getExtraData() == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(navigateToMiniAppEntity.getExtraData());
        }
        String strJump2Game = ((MoreGameManager) appContext.getService(MoreGameManager.class)).jump2Game(navigateToMiniAppEntity.getLocation(), navigateToMiniAppEntity.getAppId(), navigateToMiniAppEntity.getVersionType(), navigateToMiniAppEntity.getQuery(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("callMGNavTo: resp ");
            sb.append(strJump2Game);
            BdpLogger.d("_MG_C.api", StringBuilderCache.release(sb));
        }
        if (MGUtil.getResFromMsg(strJump2Game)) {
            return new CallMGNavToResult(true, null);
        }
        return new CallMGNavToResult(true, strJump2Game.replace("fail: ", ""));
    }
}
