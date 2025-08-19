package com.ss.android.ugc.aweme.enterprise.downloadlist;

import Y.AConsumerS92S0100000_4;
import Y.AObjectS144S0100000_4;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DownloadingFragment extends Fragment implements SceneInterface {
    public RecyclerView c;
    public DownloadingListAdapter d;
    public View e;
    public FrameLayout f;
    public String g;
    public String h;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 191));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, BuildConfig.VERSION_CODE));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/enterprise/downloadlist/DownloadingFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DownloadingFragment";
    }

    public final CertificateTaskViewModel uV() {
        return (CertificateTaskViewModel) this.k.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout frameLayout;
        FragmentActivity activity;
        Intent intent;
        Intent intent2;
        super.onActivityCreated(bundle);
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (intent2 = activity2.getIntent()) == null || (stringExtra = intent2.getStringExtra("directory")) == null) {
            stringExtra = "enterprise_download";
        }
        this.g = stringExtra;
        FragmentActivity activity3 = getActivity();
        if (activity3 == null || (intent = activity3.getIntent()) == null || (stringExtra2 = intent.getStringExtra("sub_directory")) == null) {
            stringExtra2 = "download";
        }
        this.h = stringExtra2;
        View view = getView();
        RecyclerView recyclerView = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f83);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = getView();
        if (view2 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.sbr);
        } else {
            frameLayout = null;
        }
        this.f = frameLayout;
        View view3 = getView();
        if (view3 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.recycler_view);
        }
        this.c = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        DownloadingListAdapter downloadingListAdapter = new DownloadingListAdapter(uV(), getContext(), uV().d);
        this.d = downloadingListAdapter;
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(downloadingListAdapter);
        }
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && (activity = getActivity()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("certificate_download");
            sb.append(uV().j);
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(activity, StringBuilderCache.release(sb), 0);
            if (sharedPreferences != null && sharedPreferences.getBoolean(curUser.getUid(), false)) {
                FrameLayout frameLayout2 = this.f;
                if (frameLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
                }
                FrameLayout frameLayout3 = this.f;
                if (frameLayout3 != null) {
                    Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout3.getContext()), R.layout.__res_0x7f0d0bda, frameLayout3, true), "inflate(...)");
                }
            }
        }
        CertificateTaskViewModel certificateTaskViewModelUV = uV();
        certificateTaskViewModelUV.getCompositeDisposable().add(certificateTaskViewModelUV.al1().getCertificateTaskList(certificateTaskViewModelUV.j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS894S0100000_10(certificateTaskViewModelUV, 20), 14), new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4(certificateTaskViewModelUV, 186), 14)));
        uV().g.observe(getViewLifecycleOwner(), new AObjectS144S0100000_4(this, 31));
        uV().e.observe(getViewLifecycleOwner(), new AObjectS144S0100000_4(this, 32));
        uV().f.observe(getViewLifecycleOwner(), new AObjectS144S0100000_4(this, 33));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0fb3, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
