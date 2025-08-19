package com.ss.android.ugc.aweme.tools.cutsamemv.detail;

import X.C05U6;
import X.C1324980kTV;
import X.C1325640kUZ;
import X.C1354605Bt;
import X.C2248501Csn;
import X.C432600Gr1;
import X.C432630Gr4;
import X.C759160TjT;
import X.C765500Tth;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS46S0100000_9;
import Y.AConsumerS97S0100000_9;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.material.IFamiliarVideoCutService;
import com.ss.android.ugc.aweme.material.VideoCutDownloadStatusChangeEvent;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.mvtheme.IViewHolderSelectListener;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import io.reactivex.subjects.BehaviorSubject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes2.dex */
public final class SingleMvDetailFragment extends Fragment implements IViewHolderSelectListener, SceneInterface {
    public static final /* synthetic */ int z = 0;
    public NewMvItem c;
    public String d;
    public String e;
    public String f;
    public String g;
    public ViewGroup h;
    public DmtTextView j;
    public View k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f13089m;
    public int n;
    public boolean o;
    public boolean p;
    public final BehaviorSubject<Boolean> q;
    public final BehaviorSubject<Boolean> r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f13090t;
    public String u;
    public String v;
    public final String w;
    public final String x;
    public final Lazy y;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tools/cutsamemv/detail/SingleMvDetailFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SingleMvDetailFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        xV();
    }

    public final IFamiliarVideoCutService getFamiliarVideoCutService() {
        IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ = FamiliarVideoCutServiceImpl.LJIJJ();
        Intrinsics.checkNotNullExpressionValue(iFamiliarVideoCutServiceLJIJJ, "getService(...)");
        return iFamiliarVideoCutServiceLJIJJ;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C432630Gr4.LIZJ(null);
        EventBusWrapper.unregister(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        this.r.onNext(Boolean.FALSE);
    }

    public final DetailViewModel uV() {
        return (DetailViewModel) this.y.getValue();
    }

    public final void dismissCancelDownloadButton() {
        View view = this.k;
        if (view != null) {
            view.setVisibility(8);
        }
        getFamiliarVideoCutService().LIZIZ();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        Serializable serializableExtra;
        FeedParam feedParam;
        Intent intent;
        super.onStart();
        FragmentActivity activity = getActivity();
        HashMap<String, String> map = null;
        if (activity != null && (intent = activity.getIntent()) != null) {
            serializableExtra = intent.getSerializableExtra("key_detail_feed_param");
        } else {
            serializableExtra = null;
        }
        if ((serializableExtra instanceof FeedParam) && (feedParam = (FeedParam) serializableExtra) != null) {
            map = feedParam.extra;
        }
        CreativeMonitorExperiment.LJII("trends_page_middle_page_show", new ALambdaS912S0100000_28(map, (HashMap<String, String>) 594));
    }

    public SingleMvDetailFragment() {
        BehaviorSubject<Boolean> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.q = behaviorSubjectCreate;
        BehaviorSubject<Boolean> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.r = behaviorSubjectCreate2;
        final AFLambdaS422S0000000_9 aFLambdaS422S0000000_9 = AFLambdaS422S0000000_9.get$arr$(63);
        Observable observableCombineLatest = Observable.combineLatest(behaviorSubjectCreate, behaviorSubjectCreate2, new BiFunction(aFLambdaS422S0000000_9) { // from class: X.0Grx
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS422S0000000_9, "function");
                this.LIZ = aFLambdaS422S0000000_9;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCombineLatest, "combineLatest(...)");
        observableCombineLatest.subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 704), 79));
        this.s = "music_detail";
        this.w = "single_song";
        this.x = "aweme_single_song";
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 271));
    }

    public final void xV() {
        NewMvItem newMvItem = this.c;
        if (newMvItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("item");
            newMvItem = null;
        }
        if (newMvItem.isJianying()) {
            ImageView imageView = this.l;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f0816f7);
            }
            if (!getFamiliarVideoCutService().LJIILJJIL(C765500Tth.LIZIZ())) {
                int i = this.n;
                if (i > 0 && i != 100) {
                    ImageView imageView2 = this.l;
                    if (imageView2 != null) {
                        C759160TjT.LIZ(imageView2);
                    }
                    if (this.o) {
                        DmtTextView dmtTextView = this.j;
                        if (dmtTextView != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("继续下载");
                            sb.append(this.n);
                            sb.append('%');
                            dmtTextView.setText(StringBuilderCache.release(sb));
                        }
                    } else {
                        DmtTextView dmtTextView2 = this.j;
                        if (dmtTextView2 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("下载中");
                            sb2.append(this.n);
                            sb2.append('%');
                            dmtTextView2.setText(StringBuilderCache.release(sb2));
                        }
                        getFamiliarVideoCutService().LIZIZ();
                    }
                    setDownloadProgress(this.n);
                    if (getFamiliarVideoCutService().LIZJ()) {
                        View view = this.k;
                        if (view != null) {
                            view.setVisibility(0);
                        }
                        View view2 = this.k;
                        if (view2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 4207));
                            return;
                        }
                        return;
                    }
                    return;
                }
                ImageView imageView3 = this.l;
                if (imageView3 != null) {
                    C759160TjT.LJ(imageView3);
                }
                DmtTextView dmtTextView3 = this.j;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText("下载剪映使用");
                }
                setDownloadProgress(100);
                dismissCancelDownloadButton();
                return;
            }
            DmtTextView dmtTextView4 = this.j;
            if (dmtTextView4 != null) {
                dmtTextView4.setText(getString(R.string.__res_0x7f116106));
            }
            ImageView imageView4 = this.l;
            if (imageView4 != null) {
                C759160TjT.LJ(imageView4);
            }
            setDownloadProgress(100);
            dismissCancelDownloadButton();
            return;
        }
        ImageView imageView5 = this.l;
        if (imageView5 != null) {
            imageView5.setImageResource(R.drawable.__res_0x7f08298a);
        }
        ImageView imageView6 = this.l;
        if (imageView6 != null) {
            C759160TjT.LJ(imageView6);
        }
        DmtTextView dmtTextView5 = this.j;
        if (dmtTextView5 != null) {
            dmtTextView5.setText(getString(R.string.__res_0x7f116106));
        }
        setDownloadProgress(100);
        dismissCancelDownloadButton();
    }

    public final void setDownloadProgress(int i) {
        ImageView imageView = this.f13089m;
        Drawable drawable = null;
        if (imageView != null) {
            drawable = imageView.getDrawable();
        }
        if ((drawable instanceof ClipDrawable) && drawable != null) {
            drawable.setLevel(i * 100);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IViewHolderSelectListener
    public final void onSelectStateChange(boolean z2) {
        this.q.onNext(Boolean.valueOf(z2));
        if (!z2) {
            try {
                CreativeMonitorExperiment.LJII("mv_slide_down", new ALambdaS893S0100000_9(this, 708));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.cut.de.sin4", "oselsta1cha", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void wV(String str) {
        Serializable serializableExtra;
        FeedParam feedParam;
        Intent intent;
        FragmentActivity activity = getActivity();
        HashMap<String, String> map = null;
        if (activity != null && (intent = activity.getIntent()) != null) {
            serializableExtra = intent.getSerializableExtra("key_detail_feed_param");
        } else {
            serializableExtra = null;
        }
        if ((serializableExtra instanceof FeedParam) && (feedParam = (FeedParam) serializableExtra) != null) {
            map = feedParam.extra;
        }
        CreativeMonitorExperiment.LJII("trends_page_middle_page_click", new ALambdaS153S1100000_28((HashMap) map, (HashMap<String, String>) str, (String) 19));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        NewMvItem newMvItem;
        String string;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments == null || (newMvItem = (NewMvItem) arguments.getParcelable("new_mv_item")) == null) {
            newMvItem = new NewMvItem(0, -1L, new Video(), false, null, null, new ArrayList(), "", false, null, null, null);
        }
        this.c = newMvItem;
        Bundle arguments2 = getArguments();
        String string4 = null;
        if (arguments2 != null) {
            string = arguments2.getString("from_group_id");
        } else {
            string = null;
        }
        this.d = string;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string2 = arguments3.getString("group_id");
        } else {
            string2 = null;
        }
        this.e = string2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            string3 = arguments4.getString("creation_id");
        } else {
            string3 = null;
        }
        this.f = string3;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            string4 = arguments5.getString("music_id");
        }
        this.g = string4;
        this.r.onNext(Boolean.TRUE);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        FeedParam feedParam;
        HashMap<String, String> map;
        Intent intent;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        Serializable serializableExtra = null;
        if (activity != null && (intent = activity.getIntent()) != null) {
            serializableExtra = intent.getSerializableExtra("key_detail_feed_param");
        }
        if ((serializableExtra instanceof FeedParam) && (feedParam = (FeedParam) serializableExtra) != null && (map = feedParam.extra) != null) {
            this.f13090t = map.get("enter_method");
            this.u = map.get("shoot_enter_method");
            this.v = map.get("trends_id");
            String str = map.get("enter_from");
            if (str != null && str.length() != 0) {
                this.s = str;
            }
        }
    }

    public final void initView(View view) {
        try {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            NewMvItem newMvItem = this.c;
            if (newMvItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("item");
                newMvItem = null;
            }
            String str = this.s;
            fragmentTransactionBeginTransaction.add(R.id.rv__res_0x7f0a7616, C432600Gr1.LIZ(newMvItem, null, 0, str, this.d, str, this.f13090t));
            Result.m1866constructorimpl(Integer.valueOf(fragmentTransactionBeginTransaction.commitAllowingStateLoss()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.cut.de.sin4", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._46b_res_0x7f0ac9c4);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d0adf);
        try {
            Result.m1866constructorimpl(viewStub.inflate());
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.cut.de.sin4", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rw4);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5gy_res_0x7f0acef1);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv__res_0x7f0a3cff);
        C05U6.LIZ(this.h);
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewGroup, new ALambdaS893S0100000_9(this, 705));
        }
        uV().Yk1().observe(getViewLifecycleOwner(), new C1354605Bt(new ALambdaS893S0100000_9(this, 706)));
        this.f13089m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_8);
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nhy);
    }

    @Subscribe
    public final void onVideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (isDetached()) {
            return;
        }
        switch (C1325640kUZ.LIZ[event.LIZ.ordinal()]) {
            case 1:
                this.n = 0;
                xV();
                if (this.p) {
                    FragmentActivity activity = getActivity();
                    if (activity == null) {
                        return;
                    } else {
                        mobShowTransferInstallStatus(activity, "download_cancel");
                    }
                }
                this.p = false;
                return;
            case 2:
                this.o = false;
                xV();
                this.p = true;
                FragmentActivity activity2 = getActivity();
                if (activity2 == null) {
                    return;
                }
                mobShowTransferInstallStatus(activity2, "download_start");
                return;
            case 3:
                int i = event.LIZJ;
                this.o = false;
                this.n = i;
                xV();
                this.p = true;
                return;
            case 4:
                int i2 = event.LIZJ;
                this.o = true;
                this.n = i2;
                xV();
                this.p = true;
                FragmentActivity activity3 = getActivity();
                if (activity3 == null) {
                    return;
                }
                mobShowTransferInstallStatus(activity3, "download_suspend");
                return;
            case 5:
                xV();
                this.p = false;
                return;
            case 6:
                this.o = false;
                xV();
                this.p = false;
                return;
            case 7:
                this.o = false;
                xV();
                this.p = false;
                this.n = event.LIZJ;
                FragmentActivity activity4 = getActivity();
                if (activity4 == null) {
                    return;
                }
                mobShowTransferInstallStatus(activity4, "download_finish");
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void vV(View view) {
        FeedParam feedParam;
        HashMap<String, String> map;
        String str;
        Intent intent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rw3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x7m);
        FragmentActivity activity = getActivity();
        Serializable serializableExtra = null;
        if (activity != null && (intent = activity.getIntent()) != null) {
            serializableExtra = intent.getSerializableExtra("key_detail_feed_param");
        }
        if ((serializableExtra instanceof FeedParam) && (feedParam = (FeedParam) serializableExtra) != null && (map = feedParam.extra) != null && (str = map.get("follow_shoot_schema")) != null && str.length() != 0) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS46S0100000_9(this, 39));
                return;
            }
            return;
        }
        if (C2248501Csn.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rw3);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                C759160TjT.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divider);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 == null) {
                return;
            }
            C759160TjT.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            return;
        }
        uV().Yk1().observe(getViewLifecycleOwner(), new C1354605Bt(new ALambdaS232S0300000_9(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.put), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pfg), 57)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1324980kTV createJumpToLvRequest(Long l) {
        Serializable serializableExtra;
        FeedParam feedParam;
        String serverJumpLvSchema;
        String string;
        String stringExtra;
        String stringExtra2;
        Intent intent;
        String stringExtra3;
        Intent intent2;
        Intent intent3;
        Intent intent4;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "aweme";
        }
        String str = (String) callScope.getCallResult().value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(this.s);
        String strRelease = StringBuilderCache.release(sb);
        FragmentActivity activity = getActivity();
        String str2 = null;
        if (activity != null && (intent4 = activity.getIntent()) != null) {
            serializableExtra = intent4.getSerializableExtra("key_detail_feed_param");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof FeedParam) {
            feedParam = (FeedParam) serializableExtra;
        } else {
            feedParam = null;
        }
        String str3 = "";
        if (feedParam == null || (serverJumpLvSchema = feedParam.getServerJumpLvSchema()) == null) {
            serverJumpLvSchema = "";
        }
        FragmentActivity activity2 = getActivity();
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        String str4 = this.d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            NewMvItem newMvItem = this.c;
            if (newMvItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("item");
                newMvItem = null;
            }
            CutsameDataItem cutsameDataItem = newMvItem.getCutsameDataItem();
            if (cutsameDataItem != null) {
                Integer numValueOf = Integer.valueOf(cutsameDataItem.getFreePaidTemplate());
                if (numValueOf.intValue() != -1) {
                    str2 = (String) linkedHashMap.put("free_paid_template", String.valueOf(numValueOf.intValue()));
                }
            }
            Result.m1866constructorimpl(str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.cut.de.sin4", "cjutlvre", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 == null || (intent3 = activity3.getIntent()) == null || (stringExtra = intent3.getStringExtra("author_id")) == null) {
            stringExtra = "";
        }
        linkedHashMap.put("author_id", stringExtra);
        FragmentActivity activity4 = getActivity();
        if (activity4 == null || (intent2 = activity4.getIntent()) == null || (stringExtra2 = intent2.getStringExtra("from_entrance")) == null) {
            stringExtra2 = "";
        }
        linkedHashMap.put("from_entrance", stringExtra2);
        FragmentActivity activity5 = getActivity();
        if (activity5 != null && (intent = activity5.getIntent()) != null && (stringExtra3 = intent.getStringExtra("diversion_enter_from")) != null) {
            str3 = stringExtra3;
        }
        linkedHashMap.put("diversion_enter_from", str3);
        return new C1324980kTV(serverJumpLvSchema, activity2, string, str4, null, "single_song", strRelease, null, linkedHashMap, this.v, this.u);
    }

    public final void mobShowTransferInstallStatus(Context context, String str) {
        int i;
        String uid;
        User author;
        IFamiliarVideoCutService familiarVideoCutService = getFamiliarVideoCutService();
        boolean zLJIILJJIL = FamiliarVideoCutServiceImpl.LJIJJ().LJIILJJIL(context);
        NewMvItem newMvItem = this.c;
        NewMvItem newMvItem2 = null;
        if (newMvItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("item");
            newMvItem = null;
        }
        if (newMvItem.getType() == 1) {
            i = 0;
        } else {
            i = 1;
        }
        NewMvItem newMvItem3 = this.c;
        if (newMvItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("item");
            newMvItem3 = null;
        }
        long id = newMvItem3.getId();
        NewMvItem newMvItem4 = this.c;
        if (newMvItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("item");
        } else {
            newMvItem2 = newMvItem4;
        }
        CutsameDataItem cutsameDataItem = newMvItem2.getCutsameDataItem();
        String str2 = "";
        if (cutsameDataItem == null || (author = cutsameDataItem.getAuthor()) == null || (uid = author.getUid()) == null) {
            uid = "";
        }
        String str3 = this.d;
        if (str3 != null) {
            str2 = str3;
        }
        familiarVideoCutService.LJIILL(str, zLJIILJJIL ? 1 : 0, i, id, uid, str2, "anchor", null);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Object obj;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        try {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12c0, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            vV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            EventBusWrapper.register(this);
            ((MutableLiveData) uV().c.getValue()).setValue(Boolean.valueOf(C2248501Csn.LIZ()));
            uV().f = 0;
            uV().d = false;
            uV().Zk1();
            IFamiliarVideoCutService familiarVideoCutService = getFamiliarVideoCutService();
            Context context = getContext();
            if (context != null) {
                familiarVideoCutService.LJIIJ(context);
            }
            Result.m1866constructorimpl(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            obj = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.cut.de.sin4", "ocv", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        return (View) obj2;
    }
}
