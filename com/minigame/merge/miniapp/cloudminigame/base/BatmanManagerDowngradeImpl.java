package com.minigame.merge.miniapp.cloudminigame.base;

import X.C0JFJ;
import X.C0JFL;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BatmanManagerDowngradeImpl implements IBatManManger {
    public boolean LIZ;

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final boolean LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LIZLLL(boolean z) {
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final boolean LJFF() {
        return false;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJI() {
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final String LJIIIIZZ() {
        return "";
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final boolean LJIIJJI() {
        return false;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIILLIIL(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final boolean LJIIZILJ() {
        return false;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIJ() {
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIJI(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void doPause() {
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void doResume() {
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void muteAudio(boolean z) {
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final boolean LJIILL() {
        return this.LIZ;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LIZ() {
        BdpLogger.w("BatmanManagerDowngradeImpl", "DowngradeImpl impl: setIsOpenCloud, if you need this ability, implement the service in current host");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LIZJ() {
        BdpLogger.w("BatmanManagerDowngradeImpl", "DowngradeImpl impl: updateVideoRtt, if you need this ability, implement the service in current host");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final List<C0JFJ> LJII() {
        BdpLogger.w("BatmanManagerDowngradeImpl", "DowngradeImpl impl: getResolutionInfos, if you need this ability, implement the service in current host");
        return null;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void onDestroy() {
        BdpLogger.w("BatmanManagerDowngradeImpl", "DowngradeImpl impl: onDestroy, if you need this ability, implement the service in current host");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void onPause() {
        BdpLogger.w("BatmanManagerDowngradeImpl", "DowngradeImpl impl: onPause, if you need this ability, implement the service in current host");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void onResume() {
        BdpLogger.w("BatmanManagerDowngradeImpl", "DowngradeImpl impl: onResume, if you need this ability, implement the service in current host");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void play() {
        BdpLogger.w("BatmanManagerDowngradeImpl", "DowngradeImpl impl: play, if you need this ability, implement the service in current host");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIJJLI(boolean z) {
        this.LIZ = z;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void switchResolution(int i) {
        BdpLogger.w("BatmanManagerDowngradeImpl", "DowngradeImpl impl: switchResolution, if you need this ability, implement the service in current host");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIIJ(XPlayState playState) {
        Intrinsics.checkNotNullParameter(playState, "playState");
        BdpLogger.w("BatmanManagerDowngradeImpl", "DowngradeImpl impl: updatePlayState, if you need this ability, implement the service in current host");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIIL(ViewGroup superView) {
        Intrinsics.checkNotNullParameter(superView, "superView");
        BdpLogger.w("BatmanManagerDowngradeImpl", "DowngradeImpl impl: removePlayView, if you need this ability, implement the service in current host");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIILIIL(BdpAppContext appCtx) {
        Intrinsics.checkNotNullParameter(appCtx, "appCtx");
        BdpLogger.w("BatmanManagerDowngradeImpl", "DowngradeImpl impl: onPlaySuccess, if you need this ability, implement the service in current host");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void sendMessage(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        BdpLogger.w("BatmanManagerDowngradeImpl", "DowngradeImpl sendMessage: init, if you need this ability, implement the service in current host");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final boolean LJ(BdpAppContext appcontext, MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(appcontext, "appcontext");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        BdpLogger.w("BatmanManagerDowngradeImpl", "DowngradeImpl impl: checkIsOpenCloud, if you need this ability, implement the service in current host");
        return false;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIILJJIL(Uri uri, Function0 success, Function1 fail) {
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(fail, "fail");
        BdpLogger.w("BatmanManagerDowngradeImpl", "DowngradeImpl impl: uploadCloudFile, if you need this ability, implement the service in current host");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIIIZ(String[] downloadURLs, CloudFileType fileType, Function1<? super ArrayList<String>, Unit> success, Function2<? super String, ? super Integer, Unit> fail) {
        Intrinsics.checkNotNullParameter(downloadURLs, "downloadURLs");
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(fail, "fail");
        BdpLogger.w("BatmanManagerDowngradeImpl", "DowngradeImpl impl: downloadCloudFile, if you need this ability, implement the service in current host");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIJJ(BdpAppContext appCtx, MiniAppFileDao fileDao, ViewGroup rootView, int i, C0JFL playFailCallback) {
        Intrinsics.checkNotNullParameter(appCtx, "appCtx");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(playFailCallback, "playFailCallback");
        BdpLogger.w("BatmanManagerDowngradeImpl", "DowngradeImpl impl: init, if you need this ability, implement the service in current host");
    }
}
