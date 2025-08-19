package com.bytedance.android.window.shop.home.tab.tabplugin;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.window.shop.home.ECWindowActivity;
import com.bytedance.android.window.shop.home.ECWindowDialogFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowMemberShopPointPlugin$createJsbActions$1 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public WindowMemberShopPointPlugin$createJsbActions$1(Object obj) {
        super(1, obj, WindowMemberShopPointPlugin.class, "handleCloseBanner", "handleCloseBanner(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JSONObject p0) {
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        Intrinsics.checkNotNullParameter(p0, "p0");
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(((WindowMemberShopPointPlugin) this.receiver).b);
        if (fragmentActivityFindFragmentActivity instanceof ECWindowActivity) {
            ((ECWindowActivity) fragmentActivityFindFragmentActivity).finish();
            return;
        }
        if (fragmentActivityFindFragmentActivity == null || (supportFragmentManager = fragmentActivityFindFragmentActivity.getSupportFragmentManager()) == null || (fragments = supportFragmentManager.getFragments()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : fragments) {
            if (obj instanceof ECWindowDialogFragment) {
                arrayList.add(obj);
            }
        }
        DialogFragment dialogFragment = (DialogFragment) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (dialogFragment == null) {
            return;
        }
        dialogFragment.dismissAllowingStateLoss();
    }
}
