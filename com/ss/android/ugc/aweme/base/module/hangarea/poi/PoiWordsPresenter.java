package com.ss.android.ugc.aweme.base.module.hangarea.poi;

import X.C1404305Uw;
import X.C870380XyT;
import Y.ACallableS19S0301000_21;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.PoiWords;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PoiWordsPresenter extends SearchBasePresenter {
    public static final Lazy<C1404305Uw> j = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(26));
    public C870380XyT i;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        PoiWords poiWords;
        int i;
        SearchExtraStruct searchExtraStruct;
        Aweme aweme = getAweme();
        Aweme aweme2 = getAweme();
        ItemMobParam itemMobParamLIZJ = null;
        if (aweme2 != null && (searchExtraStruct = aweme2.getSearchExtraStruct()) != null) {
            poiWords = searchExtraStruct.getPoiWords();
        } else {
            poiWords = null;
        }
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null) {
            itemMobParamLIZJ = searchCardParams.LIZJ();
        }
        SearchCardParams searchCardParams2 = this.h;
        if (searchCardParams2 != null && (i = searchCardParams2.p) >= 0) {
            Task.callInBackground(new ACallableS19S0301000_21(i, aweme, poiWords, itemMobParamLIZJ, 1));
            if (this.i != null && poiWords != null) {
                Task.callInBackground(new ACallableS19S0301000_21(i, aweme, poiWords, itemMobParamLIZJ, 0));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        c0(model.f8617m, model.LIZJ(), getView(), model.p);
    }

    public final void c0(Aweme aweme, ItemMobParam itemMobParam, View view, int i) {
        TextView textView;
        RecyclerView recyclerView;
        SearchExtraStruct searchExtraStruct;
        PoiWords poiWords;
        Context context = null;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uag);
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uaf);
        } else {
            textView = null;
            recyclerView = null;
        }
        if (recyclerView != null) {
            if (recyclerView.getItemDecorationCount() > 0) {
                if (recyclerView != null) {
                    recyclerView.removeItemDecorationAt(0);
                    recyclerView.addItemDecoration(j.getValue());
                }
            } else if (recyclerView != null) {
                recyclerView.addItemDecoration(j.getValue());
            }
        }
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (poiWords = searchExtraStruct.getPoiWords()) != null) {
            if (textView != null) {
                textView.setText(poiWords.getTips());
            }
            if (recyclerView != null) {
                if (view != null) {
                    context = view.getContext();
                }
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
                linearLayoutManager.setOrientation(0);
                recyclerView.setLayoutManager(linearLayoutManager);
            }
            if (this.i == null) {
                this.i = new C870380XyT(i, aweme, poiWords, itemMobParam);
            }
            if (recyclerView != null) {
                recyclerView.setAdapter(this.i);
            }
            C870380XyT c870380XyT = this.i;
            if (c870380XyT != null) {
                c870380XyT.setData(poiWords.getWords());
            }
        }
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: X.04fi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1198304fi.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1198304fi viewOnClickListenerC1198304fi, View view2) {
                    String simpleName;
                    viewOnClickListenerC1198304fi.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1198304fi.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.hangarea.p.PoiWordsPresenter$bindView$2", "com_ss_android_ugc_aweme_base_module_hangarea_poi_PoiWordsPresenter$bindView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }
}
