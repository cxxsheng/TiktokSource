package kotlin.jvm.internal;

import X.C1765360vvn;
import X.C1765430vvu;
import X.C1766590vxm;
import X.C2317371Fga;
import X.InterfaceC1809530x52;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.shoot.permission.SystemPermissionComponent;
import com.bytedance.bdp.app.onecard.extents.api.builtin.impl.ui.ShowModalApi;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bpea.basics.Cert;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import dmt.av.video.loader.TELibraryLoaderManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS61S0500000_35;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ALambdaS61S0500000_35 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS61S0500000_35 aLambdaS61S0500000_35) {
        SystemPermissionComponent systemPermissionComponent = (SystemPermissionComponent) aLambdaS61S0500000_35.l4;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS61S0500000_35.l0;
        View view = (View) aLambdaS61S0500000_35.l1;
        Intrinsics.checkNotNull(view);
        ViewGroup viewGroup = (ViewGroup) aLambdaS61S0500000_35.l2;
        View view2 = (View) aLambdaS61S0500000_35.l3;
        Intrinsics.checkNotNull(view2);
        systemPermissionComponent.LJ(fragmentActivity, view, viewGroup, view2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(final ALambdaS61S0500000_35 aLambdaS61S0500000_35) {
        ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showModal((Activity) aLambdaS61S0500000_35.l0, (BdpModalConfig) aLambdaS61S0500000_35.l2, new BdpShowModalCallback() { // from class: X.0x50
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final /* synthetic */ void onConfirmClickWithContent(String str) {
                BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final /* synthetic */ void onShow() {
                BdpShowModalCallback.CC.$default$onShow(this);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final void onCancelClick() throws JSONException {
                ((JSONObject) this.LIZ.l3).put("confirm", false);
                ((JSONObject) this.LIZ.l3).put("cancel", true);
                ALambdaS61S0500000_35 aLambdaS61S0500000_352 = this.LIZ;
                ShowModalApi showModalApi = (ShowModalApi) aLambdaS61S0500000_352.l4;
                JSONObject jSONObject = (JSONObject) aLambdaS61S0500000_352.l3;
                showModalApi.getClass();
                C1C39.LJ("showModal", jSONObject);
                ALambdaS61S0500000_35 aLambdaS61S0500000_353 = this.LIZ;
                InterfaceC1809530x52 interfaceC1809530x52 = (InterfaceC1809530x52) aLambdaS61S0500000_353.l1;
                if (interfaceC1809530x52 != null) {
                    interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS61S0500000_353.l3));
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final void onConfirmClick() throws JSONException {
                ((JSONObject) this.LIZ.l3).put("confirm", true);
                ((JSONObject) this.LIZ.l3).put("cancel", false);
                ALambdaS61S0500000_35 aLambdaS61S0500000_352 = this.LIZ;
                ShowModalApi showModalApi = (ShowModalApi) aLambdaS61S0500000_352.l4;
                JSONObject jSONObject = (JSONObject) aLambdaS61S0500000_352.l3;
                showModalApi.getClass();
                C1C39.LJ("showModal", jSONObject);
                ALambdaS61S0500000_35 aLambdaS61S0500000_353 = this.LIZ;
                InterfaceC1809530x52 interfaceC1809530x52 = (InterfaceC1809530x52) aLambdaS61S0500000_353.l1;
                if (interfaceC1809530x52 != null) {
                    interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS61S0500000_353.l3));
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS61S0500000_35 aLambdaS61S0500000_35) {
        C1766590vxm c1766590vxm = TELibraryLoaderManager.LJFF;
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        c1766590vxm.LIZ(application).LIZ();
        ((IAVCameraService.IAVCameraReadyCallback) aLambdaS61S0500000_35.l0).finish(new C1765360vvn((Context) aLambdaS61S0500000_35.l2, (SurfaceHolder) aLambdaS61S0500000_35.l4, (Cert) aLambdaS61S0500000_35.l3, (Cert) aLambdaS61S0500000_35.l1, new C1765430vvu()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS61S0500000_35(Context context, Context context2, SurfaceHolder surfaceHolder, Cert cert, Cert cert2, IAVCameraService.IAVCameraReadyCallback<IQRCodeScanner> iAVCameraReadyCallback) {
        super(0);
        this.$t = iAVCameraReadyCallback;
        this.l2 = context;
        this.l4 = context2;
        this.l3 = surfaceHolder;
        this.l1 = cert;
        this.l0 = cert2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0500000_35(ShowModalApi showModalApi, Activity activity, BdpModalConfig bdpModalConfig, JSONObject jSONObject, InterfaceC1809530x52 interfaceC1809530x52, int i) {
        super(0);
        this.$t = i;
        this.l4 = showModalApi;
        this.l0 = activity;
        this.l2 = bdpModalConfig;
        this.l3 = jSONObject;
        this.l1 = interfaceC1809530x52;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0500000_35(SystemPermissionComponent systemPermissionComponent, FragmentActivity fragmentActivity, View view, ViewGroup viewGroup, View view2, int i) {
        super(0);
        this.$t = i;
        this.l4 = systemPermissionComponent;
        this.l0 = fragmentActivity;
        this.l1 = view;
        this.l2 = viewGroup;
        this.l3 = view2;
    }
}
