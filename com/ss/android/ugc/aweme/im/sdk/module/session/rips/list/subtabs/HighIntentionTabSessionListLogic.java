package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs;

import X.C0FTY;
import X.C0M19;
import X.C1748690vUu;
import X.C1750190vXK;
import X.C1849320y7D;
import X.C1861530yQu;
import X.C1861730yRE;
import X.C1866710yZG;
import X.C549890Lai;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.im.b2c.recommend.EnterpriseRecommendModel;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class HighIntentionTabSessionListLogic extends LabelTabSessionListLogic {
    public EnterpriseRecommendModel enterpriseRecommendModel;
    public boolean hasLoadMoreConversation;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public int getTag() {
        return 9;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic
    public boolean needLabelObserver() {
        return true;
    }

    public final boolean getHasLoadMoreConversation() {
        return this.hasLoadMoreConversation;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public void loadMoreConversation() {
        loadConversationsAndRefreshUI(true, "loadMoreConversation");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic
    public List<SessionInteract> assembleListData() {
        if (C1861530yQu.LIZ()) {
            List<SessionInteract> listAssembleListData = super.assembleListData();
            if (getConversationHasMore() && !this.hasLoadMoreConversation && C1748690vUu.LIZIZ(listAssembleListData) && listAssembleListData.size() > 4) {
                return listAssembleListData.subList(0, 4);
            }
            return listAssembleListData;
        }
        return super.assembleListData();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public void closeRecommend() {
        super.closeRecommend();
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().getUidKeva().storeLong("key_close_recommend_user_time", System.currentTimeMillis());
        setState(AFLambdaS365S0000000_12.get$arr$(419));
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("tab_name", "highly_prospective_client");
        c1849320y7D.LJJIFFI("status_version", "企业版");
        c1849320y7D.LJJIFFI("click_type", "close");
        C1866710yZG.LJFF("click_recommend_message_module", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        if (C1861530yQu.LIZ()) {
            FragmentActivity activity = (FragmentActivity) getInjectionAware().get(FragmentActivity.class, null);
            Intrinsics.checkNotNullParameter(activity, "activity");
            EnterpriseRecommendModel enterpriseRecommendModel = (EnterpriseRecommendModel) ViewModelProviders.of(activity).get(EnterpriseRecommendModel.class);
            this.enterpriseRecommendModel = enterpriseRecommendModel;
            if (enterpriseRecommendModel != null) {
                LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
                ALambdaS949S0100000_12 aLambdaS949S0100000_12 = new ALambdaS949S0100000_12(this, 24);
                C549890Lai c549890LaiLIZ = C0M19.LIZ(AFLambdaS310S0000000_13.get$arr$(329), new ALambdaS896S0100000_12(this, 460), aLambdaS949S0100000_12);
                ALambdaS949S0100000_12 aLambdaS949S0100000_122 = new ALambdaS949S0100000_12(this, 25);
                enterpriseRecommendModel.cl1(lifecycleOwner, c549890LaiLIZ, C0M19.LIZ(AFLambdaS310S0000000_13.get$arr$(329), AFLambdaS383S0000000_25.get$arr$(412), aLambdaS949S0100000_122), null);
            }
            EnterpriseRecommendModel enterpriseRecommendModel2 = this.enterpriseRecommendModel;
            if (enterpriseRecommendModel2 != null) {
                enterpriseRecommendModel2.ll1((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null), false);
            }
        }
    }

    public final void setHasLoadMoreConversation(boolean z) {
        this.hasLoadMoreConversation = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HighIntentionTabSessionListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic
    public boolean acceptConversation(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (super.acceptConversation(conversation) && ConversationExtKt.LJIIIZ(conversation, "6-高意向") && !ConversationExtKt.LLIILII(conversation)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public boolean checkHasData(boolean z) {
        EnterpriseRecommendModel enterpriseRecommendModel = this.enterpriseRecommendModel;
        if (enterpriseRecommendModel != null) {
            boolean conversationHasMore = getConversationHasMore();
            if (z) {
                enterpriseRecommendModel.h = true;
            } else {
                enterpriseRecommendModel.h = conversationHasMore;
            }
            enterpriseRecommendModel.kl1();
            enterpriseRecommendModel.jl1(enterpriseRecommendModel.j, enterpriseRecommendModel.g);
        }
        EnterpriseRecommendModel enterpriseRecommendModel2 = this.enterpriseRecommendModel;
        boolean z2 = false;
        if (enterpriseRecommendModel2 != null && !enterpriseRecommendModel2.h && !enterpriseRecommendModel2.i) {
            ((ArrayList) enterpriseRecommendModel2.j).clear();
            enterpriseRecommendModel2.jl1(enterpriseRecommendModel2.j, enterpriseRecommendModel2.g);
            z2 = true;
        }
        return !z2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public long loadMore(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (C1861530yQu.LIZ()) {
            EnterpriseRecommendModel enterpriseRecommendModel = this.enterpriseRecommendModel;
            if (enterpriseRecommendModel != null) {
                enterpriseRecommendModel.ll1((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null), true);
                return 0L;
            }
            return 0L;
        }
        return super.loadMore(from);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic
    public Pair<List<Conversation>, Boolean> loadConversations(boolean z) {
        boolean z2;
        int page_size = getPAGE_SIZE();
        long sortOrder = getSortOrder();
        if (C1861530yQu.LIZ()) {
            if (z) {
                page_size = 20;
            } else {
                page_size = 4;
                sortOrder = Long.MAX_VALUE;
            }
        }
        List listLIZ = C1861730yRE.LIZ().LIZ(CollectionsKt__CollectionsJVMKt.listOf("6-高意向"), sortOrder, page_size);
        if ((z || !listLIZ.isEmpty()) && listLIZ.size() >= page_size) {
            z2 = true;
        } else {
            z2 = false;
        }
        return new Pair<>(listLIZ, Boolean.valueOf(z2));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic
    public void refreshUIState(boolean z, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        if (C1861530yQu.LIZ()) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = z;
            setState(new ALambdaS235S0300000_12(this, booleanRef, traceLog, 35));
            return;
        }
        super.refreshUIState(z, traceLog);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public void recallRemove(int i, C0FTY data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.recallRemove(i, data);
        EnterpriseRecommendModel enterpriseRecommendModel = this.enterpriseRecommendModel;
        String uid = null;
        if (enterpriseRecommendModel != null) {
            enterpriseRecommendModel.ml1((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null), i, data);
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("tab_name", "highly_prospective_client");
        c1849320y7D.LJJIFFI("status_version", "企业版");
        User user = data.LIZIZ;
        if (user != null) {
            uid = user.getUid();
        }
        c1849320y7D.LJJIFFI("uid", uid);
        c1849320y7D.LJJIFFI("click_type", "recall");
        C1866710yZG.LJFF("click_recommend_message_module", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public void removeRecommend(C0FTY data, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.removeRecommend(data, function1);
        EnterpriseRecommendModel enterpriseRecommendModel = this.enterpriseRecommendModel;
        String uid = null;
        if (enterpriseRecommendModel != null) {
            enterpriseRecommendModel.ol1((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null), data, function1);
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("tab_name", "highly_prospective_client");
        c1849320y7D.LJJIFFI("status_version", "企业版");
        User user = data.LIZIZ;
        if (user != null) {
            uid = user.getUid();
        }
        c1849320y7D.LJJIFFI("uid", uid);
        c1849320y7D.LJJIFFI("click_type", "remove");
        C1866710yZG.LJFF("click_recommend_message_module", c1849320y7D.builder());
    }
}
