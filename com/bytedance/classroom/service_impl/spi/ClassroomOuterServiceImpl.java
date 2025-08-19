package com.bytedance.classroom.service_impl.spi;

import X.C1HMZ;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.classroom.bean.EventType;
import com.bytedance.classroom.bean.SyncEvent;
import com.bytedance.classroom.bean.UserLoginPayload;
import com.bytedance.classroom.classroom.sdk.ClassroomSDK;
import com.bytedance.classroom.classroom_base.router.AbsContainerFragment;
import com.bytedance.classroom.classroom_base.router.model.abs.AbsClassroomRouterParam;
import com.bytedance.classroom.classroom_base.tools.MultiDeviceLoginBroadcast;
import com.bytedance.classroom.classroom_base.tools.constant.ClassroomDirs;
import com.bytedance.classroom.hostapi.IHostService;
import com.bytedance.classroom.service_api.api.IClassroomOuterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public class ClassroomOuterServiceImpl implements IClassroomOuterService {
    public static volatile ClassroomOuterServiceImpl singletonServiceImplInstanceOfSPI;

    public static ClassroomOuterServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (ClassroomOuterServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new ClassroomOuterServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.bytedance.classroom.service_api.api.IClassroomOuterService
    public boolean isInitialized() {
        return ClassroomSDK.isInitialized();
    }

    @Override // com.bytedance.classroom.service_api.api.IClassroomOuterService
    public boolean isInClassroomPage() {
        FragmentActivity fragmentActivity;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) currentActivity;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            return false;
        }
        List<Fragment> fragments = fragmentActivity.getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Iterator<T> it = fragments.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof AbsContainerFragment) {
                return true;
            }
        }
        return false;
    }

    public static IClassroomOuterService createIClassroomOuterServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IClassroomOuterService.class, z);
        if (serviceFromMap != null) {
            return (IClassroomOuterService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.bytedance.classroom.service_api.api.IClassroomOuterService
    public void init(IHostService hostService) {
        Intrinsics.checkNotNullParameter(hostService, "hostService");
        ClassroomSDK.initialize(hostService);
    }

    @Override // com.bytedance.classroom.service_api.api.IClassroomOuterService
    public void registerLynxGlobalEventListener(final Context context) {
        EventCenter.registerJsEventSubscriber("classroom_notify_paper_finish", new JsEventSubscriber() { // from class: X.0L2l
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Context context2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params == null || (string = params.getString("paper_id")) == null || (context2 = context) == null) {
                    return;
                }
                try {
                    FileUtils.removeDir(new File(ClassroomDirs.LIZ(context2), string).getAbsolutePath());
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cla.ser19.spi.ClassroomOuterServiceImpl$registerLynxGlobalEventListener$1", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }

    private final void singleLogin(byte[] bArr) {
        String curUserId;
        if (bArr == null || bArr.length == 0 || !AccountProxyService.userService().isLogin()) {
            return;
        }
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        Long longOrNull = null;
        if (iAccountUserServiceUserService != null && (curUserId = iAccountUserServiceUserService.getCurUserId()) != null && !StringsKt__StringsKt.isBlank(curUserId) && !Intrinsics.areEqual(curUserId, "0")) {
            String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
            if (strTryGetDeviceId != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strTryGetDeviceId);
            }
            try {
                SyncEvent syncEvent = (SyncEvent) GsonProvider.CC.get().getGson().fromJson(new String(bArr, Charsets.UTF_8), SyncEvent.class);
                if (syncEvent == null) {
                    return;
                }
                UserLoginPayload userLoginPayload = syncEvent.getUserLoginPayload();
                if (syncEvent.getEventType() == EventType.USERLOGIN.getType() && userLoginPayload != null) {
                    long userId = userLoginPayload.getUserId();
                    Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(curUserId);
                    if (longOrNull2 != null && userId == longOrNull2.longValue()) {
                        long deviceId = userLoginPayload.getDeviceId();
                        if (longOrNull != null && deviceId == longOrNull.longValue()) {
                            return;
                        }
                        MultiDeviceLoginBroadcast multiDeviceLoginBroadcast = MultiDeviceLoginBroadcast.LIZ;
                        MultiDeviceLoginBroadcast.LIZIZ.tryEmit(Boolean.TRUE);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cla.ser19.spi.cla25", "sinlog", "java/lang/Throwable", ProfileManager.VERSION);
                ALogService.dSafely("ClassroomService", "handleClassroomByteSyncMessage error.");
            }
        }
    }

    @Override // com.bytedance.classroom.service_api.api.IClassroomOuterService
    public Fragment resolveFragment(Intent intent, int i) {
        return ClassroomSDK.INSTANCE.resolveFragment(intent, i);
    }

    @Override // com.bytedance.classroom.service_api.api.IClassroomOuterService
    public void open(Context context, AbsClassroomRouterParam param, C1HMZ c1hmz) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        ClassroomSDK.INSTANCE.open(context, param, c1hmz);
    }

    @Override // com.bytedance.classroom.service_api.api.IClassroomOuterService
    public void handleByteSyncMessage(byte[] bArr, String did, String uid, long j) {
        Intrinsics.checkNotNullParameter(did, "did");
        Intrinsics.checkNotNullParameter(uid, "uid");
        singleLogin(bArr);
    }
}
