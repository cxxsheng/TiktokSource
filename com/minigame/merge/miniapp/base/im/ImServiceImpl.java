package com.minigame.merge.miniapp.base.im;

import X.C277650Ang;
import X.C491430J8w;
import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinChatGroupCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.im.ImService;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ImServiceImpl extends ImService {
    public static final C491430J8w Companion = new Object() { // from class: X.0J8w
    };
    public static final CopyOnWriteArrayList<Object> cacheContactDataList = new CopyOnWriteArrayList<>();

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.im.ImService
    public List<Object> getRecentContactCache() {
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get cache recent contact, size = ");
            sb.append(cacheContactDataList.size());
            BdpLogger.d("ImServiceImpl", StringBuilderCache.release(sb));
        }
        return CollectionsKt___CollectionsKt.toList(cacheContactDataList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.im.ImService
    public boolean joinChatGroup(JoinChatGroupCallback joinChatGroupCallback) {
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        boolean zIsGame = false;
        if (bdpAwemeService == null || getAppContext().getCurrentActivity() == null) {
            return false;
        }
        Activity currentActivity = getAppContext().getCurrentActivity();
        String appId = getAppContext().getAppInfo().getAppId();
        Intrinsics.checkNotNull(appId);
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            zIsGame = schemeInfo.isGame();
        }
        return bdpAwemeService.joinChatGroup(currentActivity, appId, zIsGame, joinChatGroupCallback);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.im.ImService
    public void loadRecentContact(final Function1<? super List<? extends Object>, Unit> onSuccess, final Function1<? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).loadRecentContact(new Function1<List<?>, Unit>() { // from class: com.minigame.merge.miniapp.base.im.ImServiceImpl.loadRecentContact.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<?> list) {
                List<?> it = list;
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load recent contact success,  size = ");
                    sb.append(it.size());
                    BdpLogger.d("ImServiceImpl", StringBuilderCache.release(sb));
                }
                CopyOnWriteArrayList<Object> copyOnWriteArrayList = ImServiceImpl.cacheContactDataList;
                copyOnWriteArrayList.clear();
                copyOnWriteArrayList.addAll(it);
                Function1<List<? extends Object>, Unit> function1 = onSuccess;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                function1.invoke(CollectionsKt___CollectionsKt.filterNotNull(CollectionsKt___CollectionsKt.toList(it)));
                return Unit.INSTANCE;
            }
        }, new Function1<String, Unit>() { // from class: com.minigame.merge.miniapp.base.im.ImServiceImpl.loadRecentContact.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                String it = str;
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load recent contact fail,  errMsg:");
                    sb.append(it);
                    BdpLogger.d("ImServiceImpl", StringBuilderCache.release(sb));
                }
                Function1<String, Unit> function1 = onFail;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                function1.invoke(it);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        super.stateChanged(source, event);
        int i = C277650Ang.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                cacheContactDataList.clear();
                return;
            }
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Function0<Unit>() { // from class: com.minigame.merge.miniapp.base.im.ImServiceImpl.stateChanged.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                ImServiceImpl.this.loadRecentContact((C01801) new Function1<List<? extends Object>, Unit>() { // from class: com.minigame.merge.miniapp.base.im.ImServiceImpl.stateChanged.1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Object> list) {
                        List<? extends Object> it = list;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (DebugUtil.DEBUG) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("preload recent contact success, size: ");
                            sb.append(it.size());
                            BdpLogger.d("ImServiceImpl", StringBuilderCache.release(sb));
                        }
                        return Unit.INSTANCE;
                    }
                }, (AnonymousClass2) new Function1<String, Unit>() { // from class: com.minigame.merge.miniapp.base.im.ImServiceImpl.stateChanged.1.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        String it = str;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (DebugUtil.DEBUG) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("preload recent contact fail, errMsg: ");
                            sb.append(it);
                            BdpLogger.e("ImServiceImpl", StringBuilderCache.release(sb));
                        }
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }
}
