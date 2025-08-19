package com.ss.android.ugc.aweme.im.sdk.providedservices;

import X.AbstractC1506330pC0;
import X.InterfaceC537170KvI;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuMainActivity;
import com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuViewModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class RefreshImMenuMethod extends AbstractC1506330pC0 {
    public static final Companion Companion = new Companion();
    public final String name;

    public static final class Companion {
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public String getName() {
        return this.name;
    }

    public final FragmentActivity getMenuActivity() {
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNull(activityStack);
        for (Activity activity : activityStack) {
            if (activity instanceof IMChatMenuMainActivity) {
                return (FragmentActivity) activity;
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshImMenuMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.name = "refreshImMenu";
    }

    @Override // X.AbstractC1506330pC0
    public void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        FragmentActivity menuActivity = getMenuActivity();
        if (menuActivity != null) {
            ((LiveData) ((IMChatMenuViewModel) ViewModelProviders.of(menuActivity).get(IMChatMenuViewModel.class)).k.getValue()).setValue(params);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 0);
            iReturn.onSuccess(jSONObject);
        }
    }
}
