package com.ss.android.ugc.aweme.search.common;

import X.C0OBK;
import X.C0YJD;
import X.C1166460gLp;
import X.C1168330gOq;
import X.C1182304d8;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchContentType;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public final class ECSearchMiddleFragment extends ECSearchBaseFragment<C1166460gLp> implements C0OBK {
    public static final /* synthetic */ int n = 0;
    public ECSearchParam j;
    public final Lazy k;
    public C0OBK l;

    /* renamed from: m, reason: collision with root package name */
    public ECSearchViewModel f12035m;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/common/ECSearchMiddleFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECSearchMiddleFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        Context context = getContext();
        if (context != null) {
            ((ECSearchHistoryViewModel) this.k.getValue()).Zk1(context);
        }
    }

    public ECSearchMiddleFragment() {
        super(Reflection.getOrCreateKotlinClass(C1166460gLp.class));
        this.k = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(ECSearchHistoryViewModel.class), new ALambdaS857S0100000_26(new ALambdaS857S0100000_26((Fragment) this, 783), 784), new ALambdaS857S0100000_26(this, 782));
    }

    @Override // X.C0OBK
    public final void searchHistory(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        C0OBK c0obk = this.l;
        if (c0obk != null) {
            c0obk.searchHistory(keyword);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z && isAdded()) {
            BtmSDK.INSTANCE.onPageShow((Fragment) this, (Boolean) null);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String userId;
        super.onCreate(bundle);
        BtmSDK.INSTANCE.registerPageInstance(this, "a1.b16422", true);
        Bundle arguments = getArguments();
        if (arguments != null && !arguments.containsKey("middle_param")) {
            return;
        }
        Object obj = requireArguments().get("middle_param");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.common.bean.ECSearchParam");
        this.j = (ECSearchParam) obj;
        ECSearchHistoryViewModel eCSearchHistoryViewModel = (ECSearchHistoryViewModel) this.k.getValue();
        ECSearchParam param = this.j;
        ECSearchParam eCSearchParam = null;
        if (param == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            param = null;
        }
        eCSearchHistoryViewModel.getClass();
        Intrinsics.checkNotNullParameter(param, "param");
        eCSearchHistoryViewModel.g = param;
        if (param.getEnterFrom() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(eCSearchHistoryViewModel.b);
            sb.append(param.getEnterFrom());
            eCSearchHistoryViewModel.b = StringBuilderCache.release(sb);
        }
        if (param.getSearchChannel() != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(eCSearchHistoryViewModel.b);
            sb2.append(param.getSearchChannel());
            eCSearchHistoryViewModel.b = StringBuilderCache.release(sb2);
        }
        if (param.getAuthorId() != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(eCSearchHistoryViewModel.b);
            sb3.append(param.getAuthorId());
            eCSearchHistoryViewModel.b = StringBuilderCache.release(sb3);
        }
        ICommonSearchService iCommonSearchService = eCSearchHistoryViewModel.h;
        if (iCommonSearchService != null && (userId = iCommonSearchService.getUserId()) != null) {
            eCSearchHistoryViewModel.c = userId;
        }
        C1168330gOq c1168330gOq = new C1168330gOq();
        ECSearchParam eCSearchParam2 = this.j;
        if (eCSearchParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam2 = null;
        }
        c1168330gOq.LIZJ("author_id", eCSearchParam2.getAuthorId());
        ECSearchParam eCSearchParam3 = this.j;
        if (eCSearchParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam3 = null;
        }
        c1168330gOq.LIZJ("enter_from", eCSearchParam3.getEnterFrom());
        ECSearchParam eCSearchParam4 = this.j;
        if (eCSearchParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam4 = null;
        }
        c1168330gOq.LIZJ("enter_from_method", eCSearchParam4.getEnterFromMethod());
        ECSearchParam eCSearchParam5 = this.j;
        if (eCSearchParam5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam5 = null;
        }
        c1168330gOq.LIZJ("enter_from_second", eCSearchParam5.getEnterFromSecond());
        ECSearchParam eCSearchParam6 = this.j;
        if (eCSearchParam6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam6 = null;
        }
        c1168330gOq.LIZJ("room_id", eCSearchParam6.getRoomId());
        ECSearchParam eCSearchParam7 = this.j;
        if (eCSearchParam7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
            eCSearchParam7 = null;
        }
        c1168330gOq.LIZJ("group_id", eCSearchParam7.getGroupId());
        ECSearchParam eCSearchParam8 = this.j;
        if (eCSearchParam8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchParam");
        } else {
            eCSearchParam = eCSearchParam8;
        }
        c1168330gOq.LIZ(eCSearchParam.getMobParamsExtra());
        c1168330gOq.LIZLLL();
        getActivity();
        this.f12035m = C0YJD.LIZ(getParentFragment());
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment
    public final QUIModule createRootModule(LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2fbb, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new ECSearchMiddleGroupModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this, this);
    }

    @Override // com.ss.android.ugc.aweme.search.common.base.ECSearchBaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        NextLiveData<ECSearchContentType> nextLiveDataZk1;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ECSearchViewModel eCSearchViewModel = this.f12035m;
        if (eCSearchViewModel != null && (nextLiveDataZk1 = eCSearchViewModel.Zk1()) != null) {
            nextLiveDataZk1.observe(this, new C1182304d8(new ALambdaS910S0100000_26(this, 392)));
        }
    }
}
