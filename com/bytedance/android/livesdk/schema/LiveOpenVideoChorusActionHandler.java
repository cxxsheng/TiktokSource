package com.bytedance.android.livesdk.schema;

import O.O;
import X.C04YE;
import X.C269690Aaq;
import X.C297560Beh;
import X.C297580Bej;
import X.C309360Bxj;
import X.C310600Bzj;
import X.InterfaceC1162204Zt;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.model.VideoChorusSource;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveOpenVideoChorusActionHandler implements IBaseSchemaHandler<C297560Beh> {
    public static final C297580Bej Companion = new Object() { // from class: X.0Bej
    };

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_open_video_chorus");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, C297560Beh c297560Beh) {
        String sourceParams;
        if (context != null && c297560Beh != null && (sourceParams = c297560Beh.getSourceParams()) != null) {
            try {
                if (!isIntercept(context, sourceParams)) {
                    startLive(context, sourceParams);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.sc.LiveOpenVideoChorusActionHandler", "h", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("LiveOpenVideoChorusActionHandler", O.C("handle exception: ", e.getMessage()));
            }
        }
        return false;
    }

    private final boolean isIntercept(Context context, String str) {
        boolean z;
        IRoom value;
        if (!Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            return false;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ToastUtil.centerToast(R.string.__res_0x7f11b1f5);
            return true;
        }
        if (C310600Bzj.LIZJ()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b1f8);
            return true;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && iInteractService.getCurrentScene() == 0) {
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService != null) {
                iKtvService.enableVideoChorus(new C269690Aaq(true, 0, 0, VideoChorusSource.UNKNOWN.getValue(), new C04YE() { // from class: X.0Bei
                    @Override // X.C04YE, io.reactivex.functions.Consumer
                    public final /* bridge */ /* synthetic */ void accept(Object obj) {
                    }
                }));
            }
            return true;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11b1f5);
        return true;
    }

    private final boolean startLive(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_open_live?source_params=");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Uri uri = Uri.parse(strRelease);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startLive: ");
        sb2.append(strRelease);
        ALogger.i("LiveOpenVideoChorusActionHandler", StringBuilderCache.release(sb2));
        if (!(context instanceof Activity)) {
            ActivityUtil.LIZ.getClass();
            context = ActivityUtil.LIZLLL();
        }
        return ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, uri);
    }
}
