package com.ss.android.ugc.aweme.ml.video.channel.inner.ug;

import X.C14IB;
import X.C14IC;
import X.C14IG;
import X.C281270AtW;
import X.InterfaceC1659530tB6;
import Y.AConsumerS127S0100000_40;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLLocalForceInsertSourceConfig;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.InsertBizType;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.InsertPosition;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.RecallReasonStruct;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MLVInnerUgDynamicInsertComponent extends AbsFeedComponent {
    public Aweme j;
    public boolean k;
    public final CompositeDisposable l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MLVInnerUgDynamicInsertComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        this.l.dispose();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        if (this.j == null) {
            this.j = this.a.feedDataContext().getCurrentItem();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        String str;
        ChanFeedVideoStruct chanFeedVideoStruct;
        String str2;
        Object next;
        String strCurrentShowTab;
        String strCurrentShowTab2;
        if (this.k) {
            LJJZ("page_overlay");
            return;
        }
        RecallReasonStruct recallReasonStructLIZIZ = null;
        if (ActivityStack.getPreviousActivity() != null) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab = topTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab2 = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab2 = null;
            }
            if (!(ActivityStack.getPreviousActivity() instanceof IMainActivity) || !Intrinsics.areEqual(strCurrentShowTab, "homepage_mediumvideo") || Intrinsics.areEqual(strCurrentShowTab2, "homepage_home")) {
                LJJZ("invalid_back_page");
                return;
            }
        }
        Aweme aweme = this.j;
        if (aweme != null && Intrinsics.areEqual(aweme, getCurrentAweme())) {
            Aweme aweme2 = this.j;
            if (aweme2 == null) {
                return;
            }
            InsertBizType insertBizType = InsertBizType.UG_INNER_BACK_INSERT;
            HashMap<String, String> logExtra = this.a.getFeedParamP().getLogExtra();
            if (logExtra != null) {
                str = logExtra.get("ug_source_appid");
            } else {
                str = null;
            }
            String str3 = "";
            if (Intrinsics.areEqual(str, "1128") && (chanFeedVideoStruct = aweme2.chanFeedVideo) != null) {
                C281270AtW c281270AtW = MLLocalForceInsertSourceConfig.LIZ;
                String gdLabel = this.a.getFeedParamP().getGdLabel();
                if (gdLabel == null) {
                    gdLabel = "";
                }
                HashMap<String, String> logExtra2 = this.a.getFeedParamP().getLogExtra();
                if (logExtra2 != null) {
                    str2 = logExtra2.get("ug_source_bizid");
                } else {
                    str2 = null;
                }
                Iterator<T> it = ((C281270AtW) MLLocalForceInsertSourceConfig.LIZIZ.getValue()).LIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C14IG c14ig = (C14IG) next;
                        if (Intrinsics.areEqual(c14ig.LIZ(), gdLabel) || Intrinsics.areEqual(c14ig.LIZJ(), str2)) {
                            if (c14ig.LIZIZ() != null) {
                                break;
                            }
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C14IG c14ig2 = (C14IG) next;
                if (c14ig2 != null) {
                    recallReasonStructLIZIZ = c14ig2.LIZIZ();
                }
                chanFeedVideoStruct.recallReason = recallReasonStructLIZIZ;
            }
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(aweme2);
            InsertPosition insertPosition = InsertPosition.VISIBLE_TOP;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            HashMap<String, String> logExtra3 = this.a.getFeedParamP().getLogExtra();
            if (logExtra3 != null) {
                linkedHashMap.putAll(logExtra3);
            }
            String gdLabel2 = this.a.getFeedParamP().getGdLabel();
            if (gdLabel2 != null) {
                str3 = gdLabel2;
            }
            linkedHashMap.put("gd_label", str3);
            C14IB.LIZ(new C14IC(listListOf, insertPosition, 0, insertBizType, linkedHashMap, 28));
            return;
        }
        LJJZ("invalid_aweme");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVInnerUgDynamicInsertComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = new CompositeDisposable();
    }

    public static void LJJZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel force insert = ");
        sb.append(str);
        ALog.e("MLLocalForceInsert", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        this.l.add(AppMonitor.INSTANCE.getActivityStartedOb().subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 184), 64), new AConsumerS127S0100000_40((Function1) AFLambdaS356S0000000_4.get$arr$(442), 64)));
    }
}
