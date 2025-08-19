package com.bytedance.android.livesdk.projectmode;

import X.C07MD;
import X.C07MF;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.platformplayer.test.IPlayerTest;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.test.ILiveTestService;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.List;

@ServiceLookup("com.bytedance.android.livesdk.projectmode.LiveSdkProjectModeServiceImpl")
@ServiceDummyLookup("com.bytedance.android.livesdk.projectmode.LiveSdkProjectModeServiceDummy")
/* loaded from: classes34.dex */
public interface ILiveSdkProjectModeService extends IService, ILiveTestService, IPlayerTest, C07MD {
    /* synthetic */ void addLocalTestInterceptor(Retrofit.Builder builder);

    void configCurrentContentCategory(Activity activity, int i);

    void consumeRevNetWork(String str, String str2, String str3, String str4);

    Fragment createLiveSettingFragment();

    C07MF getCommentMockTestData();

    LayerDescriptor<? extends LayerContext> getDebugDSLPreviewServiceDesc();

    IRoomLifecycleObserver getDebugRoomLifecycleObserver();

    LayerDescriptor<? extends LayerContext> getDebugSocketCommunicationSwDesc();

    Class<? extends LiveRecyclableWidget> getDebugTestInfoElementClass();

    Class<? extends LiveRecyclableWidget> getGiftPreviewDebugWidget();

    List<Interceptor> getInterceptors();

    Class<? extends LiveRecyclableWidget> getSandBoxElementClass();

    void initAndShowPerfTools(Activity activity);

    /* synthetic */ void initTestTool();

    void initUgDebugTools(Context context, Bundle bundle);

    /* synthetic */ void initWarlock();

    boolean isPerfToolsDebug();

    void openDSLDialog(Context context, DslDebugInfoData dslDebugInfoData);

    void openDebugInfoDialog(Activity activity);

    void openMockLinkDialog(Context context);

    void openPaidLiveDebugWindow(Object obj);

    /* synthetic */ void showLiveDebugDialog(Activity activity);

    void showOrDismissProfileMockPanel(Activity activity);

    void startApiCheckPrompt();

    void unRegisterUgDebugTools(Context context);
}
