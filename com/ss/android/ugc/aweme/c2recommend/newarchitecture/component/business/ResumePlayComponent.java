package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C1B63;
import X.C1B8J;
import X.C1BF6;
import X.C1BH6;
import X.C1BN0;
import X.C407720Frz;
import X.C569070MDm;
import X.C788130Up6;
import X.InterfaceC1234520i7b;
import X.InterfaceC1665400tKZ;
import X.InterfaceC552180LeP;
import Y.AObjectS182S0100000_46;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.c2feed.flow.C2RecommendOuterFlow;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.ResumePlayComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class ResumePlayComponent extends C1B8J implements C1BF6 {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public View h;
    public View i;
    public ViewGroup j;
    public View k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8848m;
    public final Lazy n;
    public final Lazy o;
    public Aweme p;
    public final AObjectS182S0100000_46 q;
    public Rect r;

    public final C2PreviewViewModel LJJIIJZLJL() {
        return (C2PreviewViewModel) this.n.getValue();
    }

    public final InterfaceC1665400tKZ LJJIIZI() {
        return (InterfaceC1665400tKZ) this.b.getValue();
    }

    @Override // X.C1B8J
    public final void LJIL() {
        C569070MDm c569070MDm;
        NextLiveData<Aweme> nextLiveData;
        if (LJIILIIL().getFragment() != null && (c569070MDm = (C569070MDm) this.c.getValue()) != null && (nextLiveData = c569070MDm.a) != null) {
            nextLiveData.removeObserver(this.q);
        }
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        Aweme currentItem;
        FragmentActivity activity = LJIILIIL().getFragment().getActivity();
        if (activity != null && (!activity.isDestroyed())) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZ(C1BF6.class, this, activity);
        }
        InterfaceC1665400tKZ interfaceC1665400tKZLJJIIZI = LJJIIZI();
        if (interfaceC1665400tKZLJJIIZI != null && (currentItem = interfaceC1665400tKZLJJIIZI.getCurrentItem()) != null) {
            rd0(currentItem, true);
        }
    }

    public final Rect LJJIJ() {
        View view = this.k;
        Rect rectLJJIJIIJI = null;
        if (view == null || !ViewExtensionsKt.isVisibile(view)) {
            view = null;
        }
        ViewGroup viewGroup = this.j;
        if (viewGroup != null && Boolean.valueOf(ViewExtensionsKt.isVisibile(viewGroup)).booleanValue()) {
            rectLJJIJIIJI = LJJIJIIJI(view);
        }
        this.r = rectLJJIJIIJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selected pos: ");
        sb.append(this.r);
        StringBuilderCache.release(sb);
        return this.r;
    }

    public ResumePlayComponent() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS844S0100000_13(this, 146));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 145));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 144));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(124));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 324));
        this.f8848m = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 148));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 323));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 322));
        this.q = new AObjectS182S0100000_46(this, 32);
    }

    public final Rect LJJIJIIJI(View view) {
        if (view == null) {
            return new Rect();
        }
        Rect rectLIZLLL = ViewUtils.LIZLLL(view);
        Intrinsics.checkNotNullExpressionValue(rectLIZLLL, "getViewLocationRectOnScreen(...)");
        return rectLIZLLL;
    }

    public static void LJJIJIIJIL(ResumePlayComponent resumePlayComponent, String str) {
        int i = 0;
        int i2 = -1;
        for (Aweme aweme : resumePlayComponent.LJIILIIL().getDataContext()) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(aweme.getAid(), str)) {
                i2 = i;
            }
            i = i3;
        }
        if (i2 != -1) {
            resumePlayComponent.LJIILIIL().getDataContext().remove(i2);
            C1B63 c1b63 = resumePlayComponent.LJIILIIL().getViewContext().LIZ;
            if (c1b63 != null) {
                c1b63.LJ();
            }
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        C569070MDm c569070MDm;
        NextLiveData<Aweme> nextLiveData;
        C2FeedAbsFlow c2FeedAbsFlow;
        Intrinsics.checkNotNullParameter(view, "view");
        Object objVl0 = LJIILIIL().vl0();
        if ((objVl0 instanceof C2RecommendOuterFlow) && (c2FeedAbsFlow = (C2FeedAbsFlow) objVl0) != null) {
            c2FeedAbsFlow.Il1(new InterfaceC552180LeP<C1BH6, FeedItemList, C407720Frz>() { // from class: X.0LdV
                @Override // X.InterfaceC552180LeP
                public final void onRequestFailed(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeRequest(C2FeedAbsFlow c2FeedAbsFlow2, InterfaceC551120Lch interfaceC551120Lch) {
                    C551130Lci.LIZIZ(c2FeedAbsFlow2, interfaceC551120Lch);
                }

                @Override // X.InterfaceC552180LeP
                public final void afterLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void afterRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC552180LeP
                public final void beforeRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                    InterfaceC2203121B4h dataContext;
                    String nickname;
                    int iIntValue;
                    Intrinsics.checkNotNullParameter(flow, "flow");
                    this.a.getClass();
                    C0MEN c0men = (C0MEN) this.a.f8848m.getValue();
                    if ((c0men == null || !c0men.e) && (dataContext = this.a.LJIILIIL().getDataContext()) != null && !dataContext.isEmpty() && list != 0 && !list.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        for (Aweme aweme : dataContext) {
                            Intrinsics.checkNotNullParameter(aweme, "<this>");
                            Integer num = (Integer) aweme.getOtherParam("C2_REF_KEEP_COUNT");
                            if (num != null && num.intValue() > 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                User author = aweme.getAuthor();
                                if (author != null) {
                                    nickname = author.getNickname();
                                } else {
                                    nickname = null;
                                }
                                sb.append(nickname);
                                sb.append(", C2RefKeepCount > 0");
                                StringBuilderCache.release(sb);
                                Integer num2 = (Integer) aweme.getOtherParam("C2_REF_KEEP_COUNT");
                                if (num2 != null) {
                                    iIntValue = num2.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                aweme.putOtherParams("C2_REF_KEEP_COUNT", Integer.valueOf(iIntValue - 1));
                                arrayList.add(0, aweme);
                            }
                        }
                        Iterator it = list.iterator();
                        int i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                if (!C1BCM.LJIIL((Aweme) it.next())) {
                                    break;
                                } else {
                                    i++;
                                }
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i, 0);
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            list.add(iCoerceAtLeast, it2.next());
                        }
                    }
                }

                @Override // X.InterfaceC552180LeP
                public final void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow c2FeedAbsFlow2, FeedItemList feedItemList) {
                    C551130Lci.LIZ(c2FeedAbsFlow2, interfaceC551120Lch);
                }

                @Override // X.InterfaceC552180LeP
                public final void processNewResponse(FeedItemList feedItemList, C2FeedAbsFlow c2FeedAbsFlow2, InterfaceC551120Lch interfaceC551120Lch) {
                    C551130Lci.LIZJ(c2FeedAbsFlow2, interfaceC551120Lch);
                }
            });
        }
        Fragment fragment = LJIILIIL().getFragment();
        if (fragment != null && (c569070MDm = (C569070MDm) this.c.getValue()) != null && (nextLiveData = c569070MDm.a) != null) {
            nextLiveData.observe(fragment, this.q);
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.1BF5
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    Boolean value;
                    InterfaceC1665400tKZ interfaceC1665400tKZLJJIIZI;
                    MutableLiveData<Boolean> mutableLiveData;
                    MutableLiveData<Boolean> mutableLiveData2;
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    C2OtherEntranceViewModel c2OtherEntranceViewModel = (C2OtherEntranceViewModel) this.a.o.getValue();
                    if (c2OtherEntranceViewModel != null && (mutableLiveData2 = c2OtherEntranceViewModel.c) != null) {
                        value = mutableLiveData2.getValue();
                    } else {
                        value = null;
                    }
                    if (C098S.LIZIZ(value)) {
                        C2OtherEntranceViewModel c2OtherEntranceViewModel2 = (C2OtherEntranceViewModel) this.a.o.getValue();
                        if (c2OtherEntranceViewModel2 != null && (mutableLiveData = c2OtherEntranceViewModel2.c) != null) {
                            mutableLiveData.setValue(Boolean.FALSE);
                            return;
                        }
                        return;
                    }
                    if (Intrinsics.areEqual(tabId, "homepage_square") && Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_hot") && (interfaceC1665400tKZLJJIIZI = this.a.LJJIIZI()) != null) {
                        ResumePlayComponent resumePlayComponent = this.a;
                        Aweme currentItem = interfaceC1665400tKZLJJIIZI.getCurrentItem();
                        if (currentItem != null) {
                            resumePlayComponent.rd0(currentItem, false);
                        }
                    }
                }
            }, "homepage_hot_container");
        }
        this.h = view;
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cyz);
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cy__res_0x7f0a178a);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cy8);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019e  */
    @Override // X.C1BF6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean rd0(com.ss.android.ugc.aweme.feed.model.Aweme r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.ResumePlayComponent.rd0(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIJIL(com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.ResumePlayComponent r5, int r6, com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            X.0ME3 r0 = r5.LJIILIIL()
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.context.C2StateContextImpl r0 = r0.y31()
            boolean r0 = r0.LIZJ()
            if (r0 != 0) goto L1b
            X.0ME3 r0 = r5.LJIILIIL()
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.context.C2StateContextImpl r0 = r0.y31()
            boolean r0 = r0.LJ
            if (r0 != 0) goto L1b
        L1a:
            return
        L1b:
            if (r6 < 0) goto L1a
            X.0ME3 r0 = r5.LJIILIIL()
            X.1B4h r0 = r0.getDataContext()
            r0.add(r6, r7)
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r0 = r5.LJJIIJZLJL()
            r1 = 0
            if (r0 == 0) goto L9a
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture> r0 = r0.n
            if (r0 == 0) goto L9a
            java.lang.Object r2 = r0.getValue()
        L37:
            com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture$CLICK_DOUBLE r0 = com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture.CLICK_DOUBLE.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L85
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r0 = r5.LJJIIJZLJL()
            if (r0 == 0) goto L98
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture> r0 = r0.n
            if (r0 == 0) goto L98
            java.lang.Object r2 = r0.getValue()
        L4d:
            com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture$CLICK_DOUBLE_AND_REFRESH r0 = com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture.CLICK_DOUBLE_AND_REFRESH.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L85
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r0 = r5.LJJIIJZLJL()
            if (r0 == 0) goto L63
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture> r0 = r0.n
            if (r0 == 0) goto L63
            java.lang.Object r1 = r0.getValue()
        L63:
            com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture$SLIDE_VERTICAL_AND_ENTER_DOUBLE r0 = com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture.SLIDE_VERTICAL_AND_ENTER_DOUBLE.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L85
            kotlin.Lazy r0 = r5.o
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel r0 = (com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel) r0
            if (r0 == 0) goto Lc1
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.b
            if (r0 == 0) goto Lc1
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc1
        L85:
            X.0ME3 r0 = r5.LJIILIIL()
            X.0Le9 r0 = r0.getViewContext()
            X.1B63 r0 = r0.LIZ
            if (r0 == 0) goto Lc1
            androidx.recyclerview.widget.RecyclerView r1 = r0.getRecyclerView()
            if (r1 == 0) goto Lc1
            goto L9c
        L98:
            r2 = r1
            goto L4d
        L9a:
            r2 = r1
            goto L37
        L9c:
            X.1B9I r0 = new X.1B9I     // Catch: java.lang.Exception -> La2
            r0.<init>(r1)     // Catch: java.lang.Exception -> La2
            goto Lc1
        La2:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.c2r.new8.com3.bu.res48"
            java.lang.String r0 = "trinsaw"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "C2OnceAnimator error: "
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        Lc1:
            X.0ME3 r0 = r5.LJIILIIL()
            X.0Le9 r0 = r0.getViewContext()
            X.1B63 r0 = r0.LIZ
            if (r0 == 0) goto L1a
            r0.LJ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.ResumePlayComponent.LJJIJIL(com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.ResumePlayComponent, int, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e1, code lost:
    
        if (r1 > r0) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJL(com.ss.android.ugc.aweme.feed.model.Aweme r7, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder r8, androidx.recyclerview.widget.RecyclerView r9, boolean r10) {
        /*
            r6 = this;
            X.100q r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewWindowLayoutConfig.LIZIZ()
            java.lang.Integer r0 = r0.LJIIIIZZ()
            r2 = 0
            if (r0 == 0) goto Le4
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto Le4
            X.100q r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewWindowLayoutConfig.LIZIZ()
            java.lang.Integer r0 = r0.LJIIJ()
            int r0 = X.C0G0D.LJI(r0)
            if (r0 <= 0) goto Le4
            r0 = 1
        L21:
            r5 = 0
            if (r0 == 0) goto L6d
            X.0ME3 r1 = r6.LJIILIIL()
            java.lang.Class<com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.mob.MobComponent> r0 = com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.mob.MobComponent.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            X.1B8J r0 = r1.N20(r0)
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.mob.MobComponent r0 = (com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.mob.MobComponent) r0
            X.1BCP r0 = r0.f
            java.lang.String r1 = r0.LIZIZ
            com.ss.android.ugc.aweme.c2feed.helper.EnterMethod r0 = com.ss.android.ugc.aweme.c2feed.helper.EnterMethod.CLICK_HOME_VIEW
            java.lang.String r0 = r0.getMethod()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r0 = r6.LJJIIJZLJL()
            if (r0 == 0) goto L6b
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture> r0 = r0.n
            if (r0 == 0) goto L6b
            java.lang.Object r1 = r0.getValue()
        L52:
            com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture$SLIDE_VERTICAL_AND_ENTER_DOUBLE r0 = com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture.SLIDE_VERTICAL_AND_ENTER_DOUBLE.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6d
        L5a:
            kotlin.jvm.internal.ALambdaS287S0300000_13 r1 = new kotlin.jvm.internal.ALambdaS287S0300000_13
            r0 = 4
            r1.<init>(r8, r6, r7, r0)
            if (r10 == 0) goto Le7
            X.07pN r0 = new X.07pN
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r9, r0)
            return
        L6b:
            r1 = r5
            goto L52
        L6d:
            if (r8 == 0) goto L5a
            kotlin.Lazy r0 = r6.l
            java.lang.Object r3 = r0.getValue()
            android.graphics.Rect r3 = (android.graphics.Rect) r3
            android.view.View r0 = r8.itemView
            android.graphics.Rect r4 = r6.LJJIJIIJI(r0)
            int r1 = r4.top
            int r0 = r3.top
            if (r1 >= r0) goto L8a
            int r1 = r1 - r0
        L84:
            if (r1 == 0) goto L5a
            r9.scrollBy(r2, r1)
            goto L5a
        L8a:
            kotlin.Lazy r0 = r6.g
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Ldd
            kotlin.Lazy r0 = r6.f
            java.lang.Object r0 = r0.getValue()
            X.1BHk r0 = (X.C2206531BHk) r0
            if (r0 == 0) goto Ldb
            androidx.lifecycle.MutableLiveData<X.1BHp> r0 = r0.d
            if (r0 == 0) goto Ldb
            java.lang.Object r1 = r0.getValue()
        Laa:
            X.1BHr r0 = X.C2206601BHr.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Ldd
            android.graphics.Rect r0 = r6.LJJIJ()
            if (r0 == 0) goto Ldd
            int r1 = r4.bottom
            android.graphics.Rect r0 = r6.LJJIJ()
            if (r0 == 0) goto Lc6
            int r0 = r0.top
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        Lc6:
            int r0 = X.C0G0D.LJI(r5)
            if (r1 <= r0) goto Ldd
            int r1 = r4.bottom
            android.graphics.Rect r0 = r6.LJJIJ()
            if (r0 == 0) goto Ld8
            int r0 = r0.top
        Ld6:
            int r1 = r1 - r0
            goto L84
        Ld8:
            int r0 = r3.bottom
            goto Ld6
        Ldb:
            r1 = r5
            goto Laa
        Ldd:
            int r1 = r4.bottom
            int r0 = r3.bottom
            if (r1 <= r0) goto L5a
            goto Ld6
        Le4:
            r0 = 0
            goto L21
        Le7:
            r1.invoke()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.ResumePlayComponent.LJJIJL(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, androidx.recyclerview.widget.RecyclerView, boolean):void");
    }
}
