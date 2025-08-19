package com.bytedance.xbridge.cn.gen;

import X.AbstractC1493700ord;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes26.dex */
public class xbridge2_Creator_ug_luckycatTopPopupSchema {
    public static IDLXBridgeMethod create() {
        return new AbstractC1493700ord() { // from class: X.0orh
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    ALog.i("luckycatTopPopupSchema", "topactivity is null");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "topactivity is null", null, 4, null);
                    return;
                }
                if (!(topActivity instanceof FragmentActivity)) {
                    return;
                }
                List<Fragment> fragments = ((FragmentActivity) topActivity).getSupportFragmentManager().getFragments();
                Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj : fragments) {
                    Fragment fragment = (Fragment) obj;
                    if ((fragment instanceof AbsPopupFragment) && Intrinsics.areEqual(fragment.getTag(), "BulletPopUp")) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Fragment fragment2 = (Fragment) it.next();
                    Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment");
                    arrayList2.add(fragment2);
                }
                InterfaceC1493710ore interfaceC1493710ore = (InterfaceC1493710ore) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1493710ore.class));
                if (arrayList2.isEmpty()) {
                    interfaceC1493710ore.setTopPopup(Boolean.FALSE);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1493710ore, null, 2, null);
                    return;
                }
                interfaceC1493710ore.setTopPopup(Boolean.TRUE);
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((AbsPopupFragment) it2.next()).getConfig().getSchema().toString());
                }
                interfaceC1493710ore.setSchemaList(arrayList3);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1493710ore, null, 2, null);
            }
        };
    }
}
