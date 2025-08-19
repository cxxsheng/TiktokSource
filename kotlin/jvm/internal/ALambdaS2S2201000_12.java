package kotlin.jvm.internal;

import X.C1088560eKB;
import X.C2008507n6;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.util.LivePublishMsgReceiver;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.commerce.CommerceModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS2S2201000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S2201000_12 aLambdaS2S2201000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.publishService().addAVNationalTaskTips(null);
        final Activity activity = (Activity) aLambdaS2S2201000_12.l3;
        String str = aLambdaS2S2201000_12.s1;
        final String str2 = aLambdaS2S2201000_12.s0;
        final RecordConfig.Builder builder = (RecordConfig.Builder) aLambdaS2S2201000_12.l2;
        final int i = aLambdaS2S2201000_12.i4;
        execute.asyncService(activity, str, new IExternalService.ServiceLoadCallback() { // from class: X.0kro
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                String str3 = str2;
                if (str3 == null) {
                    service.uiService().recordService().startRecord(activity, builder.build());
                    return;
                }
                Activity activity2 = activity;
                int i2 = i;
                RecordConfig recordConfigBuild = builder.build();
                if (!AccountProxyService.userService().isLogin()) {
                    String string = activity2.getString(R.string.__res_0x7f1181fe);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    C0VSS c0vss = new C0VSS();
                    c0vss.LIZ.putString("login_title", string);
                    AccountProxyService.showLogin(activity2, "movie", "click_movie_shoot", c0vss.LIZ);
                    return;
                }
                if (i2 == 12) {
                    service.uiService().recordService().startTemplateChooseMedia(activity2, str3, recordConfigBuild);
                    return;
                }
                InterfaceC1340650ksm interfaceC1340650ksmLJII = ShareExtServiceImpl.LJJIJL().LJII(activity2, i2, recordConfigBuild);
                int i3 = 0;
                if (i2 == 1) {
                    String str4 = "star_atlas";
                    if (Intrinsics.areEqual("task_platform", recordConfigBuild.getShootway()) || Intrinsics.areEqual("star_atlas", recordConfigBuild.getShootway())) {
                        Bundle bundle = new Bundle();
                        CommerceModel commerceModel = recordConfigBuild.getCommerceModel();
                        if (commerceModel != null) {
                            bundle.putSerializable("EXTRA_PUBLISH_COMMERCE_MODEL", commerceModel);
                        }
                        if (Intrinsics.areEqual("task_platform", recordConfigBuild.getShootway())) {
                            str4 = "NationalTaskDetail";
                        }
                        interfaceC1340650ksmLJII.LJ(1, str3, str4, bundle);
                        return;
                    }
                } else {
                    if (1 <= i2 && i2 < 4) {
                    }
                    interfaceC1340650ksmLJII.LJII(i3, Integer.valueOf(i2), str3, "hot_detail");
                }
                i3 = 1;
                interfaceC1340650ksmLJII.LJII(i3, Integer.valueOf(i2), str3, "hot_detail");
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S2201000_12 aLambdaS2S2201000_12, Object obj) {
        LoadPluginScope then = (LoadPluginScope) obj;
        Intrinsics.checkNotNullParameter(then, "$this$then");
        IAVPublishService iAVPublishServicePublishService = ((IExternalService) then.getService(IExternalService.class)).publishService();
        if (aLambdaS2S2201000_12.i4 == 0) {
            EventBusWrapper.post(new C2008507n6());
            iAVPublishServicePublishService.showLivePublishSuccessPopwindow((FragmentActivity) ((LivePublishMsgReceiver) aLambdaS2S2201000_12.l3).LIZ, aLambdaS2S2201000_12.s0, aLambdaS2S2201000_12.s1);
        } else {
            iAVPublishServicePublishService.showLivePublishFailedPopwindow((FragmentActivity) ((LivePublishMsgReceiver) aLambdaS2S2201000_12.l3).LIZ, aLambdaS2S2201000_12.s1);
        }
        String strOptString = ((JSONObject) aLambdaS2S2201000_12.l2).optString("room_id");
        strOptString.toString();
        iAVPublishServicePublishService.deleteLivePublishItem(strOptString);
        iAVPublishServicePublishService.getLiveThumCallback().publishSuccess(strOptString);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S2201000_12 aLambdaS2S2201000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setCamera(CreationDslKt.camera(new ALambdaS116S0101000_12((C1088560eKB) aLambdaS2S2201000_12.l3, aLambdaS2S2201000_12.i4, 21)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS17S2200000_12((Ref.ObjectRef) aLambdaS2S2201000_12.l2, (Ref.ObjectRef<String>) aLambdaS2S2201000_12.l3, (C1088560eKB) aLambdaS2S2201000_12.s0, aLambdaS2S2201000_12.s1, (String) 3)));
        creation.setPublish(CreationDslKt.publish(AFLambdaS365S0000000_12.get$arr$(623)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S2201000_12(C1088560eKB c1088560eKB, C1088560eKB c1088560eKB2, int i, Ref.ObjectRef<String> objectRef, String str, String str2) {
        super(1);
        this.$t = str2;
        this.l3 = c1088560eKB;
        this.i4 = c1088560eKB2;
        this.l2 = i;
        this.s0 = objectRef;
        this.s1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2201000_12(Activity activity, String str, String str2, RecordConfig.Builder builder, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l3 = activity;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = builder;
        this.i4 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2201000_12(int i, LivePublishMsgReceiver livePublishMsgReceiver, String str, String str2, JSONObject jSONObject, int i2) {
        super(1);
        this.$t = i2;
        this.i4 = i;
        this.l3 = livePublishMsgReceiver;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = jSONObject;
    }
}
