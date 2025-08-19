package kotlin.jvm.internal;

import X.InterfaceC833600WgF;
import Y.ACallableS8S1000000_20;
import android.app.Dialog;
import android.content.ClipboardManager;
import android.content.Context;
import android.hardware.Camera;
import android.location.LocationManager;
import android.widget.Toast;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV5;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV6;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.ILiveActionHandleService;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.camera.Camera1Entry;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.scene.Scene;
import com.bytedance.timonbase.report.TMDataCollector;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.dialog.PrivacyPolicyDialogNew;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.manager.PrivacyDialogManager;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.profile.adapter.CollectionTabFolderCoverViewHolder;
import com.ss.android.ugc.aweme.setting.ui.TimonPermissionManagerListFragment;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class ALambdaS196S1100000_20 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS196S1100000_20(AudienceGameDetailInfoWidgetV5 audienceGameDetailInfoWidgetV5, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = audienceGameDetailInfoWidgetV5;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS196S1100000_20(String str, TimonPermissionManagerListFragment timonPermissionManagerListFragment, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = timonPermissionManagerListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS196S1100000_20(String str, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS196S1100000_20 aLambdaS196S1100000_20) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LocationLancet_getLastKnownLocation((LocationManager) aLambdaS196S1100000_20.l1, aLambdaS196S1100000_20.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS196S1100000_20 aLambdaS196S1100000_20) {
        ILiveActionHandleService actionHandleService = HostProxy.getHostService().getActionHandleService();
        if (actionHandleService != null) {
            actionHandleService.handle(((AudienceGameDetailInfoWidgetV5) aLambdaS196S1100000_20.l1).context, aLambdaS196S1100000_20.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS196S1100000_20 aLambdaS196S1100000_20) {
        ILiveActionHandleService actionHandleService = HostProxy.getHostService().getActionHandleService();
        if (actionHandleService != null) {
            actionHandleService.handle(((AudienceGameDetailInfoWidgetV6) aLambdaS196S1100000_20.l1).context, aLambdaS196S1100000_20.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS196S1100000_20 aLambdaS196S1100000_20) {
        ClipboardManager clipboardManager = (ClipboardManager) aLambdaS196S1100000_20.l1;
        if (clipboardManager != null) {
            return ClipboardEntry.Companion.getPrimaryClip(clipboardManager, TokenCert.Companion.with(aLambdaS196S1100000_20.s0));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS196S1100000_20 aLambdaS196S1100000_20) {
        Camera camera = (Camera) aLambdaS196S1100000_20.l1;
        if (camera != null) {
            Camera1Entry.Companion.release(camera, TokenCert.Companion.with(aLambdaS196S1100000_20.s0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS196S1100000_20 aLambdaS196S1100000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((Context) aLambdaS196S1100000_20.l1, aLambdaS196S1100000_20.s0, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS196S1100000_20 aLambdaS196S1100000_20) {
        TMDataCollector.INSTANCE.reportException(aLambdaS196S1100000_20.s0, (Throwable) aLambdaS196S1100000_20.l1, "TMNetworkHookPipeline:reportException", MapsKt__MapsKt.emptyMap(), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS196S1100000_20 aLambdaS196S1100000_20) {
        return Integer.valueOf(((ArrayList) EmojiViewHelper.LJIIL((Context) aLambdaS196S1100000_20.l1, aLambdaS196S1100000_20.s0, null)).size());
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS196S1100000_20 aLambdaS196S1100000_20) {
        Lifecycle lifecycle = ((LifecycleOwner) aLambdaS196S1100000_20.l1).getLifecycle();
        final String str = aLambdaS196S1100000_20.s0;
        lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Xbt
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                Task.callInBackground(new ACallableS8S1000000_20(str, 0));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS196S1100000_20 aLambdaS196S1100000_20) {
        Object value = ((CollectionTabFolderCoverViewHolder) aLambdaS196S1100000_20.l1).c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((SmartImageView) value).display(new LightenImageRequestBuilder(aLambdaS196S1100000_20.s0).LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS196S1100000_20 aLambdaS196S1100000_20) throws JSONException {
        TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        String str = aLambdaS196S1100000_20.s0;
        TimonPermissionManagerListFragment timonPermissionManagerListFragment = (TimonPermissionManagerListFragment) aLambdaS196S1100000_20.l1;
        jSONObject.put(Scene.SCENE_SERVICE, str);
        if (Intrinsics.areEqual(timonPermissionManagerListFragment.f12315t, "lead_dialog")) {
            jSONObject.put("grant_type", "manual");
        } else {
            jSONObject.put("grant_type", "manual_setting");
        }
        tMDataCollector.reportAppLog("timon_lead_authorize_grant", jSONObject, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS196S1100000_20 aLambdaS196S1100000_20) throws JSONException {
        TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        String str = aLambdaS196S1100000_20.s0;
        TimonPermissionManagerListFragment timonPermissionManagerListFragment = (TimonPermissionManagerListFragment) aLambdaS196S1100000_20.l1;
        jSONObject.put(Scene.SCENE_SERVICE, str);
        if (Intrinsics.areEqual(timonPermissionManagerListFragment.f12315t, "lead_dialog")) {
            jSONObject.put("grant_type", "auto");
        } else {
            jSONObject.put("grant_type", "auto_setting");
        }
        tMDataCollector.reportAppLog("timon_lead_authorize_grant", jSONObject, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS196S1100000_20 aLambdaS196S1100000_20) {
        for (Map.Entry<InterfaceC833600WgF, String> entry : PrivacyDialogManager.LIZJ.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), String.valueOf(System.identityHashCode((Dialog) aLambdaS196S1100000_20.l1))) || entry.getValue() == null) {
                InterfaceC833600WgF key = entry.getKey();
                String str = aLambdaS196S1100000_20.s0;
                PrivacyPolicyDialogNew privacyPolicyDialogNew = (PrivacyPolicyDialogNew) ((Dialog) aLambdaS196S1100000_20.l1);
                if (privacyPolicyDialogNew != null) {
                    privacyPolicyDialogNew.getMContext();
                }
                key.LJIIIIZZ(str);
            }
        }
        ALog.i("PrivacyDialogNewManager", "doLinkedClick");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS196S1100000_20(CollectionTabFolderCoverViewHolder collectionTabFolderCoverViewHolder, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = collectionTabFolderCoverViewHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS196S1100000_20(Dialog dialog, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = dialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS196S1100000_20(AudienceGameDetailInfoWidgetV6 audienceGameDetailInfoWidgetV6, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = audienceGameDetailInfoWidgetV6;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS196S1100000_20(ClipboardManager clipboardManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = clipboardManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS196S1100000_20(Camera camera, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = camera;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS196S1100000_20(LocationManager locationManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = locationManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS196S1100000_20(LifecycleOwner lifecycleOwner, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = lifecycleOwner;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS196S1100000_20(Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }
}
