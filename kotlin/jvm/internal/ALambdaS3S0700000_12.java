package kotlin.jvm.internal;

import X.C2184291ATw;
import X.C948730age;
import android.content.Context;
import android.os.Bundle;
import com.relax.relaxframework.TapEvent;
import com.ss.android.ugc.aweme.interaction.clonex.compose.utils.ProfileNaviParamFactoryKt;
import com.ss.android.ugc.aweme.interaction.clonex.service.CloneXServiceBridgeImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.clonex.ICloneXService;
import com.ss.android.ugc.aweme.services.clonex.ProfileNaviParam;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS3S0700000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S0700000_12 aLambdaS3S0700000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setCamera((CameraComposer) aLambdaS3S0700000_12.l3);
        creation.setOldEditor((VideoComposer) aLambdaS3S0700000_12.l6);
        creation.setPublish((PublishComposer) aLambdaS3S0700000_12.l5);
        creation.setBizData((BizData) aLambdaS3S0700000_12.l1);
        creation.setCallback((Callback) aLambdaS3S0700000_12.l2);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(724)));
        creation.setAlbum((AlbumComposer) aLambdaS3S0700000_12.l0);
        creation.setFlowConfig((FlowConfig) aLambdaS3S0700000_12.l4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0700000_12 aLambdaS3S0700000_12, Object obj) {
        TapEvent e = (TapEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        if (!((Boolean) ((Function0) aLambdaS3S0700000_12.l3).invoke()).booleanValue() && ((Number) ((Function0) aLambdaS3S0700000_12.l4).invoke()).intValue() == 2) {
            if (((Boolean) ((Function0) aLambdaS3S0700000_12.l0).invoke()).booleanValue()) {
                ((Function0) aLambdaS3S0700000_12.l6).invoke();
            } else {
                boolean zBooleanValue = ((Boolean) ((Function0) aLambdaS3S0700000_12.l5).invoke()).booleanValue();
                C948730age c948730age = (C948730age) aLambdaS3S0700000_12.l1;
                if (c948730age != null) {
                    c948730age.LJIL.invoke(new ALambdaS22S0010000_12(zBooleanValue, 2));
                }
            }
        } else if (!((Boolean) ((Function0) aLambdaS3S0700000_12.l3).invoke()).booleanValue()) {
            ((Function0) aLambdaS3S0700000_12.l2).invoke();
        } else {
            ((Function0) aLambdaS3S0700000_12.l6).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0700000_12 aLambdaS3S0700000_12, Object obj) {
        List<UserStruct> listListOf;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ICloneXService iCloneXServiceCloneXService = execute.cloneXService();
        iCloneXServiceCloneXService.setLightInteractionMsgListener(new ALambdaS621S0200000_46((Ref.ObjectRef) aLambdaS3S0700000_12.l4, (Ref.ObjectRef<String>) aLambdaS3S0700000_12.l5, (Ref.LongRef) 1));
        iCloneXServiceCloneXService.setPrivateChatPageListener(new ALambdaS235S0300000_12((CloneXServiceBridgeImpl) aLambdaS3S0700000_12.l6, (Context) aLambdaS3S0700000_12.l1, (User) aLambdaS3S0700000_12.l3, 36));
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C2184291ATw.LIZIZ((User) aLambdaS3S0700000_12.l3));
        String uid = ((User) aLambdaS3S0700000_12.l2).getUid();
        if (uid == null) {
            uid = "";
        }
        String uid2 = ((User) aLambdaS3S0700000_12.l3).getUid();
        if (uid2 == null) {
            uid2 = "";
        }
        if (Intrinsics.areEqual(uid, uid2)) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new UserStruct((User) aLambdaS3S0700000_12.l2));
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new UserStruct[]{new UserStruct((User) aLambdaS3S0700000_12.l2), new UserStruct((User) aLambdaS3S0700000_12.l3)});
        }
        Bundle bundle = (Bundle) aLambdaS3S0700000_12.l0;
        if (bundle == null) {
            bundle = new Bundle();
        }
        ProfileNaviParam profileNaviParamLIZ = ProfileNaviParamFactoryKt.LIZ(bundle);
        profileNaviParamLIZ.setDestination(4);
        profileNaviParamLIZ.setUsers(listListOf);
        User user = (User) aLambdaS3S0700000_12.l3;
        Intrinsics.checkNotNullParameter(user, "user");
        profileNaviParamLIZ.setUserName(UserNameUtils.LIZIZ(user, ""));
        profileNaviParamLIZ.setUserState(C2184291ATw.LIZLLL((User) aLambdaS3S0700000_12.l3));
        profileNaviParamLIZ.setInteractList(arrayList);
        profileNaviParamLIZ.setNightMode(TiktokSkinHelper.isNightMode());
        iCloneXServiceCloneXService.start((Context) aLambdaS3S0700000_12.l1, profileNaviParamLIZ, AFLambdaS365S0000000_12.get$arr$(461));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S0700000_12(User user, User user2, User user3, Bundle bundle, Context context, Ref.ObjectRef<String> objectRef, Ref.LongRef longRef, CloneXServiceBridgeImpl cloneXServiceBridgeImpl) {
        super(1);
        this.$t = cloneXServiceBridgeImpl;
        this.l3 = user;
        this.l2 = user2;
        this.l0 = user3;
        this.l1 = bundle;
        this.l4 = context;
        this.l5 = objectRef;
        this.l6 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S0700000_12(Function0 function0, Function0<Boolean> function02, Function0<Integer> function03, Function0<Boolean> function04, Function0<Unit> function05, Function0<Boolean> function06, C948730age c948730age, Function0<Unit> function07) {
        super(1);
        this.$t = function07;
        this.l3 = function0;
        this.l4 = function02;
        this.l0 = function03;
        this.l6 = function04;
        this.l5 = function05;
        this.l1 = function06;
        this.l2 = c948730age;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S0700000_12(CameraComposer cameraComposer, VideoComposer videoComposer, PublishComposer publishComposer, BizData bizData, Callback callback, AlbumComposer albumComposer, FlowConfig flowConfig, int i) {
        super(1);
        this.$t = i;
        this.l3 = cameraComposer;
        this.l6 = videoComposer;
        this.l5 = publishComposer;
        this.l1 = bizData;
        this.l2 = callback;
        this.l0 = albumComposer;
        this.l4 = flowConfig;
    }
}
