package com.bytedance.ies.ugc.aweme.cube.api.model;

import O.O;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.utils.UriParser;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class GeckoInfo {
    public static final Companion Companion = new Companion();
    public final String bundle;
    public final String channel;

    private Object[] getObjects() {
        return new Object[]{this.channel, this.bundle};
    }

    public final GeckoInfo copy(String channel, String bundle) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return new GeckoInfo(channel, bundle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GeckoInfo) {
            return CheckNpe.checkEqual(((GeckoInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GeckoInfo:%s,%s", getObjects());
    }

    public final String getBundle() {
        return this.bundle;
    }

    public final String getChannel() {
        return this.channel;
    }

    public static final class Companion {
        private final String getLynxBundleByQuery(Uri uri) {
            Object objCreateFailure;
            try {
                objCreateFailure = uri.getQueryParameter("bundle");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.api.mo.gec4", "glybunbq", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            return (String) objCreateFailure;
        }

        private final String getLynxChannelByQuery(Uri uri) {
            Object objCreateFailure;
            try {
                objCreateFailure = uri.getQueryParameter("channel");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.api.mo.gec4", "glycha2bq", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            return (String) objCreateFailure;
        }

        private final GeckoModel parseGeckoModel(Uri uri) {
            Object objCreateFailure;
            String path;
            Object obj = null;
            try {
                String queryParameter = uri.getQueryParameter("surl");
                if (queryParameter != null && (path = Uri.parse(queryParameter).getPath()) != null) {
                    objCreateFailure = UriParser.INSTANCE.parseChannelBundleByPrefix(queryParameter, GeckoXAdapter.Companion.getPrefixAsGeckoCDN(path));
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.api.mo.gec4", "pagecmod", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (GeckoModel) obj;
        }

        public final GeckoInfo parse(String str) {
            boolean z;
            Object objCreateFailure;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                z = false;
            } else {
                z = true;
            }
            Object obj = null;
            if (z) {
                return null;
            }
            try {
                objCreateFailure = GeckoInfo.Companion.parseUri(Uri.parse(str));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.api.mo.gec4", "pa", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl == null) {
                obj = objCreateFailure;
            } else {
                ALog.e("Cube", O.C("parse GeckoInfo failed lynxSchema:", str), thM1869exceptionOrNullimpl);
            }
            return (GeckoInfo) obj;
        }

        public final GeckoInfo parseUri(Uri uri) {
            Object objCreateFailure;
            GeckoModel geckoModel;
            Object obj = null;
            if (uri == null) {
                return null;
            }
            try {
                Companion companion = GeckoInfo.Companion;
                String lynxChannelByQuery = companion.getLynxChannelByQuery(uri);
                String lynxBundleByQuery = companion.getLynxBundleByQuery(uri);
                if (lynxChannelByQuery == null || lynxChannelByQuery.length() == 0) {
                    geckoModel = companion.parseGeckoModel(uri);
                    if (geckoModel != null) {
                        lynxChannelByQuery = geckoModel.getChannel();
                    } else {
                        lynxChannelByQuery = null;
                    }
                } else {
                    geckoModel = null;
                }
                if (lynxBundleByQuery == null || lynxBundleByQuery.length() == 0) {
                    if (geckoModel == null && (geckoModel = companion.parseGeckoModel(uri)) == null) {
                        lynxBundleByQuery = null;
                    } else {
                        lynxBundleByQuery = geckoModel.getBundle();
                    }
                }
                if (lynxChannelByQuery == null) {
                    lynxChannelByQuery = "";
                }
                if (lynxBundleByQuery == null) {
                    lynxBundleByQuery = "";
                }
                objCreateFailure = new GeckoInfo(lynxChannelByQuery, lynxBundleByQuery);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.api.mo.gec4", "pauri", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl == null) {
                obj = objCreateFailure;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parse GeckoInfo failed lynxSchema:");
                sb.append(uri);
                ALog.e("Cube", StringBuilderCache.release(sb), thM1869exceptionOrNullimpl);
            }
            return (GeckoInfo) obj;
        }
    }

    public GeckoInfo(String channel, String bundle) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.channel = channel;
        this.bundle = bundle;
    }
}
