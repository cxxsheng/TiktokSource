package com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment;

import X.AbstractC1304120jvr;
import X.AbstractC1305930jym;
import X.C1295300jhd;
import X.C1298460jmj;
import X.C1305840jyd;
import X.C1306120jz5;
import X.C1308400k2l;
import X.InterfaceC1306000jyt;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenFeedViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.mob.TeenVideoMobPresenter;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.teen.detailfeed.ui.TeenViewPagerEffectTransformer;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes22.dex */
public final class TeenHotSpotDetailFeedPanel extends TeenBaseFeedPanel {
    public final Lazy u;
    public boolean v;
    public View w;
    public View x;

    public final C1306120jz5 LLILZ() {
        return (C1306120jz5) this.u.getValue();
    }

    public TeenHotSpotDetailFeedPanel() {
        super(4, 1);
        this.u = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 782));
        this.v = true;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final AbstractC1305930jym LLILII() {
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final Fragment fragment = getFragment();
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        final MobParams mobParams = this.a;
        final C1308400k2l c1308400k2l = this.p;
        return new AbstractC1305930jym(context, fragment, mobParams, c1308400k2l) { // from class: X.0jyp
            public final Fragment b;
            public final MobParams c;
            public final C1308400k2l d;

            @Override // X.AbstractC1305930jym
            public final int LJJII() {
                return R.layout.__res_0x7f0d3652;
            }

            @Override // X.AbstractC1305930jym
            public final InterfaceC1306000jyt LJJI(int i, View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TeenFeedViewHolder(itemView, this.b, this.c, this.d, 4);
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

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final AbstractC1304120jvr LLILL(TeenAmeBaseFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new TeenVideoMobPresenter(it, false);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final void handlePageResume(boolean z) {
        TeenBaseFeedViewHolder teenBaseFeedViewHolder;
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL = LLIIIL();
        if ((interfaceC1306000jytLLIIIL instanceof TeenBaseFeedViewHolder) && (teenBaseFeedViewHolder = (TeenBaseFeedViewHolder) interfaceC1306000jytLLIIIL) != null) {
            teenBaseFeedViewHolder.handlePageResume();
        } else {
            super.handlePageResume(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        MutableLiveData<Aweme> mutableLiveData;
        super.onViewCreated(view, bundle);
        LLILZ().g.observe(getFragment().getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 149));
        VerticalViewPager verticalViewPagerLLIIZ = LLIIZ();
        Fragment fragment = getFragment();
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        TeenViewPagerEffectTransformer teenViewPagerEffectTransformer = new TeenViewPagerEffectTransformer(verticalViewPagerLLIIZ, fragment);
        VerticalViewPager verticalViewPagerLLIIZ2 = LLIIZ();
        verticalViewPagerLLIIZ2.getClass();
        boolean z = false;
        if (verticalViewPagerLLIIZ2.V == null) {
            z = true;
        }
        verticalViewPagerLLIIZ2.V = teenViewPagerEffectTransformer;
        verticalViewPagerLLIIZ2.setChildrenDrawingOrderEnabledCompat(true);
        verticalViewPagerLLIIZ2.H0 = 1;
        if (z) {
            verticalViewPagerLLIIZ2.LJIJJLI();
        }
        T value = 0;
        value = 0;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yvh);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kvj);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = LLIIZ().getCurrentItem();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1305840jyd c1305840jydLLIILZL = LLIILZL();
        if (c1305840jydLLIILZL != null && (mutableLiveData = c1305840jydLLIILZL.d) != null) {
            value = mutableLiveData.getValue();
        }
        objectRef.element = value;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = LLIIZ().getCurrentItem();
        LLI(new ViewPager.OnPageChangeListener() { // from class: X.0jz1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                boolean z2;
                intRef2.element = i;
                Ref.BooleanRef booleanRef2 = booleanRef;
                if (i != intRef.element) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                booleanRef2.element = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                View view2;
                T value2;
                MutableLiveData<Aweme> mutableLiveData2;
                if (i != 0) {
                    if (i == 1) {
                        intRef.element = this.LLIIZ().getCurrentItem();
                        intRef2.element = this.LLIIZ().getCurrentItem();
                        Ref.ObjectRef<Aweme> objectRef2 = objectRef;
                        C1305840jyd c1305840jydLLIILZL2 = this.LLIILZL();
                        if (c1305840jydLLIILZL2 != null && (mutableLiveData2 = c1305840jydLLIILZL2.d) != null) {
                            value2 = mutableLiveData2.getValue();
                        } else {
                            value2 = 0;
                        }
                        objectRef2.element = value2;
                        booleanRef.element = false;
                        return;
                    }
                    return;
                }
                if (!booleanRef.element || (view2 = this.w) == null) {
                    return;
                }
                view2.setAlpha(1.0f);
            }

            /* JADX WARN: Removed duplicated region for block: B:65:0x0115  */
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPageScrolled(int r9, float r10, int r11) {
                /*
                    Method dump skipped, instructions count: 284
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1306080jz1.onPageScrolled(int, float, int):void");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final void LLILLIZIL(boolean z, Aweme aweme, Aweme aweme2) {
        String str;
        String aid;
        String hotId;
        String str2;
        TeenHotSpot teenHotSpot;
        String title;
        TeenHotSpot teenHotSpot2;
        if (z) {
            str = "teen_video_slide_up";
        } else {
            str = "teen_video_slide_down";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str3 = "";
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme2 == null || (teenHotSpot2 = aweme2.teenHotSpot) == null || (hotId = teenHotSpot2.getHotId()) == null) {
            hotId = "";
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic_id", hotId);
        if (aweme2 != null && (teenHotSpot = aweme2.teenHotSpot) != null && (title = teenHotSpot.getTitle()) != null) {
            str3 = title;
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic_name", str3);
        eventMapBuilderNewBuilder.appendParam("enter_from", "trending_page");
        if (C1295300jhd.LIZ()) {
            if (AppContextManager.INSTANCE.getApplicationContext().getResources().getConfiguration().orientation == 2) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_pad_landscape", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenHotSpotDetailFeedPanel", "com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenHotSpotDetailFeedPanel", "mobPageScroll", "(ZLcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final void LLILLJJLI(Aweme aweme, Aweme aweme2, int i, Boolean bool) {
        String hotId;
        String string;
        TeenHotSpot teenHotSpot;
        if (aweme2 == null) {
            return;
        }
        String hotId2 = null;
        if (aweme != null && (teenHotSpot = aweme.teenHotSpot) != null) {
            hotId = teenHotSpot.getHotId();
        } else {
            hotId = null;
        }
        TeenHotSpot teenHotSpot2 = aweme2.teenHotSpot;
        if (teenHotSpot2 != null) {
            hotId2 = teenHotSpot2.getHotId();
        }
        if (!Intrinsics.areEqual(hotId, hotId2)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String aid = aweme2.getAid();
            String str = "";
            if (aid == null) {
                aid = "";
            }
            linkedHashMap.put("group_id", aid);
            List<TeenHotSpot> value = LLILZ().a.getValue();
            if (value == null || (string = Integer.valueOf(value.size()).toString()) == null) {
                string = "0";
            }
            linkedHashMap.put("topic_num", string);
            TeenHotSpot teenHotSpot3 = aweme2.teenHotSpot;
            if (teenHotSpot3 != null) {
                String hotId3 = teenHotSpot3.getHotId();
                if (hotId3 == null) {
                    hotId3 = "";
                }
                linkedHashMap.put("trending_topic_id", hotId3);
                String title = teenHotSpot3.getTitle();
                if (title != null) {
                    str = title;
                }
                linkedHashMap.put("trending_topic_name", str);
                List<TeenHotSpot> value2 = LLILZ().a.getValue();
                if (value2 != null) {
                    int i2 = 0;
                    for (Object obj : value2) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (Intrinsics.areEqual(teenHotSpot3.getHotId(), ((TeenHotSpot) obj).getHotId())) {
                            break;
                        } else {
                            i2 = i3;
                        }
                    }
                    i2 = -1;
                    linkedHashMap.put("topic_rank", String.valueOf(i2));
                } else {
                    i2 = -1;
                    linkedHashMap.put("topic_rank", String.valueOf(i2));
                }
            }
            if (i == 3) {
                if (this.v) {
                    linkedHashMap.put("enter_method", "click_hotguide");
                } else {
                    linkedHashMap.put("enter_method", "click_topic");
                }
            } else if (i == 2 || i == 1) {
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    linkedHashMap.put("enter_method", "slide_up");
                } else {
                    linkedHashMap.put("enter_method", "slide_down");
                }
            }
            C1298460jmj.LIZ.onEvent("teen_trending_switch", linkedHashMap);
            this.v = false;
        }
    }
}
