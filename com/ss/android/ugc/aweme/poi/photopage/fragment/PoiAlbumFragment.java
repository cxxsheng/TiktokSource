package com.ss.android.ugc.aweme.poi.photopage.fragment;

import X.C0WZ9;
import X.C0WZH;
import X.C0XUD;
import X.C1315180kDh;
import X.C16H1;
import X.C2281308q0;
import X.C406310Fpi;
import X.C470470IQg;
import X.InterfaceC1017920cUF;
import Y.ACListenerS31S1100000_4;
import Y.ASListenerS5S0101000_42;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.poi.toolkit.fps.FpsKit;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.poi.photopage.fragment.PoiAlbumFragment;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageStatus;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumReportMode;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import com.ss.android.ugc.aweme.poi.photopage.model.RequestStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiAlbumFragment extends AmeBaseFragment {
    public static final /* synthetic */ int o = 0;
    public C16H1 d;
    public RecyclerView e;
    public C0WZ9 g;
    public GridLayoutManager h;
    public Integer j;
    public String k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f11734m;
    public boolean n;
    public Map<Integer, View> c = new LinkedHashMap();
    public int f = 1;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/photopage/fragment/PoiAlbumFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PoiAlbumFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        C0WZ9 c0wz9 = this.g;
        if (c0wz9 != null) {
            Iterator it = ((LinkedHashMap) c0wz9.C).entrySet().iterator();
            while (it.hasNext()) {
                C0WZH c0wzh = (C0WZH) ((Reference) ((Map.Entry) it.next()).getValue()).get();
                if (c0wzh != null) {
                    c0wzh.h2();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C0WZ9 c0wz9 = this.g;
        if (c0wz9 != null) {
            Iterator it = ((LinkedHashMap) c0wz9.C).entrySet().iterator();
            while (it.hasNext()) {
                C0WZH c0wzh = (C0WZH) ((Reference) ((Map.Entry) it.next()).getValue()).get();
                if (c0wzh != null) {
                    c0wzh.i2();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C0WZ9 c0wz9 = this.g;
        if (c0wz9 != null) {
            Iterator it = ((LinkedHashMap) c0wz9.C).entrySet().iterator();
            while (it.hasNext()) {
                C0WZH c0wzh = (C0WZH) ((Reference) ((Map.Entry) it.next()).getValue()).get();
                if (c0wzh != null) {
                    c0wzh.j2();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uV() {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.photopage.fragment.PoiAlbumFragment.uV():void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTagClick(C470470IQg albumTagClickEvent) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(albumTagClickEvent, "albumTagClickEvent");
        if (Intrinsics.areEqual(albumTagClickEvent.LIZ, this.k) && (recyclerView = this.e) != null) {
            recyclerView.scrollToPosition(0);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.j = Integer.valueOf(arguments.getInt("tab_index"));
            this.k = arguments.getString("tab_id");
            this.f11734m = arguments.getInt("scroll_index");
        }
        EventBusWrapper.register(this);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        RecyclerView recyclerView;
        super.setUserVisibleHint(z);
        C0WZ9 c0wz9 = this.g;
        if (c0wz9 != null) {
            Iterator it = ((LinkedHashMap) c0wz9.C).entrySet().iterator();
            while (it.hasNext()) {
                C0WZH c0wzh = (C0WZH) ((Reference) ((Map.Entry) it.next()).getValue()).get();
                if (c0wzh != null) {
                    c0wzh.m2(z);
                }
            }
        }
        if (z && (recyclerView = this.e) != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.16HS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.uV();
                }
            });
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReportError(C406310Fpi albumReportError) {
        int iIntValue;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(albumReportError, "albumReportError");
        if (!Intrinsics.areEqual(albumReportError.LIZ, this.k)) {
            return;
        }
        if (albumReportError.LIZIZ == AlbumReportMode.OPEN.getValue() && (recyclerView = this.e) != null) {
            recyclerView.setPadding(0, 0, 0, 0);
        }
        if (albumReportError.LIZIZ == AlbumReportMode.CLOSE.getValue()) {
            RecyclerView recyclerView2 = this.e;
            if (recyclerView2 != null) {
                C16H1 c16h1 = this.d;
                if (c16h1 != null && (mutableLiveData = c16h1.g) != null && (value = mutableLiveData.getValue()) != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                recyclerView2.setPadding(0, iIntValue, 0, 0);
            }
            RecyclerView recyclerView3 = this.e;
            if (recyclerView3 != null) {
                recyclerView3.scrollToPosition(0);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<String> mutableLiveData;
        HashMap<String, RequestStatus> map;
        MutableLiveData<String> mutableLiveData2;
        HashMap<String, RequestStatus> map2;
        HashMap<String, AlbumPageInfo> map3;
        MutableLiveData<Integer> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        MutableLiveData<PhotoData> mutableLiveData5;
        MutableLiveData<AlbumPageStatus> mutableLiveData6;
        MutableLiveData<String> mutableLiveData7;
        Integer num;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d = (C16H1) C0XUD.LIZ(getActivity(), C16H1.class);
        String str = this.k;
        if (str != null) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            builder.LIZLLL(R.drawable.__res_0x7f0840bf);
            builder.title(R.string.__res_0x7f11b48d);
            builder.desc(R.string.__res_0x7f11b489);
            ButtonStyle buttonStyle = ButtonStyle.BORDER;
            builder.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS31S1100000_4(this, str, 9));
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getContext());
            builder2.title(R.string.__res_0x7f116952);
            builder2.desc(R.string.__res_0x7f1169b3);
            builder2.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS31S1100000_4(this, str, 8));
            DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
            DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.jjs);
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild2);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            ((DmtStatusView) _$_findCachedViewById(R.id.jjs)).setForceLightTheme(Boolean.TRUE);
        }
        final String str2 = this.k;
        if (str2 != null && (num = this.j) != null) {
            int iIntValue = num.intValue();
            C16H1 c16h1 = this.d;
            if (c16h1 != null) {
                C0WZ9 c0wz9 = new C0WZ9(this.e, c16h1, iIntValue, str2, this);
                this.g = c0wz9;
                RecyclerView recyclerView2 = this.e;
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(c0wz9);
                }
                C0WZ9 c0wz92 = this.g;
                if (c0wz92 != null) {
                    c0wz92.p = new GridLayoutManager.SpanSizeLookup() { // from class: X.16HN
                        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                        public final int getSpanSize(int i) {
                            C0WZ9 c0wz93 = this.LIZ.g;
                            if (c0wz93 != null && c0wz93.getItemViewType(i) == 10086) {
                                return 1;
                            }
                            return 2;
                        }
                    };
                }
            }
            final Context context = getContext();
            if (context != null && (recyclerView = this.e) != null) {
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(context) { // from class: X.05Sp
                    public final int a;

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.a = (int) UIUtils.dip2Px(context, 70.0f);
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        int itemCount = state.getItemCount();
                        if (itemCount > 0 && parent.getChildLayoutPosition(view2) == itemCount - 1) {
                            outRect.set(0, 0, 0, this.a);
                        }
                    }
                });
            }
            C1315180kDh.LIZIZ(this.e, new InterfaceC1017920cUF() { // from class: X.16HA
                @Override // X.InterfaceC1017920cUF
                public final void preload() {
                    C16H1 c16h12 = this.d;
                    if (c16h12 != null) {
                        c16h12.Yk1(4, str2);
                    }
                    this.f = 4;
                }

                @Override // X.InterfaceC1017920cUF
                public final boolean hasMore() {
                    HashMap<String, AlbumPageInfo> map4;
                    AlbumPageInfo albumPageInfo;
                    Boolean hasMore;
                    C16H1 c16h12 = this.d;
                    if (c16h12 != null && (map4 = c16h12.k) != null && (albumPageInfo = map4.get(str2)) != null && (hasMore = albumPageInfo.getHasMore()) != null) {
                        return hasMore.booleanValue();
                    }
                    return false;
                }

                @Override // X.InterfaceC1017920cUF
                public final void handleHasMore(boolean z) {
                    PoiAlbumFragment poiAlbumFragment = this;
                    if (z) {
                        C0WZ9 c0wz93 = poiAlbumFragment.g;
                        if (c0wz93 != null) {
                            c0wz93.resetLoadMoreState();
                            return;
                        }
                        return;
                    }
                    C0WZ9 c0wz94 = poiAlbumFragment.g;
                    if (c0wz94 == null) {
                        return;
                    }
                    c0wz94.LLLLLLLLLL();
                }
            }, 5, true);
            RecyclerView recyclerView3 = this.e;
            if (recyclerView3 != null) {
                recyclerView3.addOnScrollListener(new ASListenerS5S0101000_42(this, iIntValue, 1));
            }
            RecyclerView recyclerView4 = this.e;
            if (recyclerView4 != null) {
                FpsKit.INSTANCE.bindScrollFpsMonitor(recyclerView4, "life_album_photo");
            }
        }
        String str3 = this.k;
        if (str3 != null) {
            C16H1 c16h12 = this.d;
            if (c16h12 != null && (mutableLiveData7 = c16h12.f4273t) != null) {
                mutableLiveData7.observe(this, new C2281308q0(new ALambdaS167S1100000_42(str3, this, 15)));
            }
            C16H1 c16h13 = this.d;
            if (c16h13 != null && (mutableLiveData6 = c16h13.i) != null) {
                mutableLiveData6.observe(this, new C2281308q0(new ALambdaS926S0100000_42(this, 416)));
            }
            C16H1 c16h14 = this.d;
            if (c16h14 != null && (mutableLiveData5 = c16h14.z) != null) {
                mutableLiveData5.observe(this, new C2281308q0(new ALambdaS926S0100000_42(this, 417)));
            }
            C16H1 c16h15 = this.d;
            if (c16h15 != null && (mutableLiveData4 = c16h15.A) != null) {
                mutableLiveData4.observe(this, new C2281308q0(new ALambdaS926S0100000_42(this, 418)));
            }
            C16H1 c16h16 = this.d;
            if (c16h16 != null && (mutableLiveData3 = c16h16.g) != null) {
                mutableLiveData3.observe(this, new C2281308q0(new ALambdaS926S0100000_42(this, 419)));
            }
        }
        String str4 = this.k;
        if (str4 != null) {
            C16H1 c16h17 = this.d;
            if (c16h17 == null || (map3 = c16h17.k) == null || map3.get(str4) == null) {
                if (!NetworkUtils.isNetworkAvailable(getContext())) {
                    C16H1 c16h18 = this.d;
                    if (c16h18 != null && (map2 = c16h18.u) != null) {
                        map2.put(str4, RequestStatus.FAIL);
                    }
                    C16H1 c16h19 = this.d;
                    if (c16h19 != null && (mutableLiveData2 = c16h19.f4273t) != null) {
                        mutableLiveData2.setValue(str4);
                        return;
                    }
                    return;
                }
                C16H1 c16h110 = this.d;
                if (c16h110 != null && (map = c16h110.u) != null) {
                    map.put(str4, RequestStatus.LOADING);
                }
                C16H1 c16h111 = this.d;
                if (c16h111 != null && (mutableLiveData = c16h111.f4273t) != null) {
                    mutableLiveData.setValue(str4);
                }
                C16H1 c16h112 = this.d;
                if (c16h112 != null) {
                    c16h112.Yk1(1, str4);
                }
                this.f = 1;
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d28fb, viewGroup, false);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        this.h = gridLayoutManager;
        gridLayoutManager.setOrientation(1);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ah6);
        this.e = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.h);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
