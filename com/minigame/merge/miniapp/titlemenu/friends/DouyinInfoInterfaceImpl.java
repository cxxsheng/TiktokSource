package com.minigame.merge.miniapp.titlemenu.friends;

import com.byted.mgl.merge.service.api.aweme.AwemeHomePageCaptionListener;
import com.byted.mgl.merge.service.api.aweme.AwemeHomePageSideBarEntryAnimListener;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public class DouyinInfoInterfaceImpl implements IDouyinInfoInterface {
    @Override // com.minigame.merge.miniapp.titlemenu.friends.IDouyinInfoInterface
    public String getGameDetailSchema(String str) {
        return ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).getGameDetailSchema(str);
    }

    @Override // com.minigame.merge.miniapp.titlemenu.friends.IDouyinInfoInterface
    public void tryShowEntranceCaption(String str, final IpcBaseCallback<String> ipcBaseCallback) {
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).tryShowEntranceCaption(str, new AwemeHomePageCaptionListener() { // from class: X.0vj8
            @Override // com.byted.mgl.merge.service.api.aweme.AwemeHomePageCaptionListener
            public final void success() {
                ipcBaseCallback.onResponse(0, "", null);
            }

            @Override // com.byted.mgl.merge.service.api.aweme.AwemeHomePageCaptionListener
            public final void fail(Integer num, String str2) {
                int iIntValue;
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (num == null) {
                    iIntValue = -1;
                } else {
                    iIntValue = num.intValue();
                }
                ipcBaseCallback2.onResponse(iIntValue, str2, str2);
            }
        });
    }

    @Override // com.minigame.merge.miniapp.titlemenu.friends.IDouyinInfoInterface
    public void getAwemeFriendsList(final String str, final int i, final IpcBaseCallback<String> ipcBaseCallback) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0vvv
            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                int i2 = i;
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                JSONArray jSONArrayFetchAwemeFriendsList = ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).fetchAwemeFriendsList(str2, i2);
                if (jSONArrayFetchAwemeFriendsList == null) {
                    jSONArrayFetchAwemeFriendsList = new JSONArray();
                }
                ipcBaseCallback2.onResponse(100, null, jSONArrayFetchAwemeFriendsList.toString());
            }
        });
    }

    @Override // com.minigame.merge.miniapp.titlemenu.friends.IDouyinInfoInterface
    public void tryShowEntranceBubble(String str, String str2, final IpcBaseCallback<String> ipcBaseCallback) {
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).tryShowEntranceBubble(str, str2, new AwemeHomePageCaptionListener() { // from class: X.0vj7
            @Override // com.byted.mgl.merge.service.api.aweme.AwemeHomePageCaptionListener
            public final void success() {
                ipcBaseCallback.onResponse(0, "success", "");
            }

            @Override // com.byted.mgl.merge.service.api.aweme.AwemeHomePageCaptionListener
            public final void fail(Integer num, String str3) {
                if (num != null) {
                    ipcBaseCallback.onResponse(num.intValue(), "fail", "");
                } else {
                    ipcBaseCallback.onResponse(-1, "fail", "");
                }
            }
        });
    }

    @Override // com.minigame.merge.miniapp.titlemenu.friends.IDouyinInfoInterface
    public void tryShowEntranceGuideAnim(String str, String str2, final IpcBaseCallback<String> ipcBaseCallback) {
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).tryShowEntranceGuideAnim(str, str2, new AwemeHomePageSideBarEntryAnimListener() { // from class: X.0vj5
            @Override // com.byted.mgl.merge.service.api.aweme.AwemeHomePageSideBarEntryAnimListener
            public final void onShowCancel() {
                ipcBaseCallback.onResponse(1, "onShowCancel", "");
            }

            @Override // com.byted.mgl.merge.service.api.aweme.AwemeHomePageSideBarEntryAnimListener
            public final void onShowEnd() {
                ipcBaseCallback.onResponse(0, "onShowCancel", "");
            }

            @Override // com.byted.mgl.merge.service.api.aweme.AwemeHomePageSideBarEntryAnimListener
            public final void onShowStart() {
                ipcBaseCallback.onResponse(2, "onShowStart", "");
            }

            @Override // com.byted.mgl.merge.service.api.aweme.AwemeHomePageSideBarEntryAnimListener
            public final void onShowFailed(String str3) {
                ipcBaseCallback.onResponse(-1, str3, str3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryShowEntranceGuideAnim:");
                sb.append(str3);
                BdpLogger.e("DouyinInfoInterfaceImpl", StringBuilderCache.release(sb));
            }
        });
    }
}
