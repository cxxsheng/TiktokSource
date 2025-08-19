package com.ss.android.ugc.aweme.lancet.ssretrofitchain;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.account.experiment.PassportErrorInterceptRefactorExp;

/* loaded from: classes13.dex */
public class ChainManagerUtils {
    public static ChainNode initChainManager() {
        ChainNode nonMainlandVerifyNode;
        ChainNode antiCrawlerNode = new AntiCrawlerNode(new VerifyCodeNode(null));
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (ToolUtils.isMainProcess(appContextManager.getApplicationContext())) {
            AddResponseParamNode addResponseParamNode = new AddResponseParamNode(antiCrawlerNode);
            if (PassportErrorInterceptRefactorExp.LIZ()) {
                nonMainlandVerifyNode = new NonMainlandVerifyNodeV2(addResponseParamNode);
            } else {
                nonMainlandVerifyNode = new NonMainlandVerifyNode(addResponseParamNode);
            }
            antiCrawlerNode = new LogoutNode(nonMainlandVerifyNode);
        }
        ChainNode userBannedNode = new UserBannedNode(new SecUidBannedNode(antiCrawlerNode));
        if (!appContextManager.isDouyinOS()) {
            userBannedNode = ForceUpdateNode.inst(userBannedNode);
        }
        return new ServerTimeNode(userBannedNode);
    }
}
