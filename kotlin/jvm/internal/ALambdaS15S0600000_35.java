package kotlin.jvm.internal;

import X.C1517130pTQ;
import X.C1765360vvn;
import X.C1765430vvu;
import X.C1766590vxm;
import X.C1798850wno;
import X.C2317371Fga;
import X.InterfaceC1809530x52;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.SurfaceHolder;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.onecard.extents.api.builtin.impl.ui.ShowActionSheetApi;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowActionSheetCallback;
import com.bytedance.bpea.basics.Cert;
import com.minigame.merge.miniapp.business.media.VideoServiceImpl;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import dmt.av.video.loader.TELibraryLoaderManager;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS15S0600000_35;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ALambdaS15S0600000_35 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(final ALambdaS15S0600000_35 aLambdaS15S0600000_35) {
        BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
        Activity activity = (Activity) aLambdaS15S0600000_35.l0;
        Map<String, Object> mapEmptyMap = ((C1517130pTQ) aLambdaS15S0600000_35.l4).LIZ;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mapEmptyMap));
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(params ?: map…ring, Any?>()).toString()");
        bdpHostBaseUIService.showActionSheet(activity, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, (String[]) aLambdaS15S0600000_35.l3, new BdpShowActionSheetCallback() { // from class: X.0x4z
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowActionSheetCallback
            public final void onItemClick(int i) throws JSONException {
                if (i < 0) {
                    ALambdaS15S0600000_35 aLambdaS15S0600000_352 = this.LIZ;
                    ShowActionSheetApi showActionSheetApi = (ShowActionSheetApi) aLambdaS15S0600000_352.l5;
                    JSONObject jSONObject = (JSONObject) aLambdaS15S0600000_352.l2;
                    showActionSheetApi.getClass();
                    C1C39.LIZIZ(21101, "showActionSheet", "User canceled, nothing choose.", jSONObject);
                    ALambdaS15S0600000_35 aLambdaS15S0600000_353 = this.LIZ;
                    InterfaceC1809530x52 interfaceC1809530x52 = (InterfaceC1809530x52) aLambdaS15S0600000_353.l1;
                    if (interfaceC1809530x52 != null) {
                        interfaceC1809530x52.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS15S0600000_353.l2));
                        return;
                    }
                    return;
                }
                ((JSONObject) this.LIZ.l2).put("tapIndex", i);
                ALambdaS15S0600000_35 aLambdaS15S0600000_354 = this.LIZ;
                ShowActionSheetApi showActionSheetApi2 = (ShowActionSheetApi) aLambdaS15S0600000_354.l5;
                JSONObject jSONObject2 = (JSONObject) aLambdaS15S0600000_354.l2;
                showActionSheetApi2.getClass();
                C1C39.LJ("showActionSheet", jSONObject2);
                ALambdaS15S0600000_35 aLambdaS15S0600000_355 = this.LIZ;
                InterfaceC1809530x52 interfaceC1809530x522 = (InterfaceC1809530x52) aLambdaS15S0600000_355.l1;
                if (interfaceC1809530x522 == null) {
                    return;
                }
                interfaceC1809530x522.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS15S0600000_355.l2));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS15S0600000_35 aLambdaS15S0600000_35) {
        C1766590vxm c1766590vxm = TELibraryLoaderManager.LJFF;
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        c1766590vxm.LIZ(application).LIZ();
        C1765430vvu c1765430vvu = new C1765430vvu();
        c1765430vvu.LIZ = true;
        C1765360vvn c1765360vvn = new C1765360vvn((Context) aLambdaS15S0600000_35.l2, (SurfaceHolder) aLambdaS15S0600000_35.l5, (Cert) aLambdaS15S0600000_35.l4, (Cert) aLambdaS15S0600000_35.l1, c1765430vvu);
        c1765360vvn.LJI = (Fragment) aLambdaS15S0600000_35.l3;
        c1765360vvn.LJII = true;
        ((IAVCameraService.IAVCameraReadyCallback) aLambdaS15S0600000_35.l0).finish(c1765360vvn);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S0600000_35 aLambdaS15S0600000_35) {
        Function2 function2;
        int i = C1798850wno.LIZ[((VideoServiceImpl.VideoPreloadTask.State) aLambdaS15S0600000_35.l3).ordinal()];
        if (i != 1) {
            if (i == 2 && (function2 = (Function2) aLambdaS15S0600000_35.l1) != null) {
                Integer numValueOf = Integer.valueOf(((VideoServiceImpl.VideoPreloadTask) aLambdaS15S0600000_35.l4).LIZ);
                Exception exc = (Exception) aLambdaS15S0600000_35.l0;
                Intrinsics.checkNotNull(exc);
                function2.invoke(numValueOf, exc);
            }
        } else {
            Function1 function1 = (Function1) aLambdaS15S0600000_35.l2;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(((VideoServiceImpl.VideoPreloadTask) aLambdaS15S0600000_35.l4).LIZ));
            }
            ((VideoServiceImpl) aLambdaS15S0600000_35.l5).getPreloadTasks().remove((VideoServiceImpl.VideoPreloadTask) aLambdaS15S0600000_35.l4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0600000_35(ShowActionSheetApi showActionSheetApi, Activity activity, C1517130pTQ c1517130pTQ, String[] strArr, JSONObject jSONObject, InterfaceC1809530x52 interfaceC1809530x52, int i) {
        super(0);
        this.$t = i;
        this.l5 = showActionSheetApi;
        this.l0 = activity;
        this.l4 = c1517130pTQ;
        this.l3 = strArr;
        this.l2 = jSONObject;
        this.l1 = interfaceC1809530x52;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S0600000_35(Context context, Context context2, SurfaceHolder surfaceHolder, Cert cert, Cert cert2, IAVCameraService.IAVCameraReadyCallback<IQRCodeScanner> iAVCameraReadyCallback, Fragment fragment) {
        super(0);
        this.$t = fragment;
        this.l2 = context;
        this.l5 = context2;
        this.l4 = surfaceHolder;
        this.l1 = cert;
        this.l0 = cert2;
        this.l3 = iAVCameraReadyCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S0600000_35(VideoServiceImpl.VideoPreloadTask.State state, VideoServiceImpl.VideoPreloadTask.State state2, Function1<? super Integer, Unit> function1, VideoServiceImpl.VideoPreloadTask videoPreloadTask, VideoServiceImpl videoServiceImpl, Function2<? super Integer, ? super Exception, Unit> function2, Exception exc) {
        super(0);
        this.$t = exc;
        this.l3 = state;
        this.l2 = state2;
        this.l4 = function1;
        this.l5 = videoPreloadTask;
        this.l1 = videoServiceImpl;
        this.l0 = function2;
    }
}
