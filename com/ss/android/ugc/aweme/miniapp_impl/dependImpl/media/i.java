package com.ss.android.ugc.aweme.miniapp_impl.dependImpl.media;

import X.C531730KmW;
import X.C681840Qi3;
import Y.AObjectS187S0200000_12;
import Y.AObjectS303S0100000_12;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS28S0102000_9;
import kotlin.jvm.internal.ALambdaS51S0001000_38;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class i {
    public final Activity LIZ;
    public String LJ;
    public int LIZJ = 1;
    public int LIZLLL = 10;
    public final Fragment LIZIZ = null;

    public final Activity LIZ() {
        Fragment fragment = this.LIZIZ;
        if (fragment != null) {
            return fragment.getActivity();
        }
        return this.LIZ;
    }

    public i(Activity activity) {
        this.LIZ = activity;
    }

    public final void LIZIZ(int i, final int i2) {
        AlbumSelectState albumSelectState;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceType: ");
        sb.append(i);
        BdpLogger.d("MiniAppMediaHelper", StringBuilderCache.release(sb));
        MobClickCombiner.onEvent(this.LIZ, "live_image_popup", "album");
        try {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "mini_app");
            switch (i) {
                case 100:
                    albumSelectState = AlbumSelectState.ONLY_MULTI_PHOTO;
                    break;
                case 101:
                    albumSelectState = AlbumSelectState.DEFAULT;
                    break;
                case 102:
                    albumSelectState = AlbumSelectState.ONLY_MULTI_VIDEO;
                    break;
                default:
                    albumSelectState = null;
                    break;
            }
            this.LJ = UUID.randomUUID().toString();
            if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
                final String str = this.LJ;
                final int i3 = this.LIZJ;
                final int i4 = this.LIZLLL;
                final AlbumSelectState albumSelectState2 = albumSelectState;
                Creation creation = CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.media.CreationHelperKt$getCreation$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Creation creation2) {
                        Creation creation3 = creation2;
                        Intrinsics.checkNotNullParameter(creation3, "$this$creation");
                        creation3.setAlbum(CreationDslKt.album(new ALambdaS28S0102000_9(albumSelectState2, i4, i2, 0)));
                        creation3.setBizData(CreationDslKt.bizData(new ALambdaS60S1000000_9(str, 10)));
                        creation3.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS51S0001000_38(i3, 8)));
                        creation3.setCallback(CreationDslKt.callback(AFLambdaS365S0000000_12.get$arr$(523)));
                        return Unit.INSTANCE;
                    }
                });
                AlbumComposer album = creation.getAlbum();
                if (album instanceof AlbumComposerCompat) {
                    ((AlbumComposerCompat) album).setSkipCheckLogin(Boolean.TRUE);
                }
                eventMapBuilderNewBuilder.appendParam("type", "tools");
                eventMapBuilderNewBuilder.appendParam("creation_id", this.LJ);
                eventMapBuilderNewBuilder.appendParam("select_state", albumSelectState.name());
                eventMapBuilderNewBuilder.appendParam("choose_num", this.LIZJ);
                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
                asyncServiceAsyncSpi.withDialog(LIZ());
                AsyncResult<R> asyncResultExecute = asyncServiceAsyncSpi.execute(new AObjectS187S0200000_12(this, creation, 5));
                asyncResultExecute.onSuccess(new AObjectS303S0100000_12(eventMapBuilderNewBuilder, 12));
                asyncResultExecute.onFailure(new AObjectS303S0100000_12(eventMapBuilderNewBuilder, 13));
                return;
            }
            C681840Qi3 c681840Qi3 = new C681840Qi3(15);
            c681840Qi3.LIZIZ = this.LJ;
            c681840Qi3.LIZLLL = "mini_app";
            c681840Qi3.LIZJ = "album_upload";
            c681840Qi3.LJJIIJ(albumSelectState);
            c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_TICK);
            c681840Qi3.LJFF(0, this.LIZJ);
            c681840Qi3.LJII(0L, this.LIZLLL * 1000);
            c681840Qi3.LIZ.putInt("key_album_origin_mode_choice", i2);
            c681840Qi3.LJIJI(184320L, null);
            Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
            bundleLIZLLL.putBoolean("key_photo_select_show_gif", true);
            bundleLIZLLL.putInt("key_max_gif_size", 180);
            eventMapBuilderNewBuilder.appendParam("type", "tools");
            eventMapBuilderNewBuilder.appendParam("creation_id", this.LJ);
            eventMapBuilderNewBuilder.appendParam("select_state", albumSelectState.name());
            eventMapBuilderNewBuilder.appendParam("choose_num", this.LIZJ);
            AsyncService<IExternalService> asyncServiceAsyncSpi2 = IExternalService.Companion.asyncSpi();
            asyncServiceAsyncSpi2.withDialog(LIZ());
            AsyncResult<R> asyncResultExecute2 = asyncServiceAsyncSpi2.execute(new AObjectS187S0200000_12(this, bundleLIZLLL, 6));
            asyncResultExecute2.onSuccess(new AObjectS303S0100000_12(eventMapBuilderNewBuilder, 14));
            asyncResultExecute2.onFailure(new AObjectS303S0100000_12(eventMapBuilderNewBuilder, 15));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.med.min52", "stgalacrea1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppMediaHelper", e.toString());
            CrashlyticsWrapper.catchException(e);
            C531730KmW.LIZ(this.LIZ, this.LIZIZ, 10013);
        }
    }
}
