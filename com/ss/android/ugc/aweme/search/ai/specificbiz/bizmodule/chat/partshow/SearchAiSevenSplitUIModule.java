package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.partshow;

import X.AbstractC1204530hLE;
import X.C0KJ4;
import X.C0UUY;
import X.C0UUZ;
import X.C0YN2;
import X.C1200530hEm;
import X.C1201570hGS;
import X.C1202540hI1;
import X.C1202560hI3;
import X.C1202610hI8;
import X.C1203740hJx;
import X.C1204110hKY;
import X.C1204570hLI;
import X.C1204600hLL;
import X.C1322004zf;
import X.C897670Z3i;
import X.C942103fU;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiPageStateV2;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageShowEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageStayEvent;
import com.ss.android.ugc.aweme.search.icon.SearchImageHelper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes20.dex */
public final class SearchAiSevenSplitUIModule extends AbstractC1204530hLE {
    public ViewGroup LJFF;
    public ViewGroup LJI;
    public ViewGroup LJII;
    public View LJIIIIZZ;
    public View LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;

    public final C1200530hEm LJI() {
        return (C1200530hEm) this.LJIIL.getValue();
    }

    public final void LJII(ViewGroup viewGroup) {
        Sequence<View> children;
        ImageView imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.v9__res_0x7f0a9185);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this, 924));
        }
        C1204110hKY c1204110hKYLIZIZ = LIZIZ();
        if (c1204110hKYLIZIZ != null) {
            c1204110hKYLIZIZ.b = true;
        }
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.kg__res_0x7f0a473a);
        if (viewGroup2 != null) {
            C0YN2.LJIIJ(viewGroup2, 20, true, true, false, false);
        } else {
            viewGroup2 = null;
        }
        this.LJII = viewGroup2;
        this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.v9__res_0x7f0a9185);
        this.LJFF = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.kha);
        this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ehu);
        ViewGroup viewGroup3 = this.LJFF;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f);
        }
        ViewGroup viewGroup4 = this.LJFF;
        if (viewGroup4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup4, new View.OnClickListener() { // from class: X.04je
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1222704je.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1222704je viewOnClickListenerC1222704je, View view) {
                    String simpleName;
                    viewOnClickListenerC1222704je.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1222704je.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.par11.SearchAiSevenSplitUIModule$initView$2", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_partshow_SearchAiSevenSplitUIModule$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        ViewGroup viewGroup5 = this.LJFF;
        if (viewGroup5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.cya)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3665));
        }
        if (!C942103fU.LIZ) {
            ViewGroup viewGroup6 = this.LJFF;
            if (viewGroup6 != null) {
                viewGroup6.setBackgroundResource(R.color.__res_0x7f0617e2);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.z2n);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(R.drawable.__res_0x7f085374);
                }
                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id._0y__res_0x7f0aaf73);
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.__res_0x7f085373);
                }
                ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.cya);
                if (imageView3 != null) {
                    imageView3.setImageResource(R.drawable.__res_0x7f085371);
                }
            }
        } else {
            ViewGroup viewGroup7 = this.LJFF;
            if (viewGroup7 != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.z2n);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackgroundResource(R.drawable.__res_0x7f085374);
                }
                ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id._0y__res_0x7f0aaf73);
                if (imageView4 != null) {
                    imageView4.setImageResource(R.drawable.__res_0x7f08305c);
                }
                ImageView imageView5 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.cya);
                if (imageView5 != null) {
                    imageView5.setImageResource(R.drawable.__res_0x7f085372);
                }
            }
        }
        ViewGroup viewGroup8 = this.LJFF;
        if (viewGroup8 != null) {
            FragmentActivity context = this.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Drawable drawableLIZIZ = SearchImageHelper.LIZIZ(context, "ai_seven_spilt_title", false, false, 12);
            if (drawableLIZIZ != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id._0y__res_0x7f0aaf73)) != null) {
                imageView.setImageDrawable(drawableLIZIZ);
            }
        }
        ViewGroup viewGroup9 = (ViewGroup) this.LIZ.findViewById(R.id.v4m);
        this.LJI = viewGroup9;
        if (viewGroup9 != null && (children = ViewGroupKt.getChildren(viewGroup9)) != null) {
            Iterator<View> it = children.iterator();
            while (it.hasNext()) {
                it.next().setAlpha(0.0f);
            }
        }
    }

    public final void LJIIIIZZ(String str, Map<String, ? extends Object> map) {
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        String groupId;
        C1200530hEm c1200530hEmLJI = LJI();
        if (c1200530hEmLJI != null && (c1202560hI3Yk1 = c1200530hEmLJI.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null && (groupId = enterMobParams.getGroupId()) != null) {
            Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
            mutableMap.put("group_id", groupId);
            NextLiveData<C0UUZ> nextLiveData = C1204600hLL.LIZ;
            C1204600hLL.LIZ(new C0UUY(str, mutableMap));
        }
    }

    @Override // X.AbstractC1204530hLE
    public final void LIZLLL(View bottomSheet, float f) {
        Sequence<View> children;
        C1204110hKY c1204110hKYLIZIZ;
        NextLiveData<Boolean> nextLiveData;
        C1204110hKY c1204110hKYLIZIZ2;
        NextLiveData<Boolean> nextLiveData2;
        MutableLiveData<Float> mutableLiveData;
        NextLiveData<Boolean> nextLiveData3;
        C1204110hKY c1204110hKYLIZIZ3;
        NextLiveData<Boolean> nextLiveData4;
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        C1204110hKY c1204110hKYLIZIZ4 = LIZIZ();
        if (c1204110hKYLIZIZ4 != null) {
            c1204110hKYLIZIZ4.e.setValue(Float.valueOf(f));
        }
        if (f >= 0.0f) {
            ViewGroup viewGroup = this.LJFF;
            if (viewGroup != null) {
                Iterator<View> it = ViewGroupKt.getChildren(viewGroup).iterator();
                while (it.hasNext()) {
                    it.next().setAlpha(RangesKt___RangesKt.coerceAtLeast(1 - (2 * f), 0.0f));
                }
                if (f >= 0.5f && viewGroup.getBackground() != null) {
                    viewGroup.setBackground(null);
                }
                if (f == 1.0f) {
                    viewGroup.setVisibility(8);
                } else if (f == 0.0f) {
                    viewGroup.setVisibility(0);
                }
            }
            if (f >= 0.5f) {
                C1204110hKY c1204110hKYLIZIZ5 = LIZIZ();
                if (c1204110hKYLIZIZ5 != null && (nextLiveData3 = c1204110hKYLIZIZ5.d) != null && Intrinsics.areEqual(nextLiveData3.getValue(), Boolean.TRUE) && (c1204110hKYLIZIZ3 = LIZIZ()) != null && (nextLiveData4 = c1204110hKYLIZIZ3.d) != null) {
                    nextLiveData4.setValue(Boolean.FALSE);
                }
                C1204110hKY c1204110hKYLIZIZ6 = LIZIZ();
                if (c1204110hKYLIZIZ6 != null && (mutableLiveData = c1204110hKYLIZIZ6.c) != null) {
                    mutableLiveData.setValue(Float.valueOf(RangesKt___RangesKt.coerceAtLeast((2 * f) - 1, 0.0f)));
                }
            }
            if (f < 0.5f && (c1204110hKYLIZIZ = LIZIZ()) != null && (nextLiveData = c1204110hKYLIZIZ.d) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.FALSE) && (c1204110hKYLIZIZ2 = LIZIZ()) != null && (nextLiveData2 = c1204110hKYLIZIZ2.d) != null) {
                nextLiveData2.setValue(Boolean.TRUE);
            }
            if (this.LJI == null) {
                this.LJI = (ViewGroup) this.LIZ.findViewById(R.id.v4m);
            }
            ViewGroup viewGroup2 = this.LJI;
            if (viewGroup2 == null || (children = ViewGroupKt.getChildren(viewGroup2)) == null) {
                return;
            }
            for (View view : children) {
                view.setAlpha(RangesKt___RangesKt.coerceAtLeast((2 * f) - 1, 0.0f));
                if (f == 1.0f) {
                    view.setVisibility(0);
                } else if (f == 0.0f) {
                    view.setVisibility(8);
                }
            }
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZ), null, null, new SearchAiSevenSplitUIModule$onSlide$1(this, f, null), 3, null);
        if (f <= -0.95d) {
            this.LIZ.finish();
        }
    }

    @Override // X.AbstractC1204530hLE
    public final void LJ(View bottomSheet, int i) {
        String str;
        String enterFrom;
        String enterMethod;
        String enterType;
        String enterFromSecond;
        String groupId;
        String str2;
        long j;
        String enterFromAiCard;
        String enterFrom2;
        String enterFromSecond2;
        String enterType2;
        String groupId2;
        String str3;
        String enterFrom3;
        String enterMethod2;
        String enterType3;
        String enterFromSecond3;
        String preSearchId;
        String groupId3;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI3Yk12;
        EnterMobParams enterMobParams2;
        C1202560hI3 c1202560hI3Yk13;
        EnterMobParams enterMobParams3;
        C1202560hI3 c1202560hI3Yk14;
        EnterMobParams enterMobParams4;
        C1202560hI3 c1202560hI3Yk15;
        EnterMobParams enterMobParams5;
        C1202560hI3 c1202560hI3Yk16;
        EnterMobParams enterMobParams6;
        C1202560hI3 c1202560hI3Yk17;
        EnterMobParams enterMobParams7;
        C1202560hI3 c1202560hI3Yk18;
        EnterMobParams enterMobParams8;
        C1202560hI3 c1202560hI3Yk19;
        EnterMobParams enterMobParams9;
        C1202560hI3 c1202560hI3Yk110;
        EnterMobParams enterMobParams10;
        C1202560hI3 c1202560hI3Yk111;
        EnterMobParams enterMobParams11;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams12;
        C1202560hI3 c1202560hI3Yk112;
        EnterMobParams enterMobParams13;
        C1202560hI3 c1202560hI3Yk113;
        EnterMobParams enterMobParams14;
        C1202560hI3 c1202560hI3Yk114;
        EnterMobParams enterMobParams15;
        C1202560hI3 c1202560hI3Yk115;
        EnterMobParams enterMobParams16;
        C1202560hI3 c1202560hI3Yk116;
        EnterMobParams enterMobParams17;
        C1202560hI3 c1202560hI3Yk117;
        C1202540hI1 c1202540hI1;
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        if (i == 3) {
            LJIIIIZZ("onPanelFullScreen", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("total_height", Float.valueOf(LIZ(0.0f)))));
            C1200530hEm c1200530hEmLJI = LJI();
            String str4 = null;
            if (c1200530hEmLJI != null && (c1202560hI3Yk117 = c1200530hEmLJI.Yk1()) != null && (c1202540hI1 = c1202560hI3Yk117.LIZIZ) != null) {
                str = c1202540hI1.LIZ;
            } else {
                str = null;
            }
            SearchAiPageStayEvent searchAiPageStayEvent = new SearchAiPageStayEvent();
            C1200530hEm c1200530hEmLJI2 = LJI();
            if (c1200530hEmLJI2 != null && (c1202560hI3Yk116 = c1200530hEmLJI2.Yk1()) != null && (enterMobParams17 = c1202560hI3Yk116.LIZ) != null) {
                enterFrom = enterMobParams17.getEnterFrom();
            } else {
                enterFrom = null;
            }
            searchAiPageStayEvent.LJJIJIIJI(enterFrom);
            C1200530hEm c1200530hEmLJI3 = LJI();
            if (c1200530hEmLJI3 != null && (c1202560hI3Yk115 = c1200530hEmLJI3.Yk1()) != null && (enterMobParams16 = c1202560hI3Yk115.LIZ) != null) {
                enterMethod = enterMobParams16.getEnterMethod();
            } else {
                enterMethod = null;
            }
            searchAiPageStayEvent.LJJJLZIJ(enterMethod);
            C1200530hEm c1200530hEmLJI4 = LJI();
            if (c1200530hEmLJI4 != null && (c1202560hI3Yk114 = c1200530hEmLJI4.Yk1()) != null && (enterMobParams15 = c1202560hI3Yk114.LIZ) != null) {
                enterType = enterMobParams15.getEnterType();
            } else {
                enterType = null;
            }
            searchAiPageStayEvent.LJJJZ(enterType);
            C1200530hEm c1200530hEmLJI5 = LJI();
            if (c1200530hEmLJI5 != null && (c1202560hI3Yk113 = c1200530hEmLJI5.Yk1()) != null && (enterMobParams14 = c1202560hI3Yk113.LIZ) != null) {
                enterFromSecond = enterMobParams14.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            searchAiPageStayEvent.LJJJLL(enterFromSecond);
            C1200530hEm c1200530hEmLJI6 = LJI();
            if (c1200530hEmLJI6 != null && (c1202560hI3Yk112 = c1200530hEmLJI6.Yk1()) != null && (enterMobParams13 = c1202560hI3Yk112.LIZ) != null) {
                groupId = enterMobParams13.getGroupId();
            } else {
                groupId = null;
            }
            searchAiPageStayEvent.LJJIJIL(groupId);
            searchAiPageStayEvent.LJLJLLL("ai_chat");
            searchAiPageStayEvent.LJJIIZ(C897670Z3i.LIZIZ("a1128.b91781.c0.d0", (SearchAiViewModel) this.LJIILLIIL.getValue()));
            if (StringExtKt.isNotNullOrEmpty(str)) {
                str2 = str;
            } else {
                C1201570hGS c1201570hGS = (C1201570hGS) this.LJIIZILJ.getValue();
                if (c1201570hGS != null) {
                    str2 = c1201570hGS.c;
                } else {
                    str2 = null;
                }
            }
            searchAiPageStayEvent.LJJZ(str2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1203740hJx c1203740hJx = (C1203740hJx) this.LJIILJJIL.getValue();
            if (c1203740hJx != null) {
                j = c1203740hJx.a;
            } else {
                j = 0;
            }
            searchAiPageStayEvent.LJJJLIIL(jCurrentTimeMillis - j);
            SearchAiViewModel searchAiViewModel = (SearchAiViewModel) this.LJIILLIIL.getValue();
            if (searchAiViewModel == null || (c1202560hI3 = searchAiViewModel.a) == null || (enterMobParams12 = c1202560hI3.LIZ) == null || (enterFromAiCard = enterMobParams12.getEnterFromAiCard()) == null) {
                enterFromAiCard = "";
            }
            searchAiPageStayEvent.LJJI("enter_from_ai_card", enterFromAiCard);
            Intrinsics.checkNotNull(searchAiPageStayEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent");
            searchAiPageStayEvent.post();
            SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
            C1200530hEm c1200530hEmLJI7 = LJI();
            if (c1200530hEmLJI7 != null && (c1202560hI3Yk111 = c1200530hEmLJI7.Yk1()) != null && (enterMobParams11 = c1202560hI3Yk111.LIZ) != null) {
                enterFrom2 = enterMobParams11.getEnterFrom();
            } else {
                enterFrom2 = null;
            }
            searchAiPageClickEvent.LJJIJIIJI(enterFrom2);
            C1200530hEm c1200530hEmLJI8 = LJI();
            if (c1200530hEmLJI8 != null && (c1202560hI3Yk110 = c1200530hEmLJI8.Yk1()) != null && (enterMobParams10 = c1202560hI3Yk110.LIZ) != null) {
                enterFromSecond2 = enterMobParams10.getEnterFromSecond();
            } else {
                enterFromSecond2 = null;
            }
            searchAiPageClickEvent.LJJJLL(enterFromSecond2);
            C1200530hEm c1200530hEmLJI9 = LJI();
            if (c1200530hEmLJI9 != null && (c1202560hI3Yk19 = c1200530hEmLJI9.Yk1()) != null && (enterMobParams9 = c1202560hI3Yk19.LIZ) != null) {
                enterType2 = enterMobParams9.getEnterType();
            } else {
                enterType2 = null;
            }
            searchAiPageClickEvent.LJJJZ(enterType2);
            C1200530hEm c1200530hEmLJI10 = LJI();
            if (c1200530hEmLJI10 != null && (c1202560hI3Yk18 = c1200530hEmLJI10.Yk1()) != null && (enterMobParams8 = c1202560hI3Yk18.LIZ) != null) {
                groupId2 = enterMobParams8.getGroupId();
            } else {
                groupId2 = null;
            }
            searchAiPageClickEvent.LJJIJIL(groupId2);
            searchAiPageClickEvent.LJLJLLL("ai_chat");
            searchAiPageClickEvent.LJJIIZ(C897670Z3i.LIZIZ("a1128.b91781.c0.d0", (SearchAiViewModel) this.LJIILLIIL.getValue()));
            searchAiPageClickEvent.LJLJL("click_full_screen");
            C1201570hGS c1201570hGS2 = (C1201570hGS) this.LJIIZILJ.getValue();
            if (c1201570hGS2 != null) {
                str3 = c1201570hGS2.c;
            } else {
                str3 = null;
            }
            searchAiPageClickEvent.LJJZ(str3);
            searchAiPageClickEvent.post();
            C1200530hEm c1200530hEmLJI11 = LJI();
            if (c1200530hEmLJI11 != null && (c1202560hI3Yk17 = c1200530hEmLJI11.Yk1()) != null && (enterMobParams7 = c1202560hI3Yk17.LIZ) != null) {
                enterMobParams7.setEnterType("full_screen");
            }
            C1203740hJx c1203740hJx2 = (C1203740hJx) this.LJIILJJIL.getValue();
            if (c1203740hJx2 != null) {
                c1203740hJx2.a = System.currentTimeMillis();
            }
            C0KJ4 c0kj4 = (C0KJ4) this.LJIILIIL.getValue();
            if (c0kj4 != null) {
                c0kj4.a = Integer.valueOf(R.anim.__res_0x7f010481);
            }
            if (C942103fU.LIZ) {
                View view = this.LJIIIZ;
                if (view != null) {
                    C1204570hLI.LIZ(view, -1);
                }
                ViewGroup viewGroup = this.LJII;
                if (viewGroup != null) {
                    C1204570hLI.LIZ(viewGroup, -1);
                }
            } else {
                Window window = this.LIZ.getWindow();
                if (window != null) {
                    window.setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f0617e6));
                    StatusBarUtil.LJ(this.LIZ, !TiktokSkinHelper.isNightMode());
                }
            }
            ViewGroup viewGroup2 = this.LJII;
            if (viewGroup2 != null) {
                C0YN2.LJIIJ(viewGroup2, 0, true, true, false, false);
            }
            SearchAiPageShowEvent searchAiPageShowEvent = new SearchAiPageShowEvent();
            C1200530hEm c1200530hEmLJI12 = LJI();
            if (c1200530hEmLJI12 != null && (c1202560hI3Yk16 = c1200530hEmLJI12.Yk1()) != null && (enterMobParams6 = c1202560hI3Yk16.LIZ) != null) {
                enterFrom3 = enterMobParams6.getEnterFrom();
            } else {
                enterFrom3 = null;
            }
            searchAiPageShowEvent.LJJIJIIJI(enterFrom3);
            C1200530hEm c1200530hEmLJI13 = LJI();
            if (c1200530hEmLJI13 != null && (c1202560hI3Yk15 = c1200530hEmLJI13.Yk1()) != null && (enterMobParams5 = c1202560hI3Yk15.LIZ) != null) {
                enterMethod2 = enterMobParams5.getEnterMethod();
            } else {
                enterMethod2 = null;
            }
            searchAiPageShowEvent.LJJJLZIJ(enterMethod2);
            C1200530hEm c1200530hEmLJI14 = LJI();
            if (c1200530hEmLJI14 != null && (c1202560hI3Yk14 = c1200530hEmLJI14.Yk1()) != null && (enterMobParams4 = c1202560hI3Yk14.LIZ) != null) {
                enterType3 = enterMobParams4.getEnterType();
            } else {
                enterType3 = null;
            }
            searchAiPageShowEvent.LJJJZ(enterType3);
            C1200530hEm c1200530hEmLJI15 = LJI();
            if (c1200530hEmLJI15 != null && (c1202560hI3Yk13 = c1200530hEmLJI15.Yk1()) != null && (enterMobParams3 = c1202560hI3Yk13.LIZ) != null) {
                enterFromSecond3 = enterMobParams3.getEnterFromSecond();
            } else {
                enterFromSecond3 = null;
            }
            searchAiPageShowEvent.LJJJLL(enterFromSecond3);
            searchAiPageShowEvent.LJLJLLL("ai_chat");
            C1200530hEm c1200530hEmLJI16 = LJI();
            if (c1200530hEmLJI16 != null && (c1202560hI3Yk12 = c1200530hEmLJI16.Yk1()) != null && (enterMobParams2 = c1202560hI3Yk12.LIZ) != null) {
                preSearchId = enterMobParams2.getPreSearchId();
            } else {
                preSearchId = null;
            }
            searchAiPageShowEvent.LJLL(preSearchId);
            C1200530hEm c1200530hEmLJI17 = LJI();
            if (c1200530hEmLJI17 != null && (c1202560hI3Yk1 = c1200530hEmLJI17.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
                groupId3 = enterMobParams.getGroupId();
            } else {
                groupId3 = null;
            }
            searchAiPageShowEvent.LJJIJIL(groupId3);
            if (StringExtKt.isNotNullOrEmpty(str)) {
                str4 = str;
            } else {
                C1201570hGS c1201570hGS3 = (C1201570hGS) this.LJIIZILJ.getValue();
                if (c1201570hGS3 != null) {
                    str4 = c1201570hGS3.c;
                }
            }
            searchAiPageShowEvent.LJJZ(str4);
            searchAiPageShowEvent.LJJIIZ(C897670Z3i.LIZIZ("a1128.b91781.c0.d0", (SearchAiViewModel) this.LJIILLIIL.getValue()));
            searchAiPageShowEvent.post();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiSevenSplitUIModule(SearchAiPartShowActivity activity, C1202610hI8 c1202610hI8, Function0 function0) {
        NextLiveData<AiPageStateV2> nextLiveData;
        super(activity, c1202610hI8, function0);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LJIIJ = true;
        this.LJIIJJI = true;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((FragmentActivity) activity, 521));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12((FragmentActivity) activity, 295));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((FragmentActivity) activity, 522));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((FragmentActivity) activity, 520));
        this.LJIILL = lazy;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((FragmentActivity) activity, 524));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((FragmentActivity) activity, 523));
        C1204110hKY c1204110hKYLIZIZ = LIZIZ();
        if (c1204110hKYLIZIZ != null) {
            c1204110hKYLIZIZ.c.setValue(Float.valueOf(0.0f));
            c1204110hKYLIZIZ.d.setValue(Boolean.TRUE);
        }
        C1203740hJx c1203740hJx = (C1203740hJx) lazy.getValue();
        if (c1203740hJx != null && (nextLiveData = c1203740hJx.i) != null) {
            nextLiveData.observe(activity, new C1322004zf(new ALambdaS910S0100000_26(this, 276)));
        }
    }
}
