package com.ss.android.ugc.aweme.teen.albumfeed.ui.panel;

import X.AbstractC1304120jvr;
import X.AbstractC1305930jym;
import X.C1305840jyd;
import X.C1305920jyl;
import X.C1306220jzF;
import X.C1308400k2l;
import X.C1309370k4K;
import X.C1865690yXc;
import X.C512580Jwj;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumVideoMobPresenter;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.playcontrol.TeenAlbumPlayControlContext;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.viewholder.TeenAlbumFeedViewHolder;
import com.ss.android.ugc.aweme.teen.albumfeed.viewmodel.TeenAlbumActivityVM;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAlbumFeedPanel extends TeenBaseFeedPanel {
    public final Lazy A;
    public final Lazy u;
    public ConstraintLayout v;
    public LottieAnimationView w;
    public ImageView x;
    public TeenAlbumInfo y;
    public TeenAlbumPlayControlContext z;

    public final TeenAlbumActivityVM LLILZ() {
        return (TeenAlbumActivityVM) this.u.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    /* renamed from: LLILZIL, reason: merged with bridge method [inline-methods] */
    public final C1306220jzF LLIILII() {
        return (C1306220jzF) this.A.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final AbstractC1305930jym LLILII() {
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final Fragment fragment = getFragment();
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        final MobParams mobParams = this.a;
        final C1308400k2l c1308400k2l = this.p;
        return new AbstractC1305930jym(context, fragment, mobParams, c1308400k2l) { // from class: X.0jyj
            public final Fragment b;
            public final MobParams c;
            public final C1308400k2l d;

            @Override // X.AbstractC1305930jym
            public final int LJJII() {
                return R.layout.__res_0x7f0d3622;
            }

            @Override // X.AbstractC1305930jym
            public final InterfaceC1306000jyt LJJI(int i, View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TeenAlbumFeedViewHolder(itemView, this.b, this.c, this.d);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                Intrinsics.checkNotNullParameter(c1308400k2l, "feedAdaptationHelper");
                this.b = fragment;
                this.c = mobParams;
                this.d = c1308400k2l;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroyView() {
        super.onDestroyView();
        TeenAlbumPlayControlContext teenAlbumPlayControlContext = this.z;
        if (teenAlbumPlayControlContext != null) {
            QmiHandler.removeCallbacksAndMessages2((Handler) teenAlbumPlayControlContext.LIZLLL.getValue(), null);
        }
    }

    public TeenAlbumFeedPanel() {
        super(2, 1);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 671));
        this.A = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 672));
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final void LLIL() {
        MutableLiveData<List<Aweme>> mutableLiveData;
        boolean z;
        long jLongValue;
        TeenAlbumStatus teenAlbumStatusCopy;
        C1306220jzF c1306220jzFLLIILII;
        MutableLiveData<Integer> mutableLiveData2;
        C1306220jzF c1306220jzFLLIILII2;
        TeenAlbumStatus status;
        TeenAlbumStatus status2;
        Long recordProgress;
        C1306220jzF c1306220jzFLLIILII3 = LLIILII();
        TeenAlbumInfo teenAlbumInfoCopy = null;
        if (c1306220jzFLLIILII3 != null && (mutableLiveData = c1306220jzFLLIILII3.a) != null) {
            List<Aweme> value = mutableLiveData.getValue();
            int i = 0;
            if (value != null && !value.isEmpty()) {
                int iLIZ = C1305920jyl.LIZ(this.y);
                if (value != null && !value.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                int i2 = -1;
                if (!z && iLIZ != -1) {
                    Iterator it = CollectionsKt___CollectionsKt.toList(value).iterator();
                    int i3 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (C1305920jyl.LIZ(((Aweme) next).teenAlbumInfo) == iLIZ) {
                            i2 = i3;
                            if (i2 >= 0) {
                                i = i2;
                            }
                        } else {
                            i3 = i4;
                        }
                    }
                }
                Aweme aweme = value.get(i);
                TeenAlbumInfo teenAlbumInfo = this.y;
                if (teenAlbumInfo != null && (status2 = teenAlbumInfo.getStatus()) != null && (recordProgress = status2.getRecordProgress()) != null) {
                    jLongValue = recordProgress.longValue();
                } else {
                    jLongValue = 0;
                }
                TeenAlbumInfo teenAlbumInfo2 = aweme.teenAlbumInfo;
                if (teenAlbumInfo2 != null && (status = teenAlbumInfo2.getStatus()) != null) {
                    teenAlbumStatusCopy = status.copy(status.currentEpisode, status.recordEpisode, status.totalEpisode, Long.valueOf(jLongValue), status.playTimes);
                } else {
                    teenAlbumStatusCopy = null;
                }
                TeenAlbumInfo teenAlbumInfo3 = aweme.teenAlbumInfo;
                if (teenAlbumInfo3 != null) {
                    teenAlbumInfoCopy = teenAlbumInfo3.copy(teenAlbumInfo3.albumId, teenAlbumInfo3.title, teenAlbumInfo3.coverUrlModel, teenAlbumInfo3.autoGenCover, teenAlbumInfo3.dynamicCover, teenAlbumStatusCopy, teenAlbumInfo3.orientation, teenAlbumInfo3.icon, teenAlbumInfo3.source, teenAlbumInfo3.collectStatus, teenAlbumInfo3.ipExtraInfo, teenAlbumInfo3.fakeAlbumType, teenAlbumInfo3.clipCover, teenAlbumInfo3.pageToken);
                }
                aweme.teenAlbumInfo = teenAlbumInfoCopy;
                if (i > 0 && (c1306220jzFLLIILII2 = LLIILII()) != null) {
                    c1306220jzFLLIILII2.v = true;
                }
                LLIIIZ().setData(CollectionsKt___CollectionsKt.toList(value));
                if (i > 0 && (c1306220jzFLLIILII = LLIILII()) != null && (mutableLiveData2 = c1306220jzFLLIILII.f3141m) != null) {
                    mutableLiveData2.setValue(Integer.valueOf(i2));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final AbstractC1304120jvr LLILL(TeenAmeBaseFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new TeenAlbumVideoMobPresenter(it);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        TeenAlbumInfo teenAlbumInfo = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("album_info");
        } else {
            serializable = null;
        }
        if (serializable instanceof TeenAlbumInfo) {
            teenAlbumInfo = (TeenAlbumInfo) serializable;
        }
        this.y = teenAlbumInfo;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final void LLII(int i) {
        MutableLiveData<Boolean> mutableLiveData;
        if (i == 3 || (i == 1 && LLIIIZ().getCount() <= 3)) {
            C1306220jzF c1306220jzFLLIILII = LLIILII();
            if (c1306220jzFLLIILII != null && (mutableLiveData = c1306220jzFLLIILII.j) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        super.LLII(i);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel, X.InterfaceC1304110jvq
    public final Aweme LJLLI(String str) {
        MutableLiveData<List<Aweme>> mutableLiveData;
        List<Aweme> value;
        Aweme aweme;
        Aweme awemeLJLLI = super.LJLLI(str);
        if (awemeLJLLI == null) {
            C1306220jzF c1306220jzFLLIILII = LLIILII();
            if (c1306220jzFLLIILII == null || (mutableLiveData = c1306220jzFLLIILII.a) == null || (value = mutableLiveData.getValue()) == null || value.isEmpty()) {
                return null;
            }
            C1305840jyd c1305840jydLLIILZL = LLIILZL();
            if (c1305840jydLLIILZL != null) {
                aweme = c1305840jydLLIILZL.b;
            } else {
                aweme = null;
            }
            if (C1309370k4K.LIZJ(aweme, str)) {
                C1305840jyd c1305840jydLLIILZL2 = LLIILZL();
                if (c1305840jydLLIILZL2 == null) {
                    return null;
                }
                return c1305840jydLLIILZL2.b;
            }
            for (Aweme aweme2 : value) {
                if (C1309370k4K.LIZJ(aweme2, str)) {
                    awemeLJLLI = aweme2;
                }
            }
        }
        return awemeLJLLI;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Unit> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<TeenAlbumInfo> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6;
        super.onViewCreated(view, bundle);
        if (view == null) {
            return;
        }
        this.v = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z2v);
        this.w = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z2t);
        this.x = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z2q);
        LLIIII().setVisibility(0);
        ViewGroup.LayoutParams layoutParams = LLIIII().getLayoutParams();
        AhaUtil.Companion.getClass();
        layoutParams.height = C1865690yXc.LIZ(58.0f);
        TeenAlbumActivityVM teenAlbumActivityVMLLILZ = LLILZ();
        if (teenAlbumActivityVMLLILZ != null && (mutableLiveData6 = teenAlbumActivityVMLLILZ.n) != null) {
            mutableLiveData6.observe(getFragment().getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 116));
        }
        TeenAlbumActivityVM teenAlbumActivityVMLLILZ2 = LLILZ();
        if (teenAlbumActivityVMLLILZ2 != null && (mutableLiveData5 = teenAlbumActivityVMLLILZ2.o) != null) {
            mutableLiveData5.observe(getFragment().getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 117));
        }
        TeenAlbumActivityVM teenAlbumActivityVMLLILZ3 = LLILZ();
        if (teenAlbumActivityVMLLILZ3 != null && (mutableLiveData4 = teenAlbumActivityVMLLILZ3.p) != null) {
            mutableLiveData4.observe(getFragment().getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 118));
        }
        TeenAlbumActivityVM teenAlbumActivityVMLLILZ4 = LLILZ();
        if (teenAlbumActivityVMLLILZ4 != null && (mutableLiveData3 = teenAlbumActivityVMLLILZ4.b) != null) {
            mutableLiveData3.observe(getFragment().getViewLifecycleOwner(), new C512580Jwj(new ALambdaS912S0100000_28(this, 397)));
        }
        C1306220jzF c1306220jzFLLIILII = LLIILII();
        if (c1306220jzFLLIILII != null && (mutableLiveData2 = c1306220jzFLLIILII.f3141m) != null) {
            mutableLiveData2.observe(getFragment().getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 119));
        }
        C1306220jzF c1306220jzFLLIILII2 = LLIILII();
        if (c1306220jzFLLIILII2 != null && (mutableLiveData = c1306220jzFLLIILII2.w) != null) {
            mutableLiveData.observe(getFragment().getViewLifecycleOwner(), new C512580Jwj(new ALambdaS912S0100000_28(this, 398)));
        }
        LLI(new ViewPager.OnPageChangeListener() { // from class: X.0jyk
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                C1318760kJT dataCenter;
                InterfaceC1306000jyt interfaceC1306000jytLLIIIL;
                C1318760kJT dataCenter2;
                if (i != 0) {
                    if (i == 1 && (interfaceC1306000jytLLIIIL = this.a.LLIIIL()) != null && (dataCenter2 = interfaceC1306000jytLLIIIL.getDataCenter()) != null) {
                        dataCenter2.bl1(Boolean.TRUE, "view_pager_scroll_start");
                        return;
                    }
                    return;
                }
                InterfaceC1306000jyt interfaceC1306000jytLLIIIL2 = this.a.LLIIIL();
                if (interfaceC1306000jytLLIIIL2 == null || (dataCenter = interfaceC1306000jytLLIIIL2.getDataCenter()) == null) {
                    return;
                }
                dataCenter.bl1(Boolean.TRUE, "view_pager_scroll_end");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final void LLILLIZIL(final boolean z, Aweme aweme, final Aweme aweme2) {
        if (aweme == null || aweme2 == null || TextUtils.equals(aweme.getAid(), aweme2.getAid())) {
            return;
        }
        Task.call(new Callable() { // from class: X.0jvo
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                String albumId;
                String str2;
                boolean z2 = z;
                TeenAlbumInfo teenAlbumInfo = this.y;
                String aid = aweme2.getAid();
                if (z2) {
                    str = "teen_video_slide_up";
                } else {
                    str = "teen_video_slide_down";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                String title = null;
                if (teenAlbumInfo != null) {
                    albumId = teenAlbumInfo.getAlbumId();
                } else {
                    albumId = null;
                }
                eventMapBuilderNewBuilder.appendParam("album_id", albumId);
                if (teenAlbumInfo != null) {
                    title = teenAlbumInfo.getTitle();
                }
                eventMapBuilderNewBuilder.appendParam("album_title", title);
                if (C1295300jhd.LIZ()) {
                    if (AppContextManager.INSTANCE.getApplicationContext().getResources().getConfiguration().orientation == 2) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    eventMapBuilderNewBuilder.appendParam("is_pad_landscape", str2);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumMobHelper", "com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumMobHelper", "mobPageScroll", "(ZLcom/ss/android/ugc/aweme/teen/TeenAlbumInfo;Ljava/lang/String;)V", "0");
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
    }
}
