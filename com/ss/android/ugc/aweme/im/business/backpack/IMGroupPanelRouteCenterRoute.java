package com.ss.android.ugc.aweme.im.business.backpack;

import X.C1726060uuP;
import X.C1843350xxa;
import Y.ACallableS31S1200000_36;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.IMTaskEnterGroupSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS113S0400000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class IMGroupPanelRouteCenterRoute implements IRouteAction {
    public static final C1843350xxa Companion = new Object() { // from class: X.0xxa
    };
    public final ArrayList<String> keys = CollectionsKt__CollectionsKt.arrayListOf("scene_type", "panel_type", "task_type", "real_schema", "enter_from", "enter_method", "panel_height", "real_schema_ext");

    private final String getParam(String str, Uri uri, Bundle bundle) {
        try {
            if (bundle != null) {
                return bundle.getString(str);
            }
            if (uri != null) {
                return uri.getQueryParameter(str);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.bac6.img9", "gpar", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) throws JSONException {
        boolean z;
        Uri uri;
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                uri = Uri.parse(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.bac6.img9", "op", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            uri = null;
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PANEL_ROUTE;
        IMLog2.LJIIJ(iMModuleTag, "ImCenterRoute, uri = " + uri, null);
        if (uri == null || !(ActivityStack.getValidTopActivity() instanceof FragmentActivity)) {
            return null;
        }
        String param = getParam("only_group", uri, bundle);
        String param2 = getParam("task_type", uri, bundle);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        IMTargetGroupPanelType iMTargetGroupPanelType = IMTargetGroupPanelType.SELECT_GROUP;
        objectRef.element = iMTargetGroupPanelType.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("groupPanel_ImCenterRoute, onlyGroup = ");
        sb.append(param);
        sb.append(", taskType = ");
        sb.append(param2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (param != null && param.equals(ProfileManager.VERSION)) {
            z2 = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        ALambdaS113S0400000_36 aLambdaS113S0400000_36 = new ALambdaS113S0400000_36(objectRef, (Ref.ObjectRef<String>) this, (IMGroupPanelRouteCenterRoute) uri, (Uri) bundle, (Bundle) 1);
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = iMTargetGroupPanelType.getValue();
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            IMLog2.LJIIJ(iMModuleTag, "ImPanelUtils, onlyGroup, return SELECT_GROUP", null);
            aLambdaS113S0400000_36.invoke(objectRef2.element);
            return null;
        }
        String forcePanelType = IMTaskEnterGroupSettings.LIZ().getForcePanelType();
        if (IMExtensionsKt.isNonNullOrEmpty(forcePanelType)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ImPanelUtils, forcePanel =");
            sb2.append(forcePanelType);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            Intrinsics.checkNotNull(forcePanelType);
            aLambdaS113S0400000_36.invoke(forcePanelType);
            return null;
        }
        ImTask.callInBackground("ImHlgPanelUtils_judgePanelType", new ACallableS31S1200000_36(objectRef2, param2, aLambdaS113S0400000_36, 0));
        return null;
    }

    public static final void open$jumpToTargetPanel(IMGroupPanelRouteCenterRoute iMGroupPanelRouteCenterRoute, Ref.ObjectRef<String> objectRef, Uri uri, Bundle bundle) {
        Uri.Builder builderBuildUpon = Uri.parse("aweme://im/group_panel?").buildUpon();
        Iterator<String> it = iMGroupPanelRouteCenterRoute.keys.iterator();
        while (it.hasNext()) {
            String next = it.next();
            String param = iMGroupPanelRouteCenterRoute.getParam(next, uri, bundle);
            if (param != null) {
                builderBuildUpon.appendQueryParameter(next, param);
            }
        }
        open$dealWithBizData(iMGroupPanelRouteCenterRoute, uri, bundle, builderBuildUpon, objectRef.element);
        builderBuildUpon.appendQueryParameter("panel_type", objectRef.element);
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PANEL_ROUTE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("groupPanel_ImCenterRoute, jumpToTargetPanel = ");
        sb.append(objectRef.element);
        sb.append(", url = ");
        sb.append(string);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1726060uuP.LIZJ(string, "huolongguo_group_panel", "smart_router");
    }

    public static final void open$dealWithBizData(IMGroupPanelRouteCenterRoute iMGroupPanelRouteCenterRoute, Uri uri, Bundle bundle, Uri.Builder builder, String str) {
        if (Intrinsics.areEqual(str, IMTargetGroupPanelType.SELECT_GROUP.getValue())) {
            if (builder != null) {
                builder.appendQueryParameter("biz_data", iMGroupPanelRouteCenterRoute.getParam("select_group_biz_data", uri, bundle));
            }
        } else if (Intrinsics.areEqual(str, IMTargetGroupPanelType.CREATE_GROUP.getValue())) {
            if (builder == null) {
                return;
            }
            builder.appendQueryParameter("biz_data", iMGroupPanelRouteCenterRoute.getParam("create_group_biz_data", uri, bundle));
        } else {
            if (!Intrinsics.areEqual(str, IMTargetGroupPanelType.F2F.getValue()) || builder == null) {
                return;
            }
            builder.appendQueryParameter("biz_data", iMGroupPanelRouteCenterRoute.getParam("f2f_biz_data", uri, bundle));
        }
    }
}
