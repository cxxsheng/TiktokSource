package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FlashbackSchemaInfo {
    public static final Companion Companion = new Companion();
    public final boolean hasAweme;
    public final boolean needVerifyAuthorization;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.hasAweme), Boolean.valueOf(this.needVerifyAuthorization)};
    }

    public final FlashbackSchemaInfo copy(boolean z, boolean z2) {
        return new FlashbackSchemaInfo(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FlashbackSchemaInfo) {
            return CheckNpe.checkEqual(((FlashbackSchemaInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FlashbackSchemaInfo:%s,%s", getObjects());
    }

    public final boolean getHasAweme() {
        return this.hasAweme;
    }

    public final boolean getNeedVerifyAuthorization() {
        return this.needVerifyAuthorization;
    }

    public static final class Companion {
        public final FlashbackSchemaInfo toFlashbackSchemaInfo(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start toPlayerLaunchConfig. uri=");
            sb.append(str);
            ALog.d("Tools-Client.album.memories", StringBuilderCache.release(sb));
            try {
                Uri uri = Uri.parse(str);
                if (uri == null) {
                    return null;
                }
                return new FlashbackSchemaInfo(Intrinsics.areEqual(uri.getQueryParameter("has_aweme"), ProfileManager.VERSION), Intrinsics.areEqual(uri.getQueryParameter("verify_authorization"), ProfileManager.VERSION));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.so.mem1.sha34.mo.fla31", "tfla3sci", "java/lang/Exception", ProfileManager.VERSION);
                ALog.d("Tools-Client.album.memories", "uri parse error");
                return null;
            }
        }
    }

    public FlashbackSchemaInfo(boolean z, boolean z2) {
        this.hasAweme = z;
        this.needVerifyAuthorization = z2;
    }
}
