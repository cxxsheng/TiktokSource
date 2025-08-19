package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import X.C0L2B;
import X.InterfaceC1145690foK;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.miniapp_api.depend.IGardenTaskDepend;
import com.ss.android.ugc.aweme.recuserdialog.IRecommendDialogService;
import com.ss.android.ugc.aweme.service.RelationServiceImpl;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public final class f implements IGardenTaskDepend {

    public static final class a {
    }

    public static final class b implements C0L2B {
        public final /* synthetic */ Ref.BooleanRef LIZ;
        public final /* synthetic */ f LIZIZ;

        @Override // X.C0L2B
        public final void onPermissionDenied() {
            this.LIZ.element = false;
            f fVar = this.LIZIZ;
            Boolean bool = Boolean.FALSE;
            fVar.getClass();
            f.LIZ(bool, "permission_result");
        }

        @Override // X.C0L2B
        public final void onPermissionGranted() {
            this.LIZ.element = true;
            f fVar = this.LIZIZ;
            Boolean bool = Boolean.TRUE;
            fVar.getClass();
            f.LIZ(bool, "permission_result");
        }

        public b(Ref.BooleanRef booleanRef, f fVar) {
            this.LIZ = booleanRef;
            this.LIZIZ = fVar;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IGardenTaskDepend
    public final boolean checkContactsGrantStatus() {
        return AwemePermissionUtils.LIZ(AppContextManager.INSTANCE.getApplicationContext(), new String[]{"android.permission.READ_CONTACTS"});
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IGardenTaskDepend
    public final boolean applyContactsPermission() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        LIZ(null, "permission_enter");
        AwemePermissionUtils.LIZJ(currentActivity, 1, new String[]{"android.permission.READ_CONTACTS"}, new b(booleanRef, this));
        return booleanRef.element;
    }

    public static final class c implements InterfaceC1145690foK {
        public final /* synthetic */ IGardenTaskDepend.OnGardenDialogDismissListener LIZ;

        public c(IGardenTaskDepend.OnGardenDialogDismissListener onGardenDialogDismissListener) {
            this.LIZ = onGardenDialogDismissListener;
        }

        @Override // X.InterfaceC1145690foK
        public final void LIZ(int i, String dataMsg) {
            Intrinsics.checkNotNullParameter(dataMsg, "dataMsg");
            IGardenTaskDepend.OnGardenDialogDismissListener onGardenDialogDismissListener = this.LIZ;
            if (onGardenDialogDismissListener != null) {
                boolean z = true;
                if (i != 1) {
                    z = false;
                }
                onGardenDialogDismissListener.onDismiss(z, dataMsg);
            }
        }
    }

    public static void LIZ(Boolean bool, String str) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_garden_game_task");
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str);
        if (bool != null) {
            if (bool.booleanValue()) {
                str2 = "confirm";
            } else {
                str2 = "deny";
            }
            eventMapBuilderNewBuilder.appendParam("status", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("address_list_permission", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.GardenTaskDependImpl", "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.GardenTaskDependImpl", "mobContractDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IGardenTaskDepend
    public final void openRecommendFriends(Context context, IGardenTaskDepend.OnGardenDialogDismissListener onGardenDialogDismissListener) {
        Context context2;
        if (context instanceof FragmentActivity) {
            context2 = context;
        } else {
            context2 = null;
        }
        if (context2 != null) {
            IRecommendDialogService recommendDialogService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getRecommendDialogService();
            if (recommendDialogService != null) {
                recommendDialogService.LIZ(new c(onGardenDialogDismissListener), (FragmentActivity) context);
                return;
            }
            return;
        }
        if (onGardenDialogDismissListener == null) {
            return;
        }
        onGardenDialogDismissListener.onDismiss(false, "");
    }
}
