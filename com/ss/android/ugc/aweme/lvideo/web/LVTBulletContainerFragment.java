package com.ss.android.ugc.aweme.lvideo.web;

import X.InterfaceC373400Edj;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lvideo.web.bullet.LVTBulletContainerView;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class LVTBulletContainerFragment extends AbsFragment implements IBulletLifeCycle, InterfaceC373400Edj {
    public LVTBulletContainerView c;
    public Job d;
    public IKitViewService e;
    public String f = "";
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 373));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 371));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 374));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 372));
    public ILynxClientDelegate l;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/lvideo/web/LVTBulletContainerFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LVTBulletContainerFragment";
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onClose() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onOpen() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final ILynxClientDelegate getLynxClient() {
        return this.l;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        LVTBulletContainerView lVTBulletContainerView = this.c;
        if (lVTBulletContainerView != null) {
            lVTBulletContainerView.release();
        }
        Job job = this.d;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        if (!Intrinsics.areEqual("viewDisappeared", this.f)) {
            this.f = "viewDisappeared";
            IKitViewService iKitViewService = this.e;
            if (iKitViewService != null) {
                iKitViewService.sendEvent("viewDisappeared", new JSONObject());
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (!Intrinsics.areEqual("viewAppeared", this.f)) {
            this.f = "viewAppeared";
            IKitViewService iKitViewService = this.e;
            if (iKitViewService != null) {
                iKitViewService.sendEvent("viewAppeared", new JSONObject());
            }
        }
    }

    @Override // X.InterfaceC373400Edj
    public final Map<String, Object> OD() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        int iPx2dip = UIUtils.px2dip(contextRequireContext, ScreenUtils.getScreenWidth(getContext()));
        View view = getView();
        if (view != null) {
            Integer numValueOf = Integer.valueOf(view.getMeasuredWidth());
            if (numValueOf.intValue() > 0) {
                int iIntValue = numValueOf.intValue();
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                iPx2dip = UIUtils.px2dip(contextRequireContext2, iIntValue);
            }
        }
        linkedHashMap.put("appTheme", this.h.getValue());
        linkedHashMap.put("theater_from", Integer.valueOf(((Number) this.j.getValue()).intValue()));
        linkedHashMap.put("containerWidth", Integer.valueOf(iPx2dip));
        linkedHashMap.put("from_page", this.k.getValue());
        return linkedHashMap;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.l = iLynxClientDelegate;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.e = iKitViewService;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        LVTBulletContainerView lVTBulletContainerView = (LVTBulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cr__res_0x7f0a166d);
        this.c = lVTBulletContainerView;
        if (lVTBulletContainerView != null) {
            this.d = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new LVTBulletContainerFragment$loadData$1$1(this, lVTBulletContainerView, null), 3, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2361, viewGroup, false);
    }
}
