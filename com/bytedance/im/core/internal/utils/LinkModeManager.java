package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.client.GetUserMsgParams;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.RecentLinkConfig;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class LinkModeManager extends MultiInstanceBaseObject {
    public volatile boolean a;
    public volatile boolean b;
    public volatile boolean c;
    public volatile int d;

    public final int i3() {
        this.d = getOptions().recentLinkConfig.enable;
        return this.d;
    }

    public final void g3() {
        if (!this.a && !this.c) {
            this.a = true;
            execute("LinkModeManager_afterPullMixLink", new ITaskRunnable<Boolean>() { // from class: com.bytedance.im.core.internal.utils.LinkModeManager.1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Boolean LJLJLLL() {
                    LinkModeManager linkModeManager = LinkModeManager.this;
                    int iI3 = linkModeManager.i3();
                    RecentLinkConfig recentLinkConfig = linkModeManager.getOptions().recentLinkConfig;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LinkModeManager migrateRecent, mode:");
                    sb.append(iI3);
                    sb.append(", config:");
                    sb.append(recentLinkConfig);
                    linkModeManager.logi(StringBuilderCache.release(sb));
                    if (iI3 == 1) {
                        linkModeManager.loge("LinkModeManager migrateRecent pulled mix on recent mode!!!");
                        return null;
                    }
                    if (recentLinkConfig.enable == 0) {
                        linkModeManager.logi("LinkModeManager migrateRecent config mix");
                        return null;
                    }
                    if (recentLinkConfig.baseIndexV2 <= 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("LinkModeManager migrateRecent baseIndexV2 invalid:");
                        sb2.append(recentLinkConfig.baseIndexV2);
                        linkModeManager.loge(StringBuilderCache.release(sb2));
                        return null;
                    }
                    int[] iArrC1 = linkModeManager.getCommonUtil().c1();
                    if (recentLinkConfig.migrateAtLeastOneInbox) {
                        for (int i : iArrC1) {
                            long jJ2 = linkModeManager.getSPUtils().j2(i);
                            long jL3 = linkModeManager.getSPUtils().l3(i);
                            if (jJ2 > 0 || jL3 > 0) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("LinkModeManager migrateRecent version found, use recentMode:");
                                sb3.append(i);
                                sb3.append(", version:");
                                sb3.append(jJ2);
                                linkModeManager.logi(StringBuilderCache.release(sb3));
                            }
                        }
                        linkModeManager.logi("LinkModeManager migrateRecent version found nothing!");
                        return null;
                    }
                    for (int i2 : iArrC1) {
                        long jJ22 = linkModeManager.getSPUtils().j2(i2);
                        if (jJ22 <= 0) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("LinkModeManager migrateRecent version illegal, inbox:");
                            sb4.append(i2);
                            sb4.append(", version:");
                            sb4.append(jJ22);
                            linkModeManager.loge(StringBuilderCache.release(sb4));
                            return null;
                        }
                        long jL32 = linkModeManager.getSPUtils().l3(i2);
                        if (jL32 <= 0) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("LinkModeManager migrateRecent cmd_index illegal, inbox:");
                            sb5.append(i2);
                            sb5.append(", cmdIndex:");
                            sb5.append(jL32);
                            linkModeManager.loge(StringBuilderCache.release(sb5));
                            return null;
                        }
                    }
                    linkModeManager.logi("LinkModeManager migrateRecent start to migrate");
                    linkModeManager.b = true;
                    linkModeManager.getSPUtils().o4(recentLinkConfig.baseIndexV2);
                    linkModeManager.j3(1);
                    for (int i3 : iArrC1) {
                        linkModeManager.getIMHandlerCenter().getRecentAndCmdMessage(i3, 9);
                    }
                    linkModeManager.c = true;
                    linkModeManager.b = false;
                    linkModeManager.getIMPerfMonitor().K3(1, recentLinkConfig);
                    linkModeManager.logi("LinkModeManager migrateRecent migrate success");
                    return null;
                }
            }, new ITaskCallback<Boolean>() { // from class: com.bytedance.im.core.internal.utils.LinkModeManager.2
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Boolean bool) {
                    LinkModeManager.this.a = false;
                }
            }, getExecutorFactory().LLIILII());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkModeManager afterPullMixLink checking or ever migrated, isChecking:");
        sb.append(this.a);
        sb.append(", isEverMigrated:");
        sb.append(this.c);
        logi(StringBuilderCache.release(sb));
    }

    public final void h3() {
        if (!this.a && !this.c) {
            this.a = true;
            execute("LinkModeManager_afterPullRecentLink", new ITaskRunnable<Boolean>() { // from class: com.bytedance.im.core.internal.utils.LinkModeManager.3
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Boolean LJLJLLL() {
                    LinkModeManager linkModeManager = LinkModeManager.this;
                    int iI3 = linkModeManager.i3();
                    RecentLinkConfig recentLinkConfig = linkModeManager.getOptions().recentLinkConfig;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LinkModeManager migrateMix, mode:");
                    sb.append(iI3);
                    sb.append(", config:");
                    sb.append(recentLinkConfig);
                    linkModeManager.logi(StringBuilderCache.release(sb));
                    if (iI3 == 0) {
                        linkModeManager.loge("LinkModeManager migrateMix pulled recent on mix mode!!!");
                        return null;
                    }
                    if (recentLinkConfig.enable == 1) {
                        linkModeManager.logi("LinkModeManager migrateMix config recent");
                        return null;
                    }
                    linkModeManager.logi("LinkModeManager migrateMix start to migrate");
                    linkModeManager.b = true;
                    linkModeManager.getIMPerfMonitor().K3(0, recentLinkConfig);
                    if (recentLinkConfig.fallbackStrategy == RecentLinkConfig.FALLBACK_CLEAR) {
                        linkModeManager.logi("LinkModeManager migrateMixClear start");
                        linkModeManager.getIMClient().logout("LinkModeManager_migrateMixClear");
                        linkModeManager.getSPUtils().i3(null);
                        linkModeManager.getIMDBHelper().deleteDatabase("migrateMixClear");
                        linkModeManager.getIMClient().login("LinkModeManager_migrateMixClear", IMEnum.LoginSdkSource.INTERNAL);
                        linkModeManager.logi("LinkModeManager migrateMixClear end");
                    } else {
                        linkModeManager.logi("LinkModeManager migrateMixNormal start");
                        int[] iArrC1 = linkModeManager.getCommonUtil().c1();
                        linkModeManager.j3(0);
                        for (int i : iArrC1) {
                            long jQ3 = linkModeManager.getSPUtils().q3(i);
                            SPUtils sPUtils = linkModeManager.getSPUtils();
                            String strE4 = sPUtils.e4(i, "msg_by_user_cursor_in_recent");
                            long j = sPUtils.a.getLong(strE4, -1L);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("IMSDK_SPUtils SPUtils getMixCursorInRecentMode, key:");
                            sb2.append(strE4);
                            sb2.append(", cursor:");
                            sb2.append(j);
                            sPUtils.logi(StringBuilderCache.release(sb2));
                            if (j > 0 && j > jQ3) {
                                linkModeManager.getSPUtils().v4(i, j);
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("LinkModeManager migrateMixNormal for inbox:");
                            sb3.append(i);
                            sb3.append(", oldCursor:");
                            sb3.append(jQ3);
                            sb3.append(", cursor:");
                            sb3.append(j);
                            linkModeManager.logi(StringBuilderCache.release(sb3));
                            linkModeManager.getIMHandlerCenter().getMessageByUser(i, new GetUserMsgParams.Builder(9).build());
                        }
                        linkModeManager.logi("LinkModeManager migrateMixNormal end");
                    }
                    linkModeManager.c = true;
                    linkModeManager.b = false;
                    linkModeManager.logi("LinkModeManager migrateMix migrate end");
                    return null;
                }
            }, new ITaskCallback<Boolean>() { // from class: com.bytedance.im.core.internal.utils.LinkModeManager.4
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Boolean bool) {
                    LinkModeManager.this.a = false;
                }
            }, getExecutorFactory().LLIILII());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkModeManager afterPullMixLink checking or ever migrated, isCheck:");
        sb.append(this.a);
        sb.append(", isEverMigrated:");
        sb.append(this.c);
        logi(StringBuilderCache.release(sb));
    }

    public LinkModeManager(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.d = -1;
    }

    public final void j3(int i) {
        if (i != 0 && i != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LinkModeManager setLinkMode invalid:");
            sb.append(i);
            loge(StringBuilderCache.release(sb));
            return;
        }
        SPUtils sPUtils = getSPUtils();
        sPUtils.getClass();
        sPUtils.a.putInt(sPUtils.f4("current_link_mode"), i);
        this.d = i;
    }
}
