package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.AbstractC2345681Gl9;
import X.C2330211G3c;
import X.C2345311GkY;
import X.C2346311GmA;
import X.C2346321GmB;
import X.C2346401GmJ;
import X.C617070O2c;
import X.C622090OLk;
import X.InterfaceC2346131Gls;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListParams;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.Toggle;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.ToggleAuthor;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.ToggleElement;
import com.bytedance.android.livesdk.livecommerce.promotionlist.module.LivePromotionListGroupModule;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.android.livesdk.livecommerce.promotionlist.widget.LivePromotionListTopTabLayout;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes48.dex */
public /* synthetic */ class LivePromotionListRootPresenter$init$2 extends FunctionReferenceImpl implements Function1<Toggle, Unit> {
    public LivePromotionListRootPresenter$init$2(Object obj) {
        super(1, obj, LivePromotionListRootPresenter.class, "initLinkMicStyle", "initLinkMicStyle(Lcom/bytedance/android/livesdk/livecommerce/promotionlist/model/Toggle;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Toggle toggle) throws JSONException, Resources.NotFoundException {
        invoke2(toggle);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v46, types: [com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListRootPresenter$getOnPageChangeListener$1] */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final Toggle toggle) throws JSONException, Resources.NotFoundException {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        List<ToggleElement> elements;
        List<ToggleElement> elements2;
        View customView;
        boolean z;
        C617070O2c c617070O2c;
        boolean z2;
        ViewGroup viewGroup3;
        final LivePromotionListRootPresenter livePromotionListRootPresenter = (LivePromotionListRootPresenter) this.receiver;
        ViewPager viewPager = null;
        if (livePromotionListRootPresenter.LLJJL().E == 1 && toggle != null && (elements = toggle.getElements()) != null && elements.size() >= 2) {
            if (!livePromotionListRootPresenter.h) {
                livePromotionListRootPresenter.h = true;
                livePromotionListRootPresenter.n = toggle;
                View view = livePromotionListRootPresenter.getQuery().find(R.id.ism).view();
                ViewParent parent = view.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, view);
                }
                livePromotionListRootPresenter.g = view;
                ViewPager viewPager2 = livePromotionListRootPresenter.e;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager2 = null;
                }
                viewPager2.setPageMargin(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(3.0f)));
                ViewPager viewPager3 = livePromotionListRootPresenter.e;
                if (viewPager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager3 = null;
                }
                final LivePromotionListRootPresenter$initLinkMicStyle$2 livePromotionListRootPresenter$initLinkMicStyle$2 = new LivePromotionListRootPresenter$initLinkMicStyle$2(livePromotionListRootPresenter);
                viewPager3.setAdapter(new PagerAdapter(toggle, livePromotionListRootPresenter$initLinkMicStyle$2) { // from class: X.1G39
                    public final Toggle a;
                    public final Function1<Integer, View> b;

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final void destroyItem(ViewGroup container, int i, Object object) {
                        Intrinsics.checkNotNullParameter(container, "container");
                        Intrinsics.checkNotNullParameter(object, "object");
                    }

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final float getPageWidth(int i) {
                        return 0.9706f;
                    }

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final int getCount() {
                        List<ToggleElement> elements3 = this.a.getElements();
                        if (elements3 != null) {
                            return elements3.size();
                        }
                        return 1;
                    }

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final CharSequence getPageTitle(int i) {
                        ToggleElement toggleElement;
                        List<ToggleElement> elements3 = this.a.getElements();
                        if (elements3 != null && (toggleElement = elements3.get(i)) != null) {
                            return toggleElement.getText();
                        }
                        return null;
                    }

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final boolean isViewFromObject(View view2, Object o) {
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(o, "o");
                        return Intrinsics.areEqual(view2, o);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(toggle, "toggle");
                        Intrinsics.checkNotNullParameter(livePromotionListRootPresenter$initLinkMicStyle$2, "getPageView");
                        this.a = toggle;
                        this.b = livePromotionListRootPresenter$initLinkMicStyle$2;
                    }

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final Object instantiateItem(ViewGroup container, int i) {
                        Intrinsics.checkNotNullParameter(container, "container");
                        View viewInvoke = this.b.invoke(Integer.valueOf(i));
                        container.addView(viewInvoke);
                        return viewInvoke;
                    }
                });
                Toggle toggle2 = livePromotionListRootPresenter.n;
                if (toggle2 != null && (elements2 = toggle2.getElements()) != null) {
                    LivePromotionListTopTabLayout livePromotionListTopTabLayout = livePromotionListRootPresenter.f;
                    LivePromotionListTopTabLayout livePromotionListTopTabLayout2 = livePromotionListTopTabLayout;
                    if (livePromotionListTopTabLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                        livePromotionListTopTabLayout2 = null;
                    }
                    final C622090OLk promotionListParams = livePromotionListRootPresenter.LLJJL().hl1();
                    livePromotionListTopTabLayout2.getClass();
                    Intrinsics.checkNotNullParameter(promotionListParams, "promotionListParams");
                    livePromotionListTopTabLayout2.a = promotionListParams;
                    int i = 0;
                    for (Object obj : elements2) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        ToggleElement toggleElement = (ToggleElement) obj;
                        ECTabLayout.Tab tabAt = livePromotionListTopTabLayout2.getTabAt(i);
                        if (tabAt != null) {
                            customView = tabAt.getCustomView();
                        } else {
                            customView = null;
                        }
                        if ((customView instanceof C617070O2c) && (c617070O2c = (C617070O2c) customView) != null) {
                            c617070O2c.D1(toggleElement);
                            if (i == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c617070O2c.E1(z2);
                        } else {
                            Context context = livePromotionListTopTabLayout2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            C617070O2c c617070O2c2 = new C617070O2c(context, null, 0);
                            c617070O2c2.D1(toggleElement);
                            if (i == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c617070O2c2.E1(z);
                            ECTabLayout.Tab tabNewTab = livePromotionListTopTabLayout2.newTab();
                            tabNewTab.setCustomView(c617070O2c2);
                            livePromotionListTopTabLayout2.addTab(tabNewTab);
                        }
                        i = i2;
                    }
                    livePromotionListTopTabLayout2.addOnTabSelectedListener(livePromotionListTopTabLayout2);
                    AsyncTaskKt.asyncEventWithoutLibra("livesdk_list_switch_show", new Runnable() { // from class: X.0OI7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C622230OLy c622230OLy = new C622230OLy("livesdk_list_switch_show", promotionListParams);
                            c622230OLy.LIZJ("area_type", "list_head");
                            c622230OLy.LJII(null);
                        }
                    });
                }
                LivePromotionListTopTabLayout livePromotionListTopTabLayout3 = livePromotionListRootPresenter.f;
                if (livePromotionListTopTabLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    livePromotionListTopTabLayout3 = null;
                }
                ViewPager viewPager4 = livePromotionListRootPresenter.e;
                if (viewPager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager4 = null;
                }
                livePromotionListTopTabLayout3.setupWithViewPager(viewPager4);
                livePromotionListRootPresenter.LLJJL().W = new ALambdaS882S0100000_51(livePromotionListRootPresenter, 96);
                ViewPager viewPager5 = livePromotionListRootPresenter.e;
                ViewPager viewPager6 = viewPager5;
                if (viewPager5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager6 = null;
                }
                LivePromotionListRootPresenter$getOnPageChangeListener$1 livePromotionListRootPresenter$getOnPageChangeListener$1 = livePromotionListRootPresenter.f6845m;
                LivePromotionListRootPresenter$getOnPageChangeListener$1 livePromotionListRootPresenter$getOnPageChangeListener$12 = livePromotionListRootPresenter$getOnPageChangeListener$1;
                if (livePromotionListRootPresenter$getOnPageChangeListener$1 == null) {
                    ?? r0 = new ViewPager.OnPageChangeListener() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListRootPresenter$getOnPageChangeListener$1
                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrollStateChanged(int i3) {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrolled(int i3, float f, int i4) {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageSelected(int i3) throws JSONException {
                            Toggle toggle3;
                            List<ToggleElement> elements3;
                            Long lValueOf;
                            LiveRoomParams liveRoomParamsCopy;
                            Long lValueOf2;
                            List<ToggleElement> elements4;
                            ToggleElement toggleElement2;
                            ToggleAuthor author;
                            String secAuthorId;
                            List<ToggleElement> elements5;
                            ToggleElement toggleElement3;
                            ToggleAuthor author2;
                            Long lValueOf3;
                            String secAuthorId2;
                            Long lValueOf4;
                            List<ToggleElement> elements6;
                            ToggleElement toggleElement4;
                            ToggleAuthor author3;
                            List<ToggleElement> elements7;
                            ToggleElement toggleElement5;
                            ToggleAuthor author4;
                            List<ToggleElement> elements8;
                            ToggleElement toggleElement6;
                            ToggleAuthor author5;
                            List<ToggleElement> elements9;
                            ToggleElement toggleElement7;
                            ToggleAuthor author6;
                            livePromotionListRootPresenter.LLJJL().H = i3;
                            if (i3 == 1) {
                                LivePromotionListRootPresenter livePromotionListRootPresenter2 = livePromotionListRootPresenter;
                                if (!livePromotionListRootPresenter2.i && (toggle3 = livePromotionListRootPresenter2.n) != null && (elements3 = toggle3.getElements()) != null && elements3.size() > 1) {
                                    LivePromotionListRootPresenter livePromotionListRootPresenter3 = livePromotionListRootPresenter;
                                    livePromotionListRootPresenter3.i = true;
                                    livePromotionListRootPresenter3.LLJLLL();
                                    Toggle toggle4 = livePromotionListRootPresenter.n;
                                    if (toggle4 != null && (elements9 = toggle4.getElements()) != null && (toggleElement7 = (ToggleElement) CollectionsKt___CollectionsKt.getOrNull(elements9, 1)) != null && (author6 = toggleElement7.getAuthor()) != null) {
                                        lValueOf = Long.valueOf(author6.getRoomId());
                                    } else {
                                        lValueOf = null;
                                    }
                                    String strValueOf = String.valueOf(lValueOf);
                                    LiveRoomParams liveRoomParams = (LiveRoomParams) livePromotionListRootPresenter.LLJJL().hl1().getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
                                    String str = "";
                                    if (liveRoomParams != null) {
                                        LivePromotionListRootPresenter livePromotionListRootPresenter4 = livePromotionListRootPresenter;
                                        String strLJJIIZI = ControllerCenter.LIZLLL(strValueOf, null).LJJIIZI();
                                        Toggle toggle5 = livePromotionListRootPresenter4.n;
                                        if (toggle5 != null && (elements8 = toggle5.getElements()) != null && (toggleElement6 = elements8.get(1)) != null && (author5 = toggleElement6.getAuthor()) != null) {
                                            lValueOf3 = Long.valueOf(author5.getAuthorId());
                                        } else {
                                            lValueOf3 = null;
                                        }
                                        String strValueOf2 = String.valueOf(lValueOf3);
                                        Toggle toggle6 = livePromotionListRootPresenter4.n;
                                        if (toggle6 == null || (elements7 = toggle6.getElements()) == null || (toggleElement5 = elements7.get(1)) == null || (author4 = toggleElement5.getAuthor()) == null || (secAuthorId2 = author4.getSecAuthorId()) == null) {
                                            secAuthorId2 = "";
                                        }
                                        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(liveRoomParams.getReportParams());
                                        mutableMap.remove("creative_id");
                                        mutableMap.remove("is_other_channel");
                                        mutableMap.remove("log_extra");
                                        mutableMap.remove("search_params");
                                        mutableMap.remove("live_tracker_params");
                                        mutableMap.put("follow_status", "");
                                        mutableMap.put("room_id", strValueOf);
                                        Toggle toggle7 = livePromotionListRootPresenter4.n;
                                        if (toggle7 != null && (elements6 = toggle7.getElements()) != null && (toggleElement4 = elements6.get(1)) != null && (author3 = toggleElement4.getAuthor()) != null) {
                                            lValueOf4 = Long.valueOf(author3.getAuthorId());
                                        } else {
                                            lValueOf4 = null;
                                        }
                                        mutableMap.put("anchor_id", String.valueOf(lValueOf4));
                                        liveRoomParamsCopy = liveRoomParams.copy(strValueOf, strLJJIIZI, strValueOf2, secAuthorId2, liveRoomParams.screenType, liveRoomParams.ecomSceneId, mutableMap, MapsKt__MapsKt.emptyMap(), null, AFLambdaS345S0000000_47.get$arr$(10), AFLambdaS348S0000000_50.get$arr$(231), AFLambdaS349S0000000_51.get$arr$(25), AFLambdaS348S0000000_50.get$arr$(232), AFLambdaS323S0000000_25.get$arr$(21), liveRoomParams.displayRoomId, liveRoomParams.displayAnchorId, liveRoomParams.displaySecAnchorId, liveRoomParams.displayReportParams, liveRoomParams.roomInfo, null, liveRoomParams.instantType);
                                    } else {
                                        liveRoomParamsCopy = null;
                                    }
                                    LivePromotionListRootPresenter livePromotionListRootPresenter5 = livePromotionListRootPresenter;
                                    LivePromotionListViewModel livePromotionListViewModel = livePromotionListRootPresenter5.j;
                                    if (livePromotionListViewModel != null) {
                                        Context context2 = livePromotionListRootPresenter5.getQContext().context();
                                        LivePromotionListParams livePromotionListParamsGl1 = livePromotionListRootPresenter.LLJJL().gl1();
                                        Toggle toggle8 = livePromotionListRootPresenter.n;
                                        if (toggle8 != null && (elements5 = toggle8.getElements()) != null && (toggleElement3 = elements5.get(1)) != null && (author2 = toggleElement3.getAuthor()) != null) {
                                            lValueOf2 = Long.valueOf(author2.getAuthorId());
                                        } else {
                                            lValueOf2 = null;
                                        }
                                        String strValueOf3 = String.valueOf(lValueOf2);
                                        Toggle toggle9 = livePromotionListRootPresenter.n;
                                        if (toggle9 != null && (elements4 = toggle9.getElements()) != null && (toggleElement2 = elements4.get(1)) != null && (author = toggleElement2.getAuthor()) != null && (secAuthorId = author.getSecAuthorId()) != null) {
                                            str = secAuthorId;
                                        }
                                        LivePromotionListParams livePromotionListParamsCopy = livePromotionListParamsGl1.copy(strValueOf, livePromotionListParamsGl1.containerRoomId, strValueOf3, str, livePromotionListParamsGl1.autoApplyCoupon, livePromotionListParamsGl1.listApplyCoupon, livePromotionListParamsGl1.openMethod, livePromotionListParamsGl1.monitorName, livePromotionListParamsGl1.couponId, livePromotionListParamsGl1.liveListChannel, livePromotionListParamsGl1.scrollPromotionId, livePromotionListParamsGl1.isPromotionId, livePromotionListParamsGl1.extraEntranceInfo, livePromotionListParamsGl1.isFromLiveRoom, livePromotionListParamsGl1.isVsVerticalVideo, livePromotionListParamsGl1.recommendProductDisplayed, livePromotionListParamsGl1.tabUniqueIndex, livePromotionListParamsGl1.shoppingCartTaskItemId, livePromotionListParamsGl1.shoppingCartTaskMetaID, livePromotionListParamsGl1.shoppingCartTaskScene, livePromotionListParamsGl1.schemaEventParams);
                                        InterfaceC2346131Gls interfaceC2346131Gls = livePromotionListRootPresenter.LLJJL().f6850m;
                                        if (interfaceC2346131Gls == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("liveRoomService");
                                            interfaceC2346131Gls = null;
                                        }
                                        livePromotionListViewModel.kl1(context2, livePromotionListParamsCopy, interfaceC2346131Gls, liveRoomParamsCopy, BtmSDK.INSTANCE.getPageId(PageFinder.via(this)), false, null, ControllerCenter.LIZLLL(strValueOf, null));
                                    }
                                    LivePromotionListViewModel livePromotionListViewModel2 = livePromotionListRootPresenter.j;
                                    if (livePromotionListViewModel2 != null) {
                                        livePromotionListViewModel2.e = true;
                                        Iterator<T> it = livePromotionListViewModel2.Zk1().iterator();
                                        while (it.hasNext()) {
                                            ((AbstractC2345681Gl9) it.next()).b = true;
                                        }
                                    }
                                    LivePromotionListRootPresenter livePromotionListRootPresenter6 = livePromotionListRootPresenter;
                                    LivePromotionListViewModel livePromotionListViewModel3 = livePromotionListRootPresenter6.j;
                                    if (livePromotionListViewModel3 != null) {
                                        C2330211G3c.LIZJ(livePromotionListViewModel3, ECQuickUtilKt.lifecycleOwnerSafe(livePromotionListRootPresenter6.getQContext()), Reflection.getOrCreateKotlinClass(C2346321GmB.class), new ALambdaS935S0100000_51(livePromotionListRootPresenter6, 83));
                                    }
                                    LivePromotionListViewModel livePromotionListViewModel4 = livePromotionListRootPresenter6.j;
                                    if (livePromotionListViewModel4 != null) {
                                        C2330211G3c.LIZJ(livePromotionListViewModel4, ECQuickUtilKt.lifecycleOwnerSafe(livePromotionListRootPresenter6.getQContext()), Reflection.getOrCreateKotlinClass(C2345311GkY.class), new ALambdaS935S0100000_51(livePromotionListRootPresenter6, 84));
                                    }
                                    QUIManager qUIManager = livePromotionListRootPresenter.k;
                                    if (qUIManager != null) {
                                        qUIManager.bind(LivePromotionListGroupModule.class, null);
                                    }
                                }
                            }
                        }
                    };
                    livePromotionListRootPresenter.f6845m = r0;
                    livePromotionListRootPresenter$getOnPageChangeListener$12 = r0;
                }
                viewPager6.addOnPageChangeListener(livePromotionListRootPresenter$getOnPageChangeListener$12);
                C2330211G3c.LIZLLL(livePromotionListRootPresenter.LLJJL(), new C2346401GmJ(false));
                livePromotionListRootPresenter.LLJLILLLLZIIL(false);
                LivePromotionListTopTabLayout livePromotionListTopTabLayout4 = livePromotionListRootPresenter.f;
                if (livePromotionListTopTabLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    livePromotionListTopTabLayout4 = null;
                }
                livePromotionListTopTabLayout4.setVisibility(0);
                ViewPager viewPager7 = livePromotionListRootPresenter.e;
                if (viewPager7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                } else {
                    viewPager = viewPager7;
                }
                viewPager.setVisibility(0);
                C2330211G3c.LIZJ(livePromotionListRootPresenter.LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(livePromotionListRootPresenter.getQContext()), Reflection.getOrCreateKotlinClass(C2346311GmA.class), new ALambdaS935S0100000_51(livePromotionListRootPresenter, 82));
                return;
            }
            return;
        }
        livePromotionListRootPresenter.LLJJL().W = null;
        LivePromotionListViewModel livePromotionListViewModel = livePromotionListRootPresenter.j;
        if (livePromotionListViewModel != null) {
            livePromotionListViewModel.W = null;
        }
        livePromotionListRootPresenter.LLJLIL();
        View view2 = livePromotionListRootPresenter.g;
        if (view2 != null) {
            ViewParent parent2 = view2.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view2);
            }
            View view3 = livePromotionListRootPresenter.getView();
            if ((view3 instanceof ViewGroup) && (viewGroup = (ViewGroup) view3) != null) {
                viewGroup.addView(view2, 0);
            }
        }
        C2330211G3c.LIZLLL(livePromotionListRootPresenter.LLJJL(), new C2346401GmJ(true));
        livePromotionListRootPresenter.LLJLILLLLZIIL(true);
        LivePromotionListTopTabLayout livePromotionListTopTabLayout5 = livePromotionListRootPresenter.f;
        if (livePromotionListTopTabLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            livePromotionListTopTabLayout5 = null;
        }
        livePromotionListTopTabLayout5.setVisibility(8);
        ViewPager viewPager8 = livePromotionListRootPresenter.e;
        if (viewPager8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager8 = null;
        }
        viewPager8.setVisibility(8);
        LivePromotionListTopTabLayout livePromotionListTopTabLayout6 = livePromotionListRootPresenter.f;
        LivePromotionListTopTabLayout livePromotionListTopTabLayout7 = livePromotionListTopTabLayout6;
        if (livePromotionListTopTabLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            livePromotionListTopTabLayout7 = null;
        }
        livePromotionListTopTabLayout7.removeOnTabSelectedListener(livePromotionListTopTabLayout7);
        livePromotionListTopTabLayout7.removeAllTabs();
        LivePromotionListTopTabLayout livePromotionListTopTabLayout8 = livePromotionListRootPresenter.f;
        if (livePromotionListTopTabLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            livePromotionListTopTabLayout8 = null;
        }
        livePromotionListTopTabLayout8.setupWithViewPager(null);
        ViewPager viewPager9 = livePromotionListRootPresenter.e;
        if (viewPager9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager9 = null;
        }
        viewPager9.setAdapter(null);
    }
}
