package com.ss.android.ugc.aweme.memories.cloudAlbum;

import X.C0GFX;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.CloudAlbumUploadStatus;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CloudAlbumManager {
    public static String LIZJ;
    public static boolean LIZLLL;
    public static final CloudAlbumManager LIZ = new CloudAlbumManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(290));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(215));
    public static final TokenCert LJFF = TokenCert.Companion.with("bpea-permission_tools_cloud_album_profile");

    public static void LIZ() {
        LIZJ = null;
        LIZLLL = false;
        IExternalService.Companion.asyncSpi(null).execute(AFLambdaS365S0000000_12.get$arr$(486));
    }

    public static Boolean LIZIZ() {
        ICloudAlbumService iCloudAlbumServiceCloudAlbumService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).cloudAlbumService();
        String secUid = AccountProxyService.userService().getCurUser().getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        return iCloudAlbumServiceCloudAlbumService.getCloudAlbumSetting(secUid);
    }

    public static boolean LIZJ() {
        if (!Intrinsics.areEqual(LIZIZ(), Boolean.TRUE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[CloudAlbumManager] needShowCloudAlbumItem false due to cloudAlbumSetting: ");
            sb.append(LIZIZ());
            sb.append(" not true");
            ALog.d("Tools-Client.album.ec", StringBuilderCache.release(sb));
            return false;
        }
        ALog.d("Tools-Client.album.ec", "[CloudAlbumManager] needShowCloudAlbumItem true due to cloudAlbumSetting true");
        return true;
    }

    @JvmStatic
    public static final boolean LJ() {
        if (ABManager.getInstance().getBooleanValue(true, "creation_cloud_album_shield_when_no_upload", 31744, false) && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).cloudAlbumService().checkUploadStatus() == CloudAlbumUploadStatus.Just.INSTANCE.getValue()) {
            return true;
        }
        return false;
    }

    public final synchronized void LIZLLL(Function3 callback, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (LIZLLL) {
            return;
        }
        LIZLLL = true;
        IExternalService.Companion.asyncSpi(null).execute(new ALambdaS80S0110000_9(z, (boolean) callback, (Function3<? super C0GFX, ? super List<C0GFX>, ? super Boolean, Unit>) 11));
    }
}
