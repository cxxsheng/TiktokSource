package com.ss.android.ugc.aweme.poi.service;

import X.InterfaceC1906460zbN;
import X.InterfaceC1915590zq6;
import android.app.Application;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes32.dex */
public interface IPoiDebugService {
    void checkBizCodeInvalid(String str, Function1<? super Boolean, Unit> function1);

    void checkMob(String str, Object obj);

    void checkPoiCoreParamsConflict(String str, ConcurrentHashMap<String, String> concurrentHashMap, ConcurrentHashMap<String, String> concurrentHashMap2, String str2);

    void enterFeedsLynxDevActivity(String str);

    Application.ActivityLifecycleCallbacks getDebugLifeCallBack();

    String getFeedsLynxDevUrl(String str);

    InterfaceC1906460zbN getFmpDebugView();

    InterfaceC1915590zq6 getMobConflictWarningView(Context context);

    void handleRouterUrl(String str);

    boolean handleScanData(String str);

    void hideDitoDebugFloat(Fragment fragment);

    boolean isCheckMobEnable();

    boolean isDitoDebugOpen();

    boolean isFmpDebugOpen();

    boolean isPPEEnable();

    void onDitoRequestProcess(Object obj);

    void replayFromAny(int i, String str, Function0<Unit> function0, Function0<Unit> function02, Function1<? super Map<String, String>, ? extends Map<String, String>> function1);

    void replayPage(String str, Function0<Unit> function0, Function2<Object, ? super Function0<Unit>, Unit> function2);

    void setCheckMobEnable(boolean z, boolean z2);

    boolean shouldShowLynxTag();

    boolean shouldUsePoiReplayPlugin();

    void showDitoDebugFloat(FrameLayout frameLayout);

    void showExceptionDialog(Map<String, String> map);

    void storeLatestGoodsDetailRspInfo(String str, Object obj);

    void updateDitoExceptionData(Fragment fragment, Object obj);

    void updateDitoExceptionNotice();

    void updateDitoFragmentCreate(Fragment fragment);

    void updateDitoFragmentDestroy(Fragment fragment);

    void updatePageMessage(Map<String, String> map);
}
