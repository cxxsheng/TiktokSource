package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand;

import X.C0ZHL;
import X.C517580KBl;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.SyncBiz;
import com.bytedance.sync.interfaze.ISyncClient;
import com.bytedance.sync.interfaze.OnDataUpdateListener;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand.commandstrategy.CommandStrategy;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand.commandstrategy.ShowTipsCommand;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes20.dex */
public final class SearchAiByteSyncCommandModule extends BaseModule {
    public final Set<CommandStrategy> d = new LinkedHashSet();
    public final Gson e;
    public ISyncClient f;

    public SearchAiByteSyncCommandModule() {
        Gson gson = GsonHolder.LIZIZ().getGson();
        Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
        this.e = gson;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        ISyncClient iSyncClient = this.f;
        if (iSyncClient != null) {
            iSyncClient.remove();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        FragmentActivity fragmentActivity = moduleContext.LIZJ;
        C517580KBl.LIZ(fragmentActivity);
        this.d.addAll(SetsKt__SetsJVMKt.setOf(new ShowTipsCommand(fragmentActivity, (RecyclerView) moduleContext.LIZJ.findViewById(R.id._9e_res_0x7f0a05dd))));
        SyncBiz.Builder builder = new SyncBiz.Builder(134L);
        builder.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.0hcF
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                CommandStrategy commandStrategy = null;
                try {
                    Gson gson = this.a.e;
                    byte[] data2 = data.data;
                    Intrinsics.checkNotNullExpressionValue(data2, "data");
                    C1215120hcJ c1215120hcJ = (C1215120hcJ) gson.fromJson(new String(data2, Charsets.UTF_8), C1215120hcJ.class);
                    if (c1215120hcJ != null) {
                        Iterator<CommandStrategy> it = this.a.d.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            CommandStrategy next = it.next();
                            int code = next.LIZIZ().getCode();
                            Integer numLIZ = c1215120hcJ.LIZ();
                            if (numLIZ != null && code == numLIZ.intValue()) {
                                commandStrategy = next;
                                break;
                            }
                        }
                        CommandStrategy commandStrategy2 = commandStrategy;
                        if (commandStrategy2 != null) {
                            commandStrategy2.LIZ(c1215120hcJ);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.synccommand.SearchAiByteSyncCommandModule$onAllModulesAttached$receiveSearchStreamData$1", "odu", "java/lang/Exception", ProfileManager.VERSION);
                    Ensure.ensureNotReachHere(e);
                }
            }
        });
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new SearchAiByteSyncCommandModule$onAllModulesAttached$1(this, builder.build(), null), 3, null);
    }
}
