package com.ss.android.ugc.aweme.pad_api.common;

import X.InterfaceC21561519Jq;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class IPadCommonServiceDelegate implements IPadCommonService {
    public static final IPadCommonServiceDelegate INSTANCE = new IPadCommonServiceDelegate();
    public final /* synthetic */ IPadCommonService LIZ = PadCommonServiceImpl.LIZJ();

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final LegoTask LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    @Deprecated(message = "抖音特有判断请通过实验配置，便于后续功能快速迁移", replaceWith = @ReplaceWith(expression = "IPadCommonServiceDelegate.isPad()", imports = {"com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate"}))
    public final boolean LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJIIIIZZ(Function0<Unit> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.LIZ.LJIIIIZZ(operation);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJIIIZ(int i) {
        this.LIZ.LJIIIZ(i);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final int LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJIIJJI(InterfaceC21561519Jq orientationChangeListener) {
        Intrinsics.checkNotNullParameter(orientationChangeListener, "orientationChangeListener");
        this.LIZ.LJIIJJI(orientationChangeListener);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    @Deprecated(message = "火山特有判断请通过实验配置，便于后续功能快速迁移", replaceWith = @ReplaceWith(expression = "IPadCommonServiceDelegate.isPad()", imports = {"com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate"}))
    public final boolean LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJIILL() {
        this.LIZ.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final LegoTask LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final Object LJIJ() {
        return this.LIZ.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final int LJIJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIJI(context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJIJJ(InterfaceC21561519Jq orientationChangeListener) {
        Intrinsics.checkNotNullParameter(orientationChangeListener, "orientationChangeListener");
        this.LIZ.LJIJJ(orientationChangeListener);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJIJJLI(String str, SmartRoute smartRoute, OpenResultCallback openResultCallback) {
        Intrinsics.checkNotNullParameter(smartRoute, "smartRoute");
        this.LIZ.LJIJJLI(str, smartRoute, openResultCallback);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final int LJIL(int i, Context context) {
        return this.LIZ.LJIL(i, context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJJ() {
        this.LIZ.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final String LJJI(Activity activity) {
        return this.LIZ.LJJI(activity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final <T> T LJJIFFI(Function0<? extends T> phoneOperation, Function0<? extends T> padOperation) {
        Intrinsics.checkNotNullParameter(phoneOperation, "phoneOperation");
        Intrinsics.checkNotNullParameter(padOperation, "padOperation");
        return (T) this.LIZ.LJJIFFI(phoneOperation, padOperation);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final int LJJII() {
        return this.LIZ.LJJII();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean LJJIII() {
        return this.LIZ.LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final <T> T LJJIIJ(Function0<? extends T> phoneOperation, Function0<? extends T> padOperation) {
        Intrinsics.checkNotNullParameter(phoneOperation, "phoneOperation");
        Intrinsics.checkNotNullParameter(padOperation, "padOperation");
        return (T) this.LIZ.LJJIIJ(phoneOperation, padOperation);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final int LJJIIJZLJL() {
        return this.LIZ.LJJIIJZLJL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJJIIZ() {
        this.LIZ.LJJIIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final LegoTask LJJIIZI() {
        return this.LIZ.LJJIIZI();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final int LJJIJ() {
        return this.LIZ.LJJIJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJJIJIIJI(Function0<Unit> phoneOperation, Function0<Unit> padOperation) {
        Intrinsics.checkNotNullParameter(phoneOperation, "phoneOperation");
        Intrinsics.checkNotNullParameter(padOperation, "padOperation");
        this.LIZ.LJJIJIIJI(phoneOperation, padOperation);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean LJJIJIIJIL() {
        return this.LIZ.LJJIJIIJIL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void executeOperationInDifferentMode(Function0<Unit> phoneOperation, Function0<Unit> padOperation) {
        Intrinsics.checkNotNullParameter(phoneOperation, "phoneOperation");
        Intrinsics.checkNotNullParameter(padOperation, "padOperation");
        this.LIZ.executeOperationInDifferentMode(phoneOperation, padOperation);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void executeOperationInPadMode(Function0<Unit> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.LIZ.executeOperationInPadMode(operation);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final Point getScreenSize(Context context, Point layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        return this.LIZ.getScreenSize(context, layoutParams);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean isInPadLandscapeMode() {
        return this.LIZ.isInPadLandscapeMode();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public boolean isPad() {
        return this.LIZ.isPad();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void setOrientationForBehind(Activity activity, Configuration configuration) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.LIZ.setOrientationForBehind(activity, configuration);
    }
}
