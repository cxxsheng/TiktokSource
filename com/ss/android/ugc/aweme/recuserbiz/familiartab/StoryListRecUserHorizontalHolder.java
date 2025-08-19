package com.ss.android.ugc.aweme.recuserbiz.familiartab;

import X.AbstractC1677870teg;
import X.C104P;
import X.C104Q;
import X.C105F;
import X.C105J;
import X.C19326710cY;
import X.InterfaceC972203kL;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.bigcard.mate.FamiliarFlowInsertRecHorizontalListFrequency;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import com.ss.android.ugc.aweme.recuser.service.RecUserDataPreloader;
import com.ss.android.ugc.aweme.recuser.service.RecUserVMWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.text.DateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class StoryListRecUserHorizontalHolder extends AbstractC1677870teg {
    public static final Lazy<C105J> n = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(636));
    public static final Set<String> o = new LinkedHashSet();
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public FamiliarFeed f11957m;

    @Override // X.AbstractC1677870teg
    public final void onViewAttachedToWindow() {
        Aweme aweme;
        String aid;
        FamiliarFeed familiarFeed = this.f11957m;
        if (familiarFeed != null && (aweme = familiarFeed.getAweme()) != null && (aid = aweme.getAid()) != null && !StringsKt__StringsKt.isBlank(aid) && o.add(aid)) {
            Lazy lazy = FamiliarFlowInsertRecHorizontalListFrequency.LIZ;
            RelationLog.i("FamiliarFlowInsertRecHorizontalListFrequency", "更新展示次数");
            String string = FamiliarFlowInsertRecHorizontalListFrequency.LIZ().getString("rec_horizontal_list_shown_day", "");
            String str = ((DateFormat) FamiliarFlowInsertRecHorizontalListFrequency.LIZ.getValue()).format(new Date(System.currentTimeMillis()));
            if (Intrinsics.areEqual(string, str)) {
                int i = FamiliarFlowInsertRecHorizontalListFrequency.LIZ().getInt("rec_horizontal_list", 0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("当天展现次数 ");
                sb.append(i);
                sb.append(" → ");
                int i2 = i + 1;
                sb.append(i2);
                RelationLog.i("FamiliarFlowInsertRecHorizontalListFrequency", StringBuilderCache.release(sb));
                FamiliarFlowInsertRecHorizontalListFrequency.LIZ().storeInt("rec_horizontal_list", i2);
                return;
            }
            RelationLog.i("FamiliarFlowInsertRecHorizontalListFrequency", "新的一天，展现次数 1");
            FamiliarFlowInsertRecHorizontalListFrequency.LIZ().storeString("rec_horizontal_list_shown_day", str);
            FamiliarFlowInsertRecHorizontalListFrequency.LIZ().storeInt("rec_horizontal_list", 1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryListRecUserHorizontalHolder(InterfaceC972203kL storyListContext) {
        super(storyListContext);
        Intrinsics.checkNotNullParameter(storyListContext, "storyListContext");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 694));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(storyListContext, 695));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS563S0200000_38(storyListContext, this, 107));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.03mr] */
    @Override // X.AbstractC1677870teg
    public final void i2(int i, FamiliarFeed data) {
        RecommendList recommendListM951clone;
        Intrinsics.checkNotNullParameter(data, "data");
        super.i2(i, data);
        if (!Intrinsics.areEqual(this.f11957m, data)) {
            C19326710cY c19326710cY = ((C104P) this.k.getValue()).LJFF.LIZ;
            Map<String, RecUserVMWrapper> map = RecUserDataPreloader.LIZ;
            RecUserVMWrapper recUserVMWrapper = (RecUserVMWrapper) ((LinkedHashMap) RecUserDataPreloader.LIZ).get("story_waterfall_insert_rec_uer_horizontal_list");
            if (recUserVMWrapper != null) {
                synchronized (recUserVMWrapper) {
                    recUserVMWrapper.LIZJ = true;
                }
            }
            RecommendList recommendList = null;
            if (recUserVMWrapper != null) {
                RecommendList recommendList2 = recUserVMWrapper.LIZIZ().f.LJIIIZ;
                if (recommendList2 != null && (recommendListM951clone = recommendList2.m951clone()) != null) {
                    recommendListM951clone.setUserList(recUserVMWrapper.LIZIZ().bl1());
                    recommendList = recommendListM951clone;
                }
                recUserVMWrapper.LIZ();
            }
            c19326710cY.LJIJ = recommendList;
            C105F c105f = (C105F) this.l.getValue();
            if (c105f != 0) {
                c105f.LIZIZ(new C104Q() { // from class: X.03mr
                    @Override // X.C104Q
                    public final void LIZIZ() {
                    }

                    @Override // X.C104Q
                    public final void LIZ(Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        EnsureManager.ensureNotReachHere(throwable);
                    }

                    @Override // X.C104Q
                    public final void LIZJ(boolean z) {
                        InterfaceC972203kL interfaceC972203kL;
                        InterfaceC986203mb interfaceC986203mbLIZIZ;
                        Object next;
                        if (z && (interfaceC972203kL = this.LIZ.g) != null && (interfaceC986203mbLIZIZ = interfaceC972203kL.LIZIZ()) != null) {
                            Iterator<T> it = interfaceC986203mbLIZIZ.getItems().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (C19259510Gg.LIZIZ(((BaseFlowFeed) next).getAweme())) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            FamiliarFeed familiarFeed = (FamiliarFeed) next;
                            if (familiarFeed != null) {
                                interfaceC986203mbLIZIZ.Js(familiarFeed);
                            }
                        }
                    }
                });
            }
            C105F c105f2 = (C105F) this.l.getValue();
            if (c105f2 != null) {
                c105f2.LIZ();
            }
        }
        this.f11957m = data;
    }

    @Override // X.AbstractC1677870teg
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) {
        View view;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        C105F c105f = (C105F) this.l.getValue();
        if (c105f == null || (view = c105f.view()) == null) {
            return new View(context);
        }
        return view;
    }
}
