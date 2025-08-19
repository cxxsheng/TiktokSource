package com.bytedance.xbridge.cn.gen;

import X.AbstractC1412820mlB;
import X.C1847930y4y;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.annie.xbridge.mix.IStatefulToXBridge;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.bullet.xbridge.idl.LiveFetchShareContactListResultModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveFetchShareContactListMethod_xbridge_V3 extends IStatefulToXBridge {
    public final String name;

    @Override // com.bytedance.android.annie.xbridge.mix.IStatefulToXBridge, com.bytedance.android.annie.xbridge.mix.BaseA2BBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public String getName() {
        return this.name;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveFetchShareContactListMethod_xbridge_V3(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.name = "live.fetchShareContactList";
    }

    @Override // com.bytedance.android.annie.xbridge.mix.IStatefulToXBridge
    public BaseStatefulMethod<Object, Object> createStatefulMethod(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new AbstractC1412820mlB<C1847930y4y, LiveFetchShareContactListResultModel>() { // from class: X.0y4x
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
            public final void invoke(Object obj, CallContext context) {
                int iIntValue;
                C1847930y4y params = (C1847930y4y) obj;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && topActivity != null) {
                    C1082710eAk c1082710eAk = new C1082710eAk();
                    Integer numLIZ = params.LIZ();
                    if (numLIZ != null) {
                        iIntValue = numLIZ.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    c1082710eAk.LIZ = iIntValue;
                    Boolean boolLIZIZ = params.LIZIZ();
                    Boolean bool = Boolean.TRUE;
                    c1082710eAk.LIZIZ = Intrinsics.areEqual(boolLIZIZ, bool);
                    c1082710eAk.LJ = Intrinsics.areEqual(params.LIZJ(), bool);
                    IMInternalProxy.get().getContactService().LJJJZ(c1082710eAk, new IImContactService.ILoadCallback() { // from class: X.0y4z
                        @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                        public final void onLoadError(Throwable t2) {
                            Intrinsics.checkNotNullParameter(t2, "t");
                            finishWithFailure(t2);
                        }

                        /* JADX WARN: Type inference failed for: r1v1, types: [X.0y50, java.lang.Object] */
                        @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                        public final void onLoadSuccess(List<IMContact> list) {
                            Intrinsics.checkNotNullParameter(list, "list");
                            ArrayList arrayList = new ArrayList();
                            for (IMContact iMContact : list) {
                                ?? r1 = new Object() { // from class: X.0y50

                                    @SerializedName("name")
                                    public String LIZ;

                                    @SerializedName("avatar_url_list")
                                    public List<String> LIZIZ;

                                    @SerializedName("uid")
                                    public String LIZJ;

                                    @SerializedName("sec_user_id")
                                    public String LIZLLL;

                                    public final void LIZ(List<String> list2) {
                                        this.LIZIZ = list2;
                                    }

                                    public final void LIZIZ(String str) {
                                        this.LIZ = str;
                                    }

                                    public final void LIZJ(String str) {
                                        this.LIZLLL = str;
                                    }

                                    public final void LIZLLL(String str) {
                                        this.LIZJ = str;
                                    }
                                };
                                r1.LIZIZ(iMContact.getDisplayName());
                                r1.LIZLLL(iMContact.getUidS());
                                r1.LIZ(iMContact.getDisplayAvatar().getUrlList());
                                r1.LIZJ(iMContact.getSecUid());
                                arrayList.add(r1);
                            }
                            LiveFetchShareContactListResultModel liveFetchShareContactListResultModel = new LiveFetchShareContactListResultModel();
                            liveFetchShareContactListResultModel.LIZ(LiveFetchShareContactListResultModel.Code.Success);
                            liveFetchShareContactListResultModel.LIZIZ(arrayList);
                            finishWithResult(liveFetchShareContactListResultModel);
                        }
                    });
                    return;
                }
                IMLog.i("openPanel activity is null");
            }
        };
    }
}
