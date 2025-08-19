package com.ss.android.ugc.aweme.follow.tetris.component.notice;

import X.C0G0D;
import X.C0LRT;
import X.C0LRV;
import X.C1022310cbK;
import X.C142P;
import X.C142S;
import X.C14LD;
import X.C1919780zwr;
import X.C1D7I;
import X.C1D7J;
import X.C1D7O;
import X.C1D7R;
import X.C1D7W;
import X.C2004007mN;
import X.C20267814Cb;
import X.C20267914Cc;
import X.C2200651Axo;
import X.C2254801D7b;
import X.InterfaceC1020910cZ4;
import X.InterfaceC2254791D7a;
import X.InterfaceC2254811D7c;
import X.InterfaceC2254821D7d;
import Y.AConsumerS135S0100000_48;
import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.IHomepageDetailService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.behavior.FollowFeedBehaviorRecorderImpl;
import com.ss.android.ugc.aweme.follow.tetris.component.notice.freqctrl.FollowRedPointFreqCtrlConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.notice.api.bean.FollowLiveActivityInfo;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.service.HomepageDetailService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BasicNoticeHandler implements InterfaceC2254811D7c {
    public final C1D7O LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final NoticeCount LIZLLL;
    public long LJ;
    public boolean LJFF;
    public final C0LRV LJI;
    public final Function0<Boolean> LJII;
    public final InterfaceC2254821D7d LJIIIIZZ;
    public final InterfaceC2254791D7a LJIIIZ;
    public Disposable LJIIJ;
    public final Lazy LJIIJJI;
    public final Context LJIIL;
    public String LJIILIIL;

    public static String LIZJ(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "" : "badge_text" : "badge_number" : "badge_dot_default";
    }

    @Override // X.InterfaceC2254811D7c
    public final String LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2254811D7c
    public final void LIZ() {
        Disposable disposable;
        LJFF();
        Disposable disposable2 = this.LJIIJ;
        if ((disposable2 != null && disposable2.isDisposed()) || (disposable = this.LJIIJ) == null) {
            return;
        }
        disposable.dispose();
    }

    public static String LIZLLL() {
        String strCurrentShowTab;
        String strCurrentShowTab2;
        String strCurrentSelectTab;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null && (strCurrentSelectTab = topTabAbility.currentSelectTab(true)) != null) {
                return strCurrentSelectTab;
            }
        } else {
            IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility2 != null && (strCurrentShowTab2 = bottomTabAbility2.currentShowTab()) != null) {
                return strCurrentShowTab2;
            }
        }
        return "";
    }

    public final void LJFF() {
        if (!this.LJFF) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("show_time", System.currentTimeMillis() - this.LJ);
            eventMapBuilderNewBuilder.appendParam("notice_type", this.LIZJ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("red_point_show_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.tetris.component.notice.BasicNoticeHandler", "com.ss.android.ugc.aweme.follow.tetris.component.notice.BasicNoticeHandler", "logRedDotShowTime", "()V", "0");
            this.LJFF = true;
        }
    }

    public final void LJI() {
        Integer numValueOf;
        String str;
        C14LD extra;
        List<C2200651Axo> listLJ;
        LJFF();
        NoticeCount noticeCount = this.LIZLLL;
        Integer numValueOf2 = null;
        if (noticeCount != null) {
            numValueOf = Integer.valueOf(noticeCount.getGroup());
        } else {
            numValueOf = null;
        }
        int style = 0;
        if (C1022310cbK.LIZ(numValueOf)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
            eventMapBuilderNewBuilder.appendParam("notice_type", this.LIZJ);
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            eventMapBuilderNewBuilder.appendParam("author_type", UGCMonitor.TYPE_VIDEO);
            NoticeCount noticeCount2 = this.LIZLLL;
            if (noticeCount2 != null) {
                numValueOf2 = Integer.valueOf(noticeCount2.getCount());
            }
            eventMapBuilderNewBuilder.appendParam("number_cnt", numValueOf2);
            eventMapBuilderNewBuilder.appendParam("source", C142S.LJIIIZ);
            eventMapBuilderNewBuilder.appendParam("is_from_message_reach", Boolean.FALSE);
            NoticeCount noticeCount3 = this.LIZLLL;
            if (noticeCount3 != null && (extra = noticeCount3.getExtra()) != null && (listLJ = extra.LJ()) != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<C2200651Axo> it = listLJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(it.next().LIZJ()));
                }
                if (!arrayList.isEmpty()) {
                    eventMapBuilderNewBuilder.appendParam("author_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_follow_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.tetris.component.notice.BasicNoticeHandler", "com.ss.android.ugc.aweme.follow.tetris.component.notice.BasicNoticeHandler", "logNoticeClick", "()V", "0");
            NoticeCount noticeCount4 = this.LIZLLL;
            if (noticeCount4 != null && noticeCount4.getGroup() == 491) {
                str = "popover_avatar_live";
            } else {
                str = "";
            }
            LJ(this, "homepage_bubble_withdraw", "click", null, str, 4);
        } else {
            NoticeCount noticeCount5 = this.LIZLLL;
            if (noticeCount5 != null) {
                style = noticeCount5.getStyle();
            }
            LJ(this, "homepage_red_dot_withdraw", "click", LIZJ(style), null, 8);
        }
        C0LRV c0lrv = this.LJI;
        if (c0lrv != null) {
            c0lrv.onClick();
        }
    }

    public final void LJIIIZ() {
        boolean z;
        int source;
        boolean z2;
        C1919780zwr c1919780zwrLJFF;
        C2200651Axo c2200651AxoLIZLLL;
        C1D7I c1d7iLIZJ;
        boolean z3;
        String strSc;
        FollowLiveActivityInfo followLiveActivityInfoLIZIZ;
        FollowLiveActivityInfo followLiveActivityInfoLIZIZ2;
        String text;
        float textSize;
        UrlModel image;
        List<String> urlList;
        FollowLiveActivityInfo followLiveActivityInfoLIZIZ3;
        String type;
        UrlModel image2;
        C0LRV c0lrv;
        Function0<Boolean> function0;
        NoticeCount noticeCount = this.LIZLLL;
        if (noticeCount != null && (((c0lrv = this.LJI) == null || c0lrv.canShow()) && ((function0 = this.LJII) == null || function0.invoke().booleanValue()))) {
            z = true;
        } else {
            z = false;
        }
        if (noticeCount != null) {
            source = noticeCount.getSource();
        } else {
            source = -1;
        }
        C142S.LJIIIZ = source;
        if (noticeCount != null && !noticeCount.getFromLocal()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            C1D7R c1d7r = C1D7R.LIZ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "process_notice");
            eventMapBuilderNewBuilder.appendParam("notice_type", this.LIZJ);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1d7r.LIZJ(mapBuilder);
        }
        if (z) {
            C0LRV c0lrv2 = this.LJI;
            if (c0lrv2 != null) {
                c0lrv2.onShow();
            }
            NoticeCount noticeCount2 = this.LIZLLL;
            if (noticeCount2 != null) {
                C1D7O noticeUI = this.LIZ;
                Intrinsics.checkNotNullParameter(noticeUI, "noticeUI");
                if (this.LJIIIZ.isViewValid() && AccountProxyService.userService().isLogin()) {
                    C14LD extra = noticeCount2.getExtra();
                    List<String> urlList2 = null;
                    if (extra != null) {
                        c1919780zwrLJFF = extra.LJFF();
                    } else {
                        c1919780zwrLJFF = null;
                    }
                    C14LD extra2 = noticeCount2.getExtra();
                    if (extra2 != null) {
                        c2200651AxoLIZLLL = extra2.LIZLLL();
                    } else {
                        c2200651AxoLIZLLL = null;
                    }
                    C14LD extra3 = noticeCount2.getExtra();
                    if (extra3 != null) {
                        c1d7iLIZJ = extra3.LIZJ();
                    } else {
                        c1d7iLIZJ = null;
                    }
                    int group = noticeCount2.getGroup();
                    int count = noticeCount2.getCount();
                    int noticeCountPullType = noticeCount2.getNoticeCountPullType();
                    List<String> insertAwemeIds = noticeCount2.getInsertAwemeIds();
                    if (noticeCount2.getSpecialFollowSkylightStrategy() == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    C20267814Cb c20267814Cb = new C20267814Cb(true, c1d7iLIZJ, group, c2200651AxoLIZLLL, c1919780zwrLJFF, count, noticeCountPullType, insertAwemeIds, Boolean.valueOf(z3), noticeCount2.getComponentId(), noticeCount2);
                    if (C2004007mN.LIZ && !noticeCount2.getFromLocal()) {
                        C1D7R c1d7r2 = C1D7R.LIZ;
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam(Scene.SCENE_SERVICE, "request_view_proxy");
                        eventMapBuilderNewBuilder2.appendParam("notice_type", this.LIZJ);
                        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                        c1d7r2.LIZJ(mapBuilder2);
                        Context context = this.LJIIL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("K3: request view proxy, notice type = ");
                        sb.append(this.LIZJ);
                        c1d7r2.LIZIZ(context, StringBuilderCache.release(sb));
                    }
                    String str = this.LIZJ;
                    if (C142P.LIZ.LJIIJJI() != 0) {
                        HashMap map = new HashMap();
                        IHomepageDetailService iHomepageDetailServiceLIZ = HomepageDetailService.LIZ();
                        InterfaceC1020910cZ4 interfaceC1020910cZ4 = (InterfaceC1020910cZ4) this.LJIIJJI.getValue();
                        if (interfaceC1020910cZ4 != null) {
                            strSc = interfaceC1020910cZ4.sc();
                        } else {
                            strSc = null;
                        }
                        map.put("enter_from", iHomepageDetailServiceLIZ.LJIILLIIL(this.LJIIIZ.getActivity(), strSc));
                        map.put("notice_type", str);
                        map.put("action_type", "show");
                        if (TextUtils.equals(str, "number_dot")) {
                            map.put("show_cnt", "0");
                        }
                        if (TextUtils.equals(str, "live") && c1d7iLIZJ != null && c1d7iLIZJ.LIZIZ() != null) {
                            if (c1d7iLIZJ != null) {
                                followLiveActivityInfoLIZIZ = c1d7iLIZJ.LIZIZ();
                                if (followLiveActivityInfoLIZIZ != null && (image2 = followLiveActivityInfoLIZIZ.getImage()) != null) {
                                    urlList2 = image2.getUrlList();
                                }
                            } else {
                                followLiveActivityInfoLIZIZ = null;
                            }
                            String str2 = "";
                            if (urlList2 != null && (image = followLiveActivityInfoLIZIZ.getImage()) != null && (urlList = image.getUrlList()) != null && (!urlList.isEmpty())) {
                                if (c1d7iLIZJ != null && (followLiveActivityInfoLIZIZ3 = c1d7iLIZJ.LIZIZ()) != null && (type = followLiveActivityInfoLIZIZ3.getType()) != null) {
                                    str2 = type;
                                }
                                map.put("notice_type", str2);
                            } else {
                                TextView textView = new TextView(this.LJIIIZ.getActivity());
                                textView.setPadding(UnitUtils.dp2px(3.0d), 0, UnitUtils.dp2px(3.0d), 0);
                                if (c1d7iLIZJ != null && (followLiveActivityInfoLIZIZ2 = c1d7iLIZJ.LIZIZ()) != null && (text = followLiveActivityInfoLIZIZ2.getText()) != null && text.length() != 0) {
                                    if (followLiveActivityInfoLIZIZ2.getTextSize() > 0) {
                                        textSize = followLiveActivityInfoLIZIZ2.getTextSize() * 1.0f;
                                    } else {
                                        textSize = 8.0f;
                                    }
                                    textView.setTextSize(1, textSize);
                                    float fMeasureText = textView.getPaint().measureText(followLiveActivityInfoLIZIZ2.getText()) + textView.getPaddingLeft() + textView.getPaddingRight();
                                    if (fMeasureText > UnitUtils.dp2px(29.5d)) {
                                        CrashlyticsWrapper.log(4, "MainTabStrip", "length over limit");
                                    }
                                    if (fMeasureText <= UnitUtils.dp2px(29.5d) && !TextUtils.isEmpty(followLiveActivityInfoLIZIZ2.getType())) {
                                        String type2 = followLiveActivityInfoLIZIZ2.getType();
                                        if (type2 != null) {
                                            str2 = type2;
                                        }
                                        map.put("notice_type", str2);
                                    }
                                }
                            }
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_social_notice", map, "com.ss.android.ugc.aweme.follow.tetris.component.notice.BasicNoticeHandler", "com.ss.android.ugc.aweme.follow.tetris.component.notice.BasicNoticeHandler", "logFollowTabNotice", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/notice/api/bean/MainTabAdvancedDotModel;)V", "0");
                        if (Intrinsics.areEqual(str, "live")) {
                            FollowFeedBehaviorRecorderImpl.a.LJI("on_live_dot_show");
                        }
                    }
                    this.LJIIIZ.LIZIZ(new C20267914Cc(c20267814Cb, noticeUI, this.LIZJ, new ALambdaS932S0100000_48(this, 133), noticeCount2.getFromLocal()));
                    return;
                }
                LJII(new C1D7J(0, 0, null, false, 14));
                return;
            }
            return;
        }
        this.LJIIIIZZ.LIZ(this);
    }

    public final void LJIIJ(NoticeCount newNoticeCount) {
        int source;
        Intrinsics.checkNotNullParameter(newNoticeCount, "newNoticeCount");
        NoticeCount noticeCount = this.LIZLLL;
        if (noticeCount != null) {
            InterfaceC2254791D7a interfaceC2254791D7a = this.LJIIIZ;
            int group = noticeCount.getGroup();
            String componentId = noticeCount.getComponentId();
            if (componentId == null) {
                componentId = "";
            }
            if (interfaceC2254791D7a.LIZ(group, componentId)) {
                C142P.LIZ.LJJIJIL(newNoticeCount);
                NoticeCount noticeCount2 = this.LIZLLL;
                if (noticeCount2 != null) {
                    source = noticeCount2.getSource();
                } else {
                    source = -1;
                }
                C142S.LJIIIZ = source;
            }
        }
    }

    public BasicNoticeHandler(C1D7W builder) {
        Integer numValueOf;
        C0LRT c0lrt;
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(builder, 150));
        this.LJIIL = AppContextManager.INSTANCE.getApplicationContext();
        this.LJIILIIL = "";
        this.LIZ = builder.LIZJ;
        this.LIZIZ = builder.LIZLLL;
        this.LIZJ = builder.LJFF;
        NoticeCount noticeCount = builder.LJ;
        this.LIZLLL = noticeCount;
        this.LJIIIIZZ = builder.LIZIZ;
        this.LJIIIZ = builder.LIZ;
        this.LJII = builder.LJI;
        if (noticeCount != null && (numValueOf = Integer.valueOf(noticeCount.getGroup())) != null) {
            Map<String, C0LRT> map = FollowRedPointFreqCtrlConfig.LIZ;
            int iIntValue = numValueOf.intValue();
            Map map2 = (Map) FollowRedPointFreqCtrlConfig.LIZIZ.getValue();
            this.LJI = new C0LRV(numValueOf.intValue(), noticeCount, (map2 == null || (c0lrt = (C0LRT) map2.get(String.valueOf(iIntValue))) == null) ? new C0LRT(null, null, null) : c0lrt);
        }
    }

    public final void LJIIIIZZ(C1D7J result) {
        NoticeCount noticeCount;
        Intrinsics.checkNotNullParameter(result, "result");
        NoticeCount noticeCount2 = this.LIZLLL;
        if (noticeCount2 != null) {
            InterfaceC2254791D7a interfaceC2254791D7a = this.LJIIIZ;
            int group = noticeCount2.getGroup();
            String componentId = noticeCount2.getComponentId();
            if (componentId == null) {
                componentId = "";
            }
            if (interfaceC2254791D7a.LIZ(group, componentId) && (noticeCount = this.LIZLLL) != null && this.LJIIIZ.isViewValid()) {
                this.LJIIIZ.LIZIZ(new C20267914Cc(new C20267814Cb(false, null, noticeCount.getGroup(), null, null, 0, 0, null, Boolean.FALSE, noticeCount.getComponentId(), noticeCount), C2254801D7b.LIZIZ, this.LIZJ, null, false));
            }
        }
        C142P.LIZ.LJJIIJZLJL();
        LJFF();
        this.LJIIIIZZ.LIZ(this);
        C0LRV c0lrv = this.LJI;
        if (c0lrv != null) {
            c0lrv.onDegrade();
        }
    }

    public final void LJII(C1D7J result) {
        Integer numValueOf;
        Integer numValueOf2;
        int style;
        Integer numValueOf3;
        String componentId;
        Intrinsics.checkNotNullParameter(result, "result");
        String str = "";
        Integer numValueOf4 = null;
        if (result.LIZ) {
            this.LJ = System.currentTimeMillis();
            C142P.LIZ.LJJIJIL(this.LIZLLL);
            this.LJIILIIL = LIZLLL();
            NoticeCount noticeCount = this.LIZLLL;
            if (noticeCount != null) {
                numValueOf2 = Integer.valueOf(noticeCount.getGroup());
            } else {
                numValueOf2 = null;
            }
            if (C1022310cbK.LIZ(numValueOf2)) {
                return;
            }
            NoticeCount noticeCount2 = this.LIZLLL;
            if (noticeCount2 != null && !noticeCount2.getFromLocal()) {
                C1D7R.LIZ.LIZJ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "actual_show"), TuplesKt.to("notice_type", this.LIZJ)));
            }
            C142S.LJFF(this.LIZJ);
            NoticeCount noticeCount3 = this.LIZLLL;
            if (noticeCount3 != null) {
                style = noticeCount3.getStyle();
            } else {
                style = 0;
            }
            String strLIZJ = LIZJ(style);
            NoticeCount noticeCount4 = this.LIZLLL;
            if (noticeCount4 != null && (componentId = noticeCount4.getComponentId()) != null) {
                str = componentId;
            }
            C142S.LJ("dot_type", strLIZJ, "dot_component_id", str, new Pair[0]);
            NoticeCount noticeCount5 = this.LIZLLL;
            if (noticeCount5 != null) {
                numValueOf3 = Integer.valueOf(noticeCount5.getCount());
            } else {
                numValueOf3 = null;
            }
            C142S.LIZJ = C0G0D.LJI(numValueOf3);
            NoticeCount noticeCount6 = this.LIZLLL;
            if (noticeCount6 != null) {
                numValueOf4 = Integer.valueOf(noticeCount6.getRealCount());
            }
            C142S.LJI = C0G0D.LJI(numValueOf4);
            long j = this.LIZIZ;
            if (j < 0) {
                j = Long.MAX_VALUE;
            }
            this.LJIIJ = Observable.timer(j, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(this, result, 37), 23), new AConsumerS135S0100000_48((Function1) BasicNoticeHandler$onDisplayResult$2.INSTANCE, 23));
            return;
        }
        NoticeCount noticeCount7 = this.LIZLLL;
        if (noticeCount7 != null) {
            numValueOf = Integer.valueOf(noticeCount7.getGroup());
        } else {
            numValueOf = null;
        }
        if (C1022310cbK.LIZ(numValueOf)) {
            int i = result.LIZJ;
            String str2 = "popover_avatar_live";
            if (i != 2) {
                if (i == 3 && !Intrinsics.areEqual(LIZLLL(), "homepage_follow")) {
                    NoticeCount noticeCount8 = this.LIZLLL;
                    if (noticeCount8 == null || noticeCount8.getGroup() != 491) {
                        str2 = "";
                    }
                    LJ(this, "homepage_bubble_withdraw", "user_action", null, str2, 4);
                }
            } else {
                NoticeCount noticeCount9 = this.LIZLLL;
                if (noticeCount9 == null || noticeCount9.getGroup() != 491) {
                    str2 = "";
                }
                LJ(this, "homepage_bubble_withdraw", "time_out", null, str2, 4);
            }
        }
        if (Intrinsics.areEqual(LIZLLL(), "homepage_follow")) {
            NoticeCount noticeCount10 = this.LIZLLL;
            if (noticeCount10 != null) {
                numValueOf4 = Integer.valueOf(noticeCount10.getGroup());
            }
            if (C1022310cbK.LIZ(numValueOf4)) {
                return;
            }
        }
        LJIIIIZZ(result);
    }

    public static void LJ(BasicNoticeHandler basicNoticeHandler, String str, String str2, String str3, String str4, int i) {
        String componentId;
        String componentId2;
        String str5 = "";
        if ((i & 4) != 0) {
            str3 = "";
        }
        if ((i & 8) != 0) {
            str4 = "";
        }
        basicNoticeHandler.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", basicNoticeHandler.LJIILIIL);
        eventMapBuilderNewBuilder.appendParam("tab_id", "homepage_follow");
        NoticeCount noticeCount = basicNoticeHandler.LIZLLL;
        if (noticeCount == null || (componentId = noticeCount.getComponentId()) == null) {
            componentId = "";
        }
        eventMapBuilderNewBuilder.appendParam("component_id", componentId);
        NoticeCount noticeCount2 = basicNoticeHandler.LIZLLL;
        if (noticeCount2 != null && (componentId2 = noticeCount2.getComponentId()) != null) {
            str5 = componentId2;
        }
        eventMapBuilderNewBuilder.appendParam("biz_id", str5);
        eventMapBuilderNewBuilder.appendParam("withdraw_reason", str2);
        if (StringExtKt.isNotNullOrEmpty(str3)) {
            eventMapBuilderNewBuilder.appendParam("dot_type", str3);
        }
        if (StringExtKt.isNotNullOrEmpty(str4)) {
            eventMapBuilderNewBuilder.appendParam("bubble_type", str4);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.tetris.component.notice.BasicNoticeHandler", "com.ss.android.ugc.aweme.follow.tetris.component.notice.BasicNoticeHandler", "logFollowNoticeWithDraw", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
