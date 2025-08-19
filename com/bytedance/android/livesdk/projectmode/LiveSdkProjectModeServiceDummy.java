package com.bytedance.android.livesdk.projectmode;

import X.C07MD;
import X.C07ME;
import X.C07MF;
import X.C1141004Rp;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.test.TestActionHandler;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveSdkProjectModeServiceDummy implements ILiveSdkProjectModeService {
    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public void addLocalTestInterceptor(Retrofit.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public void configCurrentContentCategory(Activity activity, int i) {
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public void consumeRevNetWork(String logId, String path, String request, String body) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(body, "body");
    }

    @Override // com.bytedance.android.live.platformplayer.test.IPlayerTest
    public void consumeSei(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public LayerDescriptor<? extends LayerContext> getDebugDSLPreviewServiceDesc() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public IRoomLifecycleObserver getDebugRoomLifecycleObserver() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public LayerDescriptor<? extends LayerContext> getDebugSocketCommunicationSwDesc() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.test.ILiveTestService
    public String getLiveRoomId() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.test.ILiveTestService
    public IInterceptor getMsgInterceptor() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.test.ILiveTestService
    public TestActionHandler getTestActionHandler(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return null;
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public void initAndShowPerfTools(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public void initTestTool() {
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public void initUgDebugTools(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public void initWarlock() {
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public boolean isPerfToolsDebug() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public void openDSLDialog(Context context, DslDebugInfoData info) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public void openDebugInfoDialog(Activity activity) {
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public void openMockLinkDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public void openPaidLiveDebugWindow(Object obj) {
    }

    @Override // com.bytedance.android.livesdkapi.test.ILiveTestService
    public void setTestPort(Integer num) {
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public void showLiveDebugDialog(Activity activity) {
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public void showOrDismissProfileMockPanel(Activity activity) {
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public void startApiCheckPrompt() {
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public void unRegisterUgDebugTools(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public Class<? extends LiveRecyclableWidget> getDebugTestInfoElementClass() {
        return C1141004Rp.class;
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public Class<? extends LiveRecyclableWidget> getGiftPreviewDebugWidget() {
        return C1141004Rp.class;
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public Class<? extends LiveRecyclableWidget> getSandBoxElementClass() {
        return C1141004Rp.class;
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public Fragment createLiveSettingFragment() {
        return new Fragment();
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public C07MF getCommentMockTestData() {
        return new C07MF() { // from class: X.07MG
        };
    }

    @Override // com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService
    public List<Interceptor> getInterceptors() {
        return new ArrayList();
    }

    @Override // com.bytedance.android.livesdkapi.test.ILiveTestService
    public Set<String> getTestActionIds() {
        return new LinkedHashSet();
    }

    @Override // com.bytedance.android.live.platformplayer.test.IPlayerTest
    public C07ME getTestMockData() {
        return new C07ME() { // from class: X.07MH
        };
    }

    public LiveSdkProjectModeServiceDummy() {
        ServiceManager.registerService(ILiveSdkProjectModeService.class, this);
        ServiceManager.registerService(C07MD.class, this);
    }
}
