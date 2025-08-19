package com.ss.android.ugc.aweme.story.profile.view;

import X.AbstractC2371731Hm4;
import X.C085P;
import X.C1323500kR7;
import X.C1323540kRB;
import X.C1323630kRK;
import X.C1323640kRL;
import X.C1323650kRM;
import X.C15F4;
import X.C2079407yX;
import X.C2371661Hlx;
import X.C2371671Hly;
import X.InterfaceC1323550kRC;
import X.InterfaceC2289151EcA;
import X.InterfaceC2371801HmB;
import Y.ACListenerS552S0100000_28;
import Y.ACListenerS562S0100000_42;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.content.PermissionChecker;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.story.api.model.AwemeWithComment;
import com.ss.android.ugc.aweme.story.api.model.DailyStory;
import com.ss.android.ugc.aweme.story.api.model.LifeStory;
import com.ss.android.ugc.aweme.story.api.model.LogPbBean;
import com.ss.android.ugc.aweme.story.profile.model.AllStoryApi;
import com.ss.android.ugc.aweme.story.profile.model.AllStoryResponse;
import com.ss.android.ugc.aweme.story.profile.view.VideoWrapperFragment;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class VideoWrapperFragment extends Fragment implements C15F4, SlideStoryMoreOpinionsMenuListener, SceneInterface {
    public static final C1323650kRM Companion = new Object() { // from class: X.0kRM
    };
    public final AllStoryApi api;
    public int currentPosition;
    public C2079407yX loadMoreParams;
    public boolean loading;
    public AwemeWithComment mAwemeWithComment;
    public boolean mIsDeleting;
    public boolean mIsDownloading;
    public RecyclerView recyclerVideoArea;
    public C1323500kR7 viewAdapter;
    public ViewPagerLayoutManager viewManager;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/story/profile/view/VideoWrapperFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VideoWrapperFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        com_ss_android_ugc_aweme_story_profile_view_VideoWrapperFragment_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForFragment(this, i, strArr, iArr);
    }

    public final int getCurrentPosition() {
        return this.currentPosition;
    }

    public final RecyclerView getRecyclerVideoArea() {
        RecyclerView recyclerView = this.recyclerVideoArea;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerVideoArea");
        return null;
    }

    public final C1323500kR7 getViewAdapter() {
        C1323500kR7 c1323500kR7 = this.viewAdapter;
        if (c1323500kR7 != null) {
            return c1323500kR7;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewAdapter");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.story.profile.view.SlideStoryMoreOpinionsMenuListener
    public void onDismissMenu() {
        AwemeWithComment awemeWithComment;
        if (!this.mIsDownloading && !this.mIsDeleting && (awemeWithComment = this.mAwemeWithComment) != null) {
            C1323540kRB.LIZ(awemeWithComment);
        }
    }

    @JvmStatic
    public static final VideoWrapperFragment newInstance() {
        Companion.getClass();
        VideoWrapperFragment videoWrapperFragment = new VideoWrapperFragment();
        videoWrapperFragment.setArguments(new Bundle());
        return videoWrapperFragment;
    }

    @Override // com.ss.android.ugc.aweme.story.profile.view.SlideStoryMoreOpinionsMenuListener
    public void onDownloadSelected() {
        if (Build.VERSION.SDK_INT < 33 && !vV()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
        } else {
            uV();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        AwemeWithComment awemeWithComment = this.mAwemeWithComment;
        if (awemeWithComment != null) {
            Set<InterfaceC1323550kRC> set = C1323540kRB.LIZ;
            Iterator<InterfaceC1323550kRC> it = C1323540kRB.LIZ.iterator();
            while (it.hasNext()) {
                it.next().LLLZLZ(awemeWithComment);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0kRG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AwemeWithComment awemeWithComment = this.a.mAwemeWithComment;
                    if (awemeWithComment != null) {
                        C1323540kRB.LIZ(awemeWithComment);
                    }
                }
            });
        }
    }

    public VideoWrapperFragment() {
        AllStoryApi.LIZ.getClass();
        Object objCreate = C1323640kRL.LIZJ.createNewRetrofit(C1323640kRL.LIZIZ).create(AllStoryApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.api = (AllStoryApi) objCreate;
        this.loadMoreParams = new C2079407yX(0L, 1);
    }

    public final boolean vV() {
        if (getContext() == null) {
            return false;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        if (ContextCompat.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            return false;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        if (PermissionChecker.LIZIZ(context2, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            return false;
        }
        return true;
    }

    public final void loadData() {
        if (this.loadMoreParams.LIZIZ > 0 && !this.loading) {
            if (!NetworkUtils.isNetworkAvailable(getContext())) {
                DmtToast.makeNeutralToast(getContext(), R.string.network_unavailable).show();
                return;
            }
            this.loading = true;
            AllStoryApi allStoryApi = this.api;
            long j = this.loadMoreParams.LIZ;
            String id = TimeZone.getDefault().getID();
            Intrinsics.checkNotNullExpressionValue(id, "getID(...)");
            allStoryApi.getAllStory(j, 30, id).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<AllStoryResponse>() { // from class: X.0kRJ
                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onComplete() {
                    this.a.loading = false;
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.a.loading = false;
                }

                @Override // io.reactivex.Observer
                public final void onNext(AllStoryResponse allStoryResponse) {
                    AllStoryResponse t2 = allStoryResponse;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    List<DailyStory> dailyStoryList = t2.getDailyStoryList();
                    if (dailyStoryList != null) {
                        for (DailyStory dailyStory : dailyStoryList) {
                            LogPbBean logpb = t2.getLogpb();
                            if (dailyStory != null) {
                                for (AwemeWithComment awemeWithComment : dailyStory.getStoryList()) {
                                    if (awemeWithComment != null) {
                                        awemeWithComment.setLogPb(logpb);
                                    }
                                }
                            }
                        }
                    }
                    this.a.loadMoreParams = new C2079407yX(t2.getCursor(), t2.getHasMore());
                    ArrayList arrayList = new ArrayList(this.a.formatStoryList(t2));
                    C1323500kR7 viewAdapter = this.a.getViewAdapter();
                    viewAdapter.getClass();
                    int itemCount = viewAdapter.getItemCount();
                    viewAdapter.b.addAll(arrayList);
                    viewAdapter.notifyItemRangeInserted(itemCount, arrayList.size());
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.story.profile.view.SlideStoryMoreOpinionsMenuListener
    public void onDeleteSelected() {
        this.mIsDeleting = true;
        DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
        builder.setMessage(getResources().getString(R.string.__res_0x7f111e6e));
        builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS552S0100000_28(this, 30));
        builder.setPositiveButton(getString(R.string.__res_0x7f11647a), new ACListenerS562S0100000_42(this, 17));
        builder.create().showDefaultDialog().setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0kRI
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                VideoWrapperFragment videoWrapperFragment = this.a;
                videoWrapperFragment.mIsDeleting = false;
                AwemeWithComment awemeWithComment = videoWrapperFragment.mAwemeWithComment;
                if (awemeWithComment != null) {
                    C1323540kRB.LIZ(awemeWithComment);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.story.profile.view.SlideStoryMoreOpinionsMenuListener
    public void onPopMenu() {
        if (getViewAdapter().b.isEmpty()) {
            return;
        }
        if (this.currentPosition >= getViewAdapter().b.size()) {
            this.currentPosition = getViewAdapter().b.size() - 1;
        }
        AwemeWithComment awemeWithComment = getViewAdapter().b.get(this.currentPosition);
        this.mAwemeWithComment = awemeWithComment;
        Set<InterfaceC1323550kRC> set = C1323540kRB.LIZ;
        Intrinsics.checkNotNull(awemeWithComment);
        Intrinsics.checkNotNullParameter(awemeWithComment, "awemeWithComment");
        Iterator<InterfaceC1323550kRC> it = C1323540kRB.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LLLZLZ(awemeWithComment);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.085Q] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0kRH] */
    public final void uV() {
        Object objValueOf;
        LifeStory lifeStory;
        AbstractC2371731Hm4 c2371671Hly;
        AwemeWithComment awemeWithComment = this.mAwemeWithComment;
        if (awemeWithComment == null) {
            this.mIsDownloading = false;
            return;
        }
        Intrinsics.checkNotNull(awemeWithComment);
        this.mIsDownloading = true;
        Context context = getContext();
        LifeStory lifeStory2 = awemeWithComment.getLifeStory();
        final ?? r2 = new C085P<String>() { // from class: X.0kRH
            @Override // X.C085P
            public final void onFail() {
                AwemeWithComment awemeWithComment2 = this.LIZ.mAwemeWithComment;
                if (awemeWithComment2 != null) {
                    C1323540kRB.LIZ(awemeWithComment2);
                }
                this.LIZ.mIsDownloading = false;
            }

            @Override // X.C085P
            public final void onSuccess() {
                AwemeWithComment awemeWithComment2 = this.LIZ.mAwemeWithComment;
                if (awemeWithComment2 != null) {
                    C1323540kRB.LIZ(awemeWithComment2);
                }
                this.LIZ.mIsDownloading = false;
            }
        };
        if (lifeStory2 != null && context != null) {
            if (lifeStory2.getAwemeType() == 15) {
                c2371671Hly = new C2371661Hlx(context);
            } else {
                c2371671Hly = new C2371671Hly(context);
            }
            c2371671Hly.LIZLLL(lifeStory2, new InterfaceC2371801HmB() { // from class: X.085Q
                @Override // X.InterfaceC2371801HmB
                public final void onFail() {
                    r2.onFail();
                }

                @Override // X.InterfaceC2371801HmB
                public final void onSuccess() {
                    r2.onSuccess();
                }
            });
        }
        C1323630kRK c1323630kRK = new C1323630kRK();
        c1323630kRK.LIZ = "self";
        AwemeWithComment awemeWithComment2 = this.mAwemeWithComment;
        if (awemeWithComment2 != null && (lifeStory = awemeWithComment2.getLifeStory()) != null) {
            objValueOf = Long.valueOf(lifeStory.getAuthorUserId());
        } else {
            objValueOf = "";
        }
        c1323630kRK.LIZIZ = objValueOf.toString();
        c1323630kRK.LIZJ = awemeWithComment.getLifeStory().getGroupId();
        c1323630kRK.LJFF = awemeWithComment.getLogPb();
        c1323630kRK.LJ = "homepage_story";
        c1323630kRK.LIZLLL = "click_download_icon";
        c1323630kRK.post();
    }

    public final void setCurrentPosition(int i) {
        this.currentPosition = i;
    }

    public final void setRecyclerVideoArea(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.recyclerVideoArea = recyclerView;
    }

    public final void setViewAdapter(C1323500kR7 c1323500kR7) {
        Intrinsics.checkNotNullParameter(c1323500kR7, "<set-?>");
        this.viewAdapter = c1323500kR7;
    }

    @Override // X.C15F4
    public void onDeleteFail(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f11232c).show();
        AwemeWithComment awemeWithComment = this.mAwemeWithComment;
        if (awemeWithComment != null) {
            C1323540kRB.LIZ(awemeWithComment);
        }
        this.mIsDeleting = false;
    }

    public final List<AwemeWithComment> formatStoryList(AllStoryResponse allStoryResponse) {
        List<DailyStory> dailyStoryList = allStoryResponse.getDailyStoryList();
        if (dailyStoryList != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = dailyStoryList.iterator();
            while (it.hasNext()) {
                List<AwemeWithComment> storyList = ((DailyStory) it.next()).getStoryList();
                Intrinsics.checkNotNullExpressionValue(storyList, "getStoryList(...)");
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, storyList);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C15F4
    public void onDeleteSuccess(BaseResponse baseResponse) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(baseResponse, "baseResponse");
        AwemeWithComment awemeWithComment = this.mAwemeWithComment;
        if (awemeWithComment != null) {
            C1323500kR7 viewAdapter = getViewAdapter();
            viewAdapter.getClass();
            ArrayList arrayList = new ArrayList(viewAdapter.b);
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if (Intrinsics.areEqual(awemeWithComment.getStoryId(), ((AwemeWithComment) arrayList.get(i)).getStoryId())) {
                    viewAdapter.b.remove(i);
                    viewAdapter.c = true;
                    viewAdapter.notifyItemRemoved(i);
                    break;
                }
                i++;
            }
        }
        if (getViewAdapter().b.isEmpty() && (activity = getActivity()) != null) {
            activity.finish();
        }
        DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f112339).show();
        this.mIsDeleting = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.viewManager = new ViewPagerLayoutManager(getContext());
        setViewAdapter(new C1323500kR7(this));
        getRecyclerVideoArea().setAdapter(getViewAdapter());
        ViewPagerLayoutManager viewPagerLayoutManager = this.viewManager;
        ViewPagerLayoutManager viewPagerLayoutManager2 = null;
        if (viewPagerLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewManager");
            viewPagerLayoutManager = null;
        }
        InterfaceC2289151EcA interfaceC2289151EcA = new InterfaceC2289151EcA() { // from class: X.0kRF
            @Override // X.InterfaceC2289151EcA
            public final void LIZ() {
            }

            @Override // X.InterfaceC2289151EcA
            public final void onInitComplete() {
                View view2 = this.LIZ.getView();
                if (view2 != null) {
                    final VideoWrapperFragment videoWrapperFragment = this.LIZ;
                    TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0kRE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            VideoWrapperFragment videoWrapperFragment2 = videoWrapperFragment;
                            videoWrapperFragment2.mAwemeWithComment = videoWrapperFragment2.getViewAdapter().b.get(0);
                            AwemeWithComment awemeWithComment = videoWrapperFragment.mAwemeWithComment;
                            if (awemeWithComment == null) {
                                return;
                            }
                            Set<InterfaceC1323550kRC> set = C1323540kRB.LIZ;
                            Intrinsics.checkNotNull(awemeWithComment);
                            Iterator<InterfaceC1323550kRC> it = C1323540kRB.LIZ.iterator();
                            while (it.hasNext()) {
                                it.next().b1(awemeWithComment);
                            }
                            if (videoWrapperFragment.getViewAdapter().getItemCount() <= 3) {
                                videoWrapperFragment.loadData();
                            }
                        }
                    });
                }
            }

            @Override // X.InterfaceC2289151EcA
            public final void onPageSelected(int i) {
                this.LIZ.setCurrentPosition(i);
                VideoWrapperFragment videoWrapperFragment = this.LIZ;
                videoWrapperFragment.mAwemeWithComment = videoWrapperFragment.getViewAdapter().b.get(this.LIZ.getCurrentPosition());
                VideoWrapperFragment videoWrapperFragment2 = this.LIZ;
                if (videoWrapperFragment2.mAwemeWithComment == null) {
                    return;
                }
                View view2 = videoWrapperFragment2.getView();
                if (view2 != null) {
                    final VideoWrapperFragment videoWrapperFragment3 = this.LIZ;
                    TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0kRD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Set<InterfaceC1323550kRC> set = C1323540kRB.LIZ;
                            AwemeWithComment awemeWithComment = videoWrapperFragment3.mAwemeWithComment;
                            Intrinsics.checkNotNull(awemeWithComment);
                            Intrinsics.checkNotNullParameter(awemeWithComment, "awemeWithComment");
                            Iterator<InterfaceC1323550kRC> it = C1323540kRB.LIZ.iterator();
                            while (it.hasNext()) {
                                it.next().b1(awemeWithComment);
                            }
                        }
                    });
                }
                if (this.LIZ.getViewAdapter().getItemCount() <= i + 3) {
                    this.LIZ.loadData();
                }
            }
        };
        viewPagerLayoutManager.getClass();
        viewPagerLayoutManager.b = interfaceC2289151EcA;
        RecyclerView recyclerVideoArea = getRecyclerVideoArea();
        ViewPagerLayoutManager viewPagerLayoutManager3 = this.viewManager;
        if (viewPagerLayoutManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewManager");
        } else {
            viewPagerLayoutManager2 = viewPagerLayoutManager3;
        }
        recyclerVideoArea.setLayoutManager(viewPagerLayoutManager2);
        loadData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12c5, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vp9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setRecyclerVideoArea((RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public void com_ss_android_ugc_aweme_story_profile_view_VideoWrapperFragment__onRequestPermissionsResult$___twin___(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (i == 1) {
            if (Build.VERSION.SDK_INT < 33 && !vV()) {
                if (getContext() == null) {
                    return;
                }
                DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
                builder.setTitle(getString(R.string.__res_0x7f11868c));
                builder.setMessage(getString(R.string.__res_0x7f11868a));
                builder.setPositiveButton(getString(R.string.__res_0x7f11647a), new DialogInterface.OnClickListener() { // from class: X.0kRN
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                    }
                });
                return;
            }
            uV();
        }
    }

    public static void com_ss_android_ugc_aweme_story_profile_view_VideoWrapperFragment_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForFragment(VideoWrapperFragment videoWrapperFragment, int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        videoWrapperFragment.com_ss_android_ugc_aweme_story_profile_view_VideoWrapperFragment__onRequestPermissionsResult$___twin___(i, strArr, iArr);
    }
}
