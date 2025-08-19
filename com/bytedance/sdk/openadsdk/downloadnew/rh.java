package com.bytedance.sdk.openadsdk.downloadnew;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.view.MotionEventCompat;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.api.yv.dz;
import com.bytedance.sdk.openadsdk.api.yv.q;
import com.bytedance.sdk.openadsdk.downloadnew.core.ExitInstallListener;
import com.bytedance.sdk.openadsdk.downloadnew.core.ITTDownloadAdapter;
import com.coremedia.iso.boxes.MetaBox;
import com.ss.android.download.api.config.IDownloadButtonClickListener;
import com.ss.android.download.api.config.OnItemClickListener;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class rh extends yv implements Bridge {
    public static volatile rh yv;
    public final Context fo;

    public static boolean yv(IDownloadButtonClickListener iDownloadButtonClickListener) {
        return iDownloadButtonClickListener != null;
    }

    @Override // com.bykv.vk.openvk.api.proto.Bridge
    public ValueSet values() {
        com.bytedance.sdk.openadsdk.api.b bVarYv = com.bytedance.sdk.openadsdk.api.b.yv();
        bVarYv.yv(0, b.yv);
        bVarYv.yv(1, Boolean.valueOf(b.fo));
        return bVarYv.fo();
    }

    public rh(Context context) {
        this.fo = context;
    }

    private DownloadController b(Object obj) {
        if (obj instanceof DownloadController) {
            return (DownloadController) obj;
        }
        return null;
    }

    private DownloadModel fo(Object obj) {
        if (obj instanceof DownloadModel) {
            return (DownloadModel) obj;
        }
        return null;
    }

    private Activity getActivity(Object obj) {
        if (obj instanceof Activity) {
            return (Activity) obj;
        }
        return null;
    }

    private ExitInstallListener rh(Object obj) {
        if (obj instanceof ExitInstallListener) {
            return (ExitInstallListener) obj;
        }
        return null;
    }

    private DownloadEventConfig z(Object obj) {
        if (obj instanceof DownloadEventConfig) {
            return (DownloadEventConfig) obj;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.yv, com.bytedance.sdk.openadsdk.TTAdBridge
    public void init(Bundle bundle) {
        super.init(bundle);
        b.yv(this.fo);
    }

    private OnItemClickListener dz(Object obj) {
        if (obj instanceof OnItemClickListener) {
            return (OnItemClickListener) obj;
        }
        if (obj instanceof EventListener) {
            return new q((EventListener) obj);
        }
        return null;
    }

    private IDownloadButtonClickListener q(Object obj) {
        if (obj instanceof IDownloadButtonClickListener) {
            return (IDownloadButtonClickListener) obj;
        }
        if (obj instanceof EventListener) {
            return new dz((EventListener) obj);
        }
        return null;
    }

    private DownloadStatusChangeListener yv(Object obj) {
        if (obj instanceof DownloadStatusChangeListener) {
            return (DownloadStatusChangeListener) obj;
        }
        if (obj instanceof EventListener) {
            return new com.bytedance.sdk.openadsdk.api.yv.rh((EventListener) obj);
        }
        return null;
    }

    public static rh yv(Context context) {
        if (yv == null) {
            synchronized (rh.class) {
                if (yv == null) {
                    yv = new rh(context);
                }
            }
        }
        return yv;
    }

    @Override // com.bykv.vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        if (i == 20) {
            init((Bundle) valueSet.objectValue(0, Bundle.class));
            return null;
        }
        return (T) callMethod(cls, i, (Map) valueSet.objectValue(0, Map.class));
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.yv, com.bytedance.sdk.openadsdk.TTAdBridge
    public <T> T getObj(Class<T> cls, int i, Map<String, Object> map) {
        if (i != 0) {
            if (i != 1) {
                return (T) super.getObj(cls);
            }
            return (T) Boolean.valueOf(b.fo);
        }
        return (T) b.yv;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.yv, com.bytedance.sdk.openadsdk.TTAdBridge
    public <T> T callMethod(Class<T> cls, int i, Map<String, Object> map) {
        switch (i) {
            case 0:
                return (T) Boolean.valueOf(b.yv(getActivity(map.get("activity")), rh(map.get("exitInstallListener"))));
            case 1:
                return (T) b.yv().getSDKVersion();
            case 2:
                try {
                    return (T) Boolean.valueOf(b.yv((String) map.get("tagIntercept"), (String) map.get("label"), new JSONObject((String) map.get(MetaBox.TYPE)), new HashMap()));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.downloadnew.rh", "calmet", "org/json/JSONException", ProfileManager.VERSION);
                    return (T) Boolean.FALSE;
                }
            case 3:
                b.yv(((Integer) map.get("hid")).intValue());
                return null;
            case 4:
                b.yv().unbind((String) map.get("downloadUrl"), ((Integer) map.get("hashCode")).intValue());
                return null;
            case 5:
                int iIntValue = ((Integer) map.get("hashCode")).intValue();
                DownloadModel downloadModelFo = fo(map.get("downloadModel"));
                b.yv().bind(this.fo, iIntValue, yv(map.get("downloadStatusChangeListener")), downloadModelFo);
                return null;
            case 6:
                return (T) Boolean.valueOf(b.yv(this.fo, (String) map.get("downloadUrl")));
            case 7:
                b.fo();
                return null;
            case 8:
                b.yv().cancel((String) map.get("downloadUrl"), ((Boolean) map.get("force")).booleanValue());
                return null;
            case 9:
                b.yv(((Integer) map.get("id")).intValue(), (ITTDownloadAdapter.OnEventLogHandler) map.get("onEventLogHandler"));
                return null;
            case 10:
                b.yv((String) map.get("downloadPath"));
                return null;
            case 11:
            default:
                return (T) super.callMethod(cls, i, map);
            case 12:
                Uri uri = (Uri) map.get("uri");
                DownloadModel downloadModelFo2 = fo(map.get("downloadModel"));
                DownloadEventConfig downloadEventConfigZ = z(map.get("downloadEventConfig"));
                DownloadController downloadControllerB = b(map.get("downloadController"));
                IDownloadButtonClickListener iDownloadButtonClickListenerQ = q(map.get("downloadButtonClickListener"));
                if (yv(iDownloadButtonClickListenerQ)) {
                    return (T) Boolean.valueOf(b.yv(this.fo, uri, downloadModelFo2, downloadEventConfigZ, downloadControllerB, iDownloadButtonClickListenerQ));
                }
                return (T) Boolean.valueOf(b.yv(this.fo, uri, downloadModelFo2, downloadEventConfigZ, downloadControllerB));
            case 13:
                int iIntValue2 = ((Integer) map.get("hashCode")).intValue();
                boolean zBooleanValue = ((Boolean) map.get("isDisableDialog")).booleanValue();
                String str = (String) map.get("userAgent");
                DownloadModel downloadModelFo3 = fo(map.get("downloadModel"));
                DownloadEventConfig downloadEventConfigZ2 = z(map.get("downloadEventConfig"));
                DownloadController downloadControllerB2 = b(map.get("downloadController"));
                DownloadStatusChangeListener downloadStatusChangeListenerYv = yv(map.get("downloadStatusChangeListener"));
                IDownloadButtonClickListener iDownloadButtonClickListenerQ2 = q(map.get("downloadButtonClickListener"));
                if (yv(iDownloadButtonClickListenerQ2)) {
                    b.yv().getAdWebViewDownloadManager().tryStartDownload(this.fo, str, zBooleanValue, downloadModelFo3, downloadEventConfigZ2, downloadControllerB2, downloadStatusChangeListenerYv, iIntValue2, iDownloadButtonClickListenerQ2);
                    return null;
                }
                b.yv().getAdWebViewDownloadManager().tryStartDownload(this.fo, str, zBooleanValue, downloadModelFo3, downloadEventConfigZ2, downloadControllerB2, downloadStatusChangeListenerYv, iIntValue2);
                return null;
            case 14:
                return (T) Boolean.valueOf(b.yv().getAdWebViewDownloadManager().bind(this.fo, ((Long) map.get("id")).longValue(), (String) map.get("logExtra"), null, ((Integer) map.get("hashCode")).intValue()));
            case 15:
                return (T) Boolean.valueOf(b.yv((Uri) map.get("uri")));
            case 16:
                b.yv().action((String) map.get("downloadUrl"), ((Long) map.get("id")).longValue(), ((Integer) map.get("action_type_button")).intValue(), z(map.get("downloadEventConfig")), b(map.get("downloadController")));
                return null;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                b.yv().action((String) map.get("downloadUrl"), ((Long) map.get("id")).longValue(), ((Integer) map.get("action_type_button")).intValue(), z(map.get("downloadEventConfig")), b(map.get("downloadController")), dz(map.get("itemClickListener")), q(map.get("downloadButtonClickListener")));
                return null;
            case 18:
                return (T) Boolean.valueOf(b.yv().getAdWebViewDownloadManager().unbind(((Long) map.get("id")).longValue(), ((Integer) map.get("hashCode")).intValue()));
            case 19:
                return (T) Boolean.valueOf(b.yv().getAdWebViewDownloadManager().isDownloadInfoExisted(((Long) map.get("id")).longValue()));
        }
    }
}
