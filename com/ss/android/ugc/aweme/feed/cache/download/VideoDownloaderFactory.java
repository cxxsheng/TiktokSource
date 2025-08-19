package com.ss.android.ugc.aweme.feed.cache.download;

import X.C0I8F;
import X.C0I8G;
import bolts.Task;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.FeedCacheMdlDownloadSize;
import com.ss.android.ugc.aweme.experiment.FeedCacheSupportMdl;
import com.ss.android.ugc.aweme.feed.cache.loader.store.inspector.MDLDownloadRecorder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.PreloadType;
import com.ss.android.ugc.aweme.video.preload.model.PreloadTaskInfo;
import com.ss.android.ugc.playerkit.model.ExCacheDir;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class VideoDownloaderFactory {
    public static C0I8G LIZ(int i) {
        Keva.getRepo("feed_cache_download_option").storeInt("option", i);
        if (i == 0) {
            return new C0I8F(null, 7);
        }
        if (i == 2) {
            return new C0I8G() { // from class: X.13Rn
                @Override // X.C0I8G
                public final void LIZ(final Aweme aweme, Function1<? super Boolean, Unit> callback) {
                    long jLIZ;
                    PreloadTaskInfo.Priority priority;
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    Task.callInBackground(CallableC407201bP.a);
                    SimVideoUrlModel simVideoUrlModelLIZJ = C13S7.LIZJ(null, aweme);
                    if (simVideoUrlModelLIZJ == null) {
                        return;
                    }
                    simVideoUrlModelLIZJ.setSubTag("feed_cache");
                    MDLDownloadRecorder mDLDownloadRecorder = MDLDownloadRecorder.LIZ;
                    String aid = aweme.getAid();
                    synchronized (mDLDownloadRecorder) {
                        if (aid != null) {
                            MDLDownloadRecorder.LIZJ.add(aid);
                            mDLDownloadRecorder.LIZIZ().storeInt(aid, 1);
                        }
                    }
                    IVideoPreloadManager iVideoPreloadManagerLIZ = C13J7.LIZ();
                    if (FeedCacheMdlDownloadSize.LIZ() == -1) {
                        jLIZ = Long.MAX_VALUE;
                    } else {
                        long j = 1024;
                        jLIZ = FeedCacheMdlDownloadSize.LIZ() * j * j;
                    }
                    if (FeedCacheSupportMdl.LIZ(2)) {
                        priority = PreloadTaskInfo.Priority.PRELOAD_TASK_PRIORITY_HIGH;
                    } else if (FeedCacheSupportMdl.LIZ(4)) {
                        priority = PreloadTaskInfo.Priority.PRELOAD_TASK_PRIORITY_DEFAULT;
                    } else {
                        priority = PreloadTaskInfo.Priority.PRELOAD_TASK_PRIORITY_LOW;
                    }
                    ExCacheDir exCacheDir = ExCacheDir.ColdStartCache;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("feed_cache.");
                    sb.append(simVideoUrlModelLIZJ.getSourceId());
                    iVideoPreloadManagerLIZ.LIZIZ(simVideoUrlModelLIZJ, new PreloadTaskInfo(jLIZ, priority, new C13RX(exCacheDir, StringBuilderCache.release(sb)), new InterfaceC20069313Xs() { // from class: X.02AI
                        @Override // X.InterfaceC20069313Xs
                        public final void LIZ(int i2, long j2, long j3, String str) {
                        }

                        @Override // X.InterfaceC20069313Xs
                        public final void LIZIZ(int i2, String str, String str2, long j2, long j3, int i3, int i4) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onPreloadCallBack: ");
                            sb2.append(i2);
                            StringBuilderCache.release(sb2);
                            String aid2 = null;
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        MDLDownloadRecorder mDLDownloadRecorder2 = MDLDownloadRecorder.LIZ;
                                        Aweme aweme2 = aweme;
                                        if (aweme2 != null) {
                                            aid2 = aweme2.getAid();
                                        }
                                        mDLDownloadRecorder2.LIZLLL(aid2);
                                        Task.callInBackground(new CallableC407401bR(-5));
                                        return;
                                    }
                                    return;
                                }
                                MDLDownloadRecorder mDLDownloadRecorder3 = MDLDownloadRecorder.LIZ;
                                Aweme aweme3 = aweme;
                                if (aweme3 != null) {
                                    aid2 = aweme3.getAid();
                                }
                                mDLDownloadRecorder3.LIZLLL(aid2);
                                Task.callInBackground(new CallableC407401bR(-4));
                                return;
                            }
                            MDLDownloadRecorder mDLDownloadRecorder4 = MDLDownloadRecorder.LIZ;
                            Aweme aweme4 = aweme;
                            if (aweme4 != null) {
                                aid2 = aweme4.getAid();
                            }
                            synchronized (mDLDownloadRecorder4) {
                                if (aid2 != null) {
                                    mDLDownloadRecorder4.LIZIZ().storeInt(aid2, 2);
                                }
                            }
                            Task.callInBackground(CallableC407301bQ.a);
                        }
                    }));
                    callback.invoke(Boolean.TRUE);
                }
            };
        }
        if (i == 4) {
            return new C0I8G() { // from class: X.13Ro
                @Override // X.C0I8G
                public final void LIZ(final Aweme aweme, Function1<? super Boolean, Unit> callback) {
                    long jLIZ;
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    Task.callInBackground(CallableC407201bP.a);
                    SimVideoUrlModel simVideoUrlModelLIZJ = C13S7.LIZJ(null, aweme);
                    if (simVideoUrlModelLIZJ == null) {
                        return;
                    }
                    simVideoUrlModelLIZJ.setSubTag("feed_cache");
                    MDLDownloadRecorder mDLDownloadRecorder = MDLDownloadRecorder.LIZ;
                    String aid = aweme.getAid();
                    synchronized (mDLDownloadRecorder) {
                        if (aid != null) {
                            MDLDownloadRecorder.LIZJ.add(aid);
                            mDLDownloadRecorder.LIZIZ().storeInt(aid, 1);
                        }
                    }
                    IVideoPreloadManager iVideoPreloadManagerLIZ = C13J7.LIZ();
                    if (FeedCacheMdlDownloadSize.LIZ() == -1) {
                        jLIZ = Long.MAX_VALUE;
                    } else {
                        long j = 1024;
                        jLIZ = FeedCacheMdlDownloadSize.LIZ() * j * j;
                    }
                    iVideoPreloadManagerLIZ.LJJLIIIJILLIZJL(simVideoUrlModelLIZJ, jLIZ, new PreloadType() { // from class: X.13Rp
                        {
                            ExCacheDir exCacheDir = ExCacheDir.ColdStartCache;
                        }
                    }, new InterfaceC20069313Xs() { // from class: X.02AH
                        @Override // X.InterfaceC20069313Xs
                        public final void LIZ(int i2, long j2, long j3, String str) {
                        }

                        @Override // X.InterfaceC20069313Xs
                        public final void LIZIZ(int i2, String str, String str2, long j2, long j3, int i3, int i4) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onPreloadCallBack: ");
                            sb.append(i2);
                            StringBuilderCache.release(sb);
                            String aid2 = null;
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    if (i2 == 5) {
                                        MDLDownloadRecorder mDLDownloadRecorder2 = MDLDownloadRecorder.LIZ;
                                        Aweme aweme2 = aweme;
                                        if (aweme2 != null) {
                                            aid2 = aweme2.getAid();
                                        }
                                        mDLDownloadRecorder2.LIZLLL(aid2);
                                        Task.callInBackground(new CallableC407401bR(-5));
                                        return;
                                    }
                                    return;
                                }
                                MDLDownloadRecorder mDLDownloadRecorder3 = MDLDownloadRecorder.LIZ;
                                Aweme aweme3 = aweme;
                                if (aweme3 != null) {
                                    aid2 = aweme3.getAid();
                                }
                                mDLDownloadRecorder3.LIZLLL(aid2);
                                Task.callInBackground(new CallableC407401bR(-4));
                                return;
                            }
                            MDLDownloadRecorder mDLDownloadRecorder4 = MDLDownloadRecorder.LIZ;
                            Aweme aweme4 = aweme;
                            if (aweme4 != null) {
                                aid2 = aweme4.getAid();
                            }
                            synchronized (mDLDownloadRecorder4) {
                                if (aid2 != null) {
                                    mDLDownloadRecorder4.LIZIZ().storeInt(aid2, 2);
                                }
                            }
                            Task.callInBackground(CallableC407301bQ.a);
                        }
                    });
                    callback.invoke(Boolean.TRUE);
                }
            };
        }
        if (i == 3) {
            return new C0I8F(AFLambdaS356S0000000_4.get$arr$(283), 3);
        }
        return new C0I8G() { // from class: X.0I8H
            @Override // X.C0I8G
            public final void LIZ(Aweme aweme, Function1<? super Boolean, Unit> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                callback.invoke(Boolean.TRUE);
            }
        };
    }
}
