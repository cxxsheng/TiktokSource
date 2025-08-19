package com.ss.android.ugc.aweme.specact.common;

import X.InterfaceC2309991FNi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.IUGLogger;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CampaignCommonServiceImpl implements ICampaignCommonService {
    public static volatile CampaignCommonServiceImpl LIZ;

    public static CampaignCommonServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (CampaignCommonServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CampaignCommonServiceImpl();
                }
            }
        }
        return LIZ;
    }

    static {
        new Object() { // from class: X.1FNe
        };
    }

    @Override // com.ss.android.ugc.aweme.specact.common.ICampaignCommonService
    public final void init() {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.setLogger(new InterfaceC2309991FNi() { // from class: X.0p5A
            @Override // X.InterfaceC2309991FNi
            public final void e(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALog.e(tag, msg);
            }

            @Override // X.InterfaceC2309991FNi
            public final void i(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALog.i(tag, msg);
            }

            @Override // X.InterfaceC2309991FNi
            public final void v(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALog.v(tag, msg);
            }

            @Override // X.InterfaceC2309991FNi
            public final void w(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALog.w(tag, msg);
            }

            @Override // X.InterfaceC2309991FNi
            public final void e(String tag, String msg, Throwable tr) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(tr, "tr");
                ALog.e(tag, msg, tr);
            }

            @Override // X.InterfaceC2309991FNi
            public final void w(String tag, String msg, Throwable tr) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(tr, "tr");
                ALog.w(tag, msg, tr);
            }
        });
        campaignLogger.setUgLogger(new InterfaceC2309991FNi() { // from class: X.1BgC
            public final IUGLogger LIZ = LocalTest.get().getUGLogger();

            @Override // X.InterfaceC2309991FNi
            public final void e(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                IUGLogger iUGLogger = this.LIZ;
                if (iUGLogger != null) {
                    iUGLogger.e(tag, msg);
                }
            }

            @Override // X.InterfaceC2309991FNi
            public final void i(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                IUGLogger iUGLogger = this.LIZ;
                if (iUGLogger != null) {
                    iUGLogger.i(tag, msg);
                }
            }

            @Override // X.InterfaceC2309991FNi
            public final void v(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                IUGLogger iUGLogger = this.LIZ;
                if (iUGLogger != null) {
                    iUGLogger.v(tag, msg);
                }
            }

            @Override // X.InterfaceC2309991FNi
            public final void w(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                IUGLogger iUGLogger = this.LIZ;
                if (iUGLogger != null) {
                    iUGLogger.w(tag, msg);
                }
            }

            @Override // X.InterfaceC2309991FNi
            public final void e(String tag, String msg, Throwable tr) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(tr, "tr");
                IUGLogger iUGLogger = this.LIZ;
                if (iUGLogger != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("msg: ");
                    sb.append(msg);
                    sb.append(" tr: ");
                    sb.append(tr);
                    iUGLogger.e(tag, StringBuilderCache.release(sb));
                }
            }

            @Override // X.InterfaceC2309991FNi
            public final void w(String tag, String msg, Throwable tr) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(tr, "tr");
                IUGLogger iUGLogger = this.LIZ;
                if (iUGLogger != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("msg: ");
                    sb.append(msg);
                    sb.append(" tr: ");
                    sb.append(tr);
                    iUGLogger.w(tag, StringBuilderCache.release(sb));
                }
            }
        });
        try {
            TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.com.cam41", "intim4man", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("CampaignCommonService", "Exception when init TimerManager");
        }
    }
}
