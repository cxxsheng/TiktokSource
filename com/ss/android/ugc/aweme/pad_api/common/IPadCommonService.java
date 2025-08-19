package com.ss.android.ugc.aweme.pad_api.common;

import X.InterfaceC21561519Jq;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.lego.LegoTask;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public interface IPadCommonService {
    LegoTask LIZ();

    boolean LIZIZ();

    boolean LJFF();

    @Deprecated(message = "抖音特有判断请通过实验配置，便于后续功能快速迁移", replaceWith = @ReplaceWith(expression = "IPadCommonServiceDelegate.isPad()", imports = {"com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate"}))
    boolean LJII();

    void LJIIIIZZ(Function0<Unit> function0);

    void LJIIIZ(int i);

    int LJIIJ();

    void LJIIJJI(InterfaceC21561519Jq interfaceC21561519Jq);

    boolean LJIIL();

    boolean LJIILIIL();

    @Deprecated(message = "火山特有判断请通过实验配置，便于后续功能快速迁移", replaceWith = @ReplaceWith(expression = "IPadCommonServiceDelegate.isPad()", imports = {"com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate"}))
    boolean LJIILJJIL();

    void LJIILL();

    LegoTask LJIILLIIL();

    boolean LJIIZILJ();

    Object LJIJ();

    int LJIJI(Context context);

    void LJIJJ(InterfaceC21561519Jq interfaceC21561519Jq);

    void LJIJJLI(String str, SmartRoute smartRoute, OpenResultCallback openResultCallback);

    int LJIL(int i, Context context);

    void LJJ();

    String LJJI(Activity activity);

    <T> T LJJIFFI(Function0<? extends T> function0, Function0<? extends T> function02);

    int LJJII();

    boolean LJJIII();

    <T> T LJJIIJ(Function0<? extends T> function0, Function0<? extends T> function02);

    int LJJIIJZLJL();

    void LJJIIZ();

    LegoTask LJJIIZI();

    int LJJIJ();

    void LJJIJIIJI(Function0<Unit> function0, Function0<Unit> function02);

    boolean LJJIJIIJIL();

    void executeOperationInDifferentMode(Function0<Unit> function0, Function0<Unit> function02);

    void executeOperationInPadMode(Function0<Unit> function0);

    Point getScreenSize(Context context, Point point);

    boolean isInPadLandscapeMode();

    boolean isPad();

    void setOrientationForBehind(Activity activity, Configuration configuration);
}
